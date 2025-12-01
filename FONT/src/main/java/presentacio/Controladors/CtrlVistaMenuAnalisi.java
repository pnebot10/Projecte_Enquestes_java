package presentacio.Controladors;

import presentacio.vistes.VistaMenu;
import presentacio.vistes.VistaMenuAnalisi;
import java.awt.event.ActionListener;

/**
 * Controlador de la VistaMenuAnalisi.
 * Responsable de gestionar las interacciones del usuario en el menú de gestión de análisis
 * y delegar las acciones al controlador de presentación principal.
 */
public class CtrlVistaMenuAnalisi {

    private final CtrlPresentacio ctrlPresentacio;
    private  VistaMenuAnalisi vista;

    /**
     * Constructor.
     * @param ctrlPresentacion Referencia al controlador de presentación principal.
     */
    public CtrlVistaMenuAnalisi(CtrlPresentacio ctrlPresentacion) {
        this.ctrlPresentacio = ctrlPresentacion;
        // La vista debe ser inicializada con el constructor sin parámetros,
        // ya que el constructor con el controlador fue comentado en la vista anterior.
        this.vista = new VistaMenuAnalisi(this);

    }
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vista == null) {
            this.vista = new VistaMenuAnalisi(this);
        }
        this.vista.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vista != null) {
            this.vista.ferInvisible();
        }
    }

    /**
     * Muestra la vista.
     */
    public void activar() {
        vista.ferVisible();
    }

    /**
     * Oculta la vista.
     */
    public void desactivar() {
        vista.ferInvisible();
    }

    public void tornarenrerepremut() {
        vista.ferInvisible();
        ctrlPresentacio.mostrarVistaMenu();
    }
    public void crearanalisipremut() {
        vista.ferInvisible();
        ctrlPresentacio.mostrarVistaSeleccionarEnquestaAnalitzar();
    }
}