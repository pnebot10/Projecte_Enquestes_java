package domini;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Vector;


public class Usuari {
    private String username;
    private String password;
    private ArrayList<Rol> rols;
    private ArrayList<Resposta<?>> respostes;
    private ArrayList<Plantilla> plantilles;

    //constructora
    /**
     * Crea l'usuari.
     *
     * @param
     * @return
     */
    public Usuari () {
        this.username = "";
        this.password = "";
        this.respostes = new ArrayList<>();
        this.plantilles = new ArrayList<>();
        this.rols = new ArrayList<>();
    }

    public Usuari (String username, String password) {
        this.username = username;
        this.password = password;
        this.respostes = new ArrayList<>();
        this.plantilles = new ArrayList<>();
        this.rols = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String contrasenya) {
        this.password = contrasenya;
    }

    public ArrayList<Resposta<?>> getRespostes() {
        return respostes;
    }

    public void  associarRespostes(Resposta<?> resposta) {
        this.respostes.add(resposta);
    }

    public ArrayList<Plantilla> getplantillesusades () {
        return plantilles;
    }

    public void  associarplantillesusades(Plantilla plantilla) {
        this.plantilles.add(plantilla);
    }

    public ArrayList<Rol> getRols() {
        return rols;
    }

    public void afegirRol(Rol rol) {
        this.rols.add(rol);
    }

    //si volem borrar una enquesta totalment, aquesta enquesta s'anira desassociant de  tot, per tant serà
    //ella qui cridi al desassociar de l'usuari.

    /**
     * Desassocia el rol passat per paràmetre de l'usuari actual.
     * @param rol El rol que es vol desassociar de l'usuari.
     */
    public void desassociarRol(Rol rol){
        rols.remove(rol);
    }

    public void desassociarResposta(Resposta<?> r){
        respostes.remove(r);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Usuari usuari)) return false;
        return Objects.equals(username, usuari.username);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(username);
    }
}
