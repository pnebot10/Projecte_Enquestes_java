package domini;

import java.util.ArrayList;
import java.util.List;

public interface IntClustering {

    //Analitza les preguntes i retorna una llista de clusters. El numero de clusters es determina automaticament segons l'analisi.
    List<Cluster> analitzaOptim(ArrayList<Pregunta> preguntes);
    //Analitza les preguntes i retorna una llista de k clusters. Pot ser que el resultat no sigui l'optim.
    List<Cluster> analitzaEnKGrups(ArrayList<Pregunta> preguntes, int k);

    double avaluaQualitatCluster(List<Cluster> clusters, ArrayList<Pregunta> preguntes);
}
