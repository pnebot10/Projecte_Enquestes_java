package dto;

/**
 * Data Transfer Object (DTO) per transportar la informació d'una Resposta.
 * És genèric perquè pot representar respostes de diferents tipus de preguntes.
 */
public class RespostaDTO {
    private int idPregunta;       // Per identificar la pregunta a la qual pertany
    private String tipus;         // Tipus de pregunta: TEXT, NUMERIC, ORDENADA, etc.
    private String resposta;      // La resposta en format String (unificada)
    private String usuari;        // Nom d'usuari que ha respost (opcional, pot ser null)

    public RespostaDTO(int idPregunta, String tipus, String resposta) {
        this.idPregunta = idPregunta;
        this.tipus = tipus;
        this.resposta = resposta;
    }

    public RespostaDTO(int idPregunta, String tipus, String resposta, String usuari) {
        this.idPregunta = idPregunta;
        this.tipus = tipus;
        this.resposta = resposta;
        this.usuari = usuari;
    }

    // Getters
    public int getIdPregunta() { return idPregunta; }
    public String getTipus() { return tipus; }
    public String getResposta() { return resposta; }
    public String getUsuari() { return usuari; }

    // Setters
    public void setIdPregunta(int idPregunta) { this.idPregunta = idPregunta; }
    public void setTipus(String tipus) { this.tipus = tipus; }
    public void setResposta(String resposta) { this.resposta = resposta; }
    public void setUsuari(String usuari) { this.usuari = usuari; }

    @Override
    public String toString() {
        String s = "Pregunta ID: " + idPregunta + " (" + tipus + ")\n";
        s += "Resposta: " + (resposta != null ? resposta : "Sense resposta");
        if (usuari != null) s += "\nUsuari: " + usuari;
        return s;
    }
}
