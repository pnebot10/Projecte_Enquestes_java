package presentacio;

import controladors.CtrlDomini;
/**
 * Controlador principal de la capa de presentació.
 * <p>
 * Aquesta classe s'encarrega de gestionar la interacció entre la interfície d'usuari
 * (vista o consola) i la lògica de negoci encapsulada al {@link CtrlDomini}.
 * <p>
 * Implementa el patró Singleton per assegurar que només hi hagi una instància
 * del controlador de presentació durant l'execució del programa.
 */

public class CtrlPresentacio {

    private static CtrlPresentacio singletonObject;
    private CtrlDomini ctrlDomini;

    /**
     * Constructora privada per evitar la creació directa d’instàncies.
     * <p>
     * Inicialitza els components necessaris de la capa de presentació.
     */
    private CtrlPresentacio() {
        // Codi per inicialitzar el controlador de presentació
        inicialitzar();
    }

    /**
     * Obté la instància única del controlador de presentació.
     * <p>
     * Si no existeix, la crea i la retorna. Si ja existeix, retorna
     * la mateixa instància creada prèviament.
     *
     * @return la instància única de {@code CtrlPresentacio}.
     */
    public static CtrlPresentacio getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlPresentacio();
        }
        return singletonObject;
    }

    /**
     * Inicialitza el controlador de domini associat a la capa de presentació.
     * <p>
     * Aquest mètode estableix la connexió amb {@link CtrlDomini}, que gestiona
     * la lògica del sistema i les operacions del domini.
     */
    public void inicialitzar() {
        ctrlDomini = CtrlDomini.getInstance();
    }
}
