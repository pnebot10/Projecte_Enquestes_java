package presentacio.Controladors;

import presentacio.vistes.VistaCanviarDescripcio;
import presentacio.vistes.VistaCanviarTitol;

import javax.swing.JOptionPane;

/**
 * Controlador específic per a la vista de canvi de descripció d'una enquesta.
 */
public class CtrlVistaCanviarDescripcio {

    private  CtrlPresentacio ctrlPresentacio;
    private  int enquestaId;
    private String enquestaNom; // El nom de l'enquesta (per referència)
    private String descripcioActual;
    private VistaCanviarDescripcio vistaCanviarDescripcio;
    /**
     * Constructor.
     * @param ctrlPresentacio El controlador de presentació principal.
     * @param enquestaId L'ID de l'enquesta a modificar.
     * @param enquestaNom El nom de l'enquesta.
     * @param descripcioActual La descripció actual de l'enquesta (per precàrrega).
     */
    public CtrlVistaCanviarDescripcio(CtrlPresentacio ctrlPresentacio, int enquestaId, String enquestaNom, String descripcioActual) {
        this.ctrlPresentacio = ctrlPresentacio;
        this.enquestaId = enquestaId;
        this.enquestaNom = enquestaNom;
        this.descripcioActual = descripcioActual;
        this.vistaCanviarDescripcio = new VistaCanviarDescripcio(this);
    }

    // --- Getters per a la Vista ---

    /**
     * Obté el nom de l'enquesta (per al títol de la finestra).
     */
    public String getEnquestaNom() {
        return enquestaNom;
    }

    /**
     * Obté la descripció actual de l'enquesta per precàrrega.
     */
    public String getDescripcioActual() {
        // En un entorn real, aquesta crida aniria al Domini per obtenir la descripció més recent.
        return descripcioActual;
    }

    // --- Lògica d'Accions ---

    /**
     * Executa el canvi de descripció de l'enquesta.
     * @param novaDescripcio La nova descripció introduïda per l'usuari.
     */
    public void aplicarCanviPulsat(String novaDescripcio) {
        if (novaDescripcio == null || novaDescripcio.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La descripció no pot estar buida.",
                    "Error de Canvi de Descripció",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }


        ctrlPresentacio.modificarDesc(novaDescripcio);
        ocultar();
        ctrlPresentacio.mostrarVistaModificarEnquestaMenu(enquestaNom, enquestaId);
    }
    public void ocultar() {
        if (this.vistaCanviarDescripcio != null) {
            this.vistaCanviarDescripcio.ferInvisible();
        }
    }

    public void arrancar(String nomenq, int idenquesta) {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaCanviarDescripcio == null) {
            this.vistaCanviarDescripcio = new VistaCanviarDescripcio(this);
        }
        this.enquestaNom = nomenq;
        this.enquestaId = idenquesta;
        this.vistaCanviarDescripcio.ferVisible();
    }
    // --- Lògica de Navegació ---

    /**
     * Torna a la vista anterior sense aplicar canvis.
     */
    public void tornarEnrerePulsat() {
        // Tornem a la vista de modificació detallada amb el nom actual
        this.ocultar();
        ctrlPresentacio.mostrarVistaModificarEnquestaMenu(enquestaNom, enquestaId);
    }
}
