package dto;

import java.util.List;

/**
 * Data Transfer Object per transportar la informació d'una Pregunta
 * entre la capa de domini i la capa de presentació.
 */
public class PreguntaDTO {

    /** Identificador únic de la pregunta. */
    private int idPregunta;
     /** Enunciat o text de la pregunta. */
    private String question;
     /** Indica si la pregunta és obligatòria. */
    private boolean obligatoria;
     /** Tipus de la pregunta. */
    private String tipus;          // Ex: "TEXT", "NUMERIC", "ORDENADA", "NOORDENADAUNICA", etc.
   /** Llista d'opcions de resposta (si escau). */
    private List<String> opcions;  // Només aplicable a preguntes amb opcions (pot ser null)
    /** Resposta donada per l'usuari (pot ser null si no ha respost). */
     private String respostaUsuari; // Per guardar la resposta donada per l'usuari (opcional)

    /**
     * Constructora completa de PreguntaDTO.
     *
     * @param idPregunta Identificador únic de la pregunta.
     * @param text Enunciat de la pregunta.
     * @param obligatoria Cert si la pregunta és obligatòria.
     * @param tipus Tipus de la pregunta (ex: "TEXT", "NUMERIC", "ORDENADA"...).
     * @param opcions Llista d'opcions de resposta (només per preguntes amb opcions).
     */
    public PreguntaDTO(int idPregunta, String text, boolean obligatoria, String tipus, List<String> opcions) {
        this.idPregunta = idPregunta;
        this.question = text;
        this.obligatoria = obligatoria;
        this.tipus = tipus;
        this.opcions = opcions;
    }

    // Getters
    /**
     * Retorna l'identificador de la pregunta.
     * @return Valor enter que identifica la pregunta.
     */
    public int getIdPregunta() { return idPregunta; }

    /**
     * Retorna el text o enunciat de la pregunta.
     * @return Cadena amb la pregunta.
     */
    public String getQuestion() { return question; }

    /**
     * Indica si la pregunta és obligatòria.
     * @return True si la pregunta és obligatòria; False altrament.
     */
    public boolean isObligatoria() { return obligatoria; }

    /**
     * Retorna el tipus de la pregunta.
     * @return Cadena amb el tipus ("TEXT", "NUMERIC", "ORDENADA", etc.).
     */
    public String getTipus() { return tipus; }

    /**
     * Retorna la llista d'opcions de resposta (si escau).
     * @return Llista amb les opcions de la pregunta.
     */
    public List<String> getOpcions() { return opcions; }

    /**
     * Retorna la resposta de l'usuari, si ha respost.
     * @return Cadena amb la resposta de l'usuari.
     */
    public String getRespostaUsuari() { return respostaUsuari; }

    /**
     * Indica si l'usuari ha contestat la pregunta.
     * @return True si la resposta no és nul·la ni buida.
     */
    public boolean estaResposta() { return respostaUsuari != null && !respostaUsuari.isEmpty(); }


    // Setter per la resposta (quan l'usuari contesta)

    /**
     * Assigna la resposta de l'usuari a la pregunta.
     * @param respostaUsuari Cadena amb la resposta.
     */
    public void setRespostaUsuari(String respostaUsuari) {
        this.respostaUsuari = respostaUsuari;
    }


    /**
     * Retorna la representació en format text de la pregunta i les opcions.
     * @return Cadena amb la visualització principal de la pregunta.
     */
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
