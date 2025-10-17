package domini;

import java.util.ArrayList;
import java.util.Map;

public class Enquesta {
    /*
    Cada vegada que iniciem el projecte es posara a 0.
     */
    private static int idMax = 0;

    private int id;
    private String desc;
    private String nom;

    //String -> primary key de Usuari, Rol -> rol de l'usuari en aquesta enquesta.

    private Map<String, Rol> rols;

    private ArrayList<Pregunta> preguntes;

    //interface kmeans

    public Enquesta(String desc, String nom) {
        this.id = idMax++;
        this.desc = desc;
        this.nom = nom;

    }
    public Enquesta(){
        this.id = idMax++;
        this.desc = "";
        this.nom = "";
    }
    public Enquesta(String nom){
        this.id = idMax++;
        this.desc = "";
        this.nom = nom;
    }
    public int getId() {
        return id;
    }
    public String getDesc() {
        return desc;
    }
    public String getNom() {
        return nom;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<Pregunta> getPreguntes() {
        return preguntes;
    }

    public void setPreguntes(ArrayList<Pregunta> preguntes) {
        this.preguntes = preguntes;
    }

    public Map<String, Rol> getRols() {
        return rols;
    }

    public void setRols(Map<String, Rol> rols) {
        this.rols = rols;
    }
}
