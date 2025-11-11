package Excepcions;

public class NoTePreguntes extends RuntimeException {
    public NoTePreguntes() {
        super("L'enquesta no té cap pregunta");
    }
}
