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


public class Resposta<T> {

    //Attributes
    private T answer;

    //Primary key && Navigability
    private Pregunta pregunta;
    private Usuari usuari;


    //Creadores
    Resposta() {}

    Resposta(T answer) {
        this.answer = answer;
    }

    //Getters
    public T getAnswer() {
        return answer;
    }

    public Pregunta getPregunta() {
        return pregunta;
    }

    public Usuari getUsuari() {
        return usuari;
    }

    //Setters
    public void setAnswer(T answer) {
        this.answer = answer;
    }

    public void setPregunta(Pregunta pregunta) {
        this.pregunta = pregunta;
    }

    public void setUsuari(Usuari usuari) {
        this.usuari = usuari;
    }

}
