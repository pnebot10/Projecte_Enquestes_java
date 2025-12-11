package domini;
/**
 * Representa la relació entre un {@link Usuari} i una {@link Enquesta} mitjançant un tipus de rol.
 *
 * <p>Aquesta classe encapsula la informació necessària per determinar quin
 * tipus d’accés o permisos té un usuari sobre una enquesta concreta.
 * Cada instància de {@code Rol} uneix exactament un usuari amb una enquesta i un
 * {@link tipusRol} específic (com ara CREADOR o RESPONENT).</p>
 *
 * Per tant, els atributs necessaris per aquesta classe son: el tipus de rol i l'Enquesta i
 * l'usuari al qual se'ls hi assigna el rol.
 */
public class Rol {
    /** Tipus de rol assignat a l'usuari per a l'enquesta. */
    private tipusRol tRol;
    /** Usuari associat al rol. */
    private Usuari usuari;
    /** Enquesta associada al rol. */
    private Enquesta enquesta;

    /**
     * Creadora per defecte que crea una rol sense cap valor associat.
     */
    public Rol() {}

    /**
     * Constructora de la classe Rol. Crea i inicialitza una inctància de la classe.
     * @param tRol El tipus de rol assignat.
     * @param usuari L'usuari associat al rol.
     * @param enquesta L'enquesta sobre la qual s'aplica el rol.
     */
    public Rol (tipusRol tRol, Usuari usuari, Enquesta enquesta) {
        this.tRol = tRol;
        this.usuari = usuari;
        this.enquesta = enquesta;
    }
    /**
     * Constructora alternativa de la classe Rol.
     * Crea un rol indicant només el tipus, sense associar cap usuari ni enquesta.
     * @param tRol El tipus de rol que es vol crear.
     */
    public Rol(tipusRol tRol) {
        this.tRol = tRol;
    }

    /**
     * Retorna el tipus de rol associat.
     * @return El tipus de rol.
     */
    public tipusRol gettRol() {
        return tRol;
    }

    /**
     * Assigna el tipus de rol.
     * @param tRol El nou tipus de rol que es vol assignar.
     */
    public void settRol(tipusRol tRol) {
        this.tRol = tRol;
    }

    /**
     * Retorna l'usuari associat a aquest rol.
     * @return L'objecte Usuari vinculat al rol.
     */
    public Usuari getUsuari() {
        return usuari;
    }

    /**
     * Assigna l'usuari associat al rol.
     * @param usuari L'objecte Usuari que es vol vincular al rol.
     */
    public void setUsuari(Usuari usuari) {
        this.usuari = usuari;
    }

    /**
     * Retorna l'enquesta associada a aquest rol.
     * @return L'objecte Enquesta vinculat al rol.
     */
    public Enquesta getEnquesta() {
        return enquesta;
    }

    /**
     * Assigna l'enquesta associada al rol.
     * @param enquesta L'objecte Enquesta que es vol vincular al rol.
     */
    public void setEnquesta(Enquesta enquesta) {
        this.enquesta = enquesta;
    }

    /**
     * Esborra el rol actual, desassociant-lo tant de l'usuari com de l'enquesta
     * als quals estava vinculat.
     */
    public void esborrarRol(){
        usuari.desassociarRol(this);
        enquesta.desassociarRol(this);
        this.usuari = null;
        this.enquesta = null;
    }

    /**
     * Retorna una representació en format cadena del rol i l'enquesta associada.
     * @return Una cadena amb la informació del rol i l'enquesta.
     */
    public String rolsAmbEnquestaToString(){
        return "Rol: " + tRol + " Nom enquesta: " + enquesta.getNom() + " ID enquesta: " + enquesta.getId() + "\n";
    }
}
