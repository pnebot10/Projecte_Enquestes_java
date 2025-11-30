package presentacio.Controladors;

import Excepcions.RolJaAssociat;
import Excepcions.UsuariJaExisteix;
import presentacio.vistes.VistaAssignarNomEnquesta;
import presentacio.vistes.VistaCrearEnquesta;

import javax.swing.*;

public class CtrlVistaAssignarNomEnquesta {

    private CtrlPresentacio ctrlPresentacio;
    private VistaAssignarNomEnquesta vistaAssignarNomEnquesta;

    public CtrlVistaAssignarNomEnquesta(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaAssignarNomEnquesta = new VistaAssignarNomEnquesta(this);
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaAssignarNomEnquesta == null) {
            this.vistaAssignarNomEnquesta = new VistaAssignarNomEnquesta(this);
        }
        this.vistaAssignarNomEnquesta.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaAssignarNomEnquesta != null) {
            this.vistaAssignarNomEnquesta.ferInvisible();
        }
    }

    public void crearEnquestaPulsat(String Nom, String Descripcio) {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        if (Nom.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this.vistaAssignarNomEnquesta,
                    "El nom d'enquesta no pot estar buit",
                    "Error de creacio",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Simulación de registro exitoso

        // En un caso real, aquí iría:
        try {
            ctrlPresentacio.crearenquestanova(Nom, Descripcio);
            // Éxito: mostrar mensaje de éxito y navegar
            JOptionPane.showMessageDialog(this.vistaAssignarNomEnquesta,
                    "Enquesta " + vistaAssignarNomEnquesta + " creat amb èxit!",
                    "Creacio Correcte",
                    JOptionPane.INFORMATION_MESSAGE);
            ocultar();
            ctrlPresentacio.mostrarVistaCrearPregunta();
            // Una vez creado, volvemos a la pantalla inicial o vamos a Iniciar Sesión.
        } catch (RolJaAssociat e) {
            // Fracaso: capturamos la excepción y mostramos el error en la vista
        }
        //
    }

    public void tornarEnrerePulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        this.ocultar();
        ctrlPresentacio.mostrarVistaCrearEnquesta();
    }
}

