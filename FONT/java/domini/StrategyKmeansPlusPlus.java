package domini;

import java.util.ArrayList;
import java.util.List;

public class StrategyKmeansPlusPlus  extends StrategyKmeans {
    /**
     * Constructor per defecte.
     */
    public StrategyKmeansPlusPlus() {
        super();
    }

    /**
     * Constructor amb paràmetres.
     *
     * @param distancia La instància de la classe Distancia per calcular les distàncies entre punts.
     */
    public StrategyKmeansPlusPlus(Distancia distancia) {
        super(distancia);
    }

    /**
     * Constructor amb paràmetres.
     *
     * @param distancia    La instància de la classe Distancia per calcular les distàncies entre punts.
     * @param maxIteracions El nombre màxim d'iteracions per al K-means.
     */
    public StrategyKmeansPlusPlus(Distancia distancia, int maxIteracions) {
        super(distancia, maxIteracions);
    }

    /**
     * Inicialitza els centroides utilitzant l'algorisme K-means++.
     *
     * @return Una llista d'ArrayList de Resposta que representen els centroides inicials.
     */
    @Override
    public List<ArrayList<Resposta<?>>> inicialitzaCentroids() {
        List<ArrayList<Resposta<?>>> centroids = new ArrayList<>();
        if (getRespostes() == null || getRespostes().isEmpty()) return centroids;
        else if (getRespostes().size() <= getK()) {
            centroids.addAll(getRespostes().values());
            return centroids;
        }

        List<ArrayList<Resposta<?>>> respostesUsuari = new ArrayList<>(getRespostes().values());
        int rand = (int) (getDoubleRandom() * respostesUsuari.size());

        // 1. Selecciona el primer centroid aleatòriament
        centroids.add(new ArrayList<>(respostesUsuari.get(rand)));

        // 2. Selecciona els següents centroides
        while (centroids.size() < getK()) {
            ArrayList<Double> distancies = new ArrayList<>();
            double suma = 0;

            for (int i = 0; i < respostesUsuari.size(); i++) {
                double minDist = Double.MAX_VALUE;
                for (ArrayList<Resposta<?>> centroid : centroids) {
                    double dist = getDistancia().calcularDistancia(respostesUsuari.get(i), centroid);
                    if (dist < minDist) minDist = dist;
                }
                distancies.add(minDist * minDist); // KMeans++ utilitza distància al quadrat
                suma += minDist * minDist;
            }

            double r = getDoubleRandom() * suma;
            double acumulat = 0;

            for (int i = 0; i < respostesUsuari.size(); i++) {
                acumulat += distancies.get(i);
                if (acumulat >= r) {
                    centroids.add(new ArrayList<>(respostesUsuari.get(i)));
                    break;
                }
            }
        }

        return centroids;
    }

    //CUIDADO; preguntar perque aixo queda lleig
    public double getDoubleRandom() {
        return Math.random();
    }

}
