package controladors;

import domini.*;

import java.util.List;
import java.util.ArrayList;

public class CtrlDomini {
    private CtrlUsuari usuariController;
    private CtrlEnquesta enquestaController;
    private static CtrlDomini singletonObject;
    private Usuari UsuariActual; //indica quina persona ha fet login.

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
        usuariController.crearUsuari(nomusuari, password);
    }

    public Usuari getUsuariActual(String nomusuari, String password) {
        return usuariController.getUsuariActual(nomusuari, password);
    }

    public void createSurvey(String titol, List<Pregunta> preguntes) {
        enquestaController.crearEnquesta(titol, preguntes);
    }

    public void logIn(String nomusuari, String password) {
        if (usuariController.existeixUsuari(nomusuari)) {
            String usuari = usuariController.getUsuariActual(nomusuari);
            Pair<String, String> credencials = usuariController.getUsuari(usuari);
            if (credencials.getSecond().equals(password)) {
                UsuariActual = new Usuari(credencials.getFirst(), credencials.getSecond());
            } else throw new IllegalArgumentException("Contrasenya incorrecta");
        } else throw new IllegalArgumentException("L'usuari no existeix");
    }
}
