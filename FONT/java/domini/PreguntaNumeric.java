package domini;
import java.util.ArrayList;
import java.util.Vector;

public class PreguntaNumeric extends Pregunta {

    //pq puguem posar al principi aquestes variables a null ha de ser Double i no double
    Double vMax;
    Double vMin;

    public PreguntaNumeric(String pregunta, boolean obligatori, Enquesta enquesta) {
        super(pregunta, obligatori,enquesta);//constructor classe Pregunta
        this.vMax = null;
        this.vMin = null;
    }

    public double distance(Resposta<?> rUser1, Resposta<?> rUser2) {

        RespostaNumeric r1 = (RespostaNumeric) rUser1;
        RespostaNumeric r2 = (RespostaNumeric) rUser2;

        // Evitem divisió per zero tot i que no hauria de passar mai
        if (vMax == vMin) return 0.0;

        Double x1 = r1.getAnswer();
        Double x2 = r2.getAnswer();

        return Math.abs(x1-x2) / (vMax - vMin);
    }

    public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
        double N = respostes.size();
        double suma = 0;
        for (Resposta<?> r : respostes) {
            RespostaNumeric r1 = (RespostaNumeric) r;
            suma += r1.getAnswer();
        }
        RespostaNumeric result = new RespostaNumeric();
        result.setAnswer(suma/N);
        return result;
    }

}
