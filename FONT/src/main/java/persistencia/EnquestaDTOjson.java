package persistencia;

import java.util.ArrayList;

public class EnquestaDTOjson {
    private int id;
    private String nom;
    private String desc;
    private ArrayList<Integer> preguntes;

    public EnquestaDTOjson(int id, String nom, String desc, ArrayList<Integer> preguntes) {
        this.id = id;
        this.nom = nom;
        this.desc = desc;
        this.preguntes = preguntes;
    }

    public void afegirPregunta(Integer id){
        preguntes.add(id);
    }

    public void esborrarPregunta(Integer id){
        preguntes.remove(id);
    }

    public Integer getId(){
        return id;
    }

    public String getNom(){
        return nom;
    }

    public String getDesc(){
        return desc;
    }

    public ArrayList<Integer> getPreguntes(){
        return preguntes;
    }
}
