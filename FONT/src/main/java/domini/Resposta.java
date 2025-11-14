/*
 * Classe que representa la resposta d'una de les preguntes.
 * S'utilitza un Template (T) que dependrà del subtipus de pregunta.
 * P. ex. Text guardarà un conjunt de respostes de string, és a dir,
 * type<Resposta<String>> respostes.
 *
 * Falta importar les classes que s'utilitzen:
 *   - Pregunta
 *   - Usuari
 * */

package domini;


/**
 * Representa una resposta  associada a una pregunta i a un usuari.
 *
 * <p>La classe utilitza un tipus genèric {@code T} per representar el contingut
 * de la resposta, ja que aquest pot variar segons el tipus de pregunta:
 * per exemple, {@code String} per preguntes de text, {@code Integer} per
 * preguntes numèriques, o {@code ArrayList<String>} per preguntes múltiples.</p>
 *
 * <p>Aquesta classe defineix el comportament comú de totes les respostes i
 * estableix la relació bidireccional amb {@link Pregunta} i {@link Usuari}.

 * @param <T> El tipus del valor de la resposta (p. ex. String, Integer...).
 */
public abstract class Resposta<T> {

    //Primary key && Navigability
    private Usuari usuari;


    //Creadores
    /**
     * Creadora per defecte que crea una resposta sense cap valor associat.
     */
    public Resposta() {}

    /**
     * La constructora crea i inicialitza una resposta amb l’usuari indicat per paràmetre.
     *
     * @param usuari l’usuari que ha respost la pregunta.
     */
    public Resposta(Usuari usuari) {
        this.usuari = usuari;
    }

    //Getters
    /**
     * Retorna el contingut de la resposta.
     * @return El valor de la resposta, del tipus genèric T.
     */
    public abstract T getAnswer();

    /**
     * Assigna el contingut de la resposta.
     * @param answer Valor que es vol establir com a resposta, del tipus genèric {@code T}.
     */
    public abstract void setAnswer(T answer);

    /**
     * Retorna la pregunta a la qual està associada aquesta resposta.
     * @return L’objecte Pregunta al qual pertany la resposta.
     */
    public abstract Pregunta getPregunta();

    /**
     * Retorna l'usuari associat a aquesta resposta.
     *
     * @return l'usuari que ha respost la pregunta.
     */
    public Usuari getUsuari() {
        return usuari;
    }

    /**
     * Estableix l'usuari associat a aquesta resposta.
     *
     * @param usuari l'usuari que ha respost la pregunta.
     */
    public void setUsuari(Usuari usuari) {
        this.usuari = usuari;
    }

    /**
     * Esborra la resposta específica, desassociant-la de la pregunta.
     * Aquest mètode és abstracte i ha de ser implementat per cada subclasse concreta de Resposta.
     */
    public abstract void esborrarRespostaEspecific();

    /**
     * Esborra la resposta actual, desassociant-la de l’usuari i de la pregunta.
     */
    public void esborrarResposta(){
        usuari.desassociarResposta(this);
        esborrarRespostaEspecific();
        this.usuari = null;
    }
    /**
     * Converteix l'atribut de resposta a String
     */
    public abstract String answerToString();
    /**
     * Compara si dues respostes són iguals.
     *
     * @param o Objecte a comparar.
     * @return True si són iguals, false altrament.
     */
    public abstract boolean equals(Object o);
    /**
     * Retorna el codi hash associat a la resposta.
     *
     * @return El valor hash de la resposta.
     */
    public abstract int hashCode();


}
