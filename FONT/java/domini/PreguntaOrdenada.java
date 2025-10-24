package domini;

import java.util.ArrayList;

public class PreguntaOrdenada extends Pregunta {
    //Es de resposta unica

    private ArrayList<String> opcions;

    public PreguntaOrdenada() {}

    public PreguntaOrdenada(String pregunta, boolean obligatori, Enquesta enquesta, ArrayList<String> op) {
        super(pregunta, obligatori, enquesta);
        this.opcions = op;
    }

    public PreguntaOrdenada(ArrayList<String> opcions, String pregunta, boolean obligatori, Enquesta enquesta) {
        super(pregunta, obligatori, enquesta);
        this.opcions = opcions;
    }



    public ArrayList<String> getOpcions() {
        return opcions;
    }

    public void setOpcions(ArrayList<String> opcions) {
        this.opcions = opcions;
    }

    public void setOpcio(String opcio) {
        opcions.add(opcio);
    }


    public double distance(Resposta<?> rUser1, Resposta<?> rUser2) {

        // Evitem divisió per zero tot i que no hauria de passar mai
        if (opcions.isEmpty()) return 0.0;

        RespostaOrdenada r1 = (RespostaOrdenada) rUser1;
        RespostaOrdenada r2 = (RespostaOrdenada) rUser2;

        double max = opcions.size() - 1;

        return Math.abs(r1.getAnswer() - r2.getAnswer()) / (max);
    }

    public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
        //Guardem comptadors per saber la moda
        ArrayList<Integer> res = new ArrayList<>();

        //Inicialitzem el vector a 0
        for (int i = 0; i < respostes.size(); i++) {
            res.add(0);
        }

        //Per cada resposta agafem el numero anterior i li sumem 1
        //Com sabem que son enters ho podem fer aixi.
        for (Resposta<?> resposta : respostes) {
            RespostaOrdenada r1 = (RespostaOrdenada) resposta;
            res.set(r1.getAnswer(), res.get(r1.getAnswer()) + 1);
        }

        //Recorrem les respostes per a saber quin es el que mes es repeteix

        //Treiem el
        int max = -1;
        int idx = -1;
        for (int i = 0; i < res.size(); i++) {
            if (max < res.get(i)) {
                max = res.get(i);
                idx = i;
            }
        }

        RespostaOrdenada r1 = new RespostaOrdenada();
        r1.setAnswer(idx);
        return r1;
    }

}
