package domini;

import java.util.Objects;
import java.util.Set;


/**
 * Representa una resposta associada a una pregunta de tipus {@link PreguntaNoOrdenadaMultiple}.
 *
 * <p>En aquest tipus de resposta, l’usuari selecciona una o més opcions d’entre
 * diverses disponibles.
 * Aquesta classe concreta implementa els mètodes definits a {@link Resposta},
 * adaptats al tipus {@code String}.</p>

 */
public class RespostaNoOrdenadaMultiple extends Resposta<Set<String>> {

    //ANSWER GUARDA LES RESPOSTES, NO EL INDEX DE LES RESPOSTES
    /** Conjunt de respostes seleccionades per l’usuari.*/
    private Set<String> answer;
    /** Pregunta de tipus {@link PreguntaNoOrdenadaMultiple} a la qual pertany aquesta resposta.*/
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
    public RespostaNoOrdenadaMultiple(Set<String> answers, PreguntaNoOrdenadaMultiple pregunta, Usuari usuari) {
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
     * @return ArrayList&lt;String&gt; amb les respostes
     */
    public Set<String> getAnswer() {
        return answer;
    }


    /**
     * Setter de la resposta
     * @param answer ArrayList&lt;String&gt; amb les respostes
     */
    public void setAnswer(Set<String> answer) {
        this.answer = answer;
    }

    @Override
    /**
     * Retorna la pregunta a la qual està associada aquesta resposta.
     * @return L’objecte Pregunta al qual pertany la resposta.
     */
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
    public String answerToString() {
        String ret = "";
        boolean first = true;
        for(String s : answer) {
            if(first) {
                ret = s;
                first = false;
            }
            else{
                ret += "&" + s;
            }
        }
        return ret;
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
        RespostaNoOrdenadaMultiple rN = (RespostaNoOrdenadaMultiple) o; // Canvia 'RespostaNumeric' pel nom de la teva classe

        // Objects.equals gestiona els nulls de manera segura
        return Objects.equals(this.answer, rN.getAnswer()) &&
              //  Objects.equals(getUsuari(), rN.getUsuari()) &&
                Objects.equals(this.pregunta.getIdPregunta(), rN.getPreguntaNoOrdenadaMultiple().getIdPregunta());
    }
    /**
     * Retorna el valor hash de la resposta múltiple.
     * @return Valor del hash calculat.
     */
    public int hashCode() {
        return Objects.hash(answer/*, getUsuari()*/, pregunta);
    }

}