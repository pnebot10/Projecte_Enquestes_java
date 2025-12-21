package presentacio.Controladors;

import Excepcions.NoExisteixTipusPregunta;
import Excepcions.NoTeCapPlantilla;
import Excepcions.PreguntaIncompleta;
import Excepcions.PreguntaJaExisteix;
import domini.tipusRol;
import dto.EnquestaDTO;
import presentacio.vistes.VistaEnquestes;
import presentacio.vistes.VistaModificarEnquesta;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Controlador de la vista de gestió d'enquestes.
 * <p>
 * Aquesta classe s'encarrega de gestionar les interaccions entre la
 * {@link VistaEnquestes} i el controlador de presentació. Controla
 * les accions relacionades amb la creació, eliminació, modificació, importació, exportació
 * i visualització d'enquestes.
 * <p>
 * Implementa el patró Singleton per garantir que només existeixi
 * una instància d'aquest controlador durant l'execució de l'aplicació.
 */
public class CtrlVistaEnquestes {
    /** Instància de la vista d'enquestes gestionada per aquest controlador. */
    private VistaEnquestes vistaEnquestes;
    /** Instància singleton del controlador. */
    private static CtrlVistaEnquestes ctrlVistaEnquestes;
    /** Instància de la vista de modificar enquesta gestionada per aquest controlador. */
    private VistaModificarEnquesta vistaModificarEnquesta;
    /**
     Constructor del controlador.
     */
    private CtrlVistaEnquestes() {}

    /**
     * Controlador de la VistaEnquestes.
     * Gestiona les interaccions de l'usuari amb la llista d'enquestes, incloent-hi la visualització,
     * selecció per a modificació, esborrament, importació, exportació i creació de noves enquestes.
     */

    /**
     Retorna la instancia singleton del controlador, creant-la si no existeix.
     @return La instància singleton de CtrlVistaEnquestes.
     */
    public static CtrlVistaEnquestes getInstance() {
        if (ctrlVistaEnquestes == null) {
            ctrlVistaEnquestes = new CtrlVistaEnquestes();
        }
        return ctrlVistaEnquestes;
    }


    /**

     Fa visible la vista de gestió d'enquestes.
     */
    public void arrancar() {
        if (this.vistaEnquestes == null) {
            this.vistaEnquestes = new VistaEnquestes();
        }
        if (this.vistaModificarEnquesta == null) {
            this.vistaModificarEnquesta = new VistaModificarEnquesta();
        }
        this.vistaEnquestes.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaEnquestes != null) {
            this.vistaEnquestes.ferInvisible();
        }
    }

    /**

     Gestiona l'acció de prémer el botó 'Tornar Enrere'.

     Oculta la vista actual i mostra la vista del menú principal.
     */

    public void tornarEnrerePulsat() {
        this.ocultar();
        CtrlPresentacio.getInstance().mostrarVistaMenu();
    }

    /**

     Gestiona la selecció d'una enquesta per a la seva modificació.

     Obre la vista de modificació detallada de l'enquesta.

     @param idenq L'identificador de l'enquesta seleccionada.

     @param nomenq El nom de l'enquesta seleccionada.

     @param desc La descripció de l'enquesta seleccionada.
     */

    public void enquestaSeleccionadaPulsat(int idenq, String nomenq, String desc) {
        CtrlPresentacio.getInstance().mostrarVistaModificarEnquestaMenu(nomenq, idenq,desc);
    }

    /**

     Obté la llista d'enquestes on l'usuari actual té rol de MODIFICADOR o superior.

     Aquesta llista s'utilitza per a la visualització i selecció a la vista.

     @return Una llista d'objectes EnquestaDTO. Retorna una llista buida en cas d'error.
     */
    public List<EnquestaDTO> obtenirEnquestesPerSeleccio() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        try {
            return CtrlPresentacio.getInstance().obtenirenquestesxrol(tipusRol.MODIFICADOR);

        }
        catch (Exception ex) {
            //vistaSeleccionarEnquesta.mostrarError("ERROR: El nombre de usuario ya existe. Por favor, elige otro.");

        }
    return new ArrayList<>();
    }


    /**

     Gestiona l'acció d'esborrar una enquesta.

     @param id L'identificador de l'enquesta a esborrar.

     @param nom El nom de l'enquesta a esborrar.
     */

    public void enquestaEsborrarPulsat(int id, String nom) {
        CtrlPresentacio.getInstance().esborrarenquesta(nom, id);

    }


    /**

     Inicia el flux per crear una nova enquesta a partir d'una plantilla.

     Obté les plantilles disponibles de l'usuari i canvia el mode de la vista.
     */
    public void crearDesDePlantillaPulsat() {
        try {
            ArrayList<EnquestaDTO> plantilles = CtrlPresentacio.getInstance().getPlantillesUsuari();
            vistaEnquestes.activarModeSeleccionarPlantilla(plantilles);
        } catch (NoTeCapPlantilla e) {
            JOptionPane.showMessageDialog(
                    null,
                    "No tens cap plantilla disponible.",
                    "Informació",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    /**

     Gestiona la importació d'una enquesta des d'un fitxer.

     @param fitxer El fitxer que conté l'enquesta a importar.

     @throws NoExisteixTipusPregunta Si el tipus de pregunta al fitxer no existeix.

     @throws IllegalArgumentException Si el format del fitxer és incorrecte.

     @throws PreguntaIncompleta Si la pregunta al fitxer és incompleta.

     @throws PreguntaJaExisteix Si la pregunta ja existeix a l'enquesta.

     @throws IOException Si hi ha un error de lectura/escriptura.
     */

    public void importarEnquestaPulsat(File fitxer)throws NoExisteixTipusPregunta, IllegalArgumentException, PreguntaIncompleta, PreguntaJaExisteix, IOException {
        CtrlPresentacio.getInstance().importarEnquesta(fitxer);
    }

    /**

     Gestiona l'exportació de l'enquesta seleccionada a un fitxer.

     @param id L'identificador de l'enquesta a exportar.

     @param nom El nom de l'enquesta.

     @param directori El directori de destí.

     @param fitxer El nom del fitxer de sortida.
     */
    public void exportarEnquestaPulsat(int id, String nom, String directori, String fitxer) {
        if (!CtrlPresentacio.getInstance().esEntradaValida(fitxer)) {
            JOptionPane.showMessageDialog(
                    null,
                    "El nom del fitxer conté algún caràcter invàlid \n Caràcters invàlids : \\\\/:*?\"<>|",
                    "Caràcter no vàlid",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        CtrlPresentacio.getInstance().exportarEnquesta(id, nom, directori, fitxer);
    }

    /**

     Gestiona la selecció d'una plantilla per crear una nova enquesta.

     @param idEnquesta L'identificador de la plantilla seleccionada.
     */

    public void plantillaSeleccionadaPulsat(int idEnquesta){
        CtrlPresentacio.getInstance().crearEnquestaplantilla(idEnquesta);
    }

    /**

     Gestiona la creació d'una enquesta completament nova i buida.

     @param nom El nom de la nova enquesta.

     @param descripcio La descripció de la nova enquesta.
     */
    public void crearNovaEnquesta(String nom, String descripcio) {
        CtrlPresentacio.getInstance().crearenquestanova(nom, descripcio);
        vistaEnquestes.ferInvisible();
        CtrlVistaModificarEnquesta.getInstance().arrancar(nom,CtrlPresentacio.getInstance().getEnquestaActual().getId(), descripcio);
        vistaModificarEnquesta.mostrarCard("CARD_CREAR_PREGUNTA");
    }

    /**
     * Comprova si l’usuari actual té permisos per esborrar una enquesta concreta.
     * <p>
     * Aquest mètode delega la comprovació al controlador de presentació,
     * que s’encarrega de consultar el domini per validar els permisos.
     *
     * @param idE identificador de l’enquesta que es vol comprovar
     * @return {@code true} si l’usuari actual pot esborrar l’enquesta,
     *         {@code false} en cas contrari
     */
    public boolean potEsborrarEnquesta(int idE){
        return CtrlPresentacio.getInstance().potEsborrarEnquesta(idE);
    }
}

