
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


public class Plantilla {
    //Primary key
    private int idPlantilla;

    //Navigability
    private ArrayList<Pregunta> preguntes;

    //Creadores
    public Plantilla() {
        this.preguntes = new ArrayList<>();
    }

    public Plantilla(int idPlantilla) {

        this.idPlantilla = idPlantilla;
        this.preguntes = new ArrayList<>();
    }
    public Plantilla(int idPlantilla, ArrayList<Pregunta> preguntes) {
        this.idPlantilla = idPlantilla;
        this.preguntes = preguntes;
    }


    //Getters
    public int getIdPlantilla() {
        return idPlantilla;
    }

    public ArrayList<Pregunta> getPreguntes() {
        return preguntes;
    }

    //Setters
    public void setIdPlantilla(int idPlantilla) {
        this.idPlantilla = idPlantilla;
    }

    //Associatives
    public void associaPreguntes(ArrayList<Pregunta> preguntes) {
        this.preguntes = preguntes;
    }

    public void associaPregunta(Pregunta pregunta) {
        preguntes.add(pregunta);
    }

}