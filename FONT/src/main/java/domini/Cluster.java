package domini;

import java.util.ArrayList;

/**
 * Classe que representa un clúster de la segmentació d'una enquesta.
 * Emmagatzema el centroid (conjunt de respostes representatives), la llista de membres (usuaris més propers al centroid),
 * i el seu representant (usuari més proper al centroid).
 * Proporciona mètodes per gestionar membres, obtenir i modificar el centroid, i assignar el representant.

 */
public class Cluster {
    /**
     * L'usuari que representa el clúster.
     */
    private Usuari representant;
    /**
     * Centroid del clúster. Llista de respostes que representa el centre del cluster.
     */
    private ArrayList<Resposta<?>> centroid;

    /**
     * Llista d'usuaris que estan mes aprop d'aquest centroid
     */
    private ArrayList<Usuari> membres;

    /**
     * Creadora per defecte que crea un Cluster sense cap valor associat.
     */
    public Cluster() {
        this.centroid = new ArrayList<>();
        this.membres = new ArrayList<>();
    }

    /**
     * Crea un clúster amb un centroid inicial específic i s'inicialitza la
     * llista de membres com a buida.
     *
     * @param centroid Llista de respostes que representen el centroid inicial del clúster.
     */
    public Cluster(ArrayList<Resposta<?>> centroid) {
        this.centroid = centroid;
        this.membres = new ArrayList<>();
    }

    /**
     * Afegeix un nou usuari com a membre del clúster.
     *
     * @param usuari L'usuari que es vol afegir al clúster.
     */
    public void afegirMembre(Usuari usuari) {
        membres.add(usuari);
    }

    /**
     * Retorna la llista d'usuaris que formen part del clúster.
     *
     * @return Llista de membres del clúster.
     */
    public ArrayList<Usuari> getMembres() {
        return membres;
    }

    /**
     * Elimina tots els membres actuals del clúster.
     */
    public void clearMembres() {
        membres.clear();
    }

    /**
     * Retorna el centroid del clúster.
     *
     * @return Llista de respostes que representen el centroid del clúster.
     */
    public ArrayList<Resposta<?>> getCentroid() {
        return centroid;
    }

    /**
     * Assigna un usuari representant al clúster.
     *
     * @param representant L'usuari que es vol establir com a representant del clúster.
     */
    public void setRepresentant(Usuari representant) {
        this.representant = representant;
    }

    /**
     * Retorna l'usuari representant del clúster.
     *
     * @return L'usuari representant del cluster.
     */
    public Usuari getRepresentant() {
        return representant;
    }

}
