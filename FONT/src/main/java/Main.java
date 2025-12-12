import presentacio.Controladors.CtrlPresentacio;
import javax.swing.SwingUtilities;

/**
 * Classe principal de l’aplicació.
 * <p>
 * Conté el punt d’entrada ({@code main}) i s’encarrega d’iniciar
 * l’aplicació gràfica utilitzant el controlador de presentació.
 */
public class Main {
    /**
     * Constructor per defecte de la classe Main.
     */
    public Main() {}

    /**
     * Punt d’entrada de l’aplicació.
     * @param args arguments de línia de comandes (no utilitzats)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CtrlPresentacio.getInstance().arrancarAplicacion();
        });
    }
}
