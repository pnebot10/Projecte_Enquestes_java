package dto;

import java.util.List;

/**
 * DTO per representar una plantilla d'enquesta (sense lògica de domini).
 * S'utilitza per guardar/carregar plantilles de persistència (JSON)
 * i per passar-les a la capa de presentació.
 */
public class PlantillaDTO {

    /** Identificador únic de la plantilla. */
    private int id;

    /** Nom de la plantilla. */
    private String nom;

    /** Descripció breu de la plantilla. */
    private String descripcio;

    /** Llista de preguntes de la plantilla. */
    private List<PreguntaDTO> preguntes;

    public PlantillaDTO(int id, String nom, String descripcio, List<PreguntaDTO> preguntes) {
        this.id = id;
        this.nom = nom;
        this.descripcio = descripcio;
        this.preguntes = preguntes;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public List<PreguntaDTO> getPreguntes() {
        return preguntes;
    }
}

