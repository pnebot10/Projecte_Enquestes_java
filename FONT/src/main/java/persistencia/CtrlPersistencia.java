package persistencia;

import java.io.File;
import java.util.*;

import Excepcions.*;
import com.google.gson.GsonBuilder;
import domini.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

//alt enter
import com.google.gson.Gson;
import dto.EnquestaDTO;
import dto.PreguntaDTO;
import dto.RespostaDTO;
import dto.RespostajsonDTO;

/**
 * Controlador encarregat de gestionar la capa de persistència de l’aplicació d’enquestes.
 * Implementa patrons Singleton i encapsula tota la gestió en memòria de les entitats
 * principals del sistema (usuaris, enquestes, preguntes, respostes, plantilles i rols).
 * Ofereix mètodes per crear, consultar, modificar i eliminar aquestes entitats i
 * exportar/importar dades des de/vers arxius.
 *
 */
public class CtrlPersistencia {
    private static CtrlPersistencia singletonObject;

    //clau: username
    Map<String, Usuari> usuaris;
    //clau: idEnquesta
    Map<Integer, Enquesta> enquestes;
    //clau: username, (idPregunta, idEnquesta)
    Map<Pair<String, Pair<Integer, Integer>>, Resposta<?>> respostes;
    //clau: idPlantilla
    Map<Integer, Plantilla> plantilles;
    //clau: idPregunta, idEnquesta
    Map<Pair<Integer,Integer>,Pregunta> preguntes;
    //clau: (username, (idEnquesta, tipusRol))
    Map<Pair<String, Pair<Integer, tipusRol>>, Rol> rols;


    /**
     * Constructor privat de CtrlPersistencia.
     */
    private CtrlPersistencia() {
        inicialitzar();
    }

    /**
     * Retorna la instància única de CtrlPersistencia. Si encara no s'ha creat, la inicialitza.
     * Aquesta funció implementa el patró Singleton per garantir que només hi hagi una instància de CtrlPersistencia.
     * @return La instància única de CtrlPersistencia.
     */
    public static CtrlPersistencia getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlPersistencia();
        }
        return singletonObject;
    }

    /**
     * Inicialitza les estructures de dades necessàries per a la gestió d'usuaris, enquestes,
     * respostes, plantilles i preguntes.
     * - Usuaris: Emmagatzema una map d'usuaris (clau: String, valor: Usuari).
     * - Enquestes: Emmagatzema una map d'enquestes (clau: Integer, valor: Enquesta).
     * - Respostes: Emmagatzema les respostes de les enquestes (clau: Pair&lt;String, Pair&lt;Integer, Integer&gt;&gt;, valor: Resposta&lt;?&lt;).
     * - Plantilles: Emmagatzema plantilles d'enquestes (clau: Integer, valor: Plantilla).
     * - Preguntes: Emmagatzema preguntes per a les enquestes (clau: Pair&lt;Integer, Integer&gt;, valor: Pregunta).
     */
    public void inicialitzar() {
        // Inicialitza altres atributs si cal
        usuaris = new HashMap<String, Usuari>(); //inicialitzo a un map buit, pero s'hauria de carrergar del fitxer
        enquestes = new HashMap<Integer, Enquesta>();
        respostes = new HashMap<Pair<String, Pair<Integer, Integer>>, Resposta<?>>();
        plantilles = new HashMap<Integer, Plantilla>();
        preguntes = new HashMap<Pair<Integer,Integer>,Pregunta>();
        rols = new HashMap<Pair<String, Pair<Integer, tipusRol>>, Rol>();
    }


    //USUARI
    /**
     * Comprova si un usuari amb el nom d'usuari username existeix al sistema.
     * @param username Nom d'usuari de la persona que es vol identificar.
     * @return true si l'usuari existeix, false en cas contrari.
     */
    public boolean existeixUsuari(String username) {
        if (username == null || username.trim().isEmpty()) return false;
        Path carpetaUsuari = Paths.get(
                "src/main/java/persistencia/dades/usuari",
                username
        );
        return Files.exists(carpetaUsuari) && Files.isDirectory(carpetaUsuari);
    }


    /**
     * Crea un usuari nou amb credencials especificades.
     * @param username Nom d’usuari.
     * @param pwd Contrasenya.
     * @throws UsuariJaExisteix Si l’usuari ja existeix.
     * @throws IllegalArgumentException Si el nom d’usuari o la contrasenya són null.
     */
    public void crearUsuari(String username, String pwd) throws UsuariJaExisteix,IllegalArgumentException{
        if(username == null || pwd == null || username.trim().isEmpty() || pwd.trim().isEmpty()){
            throw new IllegalArgumentException("El nom d'usuari o la contrasenya no poden ser null");
        }
        if (!existeixUsuari(username)) {
            //excepcio
            Path pathUsuari = Paths.get("src/main/java/persistencia/dades/usuari", username);
            try {
                Files.createDirectories(pathUsuari);
            } catch (Exception e) {
                //e.printStackTrace();
            }
            Path fitxerUsuari = pathUsuari.resolve(username+".json");

            UsuariDTO nouUsuari = new UsuariDTO(username, pwd);

            Gson gson = new Gson();
            String usuarienJson = gson.toJson(nouUsuari, UsuariDTO.class);
            try {
                Files.writeString(fitxerUsuari, usuarienJson, StandardCharsets.UTF_8, StandardOpenOption.CREATE);

            } catch (Exception e) {
                //e.printStackTrace();
            }

            //usuaris.put(username, nouUsuari);
        }else{
            throw new UsuariJaExisteix(username);
        }
    }

    /**
     * Obté l'usuari, si el nom d'usuari i la contrasenya coincideixen.
     * @param username Nom d'usuari de la persona que es vol identificar.
     * @param pwd Contrasenya de l'usuari.
     * @return L'Usuari que coincideix amb les credencials,
     * o null si no existeix o la contrasenya no és correcta.
     * @throws IllegalArgumentException Si algun paràmetre és null.
     * @throws ContrasenyaIncorrecte Si la contrasenya no coincideix.
     * @throws UsuariNoExisteix Si l’usuari no existeix.
     */
    public Usuari getUsuari(String username, String pwd) throws IllegalArgumentException, ContrasenyaIncorrecte, UsuariNoExisteix {
        if (username == null || pwd == null || username.isEmpty() || pwd.isEmpty()) {
            throw new IllegalArgumentException("El nom d'usuari o la contrasenya no poden ser null");
        }
        File usuarisCarpeta = new File("src/main/java/persistencia/dades/usuari/" + username);
        if (usuarisCarpeta.exists() && usuarisCarpeta.isDirectory()) {
            String json = "";
            try {
                Path fitxer = Paths.get("src/main/java/persistencia/dades/usuari", username, username + ".json");
                json = Files.readString(fitxer, StandardCharsets.UTF_8);
            } catch (Exception e) {
                throw new UsuariNoExisteix(username);
            }
            Gson gson = new Gson();
            UsuariDTO u = gson.fromJson(json, UsuariDTO.class);
            String pwd_aux = u.getPassword();
            Usuari user = null;
            if (pwd_aux != null && pwd_aux.equals(pwd)) {
                user = new Usuari(u.getUsername(), u.getPassword());

                //Agafem tots els arxius de la carpeta de l'usuari (rols)
                File[] rols = usuarisCarpeta.listFiles();
                if (rols != null) {
                    for (File rol : rols) {
                        //tots els fitxers - el del usuari
                        if (rol.isFile() && !rol.getName().equals(username + ".json")) {
                            //Llegim el fitxer
                            //usuari.rol.idenquesta
                            String[] inforol = rol.getName().split("\\.");
                            Enquesta e = getEnquestaBuida(Integer.parseInt(inforol[2]));
                            Rol r = new Rol(tipusRol.valueOf(inforol[1]), user, e);
                            user.afegirRol(r);
                            e.addRol(r);
                        }
                    }
                }

                /*
                //Associar plantilles
                File pathPlantilles = new File("src/main/java/persistencia/dades/plantilla");
                File[] plantilles = pathPlantilles.listFiles();
                if (plantilles != null) {
                    for (File plantilla : plantilles) {
                        //tots els fitxers - el del usuari
                        if (plantilla.isFile()) {
                            //Llegim el fitxer
                            String plantillaJson = "";
                            try {
                                plantillaJson = Files.readString(plantilla.toPath(), StandardCharsets.UTF_8);
                            } catch (Exception e) {
                                System.out.println(e.getMessage());
                                continue;
                            }
                            Plantilla p = gson.fromJson(plantillaJson, Plantilla.class);
                            user.associarplantillesusades(p);
                        }
                    }
                }

                //Hauriem de recorrer tots els rols i associar la mateixa instancia d'enquesta que la del rol
                File pathEnquestes = new File("src/main/java/persistencia/dades/enquesta");
                File[] enquestes = pathEnquestes.listFiles();
                if (enquestes != null) {

                    for (File enquesta : enquestes) {
                        int idEnquesta = Integer.parseInt(enquesta.getName());
                        File[] preguntes = enquesta.listFiles();

                        if (preguntes != null) {
                            for (File pregunta : preguntes) {
                                if (pregunta.isDirectory()) {
                                    int idPregunta = Integer.parseInt(pregunta.getName());
                                    File[] respostes = pregunta.listFiles();
                                    if (respostes != null) {
                                        for (File resposta : respostes) {

                                            if (resposta.isFile() && resposta.getName().startsWith(user.getUsername())) {
                                                //Llegim el fitxer
                                                String respostaJson = "";
                                                try {
                                                    respostaJson = Files.readString(resposta.toPath(), StandardCharsets.UTF_8);
                                                } catch (Exception e) {
                                                    System.out.println(e.getMessage());
                                                }
                                                //llegim resposta
                                                RespostajsonDTO rDTO = gson.fromJson(respostaJson, RespostajsonDTO.class); //hauria de ser respostajsonDTO perque es el que fem servir qan guardem
                                                try {
                                                    // 2) Obtenim la pregunta de domini a la capa de persistencia
                                                    Pregunta p = getPregunta(idPregunta, idEnquesta);
                                                    if (p == null) System.out.println("ERROR EN OBTENIR PREGUNTA");
                                                    Resposta<?> rDomini = null;
                                                    //FALTA POSAR BÉ ELS ATRIBUTS no es pot passar la pregunta, ha der ser del tipus conret com ho faig?
                                                    switch (p.getTipus()) {
                                                        case "PreguntaText":
                                                            rDomini = new RespostaText(rDTO.getResposta(), (PreguntaText) p, user);
                                                            p.associarResposta(rDomini);
                                                            break;
                                                        case "PreguntaNumeric":
                                                            rDomini = new RespostaNumeric(Double.valueOf(rDTO.getResposta()), (PreguntaNumeric) p, user);
                                                            p.associarResposta(rDomini);
                                                            break;
                                                        case "PreguntaOrdenada":
                                                            rDomini = new RespostaOrdenada(Integer.valueOf(rDTO.getResposta()), (PreguntaOrdenada) p, user);
                                                            p.associarResposta(rDomini);
                                                            break;
                                                        case "PreguntaNoOrdenadaMultiple":
                                                            rDomini = new RespostaNoOrdenadaMultiple(rDTO.getRespostaToSet(), (PreguntaNoOrdenadaMultiple) p, user);
                                                            p.associarResposta(rDomini);
                                                            break;
                                                        case "PreguntaNoOrdenadaUnica":
                                                            rDomini = new RespostaNoOrdenadaUnica(rDTO.getResposta(), (PreguntaNoOrdenadaUnica) p, user);
                                                            p.associarResposta(rDomini);
                                                            break;
                                                        default:
                                                            System.out.println("ERROR EN OBTENIR PREGUNTA");
                                                    }
                                                    //Afegim la resposta a l’usuari
                                                    user.associarRespostes(rDomini);
                                                } catch (Exception ex) {
                                                    System.out.println(ex.getMessage());
                                                }
                                            }
                                        }
                                    }

                                }
                            }
                        }
                    }
                }
                return user;
            }else {
                throw new ContrasenyaIncorrecte();
            }
        }else{
            throw new UsuariNoExisteix(username);
        }
        */
                return user;
            }
            throw new ContrasenyaIncorrecte();
        }
        throw new UsuariNoExisteix(username);
    }


    //FALTA PER FER (COPIARLO D'ADALT)!!!!!!!!!!!!!
    /**
     * Retorna l’usuari pel seu nom d’usuari.
     * @param username Nom d’usuari a buscar.
     * @return Instància {@link Usuari} trobada.
     * @throws UsuariNoExisteix Si no existeix cap usuari amb aquest nom.
     */
    public Usuari getUsuari(String username) throws UsuariNoExisteix {
        File usuarisCarpeta = new File("src/main/java/persistencia/dades/usuari/" + username);
        if (usuarisCarpeta.exists() && usuarisCarpeta.isDirectory()) {
            String json = "";
            try {
                Path fitxer = Paths.get("src/main/java/persistencia/dades/usuari", username, username + ".json");
                json = Files.readString(fitxer, StandardCharsets.UTF_8);
            } catch (Exception e) {
                System.out.println(e.getMessage());
                return null;
            }
            Gson gson = new Gson();
            Usuari u = gson.fromJson(json, Usuari.class);
            File[] rols = usuarisCarpeta.listFiles();
            if (rols != null) {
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
        }else{
            throw new UsuariNoExisteix(username);
        }
        /* EL QUE HI HAVIA ABANS
        if (usuaris.containsKey(username)) {
            Usuari u = usuaris.get(username);
            return u;
        }else{
            throw new UsuariNoExisteix(username);
        }
        */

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
     */
    public void assignarRol(String usnm, tipusRol trol, int encid) throws IllegalArgumentException, UsuariNoExisteix, RolJaAssociat {

        RolDTO rDTO = new RolDTO(trol, usnm, encid);
        File usuarisCarpeta = new File("src/main/java/persistencia/dades/usuari/" + usnm );
        if (usuarisCarpeta.exists() && usuarisCarpeta.isDirectory()) {
            String json = "";
            Path fitxer = Paths.get("src/main/java/persistencia/dades/usuari", usnm, usnm+ "." + trol + "." + encid + ".json");
           if(Files.exists(fitxer)){
               throw new RolJaAssociat("");
           }else{
               //no existeix el rol, el creo
                Gson gson = new Gson();
                String rolJson = gson.toJson(rDTO);
                try {
                    Files.writeString(fitxer, rolJson, StandardCharsets.UTF_8, StandardOpenOption.CREATE);
                } catch (Exception ex) {
                    System.out.println(ex.getMessage());
                }
           }
        }else {
            throw new UsuariNoExisteix(usnm);
        }
        /* EL QUE HI HAVIA ABANS
        Usuari u = usuaris.get(usnm);
        if (u == null) throw new UsuariNoExisteix(usnm);
        Pair<Integer,tipusRol> p1 = new Pair<>(encid,trol);
        Pair <String, Pair<Integer,tipusRol>> p2 = new Pair<>(usnm,p1);
        Rol r = rols.get(p2);
        if (r == null) {
            r = new Rol(trol, u, enquestes.get(encid));
            rols.put(p2,r);
            return u;
        }
        else {
            throw new IllegalArgumentException("L'usuari ja te assignat aquest rol a l'enquesta");
        }
        */
    }

    private Enquesta getEnquestaBuida(int idEnquesta) {
        File enquestaCarpeta = new File("src/main/java/persistencia/dades/enquesta/" + idEnquesta );
        if (enquestaCarpeta.exists() && enquestaCarpeta.isDirectory()) {
            String json = "";
            Path fitxer = Paths.get("src/main/java/persistencia/dades/enquesta", Integer.toString(idEnquesta), "info.json");
            try {
                json = Files.readString(fitxer, StandardCharsets.UTF_8);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            Gson gsonEnquestaSensePregunta = new GsonBuilder()
                    // Apliquem l'estratègia d'exclusió
                    .setExclusionStrategies(new EnquestaExclusionStrat())
                    .create();

            EnquestaDTO eDTO = gsonEnquestaSensePregunta.fromJson(json, EnquestaDTO.class);
            Enquesta e = new Enquesta(eDTO.getId(), eDTO.getNom(), eDTO.getDesc());
            return e;
        }
        //agafar l'enquesta simple de persistencia
        throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
    }

    /**
     * Desassigna el rol de responent a un usuari dins d'una enquesta, eliminant la referència
     * al rol, i actualitzant usuaris i enquestes.
     *
     * @param usnm Nom d'usuari a qui desassignem el rol.
     * @param encid Identificador de l'enquesta.
     */
    public void desassignarRol(String usnm, int encid, tipusRol trol) {
        File usuarisCarpeta = new File("src/main/java/persistencia/dades/usuari/" + usnm );
        if (usuarisCarpeta.exists() && usuarisCarpeta.isDirectory()) {
            String json = "";
            Path fitxer = Paths.get("src/main/java/persistencia/dades/usuari", usnm, usnm +"."+ trol+"." + encid + ".json");
            if (Files.exists(fitxer)) {
                //ja exiteix el rol l'elimino
                try {
                    Files.delete(fitxer); // llença excepció si no existeix
                } catch (IOException e) {
                    System.out.println("No s'ha pogut borrar el fitxer: " + e.getMessage());
                }
            } else throw new UsuariNoTePermis(trol.toString());
        }
        /*
        Pair<Integer,tipusRol> p1 = new Pair<>(encid,tipusRol.RESPONENT);
        Pair<String,Pair<Integer,tipusRol>> p2 = new Pair<> (usnm,p1);
        rols.remove(p2);
        usuaris.put(usnm, u);
        enquestes.put(encid,e);
        */
    }


    //ENQUESTA

    /**
     * Actualitza el nom d'una enquesta especificada pel seu identificador.
     * Si l'enquesta no existeix, no fa res.
     *
     * @param id Identificador de l'enquesta.
     * @param nom Nou nom per a l'enquesta.
     */
    public void setNom(int id, String nom){
        File enquestaCarpeta = new File("src/main/java/persistencia/dades/enquesta/" + id );
        if (enquestaCarpeta.exists() && enquestaCarpeta.isDirectory()) {
            String json = "";
            Path fitxer = Paths.get("src/main/java/persistencia/dades/enquesta", Integer.toString(id), "info.json");
            try {
                json = Files.readString(fitxer, StandardCharsets.UTF_8);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            Gson gson = new Gson();
            EnquestaDTO e = gson.fromJson(json, EnquestaDTO.class);
            e.setNom(nom);
            String enquestaJson = gson.toJson(e);
            try {
                Files.writeString(fitxer, enquestaJson, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        } else{
            //no existeix l'enquesta hauira de saltar alguna excepcio
        }
        /* EL QUE HI HAVIA ABANS
       Enquesta e = enquestes.get(id);

        if(e == null){

        }else{
            e.setNom(nom);
        }*/
    }
    /**
     * Actualitza la descripció d'una enquesta especificada pel seu identificador.
     * Si l'enquesta no existeix, no fa res.
     *
     * @param id Identificador de l'enquesta.
     * @param desc Nova descripció per a l'enquesta.
     */
    public void setDescripcio(int id, String desc){
        File enquestaCarpeta = new File("src/main/java/persistencia/dades/enquesta/" + id );
        if (enquestaCarpeta.exists() && enquestaCarpeta.isDirectory()) {
            String json = "";
            Path fitxer = Paths.get("src/main/java/persistencia/dades/enquesta", Integer.toString(id), "info.json");
            try {
                json = Files.readString(fitxer, StandardCharsets.UTF_8);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            Gson gson = new Gson();
            Enquesta e = gson.fromJson(json, Enquesta.class);
            e.setDesc(desc);
            String enquestaJson = gson.toJson(e);
            try {
                Files.writeString(fitxer, enquestaJson, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        } else{
            //no existeix l'enquesta hauria de saltar alguna excepcio
        }

        /* ABANS FEIA AIXÒ
        Enquesta e = enquestes.get(id);
        if(e == null){

        }else{
            e.setDesc(desc);
        }*/
    }


    //FALTARA GUARDAR LES PREGUNTES DE L'ENQUETA (fer un altre DTO...)
    /**
     * Guarda una nova enquesta al sistema de persistència.
     *
     * @param idenquesta L'identificador únic de l'enquesta que es vol guardar.
     * @param e L'objecte Enquesta que es vol guardar al sistema de persistència.
     */
    public void guardarEnquesta(Integer idenquesta, Enquesta e) {
        //directori carpeta amb totes les enquestes
        Path base = Paths.get("src/main/java/persistencia/dades/enquesta");
        //carpeta de l'enquesta
        Path carpetaEnquesta = base.resolve(idenquesta.toString());
        try {
            Files.createDirectories(carpetaEnquesta); //si no existeix la carpeta la creem
            Path fitxerJson = carpetaEnquesta.resolve("info.json");
            EnquestaDTO dto = new EnquestaDTO(e.getId(), e.getNom(), e.getDesc());
            Gson gsonEnquestaSensePregunta = new GsonBuilder()
                    // Apliquem l'estratègia d'exclusió
                    .setExclusionStrategies(new EnquestaExclusionStrat())
                    .create();
            String json = gsonEnquestaSensePregunta.toJson(dto, EnquestaDTO.class);
            //guardem info fitxer json de l'enquesta
            Files.writeString(fitxerJson, json, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
            return;
        }
        //ABANS: enquestes.put(idenquesta, e);
    }

    /**
     * Elimina l'enquesta especificada i tots els elements associats a ella (preguntes, respostes i rol).
     *
     * @param idEnquesta L'identificador de l'enquesta que es vol eliminar.
     * @throws EnquestaNoExisteix Si l'enquesta no existeix.
     */
    public void esborrarEnquesta(int idEnquesta) throws EnquestaNoExisteix {
        Path carpeta = Paths.get("src/main/java/persistencia/dades/enquesta", Integer.toString(idEnquesta));
        if(!Files.exists(carpeta)){
           throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
        }else{
            try {
                borrarCarpeta(carpeta);
            }catch (IOException ex) {
                System.out.println("No s'ha pogut borrar la carpeta: " + ex.getMessage());
            }
        }
        //haig d'anar per cada usuari i mirar els rols que no siguin de l'enquesta, i borrar els rols
        File baseUsuaris = new File("src/main/java/persistencia/dades/usuari");
        File[] carpetesUsuaris = baseUsuaris.listFiles(File::isDirectory);
        String sufix = idEnquesta + ".json";
        if (carpetesUsuaris == null) return; // no hi ha usuaris
        for (File carpetaUsuari : carpetesUsuaris) {
            File[] fitxers = carpetaUsuari.listFiles((dir, name) -> name.endsWith(sufix));
            if (fitxers == null) continue;
            for (File rol : fitxers) {
                rol.delete(); // esborrem l'arxiu
            }
        }
        /* EL QUE HI HAVIA ABANS
        if(!enquestes.containsKey(idEnquesta)) {
            throw new EnquestaNoExisteix(""+idEnquesta);
        }
        enquestes.remove(idEnquesta);
        //esborro les preguntes que tenen aquesta enquesta associada
        Iterator<Map.Entry<Pair<Integer, Integer>, Pregunta>> itPreguntes = preguntes.entrySet().iterator();
        while (itPreguntes.hasNext()) {
            Map.Entry<Pair<Integer, Integer>, Pregunta> entry = itPreguntes.next();
            if (entry.getKey().getSecond() == idEnquesta) {
                itPreguntes.remove();
            }
        }
        //esborro les respostes que tenen aquesta enquesta associada
        Iterator<Map.Entry<Pair<String, Pair<Integer, Integer>>, Resposta<?>>> itRespostes = respostes.entrySet().iterator();
        while (itRespostes.hasNext()) {
            Map.Entry<Pair<String, Pair<Integer, Integer>>, Resposta<?>> entry = itRespostes.next();
            if (entry.getKey().getSecond().getSecond() == idEnquesta) {
                itRespostes.remove();
            }
        }
        //esborro els rols que tenen aquesta enquesta associada
        Iterator<Map.Entry<Pair<String, Pair<Integer, tipusRol>>, Rol>> itRols = rols.entrySet().iterator();
        while (itRols.hasNext()) {
            Map.Entry<Pair<String, Pair<Integer, tipusRol>>, Rol> entry = itRols.next();
            if (entry.getKey().getSecond().getFirst() == idEnquesta) {
                itRols.remove();
            }
        }*/
    }

    public void borrarCarpeta(Path carpeta) throws IOException {
        if (Files.exists(carpeta)) {
            Files.walk(carpeta)
                    .sorted(Comparator.reverseOrder()) // primer fitxers, després carpetes
                    .forEach(path -> {
                        try {
                            Files.delete(path);
                        } catch (IOException e) {
                            throw new RuntimeException("Error esborrant: " + path, e);
                        }
                    });
        }
    }

    /**
     * Exporta una enquesta a un arxiu de text.
     * @param info Contingut textual de l’enquesta.
     * @param path directori on es vol exportar l'enquesta.
     * @param nomFitxer nom del fitxer on vols exportar l'enquesta.
     */
    public void exportarEnquesta(String info, String path, String nomFitxer)throws IOException{
        Path carpeta = Paths.get(path); // crea la carpeta si no existeix
        nomFitxer += ".txt";
        Path ruta = carpeta.resolve(nomFitxer); //tenir el path complet
        if (!Files.isDirectory(carpeta)) {
            System.err.println("Error: El path especificat no és un directori vàlid: " + path);
            return; // Sortim de la funció si el directori no existeix
        }
        Files.writeString(ruta, info, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE);
        System.out.println("Respostes exportades correctament a " + path + "/" + nomFitxer);
    }

    //RESPOSTA
    /**
     * Guarda una nova resposta al sistema.
     * @param username Nom d'usuari de la persona que ha respost.
     * @param idPregunta L'identificador de la pregunta a la qual es respon.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @param r L'objecte Resposta que es vol guardar al sistema de persistència.
     */
    public void guardarResposta(String username, int idPregunta, int idEnquesta, Resposta<?> r) {
        try {
            // Ruta de la pregunta
            Path carpetaPregunta = Paths.get(
                    "src/main/java/persistencia/dades/enquesta",
                    String.valueOf(idEnquesta),
                    String.valueOf(idPregunta)
            );

            // Fitxer de la resposta, nom: username.json
            Path fitxerResposta = carpetaPregunta.resolve(username + ".json");

            // Convertim només el valor de la resposta
            // aquí només hi va el valor de la resposta
            String tipusResposta = r.getClass().getSimpleName().replace("Resposta", "").toUpperCase();
            RespostaDTO dto = new RespostaDTO(idPregunta, tipusResposta , r.answerToString(), username);

            Gson gson = new Gson();
            String json = gson.toJson(dto);

            // Escriure el JSON
            Files.writeString(
                    fitxerResposta,
                    json,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING
            );

        } catch (IOException e) {
            System.err.println("Error guardant la resposta: " + e.getMessage());
        }
    }


    /**
     * Elimina una resposta del sistema.
     * @param username Nom d'usuari de la persona que ha respost.
     * @param idPregunta L'identificador de la pregunta a la qual pertany la resposta.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     */
    public void eliminarResposta (String username,int idPregunta, int idEnquesta){
        try {
            Path carpetaUsuari = Paths.get(
                    "src/main/java/persistencia/dades/enquesta",
                    String.valueOf(idEnquesta),
                    String.valueOf(idPregunta)
            );

            Path info = carpetaUsuari.resolve(username + ".json");
            if (Files.exists(info)) {
                Files.delete(info);
            }

        } catch (IOException e) {
            System.err.println("Error eliminant la resposta del sistema: " + e.getMessage());
        }
    }


    /**
     * Comprova si existeix una resposta per a una pregunta específica d'una enquesta per un usuari donat.
     * @param username Nom d'usuari de la persona que ha respost.
     * @param idPregunta L'identificador de la pregunta a la qual es refereix la resposta.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @return true si existeix una resposta per a la pregunta i enquesta especificades per l'usuari donat, false en cas contrari.
     */
    public boolean existeixResposta (String username,int idPregunta, int idEnquesta){
        Path arxiuResposta = Paths.get(
                "src/main/java/persistencia/dades/enquesta",
                Integer.toString(idEnquesta),
                Integer.toString(idPregunta),
                username+".json"
        );
        return Files.exists(arxiuResposta);
        /*
        Pair<Integer, Integer> ids = new Pair<>(idPregunta, idEnquesta);
        Pair<String, Pair<Integer, Integer>> aux = new Pair<>(username, ids);
        return respostes.containsKey(aux);*/
    }

    /**
     * Retorna la resposta guardada d’un usuari per una pregunta i enquesta.
     * @param username L’usuari.
     * @param idPregunta La pregunta.
     * @param idEnquesta L’enquesta.
     * @return Resposta trobada, o null si no existeix.
     */
    public Resposta<?> getResposta (String username,int idPregunta, int idEnquesta){
        //Antic
        //Pair<Integer, Integer> ids = new Pair<>(idPregunta, idEnquesta);
        //Pair<String, Pair<Integer, Integer>> aux = new Pair<>(username, ids);
        //return respostes.get(aux);

        //FALTA ACABAR

        try {
            Path fitxer = Paths.get("src/main/java/persistencia/dades/enquesta",String.valueOf(idEnquesta),String.valueOf(idPregunta), username + ".json");

            if (!Files.exists(fitxer)) {
                throw new PreguntaNoExisteix("No existeix info.json per la pregunta " + idPregunta, idPregunta);
            }

            String json = Files.readString(fitxer, StandardCharsets.UTF_8);

            Gson gson = new Gson();
            RespostajsonDTO dto = gson.fromJson(json, RespostajsonDTO.class);

            Pregunta p = getPregunta(idPregunta, idEnquesta);
            return construirRespostaDesDeString(dto.getResposta(), p);


        } catch (IOException e) {
            throw new RuntimeException("Error llegint info.json", e);
        }


        /*
        try {
            Path fitxer = Paths.get(
                    "src/main/java/persistencia/dades/enquesta",
                    String.valueOf(idEnquesta),
                    String.valueOf(idPregunta),
                    username,
                    "info.json"
            );

            if (!Files.exists(fitxer)) return null;

            String json = Files.readString(fitxer, StandardCharsets.UTF_8);

            Gson gson = new Gson();

            // El JSON tiene forma {"resposta":"Vermell&Groc"}
            JsonObject obj = gson.fromJson(json, JsonObject.class);
            String valor = obj.get("resposta").getAsString();

            // Recuperamos la pregunta original
            Pregunta p = getPregunta(idPregunta, idEnquesta);

            // ─────────────────────────
            //   TIPUS DE PREGUNTA
            // ─────────────────────────

            if (p instanceof PreguntaText pt) {
                return new RespostaText(valor, pt, null);
            }

            if (p instanceof PreguntaNumeric pn) {
                Double num = Double.parseDouble(valor);
                return new RespostaNumeric(num, pn, null);
            }

            if (p instanceof PreguntaOrdenada po) {
                int num = Integer.parseInt(valor);
                return new RespostaOrdenada(num, po, null);
            }

            if (p instanceof PreguntaNoOrdenadaUnica pu) {
                return new RespostaNoOrdenadaUnica(valor, pu, null);
            }

            if (p instanceof PreguntaNoOrdenadaMultiple pm) {
                Set<String> conjunt = new HashSet<>(Arrays.asList(valor.split("&")));
                return new RespostaNoOrdenadaMultiple(conjunt, pm, null);
            }

            throw new RuntimeException("Tipus de pregunta desconegut");

        } catch (IOException e) {
            throw new RuntimeException("Error llegint resposta JSON", e);
        }*/

    }

    /**
     *
     */
    public ArrayList<Resposta<?>> getRespostesPregunta(int idEnquesta, Pregunta p){
        //FALTA FER
        int idPregunta = p.getIdPregunta();
        ArrayList<Resposta<?>> respostes = new ArrayList<>();
        Path carpetaPregunta = Paths.get(
                "src/main/java/persistencia/dades/enquesta",
                String.valueOf(idEnquesta),
                String.valueOf(idPregunta)
        );
        File[] respostesPregunta = carpetaPregunta.toFile().listFiles();
        if (respostesPregunta == null) {
            return respostes; // Retorna llista buida si no hi ha respostes
        }
        for (File resposta : respostesPregunta) {
            if (resposta.isFile() && resposta.getName().endsWith(".json") && !resposta.getName().equals("info.json")) {
                String username = resposta.getName().replace(".json", "");

                try {
                    Path fitxer = Paths.get("src/main/java/persistencia/dades/enquesta",String.valueOf(idEnquesta),String.valueOf(idPregunta), username + ".json");

                    if (!Files.exists(fitxer)) {
                        throw new PreguntaNoExisteix("No existeix info.json per la pregunta " + idPregunta, idPregunta);
                    }

                    String json = Files.readString(fitxer, StandardCharsets.UTF_8);

                    Gson gson = new Gson();
                    RespostaDTO dto = gson.fromJson(json, RespostaDTO.class);
                    Resposta<?> r = construirRespostaDesDeString(dto.getResposta(), p);
                    r.setUsuari(new Usuari(username, ""));
                    respostes.add(r);

                } catch (IOException e) {
                    throw new RuntimeException("Error llegint info.json", e);
                }

            }
        }
        return respostes;
    }

    /**
     * Exporta les respostes a un arxiu de text especificat.
     * @param path Ruta on desar.
     * @param nomFitxer Nom del fitxer.
     * @param info Contingut de les respostes.
     * @throws IOException Si hi ha un error d’escriptura.
     */
    public void exportarRespostes(String path, String nomFitxer, String info)throws IOException {
        Path carpeta = Paths.get(path); // crea la carpeta si no existeix
        nomFitxer += ".txt";

        Path ruta = carpeta.resolve(nomFitxer); //tenir el path complet

        if (!Files.isDirectory(carpeta)) {
            System.err.println("Error: El path especificat no és un directori vàlid: " + path);
            return; // Sortim de la funció si el directori no existeix
        }

        Files.writeString(ruta, info, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE);

        System.out.println("Respostes exportades correctament a " + path + "/" + nomFitxer);
    }
    //PREGUNTA
    /**
     * Guarda una nova pregunta al sistema de persistència.
     *
     * @param idEnquesta L'identificador de l'enquesta a la qual s'associa la pregunta.
     * @param pregunta L'objecte Pregunta que es vol guardar al sistema de persistència.
     */
    public int guardarPregunta(int idEnquesta, Pregunta pregunta) {
        Path carpetaEnquesta = Paths.get("src/main/java/persistencia/dades/enquesta", Integer.toString(idEnquesta));
        if (!Files.exists(carpetaEnquesta)) {
            throw new EnquestaNoExisteix(String.valueOf(idEnquesta));
        }

        int idPregunta = getNextIdPregunta(idEnquesta);
        pregunta.setIdPregunta(idPregunta);
        // Carpeta específica de la pregunta
        Path carpetaPregunta = carpetaEnquesta.resolve(String.valueOf(idPregunta));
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


            /* a enquesta no tenim la llista de les preguntes de l'enquesta perquè ja hi podem accedir en carpeta
            Path fitxerEnq = Paths.get("src/main/java/persistencia/dades/enquesta/",Integer.toString(idEnquesta), "/info.json");
            String json2 = Files.readString(fitxerEnq);
            EnquestaDTOjson e = gson.fromJson(json2, EnquestaDTOjson.class);
            e.afegirPregunta(idPregunta);
            String noujson = gson.toJson(e);
            Files.writeString(fitxerEnq, noujson, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING);
             */
        } catch (IOException e) {
            System.err.println("Error guardant la pregunta: " + e.getMessage());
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
        Path carpetaPregunta = Paths.get(
                "src/main/java/persistencia/dades/enquesta",
                Integer.toString(idEnquesta),
                Integer.toString(idPregunta)     // <-- directori = idPregunta
        );

        return Files.exists(carpetaPregunta) && Files.isDirectory(carpetaPregunta);
    }


    /**
     * Retorna una pregunta d'una enquesta específica.
     * @param idPregunta L'identificador de la pregunta que es vol retornar.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     * @return la instancia de pregunta.
     */
    public Pregunta getPregunta(int idPregunta, int idEnquesta) {
        try {
            Path fitxer = Paths.get(
                    "src/main/java/persistencia/dades/enquesta",
                    String.valueOf(idEnquesta),
                    String.valueOf(idPregunta),
                    "info.json"
            );

            if (!Files.exists(fitxer)) {
                throw new PreguntaNoExisteix("No existeix info.json per la pregunta " + idPregunta, idPregunta);
            }

            String json = Files.readString(fitxer, StandardCharsets.UTF_8);

            Gson gson = new Gson();
            PreguntaDTO dto = gson.fromJson(json, PreguntaDTO.class);

            return construirPreguntaDesdeDTO(dto);

        } catch (IOException e) {
            throw new RuntimeException("Error llegint info.json", e);
        }
    }

    public ArrayList<Pregunta> getPreguntes(int idE) {
        //anar carpeta d'enquesta i fer un get de cada pregunta per posar a l'arraylist
        ArrayList<Pregunta> preg = new ArrayList<>();
        File carpetaPregunta = new File("src/main/java/persistencia/dades/enquesta/" + idE);
        File[] preguntes = carpetaPregunta.listFiles();
        if (preguntes != null) {
            for (File pregunta : preguntes) {
                if (pregunta.isDirectory()) {
                    //llegim la info de la pregunta
                    try {
                        Path fitxer = Paths.get(pregunta.getAbsolutePath(), "info.json");
                        String json = Files.readString(fitxer);
                        Gson gson = new Gson();
                        PreguntaDTO pDTO = gson.fromJson(json, PreguntaDTO.class);
                        Pregunta p = construirPreguntaDesdeDTO(pDTO);
                        preg.add(p);
                    }catch (IOException e) {
                        System.out.println(e.getMessage());
                        return new ArrayList<>();
                    }

                }
            }
        }
        //cal mirar si preg es buit?? es a dir que no existeixen preguntes
        preg.sort(Comparator.comparingInt(Pregunta::getIdPregunta));
        return preg;
    }
    /**
     * Elimina una pregunta específica d'una enquesta i totes les respostes associades a aquesta pregunta.
     * @param idPregunta L'identificador de la pregunta que es vol eliminar.
     * @param idEnquesta L'identificador de l'enquesta a la qual pertany la pregunta.
     */
    public void esborrarPregunta ( int idPregunta, int idEnquesta){
        Path carpetaPregunta = Paths.get("src/main/java/persistencia/dades/enquesta", String.valueOf(idEnquesta)
                , String.valueOf(idPregunta));
        if (Files.exists(carpetaPregunta)) {
            try {
                borrarCarpeta(carpetaPregunta);
                //actualitzem info d'enquesta tenint en compte que hem afegit una nova pregunta
               // Gson gson = new Gson();
               // Path fitxerEnq = Paths.get("src/main/java/persistencia/dades/enquesta/",Integer.toString(idEnquesta), "/info.json");
              // String json2 = Files.readString(fitxerEnq);
               // EnquestaDTO e = gson.fromJson(json2, EnquestaDTO.class);
                //e.esborrarPregunta(idPregunta);
                //String noujson = gson.toJson(e);
                //Files.writeString(fitxerEnq, noujson, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING);
            } catch (IOException e) {
                System.out.println("Error esborrant la carpeta de la pregunta: " + e.getMessage());
            }
        }else {
            //pregunta no existeix excepcio
            System.out.println("NO EXISTEIX PREGUNTA");
        }
        /*
        preguntes.remove(new Pair<>(idPregunta, idEnquesta));
        //també esborro les respostes associades a aquesta pregunta
        for (Map.Entry<Pair<String, Pair<Integer, Integer>>, Resposta<?>> r : respostes.entrySet()) {
            if (r.getKey().getSecond().getFirst() == idPregunta) {
                respostes.remove(r.getKey());
            }
        }*/
    }

    /**
     * Comprova si una enquesta amb l'identificador donat existeix al sistema.
     * @param idEnquesta identificador de l'enquesta que es vol comprovar.
     * @return true si l'enquesta existeix, false en cas contrari.
     */
    public boolean existeixEnquesta(int idEnquesta) {
        Path carpeta = Paths.get("src/main/java/persistencia/dades/enquesta", String.valueOf(idEnquesta));
        return Files.exists(carpeta) && Files.isDirectory(carpeta);
        //ABANS:return enquestes.containsKey(idEnquesta);
    }

    /**
     * Retorna una enquesta amb l'identificador donat.
     * @param idEnquesta identificador de l'enquesta que es vol retornar.
     * @return la instància d'enquesta.
     */
    public Enquesta getEnquesta(int idEnquesta) {
        File enquestaCarpeta = new File("src/main/java/persistencia/dades/enquesta/" + idEnquesta);
        if (enquestaCarpeta.exists() && enquestaCarpeta.isDirectory()) {
            String json = "";
            try {
                Path fitxer = Paths.get(enquestaCarpeta.getPath(), "info.json");
                json = Files.readString(fitxer, StandardCharsets.UTF_8);
            } catch (Exception e) {
                System.out.println("Exception at CtrlPersistencia getEnquesta: " + e);
                return null;
            }
            Gson gsonEnquesta = new GsonBuilder()
                    // Apliquem l'estratègia d'exclusió
                    .setExclusionStrategies(new EnquestaExclusionStrat())
                    .create();
            EnquestaDTO eDTO = gsonEnquesta.fromJson(json, EnquestaDTO.class);
            //falta gestionar les preguntes que te l'enquesta i els rols de moment aqui s'inicialitza com a empty
            Enquesta result = new Enquesta(eDTO.getId(), eDTO.getNom(), eDTO.getDesc());

            //Agafar totes les preguntes
            File carpeta = new File("src/main/java/persistencia/dades/enquesta/" + idEnquesta);
            File[] fitxers = carpeta.listFiles(File::isDirectory);


            ArrayList<Pregunta> llistaPreguntes = new ArrayList<>();
            if (fitxers != null) {
                // Aixo elimina duplicats (cosa que no passara) i els ordena.
                Set<File> preguntesOrdenades = new TreeSet<>(Arrays.asList(fitxers));

                for (File p : preguntesOrdenades) {
                    //Potser falten excepcions
                    llistaPreguntes.add(getPregunta(Integer.parseInt(p.getName()),idEnquesta));
                }
            }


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
                            String[] parts = rol.getName().split(".");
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
            result.setPreguntes(llistaPreguntes);
            return result;
        }else{
            throw new EnquestaNoExisteix(Integer.toString(idEnquesta));
        }
        //Aqui hauria de retornar l'equesta amb els rols que te i les preguntes que te?
        //return enquestes.get(idEnquesta); //l'antic
    }

    public void guardarAnalisiEnquesta(int idEnquesta, AnalisiEnquesta analisi) {
        Path carpetaEnquesta = Paths.get("src/main/java/persistencia/dades/enquesta", Integer.toString(idEnquesta));
        if (!Files.exists(carpetaEnquesta)) {
            throw new EnquestaNoExisteix(Integer.toString(idEnquesta));
        }
        // Fitxer específic de l'anàlisi
        Path fitxerAnalisi = carpetaEnquesta.resolve("analisi.json");
        try {
            Gson gson = new Gson();
            String json = gson.toJson(analisi, AnalisiEnquesta.class);
            Files.writeString(fitxerAnalisi, json, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Error guardant l'anàlisi de l'enquesta: " + e.getMessage());
        }
    }

    public AnalisiEnquesta getAnalisiEnquesta(int idEnquesta) {
        Path carpetaEnquesta = Paths.get("src/main/java/persistencia/dades/enquesta", Integer.toString(idEnquesta));
        if (!Files.exists(carpetaEnquesta)) {
            throw new EnquestaNoExisteix(Integer.toString(idEnquesta));
        }
        // Fitxer específic de l'anàlisi
        Path fitxerAnalisi = carpetaEnquesta.resolve("analisi.json");
        if (!Files.exists(fitxerAnalisi)) {
            throw new RuntimeException("No existeix l'anàlisi per l'enquesta " + idEnquesta);
        }
        try {
            String json = Files.readString(fitxerAnalisi, StandardCharsets.UTF_8);
            Gson gson = new Gson();
            return gson.fromJson(json, AnalisiEnquesta.class);
        } catch (IOException e) {
            throw new RuntimeException("Error llegint l'anàlisi de l'enquesta: " + e.getMessage());
        }

    }

    public int getIdMaxEnquesta() {
        Path carpetaBase = Paths.get("src/main/java/persistencia/dades/enquesta");
        if (!Files.exists(carpetaBase) || !Files.isDirectory(carpetaBase)) {
            return 0; // No hi ha enquestes
        }
        try {
            int maxId = 0;
            File [] fitxers = carpetaBase.toFile().listFiles(File::isDirectory);
            if (fitxers == null) {
                return 0; // No hi ha enquestes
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
            throw new RuntimeException("Error llegint les enquestes: " + e.getMessage());
        }
    }

    private int getNextIdPregunta(int idEnquesta) throws EnquestaNoExisteix, RuntimeException {
        Path carpetaBase = Paths.get("src/main/java/persistencia/dades/enquesta", Integer.toString(idEnquesta));
        if (!Files.exists(carpetaBase) || !Files.isDirectory(carpetaBase)) {
            throw new EnquestaNoExisteix(Integer.toString(idEnquesta));
        }
        try {
            int maxId = -1;
            File [] fitxers = carpetaBase.toFile().listFiles(File::isDirectory);
            if (fitxers == null) {
                return 0; // No hi ha enquestes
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
            throw new RuntimeException("Error llegint les enquestes: " + e.getMessage());
        }
    }



    private Pregunta construirPreguntaDesdeDTO(PreguntaDTO dto) {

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
                throw new RuntimeException("Tipus de pregunta desconegut: " + tipus);
        }
    }

    private Resposta<?> construirRespostaDesDeString(String valor, Pregunta p) {
        if (p instanceof PreguntaText pt) {
            return new RespostaText(valor, pt, null);
        }

        if (p instanceof PreguntaNumeric pn) {
            Double num = Double.parseDouble(valor);
            return new RespostaNumeric(num, pn, null);
        }

        if (p instanceof PreguntaOrdenada po) {
            int num = po.getOpcions().indexOf(valor)+1;
            return new RespostaOrdenada(num, po, null);
        }

        if (p instanceof PreguntaNoOrdenadaUnica pu) {
            return new RespostaNoOrdenadaUnica(valor, pu, null);
        }

        if (p instanceof PreguntaNoOrdenadaMultiple pm) {
            Set<String> conjunt = new HashSet<>(Arrays.asList(valor.split("&")));
            return new RespostaNoOrdenadaMultiple(conjunt, pm, null);
        }

        throw new RuntimeException("Tipus de pregunta desconegut");
    }




}
