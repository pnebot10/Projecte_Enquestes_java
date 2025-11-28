package presentacio.Controladors; // Asumimos que el controlador central está en 'presentacio'
import controladors.CtrlDomini; // Nuevo: Importamos el controlador de Dominio
import presentacio.Controladors.CtrlVistaPantInicial;
import presentacio.Controladors.CtrlVistaInformacio;// Importamos el controlador de vista específico
import javax.swing.JOptionPane; // Necesario para los diálogos de simulación

public class CtrlPresentacio {

    // Referencias a todos los controladores de vista
    // Estandarizamos el nombre de la variable para que coincida con la clase y el estilo de Java
    private CtrlVistaPantInicial ctrlVistaPantInicial;
    private CtrlVistaInformacio ctrlVistaInformacio;
    private CtrlVistaCrearUsuari ctrlvistaCrearUsuari;
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance(); // Nuevo: Referencia al controlador de Dominio

    // private CtrlVistaLogin ctrlVistaLogin;
    // ...

    public CtrlPresentacio() {
        // Inicializar todos los controladores de vista
        // Creamos la instancia, pasándole una referencia de sí mismo (this)
        //this.ctrlDomini = new CtrlDomini(); // Nuevo: Inicializar el controlador de Dominio
        this.ctrlVistaPantInicial = new CtrlVistaPantInicial(this);
        this.ctrlVistaInformacio = new CtrlVistaInformacio(this);
        this.ctrlvistaCrearUsuari = new CtrlVistaCrearUsuari(this);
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

    // -----------------------------------------------------------------
    // Métodos de Navegación (Transiciones entre Vistas)
    // -----------------------------------------------------------------

    /*public void mostrarVistaLogin() {
        // 1. Ocultar la vista actual
        ctrlVistaPantInicial.ocultar(); // Usamos la variable corregida

        // 2. Arrancar la nueva vista (Simulación)
        // Lógica real: ctrlVistaLogin.arrancar();
        JOptionPane.showMessageDialog(null, "Transició a LOGIN", "DEBUG", JOptionPane.INFORMATION_MESSAGE);

        // Devolvemos la vista inicial para simular, ya que la vista de Login no está implementada
        ctrlVistaPantInicial.arrancar();
    } */

    public void mostrarVistaCrearUsuari() {
        // 1. Ocultar la vista actual
        ctrlVistaPantInicial.ocultar(); // Usamos la variable corregida

        // 2. Arrancar la nueva vista (Simulación)
        ctrlvistaCrearUsuari.arrancar();
    }

    public void crearUsuari(String nomUsuari, String contrasenya) {
        ctrlDomini.crearUsuari(nomUsuari, contrasenya);
    }


}