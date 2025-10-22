package domini;

import java.util.*;

public class StrategyKmeans implements IntClustering {
    // Cada columna de respostes contendrá las respuestas correspondientes a una pregunta

    private Map<Usuari, ArrayList<Resposta<?>>> respostes;
    private ArrayList<Pregunta> preguntes;
    //Potser es bo tenir un array de preguntes

    private Distancia distancia;
    private int k; //nombre de clústers
    private int maxIteracions;

    //MOLT IMPORTANT: ORDRE PER A CREAR KMEANS:
    // 1. Crear una instancia de DistanciaLocal, per exemple ImplDistanciaLocal. new ImplDistanciaLocal()
    // 2. Crear una instancia de Distancia, per exemple DistanciaEuclidea passant-li la DistanciaLocal abans creada. new DistanciaEuclidea(distanciaLocal)
    // 3. Crear una instancia de StrategyKmeans passant-li la Distancia abans creada. new StrategyKmeans(distancia)


    /**
     * NO FUNCIONA; ARA MATEIX L'ENTRADA A KMEANS ESTA BE, PERO AL SER UN VECTOR NO ORDENAT DE
     * RESPOSTES LLAVORS NO ES CALCULARA BE. NECESSITEM UNA MATRIU, o el que sigui, QUE
     * SIGUI CAPAÇ DE ORDENAR-HO. PER TANT, ARA MATEIX NO SERVEIX.
     * IGUALMENT, LA IDEA DEL KMEANS SI QUE ESTA +- BEN FETA
     *
     * CANVIAR EL CLUSTER PER UN CONJUNT D'USUARIS ->
     */


    /*
    CREADORES
     */
    public StrategyKmeans(Distancia distancia) {
        this.distancia = distancia;
        this.k = 3; //valor per defecte
        this.maxIteracions = 100; //valor per defecte
    }

    public StrategyKmeans(Distancia distancia, int k) {
        this.distancia = distancia;
        this.k = k;
        this.maxIteracions = 100;
    }

    public StrategyKmeans(Distancia distancia, int k, int maxIteracions) {
        this.distancia = distancia;
        this.k = k;
        this.maxIteracions = maxIteracions;
    }

    /*
    SETTERS
     */
    public void setK(int k) {
        this.k = k;
    }

    public void setMaxIteracions(int maxIteracions) {
        this.maxIteracions = maxIteracions;
    }

    public void setDistancia(Distancia distancia) {
        this.distancia = distancia;
    }

    //Que pasa si una pregunta no te respostas?
    //Que pasa si la llista de preguntes es null?
    //Falta revisar, perque si no estan ordenades les respostes, no funciona be.


    /*
    1. Inicialitzem la matriu
        El numero de files ve determinat pel numero d'usuaris
        El numero de columnes ho determina el numero de preguntes a la
     */


    public void initialize(ArrayList<Pregunta> preguntes) {
        //Conjunt de respostes dels usuaris de nU*nP
        respostes = new HashMap<>();
        this.preguntes = preguntes;

        //Numero de columnes = numero de preguntes
        int nCols = this.preguntes.size();

        /*
        Inicialitza una "matriu" de nCols columnes (tantes com preguntes) i tantes files com usuaris han respost a la enquesta
        La idea es crear una matriu que a les files contingui la resposta d'un usuari a l'enquesta i a les columnes les respostes a una pregunta del tots els usuaris
        El problema esta en que no totes les preguntes seran respostes, pero igualment la matriu ha de ser de tamany numPreguntes*numUsuaris ja que sino no es
        pot fer una comparació bona.

        En el seguent bucle el que es fa es inicialitzar una matriu amb el tamany esmentat i havent-la inicialitzat a null.
         */

        /**
         *
         * Cost de inicialitzar a null:
         * nP*nR*nP
         * -> Numero de preguntes * Numero de respostes * temps d'una iteracio (numero de preguntes)
         *
         * -> O(nP^2 * nR)
         *
         * Inicialitzem les respostes de tots els usuaris a null
         */
        for (Pregunta p : this.preguntes) {
            for (Resposta<?> r : p.getRespostes()) {
                Usuari u = r.getUsuari();
                respostes.putIfAbsent(u, new ArrayList<>(Collections.nCopies(nCols, null)));
            }
        }

        int nRows = respostes.size();


        //OPCIONS QUE S'HAVIEN PENSAT, ARRAYLIST<ARRAYLIST>, MAPA<ARRAYLIST>, MAPA<MAPA>, SET<ARRAYLIST>...
        //Loop per totes les preguntes
        /**
         * Donat un conjunt d'usuaris {U1,U2,U3,U4,U5}, un conjunt de respostes amb la següent nomenclatura: R{usuari, pregunta} (PK)
         * Donat un conjunt de preguntes "preguntes" -> {P1,P2,P3,P4,P5,P6,P7,P8,P9}
         * on nCols = 9, nRows = 5 i sabem que no tots els usuaris han respost a totes les preguntes. Per exemple:
         *          -P1: R{U1,P1}, R{U2,P1}
         *          -P2-P7: Eren obligatories (han contestat tots)
         *          -P8: R{U4,P8}, R{U5,P8}, R{U1,P8}
         *          -P9: R{U3,P9}
         *
         *          Tindrem una matriu de 5*9 amb valors nulls.
         *
         *          En la primera iteracio del primer bucle agafem la P1
         *              En la primer iteracio del segon bucle agafem R{U1,P1}
         *              Agafem el vector de les seves respostes de l'usuari. {null*9}
         *              respostes[usuari][i] = r
         *          A l'ultima iteracio el mapa el tindrem tal que aixi:
         *                      P1          P2      P3          P4      P5          P6      P7          P8          P9
         *          User 1  {R{U1,P1}   ,R{U1,P2} ,R{U1,P3} ,R{U1,P4} ,R{U1,P5} ,R{U1,P6} ,R{U1,P7} ,R{U1,P8} ,        null}
         *          User 2  {R{U2,P1}   ,R{U2,P2} ,R{U2,P3} ,R{U2,P4} ,R{U2,P5} ,R{U2,P6} ,R{U2,P7} ,     null,        null}
         *          User 3  {null       ,R{U3,P2} ,R{U3,P3} ,R{U3,P4} ,R{U3,P5} ,R{U3,P6} ,R{U3,P7} ,     null,    R{U3,P9}}
         *          User 4  {null       ,R{U4,P2} ,R{U4,P3} ,R{U4,P4} ,R{U4,P5} ,R{U4,P6} ,R{U4,P7} ,R{U4,P8} ,        null}
         *          User 5  {null       ,R{U5,P2} ,R{U5,P3} ,R{U5,P4} ,R{U5,P5} ,R{U5,P6} ,R{U5,P7} ,R{U5,P8} ,        null}
         */
        for (int i = 0; i < nCols; i++) {
            Pregunta p_i = this.preguntes.get(i);
            //Per cada pregunta rebem les respostes, NOMES aquelles que no son null
            for (Resposta<?> r : p_i.getRespostes()) {
                //Agafem l'array de les respostes i en canviem
                ArrayList<Resposta<?>> rAux = respostes.get(r.getUsuari());
                rAux.set(i, r);

                //no es necessari al utilitzar punters.
                //respostes.put(r.getUsuari(), rAux);
            }
        }

    }

    /**
     * Mètode que executa l'algorisme Kmeans per agrupar les respostes dels usuaris.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @return Llista de clústers creats.
     */
    public List<Cluster> analitzar(ArrayList<Pregunta> preguntes) {
        //inicialitzem les respostes dels usuaris
        initialize(preguntes);
        //inicialitzem la k
        elbowMethod();
        //retornem els clusters
        return kmeansStrat();
    }

    private List<Cluster> kmeansStrat() {
        List<ArrayList<Resposta<?>>> centroids = inicialitzaCentroids();

        //Implementació de l'algorisme Kmeans

        //Llista de centroids inicials
        //Llista de clústers que es retornara
        List<Cluster> clusters = new ArrayList<>();

        boolean hasFinished = false;

        for (int i = 0; i < maxIteracions && !hasFinished; i++) {
            //Assigna cada persona al centroid més proper
            clusters = assignarCentroids(centroids);
            //Calcula nous centroids per si han canviat
            List<ArrayList<Resposta<?>>> nousCentroids = calculaNousCentroids(clusters);
            //Comprova si els centroids han canviat
            hasFinished = centroids.equals(nousCentroids);
            //Actualitza els centroids
            centroids = nousCentroids;
        }

        double x = avaluaQualitatCluster(clusters);

        return clusters;
    }

    private double  avaluaQualitatCluster(List<Cluster> clusters) {
        /*
        Per tots els clusters hem d'analitzar la distancia entre cadascun dels individus
        del cluster amb tots els membres. I per tots els membres s'ha de calcular tambe
        la distancia amb qualsevol altre membre d'un cluster de fora.
         */
        double s = 0;
        int nIndividus = 0;
        for (Cluster c : clusters) {

            for (Usuari membre : c.getMembres()) {
                double a = 0;
                double b = Double.MAX_VALUE;


                for (Cluster cb : clusters) {
                    double bAux = 0;
                    for (Usuari membreB : cb.getMembres()) {
                        if (c.equals(cb)) {
                            if (!membre.equals(membreB)) {
                                a += distancia.calcularDistancia(respostes.get(membre), respostes.get(membreB));
                            }
                        } else {
                            bAux += distancia.calcularDistancia(respostes.get(membre), respostes.get(membreB));
                        }
                    }
                    if (!c.equals(cb)) {
                        //podem estar dividint entre 0
                        bAux = bAux/cb.getMembres().size();
                        b = Math.min(bAux, b);
                    }

                }


                //podem estar dividint entre 0
                //crec que no hauriem tractar els clusters que no tinguin membres
                a = a/(c.getMembres().size()-1);
                s += (b-a)/(Math.max(a,b));
                ++nIndividus;
            }
        }
        return s/(double) nIndividus;
    }

    public void elbowMethod() {
        double maxS = Double.MIN_VALUE;
        int k = 2;
        for (int i = 2; i < Math.min(respostes.size()/2, 10); i++) {
            this.k = i;
            double aux = avaluaQualitatCluster(kmeansStrat());
            if (aux > maxS) {
                maxS = aux;
                k = i;
            }

        }
        this.k = k;
    }

    //Inicialització basica. Cada centroide es una de les k primeres respostes
    public List<ArrayList<Resposta<?>>> inicialitzaCentroids() {
        List<ArrayList<Resposta<?>>> centroids = new ArrayList<>();
        //Selecciona k respostes aleatories com a centroids inicials
        //Per ara seleccionem les primeres k respostes
        int i = 0;
        for (ArrayList<Resposta<?>> respostaUsuari : respostes.values()) {
            if (i++ < k) {
                centroids.add(new ArrayList<>(respostaUsuari));
            } else break;

        }
        return centroids;
    }

    //Calcula el nou centroid de cada cluster
    //El centroid es la mitjana de totes les respostes del cluster
    //CAL REFER, FA FALTA CALCULAR EL CENTROID
    public List<ArrayList<Resposta<?>>> calculaNousCentroids(List<Cluster> clusters) {

        //Resultat dels nous centroids
        List<ArrayList<Resposta<?>>> centroids = new ArrayList<>();

        int nCols = preguntes.size();

        for (Cluster c : clusters) {
            //Son els membres que pertanyen al cluster c (aquells que s'apropen mes al seu centroide.
            ArrayList<Usuari> membresCluster = c.getMembres();

            ArrayList<ArrayList<Resposta<?>>> respostesCluster = new ArrayList<>();
            for (int i = 0; i < nCols; ++i) {
                respostesCluster.add(new ArrayList<Resposta<?>>());
            }

            for (Usuari membre : membresCluster) {
                //Les respostes del usuari membre
                ArrayList<Resposta<?>> respostaMembre = respostes.get(membre);

                int i_Pregunta = 0;
                for (Resposta<?> r : respostaMembre) {

                    respostesCluster.get(i_Pregunta++).add(r);
                }
            }

            ArrayList<Resposta<?>>  nouCentroid = new ArrayList<>();

            for (int i = 0; i < nCols; ++i) {
                Resposta<?> r = preguntes.get(i).calculaCentroid(respostesCluster.get(i));
                nouCentroid.add(r);
            }
            centroids.add(nouCentroid);
        }

        return centroids;
    }

    //Assigna cada resposta d'usuari al centroid més proper
    public List<Cluster> assignarCentroids(List<ArrayList<Resposta<?>>> centroids) {
        List<Cluster> clusters = new ArrayList<>();

        //Els centroids segueixen sent els mateixos.
        for (ArrayList<Resposta<?>> centroid : centroids) {
            clusters.add(new Cluster(centroid));
        }

        //Per cada resposta a una enquesta d'un usuari, calcula la distancia a cada centroid i l'assigna al cluster més proper
        for (Map.Entry<Usuari, ArrayList<Resposta<?>>> resposta : respostes.entrySet()) {
            double minDistancia = Double.MAX_VALUE;
            int clusterMesProper = -1;

            //Calculem el centroid que esta a la distancia més propera
            for (int i = 0; i < clusters.size(); i++) {
                double d = distancia.calcularDistancia(resposta.getValue(), clusters.get(i).getCentroid());
                if (d < minDistancia) {
                    minDistancia = d;
                    clusterMesProper = i;
                }
            }

            //Inserim l'usuari/Resposta al cluster
            if (clusterMesProper != -1) clusters.get(clusterMesProper).afegirMembre(resposta.getKey());
        }
        return clusters;
    }


}
