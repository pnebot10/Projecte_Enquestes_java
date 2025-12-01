package presentacio.Controladors;

import domini.tipusRol;
import dto.EnquestaDTO;
import presentacio.vistes.VistaSeleccionarEnquestaResp;

import java.util.ArrayList;
import java.util.List;

/**
 * Controlador específic per gestionar la selecció d'una enquesta
 * abans de procedir a la gestió de les seves respostes (Respondre, Esborrar, Modificar...).
 */
public class CtrlVistaSeleccionarEnquestaResp {
    private final CtrlPresentacio ctrlPresentacio;
    private VistaSeleccionarEnquestaResp vistaSeleccionarEnquesta;

    /**
     * Constructor.
     * @param ctrlPresentacio El controlador de presentació principal.
     */
    public CtrlVistaSeleccionarEnquestaResp(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista rep 'this' (el controlador) per gestionar les seves accions
        this.vistaSeleccionarEnquesta = new VistaSeleccionarEnquestaResp(this);
    }

    /**
     * Fa visible la vista.
     */
    public void arrancar() {
        // Inicialitza la vista si no existeix i es passa a si mateix com a controlador
        if (this.vistaSeleccionarEnquesta == null) {
            this.vistaSeleccionarEnquesta = new VistaSeleccionarEnquestaResp(this);
        }
        this.vistaSeleccionarEnquesta.ferVisible();
    }

    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaSeleccionarEnquesta != null) {
            this.vistaSeleccionarEnquesta.ferInvisible();
        }
    }

    /**
     * Acció a executar quan es prem "Tornar Enrere".
     */
    public void tornarEnrerePulsat() {
        this.ocultar();
        // Torna al menú de gestió d'enquestes (consistent amb el patró Modificació)
        ctrlPresentacio.mostrarVistaEnquestes();

    }

    /**
     * Acció a executar quan es prem "Seleccionar" en una enquesta.
     * @param idenq ID de l'enquesta seleccionada.
     * @param nomenq Nom de l'enquesta seleccionada.
     */
    public void enquestaSeleccionadaPulsat(int idenq, String nomenq) {
        this.ocultar();
        // Va al menú de Resposta específic per a l'enquesta seleccionada
        ctrlPresentacio.mostrarVistaRespondrePregunta(idenq,nomenq);
    }

    /**
     * Obté la llista d'enquestes disponibles per a la gestió de respostes.
     * S'assumeix que només es poden gestionar respostes d'enquestes on l'usuari és CREADOR.
     * En un entorn real, caldria comprovar si l'usuari pot veure les respostes (p. ex., rol CREADOR o superior).
     * @return Llista d'EnquestaDTO.
     */
    public List<EnquestaDTO> obtenirEnquestesPerSeleccio() {
        try {
            // Assumim que només els CREADORS poden gestionar les respostes de les seves enquestes.
            // Si es volguessin totes les enquestes obertes per a RESPONDRE, s'utilitzaria un altre rol.
            return ctrlPresentacio.obtenirenquestesxrol(tipusRol.RESPONENT);
        } catch (Exception ex) {

            System.err.println("Error al carregar enquestes per a gestió de resposta: " + ex.getMessage());
        }
        return new ArrayList<>();
    }
}