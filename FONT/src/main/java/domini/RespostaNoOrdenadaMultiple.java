package domini;

import java.util.ArrayList;

public class RespostaNoOrdenadaMultiple extends Resposta<ArrayList<String>> {

    //ANSWER GUARDA LES RESPOSTES, NO EL INDEX DE LES RESPOSTES
    private ArrayList<String> answer;
    private PreguntaNoOrdenadaMultiple pregunta;

    /**
     * Creadora per defecte que crea una resposta no ordenada múltiple sense cap valor associat.
     */
    public RespostaNoOrdenadaMultiple() {
        answer = null;
    }

    /**
     * La constructora crea i inicialitza una resposta no ordenada múltiple amb la resposta indicada per paràmetre
     * i estableix les referències a la pregunta i a l’usuari que l’han generada.
     *
     * @param answers  el contingut textual de les respostes introduïdes per l’usuari.
     * @param pregunta la pregunta de tipus text a la qual pertany aquesta resposta.
     * @param usuari  l’usuari que ha respost la pregunta.
     */
    public RespostaNoOrdenadaMultiple(ArrayList<String> answers, PreguntaNoOrdenadaMultiple pregunta, Usuari usuari) {
        super(usuari);
        this.answer = answers;
        this.pregunta = pregunta;
    }

    /**
     * Desassocia aquesta resposta de la seva pregunta.
     * Aquest mètode fa que la resposta deixi d’apuntar a la pregunta
     */
    public void esborrarRespostaEspecific() {
        pregunta = null;
    }

    /**
     * Getter de la resposta
     * @return ArrayList<String> amb les respostes
     */
    public ArrayList<String> getAnswer() {
        return answer;
    }

    /**
     * Setter de la resposta
     * @param answer ArrayList<String> amb les respostes
     */
    public void setAnswer(ArrayList<String> answer) {
        this.answer = answer;
    }

    @Override
    public Pregunta getPregunta() { return pregunta; }

    /** Getter específic que retorna la pregunta com a PreguntaNoOrdenadaMultiple
     * @return la pregunta associada a aquesta resposta
     */
    public PreguntaNoOrdenadaMultiple getPreguntaNoOrdenadaMultiple() { return pregunta; }

    /**
     * Converteix l'atribut resposta a una cadena de text.
     * @return La representació en String de la resposta de la seguent forma:
     * [res1, res2, res3]. Sent res1, res2, res3 les respostes donades per l'usuari en string.
     */
    public String AnswerToString() {
        return answer.toString();
    }

}