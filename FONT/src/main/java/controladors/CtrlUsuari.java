package controladors;

import Excepcions.ContrasenyaIncorrecte;
import Excepcions.UsuariJaExisteix;
import Excepcions.UsuariNoExisteix;
import domini.*;
import persistencia.*;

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
     * @return
     */
    public void crearUsuari(String username, String password) throws UsuariJaExisteix,IllegalArgumentException {
        ctrlPersistencia.crearUsuari(username, password);
    }

    //de moment no es fa servir
    public boolean existeixUsuari(String username){
        return ctrlPersistencia.existeixUsuari(username);
    }

    public Usuari getUsuari(String username) throws UsuariNoExisteix {
        return ctrlPersistencia.getUsuari(username);
    }

    /**
     * Delega a la persitència comprovar els requists per iniciar la sessió.
     * @param username Nom d'usuari de la persona que es vol identificar.
     * @param password Contrasenya de l'usuari.
     * @return Retorna l'usuari que vol iniciar sessió.
     */
    public Usuari iniciarSessio(String username, String password) throws IllegalArgumentException, ContrasenyaIncorrecte, UsuariNoExisteix {
        return ctrlPersistencia.getUsuari(username, password);
    }
}
