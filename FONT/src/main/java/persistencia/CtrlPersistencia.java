package persistencia;

import java.io.File;
import java.io.InputStream;
import java.util.*;

import Excepcions.*;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import domini.*;
import dto.DTOconverter;
import dto.PlantillaDTO;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

/**
 * Controlador encarregat de gestionar la capa de persistència de l’aplicació d’enquestes.
 * Implementa patrons Singleton i encapsula tota la gestió en memòria de les entitats
 * principals del sistema (usuaris, enquestes, preguntes, respostes, plantilles i rols).
 * Ofereix mètodes per crear, consultar, modificar i eliminar aquestes entitats i
 * exportar/importar dades des de/vers arxius.
 *
 */
public class CtrlPersistencia {
    /** Instància única de CtrlPersistencia. */
    private static CtrlPersistencia singletonObject;
    /** Ruta base per a l'emmagatzematge de dades. */
    private static String BASE_PATH;

    /**
     * Constructor privat de CtrlPersistencia.
     */
    private CtrlPersistencia() {}

    /**
     * Retorna la instància única de CtrlPersistencia. Si encara no s'ha creat, la inicialitza.
     * Aquesta funció implementa el patró Singleton per garantir que només hi hagi una instància de CtrlPersistencia.
     * @param base el path base on està assignada la persistència.
     * @return La instància única de CtrlPersistencia.
     */
    public static CtrlPersistencia getInstance(String base) {
        if (singletonObject == null) {
            singletonObject = new CtrlPersistencia();
        }
        BASE_PATH = base;
        return singletonObject;
    }

    //USUARI
    /**
     * Comprova si un usuari amb el nom d'usuari username existeix al sistema.
     * @param username Nom d'usuari de la persona que es vol identificar.
     * @return true si l'usuari existeix, false en cas contrari.
     */
    public boolean existeixUsuari(String username) {
        return PersistenciaUsuari.getInstance(BASE_PATH).existeixUsuari(username);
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
        PersistenciaUsuari.getInstance(BASE_PATH).crearUsuari(username, pwd);
    }

    /**
     * Obte l'usuari, si el nom d'usuari i la contrasenya coincideixen.
     * @param username Nom d'usuari de la persona que es vol identificar.
     * @param pwd Contrasenya de l'usuari.
     * @return L'Usuari que coincideix amb les credencials,
     * o null si no existeix o la contrasenya no es correcta.
     * @throws IllegalArgumentException Si algun parametre es null.
     * @throws ContrasenyaIncorrecte Si la contrasenya no coincideix.
     * @throws UsuariNoExisteix Si l’usuari no existeix.
     * @throws IOException Si hi ha un error en la lectura dels fitxers.
     */
    public Usuari getUsuari(String username, String pwd) throws UsuariNoExisteix, IOException, ContrasenyaIncorrecte {
        Usuari u = getUsuari(username);
        String pwd_aux = u.getPassword();
        //Comprovem la contrassenya
        if (pwd_aux == null || !pwd_aux.equals(pwd)) throw new ContrasenyaIncorrecte();
        return u;
    }


    /**
     * Retorna l’usuari pel seu nom d’usuari.
     * @param username Nom d’usuari a buscar.
     * @return Instància {@link Usuari} trobada.
     * @throws UsuariNoExisteix Si no existeix cap usuari amb aquest nom.
     * @throws IOException si es produeix algun error d’entrada/sortida.
     * @throws EnquestaNoExisteix quan l'enquesta no existeix,
     */
    public Usuari getUsuari(String username) throws UsuariNoExisteix, IOException, EnquestaNoExisteix {
        Usuari u = PersistenciaUsuari.getInstance(BASE_PATH).getUsuari(username);
        File usuarisCarpeta = new File(BASE_PATH+"/usuari/" + username);
        File[] rols = usuarisCarpeta.listFiles();
        if (rols != null && rols.length > 1) {
            for (File rol : rols) {
                //tots els fitxers - el del usuari
                if (rol.isFile() && !rol.getName().equals(username + ".json")) {
                    //Llegim el fitxer
                    //usuari.rol.idenquesta
                    String[] inforol = rol.getName().split("\\.");
                    Enquesta e = getEnquestaBuida(Integer.parseInt(inforol[2]));
                    Rol r = new Rol(tipusRol.valueOf(inforol[1]), u, e);
                    u.afegirRol(r);
                    e.addRol(r);
                }
            }
        }
        return u;
    }

    /**
     * Retorna una enquesta buida (sense preguntes ni respostes) pel seu identificador.
     *
     * @param idEnquesta Identificador de l'enquesta que es vol retornar.
     * @return La instància d'enquesta buida però amb els atributs de id, nom i desc.
     * @throws EnquestaNoExisteix Si l'enquesta no existeix.
     * @throws IOException si es produeix algun error d’entrada/sortida.
     */
    public Enquesta getEnquestaBuida(int idEnquesta) throws IOException, EnquestaNoExisteix {
        return PersistenciaEnquesta.getInstance(BASE_PATH).getEnquestaBuida(idEnquesta);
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
     * @throws IllegalArgumentException Si l'usuari ja tenia el rol assignat.
     * @throws UsuariNoExisteix Si l'usuari no existeix.
     * @throws RolJaAssociat si el rol entre enquesta i usuari ja existeix
     * @throws IOException si es produeix algun error d’entrada/sortida.
     */
    public void assignarRol(String usnm, tipusRol trol, int encid) throws UsuariNoExisteix, EnquestaNoExisteix, RolJaAssociat, IOException {
        if (!existeixEnquesta(encid)) throw new EnquestaNoExisteix(String.valueOf(encid));
        PersistenciaUsuari.getInstance(BASE_PATH).assignarRol(usnm, trol, encid);
    }



    /**
     * Desassigna el rol de responent a un usuari dins d'una enquesta, eliminant la referència
     * al rol, i actualitzant usuaris i enquestes.
     *
     * @param usnm Nom d'usuari a qui desassignem el rol.
     * @param encid Identificador de l'enquesta.
     * @param trol el tipus de rol que es vol dessasignar.
     * @throws IOException si es produeix algun error d’entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     * @throws UsuariNoTePermis si l'usuari no té el permis per desassignar el rol.
     * @throws UsuariNoExisteix si l'usuari indicat no existeix.
     */
    public void desassignarRol(String usnm, int encid, tipusRol trol) throws EnquestaNoExisteix, UsuariNoExisteix, UsuariNoTePermis, IOException {
        if (!existeixEnquesta(encid)) throw new EnquestaNoExisteix(String.valueOf(encid));
        PersistenciaUsuari.getInstance(BASE_PATH).desassignarRol(usnm, encid, trol);
    }


    //ENQUESTA

    /**
     * Actualitza el nom d'una enquesta especificada pel seu identificador.
     * Si l'enquesta no existeix, no fa res.
     *
     * @param id Identificador de l'enquesta.
     * @param nom Nou nom per a l'enquesta.
     * @throws IOException si es produeix algun error d’entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta indicada no existeix.
     */
    public void setNom(int id, String nom) throws EnquestaNoExisteix, IOException {
        PersistenciaEnquesta.getInstance(BASE_PATH).setNom(id, nom);
    }
    /**
     * Actualitza la descripció d'una enquesta especificada pel seu identificador.
     * Si l'enquesta no existeix, no fa res.
     *
     * @param id Identificador de l'enquesta.
     * @param desc Nova descripció per a l'enquesta.
     * @throws IOException si es produeix algun error d’entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta indicada no existeix.
     */
    public void setDescripcio(int id, String desc) throws EnquestaNoExisteix, IOException {
        PersistenciaEnquesta.getInstance(BASE_PATH).setDescripcio(id, desc);
    }


    /**
     * Guarda una nova enquesta al sistema de persistència.
     *
     * @param e L'objecte Enquesta que es vol guardar al sistema de persistència.
     * @return l'id de l'enquesta guardada.
     * @throws IOException si es produeix algun error d’entrada/sortida.
     */
    public int guardarEnquesta(Enquesta e) throws IOException {
        int idEnquesta = getNextIdEnquesta();
        e.setId(idEnquesta);
        PersistenciaEnquesta.getInstance(BASE_PATH).guardarEnquesta(idEnquesta, e);
        return idEnquesta;
    }


    /**
     * Elimina l'enquesta especificada i tots els elements associats a ella (preguntes, respostes i rol).
     *
     * @param idEnquesta L'identificador de l'enquesta que es vol eliminar.
     * @throws EnquestaNoExisteix Si l'enquesta no existeix.
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     */
    public void esborrarEnquesta(int idEnquesta) throws EnquestaNoExisteix, IOException {
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
        try {
            PersistenciaEnquesta.getInstance(BASE_PATH).esborrarRolsEnquesta(idEnquesta);
            Path carpeta = Paths.get(BASE_PATH+"/enquesta", Integer.toString(idEnquesta));
            borrarCarpeta(carpeta);
        }catch (IOException ex) {
            throw new IOException("Error esborrant l'enquesta.", ex);
        }
    }

    /**
     * Mètode auxiliar privat per eliminar una carpeta i tot el seu contingut de manera recursiva.
     * Elimina una carpeta i tot el seu contingut de manera recursiva.
     *
     * @param carpeta La ruta de la carpeta que es vol eliminar.
     * @throws IOException Si hi ha un error durant l'eliminació.
     */
    private void borrarCarpeta(Path carpeta) throws IOException {
        File fitxer = carpeta.toFile();
        if (!fitxer.exists()) return;

        if (fitxer.isDirectory()) {
            File[] fitxers = fitxer.listFiles();
            if (fitxers == null) return;
            for (File f : fitxers) {
                borrarCarpeta(f.toPath());
            }
        }
        if (!fitxer.delete()) {
            throw new IOException();
        }
    }

    //RESPOSTA
    /**
     * Guarda una nova resposta al sistema.
     * @param username Nom d'usuari de la persona que ha respost.
     * @param idPregunta L'identificador de la pregunta a la qual es respon.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @param r L'objecte Resposta que es vol guardar al sistema de persistència.
     * @throws IOException si es produeix algun error d’entrada/sortida.
     * @throws UsuariNoExisteix si l'usuari passat no existeix a persistència.
     * @throws EnquestaNoExisteix si l'enquesta passada no existeix a persistència.
     */
    public void guardarResposta(String username, int idPregunta, int idEnquesta, Resposta<?> r) throws UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, UsuariJaHaRespostPregunta,IOException {
        if (!existeixUsuari(username)) throw new UsuariNoExisteix(username);
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
        PersistenciaPregunta.getInstance(BASE_PATH).guardarResposta(username, idPregunta, idEnquesta, r);
    }

    /**
     * Elimina una resposta del sistema.
     * @param username Nom d'usuari de la persona que ha respost.
     * @param idPregunta L'identificador de la pregunta a la qual pertany la resposta.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     * @throws PreguntaNoExisteix si la pregunta no existeix.
     * @throws UsuariNoExisteix si l'usuari indicat no existeix.
     * @throws UsuariNoHaRespost si l'usuari no ha respost a la pregunta de l'enquesta.
     */
    public void eliminarResposta (String username,int idPregunta, int idEnquesta) throws  UsuariNoExisteix, EnquestaNoExisteix,UsuariNoHaRespost, PreguntaNoExisteix, IOException {
        if (!existeixUsuari(username)) throw new UsuariNoExisteix(username);
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
        PersistenciaPregunta.getInstance(BASE_PATH).eliminarResposta(username, idPregunta, idEnquesta);
    }

    /**
     * Comprova si existeix una resposta per a una pregunta específica d'una enquesta per un usuari donat.
     * @param username Nom d'usuari de la persona que ha respost.
     * @param idPregunta L'identificador de la pregunta a la qual es refereix la resposta.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @return true si existeix una resposta per a la pregunta i enquesta especificades per l'usuari donat, false en cas contrari.
     */
    public boolean existeixResposta (String username,int idPregunta, int idEnquesta) {
        return PersistenciaPregunta.getInstance(BASE_PATH).existeixResposta(username, idPregunta, idEnquesta);
    }

    /**
     * Retorna la resposta guardada d’un usuari per una pregunta i enquesta.
     * @param username L’usuari.
     * @param idPregunta La pregunta.
     * @param idEnquesta L’enquesta.
     * @throws IOException Si hi ha un error de lectura.
     * @throws UsuariNoExisteix Si l’usuari no existeix.
     * @throws EnquestaNoExisteix Si l’enquesta no existeix.
     * @throws PreguntaNoExisteix Si la pregunta no existeix.
     * @throws UsuariNoHaRespost Si l’usuari no ha respost la pregunta.
     * @return Resposta trobada, o null si no existeix.
     */
    public Resposta<?> getResposta (String username,int idPregunta, int idEnquesta) throws IOException, UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, UsuariNoHaRespost {
        if (!existeixUsuari(username)) throw new UsuariNoExisteix(username);
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
        return PersistenciaPregunta.getInstance(BASE_PATH).getResposta(username, idPregunta, idEnquesta);
    }

    /**
     * Retorna totes les respostes d'una pregunta específica dins d'una enquesta.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @param p La pregunta de la qual es volen obtenir les respostes.
     * @throws IOException Si hi ha un error de lectura.
     * @throws EnquestaNoExisteix Si l’enquesta no existeix.
     * @throws PreguntaNoExisteix Si la pregunta no existeix.
     * @return Llista de respostes trobades.
     */
    public ArrayList<Resposta<?>> getRespostesPregunta(int idEnquesta, Pregunta p) throws IOException, EnquestaNoExisteix, PreguntaNoExisteix {
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
        return PersistenciaPregunta.getInstance(BASE_PATH).getRespostesPregunta(idEnquesta, p);
    }

    /**
     * Exporta les respostes a un arxiu de text especificat.
     * @param path Ruta on desar.
     * @param nomFitxer Nom del fitxer.
     * @param info Contingut de les respostes.
     * @throws IOException Si hi ha un error d’escriptura.
     */
    public void exportar(String path, String nomFitxer, String info) throws IOException {
        System.out.println(path);
        Path carpeta = Paths.get(path); // crea la carpeta si no existeix
        if (!Files.isDirectory(carpeta)) throw new IOException("Error: El path especificat no és un directori vàlid.");

        nomFitxer += ".txt";
        Path ruta = carpeta.resolve(nomFitxer); //tenir el path complet
        Files.writeString(ruta, info, StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING,StandardOpenOption.WRITE);
    }

    //PREGUNTA
    /**
     * Guarda una nova pregunta al sistema de persistència.
     *
     * @param idEnquesta L'identificador de l'enquesta a la qual s'associa la pregunta.
     * @param pregunta L'objecte Pregunta que es vol guardar al sistema de persistència.
     * @return l'id de la pregunta guardada a persistència.
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     */
    public int guardarPregunta(int idEnquesta, Pregunta pregunta) throws EnquestaNoExisteix, IOException {
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
        int idPregunta = getNextIdPregunta(idEnquesta);
        pregunta.setIdPregunta(idPregunta);
        return PersistenciaPregunta.getInstance(BASE_PATH).guardarPregunta(idEnquesta, pregunta);
    }

    /**
     * Comprova si una pregunta amb l'identificador donat existeix en una enquesta específica.
     * @param idPregunta L'identificador de la pregunta que es vol comprovar.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @return true si la pregunta existeix en l'enquesta, false en cas contrari.
     */
    public boolean existeixPregunta(int idPregunta, int idEnquesta) {
        return PersistenciaPregunta.getInstance(BASE_PATH).existeixPregunta(idPregunta, idEnquesta);
    }

    /**
     * Retorna una pregunta d'una enquesta específica.
     * @param idPregunta L'identificador de la pregunta que es vol retornar.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @return la instancia de pregunta.
     * @throws IOException si es produeix algun error d’entrada/sortida.
     */
    public Pregunta getPregunta(int idPregunta, int idEnquesta) throws PreguntaNoExisteix, EnquestaNoExisteix, IOException {
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
        return PersistenciaPregunta.getInstance(BASE_PATH).getPregunta(idPregunta, idEnquesta);
    }

    /**
     * Retorna totes les preguntes d'una enquesta específica.
     * @param idEnquesta L'identificador de l'enquesta de la qual es volen obtenir les preguntes.
     * @return Llista de preguntes trobades.
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     * @throws PreguntaNoExisteix si la pregunta no existeix.
     */
    public ArrayList<Pregunta> getPreguntes(int idEnquesta) throws  PreguntaNoExisteix, EnquestaNoExisteix, IOException {
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
        return PersistenciaPregunta.getInstance(BASE_PATH).getPreguntes(idEnquesta);
    }

    /**
     * Elimina una pregunta específica d'una enquesta i totes les respostes associades a aquesta pregunta.
     * @param idPregunta L'identificador de la pregunta que es vol eliminar.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     * @throws PreguntaNoExisteix si la pregunta no existeix.
     */
    public void esborrarPregunta ( int idPregunta, int idEnquesta) throws IOException, EnquestaNoExisteix, PreguntaNoExisteix {
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
        if (!existeixPregunta(idPregunta, idEnquesta)) throw new PreguntaNoExisteix(idPregunta);

        try {
            borrarCarpeta(Paths.get(BASE_PATH+"/enquesta", String.valueOf(idEnquesta), String.valueOf(idPregunta)));
        } catch (IOException e) {
            throw new IOException("Error esborrant la pregunta i les seves respostes.", e);
        }
    }

    /**
     * Comprova si una enquesta amb l'identificador donat existeix al sistema.
     * @param idEnquesta identificador de l'enquesta que es vol comprovar.
     * @return true si l'enquesta existeix, false en cas contrari.
     */
    public boolean existeixEnquesta(int idEnquesta) {
        return PersistenciaEnquesta.getInstance(BASE_PATH).existeixEnquesta(idEnquesta);
    }


    /**
     * Guarda l'anàlisi d'una enquesta específica a persistència.
     *
     * @param idEnquesta Identificador de l'enquesta a la qual s'associa l'anàlisi.
     * @param analisi L'objecte AnalisiEnquesta que es vol guardar al sistema de persistència.
     * @throws IOException si es produeix algun error d’entrada/sortida.
     */
    public void guardarAnalisiEnquesta(int idEnquesta, AnalisiEnquesta analisi) throws IOException, EnquestaNoExisteix {
        PersistenciaEnquesta.getInstance(BASE_PATH).guardarAnalisiEnquesta(idEnquesta, analisi);
    }

    /**
     * Retorna l'anàlisi d'una enquesta específica des de persistència.
     *
     * @param idEnquesta Identificador de l'enquesta de la qual es vol obtenir l'anàlisi.
     * @return L'objecte AnalisiEnquesta associat a l'enquesta.
     * @throws EnquestaNoExisteix Si l'enquesta no existeix.
     * @throws AnalisiNoExisteix Si l'anàlisi no existeix.
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     */
    public AnalisiEnquesta getAnalisiEnquesta(int idEnquesta) throws  EnquestaNoExisteix, AnalisiNoExisteix,IOException {
        return PersistenciaEnquesta.getInstance(BASE_PATH).getAnalisiEnquesta(idEnquesta);
    }

    /** Mètode privat per obtenir el següent identificador d'enquesta disponible.
     *
     * @return El següent identificador d'enquesta disponible.
     */
    private int getNextIdEnquesta() {
        Path carpetaBase = Paths.get(BASE_PATH+"/enquesta");
        if (!Files.exists(carpetaBase) || !Files.isDirectory(carpetaBase)) return 0; // No hi ha enquestes
        try {
            return getmaxId(carpetaBase);
        } catch (IOException e) {
            return 0; // En cas d'error, retornem 0
        }
    }

    /** Mètode privat per obtenir el següent identificador de pregunta disponible dins d'una enquesta.
     *
     * @param idEnquesta Identificador de l'enquesta.
     * @return El següent identificador de pregunta disponible dins de l'enquesta.
     * @throws EnquestaNoExisteix Si l'enquesta no existeix.
     * @throws IOException Si hi ha un error llegint els arxius.
     */
    private int getNextIdPregunta(int idEnquesta) throws EnquestaNoExisteix, IOException {
        Path carpetaBase = Paths.get(BASE_PATH+"/enquesta", Integer.toString(idEnquesta));
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(Integer.toString(idEnquesta));
        return getmaxId(carpetaBase);
    }

    /** Mètode privat per obtenir el màxim identificador numèric de les carpetes dins d'una ruta donada.
     *
     * @param p Ruta on buscar les carpetes.
     * @return El màxim identificador numèric trobat entre les carpetes dins de la ruta.
     * @throws IOException Si hi ha un error llegint els arxius.
     */
    private int getmaxId(Path p) throws  IOException {
        try {
            int maxId = -1;
            File [] fitxers = p.toFile().listFiles(File::isDirectory);
            if (fitxers == null) {
                return 0; // No hi ha cap arxiu
            }

            for (File fitxer : fitxers) {
                try {
                    int id = Integer.parseInt(fitxer.getName());
                    if (id > maxId) {
                        maxId = id;
                    }
                } catch (NumberFormatException e) {
                    // Ignorar carpetes que no siguin números
                }
            }
            return maxId+1;
        } catch (Exception e) {
            throw new IOException("Error llegint els arixus.", e);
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
        return PersistenciaUsuari.getInstance(BASE_PATH).existeixRol(usnm, trol, encid);
    }

/**
 * Llegeix totes les plantilles d'enquesta emmagatzemades a persistència en format PlantillaDTO
 * i les converteix a objectes de domini {@link Plantilla}.
 * @return el conjunt de plantilles diponibles del sistema.
 * */
    public ArrayList<Plantilla> getPlantilles() {
        String json = "";
        Gson gson = new Gson();

        //Llegim el fitxer de plantilles des de recursos
        try (InputStream fitxerPlantilles = getClass().getResourceAsStream("/plantillesResource.json")) {
            if (fitxerPlantilles != null) {
                json = new String(fitxerPlantilles.readAllBytes(), StandardCharsets.UTF_8).trim();
            }
        } catch (Exception e) {
            return new ArrayList<>();
            //System.out.println("Error llegint plantilles de recursos: " + e.getMessage());
        }

        if (json.isEmpty()) {
            return new ArrayList<>();
        }

        //Retornem les plantilles convertides de DTO a domini
        try {
            Type listType = new TypeToken<ArrayList<PlantillaDTO>>() {
            }.getType();
            ArrayList<PlantillaDTO> plantillesDTO = gson.fromJson(json, listType);
            //System.out.println("plantillesDTO: " + plantillesDTO.size());
            if (plantillesDTO == null) plantillesDTO = new ArrayList<>();
            //System.out.println("plantilles: " + plantilles.size());

            return DTOconverter.getInstance().plantillesFromDTO(plantillesDTO);
        } catch (Exception e) {
            //System.out.println("Error convertint plantilles de DTO: " + e.getMessage());
            return new ArrayList<>();
        }
    }

/**
 * Desa la llista de plantilles de domini a persistència,
 * en format JSON de l'objecte plantillaDTO.
 * @param plantilles el conjunt de plantilles que es es volen guardar a persistència.
 */
    public void setPlantilles(ArrayList<Plantilla> plantilles){
        ArrayList<PlantillaDTO> plantillesDTO = DTOconverter.getInstance().plantillesToDTO(plantilles);
        try {
            Path fitxer = Paths.get(BASE_PATH,"plantilles.json");
            Path carpeta = fitxer.getParent();
            if (carpeta != null && !Files.exists(carpeta)) {
                Files.createDirectories(carpeta);
            }
            Gson gson = new Gson();
            String json = gson.toJson(plantillesDTO);
            Files.writeString(
                    fitxer,
                    json,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING
            );

        } catch (Exception e) {
            System.out.println("Error al guardar les plantilles.");
        }

    }

}
