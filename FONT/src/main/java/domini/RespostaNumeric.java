package domini;

public class RespostaNumeric extends Resposta<Double> {

    private Double answer;
    private PreguntaNumeric pregunta;

    /**
     * Creadora per defecte que crea una resposta numeric sense cap valor associat.
     */
    public RespostaNumeric() {}

    /**
     * La constructora crea i inicialitza una resposta numeric amb el valor indicat per paràmetre
     * i estableix les referències a la pregunta i a l’usuari que l’han generada.
     *
     * @param answer  el contingut textual de la resposta introduïda per l’usuari.
     * @param pregunta la pregunta de tipus text a la qual pertany aquesta resposta.
     * @param usuari  l’usuari que ha respost la pregunta.
     */
    public RespostaNumeric(Double answer, PreguntaNumeric pregunta, Usuari usuari) {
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

    /** Getter de la resposta
     * @return Double amb la resposta
     */
    public Double getAnswer() {
        return answer;
    }

    /** Setter de la resposta
     * @param answer Double amb la resposta
     */
    public void setAnswer(Double answer) {
        this.answer = answer;
    }

    @Override
    public Pregunta getPregunta() {
        return pregunta;
    }

    /** Getter específic que retorna la pregunta com a PreguntaNumeric
     * @return la pregunta associada a aquesta resposta
     */
    public PreguntaNumeric getPreguntaNumeric() {
        return pregunta;
    }

    /** Mètode que retorna la resposta en format String
     * @return Retorna un string amb la resposta de la seguent forma:
     * 4021.32189 Sent aixo un String.
     */
    public String answerToString() {
        return answer.toString();
    }

}
