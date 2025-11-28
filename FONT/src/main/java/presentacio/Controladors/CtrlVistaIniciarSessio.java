package presentacio.Controladors;

import Excepcions.*;
import presentacio.Controladors.CtrlPresentacio;
import presentacio.vistes.VistaCrearUsuari;
import presentacio.vistes.VistaIniciarSessio;


import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CtrlVistaIniciarSessio {

    private CtrlPresentacio ctrlPresentacio;
    private VistaIniciarSessio vistaIniciarSessio;

    /**
     * Constructor. Inicializa la vista y guarda la referencia al controlador de presentación.
     * @param ctrlPresentacio El controlador central de presentación.
     */
    public CtrlVistaIniciarSessio(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaIniciarSessio = new VistaIniciarSessio(this);
    }

    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaIniciarSessio == null) {
            this.vistaIniciarSessio = new VistaIniciarSessio(this);
        }
        this.vistaIniciarSessio.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaIniciarSessio != null) {
            this.vistaIniciarSessio.ferInvisible();
        }
    }

    public void iniciarsessiopulsat (String nomUsuari, String contrasenya) {
        // Lógica de validación básica
        if (nomUsuari.isEmpty() || contrasenya.isEmpty()) {
            JOptionPane.showMessageDialog(this.vistaIniciarSessio,
                    "El nom d'usuari i la contrasenya no poden estar buits.",
                    "Error de Registre",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }


        // En un caso real, aquí iría:
        try {
            ctrlPresentacio.iniciarsessio(nomUsuari, contrasenya);
            // Éxito: mostrar mensaje de éxito y navegar
            JOptionPane.showMessageDialog(this.vistaIniciarSessio,
                    "Usuari " + nomUsuari + " Iniciat amb exit!!!",
                    "LOGIN  Correcte",
                    JOptionPane.INFORMATION_MESSAGE);

            // Una vez creado, volvemos a la pantalla inicial o vamos a Iniciar Sesión.
            ctrlPresentacio.mostrarVistaMenu();

        } catch (ContrasenyaIncorrecte | UsuariNoExisteix | IllegalArgumentException e) {
            // Fracaso: capturamos la excepción y mostramos el error en la vista
            vistaIniciarSessio.mostrarError("ERROR: Hi ha algun error amb el nom d'usuari o a la contrasenya");
        }
        //ctrlPresentacio.crearUsuari(nomUsuari, contrasenya);

    }

    /**
     * Lógica para el botón "TORNAR ENRERE".
     * Solicita al CtrlPresentacio central que regrese a la Pantalla Inicial.
     */
    public void tornarPulsat() {
        System.out.println("CtrlVistaCrearUsuari: Solicitant tornar a la Pantalla Inicial.");

        // 1. Ocultamos esta vista
        this.ocultar();

        // 2. Pedimos al controlador central que muestre la vista inicial
        this.ctrlPresentacio.mostrarVistaPantInicial();
    }

}