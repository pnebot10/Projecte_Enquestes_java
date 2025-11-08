package domini;

public class RespostaNoOrdenadaUnica extends Resposta<String> {

    private String answer;
    private PreguntaNoOrdenadaUnica pregunta;

    /**
     * Creadora per defecte que crea una resposta no ordenada única sense cap valor associat.
     */
    public RespostaNoOrdenadaUnica() {}

    /**
     * La constructora crea i inicialitza una resposta no ordenada única amb la resposta indicada per paràmetre
     * i estableix les referències a la pregunta i a l’usuari que l’han generada.
     *
     * @param answer  el contingut textual de la resposta introduïda per l’usuari.
     * @param pregunta la pregunta de tipus text a la qual pertany aquesta resposta.
     * @param usuari  l’usuari que ha respost la pregunta.
     */
    public RespostaNoOrdenadaUnica(String answer, PreguntaNoOrdenadaUnica pregunta, Usuari usuari) {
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

    /**
     * Getter de la resposta
     * @return String amb la resposta
     */
    public String getAnswer() {
        return answer;
    }

    /**
     * Setter de la resposta
     * @param answer String amb la resposta
     */
    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @Override
    public Pregunta getPregunta() { return pregunta; }

    /** Getter específic que retorna la pregunta com a PreguntaNoOrdenadaUnica
     * @return la pregunta associada a aquesta resposta
     */
    public PreguntaNoOrdenadaUnica getPreguntaNoOrdenadaUnica() { return pregunta; }
    /**
     * Mètode que retorna la resposta en format String
     * @return Retorna la resposta en format String
     */
    public String AnswerToString() {
        return answer;
    }

}