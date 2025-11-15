package domini;
import java.util.ArrayList;
import java.util.Objects;
import Excepcions.*;

/**
 * Aquesta classe fa referència a les persones que utilitzaràn l'aplicació. Aquestes persones estàn identificades al sistema
 * pel seu nom d'usuari i per accedir (iniciar sessió) al sistema necessitaràn aquest no d'usuari i la seva contrasenya.
 *
 *
 * <p>Un usuari pot tenir múltiples rols en diferents enquestes (com a creador o respondent),
 * així com diverses respostes i plantilles associades. Aquesta classe s’encarrega de mantenir
 * aquestes relacions i proporcionar mètodes per gestionar-les.</p>
 *
 */
public class Usuari {
    /**Nom d'usuari que identifica de manera única a l'usuari dins del sistema.*/
    private String username;
    /**Contrasenya associada a l'usuari per a l'autenticació dins del sistema.*/
    private String password;
    /**Llista de rols que l'usuari té en diferents enquestes.*/
    private ArrayList<Rol> rols;
    /**Llista de respostes proporcionades per l'usuari a diferents preguntes d'enquestes.*/
    private ArrayList<Resposta<?>> respostes;
    /**Llista de plantilles utilitzades per l'usuari.*/
    private ArrayList<Plantilla> plantilles;

    //constructora
    /**
     * Creadora per defecte que crea una Usuari sense cap valor associat.
     */
    public Usuari () {
        this.username = "";
        this.password = "";
        this.respostes = new ArrayList<>();
        this.plantilles = new ArrayList<>();
        this.rols = new ArrayList<>();
    }

    /**
     * Crea un nou usuari amb nom i contrasenya.
     *També inicialitza les llistes de rols, respostes i plantilles com a buides.
     *
     * @param username El nom d'usuari.
     * @param password La contrasenya de l'usuari.
     */
    public Usuari (String username, String password) {
        this.username = username;
        this.password = password;
        this.respostes = new ArrayList<>();
        this.plantilles = new ArrayList<>();
        this.rols = new ArrayList<>();
    }

    /**
     * Retorna el nom d'usuari.
     * @return El nom d'usuari actual.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Assigna un nou nom d'usuari.
     * @param username El nom d'usuari que es vol assignar.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Retorna la contrasenya de l'usuari.
     * @return La contrasenya actual de l'usuari.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Assigna una contrasenya a l'usuari.
     * @param contrasenya la contrasenya que es vol assignar a l'usuari.
     */
    public void setPassword(String contrasenya) {
        this.password = contrasenya;
    }

    /**
     * Retorna totes les respostes associades a aquest usuari.
     * @return Una llista amb totes les respostes de l'usuari.
     */
    public ArrayList<Resposta<?>> getRespostes() {
        return respostes;
    }

    /**
     * Afegeix una nova resposta a la llista de respostes de l'usuari.
     * @param resposta La resposta que es vol associar a l'usuari.
     */
    public void  associarRespostes(Resposta<?> resposta) {
        this.respostes.add(resposta);
    }

    /**
     * Retorna totes les plantilles utilitzades per l'usuari.
     * @return Una llista amb les plantilles associades a l'usuari.
     */
    public ArrayList<Plantilla> getplantillesusades () {
        return plantilles;
    }

    /**
     * Retorna la plantilla identificada per l'identificador donat.
     *
     * @param id L'identificador únic de la plantilla.
     * @return La plantilla que correspon a l'identificador indicat.
     * @throws PlantillaNoExistent Si no existeix cap plantilla amb aquest identificador.
     */
    public Plantilla getPlantilla (int id) throws PlantillaNoExistent{
        for (Plantilla p : plantilles) {
            if (p.getIdPlantilla() == id) {
                return p;
            }
        }
        throw new PlantillaNoExistent(id);
    }

    /**
     * Afegeix una plantilla a la llista de plantilles utilitzades per l'usuari.
     * @param plantilla La plantilla que es vol associar a l'usuari.
     */
    public void  associarplantillesusades(Plantilla plantilla) {
        this.plantilles.add(plantilla);
    }

    /**
     * Retorna tots els rols associats a l'usuari.
     * @return Una llista amb els rols de l'usuari.
     */
    public ArrayList<Rol> getRols() {
        return rols;
    }

    /**
     * Afegeix un nou rol a l'usuari.
     * @param rol El rol que es vol afegir.
     */
    public void afegirRol(Rol rol) {
        this.rols.add(rol);
    }

    /**
     * Retorna el rol de l'usuari associat a una enquesta concreta.
     * @param idNom Cadena amb el format "id.nom" que identifica l'enquesta.
     * @return El rol associat a l'enquesta especificada.
     */
    public Rol getRolEnquesta(String idNom){
        for(Rol r : rols){
            if((r.getEnquesta().idToString()).equals(idNom)){
                return r;
            }
        }
        return new Rol();
    }

    /**
     * Desassocia el rol passat per paràmetre de l'usuari actual.
     * @param rol El rol que es vol desassociar de l'usuari.
     */
    public void desassociarRol(Rol rol){
        rols.remove(rol);
    }

    /**
     * Desassocia la resposta passada per paràmetre de l'usuari actual.
     * @param r La resposta que es vol desassociar.
     */
    public void desassociarResposta(Resposta<?> r){
        respostes.remove(r);
    }

    /**
     * Compara aquest objecte amb un altre per determinar si són iguals.
     * <p>
     * Dos objectes {@code Usuari} són considerats iguals si tenen el mateix valor de {@code username}.
     * </p>
     *
     * @param o Objecte amb el qual comparar.
     * @return {@code true} si aquest objecte i l'altre tenen el mateix {@code username}; {@code false} altrament.
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Usuari usuari)) return false;
        return Objects.equals(username, usuari.username);
    }
    /**
     * Retorna el codi hash d'aquest usuari basant-se en el camp {@code username}.
     *
     * @return Valor hash del {@code username}.
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(username);
    }

    /**
     * Retorna una representació en format cadena dels rols associats a l'usuari.
     *
     * @return Una cadena amb la informació dels rols de l'usuari.
     */
    public String rolsUsuariToString(){
        String res = "Rols de l'usuari " + this.username + ":\n";
        for( Rol r : rols){
            res += r.rolsAmbEnquestaToString();
        }
        if(rols.isEmpty()) res += "L'usuari no té cap rol assignat.\n";
        return res;
    }
}
