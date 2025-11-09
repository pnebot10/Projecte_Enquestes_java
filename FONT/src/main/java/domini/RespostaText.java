package domini;

public class RespostaText extends Resposta<String> {

    private String answer;
    // Referència específica a la pregunta
    private PreguntaText pregunta;

    /**
     * Creadora per defecte que crea una resposta de text sense cap valor associat.
     */
    public RespostaText() {}

    /**
     * La constructora crea i inicialitza una resposta de text amb la resposta indicada per paràmetre
     * i estableix les referències a la pregunta i a l’usuari que l’han generada.
     *
     * @param answer  el contingut textual de la resposta introduïda per l’usuari.
     * @param pregunta la pregunta de tipus text a la qual pertany aquesta resposta.
     * @param usuari  l’usuari que ha respost la pregunta.
     */
    public RespostaText(String answer, PreguntaText pregunta, Usuari usuari) {
        super(usuari);
        this.answer = answer;
        this.pregunta = pregunta;
    }

    /**
     * Desassocia aquesta resposta de la seva pregunta.
     * Aquest mètode fa que la resposta deixi d’apuntar a la pregunta
     */
    public void esborrarRespostaEspecific() {
        pregunta = null;
    }

    /** Setter de la resposta
     * @param answer String amb la resposta
     */
    public void setAnswer(String answer) {
        this.answer = answer;
    }

    /** Getter de la resposta
     * @return String amb la resposta
     */
    public String getAnswer() {
        return answer;
    }


    @Override
    public Pregunta getPregunta() {
        return pregunta;
    }

    /** Getter específic que retorna la pregunta com a PreguntaText
     * @return la pregunta associada a aquesta resposta
     */
    public PreguntaText getPreguntaText() {
        return pregunta;
    }

    /** Mètode que retorna la resposta en format String
     * @return Retorna un String amb la resposta
     */
    public String answerToString() {
        return answer;
    }
}
