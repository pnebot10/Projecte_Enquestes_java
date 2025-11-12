package domini;

import java.util.*;
/**
 * Implementació de l'estratègia de clustering K-means i K-means++ per analitzar resultats d'enquestes.
 * Permet agrupar usuaris en clústers segons el patró de respostes, utilitzant estratègies configurables de distància.
 * Proporciona anàlisi òptima automàtica (amb càlcul dinàmic de k), agrupació forçada (k especificat),
 * i avaluació quantitativa de la qualitat dels clústers.
 * Incorpora la inicialització K-means++, càlcul de nous centroides, assignació de membres,
 * càlcul de representants i determinació de la k òptima mitjançant el mètode del colze o silhouette.
 */
public class StrategyKmeans implements IntClustering {

    private Distancia distancia;

    /**
     * Creadora per defecte amb Distancia Euclidea, maxIteracions=100
     */
    public StrategyKmeans() {
        this.distancia = new DistanciaEuclidea(); //Distancia per defecte
    }

    /**
     * Creadora amb Distancia especificada i maxIteracions=100
     * @param distancia La instancia de Distancia a utilitzar.
     */
    public StrategyKmeans(Distancia distancia) {
        this.distancia = distancia;
    }

    /**
     * Mètode que inicialitza els atributs Preguntes i Respostes de la classe per tal de preparar-los per l'algorisme Kmeans.
     * @param preguntes Conjunt de preguntes de l'enquesta a analitzar.
     * @return Retorna un mapa amb les respostes dels usuaris a les preguntes de l'enquesta. Cada fila correspon a un usuari
     * i cada columna a una pregunta. Quan un usuari no ha respost a una pregunta, la posició corresponponent és null.
     */
    private Map<Usuari, ArrayList<Resposta<?>>> inicialitzaRespostes(ArrayList<Pregunta> preguntes) {
        //Conjunt de respostes dels usuaris de n*m (n=numero de preguntes, m=numero d'usuaris que han respost a l'enquesta)
        Map<Usuari, ArrayList<Resposta<?>>> respostes = new HashMap<>();

        //Numero de columnes = numero de preguntes
        int nCols = preguntes.size();

        /*
        Inicialitza una "matriu" de nCols columnes (tantes com preguntes) i tantes files com usuaris han respost a la enquesta
        La idea es crear una matriu que a les files contingui la resposta d'un usuari a l'enquesta i a les columnes les respostes a una pregunta del tots els usuaris
        El problema esta en que no totes les preguntes seran respostes, pero igualment la matriu ha de ser de tamany numPreguntes*numUsuaris ja que sino no es
        pot fer una comparació bona.

        En el seguent bucle el que es fa es inicialitzar una matriu amb el tamany esmentat i havent-la inicialitzat a null.
         */

        //Cost de recórrer totes les preguntes i totes les respostes d'aquestes: O(n*m)
        for (Pregunta p : preguntes) {
            for (Resposta<?> r : p.getRespostes()) {
                Usuari u = r.getUsuari();
                respostes.putIfAbsent(u, new ArrayList<>(Collections.nCopies(nCols, null)));
            }
        }


        /*
        Ara omplim la matriu amb les respostes reals dels usuaris a les preguntes
        Cost de recórrer totes les preguntes i totes les respostes d'aquestes: O(n*m)
         */
        for (int i = 0; i < nCols; i++) {
            Pregunta p_i = preguntes.get(i);
            //Per cada pregunta rebem les respostes, NOMES aquelles que no son null
            for (Resposta<?> r : p_i.getRespostes()) {
                //Agafem l'array de les respostes i el canviem
                ArrayList<Resposta<?>> rAux = respostes.get(r.getUsuari());
                rAux.set(i, r);
            }
        }
        //Cost total O(2*n*m) = O(n*m)
        return respostes;
    }


    /**
     * Mètode que analitza les preguntes i retorna una llista de clústers creats segons l'algorisme KMeans i KMeans++.
     * El nombre de clústers k s'ha de determinar automàticament per a que sigui l'òptim.
     * La inicialització s'ha realitzat amb l'algorisme KMeans++.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @return Llista de clústers creats segons l'algorisme KMeans i KMeans++ amb k clusters seleccionats de forma òptima.
     */
    public List<Cluster> analitzaOptim(ArrayList<Pregunta> preguntes) {
        //inicialitzem les respostes dels usuaris
        //Cost O(n*m)
        Map<Usuari, ArrayList<Resposta<?>>> respostes = inicialitzaRespostes(preguntes);
        //inicialitzem la k per trobar el numero de clusters optim
        //Cost
        int kOptima = trobaKOptima(preguntes, respostes);
        //retornem l'analisi amb k optima i l'algorisme kmeans + kmeans++
        //Cost
        return kmeansStrat(preguntes, respostes, kOptima);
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
        Map<Usuari, ArrayList<Resposta<?>>> respostes = inicialitzaRespostes(preguntes);
        if (k < 1 || k > respostes.size()) {
            throw new IllegalArgumentException("K ha d'estar entre 1 i el nombre de respostes d'usuaris.");
        }
        return kmeansStrat(preguntes, respostes, k);
    }

    /**
     * Mètode que implementa l'algorisme Kmeans.
     * Primer s'inicialitzen els centroids segons l'estrategia escollida (kmeans o kmeans++).
     * Despres s'assignen les respostes dels usuaris al centroid més proper.
     * Seguidament es recalculen els centroids.
     * En cas que els centroids no hagin canviat o s'hagin superat les iteracions màximes, es retorna la llista de clústers.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @param respostes Mapa de respostes dels usuaris a les preguntes de l'enquesta.
     * @param k Nombre de clústers a crear.
     * @return Llista de clústers creats segons l'algorisme Kmeans.
     */
    private List<Cluster> kmeansStrat(ArrayList<Pregunta> preguntes, Map<Usuari, ArrayList<Resposta<?>>> respostes, int k) {
        final int maxIteracions = 300;
        boolean hasFinished = false;
        //Cost O(n*m)
        List<ArrayList<Resposta<?>>> centroids = inicialitzaCentroids(respostes, k);

        //Llista de clusters inicials que es retornaran
        List<Cluster> clusters = new ArrayList<>();

        for (int i = 0; i < maxIteracions && !hasFinished; i++) {
            //Assigna cada persona al centroid més proper
            clusters = assignarCentroids(centroids, respostes);
            //Calcula nous centroids per si han canviat
            List<ArrayList<Resposta<?>>> nousCentroids = calculaNousCentroids(clusters, respostes, preguntes);
            //Comprova si els centroids han canviat
            hasFinished = centroids.equals(nousCentroids);
            //Actualitza els centroids
            centroids = nousCentroids;
        }
        calculaRepresentantsClusters(clusters, respostes);
        return clusters;
    }
    /**
     * Avalua la qualitat dels grups (clústers) generats mitjançant l'algorisme K-means,
     * utilitzant la fórmula de silhouette.
     * La qualitat es calcula a partir de la distància mitjana entre perfils dins del mateix grup
     * i la distància respecte als clústers més propers, retornant un valor decimal que indica
     * la cohesió i separació dels grups. Un valor alt indica bona agrupació interna i separació clara.
     * @param clusters Llista de clústers avaluats.
     * @param preguntes Llista de preguntes de l'enquesta (amb respostes associades).
     * @return Valor decimal que mesura la qualitat dels grups segons la fórmula silhouette.
     */
    public double avaluaQualitatCluster(List<Cluster> clusters, ArrayList<Pregunta> preguntes) {
        //Inicialitzar respostes
        //Cost O(n*m)
        Map<Usuari, ArrayList<Resposta<?>>> respostes = inicialitzaRespostes(preguntes);
        //Retornem la qualitat dels clusters segons la formula silhouette
        //Cost O(m^2) * max(O(l1*l2), O(k), O(t))
        return silhouette(clusters, respostes);
    }

    /**
     * Mètode que avalua la qualitat dels clústers creats amb l'algorisme Kmeans.
     * @param clusters Llista de clústers a avaluar.
     * @param respostes Mapa de respostes dels usuaris a les preguntes de l'enquesta.
     * @return Valor numèric que indica la qualitat dels clústers creats. Segons la fórmula de silhouette.
     * Aquesta formula compara la distància mitjana entre els individus dins del mateix clúster (a) amb la distància mitjana
     * entre els individus i els individus del clúster més proper (b). El valor resultant és (b - a) / max(a, b).
     * Un valor proper a 1 indica que els individus estan ben agrupats dins del seu clúster i lluny dels altres clústers.
     * Un valor proper a 0 indica que els individus estan a la mateixa distància dels seus propis clústers i dels altres clústers.
     * Un valor negatiu indica que els individus podrien estar millor agrupats en un altre clúster.
     * En cas de tenir un sol cluster o tenir n clusters amb 1 individu per cluster es retorna 0.0.
     */
    private double  silhouette(List<Cluster> clusters, Map<Usuari, ArrayList<Resposta<?>>> respostes) {
        //Valor de silhouette total
        double s = 0;
        //Numero d'individus considerats
        int nIndividus = 0;
        //Si nomes hi ha un cluster, no es pot calcular la silhouette
        if (clusters.size() <= 1) return 0.0;
        /*
        On m es el numero d'usuaris, l1 i l2 el tamany dels strings de les respostes de text
        k es el numero d'opcions en una pregunta no ordenada multiple i t la longitud
        maxima d'una opcio d'una resposta d'una pregunta no ordenada multiple.
        Cost O(m^2) * max(O(l1*l2), O(k), O(t))
        */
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
                        double dist = distancia.calcularDistancia(respostes.get(membre), respostes.get(membreB));
                        if (c.equals(cb)) {
                            if (!membre.equals(membreB)) a += dist;
                        } else bAux += dist;
                    }
                    //Si el cluster es diferent, calculem la distancia mitjana al cluster
                    if (!c.equals(cb)) {
                        //No tenim problemes ja que el cluster no es buit
                        bAux = bAux/(cb.getMembres()).size();
                        b = Math.min(bAux, b);
                    }
                }
                a = a/(c.getMembres().size()-1);
                double denominador = Math.max(a,b);
                if (denominador != 0) s += (b-a)/denominador;
                ++nIndividus;
            }
        }
        if (nIndividus == 0) return 0.0;
        //Complexitat total O(m^2) * max(O(l1*l2), O(k), O(t))
        return s/(double) nIndividus;
    }

    /**
     * Mètode que troba el valor òptim de k (nombre de clústers) per l'algorisme Kmeans.
     * S'executa l'algorisme Kmeans per valors de k entre 2 i min(n/2, 10) on n és el nombre d'usuaris.
     * Es calcula la qualitat dels clústers creats per cada valor de k utilitzant la fórmula de silhouette.
     * El valor de k que produeix la millor qualitat de clústers és seleccionat com el valor òptim.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @param respostes Mapa de respostes dels usuaris a les preguntes de l'enquesta.
     * @return Valor òptim de k per l'algorisme Kmeans.
     */
    private int trobaKOptima(ArrayList<Pregunta> preguntes, Map<Usuari, ArrayList<Resposta<?>>> respostes) {
        //int k = 2;
        /*
        for (int i = 2; i < Math.min(respostes.size(), 10); i++) {
            //Volem repetir varies vegades per evitar valors atípics (inicialització dolenta)
            for (int j = 0; j < 10; ++j) {
                double aux = silhouette(kmeansStrat(preguntes, respostes, i), respostes);
                if (aux > maxS) {
                    maxS = aux;
                    k = i;
                }
            }
        }*/
        return elbowMethod(preguntes, respostes);
    }

    /**
     * Mètode que inicialitza els centroids per l'algorisme Kmeans.
     * Basat en l'algorisme Kmeans++.
     * @param respostes Mapa de respostes dels usuaris a les preguntes de l'enquesta.
     * @param k Nombre de centroids a inicialitzar.
     * @return Llista de centroids inicials.
     */
    private List<ArrayList<Resposta<?>>> inicialitzaCentroids(Map<Usuari, ArrayList<Resposta<?>>> respostes, int k) {
        List<ArrayList<Resposta<?>>> centroids = new ArrayList<>();
        if (respostes == null || respostes.isEmpty()) return centroids;
        else if (respostes.size() <= k) {
            centroids.addAll(respostes.values());
            return centroids;
        }

        List<ArrayList<Resposta<?>>> respostesUsuari = new ArrayList<>(respostes.values());
        int rand = (int) (Math.random() * respostesUsuari.size());

        // 1. Selecciona el primer centroid aleatòriament
        centroids.add(new ArrayList<>(respostesUsuari.get(rand)));

        // 2. Selecciona els següents centroides
        while (centroids.size() < k) {
            ArrayList<Double> distancies = new ArrayList<>();
            double suma = 0;

            for (int i = 0; i < respostesUsuari.size(); i++) {
                double minDist = Double.MAX_VALUE;
                for (ArrayList<Resposta<?>> centroid : centroids) {
                    double dist = distancia.calcularDistancia(respostesUsuari.get(i), centroid);
                    if (dist < minDist) minDist = dist;
                }
                distancies.add(minDist * minDist);
                suma += minDist * minDist;
            }

            double r = Math.random() * suma;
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

    /**
     * Mètode que calcula els nous centroids per l'algorisme Kmeans.
     * Per cada clúster, es recopilen les respostes dels usuaris que pertanyen al clúster.
     * Per cada pregunta, es calcula el nou centroid utilitzant les respostes recopilades.
     * @param clusters Llista de clústers actuals.
     * @param respostes Mapa de respostes dels usuaris a les preguntes de l'enquesta.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @return Llista de nous centroids calculats segons la formula per a cada tipus de pregunta.
     */
    private List<ArrayList<Resposta<?>>> calculaNousCentroids(List<Cluster> clusters, Map<Usuari, ArrayList<Resposta<?>>> respostes, ArrayList<Pregunta> preguntes) {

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
     * @param respostes Mapa de respostes dels usuaris a les preguntes de l'enquesta.
     * @return Llista de clústers amb els membres assignats als centroids més propers.
     */
    private List<Cluster> assignarCentroids(List<ArrayList<Resposta<?>>> centroids, Map<Usuari, ArrayList<Resposta<?>>> respostes) {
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

    /**
     * Mètode que calcula els representants de cada clúster.
     * El representant és l'usuari dins del clúster que està més proper al centroid del clúster.
     * Ho actualitza directament al atribut del cluster.
     * @param clusters Llista de clústers actuals.
     * @param respostes Mapa de respostes dels usuaris a les preguntes de l'enquesta.
     */
    public void calculaRepresentantsClusters(List<Cluster> clusters, Map<Usuari, ArrayList<Resposta<?>>> respostes) {
        for (Cluster c : clusters) {
            double minDistancia = Double.MAX_VALUE;
            Usuari representant = null;

            for (int i = 0; i < c.getMembres().size(); ++i) {
                Usuari u = c.getMembres().get(i);
                double dist = distancia.calcularDistancia(respostes.get(u), c.getCentroid());
                if (dist < minDistancia) {
                    minDistancia = dist;
                    representant = u;
                }
            }

            c.setRepresentant(representant);
        }
    }
    /**
     * Calcula el valor WCSS (Within-Cluster Sum of Squares), que mesura la suma total de distàncies quadrades
     * de cada membre al centroid del seu clúster.
     * Aquesta mètrica permet avaluar la compacitat interna dels clústers generats per l'algorisme K-means.
     * S'utilitza especialment per determinar el valor òptim de k mitjançant el mètode del colze.
     *
     * @param clusters Llista de clústers actuals.
     * @param respostes Mapa d'usuaris i les seves respostes individuals.
     * @return Valor decimal de la suma total de distàncies quadrades (WCSS) dins de tots els clústers.
     */
    private double calcularWCSS(List<Cluster> clusters, Map<Usuari, ArrayList<Resposta<?>>> respostes) {
        double wcss = 0.0;

        for (Cluster c : clusters) {
            // Obtenim el centroide d'aquest clúster
            ArrayList<Resposta<?>> centroid = c.getCentroid();

            // Sumem les distàncies al quadrat de cada membre al seu centroide
            for (Usuari membre : c.getMembres()) {
                double dist = distancia.calcularDistancia(respostes.get(membre), centroid);

                // Important: És la suma dels QUADRATS
                wcss += dist*dist;
            }
        }
        return wcss;
    }

    /**
     * Determina el valor òptim de k (nombre de clústers) segons el mètode del colze,
     * analitzant la corba WCSS en funció de k.
     * Es calcula WCSS per diversos valors de k i es busca el punt on la disminució de WCSS s’alenteix de manera significativa ("colze"),
     * que indica una bona agrupació sense sobresegmentació. En cas de molt poques dades, retorna 2 per defecte.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @param respostes Mapa de respostes dels usuaris.
     * @return Valor òptim de k determinat pel mètode del colze.
     */
    private int elbowMethod(ArrayList<Pregunta> preguntes, Map<Usuari, ArrayList<Resposta<?>>> respostes) {

        int maxK = Math.min(respostes.size() - 1, 10);

        // Si tenim poques dades, no podem fer-ho
        if (maxK < 2) return 1;

        // Guardarem el WCSS per a cada K
        Map<Integer, Double> wcssPerK = new HashMap<>();

        // Calcul wcss x K
        for (int k = 1; k <= maxK; k++) {
            List<Cluster> clusters = kmeansStrat(preguntes, respostes, k);
            double wcss = calcularWCSS(clusters, respostes);
            wcssPerK.put(k, wcss);
        }

        //si maxK < 3 retornarem sempre k = 2
        if (maxK < 3) return 2; // Per defecte, 2

        double canviMaxim = -1.0;
        int kOptima = 2; // Comencem assumint K=2

        // Estem fent elbow method en base a la "segona derivada"
        for (int k = 2; k < maxK; k++) {
            double wcssLastK = wcssPerK.get(k - 1);
            double wcssK = wcssPerK.get(k);
            double wcssNextK = wcssPerK.get(k + 1);

            double pendent1 = wcssLastK - wcssK;
            double pendent2 = wcssK - wcssNextK;

            // El "revolt" és la diferència entre les dues caigudes.
            // Busquem el punt on la caiguda es frena més.
            double canvi = pendent1 - pendent2;

            if (canvi > canviMaxim) {
                canviMaxim = canvi;
                kOptima = k; // Aquest 'k' és el nostre colze
            }
        }

        // Comprovació especial per a l'últim punt (maxK)
        // Compara l'últim revolt (a maxK-1) amb el revolt a maxK
        double lastDrop = wcssPerK.get(maxK - 1) - wcssPerK.get(maxK);
        double secondLastDrop = wcssPerK.get(maxK - 2) - wcssPerK.get(maxK - 1);

        if ((secondLastDrop - lastDrop) > canviMaxim) {
            kOptima = maxK;
        }

        return kOptima;
    }
}
