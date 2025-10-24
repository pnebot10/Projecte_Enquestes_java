package domini;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class PreguntaNoOrdenadaUnica extends PreguntaNoOrdenada {


    public PreguntaNoOrdenadaUnica () {}

    public PreguntaNoOrdenadaUnica(String pregunta, boolean obligatori, Enquesta enquesta, ArrayList<String> op) {
        super(pregunta, obligatori, enquesta, op);
    }

    public double distance(Resposta<?> rUser1, Resposta<?> rUser2) {
        RespostaNoOrdenadaUnica r1 = (RespostaNoOrdenadaUnica) rUser1;
        RespostaNoOrdenadaUnica r2 = (RespostaNoOrdenadaUnica) rUser2;

        if (r1.getAnswer().equals(r2.getAnswer())) return 0;
        return 1;
    }

    public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
        //Guardem comptadors per saber la moda
        Map<String, Integer> res = new HashMap<>();

        //Per cada resposta agafem el numero anterior i li sumem 1 (calcul moda)
        for (Resposta<?> resposta : respostes) {
            RespostaNoOrdenadaUnica r1 = (RespostaNoOrdenadaUnica) resposta;
            res.put(r1.getAnswer(), res.getOrDefault(r1.getAnswer(), 0) + 1);
        }

        //Recorrem les respostes per a saber quin es el que mes es repeteix

        //Treiem el
        int max = -1;
        String valMax = ((RespostaNoOrdenadaUnica) respostes.getFirst()).getAnswer();
        for (Map.Entry<String, Integer> r : res.entrySet()) {
            if (max < r.getValue()) {
                max = r.getValue();
                valMax = r.getKey();
            }
        }
        RespostaNoOrdenadaUnica res1 = new RespostaNoOrdenadaUnica();
        res1.setAnswer(valMax);
        return res1;
    }
}