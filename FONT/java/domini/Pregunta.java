package domini;
import java.util.ArrayList;
import java.util.Map;

public class Pregunta {
    private int idPregunta;
    private String question;
    private boolean obligatori;
    //PROBLEMA AMB IDMAX
    private static int idMax = 0;

    private Enquesta  enquesta;
    private ArrayList<Resposta<?>> respostes;


    public Pregunta(String question,boolean obligatori, Enquesta enq) {
        this.question = question;
        this.obligatori = obligatori;
        this.idPregunta = idMax++;
        this.respostes = new ArrayList<>();
        associarEnquesta(enq);
    }

    //Setter
    public void setObligatori(boolean obligatori) {this.obligatori = obligatori;}
    public void setIdPregunta() { this.idPregunta = idMax++; }

    //Associar
    public void associarResposta(Resposta<?> r) {respostes.add(r); }
    public void associarEnquesta(Enquesta enquesta) { this.enquesta = enquesta; }

    //Getters
    public boolean getObligatori() { return obligatori;}
    public String getQuestion() { return question;}
    public int getIdPregunta() { return idPregunta; }

    //Esborrar
    public void esborrarPregunta() {
        //PREGUNTAR falta acabar
    }

}
