package domini;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class RespostaNoOrdenadaMultiple extends Resposta<ArrayList<String>> {

    //ANSWER GUARDA LES RESPOSTES, NO EL INDEX DE LES RESPOSTES
    private ArrayList<String> answer;

    public RespostaNoOrdenadaMultiple() {
        answer = null;
    }

    public RespostaNoOrdenadaMultiple(ArrayList<String> answers, Pregunta pregunta, Usuari usuari) {
        super(pregunta, usuari);
        this.answer = answers;
    }

    public ArrayList<String> getAnswer() {
        return answer;
    }

    public void setAnswer(ArrayList<String> answer) {
        this.answer = answer;
    }


}