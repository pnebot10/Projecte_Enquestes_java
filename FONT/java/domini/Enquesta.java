package domini;
public class Enquesta {
    private static int idMax = 0;
    private int id;
    private String desc;
    private String nom;

    private Usuari creador;

    public Enquesta(String desc, String nom) {
        this.id = idMax++;
        this.desc = desc;
        this.nom = nom;

    }
    public Enquesta(){
        this.id = idMax++;
        this.desc = "";
        this.nom = "";
    }
    public Enquesta(String nom){
        this.id = idMax++;
        this.desc = "";
        this.nom = nom;
    }
    public int getId() {
        return id;
    }
    public String getDesc() {
        return desc;
    }
    public String getNom() {
        return nom;
    }

}
