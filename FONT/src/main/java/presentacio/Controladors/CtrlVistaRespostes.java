package presentacio.Controladors;

import presentacio.vistes.VistaRespostes;

import javax.swing.JOptionPane;

public class CtrlVistaRespostes {

    private CtrlPresentacio ctrlPresentacio;
    private VistaRespostes vistaRespostes;

    public CtrlVistaRespostes(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaRespostes = new VistaRespostes(this);
    }

    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaRespostes == null) {
            this.vistaRespostes = new VistaRespostes(this);
        }
        this.vistaRespostes.ferVisible();
    }

    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaRespostes != null) {
            this.vistaRespostes.ferInvisible();
        }
    }

    // -------------------------------------------------------------------------
    // Mètodes que responen als botons de la VistaRespostes
    // -------------------------------------------------------------------------

    public void respondreEnquestaPulsat(){
        ctrlPresentacio.mostrarVistaSeleccionarEnquestaRespondre();
        ocultar();
    }

    public void modificarRespostaPulsat() {
        // Lógica para mostrar la vista de modificar respuesta

        ctrlPresentacio.mostrarVistaModificarResposta();
    }

    public void esborrarRespostaPulsat() {
        // Lógica para mostrar la vista de borrar respuesta
        ctrlPresentacio.mostrarVistaEsborrarResposta();
    }

    public void importarRespostaPulsat() {
        // Lógica para importar respuestas.
        // Siguiendo tu ejemplo, dejamos un mensaje si está pendiente o llamamos al controlador principal.
        JOptionPane.showMessageDialog(vistaRespostes, "Accés a Importar Respostes (Pendent d'implementar)", "Navegació", JOptionPane.INFORMATION_MESSAGE);
    }

    public void exportarRespostaPulsat() {
        // Lógica para exportar respuestas
        //ctrlPresentacio.mostrarVistaExportarResposta();
    }

    public void tornarEnrerePulsat() {
        this.ocultar();

        // 2. Pedimos al controlador central que muestre la vista inicial (Menú)
        this.ctrlPresentacio.mostrarVistaMenu();
    }
}