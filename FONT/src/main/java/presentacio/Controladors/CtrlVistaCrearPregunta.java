package presentacio.Controladors;


import presentacio.vistes.VistaCrearPregunta;

import java.util.ArrayList;
import java.util.List;

public class CtrlVistaCrearPregunta {
    private CtrlPresentacio ctrlPresentacio;
    private VistaCrearPregunta vistaCrearPregunta;

    public CtrlVistaCrearPregunta(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaCrearPregunta = new VistaCrearPregunta(this);
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaCrearPregunta == null) {
            this.vistaCrearPregunta = new VistaCrearPregunta(this);
        }
        this.vistaCrearPregunta.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaCrearPregunta != null) {
            this.vistaCrearPregunta.ferInvisible();
        }
    }
    public void tornarEnrerePulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        this.ocultar();
        ctrlPresentacio.mostrarVistaEnquestes();
    }

    public void crearPreguntaPulsat(String tipus, String textPregunta, ArrayList<String> opcions,boolean esObligatoria) {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.crearpregunta(tipus,textPregunta,opcions,esObligatoria);
    }
}

