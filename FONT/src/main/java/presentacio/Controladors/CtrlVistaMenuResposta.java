package presentacio.Controladors;

import presentacio.vistes.VistaMenu;
import presentacio.vistes.VistaMenuResposta;

/**
 * Controlador específic per a la vista del menú de gestió de respostes.
 * Aquesta classe gestiona les accions de navegació i prepara la selecció
 * de l'enquesta abans d'executar l'acció (respondre, esborrar, etc.).
 * Ja no requereix una enquesta seleccionada prèviament.
 */
public class CtrlVistaMenuResposta {

    private final CtrlPresentacio ctrlPresentacio;
    private VistaMenuResposta vistaMenuResposta;

    /**
     * Constructor.
     * @param ctrlPresentacio El controlador de presentació principal.
     */
    public CtrlVistaMenuResposta(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        this.vistaMenuResposta = new VistaMenuResposta(this);
    }
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaMenuResposta == null) {
            this.vistaMenuResposta = new VistaMenuResposta(this);
        }
        this.vistaMenuResposta.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaMenuResposta != null) {
            this.vistaMenuResposta.ferInvisible();
        }
    }


    /**
     * Acció per respondre l'enquesta.
     */
    public void respondreEnquestaPulsat() {
//        ctrlPresentacio.mostrarVistaSeleccionarEnquestaResp();
    }

    /**
     * Acció per esborrar una resposta existent.
     */
    public void esborrarRespostaPulsat() {
    }

    /**
     * Acció per modificar una resposta existent.
     */
    public void modificarRespostaPulsat() {
    }

    /**
     * Acció per importar una resposta.
     */
    public void importarRespostaPulsat() {
    }

    /**
     * Acció per exportar una resposta.
     */
    public void exportarRespostaPulsat() {
    }


    // --- Lògica de Navegació ---

    /**
     * Torna a la vista anterior (Menú Principal).
     */
    public void tornarEnrerePulsat() {
        // Tornem al Menú Principal
        System.out.println("Navegació: Tornant al Menú Principal.");
        // Assumim que CtrlPresentacio té un mètode per mostrar el menú principal
        ctrlPresentacio.mostrarVistaMenu();
        ocultar();
    }
}