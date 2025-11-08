package domini;

import java.util.ArrayList;

public class Cluster {

    private Usuari representant;

    //Un centroide es la llista de respostes que representa el centre del cluster
    private ArrayList<Resposta<?>> centroid;

    //Els membres son els usuaris que estan mes aprop d'aquest centroid
    private ArrayList<Usuari> membres;

    public Cluster() {
        this.centroid = new ArrayList<>();
        this.membres = new ArrayList<>();
    }

    public Cluster(ArrayList<Resposta<?>> centroid) {
        this.centroid = centroid;
        this.membres = new ArrayList<>();
    }

    // Afegim una fila de respostes com a membre
    public void afegirMembre(Usuari usuari) {
        membres.add(usuari);
    }

    public ArrayList<Usuari> getMembres() {
        return membres;
    }

    public void clearMembres() {
        membres.clear();
    }

    public ArrayList<Resposta<?>> getCentroid() {
        return centroid;
    }

    public void setRepresentant(Usuari representant) {
        this.representant = representant;
    }

    public Usuari getRepresentant() {
        return representant;
    }

}
