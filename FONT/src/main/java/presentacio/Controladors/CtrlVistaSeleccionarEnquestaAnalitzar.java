package presentacio.Controladors;

import domini.tipusRol;
import presentacio.vistes.VistaMenu;
import presentacio.vistes.VistaSeleccionarEnquestaAnalitzar;
import dto.EnquestaDTO;

import java.util.List;
public class CtrlVistaSeleccionarEnquestaAnalitzar {
    private  CtrlPresentacio ctrlPresentacio;
    private  VistaSeleccionarEnquestaAnalitzar vista;
    private int crear; // sera 1 si s'ha de crear l'analisi. 0 si ja esta creat

    /**
     * Constructor.
     * @param ctrlPresentacio Referència al controlador de presentació principal.
     */
    public CtrlVistaSeleccionarEnquestaAnalitzar(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // Inicialització de la vista, passant-se a si mateix com a controlador
        this.vista = new VistaSeleccionarEnquestaAnalitzar(this);
    }

    /**
     * Mètode cridat per la vista per obtenir les enquestes disponibles per analitzar.
     * @return Una llista d'EnquestaDTO amb les enquestes analitzables.
     */
    public List<EnquestaDTO> obtenirEnquestesPerSeleccio() {
        // Delega la tasca al controlador de domini
        return ctrlPresentacio.obtenirenquestesxrol(tipusRol.CREADOR);
    }

    /**
     * Mètode cridat quan l'usuari prem el botó "Analitzar" d'una enquesta.
     * Inicia l'anàlisi i navega a la vista de resultats.
     * @param enquestaId L'ID de l'enquesta seleccionada.
     * @param enquestaNom El nom de l'enquesta seleccionada.
     */
    public void enquestaSeleccionadaPulsat(int enquestaId, String enquestaNom) {
        System.out.println("[CtrlAnalitzar] Enquesta seleccionada: '" + enquestaNom + "'. Iniciant anàlisi.");

        // 1. Ocultem la vista actual
        ocultar();
        switch(crear) {
            case 0:
                ctrlPresentacio.comprovarAnalisi(enquestaId);
                //ctrlPresentacio.getAnalisiFet(enquestaId);
                break;
            case 1: ctrlPresentacio.mostarVistaCrearAnalisi(enquestaId,enquestaNom);
            break;

        }
    }

    /**
     * Mètode cridat quan l'usuari prem el botó "Tornar Enrere".
     */
    public void tornarEnrerePulsat() {
        System.out.println("[CtrlAnalitzar] Tornant al Menú d'Anàlisi.");

        // 1. Ocultem la vista actual
        ocultar();

        // 2. Deleguem al controlador de presentació la navegació al menú d'anàlisi
        ctrlPresentacio.mostrarVistaMenuAnalisi();
    }

    public void arrancar(int i) {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vista == null) {
            this.vista = new VistaSeleccionarEnquestaAnalitzar(this);
        }
        this.crear = i;
        this.vista.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vista != null) {
            this.vista.ferInvisible();
        }
    }
}
