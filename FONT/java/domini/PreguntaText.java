package domini;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

public class PreguntaText extends Pregunta {

    public PreguntaText(String pregunta, boolean obligatori, Enquesta enquesta) {
        super(pregunta, obligatori, enquesta); //constructor classe Pregunta
    }


    public double distance(Resposta<?> rUser1, Resposta<?> rUser2) {

        RespostaText r1 = (RespostaText) rUser1;
        RespostaText r2 = (RespostaText) rUser2;

        int length1 = r1.getAnswer().length();
        int length2 = r2.getAnswer().length();

        double dLocal = lev(r1.getAnswer(), r2.getAnswer(), length1, length2) - Math.abs(length1 - length2);
        dLocal = dLocal/(Math.max(length1,length2)-Math.abs(length1-length2));

        return dLocal;
    }

    /**
     * Calcula la distancia de Levenshtein entre dues cadenes de text.
     * @param S1 La primera cadena de text.
     * @param S2 La segona cadena de text.
     * @param l1 La longitud de la primera cadena.
     * @param l2 La longitud de la segona cadena.
     * @return La distancia de Levenshtein entre les dues cadenes.
     */

    private int lev(String S1, String S2, int l1, int l2) {

        if (Math.min(l1, l2) == 0) {
            return Math.max(l1, l2);
        }
        int lev1 = lev(S1, S2,l1 - 1, l2) + 1;
        int lev2 = lev(S1, S2, l1, l2 - 1) + 1;
        int lev3 = lev(S1, S2, l1 - 1, l2 - 1);

        if (S1.charAt(l1 - 1) != S2.charAt(l2 - 1)) lev3++;

        return Math.min(lev1, Math.min(lev2, lev3));
    }

    public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
        Map<Resposta<?>, Integer> comptadors = new HashMap<>();
        //wow s'ha de saber si una paraula es un nom o no, llavors treure la paraula que mes es repeteix
    }

}
