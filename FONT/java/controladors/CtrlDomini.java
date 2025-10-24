package controladors;

import domini.*;

import java.util.List;
import java.util.ArrayList;

public class CtrlDomini {
    private CtrlUsuari usuariController;
    private CtrlEnquesta enquestaController;
    private CtrlResposta respostaController;
    private CtrlPregunta preguntaController;
    private static CtrlDomini singletonObject;
    private Usuari usuariActual; //indica quina persona ha fet login.
    private Enquesta enquestaActual; //indica quina enquesta s'està gestionant.
    private Pregunta preguntaActual; //indica quina pregunta s'està gestionant.
    private Resposta<?> respostaActual;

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
            //throw new IllegalArgumentException("Nom d'usuari o contrasenya incorrectes");
        }
    }

    //ENQUESTA

    public void crearEnquesta(String titol, List<Pregunta> preguntes) {
        enquestaController.crearEnquesta(titol, preguntes);
    }

    public void crearEnquestaBuida(String titol, String desc) {
        enquestaController.crearEnquestanova(titol, desc, usuariActual);
    }

    public void crearEnquestaPlantilla(String titol, String desc, Plantilla plantilla) {

    }

    public void gestionarEnquesta() {

    }

    /**
     * Esborra una enquesta.
     *
     * @param -
     * @return esborra totes les relacions i dades de l'enquesta.
     */
    public void esborrarEnquesta() {
        //comprovar si l'usuari actual es el creador de l'enquesta
        String creador = enquestaActual.getCreador();
        if(creador.equals(usuariActual.getUsername())) {
            //esborrar capa persistencia
            enquestaController.esborrarEnquesta(enquestaActual.getId());
            //esborrar totes les relacions i dades de l'enquesta REVISAR
            enquestaActual.eliminarPeguntes();
            enquestaActual.eliminarRols();
        } else if(creador == null){
            //throw  enquesta no té creador
        }else{
            //throw new IllegalArgumentException("Només el creador de l'enquesta pot esborrar-la");
        }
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



    //RESPOSTA

    public void eliminarResposta() {
        // Part de persistència esborrar en el document

        String username = usuariActual.getUsername();
        int idPregunta = preguntaActual.getIdPregunta();

        if(respostaController.existeixResposta(username, idPregunta)) {
            respostaController.esborrarResposta(username, idPregunta);
            // Dessasociar instancies
            usuariActual.desassociarResposta(respostaActual);
            preguntaActual.desassociarResposta(respostaActual);
        } else {
            //throw new IllegalArgumentException("No existeix cap resposta per a aquesta pregunta i usuari");
        }

    }

    public void modificarResposta(? novaResposta, ArrayList<String> novaRespostaData) {
        // Part de persistència modificar en el document

        String username = usuariActual.getUsername();
        int idPregunta = preguntaActual.getIdPregunta();

        if(respostaController.existeixResposta(username, idPregunta)) {
            respostaController.modificarResposta(username, idPregunta, novaRespostaData, novaResposta);
        } else {
            //throw new IllegalArgumentException("No existeix cap resposta per a aquesta pregunta i usuari");
        }

    }

}
