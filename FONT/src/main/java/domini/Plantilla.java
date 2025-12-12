package domini;

import java.util.ArrayList;
/**
 * Representa una plantilla d’enquesta utilitzada com a base per crear noves enquestes.
 *
 * <p>Una plantilla conté un conjunt de preguntes predefinides que es poden reutilitzar
 * per generar una nova instància d’{@link Enquesta}. Els usuaris no poden modificar
 * una plantilla directament; només poden utilitzar-la per duplicar-ne les preguntes
 * i generar una nova enquesta personalitzada.</p>
 */

public class Plantilla {
    //Primary key
    /** Identificador únic de la plantilla.*/
    private int idPlantilla;
    /** Nom de la plantilla.*/
    private String nomPlantilla;
    /** Descripcio de la plantilla.*/
    private String descripcioPlantilla;

    /** Llista de preguntes associades a la plantilla.*/
    private ArrayList<Pregunta> preguntes;

    //Creadores
    /**
     * Creadora per defecte que crea una plantilla sense cap valor associat.
     */
    public Plantilla() {
        this.preguntes = new ArrayList<>();
    }

    /**
     * Crea una plantilla amb un identificador específic i inicialitza la llista de
     * preguntes com a buida.
     *
     * @param idPlantilla L'identificador únic de la plantilla.
     * @param nomPlantilla el nom de la plantilla
     * @param descripcioPlantilla la descripcio de la plantilla
     */
    public Plantilla(int idPlantilla, String nomPlantilla, String descripcioPlantilla) {
        this.idPlantilla = idPlantilla;
        this.nomPlantilla = nomPlantilla;
        this.descripcioPlantilla = descripcioPlantilla;
        this.preguntes = new ArrayList<>();
    }

    /**
     * Crea i inicialitza una plantilla amb un identificador i una llista de preguntes associades.
     *
     * @param idPlantilla L'identificador únic de la plantilla.
     * @param preguntes La llista de preguntes que formen part de la plantilla.
     * @param nomPlantilla el nom de la plantilla
     * @param descripcioPlantilla la descripcio de la plantilla
     */
    public Plantilla(int idPlantilla, ArrayList<Pregunta> preguntes, String nomPlantilla, String descripcioPlantilla) {
        this.idPlantilla = idPlantilla;
        this.preguntes = preguntes;
        this.descripcioPlantilla = descripcioPlantilla;
        this.nomPlantilla =  nomPlantilla;
    }

    //Getters
    /**
     * Retorna l'identificador únic de la plantilla.
     * @return L'identificador de la plantilla.
     */
    public int getIdPlantilla() {
        return idPlantilla;
    }

    /**
     * Retorna el nom de la plantilla.
     * @return El nom de la plantilla.
     */
    public String getNomPlantilla() {
        return nomPlantilla;
    }

    /**
     * Retorna la descripcio de la plantilla.
     * @return la descripcio de la plantilla.
     */
    public String getDescripcioPlantilla() {
        return descripcioPlantilla;
    }

    /**
     * Retorna totes les preguntes associades a la plantilla.
     * @return Una llista amb totes les preguntes que formen part de la plantilla.
     */
    public ArrayList<Pregunta> getPreguntes() {
        return preguntes;
    }

    //Setters
    /**
     * Assigna un nou identificador a la plantilla.
     * @param idPlantilla El nou identificador únic.
     */
    public void setIdPlantilla(int idPlantilla) {
        this.idPlantilla = idPlantilla;
    }

    //Associatives
    /**
     * Assigna una nova llista de preguntes a la plantilla. Substitueix totes les preguntes
     * actuals per les noves preguntes passades com a paràmetre.
     *
     * @param preguntes La nova llista de preguntes que es vol associar a la plantilla.
     */
    public void associaPreguntes(ArrayList<Pregunta> preguntes) {
        this.preguntes = preguntes;
    }

    /**
     * Afegeix una pregunta a la plantilla.
     *
     * @param pregunta La pregunta que es vol afegir a la plantilla.
     */
    public void associaPregunta(Pregunta pregunta) {
        preguntes.add(pregunta);
    }

}