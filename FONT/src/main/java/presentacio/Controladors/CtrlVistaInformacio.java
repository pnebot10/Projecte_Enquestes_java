package presentacio.Controladors;

import presentacio.vistes.VistaInformacio; // Importamos la vista que controlamos
import presentacio.Controladors.CtrlPresentacio; // Importamos el controlador central

/**
 * Controlador específico para gestionar las interacciones de la VistaInformacio.
 * Se encarga principalmente de gestionar el evento de "Tornar".
 */
public class CtrlVistaInformacio {

    private CtrlPresentacio ctrlPresentacio;
    private VistaInformacio vista;

    public CtrlVistaInformacio(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
    }

    /**
     * Inicializa y hace visible la vista de información.
     */
    public void arrancar() {
        // Inicializa la vista y se pasa a sí mismo como controlador
        this.vista = new VistaInformacio(this);
        this.vista.ferVisible();
    }

    /**
     * Oculta la vista actual.
     */
    public void ocultar() {
        if (this.vista != null) {
            this.vista.ferInvisible();
        }
    }

    // -----------------------------------------------------------------
    // Métodos de Acción (Llamados por la Vista)
    // -----------------------------------------------------------------

    /**
     * Lógica para el botón "TORNAR".
     * Solicita al CtrlPresentacio central que regrese a la Pantalla Inicial.
     */
    public void tornarPulsat() {
        System.out.println("CtrlVistaInformacio: Solicitant tornar a la Pantalla Inicial.");

        // 1. Ocultamos esta vista
        this.ocultar();

        // 2. Pedimos al controlador central que muestre la vista inicial
        this.ctrlPresentacio.mostrarVistaPantInicial();
    }
}
