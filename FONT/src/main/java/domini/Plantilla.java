
/*
 * Classe que representa una plantilla d'una enquesta. Aquesta classe no la pot modificar
 * cap usuari. Només es pot utilitzar per a poder crear una enquesta des de la plantilla.
 * Per a poder-ho fer s'haurà de fer un get de les preguntes (getPreguntes) i crear una nova
 * enquesta associant-li un duplicat del ""set"" de preguntes.
 *
 * !!!
 *
 * Falta importar les classes que s'utilitzen:
 *   - Pregunta
 * Falta pensar el tipus d'estructura de dades utilitzada per a guardar les preguntes.
 * Ha de ser del mateix tipus que d'enquesta a pregunta.
 * */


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
    private int idPlantilla;
    private String nomPlantilla;

    //Navigability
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
     */
    public Plantilla(int idPlantilla, String nomPlantilla) {
        this.idPlantilla = idPlantilla;
        this.nomPlantilla = nomPlantilla;
        this.preguntes = new ArrayList<>();
    }

    /**
     * Crea i inicialitza una plantilla amb un identificador i una llista de preguntes associades.
     *
     * @param idPlantilla L'identificador únic de la plantilla.
     * @param preguntes La llista de preguntes que formen part de la plantilla.
     */
    public Plantilla(int idPlantilla, ArrayList<Pregunta> preguntes, String nomPlantilla) {
        this.idPlantilla = idPlantilla;
        this.preguntes = preguntes;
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
    public String getNomPlantilla() {
        return nomPlantilla;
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