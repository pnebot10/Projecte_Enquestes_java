package dto;


import java.util.ArrayList;
import java.util.List;

/**
 * Data Transfer Object per a la classe Enquesta.
 * Serveix per transportar informació bàsica d'una enquesta
 * entre la capa de domini i la capa de presentació (drivers o UI).
 */
public class EnquestaDTO {

    /** Identificador únic de l'enquesta */
    private int id;
    /** Nom de l'enquesta */
    private String nom;
    /** Descripció de l'enquesta */
    private String desc;
    /** Llistat de preguntes associades a l'enquesta */
    private List<PreguntaDTO> preguntes;
    /**
     * Constructora per defecte que crea una enquesta buida.
     */
    public EnquestaDTO(){

    }
    /**
     * Constructora completa sense preguntes. Assigna id, nom, descripció i creador.
     *
     * @param id Identificador únic de l'enquesta.
     * @param nom Nom de l'enquesta.
     * @param desc Descripció breu.
     */
    public EnquestaDTO(int id, String nom, String desc) {
        this.id = id;
        this.nom = nom;
        this.desc = desc;
        this.preguntes = new ArrayList<>();
    }

    /**
     * Constructora completa amb la llista de preguntes inclosa.
     *
     * @param id Identificador únic de l'enquesta.
     * @param nom Nom de l'enquesta.
     * @param desc Descripció breu.
     * @param preguntes Llista de preguntes en format {@link PreguntaDTO}.
     */
    public EnquestaDTO(int id, String nom, String desc, List<PreguntaDTO> preguntes) {
        this.id = id;
        this.nom = nom;
        this.desc = desc;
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


