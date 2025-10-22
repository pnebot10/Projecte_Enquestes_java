package domini;

public class RespostaOrdenada extends Resposta<Integer> {

    //ANSWER GUARDA LA POSICIO DE L'OPCIO ESCOLLIDA
    private int answer;

    public RespostaOrdenada() {}

    public RespostaOrdenada(Integer answer, Pregunta pregunta, Usuari usuari) {
        super(pregunta, usuari);
        this.answer = answer;
    }

    public void setAnswer(Integer answer) {
        this.answer = answer;
    }

    public Integer getAnswer() {
        return answer;
    }

}
