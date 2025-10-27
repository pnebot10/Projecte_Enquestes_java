package domini;

public class RespostaNumeric extends Resposta<Double> {

    private Double answer;

    public RespostaNumeric() {
        answer = null;
    }

    public RespostaNumeric(Double answer, Pregunta pregunta, Usuari usuari) {
        super(pregunta, usuari);
        this.answer = answer;
    }

    public Double getAnswer() {
        return answer;
    }

    public void setAnswer(Double answer) {
        this.answer = answer;
    }

}
