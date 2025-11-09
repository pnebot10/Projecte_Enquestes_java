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
    public abstract T getAnswer();

    public abstract void setAnswer(T answer);

    // Cada subclasse implementa com emmagatzema i retorna la seva Pregunta específica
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
    /**  Converteix l'atribut de resposta a String
     */
    public abstract String answerToString();

    public abstract boolean equals(Object o);

    public abstract int hashCode();
}
