package domini;

public class Rol {
    tipusRol tRol;
    Usuari usuari;
    Enquesta enquesta;

    public Rol() {}

    public Rol (tipusRol tRol, Usuari usuari, Enquesta enquesta) {
        this.tRol = tRol;
        this.usuari = usuari;
        this.enquesta =enquesta;
    }

    public Rol(tipusRol tRol) {
        this.tRol = tRol;
    }

    public tipusRol gettRol() {
        return tRol;
    }
    public void settRol(tipusRol tRol) {
        this.tRol = tRol;
    }

    public Usuari getUsuari() {
        return usuari;
    }
    public void setUsuari(Usuari usuari) {
        this.usuari = usuari;
    }

    public Enquesta getEnquesta() {
        return enquesta;
    }
    public void setEnquesta(Enquesta enquesta) {
        this.enquesta = enquesta;
    }
}
