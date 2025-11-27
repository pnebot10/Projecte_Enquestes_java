package presentacio.Controladors;

import presentacio.vistes.VistaPantallaInicial;
import presentacio.Controladors.CtrlPresentacio; // Asumiendo que CtrlPresentacio está en 'presentacio'
import javax.swing.JOptionPane;

/**
 * Controlador específico para gestionar las interacciones de la VistaPantallaInicial.
 */
public class CtrlVistaPantInicial {

    private CtrlPresentacio ctrlPresentacio;
    private VistaPantallaInicial vista;

    public CtrlVistaPantInicial(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
    }

    public void arrancar() {
        // Solo creamos la vista si es la primera vez (para evitar recrear la ventana cada vez)
        if (this.vista == null) {
            this.vista = new VistaPantallaInicial(this);
        }
        this.vista.hacerVisible();
    }

    public void ocultar() {
        if (this.vista != null) {
            this.vista.hacerInvisible();
        }
    }

    // -----------------------------------------------------------------
    // Métodos de Acción (Llamados por la Vista)
    // -----------------------------------------------------------------

    /*public void crearComptePulsat() {
        JOptionPane.showMessageDialog(this.vista, "Anant a la pantalla de registre...", "DEBUG", 1);
        this.ctrlPresentacio.mostrarVistaCrearCuenta(); // Delega la navegación
    }*/

    /*public void iniciarSessioPulsat() {
        JOptionPane.showMessageDialog(this.vista, "Anant a la pantalla d'inici de sessió...", "DEBUG", 1);
        this.ctrlPresentacio.mostrarVistaLogin(); // Delega la navegación
    }
*/
    /**
     * Llama al controlador central para navegar a la vista de información.
     */
    public void mostrarInformacioPulsat() {
        System.out.println("CtrlVistaPantInicial: Botón Información pulsado. Delegando al CtrlPresentacio.");
        // EL CAMBIO CLAVE: Llama al método de navegación real en el controlador central
        this.ctrlPresentacio.mostrarVistaInformacio();
    }

    public void sortirPulsat() {
        int confirmacio = JOptionPane.showConfirmDialog(this.vista,
                "Estàs segur que vols sortir de l'aplicació?",
                "Sortir",
                JOptionPane.YES_NO_OPTION);

        if (confirmacio == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}