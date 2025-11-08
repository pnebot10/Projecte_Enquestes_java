package controladors;

import domini.*;
import persistencia.CtrlPersistencia;

import java.util.ArrayList;
import java.util.List;

public class CtrlDomini {
    private CtrlUsuari usuariController;
    private CtrlEnquesta enquestaController;
    private CtrlResposta respostaController;
    private CtrlPregunta preguntaController;
    private static CtrlDomini singletonObject;
    private Usuari usuariActual; //indica quina persona ha fet login.
    private Enquesta enquestaActual; //indica quina enquesta s'està gestionant.
    private Pregunta preguntaActual; //indica quina pregunta s'està gestionant.
    private Plantilla plantillaActual; //indica quina plantilla s'està gestionant
    private Resposta<?> respostaActual;
    private static CtrlPersistencia ctrlPersistencia;


    private CtrlDomini() {
        inicialitzar();
    }

    /**
     * Retorna la instància única de CtrlDomini. Si encara no s'ha creat, la inicialitza.
     * Aquesta funció implementa el patró Singleton per garantir que només hi hagi una instància de CtrlDomini.
     * @return La instància única de CtrlDomini.
     */
    public static CtrlDomini getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlDomini();
        }
        return singletonObject;
    }
    public void inicialitzar() {
        usuariController = CtrlUsuari.getInstance();
        enquestaController = CtrlEnquesta.getInstance();
        respostaController = CtrlResposta.getInstance();
        preguntaController = CtrlPregunta.getInstance();
        // Inicialitza altres atributs si cal
    }

    //USUARI

    /**
     * Crea un nou usuari validant el seu nom d'usuari i la contrasenya.
     * Aquest mètode delega la lògica d'autenticació al controlador d'usuaris (CtrlUsuari),
     *
     * @param nomusuari El nom d'usuari que l'usuari introdueix per crear-lo.
     * @param password La contrasenya associada al nom d'usuari.
     */
    public void crearUsuari(String nomusuari, String password) {
        usuariController.crearUsuari(nomusuari, password);
    }

    //no es fa servir!!
    public Usuari getUsuariActual(String nomusuari, String password) {
        return usuariActual;
    }

    /**
     * Inicia la sessió d'un usuari validant el seu nom d'usuari i contrasenya.
     * Deleguem la lògica d'autenticació al controlador d'usuaris (CtrlUsuari).
     *
     * @param nomusuari El nom d'usuari que l'usuari introdueix per iniciar la sessió.
     * @param password La contrasenya associada al nom d'usuari per validar la sessió.
     */
    public void iniciarSessio(String nomusuari, String password) {
        // Deleguem la lògica d'autenticació al CtrlUsuari (que usa CtrlPersistencia)
        Usuari u = usuariController.iniciarSessio(nomusuari, password);
        if (u != null) {
            usuariActual = u;
            System.out.println("Sessió iniciada correctament amb: " + nomusuari);
            // el que s'hagi de fer un cop iniciada la sessio
        } else {
            //aqui en principi no cal perque es tracten a ctrl persitencia
            throw new IllegalArgumentException("Nom d'usuari o contrasenya incorrectes");
        }
    }
    public void tancarSessio() {
        usuariActual = null;
    }

    //ENQUESTA
    /**
     *Crear una nova enquesta amb les preguntes d'una plantilla
     * Deleguem al controlador d'enquesta
     *
     *
     * @param titol El titol que volem que tingui la nova instància d'enquesta
     * @param desc La descripció que volem que tingui la nova instància d'enquesta
     */
    public void crearEnquestaplantilla(String titol,String desc) {
        enquestaController.crearEnquestaplant(titol,desc, usuariActual, plantillaActual.getPreguntes());
    }

    /**
     *Crear una nova enquesta amb les preguntes d'una plantilla
     * Deleguem al controlador d'enquesta
     *
     *
     * @param titol El titol que volem que tingui la nova instància d'enquesta
     * @param desc La descripció que volem que tingui la nova instància d'enquesta
     */
    public void crearEnquestaBuida(String titol, String desc) {
        enquestaController.crearEnquesta(titol, desc, usuariActual);
    }

    public void gestionarEnquesta() {

    }

    /**
     * Esborra l'enquesta actual si l'usuari actual és el creador de l'enquesta.
     * Aquest mètode comprova la propietat de l'enquesta abans de procedir a l'esborrat.
     * Si l'usuari no és el creador, es llença una excepció.
     */
    public void esborrarEnquesta(String idNom) {
        //comprovar si l'usuari actual es el creador de l'enquesta
        enquestaActual = (usuariActual.getRolEnquesta(idNom)).getEnquesta();
        enquestaActual.eliminarEnquesta();
        enquestaController.esborrarEnquesta(enquestaActual.getId());
        enquestaActual = null; //hem esborrat l'enquesta actual
    }
    /**
     *Respondre una enquesta. Es comprova si és possible l'acció i es gestiona
     */
    public void respondreEnquesta() {
        //comprovar que l'usuari actual tingui permis per respondre l'enquesta
        boolean tepermis = false;

        //recorregut dels rols de l'usuari buscant si te sobre l'enquesta actual el rol responent
        for (Rol r : usuariActual.getRols()) {
            if (r.getEnquesta().equals(enquestaActual) && r.gettRol().equals(tipusRol.RESPONENT)) {
                tepermis = true;
                break;
            }
        }
        if (!tepermis) {
            //avisem a l'usuari que no pot fer aquesta accio i s'aborta
        }

        //ara que sabem que l'usuari pot fer l'accio, deleguem al usuari
        ArrayList<Pregunta> preguntas = enquestaActual.getPreguntes();
        for (Pregunta p : preguntas) {
            //obtenim l'entraada de l'usuari
            Object resp = ctrlPersistencia.obtenirResposta();
            //si la resposta es obligatoria i buida, error
            if (resp == null && p.getObligatori()) {
                //excepcio
            }
            //creem la instància de resposta (polimorfisme)
            Resposta respostaCreada = p.crearResposta(resp,usuariActual);
            //asociem resposta a l'usuari i a la pregunta
            usuariActual.associarRespostes(respostaCreada);
            //guardem la resposta
            ctrlPersistencia.guardarResposta(usuariActual.getUsername(), p.getIdPregunta(), enquestaActual.getId(), respostaCreada);
        }
    }

    public ArrayList<String> getEnquestesCreador(){
        return usuariActual.getEnquestesCreador();
    }

    public void importarEnquesta(String infoEnquesta){
        String[] parts = infoEnquesta.split("/_/");
        crearEnquestaBuida(parts[0],parts[1]);//part0 = titol part1 = descripcio
        //en teoria aqui ja tinc la enquesta acual creada i ara em falta afegir i crear preguntes.
        //EM FALTA ACABAR JANA
    }


    //PREGUNTA
    /**
     * Crea una nova pregunta de tipus "Ordenada" i la guarda en el sistema.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @param op Llistat de les opcions de resposta per a la pregunta.
     */
    public void crearPreguntaOrdenada(String pregunta,  boolean esObligatoria, ArrayList<String> op){
        preguntaController.crearPreguntaOrdenada(pregunta,esObligatoria, enquestaActual, op);
    }

    /**
     * Crea una nova pregunta de tipus "NoOrdenadaUnica" i la guarda en el sistema.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @param op Llistat de les opcions de resposta per a la pregunta.
     */
    public void crearPreguntaNoOrdenadaUnica(String pregunta,  boolean esObligatoria, ArrayList<String> op){
        preguntaController.crearPreguntaNoOrdenadaUnica(pregunta, esObligatoria, enquestaActual, op);
    }

    /**
     * Crea una nova pregunta de tipus "NoOrdenadaMultiple" i la guarda en el sistema.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @param op Llistat de les opcions de resposta per a la pregunta.
     */
    public void crearPreguntaNoOrdenadaMultiple(String pregunta,  boolean esObligatoria, ArrayList<String> op){
        preguntaController.crearPreguntaNoOrdenadaMultiple(pregunta, esObligatoria, enquestaActual, op);
    }

    /**
     * Crea una nova pregunta de tipus "Numeric" i la guarda en el sistema.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     */
    public void crearPreguntaNumeric(String pregunta,  boolean esObligatoria){
        preguntaController.crearPreguntaNumeric(pregunta, esObligatoria, enquestaActual);
    }

    /**
     * Crea una nova pregunta de tipus "Text" i la guarda en el sistema.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     */
    public void crearPreguntaText(String pregunta,  boolean esObligatoria){
        preguntaController.crearPreguntaText(pregunta, esObligatoria, enquestaActual);
    }

    /* POTSER ES NECESSARI MES ENDEVANT
    public void seleccionarPregunta(int idPregunta) {
        if()
            preguntaActual = enquestaController.getPreguntaPerId(idPregunta);
    }*/

    public void esborrarPregunta(){
        preguntaController.esborrarPregunta(preguntaActual, enquestaActual);
    }


    public void eliminarResposta() {
        // Part de persistència esborrar en el document

        String username = usuariActual.getUsername();
        int idPregunta = preguntaActual.getIdPregunta();
        int idEnquesta = enquestaActual.getId();

        if(respostaController.existeixResposta(username, idPregunta, idEnquesta)) {
            respostaController.esborrarResposta(username, idEnquesta, idPregunta);
            // Dessasociar instancies
            usuariActual.desassociarResposta(respostaActual);
            preguntaActual.desassociarResposta(respostaActual);
        } else {
            //throw new IllegalArgumentException("No existeix cap resposta per a aquesta pregunta i usuari");
        }

    }
/*
    public void modificarResposta(Resposta<?> novaResposta/, ArrayList<String> novaRespostaData/) {
        // Part de persistència modificar en el document

        String username = usuariActual.getUsername();
        int idPregunta = preguntaActual.getIdPregunta();
        int idEnquesta = enquestaActual.getId();

        if(respostaController.existeixResposta(username, idPregunta,idEnquesta)) {
            respostaController.modificarResposta(username, idPregunta/, novaRespostaData/, idEnquesta, novaResposta);
        } else {
            //throw new IllegalArgumentException("No existeix cap resposta per a aquesta pregunta i usuari");
        }

    }*/


    //ANALISI D'ENQUESTA

    //les dues funcions han de canviar el listcluster a un string molt llarg.
    public void analitzaEnquesta() {
        enquestaController.analitzaEnquesta(enquestaActual);
    }

    public void analitzaEnquestaAmbKClusters(int k) {
        enquestaController.analitzaEnquestaEnKGrups(enquestaActual, k);
    }

    public double qualitatClustering() {
        //S?HA DE POSAR EXCEPCIO SI NO EXISTEIX ANALISI ENQUESTA
        return enquestaController.qualitatCluster(enquestaActual);
    }

    public List<List<String>> obtenirRepresentantsXCluster() {
        if (enquestaActual == null) {
            // EXCEPCIO JA QUE NO TENIM ENQUESTA
            throw new IllegalStateException("No s'ha seleccionat cap enquesta.");
        } else if (enquestaActual.getAnalisiEnquesta() == null) {
            // EXCEPCIO JA QUE NO TENIM ANALISI ENQUESTA
            throw new IllegalStateException("No s'ha realitzat l'anàlisi de l'enquesta.");
        }

        return (enquestaActual.getAnalisiEnquesta()).getMembresPerCluster();
    }

    public List<List<String>> obtenirPerfilsXCluster() {
        if (enquestaActual == null) {
            // EXCEPCIO JA QUE NO TENIM ENQUESTA
            throw new IllegalStateException("No s'ha seleccionat cap enquesta.");
        } else if (enquestaActual.getAnalisiEnquesta() == null) {
            // EXCEPCIO JA QUE NO TENIM ANALISI ENQUESTA
            throw new IllegalStateException("No s'ha realitzat l'anàlisi de l'enquesta.");
        }


        return (enquestaActual.getAnalisiEnquesta()).getPerfilsPerCluster();
    }

    public List<String> representantsXCluster() {
        if (enquestaActual == null) {
            // EXCEPCIO JA QUE NO TENIM ENQUESTA
            throw new IllegalStateException("No s'ha seleccionat cap enquesta.");
        } else if (enquestaActual.getAnalisiEnquesta() == null) {
            // EXCEPCIO JA QUE NO TENIM ANALISI ENQUESTA
            throw new IllegalStateException("No s'ha realitzat l'anàlisi de l'enquesta.");
        }
        return (enquestaActual.getAnalisiEnquesta()).getRepresentantsCluster();
    }





    /*
    Falta assignar l'enquestaActual, preguntaActual i respostaActual.
    La cosa es que si s'utilitza una terminal (capa de presentacio) i nomes comuniquem estructures
    de dades basiques aleshores, les funcions declarades aqui que es cridaran per la capa de presentacio
    han de rebre parametres d'estructures de dades basiques (int, String, ArrayList, etc) i no objectes de domini.
     */

}