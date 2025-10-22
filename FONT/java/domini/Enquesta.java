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

    private ArrayList<Rol> rols;
    private ArrayList<Pregunta> preguntes;

    //interface kmeans

    public Enquesta(String desc, String nom) {
        this.id = idMax++;
        this.desc = desc;
        this.nom = nom;
        this.preguntes = new ArrayList<>();
        this.rols = new ArrayList<>();


    }
    public Enquesta(){
        this.id = idMax++;
        this.desc = "";
        this.nom = "";
        this.preguntes = new ArrayList<>();
        this.rols = new ArrayList<>();

    }
    public Enquesta(String nom){
        this.id = idMax++;
        this.desc = "";
        this.nom = nom;
        this.preguntes = new ArrayList<>();
        this.rols = new ArrayList<>();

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

    /**
     * Consulta el nom d'usuari del creador de l'enquesta.
     *
     * @param -
     * @return retorna el nom d'usuari del creador de l'enquesta
     */
    public String getCreador(){
        for(Rol r: rols){
            if(r.gettRol().equals(tipusRol.CREADOR)){
                return r.getUsuari().getUsername();
            }
        }
        return null;
    }

    //MÈTODES PER ESBORRAR LES RELACIONS DE L'ENQUESTA
    public void eliminarPeguntes(){
        for(Pregunta p: preguntes){
            for(Resposta<?> r : p.getRespostes()){ //ja impl oriol
                r.getUsuari().desassociarResposta(r);
            }
            p.esborrarPregunta();
        }
    }

    public void eliminarRols(){
        for(Rol r: rols){
            r.getUsuari().desassociarRol(r);
        }
    }

    //SETTERS
    public void setDesc(String desc) {
        this.desc = desc;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setPreguntes(ArrayList<Pregunta> preguntes) {
        this.preguntes = preguntes;
    }
    public void setRols(ArrayList<Rol> rols) {
        this.rols = rols;
    }

    public void addRol(Rol rol) {
        this.rols.add(rol);
    }

    //GETTERS
    public ArrayList<Pregunta> getPreguntes() {
        return preguntes;
    }
    public  ArrayList<Rol> getRols() {
        return rols;
    }


}
