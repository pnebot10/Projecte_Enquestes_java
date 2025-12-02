package persistencia;

import Excepcions.*;
import com.google.gson.Gson;
import domini.*;
import dto.PreguntaDTO;
import dto.RespostaDTO;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.*;

public class PersistenciaPregunta {
    private static PersistenciaPregunta persistenciaPregunta;
    private PersistenciaPregunta(){}

    public static PersistenciaPregunta getInstance(){
        if(persistenciaPregunta == null){
            persistenciaPregunta = new PersistenciaPregunta();
        }
        return persistenciaPregunta;
    }

    //PREGUNTA
    /**
     * Guarda una nova pregunta al sistema de persistència.
     * Pre: L'enquesta amb idEnquesta existeix al sistema.
     * @param idEnquesta L'identificador de l'enquesta a la qual s'associa la pregunta.
     * @param pregunta L'objecte Pregunta que es vol guardar al sistema de persistència.
     */
    public int guardarPregunta(int idEnquesta, Pregunta pregunta) throws IOException {
        int idPregunta = pregunta.getIdPregunta();
        Path carpetaPregunta = Paths.get("src/main/java/persistencia/dades/enquesta", Integer.toString(idEnquesta), String.valueOf(idPregunta));
        try {
            // Crear directorio de la pregunta si no existe
            Files.createDirectories(carpetaPregunta);
            String tipus = pregunta.getClass().getSimpleName().replace("Pregunta", "").toUpperCase();
            List<String> opcions = null;
            if (pregunta instanceof PreguntaNoOrdenada) {
                opcions = ((PreguntaNoOrdenada) pregunta).getOpcions().stream().toList();
            } else if (pregunta instanceof PreguntaOrdenada) {
                opcions = ((PreguntaOrdenada) pregunta).getOpcions();
            }
            PreguntaDTO dto = new PreguntaDTO(idPregunta, pregunta.getQuestion(),pregunta.getObligatori(),tipus,opcions);
            Gson gson = new Gson();
            String json = gson.toJson(dto);
            Path fitxer = carpetaPregunta.resolve("info.json");
            Files.writeString(fitxer, json, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);


        } catch (Exception e) {
            throw new IOException("Error guardant la pregunta al sistema.", e);
        }
        return idPregunta;
    }

    /**
     * Comprova si una pregunta amb l'identificador donat existeix en una enquesta específica.
     * @param idPregunta L'identificador de la pregunta que es vol comprovar.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @return true si la pregunta existeix en l'enquesta, false en cas contrari.
     */
    public boolean existeixPregunta(int idPregunta, int idEnquesta) {
        Path carpetaPregunta = Paths.get("src/main/java/persistencia/dades/enquesta",Integer.toString(idEnquesta),Integer.toString(idPregunta));
        return Files.exists(carpetaPregunta) && Files.isDirectory(carpetaPregunta);
    }

    /**
     * Retorna una pregunta d'una enquesta especifica.
     * Pre: L'enquesta amb idEnquesta existeix al sistema.
     * @param idPregunta L'identificador de la pregunta que es vol retornar.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @return la instancia de pregunta.
     */
    public Pregunta getPregunta(int idPregunta, int idEnquesta) throws PreguntaNoExisteix, IOException {
        if (!existeixPregunta(idPregunta, idEnquesta)) throw new PreguntaNoExisteix(idPregunta);
        try {
            Path fitxer = Paths.get("src/main/java/persistencia/dades/enquesta",String.valueOf(idEnquesta),String.valueOf(idPregunta),"info.json");
            String json = Files.readString(fitxer, StandardCharsets.UTF_8);
            Gson gson = new Gson();
            PreguntaDTO dto = gson.fromJson(json, PreguntaDTO.class);
            return construirPreguntaDesdeDTO(dto);
        } catch (IOException e) {
            throw new IOException("Error llegint info.json", e);
        }
    }

    //Pre: existeix la enquesta
    public ArrayList<Pregunta> getPreguntes(int idEnquesta) throws  PreguntaNoExisteix, IOException {

        ArrayList<Pregunta> preg = new ArrayList<>();
        File carpetaPregunta = new File("src/main/java/persistencia/dades/enquesta/" + idEnquesta);
        File[] preguntes = carpetaPregunta.listFiles();

        if (preguntes != null) {
            for (File pregunta : preguntes) {
                if (pregunta.isDirectory()) {
                    try {
                        Pregunta p = getPregunta(Integer.parseInt(pregunta.getName()), idEnquesta);
                        preg.add(p);
                    } catch (NumberFormatException e) {
                        //Ignorar fitxers que no siguin directoris de preguntes
                    }
                }
            }
        }
        preg.sort(Comparator.comparingInt(Pregunta::getIdPregunta));
        return preg;
    }

    /**
     * Guarda una nova resposta al sistema.
     * Pre: L'enquesta amb idEnquesta existeixen al sistema.
     * @param username Nom d'usuari de la persona que ha respost.
     * @param idPregunta L'identificador de la pregunta a la qual es respon.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @param r L'objecte Resposta que es vol guardar al sistema de persistència.
     */
    public void guardarResposta(String username, int idPregunta, int idEnquesta, Resposta<?> r) throws PreguntaNoExisteix, UsuariJaHaRespostPregunta, IOException {
        if (!existeixPregunta(idPregunta, idEnquesta)) throw new PreguntaNoExisteix(idPregunta);
        if (existeixResposta(username, idPregunta, idEnquesta)) throw new UsuariJaHaRespostPregunta(String.valueOf(idPregunta));
        try {
            // Ruta de la pregunta
            Path carpetaPregunta = Paths.get("src/main/java/persistencia/dades/enquesta",String.valueOf(idEnquesta),String.valueOf(idPregunta));

            // Fitxer de la resposta, nom: username.json
            Path fitxerResposta = carpetaPregunta.resolve(username + ".json");

            // Convertim només el valor de la resposta
            // aquí només hi va el valor de la resposta
            String tipusResposta = r.getClass().getSimpleName().replace("Resposta", "").toUpperCase();
            RespostaDTO dto = new RespostaDTO(idPregunta, tipusResposta , r.answerToString(), username);

            Gson gson = new Gson();
            String json = gson.toJson(dto);
            Files.writeString(fitxerResposta,json, StandardCharsets.UTF_8, StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING);

        } catch (IOException e) {
            throw new IOException("Error guardant la resposta al sistema.", e);
        }
    }

    /**
     * Elimina una resposta del sistema.
     * Pre: L'enquesta amb idEnquesta existeix.
     * @param username Nom d'usuari de la persona que ha respost.
     * @param idPregunta L'identificador de la pregunta a la qual pertany la resposta.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     */
    public void eliminarResposta (String username, int idPregunta, int idEnquesta) throws UsuariNoHaRespost, PreguntaNoExisteix,IOException {
        if (!existeixPregunta(idPregunta, idEnquesta)) throw new PreguntaNoExisteix(idPregunta);
        if (!existeixResposta(username, idPregunta, idEnquesta)) throw new UsuariNoHaRespost(String.valueOf(idPregunta));

        try {
            Path carpetaUsuari = Paths.get("src/main/java/persistencia/dades/enquesta",String.valueOf(idEnquesta),String.valueOf(idPregunta));
            Path info = carpetaUsuari.resolve(username + ".json");
            Files.deleteIfExists(info);
        } catch (Exception e) {
            throw new IOException("Error eliminant la resposta.", e);
        }
    }

    /**
     * Comprova si existeix una resposta per a una pregunta específica d'una enquesta per un usuari donat.
     * @param username Nom d'usuari de la persona que ha respost.
     * @param idPregunta L'identificador de la pregunta a la qual es refereix la resposta.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @return true si existeix una resposta per a la pregunta i enquesta especificades per l'usuari donat, false en cas contrari.
     */
    public boolean existeixResposta (String username,int idPregunta, int idEnquesta) {
        Path arxiuResposta = Paths.get("src/main/java/persistencia/dades/enquesta",Integer.toString(idEnquesta),Integer.toString(idPregunta),username+".json");
        return Files.exists(arxiuResposta);
    }

    /**
     * Retorna la resposta guardada d’un usuari per una pregunta i enquesta.
     * Pre: L’usuari i l’enquesta existeixen.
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
    public Resposta<?> getResposta (String username,int idPregunta, int idEnquesta) throws IOException, PreguntaNoExisteix, UsuariNoHaRespost {
        if (!existeixResposta(username, idPregunta, idEnquesta)) throw new UsuariNoHaRespost(String.valueOf(idPregunta));
        try {
            Path fitxer = Paths.get("src/main/java/persistencia/dades/enquesta",String.valueOf(idEnquesta),String.valueOf(idPregunta), username + ".json");
            String json = Files.readString(fitxer, StandardCharsets.UTF_8);

            Gson gson = new Gson();
            RespostaDTO dto = gson.fromJson(json, RespostaDTO.class);
            Pregunta p = getPregunta(idPregunta, idEnquesta);
            return construirRespostaDesDeString(dto.getResposta(), p);

        } catch (Exception e) {
            throw new IOException("Error llegint la resposta.", e);
        }
    }

    /**
     * Pre: L'enquesta existeix.
     */
    public ArrayList<Resposta<?>> getRespostesPregunta(int idEnquesta, Pregunta p) throws IOException, PreguntaNoExisteix {
        int idPregunta = p.getIdPregunta();
        if (!existeixPregunta(idPregunta, idEnquesta)) throw new PreguntaNoExisteix(idPregunta);

        File carpetaPregunta = Paths.get("src/main/java/persistencia/dades/enquesta", String.valueOf(idEnquesta), String.valueOf(idPregunta)).toFile();
        File[] respostesPregunta = carpetaPregunta.listFiles();
        if (respostesPregunta == null) return new ArrayList<>(); // Retorna llista buida si no hi ha respostes

        ArrayList<Resposta<?>> respostes = new ArrayList<>();
        for (File resposta : respostesPregunta) {
            if (resposta.isFile() && resposta.getName().endsWith(".json") && !resposta.getName().equals("info.json")) {
                String username = resposta.getName().replace(".json", "");

                try {
                    Gson gson = new Gson();
                    String json = Files.readString(resposta.toPath(), StandardCharsets.UTF_8);
                    RespostaDTO dto = gson.fromJson(json, RespostaDTO.class);

                    Resposta<?> r = construirRespostaDesDeString(dto.getResposta(), p);
                    r.setUsuari(new Usuari(username, ""));
                    respostes.add(r);

                } catch (IOException e) {
                    throw new IOException("Error llegint les respostes.", e);
                }

            }
        }
        return respostes;
    }

    private Resposta<?> construirRespostaDesDeString(String valor, Pregunta p) throws IOException {
        try {
            if (p instanceof PreguntaText pt) {
                return new RespostaText(valor, pt, null);
            }


            if (p instanceof PreguntaNumeric pn) {
                Double num = Double.parseDouble(valor);
                return new RespostaNumeric(num, pn, null);
            }

            if (p instanceof PreguntaOrdenada po) {
                int num = po.getOpcions().indexOf(valor) + 1;
                return new RespostaOrdenada(num, po, null);
            }

            if (p instanceof PreguntaNoOrdenadaUnica pu) {
                return new RespostaNoOrdenadaUnica(valor, pu, null);
            }

            if (p instanceof PreguntaNoOrdenadaMultiple pm) {
                Set<String> conjunt = new HashSet<>(Arrays.asList(valor.split("&")));
                return new RespostaNoOrdenadaMultiple(conjunt, pm, null);
            }
        } catch (Exception e) {
            throw new IOException("Error construint la resposta des de string.", e);
        }
        throw  new IOException("Tipus de pregunta desconegut.");
    }

    private Pregunta construirPreguntaDesdeDTO(PreguntaDTO dto) throws IOException {

        String tipus = dto.getTipus().toUpperCase();
        // Opcions només si el tipus les necessita
        ArrayList<String> opcions = null;
        if (tipus.equals("ORDENADA")
                || tipus.equals("NOORDENADAUNICA")
                || tipus.equals("NOORDENADAMULTIPLE")) {
            opcions = new ArrayList<>(dto.getOpcions());
        }

        switch (tipus) {

            case "TEXT":
                return new PreguntaText(
                        dto.getIdPregunta(),
                        dto.getQuestion(),
                        dto.isObligatoria()
                );

            case "NUMERIC":
                return new PreguntaNumeric(
                        dto.getIdPregunta(),
                        dto.getQuestion(),
                        dto.isObligatoria()
                );

            case "ORDENADA":
                return new PreguntaOrdenada(
                        dto.getIdPregunta(),
                        dto.getQuestion(),
                        dto.isObligatoria(),
                        opcions
                );

            case "NOORDENADAUNICA":
                return new PreguntaNoOrdenadaUnica(
                        dto.getIdPregunta(),
                        dto.getQuestion(),
                        dto.isObligatoria(),
                        opcions
                );

            case "NOORDENADAMULTIPLE": // corregido para coincidir con el DTO
                return new PreguntaNoOrdenadaMultiple(
                        dto.getIdPregunta(),
                        dto.getQuestion(),
                        dto.isObligatoria(),
                        opcions
                );

            default:
                throw new IOException("Tipus de pregunta desconegut: " + tipus);
        }
    }
}
