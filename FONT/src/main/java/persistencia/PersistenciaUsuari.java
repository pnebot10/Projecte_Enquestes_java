package persistencia;

import Excepcions.*;
import com.google.gson.Gson;

import domini.Usuari;
import domini.tipusRol;
import dto.DTOconverter;
import dto.UsuariDTO;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

/**
 * Classe encarregada de la persistència d'usuaris.
 */
public class PersistenciaUsuari {
    /** Instància singleton de la classe. */
    private static PersistenciaUsuari persistenciaUsuari;
    /** Ruta base per a l'emmagatzematge dels usuaris. */
    private static String BASE_PATH;

    /** Constructor privat per evitar instanciació externa. */
    private PersistenciaUsuari(){}
    /**
     * Retorna la instància singleton de la classe.
     * @param basePath Ruta base per a l'emmagatzematge dels usuaris.
     * @return Instància singleton de PersistenciaUsuari.
     */
    public static PersistenciaUsuari getInstance(String basePath){
        BASE_PATH = basePath;
        if(persistenciaUsuari == null){
            persistenciaUsuari = new PersistenciaUsuari();
        }
        return persistenciaUsuari;
    }

    /**
     * Comprova si un usuari amb el nom d'usuari username existeix al sistema.
     * @param username Nom d'usuari de la persona que es vol identificar.
     * @return true si l'usuari existeix, false en cas contrari.
     */
    public boolean existeixUsuari(String username) {
        if (username == null || username.trim().isEmpty()) return false;
        Path usuari = Paths.get(BASE_PATH + "/usuari", username, username + ".json");
        return Files.exists(usuari);
    }

    /**
     * Crea un usuari nou amb credencials especificades.
     * @param username Nom d’usuari.
     * @param pwd Contrasenya.
     * @throws UsuariJaExisteix Si l’usuari ja existeix.
     * @throws IllegalArgumentException Si el nom d’usuari o la contrasenya són null.
     * @throws IOException Si hi ha un error en la creacio dels fitxers o directoris.
     */
    public void crearUsuari(String username, String pwd) throws UsuariJaExisteix, IllegalArgumentException, IOException {
        if(username == null || pwd == null || username.trim().isEmpty() || pwd.trim().isEmpty()){
            throw new IllegalArgumentException("El nom d'usuari o la contrasenya no poden ser null");
        }
        if (!existeixUsuari(username)) {
            //Creem la carpeta de l'usuari
            Path pathUsuari = Paths.get(BASE_PATH + "/usuari", username);

            try {
                Files.createDirectories(pathUsuari);
            } catch (Exception e) {
                throw new IOException("Error creant directori de l'usuari: ", e);
            }

            //Creem el fitxer .json que contrindra la informacio basica de l'usuari
            Path fitxerUsuari = pathUsuari.resolve(username+".json");
            UsuariDTO nouUsuari = new UsuariDTO(username, pwd);
            Gson gson = new Gson();
            String usuarienJson = gson.toJson(nouUsuari, UsuariDTO.class);

            try {
                Files.writeString(fitxerUsuari, usuarienJson, StandardCharsets.UTF_8, StandardOpenOption.CREATE);
            } catch (Exception e) {
                throw new IOException("Error creant el fitxer de l'usuari: ", e);
            }

        }else{
            //Si ja existeix l'usuari informem que no es pot crear
            throw new UsuariJaExisteix(username);
        }
    }

    /**
     * Retorna l’usuari pel seu nom d’usuari.
     * @param username Nom d’usuari a buscar.
     * @return Instància {@link Usuari} trobada.
     * @throws UsuariNoExisteix Si no existeix cap usuari amb aquest nom.
     * @throws IOException si hi ha hagut algun error en l'entrada/sortida.
     */
    public Usuari getUsuari(String username) throws UsuariNoExisteix, IOException {
        if (!existeixUsuari(username)) throw new UsuariNoExisteix(username);

        //Aqui ja sabem que existeix l'usuari, per tant, llegim el seu fitxer. En cas de qualsevol error -> IOException
        String json;
        try {
            Path fitxer = Paths.get(BASE_PATH + "/usuari",username, username + ".json");
            json = Files.readString(fitxer, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new IOException("Error al llegir el fitxer de l'usuari.", e);
        }
        Gson gson = new Gson();
        UsuariDTO u = gson.fromJson(json, UsuariDTO.class);
        return DTOconverter.getInstance().dtoToUsuari(u);
    }

    /**
     * Obté un usuari vinculat a un rol determinat dins d'una enquesta concreta.
     * <p>
     * Si encara no té el rol assignat a l'enquesta, el crea, el vincula i el retorna.
     * </p>
     *
     * @param usnm Nom d'usuari que volem consultar.
     * @param trol Tipus de rol que volem assignar o consultar.
     * @param encid Identificador de l'enquesta.
     * @throws UsuariNoExisteix Si l'usuari no existeix.
     * @throws RolJaAssociat si el rol entre enquesta i usuari ja existeix
     * @throws IOException si es produeix algun error d'entrada/sortida.
     */
    public void assignarRol(String usnm, tipusRol trol, int encid) throws UsuariNoExisteix, RolJaAssociat, IOException {
        if (!existeixUsuari(usnm)) throw new UsuariNoExisteix(usnm);
        if (existeixRol(usnm, trol, encid)) throw new RolJaAssociat("");
        try {
            Path fitxer = Paths.get(BASE_PATH + "/usuari", usnm, usnm+ "." + trol + "." + encid + ".json");
            Files.writeString(fitxer, "", StandardCharsets.UTF_8, StandardOpenOption.CREATE);
        } catch (Exception ex) {
            throw new IOException("Error creant el fitxer del rol: ", ex);
        }
    }

    /**
     * Desassigna el rol de responent a un usuari dins d'una enquesta, eliminant la referència
     * al rol, i actualitzant usuaris i enquestes.
     * Pre: L'enquesta amb id encid existeix.
     * @param usnm Nom d'usuari a qui desassignem el rol.
     * @param encid Identificador de l'enquesta.
     * @param trol el tipus de rol que es vol desassignar
     * @throws UsuariNoExisteix si l'usuari identificat no existeix
     * @throws UsuariNoTePermis si l'usuari identificat no te el permis de desassignar rol sobre l'enquesta passada
     * @throws IOException si es produeix algun error d'entrada/sortida.
     */
    public void desassignarRol(String usnm, int encid, tipusRol trol) throws UsuariNoExisteix, UsuariNoTePermis, IOException {
        if (!existeixUsuari(usnm)) throw new UsuariNoExisteix(usnm);
        if (!existeixRol(usnm, trol, encid)) throw new UsuariNoTePermis(trol.toString());
        try {
            Path fitxer = Paths.get(BASE_PATH + "/usuari",usnm, usnm +"."+ trol+"." + encid + ".json");
            Files.delete(fitxer);
        } catch (Exception e) {
            throw new IOException("Error eliminant el fitxer del rol: ", e);
        }
    }

    /**
     * Comprova si un usuari te un rol especific en una enquesta determinada.
     *
     * @param usnm Nom d'usuari que volem consultar.
     * @param trol Tipus de rol que volem consultar.
     * @param encid Identificador de l'enquesta.
     * @return true si l'usuari te el rol en l'enquesta, false en cas contrari.
     */
    public boolean existeixRol(String usnm, tipusRol trol, int encid) {
        Path fitxer = Paths.get(BASE_PATH + "/usuari", usnm, usnm + "." + trol + "." + encid + ".json");
        return Files.exists(fitxer);
    }
}
