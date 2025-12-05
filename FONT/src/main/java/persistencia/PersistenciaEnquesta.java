package persistencia;

import Excepcions.AnalisiNoExisteix;
import Excepcions.EnquestaNoExisteix;
import Excepcions.UsuariNoExisteix;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import domini.AnalisiEnquesta;
import domini.Enquesta;
import domini.Resposta;
import dto.DTOconverter;
import dto.EnquestaDTO;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

/**
 * Classe responsable de la persistència de les enquestes.
 * Proporciona mètodes per guardar, actualitzar i eliminar enquestes,
 * així com per comprovar l'existència d'una enquesta i obtenir-ne una còpia buida.
 */
public class PersistenciaEnquesta {
    /** Instància singleton de la classe PersistenciaEnquesta */
    private static PersistenciaEnquesta persistenciaEnquesta;
    /** Instància singleton del convertidor DTO */
    private static DTOconverter dtoConverter;
    /** Constructor privat per evitar la creació d'instàncies externes */
    private PersistenciaEnquesta(){}
    /** Ruta base per a la persistència de dades */
    private static String BASE_PATH;
    /**
     * Retorna la instància singleton de PersistenciaEnquesta.
     * @param basePath Ruta base per a la persistència de dades.
     * @return Instància singleton de PersistenciaEnquesta.
     */
    public static PersistenciaEnquesta getInstance(String basePath){
        BASE_PATH = basePath;
        if(persistenciaEnquesta == null){
            persistenciaEnquesta = new PersistenciaEnquesta();
        }
        dtoConverter = dto.DTOconverter.getInstance();
        return persistenciaEnquesta;
    }

    /**
     * Actualitza el nom d'una enquesta especificada pel seu identificador.
     * Si l'enquesta no existeix, no fa res.
     *
     * @param id Identificador de l'enquesta.
     * @param nom Nou nom per a l'enquesta.
     */
    public void setNom(int id, String nom) throws EnquestaNoExisteix, IOException {
        Enquesta e = getEnquestaBuida(id);
        e.setNom(nom);
        guardarEnquesta(id, e);
    }

    /**
     * Actualitza la descripció d'una enquesta especificada pel seu identificador.
     * Si l'enquesta no existeix, no fa res.
     *
     * @param id Identificador de l'enquesta.
     * @param desc Nova descripció per a l'enquesta.
     */
    public void setDescripcio(int id, String desc) throws EnquestaNoExisteix, IOException {
        Enquesta e = getEnquestaBuida(id);
        e.setDesc(desc);
        guardarEnquesta(id, e);
    }

    /**
     * Guarda una nova enquesta al sistema de persistència.
     *
     * @param idenquesta L'identificador unic de l'enquesta que es vol guardar.
     * @param e L'objecte Enquesta que es vol guardar al sistema de persistencia.
     */
    public void guardarEnquesta(Integer idenquesta, Enquesta e) throws IOException {
        try {
            //directori carpeta de l'enquesta
            Path base = Paths.get(BASE_PATH,"enquesta");
            Path carpetaEnquesta = base.resolve(idenquesta.toString());
            Files.createDirectories(carpetaEnquesta); //si no existeix la carpeta la creem

            Path fitxerJson = carpetaEnquesta.resolve("info.json");
            EnquestaDTO dto = dtoConverter.atributsEnquestaToDTO(e);
            Gson gsonEnquestaSensePregunta = new GsonBuilder()
                    // Apliquem l'estratègia d'exclusió
                    .setExclusionStrategies(new EnquestaExclusionStrat())
                    .create();
            String json = gsonEnquestaSensePregunta.toJson(dto, EnquestaDTO.class);
            //guardem info fitxer json de l'enquesta
            Files.writeString(fitxerJson, json, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);
        } catch (Exception ex) {
            throw new IOException("Error guardant l'enquesta: ", ex);
        }
    }

    /**
     * Elimina l'enquesta especificada i tots els elements associats a ella (preguntes, respostes i rol).
     *
     * @param idEnquesta L'identificador de l'enquesta que es vol eliminar.
     * @throws EnquestaNoExisteix Si l'enquesta no existeix.
     */
    public void esborrarEnquesta(int idEnquesta) throws EnquestaNoExisteix, IOException {
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(String.valueOf(idEnquesta));

        File baseUsuaris = new File(BASE_PATH+"/usuari");
        File[] carpetesUsuaris = baseUsuaris.listFiles(File::isDirectory);
        String sufix = "." + idEnquesta + ".json";
        if (carpetesUsuaris == null) return; // no hi ha usuaris

        boolean totEliminat = true;
        for (File carpetaUsuari : carpetesUsuaris) {
            File[] fitxers = carpetaUsuari.listFiles((dir, name) -> name.endsWith(sufix));
            if (fitxers == null) continue;
            for (File rol : fitxers) {
                String[] parts = rol.getName().split("\\.");
                if (parts.length != 4 && !carpetaUsuari.getName().equals(parts[0]) && idEnquesta != Integer.parseInt(parts[2]) && ("json").equals(parts[3])) continue; // format incorrecte

                totEliminat = totEliminat && rol.delete(); // esborrem l'arxiu
            }
        }
        if (!totEliminat) throw new IOException("Error esborrant rols associats a l'enquesta.");
    }

    /**
     * Comprova si una enquesta amb l'identificador donat existeix al sistema.
     * @param idEnquesta identificador de l'enquesta que es vol comprovar.
     * @return true si l'enquesta existeix, false en cas contrari.
     */
    public boolean existeixEnquesta(int idEnquesta) {
        Path carpeta = Paths.get(BASE_PATH , "enquesta/", String.valueOf(idEnquesta), "info.json");
        return Files.exists(carpeta);
    }

    /**
     * Retorna una còpia buida de l'enquesta amb l'identificador donat.
     * @param idEnquesta identificador de l'enquesta que es vol retornar.
     * @return la instància d'enquesta buida amb els atributs id, desc i nom.
     */
    public Enquesta getEnquestaBuida(int idEnquesta) throws EnquestaNoExisteix, IOException {
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(String.valueOf(idEnquesta));

        String json;
        Path fitxer = Paths.get(BASE_PATH , "enquesta", Integer.toString(idEnquesta), "info.json");
        try {
            json = Files.readString(fitxer, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new IOException("Error al llegir el fitxer de l'enquesta.", e);
        }

        // Apliquem l'estratègia d'exclusió
        Gson gsonEnquestaSensePregunta = new GsonBuilder().setExclusionStrategies(new EnquestaExclusionStrat()).create();
        EnquestaDTO eDTO = gsonEnquestaSensePregunta.fromJson(json, EnquestaDTO.class);
        return dtoConverter.dtoToEnquestaBuida(eDTO);
    }

    /**
     * Guarda l'anàlisi d'una enquesta al sistema de persistència.
     *
     * @param idEnquesta L'identificador unic de l'enquesta.
     * @param analisi L'objecte AnalisiEnquesta que es vol guardar.
     * @throws IOException Si hi ha un error en la creació dels fitxers o directoris.
     * @throws EnquestaNoExisteix Si l'enquesta no existeix.
     */
    public void guardarAnalisiEnquesta(int idEnquesta, AnalisiEnquesta analisi) throws IOException, EnquestaNoExisteix {
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(Integer.toString(idEnquesta));

        // Fitxer específic de l'anàlisi
        try {
            Gson gson = new GsonBuilder().registerTypeAdapter(Resposta.class, new RespostaAdapter()).create();
            Path fitxerAnalisi = Paths.get(BASE_PATH,"enquesta", Integer.toString(idEnquesta), "analisi.json");
            String json = gson.toJson(analisi, AnalisiEnquesta.class);
            Files.writeString(fitxerAnalisi, json, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new IOException("Error guardant l'analisi de l'enquesta.", e);
        }
    }

    /**
     * Retorna l'anàlisi d'una enquesta amb l'identificador donat.
     *
     * @param idEnquesta identificador de l'enquesta que es vol retornar.
     * @return la instància d'AnalisiEnquesta.
     * @throws EnquestaNoExisteix Si l'enquesta no existeix.
     * @throws AnalisiNoExisteix Si l'anàlisi no existeix.
     * @throws IOException Si hi ha un error en la lectura del fitxer.
     */
    public AnalisiEnquesta getAnalisiEnquesta(int idEnquesta) throws  EnquestaNoExisteix, AnalisiNoExisteix, IOException {
        if (!existeixEnquesta(idEnquesta)) throw new EnquestaNoExisteix(Integer.toString(idEnquesta));

        Path fitxerAnalisi = Paths.get(BASE_PATH ,"enquesta", Integer.toString(idEnquesta), "analisi.json");

        // Fitxer específic de l'anàlisi
        if (!Files.exists(fitxerAnalisi)) {
            throw new AnalisiNoExisteix(idEnquesta);
        }
        try {
            String json = Files.readString(fitxerAnalisi, StandardCharsets.UTF_8);
            Gson gson = new GsonBuilder().registerTypeAdapter(Resposta.class, new RespostaAdapter()).create();
            return gson.fromJson(json, AnalisiEnquesta.class);
        } catch (IOException e) {
            throw new IOException("Error llegint l'anàlisi de l'enquesta.", e);
        }
    }

    /*
     * Retorna una enquesta amb l'identificador donat.
     * @param idEnquesta identificador de l'enquesta que es vol retornar.
     * @return la instància d'enquesta.

    public Enquesta getEnquesta(int idEnquesta) throws EnquestaNoExisteix, IOException {
        if (!existeixEnquesta(idEnquesta)) {
            throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
        }

        //Fem get enquesta basica
        File enquestaCarpeta = new File("src/main/java/persistencia/dades/enquesta/" + idEnquesta);
        String json = "";
        try {
            Path fitxer = Paths.get(enquestaCarpeta.getPath(), "info.json");
            json = Files.readString(fitxer, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new IOException("Error al llegir el fitxer de l'enquesta.", e);
        }

        Gson gsonEnquesta = new GsonBuilder()
                // Apliquem l'estratègia d'exclusió
                .setExclusionStrategies(new EnquestaExclusionStrat())
                .create();
        EnquestaDTO eDTO = gsonEnquesta.fromJson(json, EnquestaDTO.class);
        Enquesta result = new Enquesta(eDTO.getId(), eDTO.getNom(), eDTO.getDesc());




        ArrayList<Rol> llistaRols = new ArrayList<>();
        //Agafar tots els rols
        File usuaris = new File("src/main/java/persistencia/dades/usuari");
        File[] carpetesUsuaris = usuaris.listFiles(File::isDirectory);
        if (carpetesUsuaris != null) {
            for (File carpetaUsuari : carpetesUsuaris) {
                File[] fitxersRols = carpetaUsuari.listFiles();
                if (fitxersRols != null) {
                    //Agafa els rols
                    for (File rol : fitxersRols) {
                        String[] parts = rol.getName().split("\\.");
                        if (parts.length == 4 && parts[3].equals("json")) {
                            //part 0: username, part 1: tipusRol, part 2: idEnquesta, part3: json
                            int idEnq = Integer.parseInt(parts[2]);
                            if (idEnq == idEnquesta) {
                                //no se si aquesta part esta be
                                Gson gson1 = new Gson();
                                Rol r = gson1.fromJson(rol.getPath(), Rol.class);
                                llistaRols.add(r);
                            }
                        }
                    }
                }
            }
        }

        result.setRols(llistaRols);
        result.setPreguntes(getPreguntes(idEnquesta));
        return result;
    }*/
}
