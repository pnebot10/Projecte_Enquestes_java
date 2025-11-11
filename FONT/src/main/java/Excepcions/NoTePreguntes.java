package Excepcions;

public class NoTePreguntes extends RuntimeException {
    public NoTePreguntes(String message) {
        super("L'enquesta no té cap pregunta");
    }
}
