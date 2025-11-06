package domini;

public class RespostaNoOrdenadaUnica extends Resposta<String> {

    private String answer;
    private PreguntaNoOrdenadaUnica pregunta;

    public RespostaNoOrdenadaUnica() {}

    public RespostaNoOrdenadaUnica(String answer, PreguntaNoOrdenadaUnica pregunta, Usuari usuari) {
        super(usuari);
        this.answer = answer;
        this.pregunta = pregunta;
    }

    public void esborrarRespostaEspecific() {
        pregunta = null;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @Override
    public Pregunta getPregunta() { return pregunta; }

    public PreguntaNoOrdenadaUnica getPreguntaNoOrdenadaUnica() { return pregunta; }

}