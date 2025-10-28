package domini;

import java.util.*;

public class StrategyKmeans implements IntClustering {

    // Cada columna conte les respostes dels usuaris a una pregunta i cada fila les respostes d'un usuari a totes les preguntes
    // Cap d'aquests atributs pot ser modificat fora de la classe. S'actualitzen automaticament dintre de la classe
    private Map<Usuari, ArrayList<Resposta<?>>> respostes;
    private ArrayList<Pregunta> preguntes;
    private int k;

    //Estrategia de distancia a utilitzar
    private Distancia distancia;
    private int maxIteracions;


    //MOLT IMPORTANT: ORDRE PER A CREAR KMEANS:
    // 1. Crear una instancia de DistanciaLocal, per exemple ImplDistanciaLocal. new ImplDistanciaLocal()
    // 2. Crear una instancia de Distancia, per exemple DistanciaEuclidea passant-li la DistanciaLocal abans creada. new DistanciaEuclidea(distanciaLocal)
    // 3. Crear una instancia de StrategyKmeans passant-li la Distancia abans creada. new StrategyKmeans(distancia)

    /**
     * Creadora per defecte amb maxIteracions=100
     */
    public StrategyKmeans() {
        this.maxIteracions = 100;
        this.k = 3; //valor per defecte
    }

    /**
     * Creadora amb Distancia especificada i maxIteracions=100
     * @param distancia La instancia de Distancia a utilitzar.
     */
    public StrategyKmeans(Distancia distancia) {
        this.distancia = distancia;
        this.maxIteracions = 100; //valor per defecte
        this.k = 3; //valor per defecte
    }


    /**
     * Creadora amb Distancia i maxIteracions especificats
     * @param distancia La instancia de Distancia a utilitzar.
     * @param maxIteracions El nombre màxim d'iteracions per l'algorisme Kmeans.
     */
    public StrategyKmeans(Distancia distancia, int maxIteracions) {
        this.distancia = distancia;
        this.maxIteracions = maxIteracions;
        this.k = 3; //valor per defecte
    }

    /**
     * Setter per modificar el paràmetre maxIteracions de l'algorisme Kmeans.
     */
    public void setMaxIteracions(int maxIteracions) {
        this.maxIteracions = maxIteracions;
    }

    /**
     * Setter per modificar la distancia a utilitzar de l'algorisme Kmeans.
     */
    public void setDistancia(Distancia distancia) {
        this.distancia = distancia;
    }

    public Distancia getDistancia() {
        return distancia;
    }

    public int getK() {
        return k;
    }

    public int getMaxIteracions() {
        return maxIteracions;
    }

    public Map<Usuari, ArrayList<Resposta<?>>> getRespostes() {
        return respostes;
    }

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

        for (Pregunta p : this.preguntes) {
            for (Resposta<?> r : p.getRespostes()) {
                Usuari u = r.getUsuari();
                respostes.putIfAbsent(u, new ArrayList<>(Collections.nCopies(nCols, null)));
            }
        }

        int nRows = respostes.size();


        //OPCIONS QUE S'HAVIEN PENSAT, ARRAYLIST<ARRAYLIST>, MAPA<ARRAYLIST>, MAPA<MAPA>, SET<ARRAYLIST>...
        //Loop per totes les preguntes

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
     * Mètode que executa l'algorisme Kmeans per agrupar les respostes dels usuaris en k grups sent k el nombre òptim de grups.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @return Llista de k (sent k el numero optim de clusters) clústers creats segons l'algorisme Kmeans.
     */
    public List<Cluster> analitzar(ArrayList<Pregunta> preguntes) {
        //inicialitzem les respostes dels usuaris
        initialize(preguntes);
        //inicialitzem la k
        trobaKOptima();
        //retornem els clusters
        return kmeansStrat();
    }

    /**
     * Mètode que executa l'algorisme Kmeans per agrupar les respostes dels usuaris en k grups.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @param k Nombre de clústers a crear.
     * @return Llista de k clústers creats segons l'algorisme Kmeans.
     * @throws IllegalArgumentException Si k no està entre 1 i el nombre de respostes d'usuaris.
     */
    public List<Cluster> analitzaEnKGrups(ArrayList<Pregunta> preguntes, int k) {
        //inicialitzem les respostes dels usuaris
        initialize(preguntes);
        if (k < 1 || k > respostes.size()) {
            throw new IllegalArgumentException("K ha d'estar entre 1 i el nombre de respostes d'usuaris.");
        }
        this.k = k;
        return kmeansStrat();
    }

    /**
     * Mètode que implementa l'algorisme Kmeans.
     * Primer s'inicialitzen els centroids segons l'estrategia escollida (kmeans o kmeans++).
     * Despres s'assignen les respostes dels usuaris al centroid més proper.
     * Seguidament es recalculen els centroids.
     * En cas que els centroids no hagin canviat o s'hagin superat les iteracions màximes, es retorna la llista de clústers.
     * @return Llista de clústers creats segons l'algorisme Kmeans.
     */
    private List<Cluster> kmeansStrat() {
        List<ArrayList<Resposta<?>>> centroids = inicialitzaCentroids();

        //Llista de clusters inicials que es retornaran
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
        return clusters;
    }

    /**
     * Mètode que avalua la qualitat dels clústers creats amb l'algorisme Kmeans.
     * @param clusters Llista de clústers a avaluar.
     * @return Valor numèric que indica la qualitat dels clústers creats. Segons la fórmula de silhouette.
     * Aquesta formula compara la distància mitjana entre els individus dins del mateix clúster (a) amb la distància mitjana
     * entre els individus i els individus del clúster més proper (b). El valor resultant és (b - a) / max(a, b).
     * Un valor proper a 1 indica que els individus estan ben agrupats dins del seu clúster i lluny dels altres clústers.
     * Un valor proper a 0 indica que els individus estan a la mateixa distància dels seus propis clústers i dels altres clústers.
     * Un valor negatiu indica que els individus podrien estar millor agrupats en un altre clúster.
     */
    private double  avaluaQualitatCluster(List<Cluster> clusters) {
        double s = 0;
        int nIndividus = 0;
        for (Cluster c : clusters) {
            //No podem calcular la silhouette per un cluster amb 0 o 1 membres
            if (c.getMembres().size() <= 1) continue;

            for (Usuari membre : c.getMembres()) {
                double a = 0;
                double b = Double.MAX_VALUE;
                for (Cluster cb : clusters) {
                    //Evitem clusters sense membres
                    if (cb.getMembres().isEmpty()) continue;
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
                        //No tenim problemes ja que el cluster no es buit
                        bAux = bAux/cb.getMembres().size();
                        b = Math.min(bAux, b);
                    }
                }

                //Al no tractar clusters de tamany 0 o 1, no tindrem divisió per 0
                a = a/(c.getMembres().size()-1);
                s += (b-a)/(Math.max(a,b));
                ++nIndividus;
            }
        }
        //Potser excepcio ¿?
        if (nIndividus == 0) return 0.0;
        return s/(double) nIndividus;
    }

    /**
     * Mètode que troba el valor òptim de k (nombre de clústers) per l'algorisme Kmeans.
     * S'executa l'algorisme Kmeans per valors de k entre 2 i min(n/2, 10) on n és el nombre d'usuaris.
     * Es calcula la qualitat dels clústers creats per cada valor de k utilitzant la fórmula de silhouette.
     * El valor de k que produeix la millor qualitat de clústers és seleccionat com el valor òptim.
     */
    private void trobaKOptima() {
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

    /**
     * Mètode que inicialitza els centroids per l'algorisme Kmeans.
     * En aquesta implementació es seleccionen les primeres k respostes d'usuaris com a centroids inicials.
     * @return Llista de centroids inicials.
     */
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

    /**
     * Mètode que calcula els nous centroids per l'algorisme Kmeans.
     * Per cada clúster, es recopilen les respostes dels usuaris que pertanyen al clúster.
     * Per cada pregunta, es calcula el nou centroid utilitzant les respostes recopilades.
     * @param clusters Llista de clústers actuals.
     * @return Llista de nous centroids calculats segons la formula per a cada tipus de pregunta.
     */
    public List<ArrayList<Resposta<?>>> calculaNousCentroids(List<Cluster> clusters) {

        //Resultat dels nous centroids
        List<ArrayList<Resposta<?>>> centroids = new ArrayList<>();
        int nCols = preguntes.size();

        for (Cluster c : clusters) {
            //Son els membres que pertanyen al cluster c (aquells que s'apropen mes al seu centroide)
            ArrayList<Usuari> membresCluster = c.getMembres();


            /*
            Per tal de calcular el nou centroid, cal agrupar les respostes dels usuaris per pregunta
            Es a dir, per cada pregunta, tenir una llista amb les respostes de tots els usuaris que pertanyen al cluster
             */

            ArrayList<ArrayList<Resposta<?>>> respostesCluster = new ArrayList<>();
            for (int i = 0; i < nCols; ++i) {
                respostesCluster.add(new ArrayList<>());
            }

            //Per cada usuari membre del cluster, afegim les seves respostes a les llistes corresponents
            for (Usuari membre : membresCluster) {
                //Les respostes del usuari membre
                ArrayList<Resposta<?>> respostaMembre = respostes.get(membre);

                int i_Pregunta = 0;
                for (Resposta<?> r : respostaMembre) {
                    respostesCluster.get(i_Pregunta++).add(r);
                }
            }

            ArrayList<Resposta<?>>  nouCentroid = new ArrayList<>();

            //Calculem el nou centroid per cada pregunta
            for (int i = 0; i < nCols; ++i) {
                Resposta<?> r = preguntes.get(i).calculaCentroid(respostesCluster.get(i));
                nouCentroid.add(r);
            }
            centroids.add(nouCentroid);
        }

        return centroids;
    }

    /**
     * Mètode que assigna les respostes dels usuaris als centroids més propers.
     * Per cada resposta d'usuari, es calcula la distància a cada centroid utilitzant l'estratègia de distància especificada.
     * La resposta és assignada al clúster corresponent al centroid més proper.
     * @param centroids Llista de centroids actuals.
     * @return Llista de clústers amb els membres assignats als centroids més propers.
     */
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
