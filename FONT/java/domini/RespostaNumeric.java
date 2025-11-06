package domini;

public class RespostaNumeric extends Resposta<Double> {

    private Double answer;
    private PreguntaNumeric pregunta;

    public RespostaNumeric() {}

    public RespostaNumeric(Double answer, PreguntaNumeric pregunta, Usuari usuari) {
        super(usuari);
        this.answer = answer;
        this.pregunta = pregunta;
    }

    public void esborrarRespostaEspecific() {
        pregunta = null;
    }

    public Double getAnswer() {
        return answer;
    }

    public void setAnswer(Double answer) {
        this.answer = answer;
    }

    @Override
    public Pregunta getPregunta() {
        return pregunta;
    }

    public PreguntaNumeric getPreguntaNumeric() {
        return pregunta;
    }

}
