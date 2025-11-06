package domini;

import java.util.ArrayList;

public abstract class PreguntaNoOrdenada extends Pregunta {

    private ArrayList<String> opcions;

    public PreguntaNoOrdenada() {}


    public PreguntaNoOrdenada(String pregunta, boolean obligatori, Enquesta enquesta, ArrayList<String> op) {
        super(pregunta, obligatori, enquesta);
        this.opcions = op;
    }
    public abstract void esborrarPregunta();

    public ArrayList<String> getOpcions() {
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
