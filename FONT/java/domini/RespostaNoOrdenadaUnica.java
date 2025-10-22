package domini;

public class RespostaNoOrdenadaUnica extends Resposta<String> {

    private String answer;

    public RespostaNoOrdenadaUnica() {}

    public RespostaNoOrdenadaUnica(String answer, Pregunta pregunta, Usuari usuari) {
        super(pregunta, usuari);
        this.answer = answer;
    }
    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

}

