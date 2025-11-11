package dto;

import domini.tipusRol;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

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

    public EnquestaDTO(int id, String nom, String desc, String creador) {
        this.id = id;
        this.nom = nom;
        this.desc = desc;
        this.creador = creador;
        this.preguntes = new ArrayList<>();
    }

    public EnquestaDTO(int id, String nom, String desc, String creador, List<PreguntaDTO> preguntes) {
        this.id = id;
        this.nom = nom;
        this.desc = desc;
        this.creador = creador;
        this.preguntes = preguntes != null ? preguntes : new ArrayList<>();
    }

    // Getters
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getDesc() { return desc; }
    public String getCreador() { return creador; }
    public List<PreguntaDTO> getPreguntes() { return preguntes; }

    // Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setDesc(String desc) { this.desc = desc; }
    public void setCreador(String creador) { this.creador = creador; }
    public void setPreguntes(List<PreguntaDTO> preguntes) { this.preguntes = preguntes; }

    @Override
    public String toString() {
        return id + ". " + nom + " — " + desc;
    }
}


