package presentacio.Controladors;

import Excepcions.RolJaAssociat;
import Excepcions.UsuariNoExisteix;
import Excepcions.UsuariNoTePermis;
import dto.PreguntaDTO;
import presentacio.vistes.VistaModificarEnquesta;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
/**
 * Controlador de la vista de modificació d'enquestes.
 * <p>
 * Aquesta classe actua com a intermediària entre la capa de presentació
 * ({@link VistaModificarEnquesta}) i el controlador de presentació principal.
 * Gestiona totes les accions relacionades amb la modificació d'una enquesta:
 * canvi de títol i descripció, creació i esborrar de preguntes,
 * i assignació o desassignació de rols.
 * <p>
 * Implementa el patró Singleton per garantir una única instància activa.
 */
public class CtrlVistaModificarEnquesta {
    /** Instància singleton del controlador. */
    private static CtrlVistaModificarEnquesta ctrlVistaModificarEnquesta;
    /** Nom de l'enquesta actual. */
    private String enquestaNom;
    /** Identificador de l'enquesta actual. */
    private int idenquesta;
    /** Descripció de l'enquesta actual. */
    private String desc;
    /** Vista de modificació de l'enquesta gestionada per aquest controlador. */
    private VistaModificarEnquesta vistaModificarEnquestaMenu;

    /**
     Constructor.
     */
    private CtrlVistaModificarEnquesta() {}

    /**
     Retorna la instancia singleton del controlador, creant-la si no existeix.
     @return La instància singleton de CtrlVistaModificarEnquesta.
     */
    public static CtrlVistaModificarEnquesta getInstance() {
        if (ctrlVistaModificarEnquesta == null) {
            ctrlVistaModificarEnquesta = new CtrlVistaModificarEnquesta();
        }
        return ctrlVistaModificarEnquesta;
    }

    /**
     Inicialitza i fa visible la vista de modificació de l'enquesta.
     @param nomenq El nom de l'enquesta.
     @param idenq L'identificador de l'enquesta.
     @param desc La descripció de l'enquesta.
     */
    public void arrancar(String nomenq, int idenq, String desc) {
        if (this.vistaModificarEnquestaMenu == null) {
            this.vistaModificarEnquestaMenu = new VistaModificarEnquesta();
        }
        this.enquestaNom = nomenq;
        this.idenquesta = idenq;
        this.desc = desc;
        this.vistaModificarEnquestaMenu.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaModificarEnquestaMenu != null) {
            this.vistaModificarEnquestaMenu.ferInvisible();
        }
    }

    /**
     Gestiona l'acció de prémer el botó 'Tornar Enrere'.
     Oculta la vista actual i torna a la vista de llista d'enquestes.
     */
    public void tornarEnrerePulsat() {
        this.ocultar();
        CtrlPresentacio.getInstance().mostrarVistaModificarEnquesta();
    }


    /**
     Retorna el nom actual de l'enquesta que s'està modificant.
     @return El nom de l'enquesta.
     */
    public String getEnquestaNom() {
        return enquestaNom;
    }

    /**
     Gestiona l'acció de prémer el botó per assignar un rol a un usuari per a l'enquesta actual.
     Realitza validacions i crida al controlador de presentació.
     @param txtUsername El nom d'usuari a qui assignar el rol.
     @param cmbRol El rol a assignar (Lector, Editor, Propietari).
     */
    public void assignarRolPulsat(String txtUsername, String cmbRol) {
        if (txtUsername.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El nom d'usuari no pot estar buit.",
                    "Error d'Assignació de Rol",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!CtrlPresentacio.getInstance().esEntradaValida(txtUsername)) {
            JOptionPane.showMessageDialog(null,
                    "El nom d'usuari a qui li vols assignar el rol no pot contenir el caràcters invàlids. \n Caràcters invàlids : \\\\/:*?\"<>|",
                    "Caràcter no vàlid",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (cmbRol == null || cmbRol.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Has de seleccionar un rol.",
                    "Error d'Assignació de Rol",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            CtrlPresentacio.getInstance().assignarRol(txtUsername.toLowerCase(),cmbRol,idenquesta);
            JOptionPane.showMessageDialog(
                    null,
                    "El rol " + cmbRol + " s'ha assingat correctament a l'usuari "+ txtUsername+ ".",
                    "Rol assignat correctament",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }catch(RolJaAssociat e) {
            JOptionPane.showMessageDialog(null, "L'usuari ja té aquest rol", "Error d'Assignació de Rol", JOptionPane.ERROR_MESSAGE);
        } catch(UsuariNoExisteix e) {
            JOptionPane.showMessageDialog(null, "No existeix l'usuari "+ txtUsername, "Error d'Assignació de Rol", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error d'Assignació de Rol", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     Gestiona l'acció de prémer el botó per desassignar un rol a un usuari per a l'enquesta actual.
     Realitza validacions i crida al controlador de presentació.
     @param username El nom d'usuari a qui desassignar el rol.
     @param rol El rol a desassignar.
     */
    public void desassignarRolPulsat(String username, String rol) {
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nom d'usuari no pot estar buit.", "Error d'Assignació de Rol", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!CtrlPresentacio.getInstance().esEntradaValida(username)) {
            JOptionPane.showMessageDialog(null, "El nom d'usuari a qui li vols desassignar el rol no pot contenir caràcters invàlids\n Caràcters invàlids : \\\\/:*?\"<>|", "Caràcter no vàlid", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (rol == null || rol.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Has de seleccionar un rol.", "Error d'Assignació de Rol", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try{
            CtrlPresentacio.getInstance().desassignarRol(username.toLowerCase(),rol,idenquesta);
            JOptionPane.showMessageDialog(
                    null,
                    "El rol " + rol + " s'ha desassingat correctament a l'usuari "+ username+ ".",
                    "Rol assignat correctament",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch(UsuariNoTePermis e){
            JOptionPane.showMessageDialog(null, "No te aquest rol", "Error de desassignació de Rol", JOptionPane.ERROR_MESSAGE);
        } catch (UsuariNoExisteix e){
            JOptionPane.showMessageDialog(null, "No existeix l'usuari "+ username, "Error de desassignació de Rol", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     Gestiona l'acció de prémer el botó per crear una nova pregunta.
     Crida al controlador de presentació per afegir la pregunta a l'enquesta actual.
     @param tipus El tipus de pregunta (Ex: TEXT, OPCIO_MULTIPLE, etc.).
     @param textPregunta El text de la pregunta.
     @param opcions La llista d'opcions (buit si el tipus no ho requereix).
     @param esObligatoria Indica si la pregunta és obligatòria.
     */
    public void crearPreguntaPulsat(String tipus, String textPregunta, ArrayList<String> opcions,boolean esObligatoria) {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        CtrlPresentacio.getInstance().crearpregunta(tipus,textPregunta,opcions,esObligatoria);
    }

    /**
     Gestiona l'acció de prémer el botó per esborrar una pregunta de l'enquesta actual.
     Crida al controlador de presentació per eliminar la pregunta i recarrega la vista de detall.
     @param preguntaId L'identificador de la pregunta a esborrar.
     */
    public void esborrarPreguntaPulsat(int preguntaId) {
        System.out.println("--- CRIDA AL DOMINI ---");
        System.out.println("Esborrant la pregunta ID: " + preguntaId + " de l'enquesta");
        CtrlPresentacio.getInstance().esborrarpregunta(preguntaId );

        // Després d'esborrar, tornem a la vista anterior (Modificar Enquesta Detall)
        ocultar();
        CtrlPresentacio.getInstance().mostrarVistaModificarEnquestaMenu(this.enquestaNom,this.idenquesta,this.desc);
    }

    /**
     * Simula la crida al domini per obtenir les preguntes de l'enquesta actual.
     * @return Una llista de PreguntaDTO.
     */
    public List<PreguntaDTO> getPreguntesDeEnquestaActual() {
        // Aquesta lògica reemplaça la crida real a:
        return CtrlPresentacio.getInstance().getPreguntesDeEnquestaActual();

    }

    /**
     Gestiona l'acció de prémer el botó per modificar el títol de l'enquesta.
     Crida al controlador de presentació per persistir el canvi i recarrega la vista de detall.
     @param nouTitol El nou títol de l'enquesta.
     */
    public void modificarNomEnquestaPulsat(String nouTitol) {
        if (nouTitol == null || nouTitol.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El títol no pot estar buit.",
                    "Error de Canvi de Títol",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        CtrlPresentacio.getInstance().modificarTitol(nouTitol);
        this.enquestaNom = nouTitol;
        ocultar();
        CtrlPresentacio.getInstance().mostrarVistaModificarEnquestaMenu(enquestaNom, idenquesta,desc);
    }

    /**
     Retorna la descripció actual de l'enquesta.
     @return La descripció de l'enquesta.
     */
    public String getDescripcioActual() {
        return desc;
    }

    /**
     Gestiona l'acció de prémer el botó per aplicar el canvi de descripció de l'enquesta.
     Crida al controlador de presentació per persistir el canvi i actualitza la variable local 'desc'.
     @param text La nova descripció de l'enquesta.
     */
    public void aplicarCanviDescripcioPulsat(String text) {
        CtrlPresentacio.getInstance().assignarEnquestaActual(idenquesta);
        try {
            CtrlPresentacio.getInstance().modificarDesc(text);
            desc = text;
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error de Canvi de Descripció",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
    }

    /**
     * Comprova si l’usuari actual té permisos per gestionar rols de l'enquesta actual.
     * <p>
     * Aquest mètode delega la comprovació al controlador de presentació,
     * que s’encarrega de consultar el domini per validar els permisos.
     *
     * @return {@code true} si l’usuari actual pot gestionar rols de l’enquesta,
     *         {@code false} en cas contrari
     */
    public boolean potGestionarRols(){
        return CtrlPresentacio.getInstance().potEsborrarEnquesta(idenquesta);
    }
}

