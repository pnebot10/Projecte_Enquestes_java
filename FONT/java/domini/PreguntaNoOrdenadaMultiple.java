package domini;

import java.util.*;

public class PreguntaNoOrdenadaMultiple extends PreguntaNoOrdenada {

    public PreguntaNoOrdenadaMultiple () {}

    public PreguntaNoOrdenadaMultiple(String pregunta, boolean obligatori, Enquesta enquesta, ArrayList<String> op) {
        super(pregunta, obligatori, enquesta, op);
    }

    @Override
    public double distance(Resposta<?> rUser1, Resposta<?> rUser2) {

        RespostaNoOrdenadaMultiple r1 = (RespostaNoOrdenadaMultiple) rUser1.getAnswer();
        RespostaNoOrdenadaMultiple r2 = (RespostaNoOrdenadaMultiple) rUser2.getAnswer();


        // Convertir a sets de strings
        Set<String> s1 = new HashSet<> (r1.getAnswer());
        Set<String> s2 = new HashSet<> (r2.getAnswer());

        if (s1.isEmpty() && s2.isEmpty()) return 0.0;

        Set<String> interseccio = new HashSet<>(s1);

        interseccio.retainAll(s2);

        Set<String> unio = new HashSet<>(s1);

        unio.addAll(s2);

        double jaccard = (double) interseccio.size() / (double) unio.size();
        return 1.0 - jaccard;
    }

    public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
        //NO SE SI S'HA DE RETORNAR LES N MES COMUNES POSANT QUE TOTES ELLES DONEN LA FREQ. MAX, O NOMES UNA

        Map<String, Integer> res = new HashMap<>();

        //Per cada resposta agafem el numero anterior i li sumem 1 (calcul moda)
        for (Resposta<?> resposta : respostes) {
            RespostaNoOrdenadaMultiple r1 = (RespostaNoOrdenadaMultiple) resposta.getAnswer();
            for (String s : r1.getAnswer()) {
                res.put(s, res.getOrDefault(s, 0) + 1);
            }
        }

        //Recorrem les respostes per a saber quin es el que mes es repeteix

        //Treiem el
        int max = -1;
        ArrayList<String> valMax = ((RespostaNoOrdenadaMultiple) respostes.getFirst()).getAnswer();
        for (Map.Entry<String, Integer> r : res.entrySet()) {
            if (max < r.getValue()) {
                max = r.getValue();
                valMax = new ArrayList<>();
                valMax.add(r.getKey());
            } else valMax.add(r.getKey());
        }
        RespostaNoOrdenadaMultiple res1 = new RespostaNoOrdenadaMultiple();
        res1.setAnswer(valMax);
        return res1;
    }

}

