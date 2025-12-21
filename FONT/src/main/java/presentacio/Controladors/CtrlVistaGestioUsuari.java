
package presentacio.Controladors;

import javax.swing.JOptionPane;
import presentacio.vistes.VistaGestioUsuari;

/**
 * Controlador de la vista unificada de gestió d'usuari.
 * <p>
 * Aquesta s'encarrega de la  interacció entre la capa de presentació
 * ({@link VistaGestioUsuari}) i el controlador principal
 * ({@link CtrlPresentacio}) per a totes les funcionalitats relacionades amb:
 * <ul>
 *     <li>Pantalla inicial de l'aplicació (menú d'entrada).</li>
 *     <li>Inici de sessió d'un usuari existent.</li>
 *     <li>Creació d'un nou usuari.</li>
 *     <li>Tancament de l'aplicació.</li>
 * </ul>
 * Gestiona també la navegació entre les diferents pantalles de la vista
 * de gestió d'usuari.
 */
public class CtrlVistaGestioUsuari {
    /** Instancia que ens permet fer singleton d'aquest controlador */
    private static CtrlVistaGestioUsuari ctrlVistaGestioUsuari;
    /** Vista asociada a aquest controlador*/
    private VistaGestioUsuari vista;

    /**
     * Creadora.
     */
    private CtrlVistaGestioUsuari() {}

    /**
     Retorna la instancia singleton del controlador, creant-la si no existeix.
     @return La instància singleton de CtrlVistaGestioUsuari.
     */
    public static CtrlVistaGestioUsuari getInstance() {
        if (ctrlVistaGestioUsuari == null) {
            ctrlVistaGestioUsuari = new CtrlVistaGestioUsuari();
        }
        return ctrlVistaGestioUsuari;
    }

    /**
     * Arrenca el flux de gestió d'usuari.
     */
    public void arrancar() {
        if (this.vista == null) {
            this.vista = new VistaGestioUsuari();
        }
        vista.mostrarPantallaInicial();
        vista.ferVisible();
    }

    //navegacio entre pantalles de les vistes
    /**
     * Gestiona l'acció del botó "Iniciar sessió" a la pantalla inicial.
     * <p>
     * Canvia la pantalla actual de {@link VistaGestioUsuari} a la pantalla
     * de login, on l'usuari pot introduir credencials.
     */
    public void botoAnarALogin() {
        vista.mostrarPantallaLogin();
    }

    /**
     * Gestiona l'acció del botó "Crear compte" a la pantalla inicial.
     * <p>
     * Canvia la pantalla actual de {@link VistaGestioUsuari} a la pantalla
     * de creació de nou usuari.
     */
    public void botoAnarACrearUsuari() {
        vista.mostrarPantallaCrearUsuari();
    }

    /**
     * Gestiona l'acció dels botons de "Tornar enrere" (tant des de login
     * com des de creació d'usuari).
     * <p>
     * Canvia la pantalla actual de {@link VistaGestioUsuari} i torna a
     * mostrar la pantalla inicial.
     */
    public void botoTornarAPantallaInicial() {
        vista.mostrarPantallaInicial();
    }

    /**
     * Acció quan l'usuari prem el botó "Crear compte". Delega la creacio de
     * l'usuari a {@link CtrlPresentacio}.
     *
     * @param username Nom d'usuari introduït
     * @param password Contrasenya introduïda
     */
    public void crearUsuariPulsat(String username, String password) {
        if (username == null || username.isBlank() ||
                password == null || password.isBlank()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Cal omplir el nom d'usuari i la contrasenya.",
                    "Error en crear usuari",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        if (!CtrlPresentacio.getInstance().esEntradaValida(username) || !CtrlPresentacio.getInstance().esEntradaValida(password)) {
            JOptionPane.showMessageDialog(
                    null,
                    "L'usuari o la contrasenya conté algún caràcter invàlid \n Caràcters invàlids : \\\\/:*?\"<>|",
                    "Caràcter no vàlid",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try {
            CtrlPresentacio.getInstance().crearUsuari(username, password);
            JOptionPane.showMessageDialog(
                    null,
                    "Usuari creat correctament.",
                    "Crear usuari",
                    JOptionPane.INFORMATION_MESSAGE
            );
            // Després de crear l'usuari, el portem al login
            vista.mostrarPantallaLogin();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Error en crear usuari",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Acció quan l'usuari prem el botó "Entrar" a la pantalla de login.
     *
     * @param username Nom d'usuari
     * @param password Contrasenya
     */
    public void iniciarSessioPulsat(String username, String password) {
        if (username == null || username.isBlank() ||
                password == null || password.isBlank()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Cal omplir el nom d'usuari i la contrasenya.",
                    "Error en iniciar sessió",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        if (!CtrlPresentacio.getInstance().esEntradaValida(username) || !CtrlPresentacio.getInstance().esEntradaValida(password)) {
            JOptionPane.showMessageDialog(
                    null,
                    "L'usuari o la contrasenya conté un caràcter o paraula invàlida",
                    "Caràcter no vàlid",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try {
            CtrlPresentacio.getInstance().iniciarsessio(username, password);
            vista.ferInvisible();
            CtrlPresentacio.getInstance().mostrarVistaMenu();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Error en iniciar sessió",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    /**
     * Acció associada al botó "SORTIR DE L'APLICACIÓ" de la pantalla inicial.
     * <p>
     * Mostra un diàleg de confirmació a l'usuari. Si l'usuari confirma
     * que vol sortir, es tanca definitivament l'aplicació */
    public void tancarAplicacio() {
        int confirmacio = JOptionPane.showConfirmDialog(this.vista,
                "Estàs segur que vols sortir de l'aplicació?",
                "Sortir",
                JOptionPane.YES_NO_OPTION);

        if (confirmacio == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    /**
     * Oculta la {@link VistaGestioUsuari} si aquesta existeix.
     * */
    public void ocultar() {
        if (this.vista != null) {
            this.vista.ferInvisible();
        }
    }
}
