package presentacio.Controladors;

import Excepcions.*;
import presentacio.vistes.VistaCrearUsuari; // Importamos la vista que controlamos
import presentacio.Controladors.CtrlPresentacio; // Importamos el controlador central
import javax.swing.JOptionPane; // Para mostrar mensajes de éxito o error

/**
 * Controlador específico para gestionar la VistaCrearUsuari.
 * Se encarga de la lógica de creación de cuenta y la navegación de retorno.
 */
public class CtrlVistaCrearUsuari {

    private CtrlPresentacio ctrlPresentacio;
    private VistaCrearUsuari vista;

    public CtrlVistaCrearUsuari(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
    }

    /**
     * Inicializa y hace visible la vista de creación de usuario.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vista == null) {
            this.vista = new VistaCrearUsuari(this);
        }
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
     * Gestiona el evento de pulsar el botón "CREAR COMPTE".
     * En este punto, se realizaría la validación y la llamada a la capa de dominio.
     * * @param nomUsuari El nombre de usuario introducido.
     * @param contrasenya La contraseña introducida.
     */
    public void crearComptePulsat(String nomUsuari, String contrasenya) {
        // Lógica de validación básica
        if (nomUsuari.trim().isEmpty() || contrasenya.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this.vista,
                    "El nom d'usuari i la contrasenya no poden estar buits.",
                    "Error de Registre",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Simulación de registro exitoso
        System.out.println("CtrlVistaCrearUsuari: Intentant crear usuari: " + nomUsuari);

        // En un caso real, aquí iría:
        try {
            ctrlPresentacio.crearUsuari(nomUsuari, contrasenya);
            // Éxito: mostrar mensaje de éxito y navegar
            JOptionPane.showMessageDialog(this.vista,
                    "Usuari " + nomUsuari + " creat amb èxit! Redirigint a l'inici.",
                    "Registre Correcte",
                    JOptionPane.INFORMATION_MESSAGE);

            // Una vez creado, volvemos a la pantalla inicial o vamos a Iniciar Sesión.
            this.tornarPulsat();
        } catch (IllegalArgumentException e) {
            // Fracaso: capturamos la excepción y mostramos el error en la vista
            vista.mostrarError(e.getMessage());
        }
        catch (Exception e) {
            // Fracaso: capturamos la excepción y mostramos el error en la vista
            System.out.println(e.getMessage());
            vista.mostrarError("ERROR: El nombre de usuario ya existe. Por favor, elige otro.");
        }
         //ctrlPresentacio.crearUsuari(nomUsuari, contrasenya);

    }

    /**
     * Lógica para el botón "TORNAR ENRERE".
     * Solicita al CtrlPresentacio central que regrese a la Pantalla Inicial.
     */
    public void tornarPulsat() {
        System.out.println("CtrlVistaCrearUsuari: Solicitant tornar a la Pantalla Inicial.");

        // 1. Ocultamos esta vista
        this.ocultar();

        // 2. Pedimos al controlador central que muestre la vista inicial
        this.ctrlPresentacio.mostrarVistaPantInicial();
    }
}
