package presentacio.Controladors;

import presentacio.vistes.VistaCanviarTitol;
import presentacio.vistes.VistaEsborrarPregunta;

import javax.swing.JOptionPane; // Per a mostrar missatges d'èxit/error

/**
 * Controlador específic per a la vista de canvi de títol d'una enquesta.
 */
public class CtrlVistaCanviarTitol {

    private  CtrlPresentacio ctrlPresentacio;
    private  int enquestaId;
    private String enquestaNomActual; // Utilitzem String ja que el títol pot canviar
    private VistaCanviarTitol vistaCanviarTitol;
    /**
     * Constructor.
     * @param ctrlPresentacio El controlador de presentació principal.
     * @param enquestaId L'ID de l'enquesta a modificar.
     * @param enquestaNomActual El nom actual de l'enquesta (per precàrrega).
     */
    public CtrlVistaCanviarTitol(CtrlPresentacio ctrlPresentacio, int enquestaId, String enquestaNomActual) {
        this.ctrlPresentacio = ctrlPresentacio;
        this.enquestaId = enquestaId;
        this.enquestaNomActual = enquestaNomActual;
        this.vistaCanviarTitol = new VistaCanviarTitol(this);
    }

    // --- Getters per a la Vista ---

    /**
     * Obté el nom actual de l'enquesta per mostrar-lo al camp de text.
     */
    public String getEnquestaNomActual() {
        // En un entorn real, aquesta crida aniria al Domini per obtenir l'últim nom.
        return enquestaNomActual;
    }
    public void arrancar(String nomenq, int idenquesta) {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaCanviarTitol == null) {
            this.vistaCanviarTitol = new VistaCanviarTitol(this);
        }
        this.enquestaNomActual = nomenq;
        this.enquestaId = idenquesta;
        this.vistaCanviarTitol.ferVisible();
    }
    // --- Lògica d'Accions ---

    /**
     * Executa el canvi de títol de l'enquesta.
     * @param nouTitol El nou títol introduït per l'usuari.
     */
    public void aplicarCanviPulsat(String nouTitol) {
        if (nouTitol == null || nouTitol.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El títol no pot estar buit.",
                    "Error de Canvi de Títol",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }



        ctrlPresentacio.modificarTitol(nouTitol);

        // 3. Tornem a la vista de modificació detallada, passant el nou nom
        ocultar();
        ctrlPresentacio.mostrarVistaModificarEnquestaMenu(enquestaNomActual, enquestaId);
    }
    public void ocultar() {
        if (this.vistaCanviarTitol != null) {
            this.vistaCanviarTitol.ferInvisible();
        }
    }
    // --- Lògica de Navegació ---

    /**
     * Torna a la vista anterior sense aplicar canvis.
     */
    public void tornarEnrerePulsat() {
        this.ocultar();
        // Tornem a la vista de modificació detallada amb el nom actual
        ctrlPresentacio.mostrarVistaModificarEnquestaMenu(enquestaNomActual, enquestaId);
    }
}
