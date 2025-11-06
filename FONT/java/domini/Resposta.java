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
    Resposta() {}

    Resposta(Usuari usuari) {
        this.usuari = usuari;
    }

    //Getters
    public abstract T getAnswer();

    public abstract void setAnswer(T answer);

    // Cada subclasse implementa com emmagatzema i retorna la seva Pregunta específica
    public abstract Pregunta getPregunta();

    public Usuari getUsuari() {
        return usuari;
    }

    public void setUsuari(Usuari usuari) {
        this.usuari = usuari;
    }

    public abstract void esborrarRespostaEspecific();

    public void esborrarResposta(){
        usuari.desassociarResposta(this);
        esborrarRespostaEspecific();
        this.usuari = null;
    }

}
