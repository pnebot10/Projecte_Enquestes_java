package domini;
import java.util.ArrayList;

/*
 Tenim tres subclasses de moment. Potser podriem afegir-ne alguna mes com podria ser Numeric
 Numeric contindria nomes un valor enter o decimal i el valor maxim i minim que pot tenir aquesta pregunta
 */

public abstract class Pregunta {
    //PROBLEMA AMB IDMAX
    private static int idMax = 0;

    private int idPregunta;
    private String question;
    private boolean obligatori;
    private ArrayList<Resposta<?>> respostes;

    //UNA PREGUNTA NO HAURIA DE TENIR L'ATRIBUT D'ENQUESTA, NOMES LA SEVA CLAU PRIMARIA ¿?
    private Enquesta  enquesta;

    public Pregunta(){}

    //Constructor
    public Pregunta(String question,boolean obligatori, Enquesta enq) {
        this.question = question;
        this.obligatori = obligatori;
        this.idPregunta = idMax++;
        this.respostes = new ArrayList<>();
        associarEnquesta(enq);
    }

    //Setter
    public void setObligatori(boolean obligatori) {
        this.obligatori = obligatori;
    }

    public void setIdPregunta() {
        this.idPregunta = idMax++;
    }

    //Associar
    public void associarResposta(Resposta<?> r) {
        respostes.add(r);
    }

    public void associarEnquesta(Enquesta enquesta) { this.enquesta = enquesta; }

    //Getters
    public boolean getObligatori() {
        return obligatori;
    }

    public String getQuestion() {
        return question;
    }

    public int getIdPregunta() {
        return idPregunta;
    }

    // Nuevo getter para las respuestas
    public ArrayList<Resposta<?>> getRespostes() {
        return respostes;
    }

    //Esborrar
    public void esborrarPregunta() {
        //PREGUNTAR falta acabar
    }

    //PRE: Les respostes no son nulles
    public abstract double distance(Resposta<?> r1, Resposta<?> r2);

    public abstract Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes);

    public void desassociarResposta(Resposta<?> r){
        respostes.remove(r);
    }

    public abstract Resposta<?> crearResposta (Object resp, Usuari usuariActual);

}
