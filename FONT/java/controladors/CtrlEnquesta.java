package controladors;

import domini.*;

import java.util.List;

public class CtrlEnquesta {

    private static CtrlEnquesta singletonObject;

    private CtrlEnquesta() {};

    public static CtrlEnquesta getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlEnquesta();
        }
        return singletonObject;
    }

    public void crearEnquesta(String titol, List<Pregunta> preguntes){
        Enquesta novaEnquesta = new Enquesta(titol, preguntes);
        // Aquí aniria la lògica per desar l'enquesta a la base s'ha de guradar al ctrl de persistència?
    }
}
