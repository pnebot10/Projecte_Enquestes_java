package domini;

import java.util.List;

public class AnalisiEnquesta {

    private List<Cluster> clusters;
    private int k;
    private double silhouette;

    private Enquesta enquesta;
    private IntClustering intClustering;

    public AnalisiEnquesta(Enquesta enquesta, IntClustering intClustering) {
        this.enquesta = enquesta;
        this.intClustering = intClustering;
    }

    public void executaAnalisiEnquestaOptim() {
        clusters = intClustering.analitzaOptim(enquesta.getPreguntes());
        k = clusters.size();
        silhouette  = intClustering.avaluaQualitatCluster(clusters, enquesta.getPreguntes());
    }

    public void executaAnalisiEnquestaAmbKClusters(int k) {
        this.k = k;
        clusters = intClustering.analitzaEnKGrups(enquesta.getPreguntes(), k);
        silhouette  = intClustering.avaluaQualitatCluster(clusters, enquesta.getPreguntes());
    }

}
