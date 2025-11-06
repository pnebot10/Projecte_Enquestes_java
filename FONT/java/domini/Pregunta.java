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
    // Ara la llista de respostes serà mantenida per les subclasses específiques

    //UNA PREGUNTA NO HAURIA DE TENIR L'ATRIBUT D'ENQUESTA, NOMES LA SEVA CLAU PRIMARIA ¿?
    //private Enquesta  enquesta;
    /**
     * Creadora per defecte que crea una pregunta sense cap valor associat.
     */
    public Pregunta(){}

    //Constructor
    /**
     * La constructora crea i inicialitza una pregunta amb els paràmetres indicats.
     *
     * @param question el contingut textual de la pregunta.
     * @param obligatori indica si la pregunta és obligatòria o no.
     * @param enq l'enquesta a la qual pertany aquesta pregunta.
     */
    public Pregunta(String question,boolean obligatori, Enquesta enq) {
        this.question = question;
        this.obligatori = obligatori;
        this.idPregunta = idMax++;
        //associarEnquesta(enq);
    }

    //Setter
    public void setObligatori(boolean obligatori) {
        this.obligatori = obligatori;
    }

    public void setIdPregunta() {
        this.idPregunta = idMax++;
    }

    //Associar
    // Les subclasses han d'implementar com s'associen les respostes (llistes tipades)
    public abstract void associarResposta(Resposta<?> r);

    //public void associarEnquesta(Enquesta enquesta) { this.enquesta = enquesta; }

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

    // Les subclasses han d'implementar aquest getter
    public abstract ArrayList<Resposta<?>> getRespostes();

    //Esborrar

    /**
     * Esborra totes les respostes associades a aquesta pregunta.
     * També elimina la relació entre resposta i l'usuari que ha respost la pregunta.
     */
    public abstract void esborrarPregunta();

    //PRE: Les respostes no son nulles
    public abstract double distance(Resposta<?> r1, Resposta<?> r2);

    public abstract Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes);

    public abstract void desassociarResposta(Resposta<?> r);

    public abstract Resposta<?> crearResposta (Object resp, Usuari usuariActual);

}
