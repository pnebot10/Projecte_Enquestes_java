package dto;


import java.util.ArrayList;
import java.util.List;

/**
 * Data Transfer Object per a la classe Enquesta.
 * Serveix per transportar informació bàsica d'una enquesta
 * entre la capa de domini i la capa de presentació (drivers o UI).
 */
public class EnquestaDTO {
    private int id;
    private String nom;
    private String desc;
    private String creador;
    private List<PreguntaDTO> preguntes;

    public EnquestaDTO(){

    }
    /**
     * Constructora completa sense preguntes. Assigna id, nom, descripció i creador.
     *
     * @param id Identificador únic de l'enquesta.
     * @param nom Nom de l'enquesta.
     * @param desc Descripció breu.
     * @param creador Nom del creador de l'enquesta.
     */
    public EnquestaDTO(int id, String nom, String desc, String creador) {
        this.id = id;
        this.nom = nom;
        this.desc = desc;
        this.creador = creador;
        this.preguntes = new ArrayList<>();
    }

    /**
     * Constructora completa sense preguntes ni creador. Assigna id, nom i descripció.
     *
     * @param id Identificador únic de l'enquesta.
     * @param nom Nom de l'enquesta.
     * @param desc Descripció breu.
     *
     */
    public EnquestaDTO(int id, String nom, String desc) {
        this.id = id;
        this.nom = nom;
        this.desc = desc;
        this.creador = "";
        this.preguntes = new ArrayList<>();
    }
    /**
     * Constructora completa amb la llista de preguntes inclosa.
     *
     * @param id Identificador únic de l'enquesta.
     * @param nom Nom de l'enquesta.
     * @param desc Descripció breu.
     * @param creador Nom del creador de l'enquesta.
     * @param preguntes Llista de preguntes en format {@link PreguntaDTO}.
     */
    public EnquestaDTO(int id, String nom, String desc, String creador, List<PreguntaDTO> preguntes) {
        this.id = id;
        this.nom = nom;
        this.desc = desc;
        this.creador = creador;
        this.preguntes = preguntes != null ? preguntes : new ArrayList<>();
    }

    // Getters
    /**
     * Retorna l'identificador de l'enquesta.
     * @return Valor enter que identifica l'enquesta.
     */
    public int getId() { return id; }

    /**
     * Retorna el nom de l'enquesta.
     * @return Cadena amb el nom de l'enquesta.
     */
    public String getNom() { return nom; }

    /**
     * Retorna la descripció de l'enquesta.
     * @return Cadena amb la descripció.
     */
    public String getDesc() { return desc; }

    /**
     * Retorna el nom del creador de l'enquesta.
     * @return Cadena amb el nom del creador.
     */
    public String getCreador() { return creador; }

    /**
     * Retorna la llista de preguntes en format {@link PreguntaDTO}.
     * @return Llista de preguntes de l'enquesta.
     */
    public List<PreguntaDTO> getPreguntes() { return preguntes; }

    // Setters
    /**
     * Assigna el nom de l'enquesta.
     * @param nom Cadena amb el nou nom.
     */
    public void setNom(String nom) { this.nom = nom; }


    /**
     * Assigna la descripció de l'enquesta.
     * @param desc Cadena amb la nova descripció.
     */
    public void setDesc(String desc) { this.desc = desc; }



    /**
     * Assigna el nom del creador.
     * @param creador Cadena amb el nou nom de creador.
     */
    public void setCreador(String creador) { this.creador = creador; }

    /**
     * Assigna la llista de preguntes en format {@link PreguntaDTO}.
     * @param preguntes Nova llista de preguntes.
     */
    public void setPreguntes(List<PreguntaDTO> preguntes) { this.preguntes = preguntes; }

    /**
     * Retorna la representació en format text de l'enquesta (id, nom, descripció).
     * @return Cadena amb la informació principal de l'enquesta.
     */

    @Override
    public String toString() {
        return id + ". " + nom + " — " + desc;
    }
}


