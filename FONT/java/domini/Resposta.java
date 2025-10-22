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
    private Pregunta pregunta;
    private Usuari usuari;


    //Creadores
    Resposta() {}

    Resposta(Pregunta pregunta, Usuari usuari) {
        this.pregunta = pregunta;
        this.usuari = usuari;
    }

    //Getters
    public abstract T getAnswer();

    public abstract void setAnswer(T answer);

    public Pregunta getPregunta() {
        return pregunta;
    }

    public Usuari getUsuari() {
        return usuari;
    }


    public void setPregunta(Pregunta pregunta) {
        this.pregunta = pregunta;
    }

    public void setUsuari(Usuari usuari) {
        this.usuari = usuari;
    }

}
