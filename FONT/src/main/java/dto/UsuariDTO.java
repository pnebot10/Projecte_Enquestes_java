package dto;

/**
 * Data Transfer Object (DTO) per a l'usuari.
 * Emmagatzema les dades bàsiques d'un usuari, com el nom d'usuari i la contrasenya.
 */
public class UsuariDTO {
    /** Nom d'usuari de l'usuari */
    private String username;
    /** Contrasenya de l'usuari */
    private String password;
    /** Creadora per defecte */
    public UsuariDTO() {}
    /** Creadora amb paràmetres
     * @param username Nom d'usuari
     * @param password Contrasenya
     */
    public UsuariDTO(String username, String password) {
        this.username = username;
        this.password = password;
    }
    /** Permet rebrer el nom d'usuari
     * @return Nom d'usuari
     */
    public String getUsername() {
        return username;
    }
    /** Permet establir el nom d'usuari
     * @param username Nom d'usuari
     */
    public void setUsername(String username) {
        this.username = username;
    }
    /** Permet rebre la contrasenya
     * @return Contrasenya
     */
    public String getPassword() {
        return password;
    }
    /** Permet establir la contrasenya
     * @param password Contrasenya
     */
    public void setPassword(String password) {
        this.password = password;
    }

}
