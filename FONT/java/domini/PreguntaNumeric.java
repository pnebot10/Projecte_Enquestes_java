package domini;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Vector;

public class PreguntaNumeric extends Pregunta {

    //pq puguem posar al principi aquestes variables a null ha de ser Double i no double
    Double vMax;
    Double vMin;

    /**
     * Constructor de la classe PreguntaNumeric amb els atributs pregunta, obligatori i enquesta
     *
     * @param pregunta String de la pregunta que es vol fer
     * @param obligatori Boolean que indica si la pregunta es obligatoria a contestar o no
     * @param enquesta Enquesta a la que pertany la pregunta
     */
    public PreguntaNumeric(String pregunta, boolean obligatori, Enquesta enquesta) {
        super(pregunta, obligatori,enquesta);//constructor classe Pregunta
        this.vMax = null;
        this.vMin = null;
    }

    /**
     * Constructor buit de la classe PreguntaNumeric
     *
     * @param rUser1 Resposta de l'usuari 1 que es vol comparar
     * @param rUser2 Resposta de l'usuari 2 que es vol comparar
     * @return Distance retorna un double que indica la distancia que hi ha entre les dues respostes dels usuaris.
     * Per tal de calcular la distancia es fa servir la formula: |x1 - x2| / (vMax - vMin). Sent x1 i x2 les respostes dels usuaris,
     * vMax el valor maxim de totes les respostes a la pregunta i vMin el valor minim. En cas de que alguna de les respostes sigui null,
     * es considera que la distancia es 1. En cas de que les dues respostes siguin null, la distancia es 0. En cas de que vMax sigui igual a
     * vMin, considerant que els usuaris només han agafat una opció i per evitar divisio per zero la distancia es directament 0.
     */
    public double distance(Resposta<?> rUser1, Resposta<?> rUser2) {
        //Mirem condicions inicials, tot i que no haurien de passar
        //Primer, evitem dividir per zero. Despres mirem si alguna de les respostes es null, llavors si les dues son null tornem 0, si nomes una es null tornem 1.
        if (vMax.equals(vMin)) return 0.0;
        else if (rUser1 == null && rUser2 == null) return 0;
        else if (rUser1==null || rUser2==null) return 1;

        RespostaNumeric r1 = (RespostaNumeric) rUser1;
        RespostaNumeric r2 = (RespostaNumeric) rUser2;
        Double x1 = r1.getAnswer();
        Double x2 = r2.getAnswer();
        //Comprovem que cap de les dues respostes sigui null. Mateix cas que amb resposta, nomes que ara amb el resultat de la resposta.
        if (x1 == null && x2 == null) return 0;
        else if (x1==null || x2==null) return 1;

        return Math.abs(x1-x2) / (vMax - vMin);
    }

    /**
     * Mètode per calcular el centroid d'un conjunt de respostes numèriques.
     * El centroid es calcula com la mitjana aritmètica de les respostes no null.
     * Si no hi ha cap resposta vàlida, el centroid serà null.
     *
     * @param respostes Llista d'objectes Resposta<?> que contenen les respostes numèriques.
     * @return Un objecte Resposta<?> de tipus numeric que representa el centroid calculat.
     * Si no hi ha respostes, o totes són null, el centroid serà una RespostaNumeric amb valor null.
     */
    public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
        RespostaNumeric result = new RespostaNumeric();
        double N = respostes.size();


        double suma = 0;
        for (Resposta<?> r : respostes) {
            RespostaNumeric r1 = (RespostaNumeric) r;
            if (r1.getAnswer() == null) {
                N -= 1;
            } else suma += r1.getAnswer();
        }

        //Si no hi ha cap resposta, llavors el centroid sera 0.
        if (N == 0) return result;

        result.setAnswer(suma/N);
        return result;
    }

    public Resposta<?> crearResposta(Object resp,Usuari u) {
        Double respostadouble = Double.valueOf(String.valueOf(resp));
        return new RespostaNumeric(respostadouble, this, u);
    }
}
