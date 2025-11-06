package domini;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class RespostaNoOrdenadaMultiple extends Resposta<ArrayList<String>> {

    //ANSWER GUARDA LES RESPOSTES, NO EL INDEX DE LES RESPOSTES
    private ArrayList<String> answer;
    private PreguntaNoOrdenadaMultiple pregunta;

    public RespostaNoOrdenadaMultiple() {
        answer = null;
    }

    public RespostaNoOrdenadaMultiple(ArrayList<String> answers, PreguntaNoOrdenadaMultiple pregunta, Usuari usuari) {
        super(usuari);
        this.answer = answers;
        this.pregunta = pregunta;
    }

    public void esborrarRespostaEspecific() {
        pregunta = null;
    }

    public ArrayList<String> getAnswer() {
        return answer;
    }

    public void setAnswer(ArrayList<String> answer) {
        this.answer = answer;
    }

    @Override
    public Pregunta getPregunta() { return pregunta; }

    public PreguntaNoOrdenadaMultiple getPreguntaNoOrdenadaMultiple() { return pregunta; }

}