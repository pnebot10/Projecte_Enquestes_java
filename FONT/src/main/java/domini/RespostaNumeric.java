package domini;

import java.util.Objects;
/**
 * Representa una resposta numèrica associada a una pregunta de tipus {@link PreguntaNumeric}.
 *
 * <p>El valor de la resposta és un {@code Double}, que pot representar tant nombres enters
 * com decimals. Aquesta classe concreta implementa els mètodes definits a {@link Resposta},
 * adaptats a preguntes de tipus numèric.</p>
 */
public class RespostaNumeric extends Resposta<Double> {
    /** Valor numèric de la resposta. */
    private Double answer;
    /** Pregunta de tipus numèric associada a aquesta resposta. */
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
    /**
     * Retorna la pregunta a la qual està associada aquesta resposta.
     * @return L’objecte Pregunta al qual pertany la resposta.
     */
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
    /**
     * Compara si dues respostes múltiples són iguals.
     * @param o Objecte a comparar.
     * @return True si són iguals, False altrament.
     */
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        // 2. Converteix l'objecte i compara els 3 camps
        RespostaNumeric rN = (RespostaNumeric) o; // Canvia 'RespostaNumeric' pel nom de la teva classe

        // Objects.equals gestiona els nulls de manera segura
        return Objects.equals(this.answer, rN.getAnswer()) &&
               // Objects.equals(getUsuari(), rN.getUsuari()) &&
                Objects.equals(this.pregunta.getIdPregunta(), rN.getPreguntaNumeric().getIdPregunta());
    }
    /**
     * Retorna el valor hash de la resposta múltiple.
     * @return Valor del hash calculat.
     */    public int hashCode() {
        return Objects.hash(answer/*, getUsuari()*/, pregunta);
    }



}
