package controladors;

import Excepcions.*;
import domini.*;
import dto.EnquestaDTO;
import persistencia.*;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Controlador central de la lògica d'usuaris en el sistema d'enquestes.
 */
public class CtrlUsuari {
    /**
     * Instància única del controlador usuari (patró Singleton).
     */
    private static CtrlUsuari singletonObject;
    /**
     * Instància de l'usuari que ha iniciat sessió actualment al sistema.
     */
    private Usuari usuariActual;
    /**
     * Path base on guardar a pèrsistència.
     */
    private static String basePath;


    /**
     * Retorna la instància única de CtrlUsuari. Si encara no s'ha creat, la inicialitza.
     * Aquesta funció implementa el patró Singleton per garantir que només hi hagi una instància de CtrlUsuari.
     * @param basePathNou el path base on està assignada la persistència.
     *  @return La instància única de CtrlUsuari.
     */
    public static CtrlUsuari getInstance(String basePathNou){
        if (singletonObject == null) {
            singletonObject = new CtrlUsuari();
        }
        CtrlUsuari.basePath = basePathNou;
        return singletonObject;
    }

    /**
     * Constructor privat de CtrlUsuari.
     */
    private CtrlUsuari(){}

    /**
     * Retorna l'usuari que està utilitzant el sistema i té la sessió iniciada.
     *
     * @return l'usuari actual que te la sessió iniciada
     */
    public Usuari getUsuariActual() {
        return usuariActual;
    }

    /**
     * Retorna el nomusuari que està utilitzant el sistema i té la sessió iniciada.
     *
     * @return l'username de l'usuariactual que té la sessió iniciada
     */
    public String getNomusuariActual() {return usuariActual.getUsername();}

    /**
     * Delega a la persitència per crear l'usuari i comprovar les credencials correctes.
     * @param username Nom d'usuari de la persona que es vol identificar.
     * @param password Contrasenya de l'usuari.
     * @throws UsuariJaExisteix Si l'usuari ja existeix al sistema.
     * @throws IllegalArgumentException Si la informació proporcionada és buida o no vàlida.
     * @throws IOException si es produeix algun error d’entrada/sortida.

     */
    public void crearUsuari(String username, String password) throws UsuariJaExisteix, IllegalArgumentException, IOException {
        CtrlPersistencia.getInstance(basePath).crearUsuari(username, password);
    }

    /**
     * Obté l'usuari especificat pel seu nom d'usuari.
     *
     * @param username Nom d'usuari que es vol consultar.
     * @return Objecte {@link Usuari} associat al nom d'usuari.
     * @throws UsuariNoExisteix Si l'usuari no existeix en persistència.
     * @throws IOException si es produeix algun error d’entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix,
     */
    public Usuari getUsuari(String username) throws UsuariNoExisteix, IOException, EnquestaNoExisteix {
        return CtrlPersistencia.getInstance(basePath).getUsuari(username);
    }

    /**
     * Inicia la sessió de l'usuari comprovant les credencials amb la capa de persistència.
     *
     * @param username Nom d'usuari.
     * @param password Contrasenya.
     *
     * @throws IllegalArgumentException Si els valors són invàlids.
     * @throws ContrasenyaIncorrecte Si la contrasenya no és correcta.
     * @throws UsuariNoExisteix Si l'usuari no existeix.
     * @throws IOException si es produeix algun error d’entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     */
    public void iniciarSessio(String username, String password) throws UsuariNoExisteix, IOException, ContrasenyaIncorrecte, EnquestaNoExisteix {
        usuariActual = CtrlPersistencia.getInstance(basePath).getUsuari(username, password);
    }

    /**
     * Se li assigna a un usuari un rol determinat dins d'una enquesta
     *
     *
     * @param usrol El nom d'usuari al que se li assigna el rol
     * @param rolSeleccionat El rol que tindrà usrol dins l'enquesta
     * @param enq Enquesta en la que se li assigna el rol a l'usuari usrol
     * @throws IllegalArgumentException Si el paràmetre passat és buit o invàlid
     * @throws UsuariNoExisteix L'usuari usrol no existeix
     * @throws RolJaAssociat Usrol ja té el rolSeleccionat a l'enquesta
     *
     */
    public void assignarRol (String usrol, tipusRol rolSeleccionat, EnquestaDTO enq) throws IllegalArgumentException, UsuariNoExisteix, RolJaAssociat, EnquestaNoExisteix, ErrorEnFitxers {
        if (usuariActual.getUsername().equals(usrol)) {
            throw new IllegalArgumentException("L'usuari creador de l'enquesta no es pot assignar un rol a si mateix");
        }
        ArrayList<Rol> rolsusuari = usuariActual.getRols();
        Enquesta enquestaact = null;
        for (Rol r : rolsusuari) { //no cal comprovar q sigui creador, es comprova al domini
            if (r.getEnquesta().getId() == enq.getId()) {
                enquestaact = r.getEnquesta();
                break;
            }
        }
        if (enquestaact == null) {
            throw new EnquestaNoExisteix("");
        }
        try {
            CtrlPersistencia.getInstance(basePath).assignarRol(usrol, rolSeleccionat, enquestaact.getId());
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Es desassigna el rol de responent d'un usuari dins d'una enquesta.
     *
     *
     * @param usrol El nom d'usuari al que se li desassigna el rol.
     * @param rolSeleccionat rol que es vol desassignar a l'usuari usrol i enquesta enq.
     * @param enq Enquesta en la que se li desassigna el rol a l'usuari usrol.
     * @throws EnquestaNoExisteix L'enquesta enq no existeix.
     * @throws UsuariNoTePermis El permis que vols desassociar no existeix.
     * @throws UsuariNoExisteix quan l'usuari que es vol desassignar no existeix.
     */
    public void desassignarRol (String usrol,tipusRol rolSeleccionat, EnquestaDTO enq) throws EnquestaNoExisteix, UsuariNoTePermis, UsuariNoExisteix, ErrorEnFitxers {
        if (!CtrlPersistencia.getInstance(basePath).existeixUsuari(usrol)) throw new UsuariNoExisteix(usrol);
        Enquesta enquestaact = null;
        ArrayList<Rol> rolsusuari = usuariActual.getRols();
        for (Rol r : rolsusuari) { //no cal comprovar q sigui creador, es comprova al domini
            if (r.getEnquesta().getId() == enq.getId()) {
                enquestaact = r.getEnquesta();
                break;
            }
        }
        if (enquestaact == null) {
            throw new EnquestaNoExisteix("");
        }

        try {
            CtrlPersistencia.getInstance(basePath).desassignarRol(usrol, enq.getId(), rolSeleccionat);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }


    /**
     * Es tanca la sessió que estava oberta actualment
     */
    public void tancarSessio() {
        usuariActual = null;
    }
}
