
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

import java.util.Vector;


public class Plantilla {
    //Primary key
    private int idPlantilla;

    //Navigability
    private Vector<Pregunta> preguntes;

    //Creadores
    Plantilla() {}

    Plantilla(int idPlantilla) {
        this.idPlantilla = idPlantilla;
    }


    //Getters
    public int getIdPlantilla() {
        return idPlantilla;
    }

    public type<Pregunta> getPreguntes() {
        return Preguntes;
    }

    //Setters
    public void setIdPlantilla(int idPlantilla) {
        this.idPlantilla = idPlantilla;
    }

    //Associatives
    public void associaPreguntes(type<Pregunta> preguntes) {
        this.preguntes = preguntes;
    }

    public void associaPregunta(Pregunta pregunta) {
        preguntes.push_back(pregunta);
    }

}