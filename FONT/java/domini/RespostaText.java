package domini;

public class RespostaText extends Resposta<String> {

    private String answer;

    public RespostaText() {}

    public RespostaText(String answer, Pregunta pregunta, Usuari usuari) {
        super(pregunta, usuari);
        this.answer = answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getAnswer() {
        return answer;
    }

}
