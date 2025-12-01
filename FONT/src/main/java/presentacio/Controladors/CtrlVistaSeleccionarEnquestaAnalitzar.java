package presentacio.Controladors;

import domini.tipusRol;
import presentacio.vistes.VistaMenu;
import presentacio.vistes.VistaSeleccionarEnquestaAnalitzar;
import dto.EnquestaDTO;

import java.util.List;
public class CtrlVistaSeleccionarEnquestaAnalitzar {
    private  CtrlPresentacio ctrlPresentacion;
    private  VistaSeleccionarEnquestaAnalitzar vista;

    /**
     * Constructor.
     * @param ctrlPresentacion Referència al controlador de presentació principal.
     */
    public CtrlVistaSeleccionarEnquestaAnalitzar(CtrlPresentacio ctrlPresentacion) {
        this.ctrlPresentacion = ctrlPresentacion;
        // Inicialització de la vista, passant-se a si mateix com a controlador
        this.vista = new VistaSeleccionarEnquestaAnalitzar(this);
    }

    /**
     * Mètode cridat per la vista per obtenir les enquestes disponibles per analitzar.
     * @return Una llista d'EnquestaDTO amb les enquestes analitzables.
     */
    public List<EnquestaDTO> obtenirEnquestesPerSeleccio() {
        // Delega la tasca al controlador de domini
        return ctrlPresentacion.obtenirenquestesxrol(tipusRol.CREADOR);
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

        // 2. Iniciem l'anàlisi (delegant al domini)
       // ctrlDominio.analitzarEnquesta(enquestaId);

        // 3. Deleguem al controlador de presentació la navegació a la vista de resultats
        // Assumim l'existència d'una vista futura per mostrar els resultats
        //ctrlPresentacion.navegarAMostrarResultatsAnalisi(enquestaId, enquestaNom);
    }

    /**
     * Mètode cridat quan l'usuari prem el botó "Tornar Enrere".
     */
    public void tornarEnrerePulsat() {
        System.out.println("[CtrlAnalitzar] Tornant al Menú d'Anàlisi.");

        // 1. Ocultem la vista actual
        ocultar();

        // 2. Deleguem al controlador de presentació la navegació al menú d'anàlisi
        ctrlPresentacion.mostrarVistaMenuAnalisi();
    }

    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vista == null) {
            this.vista = new VistaSeleccionarEnquestaAnalitzar(this);
        }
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
