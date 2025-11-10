package domini;

import java.util.ArrayList;
import Excepcions.*;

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
    private AnalisiEnquesta analisiEnquesta;

    /**
     * Crea i inicialitza l'enquesta amb els paràmetres indicats.
     * Estableix un identificador únic per a l'enquesta.
     * Inicialitza les llistes de preguntes i rols associats a l'enquesta.
     *
     * @param desc la descripció de l'enquesta.
     * @param nom  el nom de l'enquesta.
     */
    public Enquesta(String desc, String nom) {
        this.id = idMax++;
        this.desc = desc;
        this.nom = nom;
        this.preguntes = new ArrayList<>();
        this.rols = new ArrayList<>();
    }

    /**
     * Creadora per defecte que crea una enquesta sense cap valor associat.
     * Estableix un identificador únic per a l'enquesta.
     * Inicialitza les llistes de preguntes i rols associats a l'enquesta.
     */
    public Enquesta(){
        this.id = idMax++;
        this.desc = "";
        this.nom = "";
        this.preguntes = new ArrayList<>();
        this.rols = new ArrayList<>();

    }

    /**
     * Crea i inicialitza l'enquesta amb el nom indicat.
     * Estableix un identificador únic per a l'enquesta.
     * Inicialitza les llistes de preguntes i rols associats a l'enquesta.
     *
     * @param nom  el nom de l'enquesta.
     */
    public Enquesta(String nom){
        this.id = idMax++;
        this.desc = "";
        this.nom = nom;
        this.preguntes = new ArrayList<>();
        this.rols = new ArrayList<>();
    }

    /**
     * Retorna l'identificador únic de l'enquesta.
     *
     * @param -
     * @return retorna l'identificador únic de l'enquesta
     */
    public int getId() {
        return id;
    }

    /**
     * Retorna la descripció de l'enquesta.
     *
     * @param -
     * @return retorna la descripció de l'enquesta
     */
    public String getDesc() {
        return desc;
    }

    /**
     * Retorna el nom de l'enquesta.
     *
     * @param -
     * @return retorna el nom de l'enquesta
     */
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

    /**
     * La funcó ens permet generar un text que conté el nom i la descripció de l'enquesta, seguits
     *  de la informació de totes les seves preguntes. Cada secció està separada
     *  pel delimitador "/_/", que permet identificar fàcilment els diferents camps de l'enquesta.
     *
     * @param -
     * @return Retorna una representació en format de text de la informació de l'enquesta
     * per tal de poder-la exportar a un fitxer.
     */
    public String getInfoExportar(){
        StringBuilder info = new StringBuilder();
        String aux = "/_/";
        //conté: nomEnquetsa/_/descripcio
        info.append(nom).append(aux).append(desc);
        //per totes les preguntes cal:
        for(Pregunta p: preguntes){
            String infoP = p.getInfoExportar();
            info.append(infoP);
        }
        return info.toString();
    }

    /**
     * El mètode cerca dins la llista de preguntes de l'enquesta una instància concreta de pregunta
     * identificada pels valors que es passen per paràmetre.
     *
     * @param question el text de la pregunta que es vol buscar.
     * @param id l'identificador de la pregunta que es vol cercar.
     *
     * @return Retorna la pregunta identificada pels paràmetres.
     * @exception PreguntaNoExisteix si no existeix cap pregunta amb els valors passats per paràmetre.
     */
    public Pregunta getPregunta(String question, int id)throws PreguntaNoExisteix{
        for(Pregunta p: preguntes){
            if(p.getQuestion().equals(question) && p.getIdPregunta() == id){
                return p;
            }
        }
        throw new PreguntaNoExisteix(question,id);
    }

    //MÈTODES PER ESBORRAR LES RELACIONS DE L'ENQUESTA
    /**
     * Esborra totes les preguntes i rols associats a l'enquesta.
     * Neteja les llistes de preguntes i rols després d'esborrar-los.
     */
    public void eliminarEnquesta(){
        eliminarPreguntes();
        eliminarRols();
        eliminarAnalisiEnquesta();
    }

    /**
     * Afegeix la pregunta passada per paràmetre a l'enquesta actual.
     * @param p La pregunta que es vol afegir a l'enquesta.
     */
    public void afegirPregunta(Pregunta p){
        if(p == null){
            // EXC La pregunta és null
        }
        if(preguntes.contains(p)){
            // EXC La pregunta ja està associada a l'enquesta
        }
        preguntes.add(p);
    }

    /**
     * Esborra totes les preguntes associades a l'enquesta i neteja la llista de preguntes.
     */
    public void eliminarPreguntes(){
        for(Pregunta p: preguntes){
            p.esborrarPregunta();
        }
        preguntes.clear();
    }

    public void eliminarPregunta(Pregunta p){
        if(p == null){
            // EXC La pregunta és null
        }
        if(!preguntes.contains(p)){
            // EXC La pregunta no està associada a l'enquesta}
        }
        p.esborrarPregunta();
        preguntes.remove(p);
    }

    /**
     * Esborra tots els rols associats a l'enquesta i neteja la llista de rols.
     */
    public void eliminarRols(){
        for (int i = 0; i < rols.size(); ++i) {
            rols.get(i).esborrarRol();
        }
        rols.clear();
    }

    /**
     * Esborra l'anàlisi d'enquesta associada a l'enquesta actual.
     */
    public void eliminarAnalisiEnquesta(){
        if(analisiEnquesta != null) analisiEnquesta.desassociaEnquesta();
        analisiEnquesta = null;
    }

    //SETTERS
    /**
     * Estableix la descripció de l'enquesta amb el valor passat per paràmetre.
     *
     * @param desc la nova descripció de l'enquesta.
     */
    public void setDesc(String desc) {
        this.desc = desc;
    }

    /**
     * Estableix el nom de l'enquesta amb el valor passat per paràmetre.
     *
     * @param nom el nou nom de l'enquesta.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Estableix l'identificador únic de l'enquesta amb el valor passat per paràmetre.
     *
     * @param id el nou identificador únic de l'enquesta.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Estableix la llista de preguntes associades a l'enquesta amb la llista passada per paràmetre.
     *
     * @param preguntes la nova llista de preguntes associades a l'enquesta.
     */
    public void setPreguntes(ArrayList<Pregunta> preguntes) {
        this.preguntes = preguntes;
    }

    /**
     * Estableix la llista de rols associats a l'enquesta amb la llista passada per paràmetre.
     *
     * @param rols la nova llista de rols associats a l'enquesta.
     */
    public void setRols(ArrayList<Rol> rols) {
        this.rols = rols;
    }

    /**
     * Afegeix el rol passat per paràmetre a l'enquesta actual.
     * @param rol El rol que es vol afegir a l'enquesta.
     */
    public void addRol(Rol rol) { this.rols.add(rol);}

    /**
     * Desassocia el rol passat per paràmetre de l'enquesta actual.
     * @param rol El rol que es vol desassociar de l'enquesta.
     */
    public void desassociarRol(Rol rol) { this.rols.remove(rol); }

    //GETTERS
    /**
     * Retorna la llista de preguntes associades a l'enquesta.
     *
     * @return la llista de preguntes associades a l'enquesta.
     */
    public ArrayList<Pregunta> getPreguntes() {
        return preguntes;
    }

    /**
     * Retorna la llista de rols associats a l'enquesta.
     *
     * @return la llista de rols associats a l'enquesta.
     */
    public  ArrayList<Rol> getRols() {
        return rols;
    }

    public String idToString(){
        return id+"."+nom;
    }

    public AnalisiEnquesta getAnalisiEnquesta() {
        return analisiEnquesta;
    }

    public void setAnalisiEnquesta(AnalisiEnquesta analisiEnquesta) {
        this.analisiEnquesta = analisiEnquesta;
    }


}
