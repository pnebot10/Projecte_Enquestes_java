package domini;

import java.util.ArrayList;
import java.util.Set;

public abstract class PreguntaNoOrdenada extends Pregunta {

    //private ArrayList<String> opcions;

    private Set<String> opcions;


    public PreguntaNoOrdenada() {}


    public PreguntaNoOrdenada(String pregunta, boolean obligatori, Set<String> op) {
        super(pregunta, obligatori);
        this.opcions = op;
    }


    // Les subclasses han d'implementar aquest getter
    public abstract String getInfoExportar();

    /**
     * Esborra totes les respostes associades a aquesta pregunta.
     * També elimina la relació entre resposta i l'usuari que ha respost la pregunta.
     */
    public abstract void esborrarPregunta();

    /*
    public ArrayList<String> getOpcions() {
        //return opcions;
        return new ArrayList<>(opcions);
    }*/

    public Set<String> getOpcions() {
        return opcions;
    }

    public void setOpcio(String opcio) {
        opcions.add(opcio);
    }

    // La implementacio de distance la deixem a les subclasses (Unica / Multiple)

    public abstract double distance(Resposta<?> r, Resposta<?> r2);

    public abstract Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes);

    public abstract Resposta<?> crearResposta (Object resp, Usuari usuariActual);

}
