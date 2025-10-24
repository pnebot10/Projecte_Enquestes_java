package persistencia;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import domini.*;
import java.util.Vector;


public class CtrlPersistencia {
    private static CtrlPersistencia singletonObject;
    /*
     Aixo s'haura de canviar mes endavant per la persistencia en si. (JSON)
     */

    // PK (username), Atributs que guarda usuari ({username, password}, {Rol}, {Plantilla}, {Resposta})

    Map<String, Usuari> usuaris;
    Map<Integer, Enquesta> enquestes;
    
    //clau: username, (idPregunta, idEnquesta)
    Map<Pair<String, Pair<Integer, Integer>>, Resposta<?>> respostes;
    Map<Integer, Plantilla> plantilles;
    
    //clau: idPregunta, idEnquesta
    Map<Pair<Integer,Integer>,Pregunta> preguntes;
    Map<Pair<String, Integer>, Rol> rols;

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
     *
     * - Usuaris: Emmagatzema una map d'usuaris (clau: String, valor: Usuari).
     * - Enquestes: Emmagatzema una map d'enquestes (clau: Integer, valor: Enquesta).
     * - Respostes: Emmagatzema les respostes de les enquestes (clau: Pair<String, Pair<Integer, Integer>>, valor: Resposta<?>).
     * - Plantilles: Emmagatzema plantilles d'enquestes (clau: Integer, valor: Plantilla).
     * - Preguntes: Emmagatzema preguntes per a les enquestes (clau: Pair<Integer, Integer>, valor: Pregunta).
     */
    public void inicialitzar() {
        // Inicialitza altres atributs si cal
        usuaris = new HashMap<String, Usuari>(); //inicialitzo a un map buit, pero s'hauria de carrergar del fitxer
        enquestes = new HashMap<Integer, Enquesta>();
        respostes = new HashMap<Pair<String, Pair<Integer, Integer>>, Resposta<?>>();
        plantilles = new HashMap<Integer, Plantilla>();
        preguntes = new HashMap<Pair<Integer,Integer>,Pregunta>();
    }

    
    //USUARI
    
    public boolean existeixUsuari(String username) {
        return usuaris.containsKey(username);
    }


    /**
     * Crea un nou usuari amb les credencials donades.
     * @param username Nom d'usuari de la persona que es vol identificar.
     * @param pwd Contrasenya de l'usuari.
     * @return
     */
    public void crearUsuari(String username, String pwd) {
        if(username == null || pwd == null){
            //llençar excepcio que algun valor passat es null
            return;
        }
        if (!usuaris.containsKey(username)) {
            Usuari nouUsuari = new Usuari(username, pwd);
            usuaris.put(username, nouUsuari);
        }else{
            //llençar excepcio usuari ja existeix
            return;
        }
    }

    /**
     * Obté l'usuari, si el nom d'usuari i la contrasenya coincideixen.
     * @param username Nom d'usuari de la persona que es vol identificar.
     * @param pwd Contrasenya de l'usuari.
     * @return L'Usuari que coincideix amb les credencials,
     * o null si no existeix o la contrasenya no és correcta.
     */
    public Usuari getUsuari(String username, String pwd) {
        if (username == null || pwd == null){
            return null;
            //llençar excepcio que algun valor passat es null
        }
        if (usuaris.containsKey(username)) {
            Usuari u = usuaris.get(username);
            String pwd_aux = u.getPassword();
            if (pwd_aux != null && pwd_aux.equals(pwd)) {
                return u;
            }else {
                return null;
                //llençar excepcio pwd incorrecta
            }
        }else{
            //llençar excepcio no existeix usuari
            return null;
        }
    }
    
    //ENQUESTA
    
    public void guardarEnquesta(Integer idenquesta, Enquesta e) {
        enquestes.put(idenquesta, e);
    }

    /**
     * Elimina l'enquesta especificada i tots els elements associats a ella (preguntes, respostes i rol).
     *
     * @param idEnquesta L'identificador de l'enquesta que es vol eliminar.
     */
    public void esborrarEnquesta(int idEnquesta) {
        enquestes.remove(idEnquesta);
        //esborro les preguntes que tenen aquesta enquesta associada
        for (Map.Entry<Pair<Integer, Integer>, Pregunta> p : preguntes.entrySet()) {
            if (p.getKey().getSecond() == idEnquesta) {
                preguntes.remove(p.getKey());
            }
        }
        //esborro les respostes que tenen aquesta enquesta associada
        for (Map.Entry<Pair<String, Pair<Integer, Integer>>, Resposta<?>> r : respostes.entrySet()) {
            if (r.getKey().getSecond().getSecond() == idEnquesta) {
                respostes.remove(r.getKey());
            }
        }

        //esborro els rols que tenen aquesta enquesta associada
        for (Map.Entry<Pair<String, Integer>, Rol> r : rols.entrySet()) {
            if (r.getKey().getSecond() == idEnquesta) {
                rols.remove(r.getKey());
            }
        }
    }

        //RESPOSTA
        public void guardarResposta (String username,int idPregunta, int idEnquesta, Resposta<?>r){
            Pair<Integer, Integer> ids = new Pair<>(idPregunta, idEnquesta);
            Pair<String, Pair<Integer, Integer>> aux = new Pair<>(username, ids);
            respostes.put(aux, r);
        }

        public void eliminarResposta (String username,int idPregunta, int idEnquesta){
            Pair<Integer, Integer> ids = new Pair<>(idPregunta, idEnquesta);
            Pair<String, Pair<Integer, Integer>> aux = new Pair<>(username, ids);
            respostes.remove(aux);
        }

        public boolean existeixResposta (String username,int idPregunta, int idEnquesta){
            Pair<Integer, Integer> ids = new Pair<>(idPregunta, idEnquesta);
            Pair<String, Pair<Integer, Integer>> aux = new Pair<>(username, ids);
            return respostes.containsKey(aux);
        }

        public void modificarResposta (String username,int idPregunta, int idEnquesta, Resposta<?>novaResposta){
            Pair<Integer, Integer> ids = new Pair<>(idPregunta, idEnquesta);
            Pair<String, Pair<Integer, Integer>> aux = new Pair<>(username, ids);
            respostes.replace(aux, novaResposta);
        }

        //PREGUNTA
    /**
     * Guarda una nova pregunta al sistema de persistència.
     *
     * @param idPregunta L'identificador únic de la pregunta que es vol guardar.
     * @param idEnquesta L'identificador de l'enquesta a la qual s'associa la pregunta.
     * @param pregunta L'objecte Pregunta que es vol guardar al sistema de persistència.
     */
    public void guardarPregunta (int idPregunta, int idEnquesta, Pregunta pregunta){
        preguntes.put(new Pair<>(idPregunta, idEnquesta), pregunta);
    }

        public boolean existeixPregunta ( int idPregunta){
            return preguntes.containsKey(idPregunta);
        }

        public void esborrarPregunta ( int idPregunta, int idEnquesta){
            //esborro la pregunta del map
            preguntes.remove(new Pair<>(idPregunta, idEnquesta));
            //també esborro les respostes associades a aquesta pregunta
            for (Map.Entry<Pair<String, Pair<Integer, Integer>>, Resposta<?>> r : respostes.entrySet()) {
                if (r.getKey().getSecond().getFirst() == idPregunta) {
                    respostes.remove(r.getKey());
                }
            }
        }

        //AQUI ENCARA NO USAT
/*
    public algo getAllEnquestes() {return enquestes;}

    public algo getEnquesta(int idEnquesta) {return enquestes.get(idEnquesta)}

    public bool existeixEnquesta(int idEnquesta) {return enquestes.containsKey(idEnquesta);}

    public void eliminaEnquesta(int idEnquesta) {enquestes.remove(idEnquesta);}
*/
    }
