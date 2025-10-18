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
import java.util.ArrayList;

public class Resposta {

    //Attributes
    private  ArrayList<String> answer;
    //Resposta unica o multiple
    private boolean respostaUnica;

    //Primary key && Navigability
    private Pregunta pregunta;
    private Usuari usuari;



    //Creadores
    Resposta() {}

    Resposta(ArrayList<String> answer, boolean respostaUnica) {
        this.answer = answer;
        this.respostaUnica = respostaUnica;
    }

    //Getters
    public ArrayList<String> getAnswer() {
        return answer;
    }
    
    public boolean getrespostaUnica() {
        return respostaUnica;
    }

    public void setRespostaUnica(boolean respostaUnica) {
        this.respostaUnica = respostaUnica;
    }

    public Pregunta getPregunta() {
        return pregunta;
    }

    public Usuari getUsuari() {
        return usuari;
    }

    //Setters

    public void setAnswer(ArrayList<String> answer) {
        this.answer = answer;
    }

    public void setPregunta(Pregunta pregunta) {
        this.pregunta = pregunta;
    }

    public void setUsuari(Usuari usuari) {
        this.usuari = usuari;
    }

}
