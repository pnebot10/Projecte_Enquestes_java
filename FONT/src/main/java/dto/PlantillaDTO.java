package dto;

import java.util.List;

/**
 * Data Transfer Object (DTO) que representa una plantilla d’enquesta.
 * <p>
 * Aquesta classe no conté lògica de domini i s’utilitza per:
 * <ul>
 *   <li>Guardar i carregar plantilles des de la capa de persistència (JSON).</li>
 *   <li>Transferir informació de plantilles entre les capes de domini i presentació.</li>
 * </ul>
 */
public class PlantillaDTO {

    /** Identificador únic de la plantilla. */
    private int id;

    /** Nom de la plantilla. */
    private String nom;

    /** Descripció breu de la plantilla. */
    private String descripcio;

    /** Llista de preguntes que formen la plantilla. */
    private List<PreguntaDTO> preguntes;

    /**
     * Crea un nou DTO de plantilla amb tota la seva informació.
     *
     * @param id identificador únic de la plantilla
     * @param nom nom de la plantilla
     * @param descripcio descripció breu de la plantilla
     * @param preguntes llista de preguntes associades a la plantilla
     */
    public PlantillaDTO(int id, String nom, String descripcio, List<PreguntaDTO> preguntes) {
        this.id = id;
        this.nom = nom;
        this.descripcio = descripcio;
        this.preguntes = preguntes;
    }

    /**
     * Retorna l’identificador de la plantilla.
     *
     * @return identificador de la plantilla
     */
    public int getId() {
        return id;
    }

    /**
     * Retorna el nom de la plantilla.
     *
     * @return nom de la plantilla
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retorna la descripció de la plantilla.
     *
     * @return descripció de la plantilla
     */
    public String getDescripcio() {
        return descripcio;
    }

    /**
     * Retorna la llista de preguntes de la plantilla.
     *
     * @return llista de preguntes associades
     */
    public List<PreguntaDTO> getPreguntes() {
        return preguntes;
    }
}
