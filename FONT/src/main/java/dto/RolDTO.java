package dto;


import domini.tipusRol;
/**
 * Classe RolDTO que representa un Data Transfer Object (DTO) per a la classe Rol.
 * Aquesta classe s'utilitza per transferir dades relacionades amb els rols dels usuaris en enquestes.
 */
public class RolDTO {
    /** Indica el tipus de rol */
    private tipusRol tRol;
    /** Identificador de l'usuari associat al rol */
    private String idUsuari;
    /** Identificador de l'enquesta associada al rol */
    private int idEnquesta;
    /**
     * Constructor per defecte de la classe RolDTO.
     * Crea una instància amb els atributs.
     * @param tRol el rol que es vol assignar
     * @param idEnquesta a l'enquesta que es vol assignar
     * @param idUsuari a l'usuari que es vol assignar
     */
    public RolDTO(tipusRol tRol, String idUsuari, int idEnquesta) {
        this.tRol = tRol;
        this.idUsuari = idUsuari;
        this.idEnquesta = idEnquesta;
    }

    /**
     * Mètode per establir el tipus de rol.
     * @param tRol el tipus de rol que es vol assignar
     */
    public void settRol(tipusRol tRol) {
        this.tRol = tRol;
    }
    /**
     * Mètode per establir l'identificador de l'usuari.
     * @param idUsuari l'identificador de l'usuari.
     */
    public void setIdUsuari(String idUsuari) {
        this.idUsuari = idUsuari;
    }
    /**
     * Mètode per establir l'identificador de l'enquesta.
     * @param idEnquesta l'identificador de l'enquesta
     */
    public void setIdEnquesta(int idEnquesta) {
        this.idEnquesta = idEnquesta;
    }

    /**
     * Mètode per obtenir el tipus de rol.
     * @return el rol assignat
     */
    public tipusRol gettRol() {
        return tRol;
    }
    /**
     * Mètode per obtenir l'identificador de l'usuari.
     * @return identificador de l'usuari
     */
    public String getIdUsuari() {
        return idUsuari;
    }
    /**
     * Mètode per obtenir l'identificador de l'enquesta.
     * @return id de l'enquesta
     */
    public int getIdEnquesta() {
        return idEnquesta;
    }
}
