package domini;
import java.util.Vector;


public class Usuari {
    private String username;
    private String password;
    private Vector<Object> enquestesCreades;
    private Vector<Object> enquestesAmbAcces;
    private Vector<Object> respostes;
    private Vector<Object> plantillesusades;

    //constructora

    public Usuari () {
        this.username = "";
        this.password = "";
        this.enquestesCreades = new Vector<>();
        this.enquestesAmbAcces = new Vector<>();
        this.respostes = new Vector<>();
        this.plantillesusades = new Vector<>();
    }

    public Usuari (String username, String password) {
        this.username = username;
        this.password = password;
        this.enquestesCreades = new Vector<>();
        this.enquestesAmbAcces = new Vector<>();
        this.respostes = new Vector<>();
        this.plantillesusades = new Vector<>();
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

    public Vector<Object> getenquestesCreades() {
        return enquestesCreades;
    }

    public void  associarenquestesCreades(Object enquesta) {
        this.enquestesCreades.add(enquesta);
    }

    public Vector<Object> getEnquestesAmbAcces() {
        return enquestesAmbAcces;
    }

    public void  associarenquestesAmbAcces (Object enquesta) {
        this.enquestesAmbAcces.add(enquesta);
    }

    public Vector<Object> getRespostes() {
        return respostes;
    }

    public void  associarRespostes(Object resposta) {
        this.respostes.add(resposta);
    }
    public Vector<Object> getplantillesusades () {
        return plantillesusades;
    }

    public void  associarplantillesusades(Object plantilla) {
        this.plantillesusades.add(plantilla);
    }

    public void crearEnquesta (String nom, String desc) {
        Enquesta novaenquesta = new Enquesta();
        novaenquesta.setNom(nom);
        novaenquesta.setDesc(desc);
        novaenquesta.setCreador(this);
        this.enquestesCreades.add(novaenquesta);
        this.enquestesAmbAcces.add(novaenquesta);
    }

    //només pot borrar una enquesta el seu creador
    public void desassociarenquestaCreada (Enquesta enquesta) {
        if (enquesta.getCreador == this) {
            this.enquestesCreades.remove(enquesta);
        }
        else {
            System.out.println("No pots fer aixo!");
        }
    }
    public void desassociarenquestaAmbAcces (Enquesta enquesta) {
        if (enquesta.getCreador == this) {
            this.enquestesAmbAcces.remove(enquesta);
        }
        else {
            System.out.println("No pots fer aixo!");
        }
    }
    public void desassociarrespostes (Enquesta enquesta) {
        if (enquesta.getCreador == this) {
            this.respostes.remove(enquesta);
        }
        else {
            System.out.println("No pots fer aixo!");
        }
    }
    //si volem borrar una enquesta totalment, aquesta enquesta s'anira desassociant de  tot, per tant serà
    //ella qui cridi al desassociar de l'usuari.
}
