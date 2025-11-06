package domini;

public class RespostaOrdenada extends Resposta<Integer> {

    //ANSWER GUARDA LA POSICIO DE L'OPCIO ESCOLLIDA COMENÇANT PER 0 FINS A N-1
    private int answer;
    private PreguntaOrdenada pregunta;

    public RespostaOrdenada() {}

    public RespostaOrdenada(Integer answer, PreguntaOrdenada pregunta, Usuari usuari) {
        super(usuari);
        this.answer = answer;
        this.pregunta = pregunta;
    }

    public void esborrarRespostaEspecific() {
        pregunta = null;
    }

    public void setAnswer(Integer answer) { this.answer = answer; }

    public Integer getAnswer() { return answer; }

    @Override
    public Pregunta getPregunta() { return pregunta; }

    public PreguntaOrdenada getPreguntaOrdenada() { return pregunta; }

}
