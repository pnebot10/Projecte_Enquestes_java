package domini;

import java.util.ArrayList;

public abstract class PreguntaNoOrdenada extends Pregunta {

    private ArrayList<String> opcions;

    public PreguntaNoOrdenada() {}

    // Constructor base per a preguntes no ordenades
    public PreguntaNoOrdenada(String pregunta, boolean obligatori, Enquesta enquesta) {
        super(pregunta, obligatori, enquesta);
        this.opcions = new ArrayList<>();
    }

    public ArrayList<String> getOpcions() {
        return opcions;
    }

    public void setOpcio(String opcio) {
        opcions.add(opcio);
    }

    // La implementacio de distance la deixem a les subclasses (Unica / Multiple)

    public abstract double distance(Resposta<?> r, Resposta<?> r2);

    public abstract Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes);

}
