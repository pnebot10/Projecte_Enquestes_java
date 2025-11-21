package persistencia;

import domini.Enquesta;
import domini.Rol;
import domini.Usuari;
import domini.tipusRol;

public class RolDTO {

    private tipusRol tRol;
    private String idUsuari;
    private int idEnquesta;

    public RolDTO(tipusRol tRol, String idUsuari, int idEnquesta) {
        this.tRol = tRol;
        this.idUsuari = idUsuari;
        this.idEnquesta = idEnquesta;
    }

    public RolDTO(Rol r) {
        this.tRol = r.gettRol();
        this.idUsuari = r.getUsuari().getUsername();
        this.idEnquesta = getIdEnquesta();//r.getEnquesta().getId();
    }


    public void settRol(tipusRol tRol) {
        this.tRol = tRol;
    }
    public void setIdUsuari(String idUsuari) {
        this.idUsuari = idUsuari;
    }
    public void setIdEnquesta(int idEnquesta) {
        this.idEnquesta = idEnquesta;
    }


    public tipusRol gettRol() {
        return tRol;
    }
    public String getIdUsuari() {
        return idUsuari;
    }
    public int getIdEnquesta() {
        return idEnquesta;
    }

    public Rol DTOtoRol(Usuari u, Enquesta e) {
        return new Rol(this.gettRol(), u, e);
    }

}
