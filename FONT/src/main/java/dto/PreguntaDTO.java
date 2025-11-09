package dto;

import java.util.List;

/**
 * Data Transfer Object per transportar la informació d'una Pregunta
 * entre la capa de domini i la capa de presentació.
 */
public class PreguntaDTO {
    private int idPregunta;
    private String question;
    private boolean obligatoria;
    private String tipus;          // Ex: "TEXT", "NUMERIC", "ORDENADA", "NOORDENADA_UNICA", etc.
    private List<String> opcions;  // Només aplicable a preguntes amb opcions (pot ser null)
    private String respostaUsuari; // Per guardar la resposta donada per l'usuari (opcional)

    public PreguntaDTO(int idPregunta, String text, boolean obligatoria, String tipus, List<String> opcions) {
        this.idPregunta = idPregunta;
        this.question = text;
        this.obligatoria = obligatoria;
        this.tipus = tipus;
        this.opcions = opcions;
    }

    // Getters
    public int getIdPregunta() { return idPregunta; }
    public String getQuestion() { return question; }
    public boolean isObligatoria() { return obligatoria; }
    public String getTipus() { return tipus; }
    public List<String> getOpcions() { return opcions; }
    public String getRespostaUsuari() { return respostaUsuari; }
    public boolean estaResposta() { return respostaUsuari != null && !respostaUsuari.isEmpty(); }
    // Setter per la resposta (quan l'usuari contesta)
    public void setRespostaUsuari(String respostaUsuari) {
        this.respostaUsuari = respostaUsuari;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(idPregunta)
                .append(". ")
                .append(question)
                .append(obligatoria ? " (obligatòria)" : "");
        if (opcions != null && !opcions.isEmpty()) {
            sb.append("\nOpcions: ").append(String.join(", ", opcions));
        }
        return sb.toString();
    }
}
