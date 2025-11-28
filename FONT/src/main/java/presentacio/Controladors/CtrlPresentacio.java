package presentacio.Controladors; // Asumimos que el controlador central está en 'presentacio'
import controladors.CtrlDomini; // Nuevo: Importamos el controlador de Dominio
import presentacio.Controladors.*;// Importamos el controlador de vista específico
import javax.swing.JOptionPane; // Necesario para los diálogos de simulación

public class CtrlPresentacio {

    // Referencias a todos los controladores de vista
    // Estandarizamos el nombre de la variable para que coincida con la clase y el estilo de Java
    private CtrlVistaPantInicial ctrlVistaPantInicial;
    private CtrlVistaInformacio ctrlVistaInformacio;
    private CtrlVistaCrearUsuari ctrlVistaCrearUsuari;
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance(); // Nuevo: Referencia al controlador de Dominio
    private CtrlVistaIniciarSessio ctrlVistaIniciarSessio;
    private CtrlVistaMenu ctrlVistaMenu;
    // ...

    public CtrlPresentacio() {
        // Inicializar todos los controladores de vista
        // Creamos la instancia, pasándole una referencia de sí mismo (this)
        //this.ctrlDomini = new CtrlDomini(); // Nuevo: Inicializar el controlador de Dominio
        this.ctrlVistaPantInicial = new CtrlVistaPantInicial(this);
        this.ctrlVistaInformacio = new CtrlVistaInformacio(this);
        this.ctrlVistaCrearUsuari = new CtrlVistaCrearUsuari(this);
        this.ctrlVistaIniciarSessio = new CtrlVistaIniciarSessio(this);
        this.ctrlVistaMenu = new CtrlVistaMenu(this);
    }

    /**
     * Inicia la aplicación mostrando la vista inicial.
     */
    public void arrancarAplicacion() {
        // Delega la responsabilidad de arrancar la vista a su controlador específico
        ctrlVistaPantInicial.arrancar();
    }

    public void mostrarVistaPantInicial() {
        // Si la vista inicial ya está arrancada, simplemente hazla visible.
        // Para simplificar, simplemente la volvemos a arrancar.
        ctrlVistaPantInicial.arrancar();
    }
    public void mostrarVistaInformacio() {
        ctrlVistaPantInicial.ocultar();
        ctrlVistaInformacio.arrancar(); // <-- Arrancar el nuevo controlador
    }
    public void mostrarVistaMenu() {
        ctrlVistaIniciarSessio.ocultar();
        ctrlVistaMenu.arrancar();
    }
    // -----------------------------------------------------------------
    // Métodos de Navegación (Transiciones entre Vistas)
    // -----------------------------------------------------------------

    public void mostrarVistaLogin() {
        // 1. Ocultar la vista actual
        ctrlVistaPantInicial.ocultar(); // Usamos la variable corregida

        // 2. Arrancar la nueva vista (Simulación)
        // Lógica real: ctrlVistaLogin.arrancar();

        // Devolvemos la vista inicial para simular, ya que la vista de Login no está implementada
        ctrlVistaIniciarSessio.arrancar();
    }

    public void mostrarVistaCrearUsuari() {
        // 1. Ocultar la vista actual
        ctrlVistaPantInicial.ocultar(); // Usamos la variable corregida

        // 2. Arrancar la nueva vista (Simulación)
        ctrlVistaCrearUsuari.arrancar();
    }

    public void crearUsuari(String nomUsuari, String contrasenya) {
        ctrlDomini.crearUsuari(nomUsuari, contrasenya);
    }

    public void iniciarsessio(String nomUsuari, String contrasenya) {
        ctrlDomini.iniciarSessio(nomUsuari, contrasenya);
    }
    public void tancasessio() {
        ctrlDomini.tancarSessio();
    }

}