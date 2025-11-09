package domini;

public class RespostaOrdenada extends Resposta<Integer> {

    //ANSWER GUARDA LA POSICIO DE L'OPCIO ESCOLLIDA COMENÇANT PER 0 FINS A N-1
    private Integer answer;
    private PreguntaOrdenada pregunta;

    /**
     * Creadora per defecte que crea una resposta ordenada sense cap valor associat.
     */
    public RespostaOrdenada() {}

    /**
     * La constructora crea i inicialitza una respostaOrdenada amb l'integer indicat per paràmetre
     * i estableix les referències a la pregunta i a l’usuari que l’han generada.
     *
     * @param answer  el contingut textual de la resposta introduïda per l’usuari.
     * @param pregunta la pregunta de tipus text a la qual pertany aquesta resposta.
     * @param usuari  l’usuari que ha respost la pregunta.
     */
    public RespostaOrdenada(Integer answer, PreguntaOrdenada pregunta, Usuari usuari) {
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
     * @param answer Integer amb la resposta
     */
    public void setAnswer(Integer answer) { this.answer = answer; }

    /** Getter de la resposta
     * @return Integer amb la resposta
     */
    public Integer getAnswer() { return answer; }

    @Override
    public Pregunta getPregunta() { return pregunta; }

    /** Getter específic que retorna la pregunta com a PreguntaOrdenada
     * @return la pregunta associada a aquesta resposta
     */
    public PreguntaOrdenada getPreguntaOrdenada() { return pregunta; }

    /** Mètode que retorna la resposta en format String
     * @return Retorna un String amb la resposta de la forma:
     * 4314 Sent aixo un String.
     */
    public String answerToString() {
        return answer.toString();
    }
}
