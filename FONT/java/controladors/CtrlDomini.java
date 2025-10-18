package controladors;

import domini.*;

import java.util.List;
import java.util.ArrayList;

public class CtrlDomini {
    private CtrlUsuari usuariController;
    private CtrlEnquesta enquestaController;
    private static CtrlDomini singletonObject;
    private Usuari UsuariActual; //indica quina persona ha fet login.
    private Enquesta EnquestaActual; //indica quina enquesta s'està gestionant.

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

    public void iniciarSessio(String nomusuari, String password) {
        if (usuariController.existeixUsuari(nomusuari)) {
            if (usuariController.getPassword(nomusuari).equals(password)) {
                UsuariActual = new Usuari(nomusuari, password);
                System.out.println("Sessió iniciada correctament amb: " + nomusuari);
                //el que s'hagi de fer un cop iniciada la sessio
            } else {
                //throw new IllegalArgumentException("Contrasenya incorrecta");
            }
        } else {
            //throw new IllegalArgumentException("L'usuari no existeix");
        }
    }

    public void gestionarEnquesta() {

    }

    /**
     * Esborrar una enquesta.
     *
     * @param -
     * @return esborra totes les relacions i dades de l'enquesta.
     */
    public void esborrarEnquesta() {
        //comprovar si l'usuari actual es el creador de l'enquesta
        String creador = EnquestaActual.getCreador();
        if(creador.equals(UsuariActual.getUsername())) {
            //esborrar capa persistencia
            enquestaController.esborrarEnquesta(EnquestaActual.getId());
            //esborrar totes les relacions i dades de l'enquesta
            EnquestaActual.eliminarPeguntes();
            EnquestaActual.eliminarRols();
        } else if(creador == null){
            //throw  enquesta no té creador
        }else{
            //throw new IllegalArgumentException("Només el creador de l'enquesta pot esborrar-la");
        }
    }


    public void crearenquestabuida(String titol, String desc) {
        enquestaController.crearEnquestanova(titol, desc, UsuariActual);
    }

    public void crearenquestaplantilla(String titol, String desc, Plantilla plantilla) {
        
    }
}

