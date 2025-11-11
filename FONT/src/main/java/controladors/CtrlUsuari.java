package controladors;

import Excepcions.ContrasenyaIncorrecte;
import Excepcions.UsuariJaExisteix;
import Excepcions.UsuariNoExisteix;
import domini.*;
import persistencia.*;
/**
 * Controlador central de la lògica d'usuaris en el sistema d'enquestes.
 */
public class CtrlUsuari {

    private static CtrlUsuari singletonObject;
    private static CtrlPersistencia ctrlPersistencia;

    /**
     * Retorna la instància única de CtrlUsuari. Si encara no s'ha creat, la inicialitza.
     * Aquesta funció implementa el patró Singleton per garantir que només hi hagi una instància de CtrlUsuari.
     * @return La instància única de CtrlUsuari.
     */
    public static CtrlUsuari getInstance(){
        if (singletonObject == null) {
            singletonObject = new CtrlUsuari();
            ctrlPersistencia = CtrlPersistencia.getInstance();
        }
        return singletonObject;
    }

    /**
     * Constructor privat de CtrlUsuari.
     */
    private CtrlUsuari(){};

    /**
     * Delega a la persitència per crear l'usuari i comprovar les credencials correctes.
     * @param username Nom d'usuari de la persona que es vol identificar.
     * @param password Contrasenya de l'usuari.
     * @throws UsuariJaExisteix Si l'usuari ja existeix al sistema.
     * @throws IllegalArgumentException Si la informació proporcionada és buida o no vàlida.

     */
    public void crearUsuari(String username, String password) throws UsuariJaExisteix,IllegalArgumentException {
        ctrlPersistencia.crearUsuari(username, password);
    }

    //de moment no es fa servir
    /**
     * Comprova si un usuari existeix al sistema (no emprat actualment).
     *
     * @param username Nom d'usuari a consultar.
     * @return true si existeix, false altrament.
     */
    public boolean existeixUsuari(String username){
        return ctrlPersistencia.existeixUsuari(username);
    }

    /**
     * Obté l'usuari especificat pel seu nom d'usuari.
     *
     * @param username Nom d'usuari que es vol consultar.
     * @return Objecte {@link Usuari} associat al nom d'usuari.
     * @throws UsuariNoExisteix Si l'usuari no existeix en persistència.
     */
    public Usuari getUsuari(String username) throws UsuariNoExisteix {
        return ctrlPersistencia.getUsuari(username);
    }

    /**
     * Inicia la sessió de l'usuari comprovant les credencials amb la capa de persistència.
     *
     * @param username Nom d'usuari.
     * @param password Contrasenya.
     * @return L'usuari si s'ha iniciat sessió correctament
     * @throws IllegalArgumentException Si els valors són invàlids.
     * @throws ContrasenyaIncorrecte Si la contrasenya no és correcta.
     * @throws UsuariNoExisteix Si l'usuari no existeix.
     */
    public Usuari iniciarSessio(String username, String password) throws IllegalArgumentException, ContrasenyaIncorrecte, UsuariNoExisteix {
        return ctrlPersistencia.getUsuari(username, password);
    }
}
