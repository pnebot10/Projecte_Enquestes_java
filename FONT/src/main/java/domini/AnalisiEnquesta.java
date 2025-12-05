package domini;

import Excepcions.KNoValida;
import Excepcions.NoHiHaRespostesSuficients;
import Excepcions.NoTePreguntes;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que implementa la lògica d'anàlisi de clusters sobre una enquesta.
 * Proporciona l'estructura i els metodes necessaris per aplicar estrategies
 * de clustering configurable sobre les respostes d'una enquesta, calcular la qualitat
 * dels grups resultants, i obtenir la informació dels membres, perfils i representants
 * de cada cluster. El constructor permet configurar la instància amb l'enquesta
 * i l'estrategia d'agrupació desitjada. Les operacions d'anàlisi i consulta
 * se sostenen sobre l'atribut privat clusters.
 */

public class AnalisiEnquesta {
    /**
     * Llista de clusters obtinguts en l'anàlisi de l'enquesta.
     */
    private List<Cluster> clusters;
    /**
     * Atribut numeric que representa la qualitat dels clusters obtinguts en l'anàlisi de l'enquesta.
     */
    private double qualitatCluster;

    /**
     * Enquesta que es vol analitzar.
     * El transient indica que aquest atribut no s'ha de serialitzar.
     */
    private transient Enquesta enquesta;
    /**
     * Metode d'avaluacio de clustering que s'utilitza per analitzar l'enquesta.
     */
    private transient IntClustering intClustering;

    /**
     * Constructor per defecte de la classe AnalisiEnquesta
     */
    public AnalisiEnquesta() {}

    /**
     * Constructor de la classe AnalisiEnquesta
     * @param enquesta Enquesta que volem analitzar
     * @param intClustering Metode d'avaluacio de clustering que volem utilitzar
     */
    public AnalisiEnquesta(Enquesta enquesta, IntClustering intClustering) {
        this.enquesta = enquesta;
        this.intClustering = intClustering;
    }

    /**
     * Metode que executa l'analisi de l'enquesta amb un nombre de clusters que dona la maxima qualitat.
     * @throws NoHiHaRespostesSuficients Si no hi ha respostes suficients per executar l'algorisme KMeans.
     * @throws NoTePreguntes Si l'enquesta no te preguntes.
     */
    public void executaAnalisiMaximaQualitat() throws NoHiHaRespostesSuficients, NoTePreguntes {
        clusters = intClustering.analitzaMaximaQualitat(enquesta.getPreguntes());
        qualitatCluster  = intClustering.avaluaQualitatCluster(clusters, enquesta.getPreguntes());
    }


    /**
     * Metode que executa l'anàlisi de l'enquesta amb un nombre optim de clusters segons la interficie de clustering.
     * @throws NoHiHaRespostesSuficients Si no hi ha respostes suficients per executar l'algorisme KMeans.
     * @throws NoTePreguntes Si l'enquesta no te preguntes.
     */
    public void executaAnalisiEnquestaOptim() throws NoHiHaRespostesSuficients, NoTePreguntes {
        clusters = intClustering.analitzaOptim(enquesta.getPreguntes());
        qualitatCluster  = intClustering.avaluaQualitatCluster(clusters, enquesta.getPreguntes());
    }

    /**
     * Metode que executa l'anàlisi de l'enquesta amb un nombre k de clusters segons la interfície de clustering
     * @param k Numero de clusters que volem
     * @throws NoHiHaRespostesSuficients Si no hi ha respostes suficients per executar l'algorisme KMeans.
     * @throws NoTePreguntes Si l'enquesta no te preguntes.
     * @throws KNoValida Si k no està entre 1 i el nombre de respostes d'usuaris.
     */
    public void executaAnalisiEnquestaAmbKClusters(int k) throws NoHiHaRespostesSuficients, KNoValida, NoTePreguntes {
        clusters = intClustering.analitzaEnKGrups(enquesta.getPreguntes(), k);
        qualitatCluster  = intClustering.avaluaQualitatCluster(clusters, enquesta.getPreguntes());
    }

    /**
     * Metode que desassocia els atributs de l'anàlisi d'enquesta
     */
    public void desassociaEnquesta() {
        this.enquesta = null;
        intClustering = null;
    }

    /**
     * Metode que retorna la llista de clusters de la classe AnalisiEnquesta
     * @return Retorna una llista de clusters de la classe AnalisiEnquesta
     */
    public List<Cluster> getClusters() {
        return clusters;
    }

    /**
     * Metode que retorna la qualitat dels clusters de l'anàlisi d'enquesta
     * @return Retorna un double que representa la qualitat dels clusters
     */
    public double getQualitatCluster() {
        return qualitatCluster;
    }

    /** Metode que retorna una llista on cada element representa els membres d'un cluster. Cada element de la llista
     * es una llista de strings amb els noms d'usuari dels membres del cluster corresponent.
     * @return Retorna una llista de llistes de strings amb els noms d'usuari dels membres de cada cluster.
     */
    public List<List<String>> getMembresPerCluster() {
        List<List<String>> rpc = new ArrayList<>();
        for (Cluster c : clusters) {
            List<String> repC = new ArrayList<>(c.getMembres());
            rpc.add(repC);
        }
        return rpc;
    }

    /** Metode que retorna una llista on cada element representa el perfil del centroid d'un cluster.
     * Cada element de la llista es una llista de strings amb les respostes del centroid del cluster corresponent.
     * @return Retorna una llista de llistes de strings amb les respostes del centroid de cada cluster.
     */
    public List<List<String>> getPerfilsPerCluster() {
        List<List<String>> ppc = new ArrayList<>();
        for (Cluster c : clusters) {
            List<String> perfC = new ArrayList<>();
            for (Resposta<?> r : c.getCentroid()) {
                if (r.getAnswer() == null) perfC.add("Centroid null");
                else {
                    perfC.add(r.answerToString());
                }
            }
            ppc.add(perfC);
        }
        return ppc;
    }

    /** Metode que retorna una llista amb els noms d'usuari dels representants de cada cluster.
     * @return Retorna una llista de strings amb els noms d'usuari dels representants de cada cluster.
     */
    public List<String> getRepresentantsCluster() {
        List<String> repC = new ArrayList<>();
        for (Cluster c : clusters) {
            if (c.getRepresentant() == null) repC.add("emptyCentroid");
            else repC.add(c.getRepresentant());
        }
        return repC;
    }

}
