package persistencia;

import java.util.HashMap;
import java.util.Map;
import domini.*;
import java.util.Vector;


public class CtrlPersistencia {
    private static CtrlPersistencia singletonObject;
    /*
     Aixo s'haura de canviar mes endavant per la persistencia en si. (JSON)
     */

    // PK (username), Atributs que guarda usuari ({username, password}, {Rol}, {Plantilla}, {Resposta})

    Map<String, String> usuaris;

    Map<Integer, Pair<String,Pair<String,Pair<Vector<Pair<String,String>>,Vector<Integer>>>>> enquestes;
    // idEnquesta, (nomEnquesta, (descEnquesta, (vectorRol <(nomUsuari , rol)>, vectorPreguntes <idPregunta>)))

    //Map<Integer, Plantilla> plantilles;


    private CtrlPersistencia() {
        inicialitzar();
    }
    public static CtrlPersistencia getInstance() { //CtrlPersistencia es singleton
        if (singletonObject == null) {
            singletonObject = new CtrlPersistencia();
        }
        return singletonObject;
    }

    public void inicialitzar() {
        // Inicialitza altres atributs si cal
        usuaris = new HashMap<String, String>(); //inicialitzo a un map buit, pero s'hauria de carrergar del fitxer
    }

    public void guardarUsuari(String username, String password) {
        usuaris.put(username, password);
        //JSON
    }

    public void guardarEnquesta(Integer idenquesta, String nomEnquesta, String descEnquesta, String nomUsuari, String rol, Vector<Integer> preguntes) {
        Vector<Pair<String, String>> vectorRols = new Vector<>();
        vectorRols.add(new Pair<>(nomUsuari, rol));
        Pair<Vector<Pair<String, String>>, Vector<Integer>> part3 = new Pair<>(vectorRols, preguntes);
        Pair<String, Pair<Vector<Pair<String, String>>, Vector<Integer>>> part2 = new Pair<>(descEnquesta, part3);
        Pair<String, Pair<String, Pair<Vector<Pair<String, String>>, Vector<Integer>>>> valorFinal =
                new Pair<>(nomEnquesta, part2);
        enquestes.put(idenquesta, valorFinal);

    }

    public boolean existeixUsuari(String username) {
        return usuaris.containsKey(username);
    }

    public String getPassword(String username) {
        return usuaris.get(username);
    }

    public void esborrarEnquesta(int idEnquesta) {
        enquestes.remove(idEnquesta);
    }

    //AQUI ENCARA NO USAT
/*
    public algo getAllEnquestes() {return enquestes;}

    public algo getEnquesta(int idEnquesta) {return enquestes.get(idEnquesta)}

    public bool existeixEnquesta(int idEnquesta) {return enquestes.containsKey(idEnquesta);}

    public void eliminaEnquesta(int idEnquesta) {enquestes.remove(idEnquesta);}
*/
}
