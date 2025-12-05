package dto;

/**
 * Data Transfer Object (DTO) per transportar la informació d'una Resposta.
 * És genèric perquè pot representar respostes de diferents tipus de preguntes.
 */
public class RespostaDTO {
    /**
     * Identificador de la resposta.
     */
    private int idPregunta;       // Per identificar la pregunta a la qual pertany
    /**
     * Tipus de la pregunta associada a la resposta.
     */
    private String tipus;         // Tipus de pregunta: TEXT, NUMERIC, ORDENADA, etc.
    /**
     * Resposta donada en format String.
     */
    private String resposta;      // La resposta en format String (unificada)
    /**
     * Nom de l'usuari que ha respost (opcional).
     */
    private String usuari;        // Nom d'usuari que ha respost (opcional, pot ser null)

    /**
     * Constructora per crear una resposta bàsica de pregunta qualsevol (sense usuari).
     * @param idPregunta Identificador de la pregunta associada.
     * @param tipus Tipus de la pregunta.
     * @param resposta Resposta donada en format String unificat.
     */
    public RespostaDTO(int idPregunta, String tipus, String resposta) {
        this.idPregunta = idPregunta;
        this.tipus = tipus;
        this.resposta = resposta;
    }

    /**
     * Constructora completa per emmagatzemar informació d'usuari a la resposta.
     * @param idPregunta Identificador de la pregunta associada.
     * @param tipus Tipus de la pregunta.
     * @param resposta Resposta donada en format String unificat.
     * @param usuari Nom de l'usuari que respon (pot ser null).
     */
    public RespostaDTO(int idPregunta, String tipus, String resposta, String usuari) {
        this.idPregunta = idPregunta;
        this.tipus = tipus;
        this.resposta = resposta;
        this.usuari = usuari;
    }

    // Getters
    /**
     * Retorna l'identificador de la pregunta associada.
     * @return Valor enter de l'id de la pregunta.
     */
    public int getIdPregunta() { return idPregunta; }

    /**
     * Retorna el tipus de la pregunta.
     * @return String descriptiu del tipus ("TEXT", "NUMERIC", etc.).
     */
    public String getTipus() { return tipus; }

    /**
     * Retorna la resposta donada en format String.
     * @return Cadena de la resposta.
     */
    public String getResposta() { return resposta; }

    /**
     * Retorna el nom de l'usuari que ha respost (pot ser null).
     * @return Nom d'usuari, o null si no està informat.
     */
    public String getUsuari() { return usuari; }

    // Setters
    /**
     * Assigna l'id de la pregunta.
     * @param idPregunta Nou identificador.
     */
    public void setIdPregunta(int idPregunta) { this.idPregunta = idPregunta; }

    /**
     * Assigna el tipus de la pregunta.
     * @param tipus Nou valor de tipus.
     */
    public void setTipus(String tipus) { this.tipus = tipus; }

    /**
     * Assigna la resposta textual.
     * @param resposta Cadena amb la resposta.
     */
    public void setResposta(String resposta) { this.resposta = resposta; }

    /**
     * Assigna el nom de l'usuari responent.
     * @param usuari Nou valor d'usuari.
     */
    public void setUsuari(String usuari) { this.usuari = usuari; }


    /**
     * Retorna una descripció textual de la resposta en format llegible per l'usuari.
     * @return Cadena amb identificador de pregunta, tipus, resposta i usuari (si escau).
     */
    @Override
    public String toString() {
        String s = "Pregunta ID: " + idPregunta + " (" + tipus + ")\n";
        s += "Resposta: " + (resposta != null ? resposta : "Sense resposta");
        if (usuari != null) s += "\nUsuari: " + usuari;
        return s;
    }
}
