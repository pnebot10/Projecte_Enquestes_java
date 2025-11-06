package domini;

public class RespostaText extends Resposta<String> {

    private String answer;
    // Referència específica a la pregunta
    private PreguntaText pregunta;

    public RespostaText() {}

    public RespostaText(String answer, PreguntaText pregunta, Usuari usuari) {
        super(usuari);
        this.answer = answer;
        this.pregunta = pregunta;
    }

    public void esborrarRespostaEspecific() {
        pregunta = null;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getAnswer() {
        return answer;
    }

    // Getter específic que retorna la pregunta com a PreguntaText
    @Override
    public Pregunta getPregunta() {
        return pregunta;
    }

    public PreguntaText getPreguntaText() {
        return pregunta;
    }

}
