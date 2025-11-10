package Excepcions;

public class UsuariJaHaRespostPregunta extends UsuariExceptions {
    public UsuariJaHaRespostPregunta() {
        super();
    }
    public UsuariJaHaRespostPregunta(String s) {
        super("L'usuari ja ha respost la pregunta " + s + ".");
    }
}