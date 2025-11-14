package domini;

import java.util.ArrayList;
import java.util.List;
/**
 * Interfície que defineix el contracte per implementar estratègies d'anàlisi de clustering sobre preguntes i respostes.
 * Permet analitzar un conjunt de preguntes per extraure agrupacions òptimes o forçades (k clusters),
 * així com calcular la qualitat de la segmentació. S'utilitza per definir i personalitzar
 * diferents tècniques de clustering dins el sistema d'enquestes.
 */
public interface IntClustering {

    /**
     * Analitza les preguntes i retorna una llista de clusters amb el numero optim de clusters segons l'analisi.
     * @param preguntes Conjunt de preguntes a analitzar que te associades les seves respostes.
     * @return Llista de clusters obtinguda de l'analisi.
     */
    List<Cluster> analitzaOptim(ArrayList<Pregunta> preguntes);

    /**
     * Analitza les preguntes i retorna una llista de clusters amb el numero de clusters que dona la maxima qualitat.
     * @param preguntes Conjunt de preguntes a analitzar que te associades les seves respostes.
     * @return Llista de clusters obtinguda de l'analisi.
     */
    List<Cluster> analitzaMaximaQualitat(ArrayList<Pregunta> preguntes);

    /**
     * Analitza les preguntes i retorna una llista de k clusters.
     * @param preguntes Conjunt de preguntes a analitzar que te associades les seves respostes.
     * @param k Numero de clusters que es volen obtenir.
     * @return Llista de k clusters obtinguda de l'analisi.
     */
    List<Cluster> analitzaEnKGrups(ArrayList<Pregunta> preguntes, int k);
    /**
     * Avalua la qualitat dels clusters obtinguts a partir de les preguntes originals.
     * @param clusters Llista de clusters obtinguda de l'analisi.
     * @param preguntes Conjunt de preguntes originals que te associades les seves respostes.
     * @return Un double que representa la qualitat dels clusters.
     */
    double avaluaQualitatCluster(List<Cluster> clusters, ArrayList<Pregunta> preguntes);
}
