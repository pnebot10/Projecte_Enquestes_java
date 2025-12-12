package domini;

import java.util.ArrayList;
import Excepcions.*;

/**
 * Representa una enquesta dins del sistema.
 *
 * <p>L'identifica l'id i el nom i conté una descripció amb informació de l'enquesta.
 * Una enquesta conté un conjunt de preguntes, una llista de rols que defineixen
 * els usuaris que poden interactuar-hi (creadors, responents)
 * i, opcionalment, un objecte {@link AnalisiEnquesta} associat per analitzar-ne
 * les respostes.</p>
 */
public class Enquesta {
    /** Identificador màxim utilitzat per assignar nous IDs d'enquesta. */
    //private static int idMax;
    /** Identificador únic de l'enquesta. */
    private int id;
    /** Descripció de l'enquesta. */
    private String desc;
    /** Nom de l'enquesta. */
    private String nom;

    /** Llista de rols associats a l'enquesta. */
    private ArrayList<Rol> rols;
    /** Llista de preguntes associades a l'enquesta. */
    private ArrayList<Pregunta> preguntes;
    /** Objecte d'anàlisi associat a l'enquesta. */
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
        //this.id = idMax++;
        this.desc = desc;
        this.nom = nom;
        this.preguntes = new ArrayList<>();
        this.rols = new ArrayList<>();
    }

    /**
     * Creadora per defecte que crea una enquesta amb els valors passats per paràmetre.
     * Inicialitza les llistes de preguntes i rols associats a l'enquesta.
     * @param desc la descripció de l'enquesta
     * @param nom el nom de l'enquesta
     * @param id l'id identificatiu de l'enquesta
     */
    public Enquesta(Integer id, String nom, String desc){
        this.id = id;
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
       // this.id = idMax++;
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
        //this.id = idMax++;
        this.desc = "";
        this.nom = nom;
        this.preguntes = new ArrayList<>();
        this.rols = new ArrayList<>();
    }

    /**
     * Retorna l'identificador únic de l'enquesta.

     * @return retorna l'identificador únic de l'enquesta
     */
    public int getId() {
        return id;
    }

    /**
     * Retorna la descripció de l'enquesta.

     * @return retorna la descripció de l'enquesta
     */
    public String getDesc() {
        return desc;
    }

    /**
     * Retorna el nom de l'enquesta.
     * @return retorna el nom de l'enquesta
     */
    public String getNom() {
        return nom;
    }

    /**
     * Consulta el nom d'usuari del creador de l'enquesta.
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
     * @param id l'identificador de la pregunta que es vol cercar.
     *
     * @return Retorna la pregunta identificada pels paràmetres.
     * @exception PreguntaNoExisteix si no existeix cap pregunta amb els valors passats per paràmetre.
     */
    public Pregunta getPregunta(int id) throws PreguntaNoExisteix{
        for(Pregunta p: preguntes){
            if(p.getIdPregunta() == id){
                return p;
            }
        }
        throw new PreguntaNoExisteix(id);
    }

    //MÈTODES PER ESBORRAR LES RELACIONS DE L'ENQUESTA
    /**
     * Esborra totes les preguntes, rols i analisis associats a l'enquesta.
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
     * @exception IllegalArgumentException quan la pregunta que es vol afegir es null.
     * @exception PreguntaJaExisteix quan l'enquesta ja té la pregunta passada per paràmetre.
     */
    public void afegirPregunta(Pregunta p) throws IllegalArgumentException, PreguntaJaExisteix{
        if(p == null){
            throw new IllegalArgumentException("La pregunta no pot ser nul·la.");
        }
        if(preguntes.contains(p)){
            throw new PreguntaJaExisteix(p.getQuestion(), p.getIdPregunta());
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

    /**
     * Esborra la pregunta associada a l'enquesta
     *
     * @param p la pregunta que es vol eliminar de l'enquesta.
     * @exception IllegalArgumentException quan la pregunta que es vol esborrar és null.
     * @exception PreguntaNoExisteix quan la pregunta indicada per paràmetre no està associada a l'enquesta.
     */
    public void eliminarPregunta(Pregunta p)throws IllegalArgumentException,PreguntaNoExisteix {
        if(p == null){
            throw new IllegalArgumentException("La pregunta que es vol eliminar no pot ser null");
        }
        if(!preguntes.contains(p)){
            throw new PreguntaNoExisteix(p.getQuestion(), p.getIdPregunta());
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

    /*
     * Estableix l'identificador maxim utilitzat per assignar nous IDs d'enquesta.
     *
    public static void setIdMax(int idMax) {
        Enquesta.idMax = idMax;
    }*/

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

    /**
     * Retorna una representació en format de text de l'identificador de l'enquesta.
     *
     * @return una cadena amb el format "id.nom" que identifica l'enquesta.
     */
    public String idToString(){
        return id+"."+nom;
    }

    /**
     * Retorna l'objecte AnalisiEnquesta associat a l'enquesta actual.
     *
     * @return l'objecte d'anàlisi associat a l'enquesta.
     */
    public AnalisiEnquesta getAnalisiEnquesta() {
        return analisiEnquesta;
    }


    /**
     * Assigna un nou objecte AnalisiEnquesta a l'enquesta actual.
     *
     * @param analisiEnquesta l'objecte d'anàlisi que es vol associar a l'enquesta.
     */
    public void setAnalisiEnquesta(AnalisiEnquesta analisiEnquesta) {
        this.analisiEnquesta = analisiEnquesta;
    }


    /**
     * Converteix la informació de l'enquesta a string
     *
     * @param mostrarResposta boolea que ens indica si es vol convertir a string la resposta.
     * @param username string que ens indica l'username de l'usuari que ha fet la resposta que volem
     * @return la informació de l'enquesta en format string.
     */
    public String enquestaToString(boolean mostrarResposta, String username){
        String res = "INFROMACIO ENQUESTA\nId enquesta:" + id + "\nnom: " + nom + "\ndesc: " + desc + "\n";
        //preguntes de l'enquesta
        for(Pregunta p: preguntes){
            res += p.preguntaToString(mostrarResposta,username) + "\n";
        }
        return res;
    }


}
