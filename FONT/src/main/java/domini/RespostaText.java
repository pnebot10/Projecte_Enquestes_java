package domini;

import java.util.Objects;


/**
 * Representa una resposta textual associada a una pregunta de tipus {@link PreguntaText}.
 *
 * <p>Conté el contingut de la resposta introduïda per l’usuari, així com les referències
 * a la pregunta i a l’usuari que l’han generada. Aquesta classe concreta implementa
 * els mètodes abstractes definits a {@link Resposta}, adaptats al tipus de dades
 * {@code String}.</p>

 */
public class RespostaText extends Resposta<String> {
    /** Contingut textual de la resposta. */
    private String answer;
    /** Pregunta de tipus text associada a aquesta resposta. */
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
    /**
     * Retorna la pregunta a la qual està associada aquesta resposta.
     * @return L’objecte Pregunta al qual pertany la resposta.
     */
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
    /**
     * Compara si dues respostes múltiples són iguals.
     * @param o Objecte a comparar.
     * @return True si són iguals, False altrament.
     */
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        // 2. Converteix l'objecte i compara els 3 camps
        RespostaText rN = (RespostaText) o; // Canvia 'RespostaNumeric' pel nom de la teva classe

        // Objects.equals gestiona els nulls de manera segura
        return Objects.equals(this.answer, rN.getAnswer()) &&
        //        Objects.equals(getUsuari(), rN.getUsuari()) &&
                Objects.equals(this.pregunta.getIdPregunta(), rN.getPreguntaText().getIdPregunta());
    }
    /**
     * Retorna el valor hash de la resposta múltiple.
     * @return Valor del hash calculat.
     */
    public int hashCode() {
        return Objects.hash(answer/*, getUsuari()*/, pregunta);
    }

}
