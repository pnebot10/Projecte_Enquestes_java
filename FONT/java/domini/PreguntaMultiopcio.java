package domini;
import java.util.Vector;

public class PreguntaMultiopcio extends Pregunta {

    private Vector<String> opcions;
    private boolean respostaUnica;
    public PreguntaMultiopcio(String pregunta, boolean obligatori, Enquesta enquesta, boolean respostaUnica) {
        super(pregunta, obligatori, enquesta); //constructor classe Pregunta
        this.opcions = new Vector<>();
        this.respostaUnica = respostaUnica;
    }

    public boolean getRespostaUnica() {
        return  respostaUnica;
    }

    public void setRespostaUnica(boolean respostaUnica) {
        this.respostaUnica = respostaUnica;
    }


}
