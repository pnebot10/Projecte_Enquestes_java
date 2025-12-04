package presentacio.Controladors;

import Excepcions.UsuariNoExisteix;
import Excepcions.UsuariNoTePermis;
import dto.PreguntaDTO;
import presentacio.vistes.VistaModificarEnquesta;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class CtrlVistaModificarEnquesta {

    private  CtrlPresentacio ctrlPresentacio;
    private  String enquestaNom;
    private int idenquesta;
    private String desc;// Nom de l'enquesta
    private VistaModificarEnquesta vistaModificarEnquestaMenu;
    /**
     * Constructor.
     * @param ctrlPresentacio El controlador de presentació principal.

     * @param enquestaNom El nom de l'enquesta a modificar (per mostrar al títol).
     */
    public CtrlVistaModificarEnquesta(CtrlPresentacio ctrlPresentacio, String enquestaNom, int idenquesta, String desc) {
        this.ctrlPresentacio = ctrlPresentacio;
        this.enquestaNom = enquestaNom;
        this.idenquesta = idenquesta;
        this.vistaModificarEnquestaMenu = new VistaModificarEnquesta(this);
        this.desc = desc;
    }

    public void arrancar(String nomenq, int idenq, String desc) {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaModificarEnquestaMenu == null) {
            this.vistaModificarEnquestaMenu = new VistaModificarEnquesta(this);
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
    public void tornarEnrerePulsat() {
        this.ocultar();
        ctrlPresentacio.mostrarVistaModificarEnquesta();
    }
    // --- Getters per a la Vista ---

    public String getEnquestaNom() {
        return enquestaNom;
    }

    public void assignarRolPulsat(String txtUsername, String cmbRol) {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        if (txtUsername.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El nom d'usuari no pot estar buit.",
                    "Error d'Assignació de Rol",
                    JOptionPane.ERROR_MESSAGE);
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
            ctrlPresentacio.assignarRol(txtUsername,cmbRol,idenquesta);
//            ctrlPresentacio.mostrarVistaModificarEnquestaMenu(enquestaNom, enquestaId);

        }catch(Exception e) {
            JOptionPane.showMessageDialog(null,
                    "ERROR un rol.",
                    "Error d'Assignació de Rol",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    public void desassignarRolPulsat(String username, String rol) {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El nom d'usuari no pot estar buit.",
                    "Error d'Assignació de Rol",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (rol == null || rol.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Has de seleccionar un rol.",
                    "Error d'Assignació de Rol",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try{
            ctrlPresentacio.desassignarRol(username,rol,idenquesta);


        }
        catch(UsuariNoTePermis e){
            JOptionPane.showMessageDialog(null,
                    "NO TE PERMIS",
                    "Error d'Assignació de Rol",
                    JOptionPane.ERROR_MESSAGE);
        }
        catch (UsuariNoExisteix e){
            JOptionPane.showMessageDialog(null,
                    "NO EXISTE",
                    "Error d'Assignació de Rol",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public void crearPreguntaPulsat(String tipus, String textPregunta, ArrayList<String> opcions,boolean esObligatoria) {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.crearpregunta(tipus,textPregunta,opcions,esObligatoria);
    }
    public void esborrarPreguntaPulsat(int preguntaId, String question) {
        // En una aplicació real, aquí es faria la crida al Domini:
        // ctrlPresentacio.getCtrlDomini().esborrarPregunta(enquestaId, preguntaId);

        System.out.println("--- CRIDA AL DOMINI ---");
        System.out.println("Esborrant la pregunta ID: " + preguntaId + " de l'enquesta");
        ctrlPresentacio.esborrarpregunta(question, preguntaId );

        // Després d'esborrar, tornem a la vista anterior (Modificar Enquesta Detall)
        ocultar();
        ctrlPresentacio.mostrarVistaModificarEnquestaMenu(this.enquestaNom,this.idenquesta,this.desc);
    }
    /**
     * Simula la crida al domini per obtenir les preguntes de l'enquesta actual.
     * @return Una llista de PreguntaDTO.
     */
    public List<PreguntaDTO> getPreguntesDeEnquestaActual() {
        // Aquesta lògica reemplaça la crida real a:
        return ctrlPresentacio.getPreguntesDeEnquestaActual();

    }

    public void modificarNomEnquestaPulsat(String nouTitol) {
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
        ctrlPresentacio.mostrarVistaModificarEnquestaMenu(enquestaNom, idenquesta,desc);
    }

    public String getDescripcioActual() {
        return desc;
    }

    public void aplicarCanviDescripcioPulsat(String text) {
        if (text == null || text.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La descripció no pot estar buida.",
                    "Error de Canvi de Descripció",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        ctrlPresentacio.assignarEnquestaActual(idenquesta);
        try {
            ctrlPresentacio.modificarDesc(text);
            desc = text;
        }
        catch (Exception e) {

        }

    }
}

