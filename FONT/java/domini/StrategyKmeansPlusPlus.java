package domini;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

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
        //CODI KMEANS++
    }

}
