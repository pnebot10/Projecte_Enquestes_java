package presentacio.Controladors;

import presentacio.vistes.VistaAssignarNomEnquesta;
import presentacio.vistes.VistaAssignarRol;

import javax.swing.JOptionPane;

/**
 * Controlador específic per a la vista d'assignació de rol a un usuari en una enquesta.
 */
public class CtrlVistaAssignarRol {

    private  CtrlPresentacio ctrlPresentacio;
    private  int enquestaId;
    private  String enquestaNom;// Nom de l'enquesta per a contextualitzar
    private VistaAssignarRol vistaAssignarRol;

    /**
     * Constructor.
     * @param ctrlPresentacio El controlador de presentació principal.
     * @param enquestaId L'ID de l'enquesta a modificar.
     * @param enquestaNom El nom de l'enquesta (per al títol).
     */
    public CtrlVistaAssignarRol(CtrlPresentacio ctrlPresentacio, int enquestaId, String enquestaNom) {
        this.ctrlPresentacio = ctrlPresentacio;
        this.enquestaId = enquestaId;
        this.enquestaNom = enquestaNom;
        this.vistaAssignarRol = new VistaAssignarRol(this);
    }

    // --- Getters per a la Vista ---

    /**
     * Obté el nom de l'enquesta (per al títol de la finestra).
     */
    public String getEnquestaNom() {
        return enquestaNom;
    }

    /**
     * Hace visible la vista.
     */
    public void arrancar(String nomenq, int idenquesta) {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaAssignarRol == null) {
            this.vistaAssignarRol = new VistaAssignarRol(this);
        }
        this.enquestaId = idenquesta;
        this.enquestaNom = nomenq;
        this.vistaAssignarRol.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaAssignarRol != null) {
            this.vistaAssignarRol.ferInvisible();
        }
    }
    /**
     * Executa la lògica per assignar el rol especificat a l'usuari.
     * @param username El nom d'usuari a qui s'assigna el rol.
     * @param rolSeleccionat El rol a assignar ("MODIFICADOR" o "RESPONDENT").
     */
    public void assignarRolPulsat(String username, String rolSeleccionat) {
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El nom d'usuari no pot estar buit.",
                    "Error d'Assignació de Rol",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (rolSeleccionat == null || rolSeleccionat.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Has de seleccionar un rol.",
                    "Error d'Assignació de Rol",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            ctrlPresentacio.assignarRol(username,rolSeleccionat,enquestaId);
            ctrlPresentacio.mostrarVistaModificarEnquestaMenu(enquestaNom, enquestaId);
            ocultar();

        }catch(Exception e) {
            JOptionPane.showMessageDialog(null,
                    "ERROR un rol.",
                    "Error d'Assignació de Rol",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // --- Lògica de Navegació ---

    /**
     * Torna a la vista anterior sense aplicar canvis.
     */
    public void tornarEnrerePulsat() {
        // Tornem a la vista de modificació detallada
        ctrlPresentacio.mostrarVistaModificarEnquestaMenu(enquestaNom, enquestaId);
        ocultar();
    }
}