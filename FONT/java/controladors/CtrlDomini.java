package controladors;

import domini.*;

import java.util.List;
import java.util.ArrayList;

public class CtrlDomini {
    private CtrlUsuari usuariController;
    private CtrlEnquesta enquestaController;
    private CtrlResposta respostaController;
    private static CtrlDomini singletonObject;
    private Usuari usuariActual; //indica quina persona ha fet login.
    private Enquesta enquestaActual; //indica quina enquesta s'està gestionant.
    private Pregunta preguntaActual; //indica quina pregunta s'està gestionant.
    private Resposta<?> respostaActual;

    private CtrlDomini() {
        inicialitzar();
    }

    public static CtrlDomini getInstance() { //CtrlDomini es singleton
        if (singletonObject == null) {
            singletonObject = new CtrlDomini();
        }
        return singletonObject;
    }
    public void inicialitzar() {
        usuariController = CtrlUsuari.getInstance();
        enquestaController = CtrlEnquesta.getInstance();
        respostaController = CtrlResposta.getInstance();
        // Inicialitza altres atributs si cal
    }
    //aquestes dues funcions no se si van aqui

    public void crearUsuari(String nomusuari, String password) {
        if(usuariController.existeixUsuari(nomusuari)) {
            //throw new IllegalArgumentException("Aquest no d'usuari ja existeix");
        }else{
            usuariController.crearUsuari(nomusuari, password);
        }
    }


    public Usuari getUsuariActual(String nomusuari, String password) {
        return usuariActual;
    }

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

    public void seleccionarPregunta(int idPregunta) {
        if()
            preguntaActual = enquestaController.getPreguntaPerId(idPregunta);
    }


    public void iniciarSessio(String nomusuari, String password) {
        if (usuariController.existeixUsuari(nomusuari)) {
            if (usuariController.getPassword(nomusuari).equals(password)) {
                usuariActual = new Usuari(nomusuari, password);
                System.out.println("Sessió iniciada correctament amb: " + nomusuari);
                //el que s'hagi de fer un cop iniciada la sessio
            } else {
                //throw new IllegalArgumentException("Contrasenya incorrecta");
            }
        } else {
            //throw new IllegalArgumentException("L'usuari no existeix");
        }
    }

    /**
     * Esborrar una enquesta.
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
            //esborrar totes les relacions i dades de l'enquesta
            enquestaActual.eliminarPeguntes();
            enquestaActual.eliminarRols();
        } else if(creador == null){
            //throw  enquesta no té creador
        }else{
            //throw new IllegalArgumentException("Només el creador de l'enquesta pot esborrar-la");
        }
    }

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
