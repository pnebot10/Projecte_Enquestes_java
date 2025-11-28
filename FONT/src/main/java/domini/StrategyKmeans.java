package domini;

import java.util.*;
import Excepcions.KNoValida;
import Excepcions.NoHiHaRespostesSuficients;
import Excepcions.NoTePreguntes;

/**
 * Implementació de l'estratègia de clustering K-means i K-means++ per analitzar resultats d'enquestes.
 * Permet agrupar usuaris en clústers segons el patró de respostes, utilitzant estratègies configurables de distància.
 * Proporciona anàlisi òptima automàtica (amb càlcul dinàmic de k), agrupació forçada (k especificat),
 * i avaluació quantitativa de la qualitat dels clústers.
 * Incorpora la inicialització K-means++, càlcul de nous centroides, assignació de membres,
 * càlcul de representants i determinació de la k òptima mitjançant el mètode del colze.
 */
public class StrategyKmeans implements IntClustering {
    /** Estratègia de càlcul de distància utilitzada per comparar perfils de respostes.*/
    private Distancia distancia;

    /** Conjunt de paraules a eliminar en la neteja de textos. Son paraules que es consideren irrellevants per a l'anàlisi de text. */
    private static final Set<String> neteja = new HashSet<>(Arrays.asList(
            "a", "amb", "de", "des", "en", "per", "sense", "sobre", "cap", "contra",
            "entre", "fins", "segons", "sota", "davant", "darrere", "lluny", "prop",
            "el", "la", "els", "les", "un", "una", "uns", "unes", "i", "o", "u", "però",
            "si", "que", "què", "com", "on", "quan", "qui", "perquè", "encara", "tot",
            "molt", "gens", "res", "també", "ja", "sempre", "mai", "ara", "després",
            "ha", "va", "meu", "teu", "seu", "nostre", "vostre", "als", "dels", "pels", "es",
            "se", "em", "et", "ens", "us", "pero", "al"
    ));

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
     * Metode que inicialitza els atributs Preguntes i Respostes de la classe per tal de preparar-los per l'algorisme Kmeans.
     * @param preguntes Conjunt de preguntes de l'enquesta a analitzar.
     * @return Retorna un mapa amb les respostes dels usuaris a les preguntes de l'enquesta. Cada fila correspon a un usuari
     * i cada columna a una pregunta. Quan un usuari no ha respost a una pregunta, la posició corresponponent és null.
     */
    private Map<String, ArrayList<Resposta<?>>> inicialitzaRespostes(ArrayList<Pregunta> preguntes) {
        //Conjunt de respostes dels usuaris de n*m (n=numero de preguntes, m=numero d'usuaris que han respost a l'enquesta)
        Map<String, ArrayList<Resposta<?>>> respostes = new HashMap<>();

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
                String u = r.getUsuari().getUsername();
                respostes.putIfAbsent(u, new ArrayList<>(Collections.nCopies(nCols, null)));
            }
        }


        /*
        Ara omplim la matriu amb les respostes reals dels usuaris a les preguntes
        Si alguna resposta es de tipus text, la netegem abans d'afegir-la a la matriu
        Cost de recórrer totes les preguntes i totes les respostes d'aquestes: O(n*m*l)
         */
        for (int i = 0; i < nCols; i++) {
            Pregunta p_i = preguntes.get(i);
            //Per cada pregunta rebem les respostes, NOMES aquelles que no son null
            for (Resposta<?> r : p_i.getRespostes()) {

                if (r instanceof RespostaText && r.getAnswer() != null) {
                    RespostaText res = (RespostaText) r;
                    RespostaText copia = new RespostaText(null, res.getPreguntaText(), res.getUsuari());
                    //Cost O(l) on l es la longitud de la resposta textual
                    String netejat = netejarText(res.getAnswer());
                    copia.setAnswer(netejat);
                    ArrayList<Resposta<?>> rAux = respostes.get(r.getUsuari().getUsername());
                    rAux.set(i, copia);
                } else {
                    //Agafem l'array de les respostes i el canviem
                    ArrayList<Resposta<?>> rAux = respostes.get(r.getUsuari().getUsername());
                    rAux.set(i, r);
                }


            }
        }
        //Cost total O(2*n*m*l) = O(n*m*l)
        return respostes;
    }

    /**
     * Metode que neteja el text d'una resposta de text.
     * Elimina paraules buides i caracters de puntuacio innecessaris.
     * @param answer Text original de la resposta.
     * @return Text netejat amb paraules rellevants.
     */
    private String netejarText(String answer) {
        if (answer == null ||answer.isEmpty()) return "";

        //ho convertim tot a minuscula
        String res = answer.toLowerCase();
        //eliminem tot tipus de puntuacio (excepte accents i alguns caracters especials)
        //[^a-z0-9\sàáèéíòóúçñ·] -> nomes deixem lletres minuscules, numeros, espais i alguns caracters especials
        res = res.replaceAll("[^a-z0-9\\sàáèéíòóúçñ·]", ""); // Elimina puntuacio
        //Ho separem en paraules segons els espais (encara que hi hagi mes d'un espai seguit "+")
        String[] paraules = res.split("\\s+");

        //Filtrem totes les paraules que no volem que estan a "neteja"
        StringBuilder sb = new StringBuilder();
        for (String paraula : paraules) {
            // Nomes afegim la paraula si no esta a la llista de paraules a netejar
            if (!paraula.isEmpty() && !neteja.contains(paraula)) {
                sb.append(paraula).append(" ");
            }
        }
        //Cost O(l) on l es la longitud del text original
        return sb.toString().trim(); //trim -> per treure l'ultim espai
    }


    /**
     * Metode que analitza les preguntes i retorna una llista de clusters creats segons l'algorisme KMeans i KMeans++.
     * El nombre de clusters k s'ha de determinar automaticament per a que sigui el que obte la maxima qualitat (depen tambe de la probabilitat)
     * La inicialitzacio s'ha realitzat amb l'algorisme KMeans++.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @throws NoHiHaRespostesSuficients Si no hi ha respostes suficients per determinar un k optim o per executar l'algorisme KMeans.
     * @throws NoTePreguntes Si l'enquesta no te preguntes.
     * @return Llista de clusters creats segons l'algorisme KMeans i KMeans++ amb k clusters seleccionats de forma optima.
     */
    public List<Cluster> analitzaMaximaQualitat(ArrayList<Pregunta> preguntes) throws NoTePreguntes, NoHiHaRespostesSuficients {
        if (preguntes.isEmpty()) throw new NoTePreguntes();
        //inicialitzem les respostes dels usuaris
        //Cost O(n*m*l)
        Map<String, ArrayList<Resposta<?>>> respostes = inicialitzaRespostes(preguntes);
        if (respostes.isEmpty()) throw new NoHiHaRespostesSuficients("No hi ha respostes suficients per executar l'algorisme.");
        //inicialitzem la k per trobar el numero de clusters optim
        //Cost O(n*m^2*l^2)
        int kOptima = trobaKMaximaQualitat(preguntes, respostes);
        //retornem l'analisi amb k optima i l'algorisme kmeans + kmeans++
        //Cost O(n*m*l^2)
        List<Cluster> res;
        try {
            res = kmeansStrat(preguntes, respostes, kOptima);
        } catch (KNoValida e) {
            throw new NoHiHaRespostesSuficients("No hi ha respostes suficients per determinar un k òptim");
        }
        //Com sabem que aqui el numero de clusters SI que es constant -> O(n*m^2*l^2).
        return res;
    }

    /**
     * Metode que troba el k que dona la maxima qualitat segons l'analisi de les preguntes i respostes.
     * Prova k des de 2 fins al minim entre 10 i respostes.size(). Retorna el k que dona la millor qualitat segons la formula silhouette.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @param respostes Mapa de respostes dels usuaris a les preguntes de l'enquesta.
     * @return El k que dona la millor qualitat segons la formula silhouette.
     */
    private int trobaKMaximaQualitat(ArrayList<Pregunta> preguntes, Map<String, ArrayList<Resposta<?>>> respostes) {
        double millorQualitat = -2;
        int kOptima = 1;
        //Provem k des de 2 fins a 10
        for (int k = 1; k <= Math.min(10, respostes.size()); ++k) {
            List<Cluster> clusters;

            //Cost O(n*m*l^2) (considerem c constant en aquest cas)
            clusters = kmeansStrat(preguntes, respostes, k);

            //Cost O(n*m^2*l^2)
            double qualitat = avaluaQualitatCluster(clusters, preguntes);
            if (qualitat > millorQualitat) {
                millorQualitat = qualitat;
                kOptima = k;
            }
        }

        //Cost total O(n*m^2*l^2)
        return kOptima;
    }


    /**
     * Metode que analitza les preguntes i retorna una llista de clusters creats segons l'algorisme KMeans i KMeans++.
     * El nombre de clusters k s'ha de determinar automaticament per a que sigui l'optim.
     * La inicialitzacio s'ha realitzat amb l'algorisme KMeans++.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @throws NoHiHaRespostesSuficients Si no hi ha respostes suficients per determinar un k optim o per executar l'algorisme KMeans.
     * @throws NoTePreguntes Si l'enquesta no te preguntes.
     * @return Llista de clústers creats segons l'algorisme KMeans i KMeans++ amb k clusters seleccionats de forma òptima.
     */
    public List<Cluster> analitzaOptim(ArrayList<Pregunta> preguntes) throws NoTePreguntes, NoHiHaRespostesSuficients {
        if (preguntes.isEmpty()) throw new NoTePreguntes();
        //inicialitzem les respostes dels usuaris
        //Cost O(n*m*l)
        Map<String, ArrayList<Resposta<?>>> respostes = inicialitzaRespostes(preguntes);
        if (respostes.isEmpty()) throw new NoHiHaRespostesSuficients("No hi ha respostes suficients per executar l'algorisme.");
        //inicialitzem la k per trobar el numero de clusters optim
        //Cost O(n*m*l^2)
        int kOptima = elbowMethod(preguntes, respostes);
        //retornem l'analisi amb k optima i l'algorisme kmeans + kmeans++
        //Cost O(n*m*l^2) -> Cost total O(n*m*l^2)
        List<Cluster> res;
        try {
            res = kmeansStrat(preguntes, respostes, kOptima);
        } catch (KNoValida e) {
            throw new NoHiHaRespostesSuficients("No hi ha respostes suficients per determinar un k òptim");
        }
        //Com sabem que aqui el numero de clusters SI que es constant, (kOptima <=10) -> Cost = O(n*m*l^2)
        return res;
    }

    /**
     * Mètode que executa l'algorisme Kmeans per agrupar les respostes dels usuaris en k grups.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @param k Nombre de clústers a crear.
     * @throws KNoValida Si k no està entre 1 i el nombre de respostes d'usuaris.
     * @throws NoHiHaRespostesSuficients Si no hi ha respostes suficients per executar l'algorisme KMeans.
     * @throws NoTePreguntes Si l'enquesta no te preguntes.
     * @return Llista de k clústers creats segons l'algorisme Kmeans.
     *
     */
    public List<Cluster> analitzaEnKGrups(ArrayList<Pregunta> preguntes, int k) throws NoTePreguntes, KNoValida, NoHiHaRespostesSuficients {
        if (preguntes.isEmpty()) throw new NoTePreguntes();
        //inicialitzem les respostes dels usuaris
        //Cost O(n*m*l)
        Map<String, ArrayList<Resposta<?>>> respostes = inicialitzaRespostes(preguntes);
        if (respostes.isEmpty()) throw new NoHiHaRespostesSuficients("No hi ha respostes suficients per determinar executar l'algorisme.");
        //Cost O(c^2*n*m*l^2)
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
     * @throws KNoValida Si k no està entre 1 i el nombre de respostes d'usuaris.
     * @return Llista de clústers creats segons l'algorisme Kmeans.
     */
    private List<Cluster> kmeansStrat(ArrayList<Pregunta> preguntes, Map<String, ArrayList<Resposta<?>>> respostes, int k) throws KNoValida {
        if (k < 1 || k > respostes.size()) {
            throw new KNoValida("K ha d'estar entre 1 i el nombre de respostes d'usuaris.");
        }
        final int maxIteracions = 300;
        boolean hasFinished = false;
        //Cost O(n*m)
        //Eliminem repetits de respostes per inicialitzar centroids
        Set<ArrayList<Resposta<?>>> senseRepetits = new HashSet<>(respostes.values());
        List<ArrayList<Resposta<?>>> senseRepetitsLlista = new ArrayList<>(senseRepetits);
        //Inicialitzem centroids amb kmeans++

        //Cost O(c^2*n*m*l^2)
        List<ArrayList<Resposta<?>>> centroids = inicialitzaCentroids(senseRepetitsLlista, k);

        //Llista de clusters inicials que es retornaran
        List<Cluster> clusters = new ArrayList<>();
        //Sabent que n es el num preguntes, m el num usuaris, p el numero de paraules en una resposta textual i l la longitud de les respostes textuals
        for (int i = 0; i < maxIteracions && !hasFinished; i++) {
            //Assigna cada persona al centroid més proper -> Cost O(c*n*m*l^2)
            clusters = assignarCentroids(centroids, respostes);
            //Calcula nous centroids per si han canviat -> Cost O(n*m*p)
            List<ArrayList<Resposta<?>>> nousCentroids = calculaNousCentroids(clusters, respostes, preguntes);
            //Comprova si els centroids han canviat -> Cost O(c * n * nopc * long). Sent n el num preg. nopc el num d'opcions d'una pregunta, c el num. de clusters i long la longitud de les opcions.
            hasFinished = centroids.equals(nousCentroids);
            //Actualitza els centroids -> Cost O(1)
            centroids = nousCentroids;
        }

        //Cost O(n*m*l^2)
        calculaRepresentantsClusters(clusters, respostes);

        //Cost total O(c^2*n*m*l^2)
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
        //Cost O(n*m*l)
        Map<String, ArrayList<Resposta<?>>> respostes = inicialitzaRespostes(preguntes);
        //Retornem la qualitat dels clusters segons la formula silhouette
        //Cost O(m^2) * O(n*l^2) -> O(n*m^2*l^2)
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
    private double  silhouette(List<Cluster> clusters, Map<String, ArrayList<Resposta<?>>> respostes) {
        //Valor de silhouette total
        double s = 0;
        //Numero d'individus considerats
        int nIndividus = 0;
        //Si nomes hi ha un cluster, no es pot calcular la silhouette
        if (clusters.size() <= 1) return 0.0;
        /*
        On m es el numero d'usuaris, l el tamany d'una resposta textual,
        k es el numero d'opcions en una pregunta no ordenada multiple i t la longitud
        maxima d'una opcio d'una resposta d'una pregunta no ordenada multiple.
        Cost O(m^2) * O(n*l^2) -> O(n*m^2*l^2)
        */
        for (Cluster c : clusters) {
            //No podem calcular la silhouette per un cluster amb 0 o 1 membres
            if (c.getMembres().size() <= 1) continue;

            for (String membre : c.getMembres()) {
                double a = 0;
                double b = Double.MAX_VALUE;
                for (Cluster cb : clusters) {
                    //Evitem clusters sense membres
                    if (cb.getMembres().isEmpty()) continue;
                    double bAux = 0;
                    for (String membreB : cb.getMembres()) {
                        double dist = distancia.calcularDistancia(respostes.get(membre), respostes.get(membreB));
                        if (c==cb) {
                            if (!membre.equals(membreB)) a += dist;
                        } else bAux += dist;
                    }
                    //Si el cluster es diferent, calculem la distancia mitjana al cluster
                    if (c != cb) {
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
        //Complexitat total O(n*m^2*l^2)
        return s/(double) nIndividus;
    }


    /**
     * Metode que inicialitza els centroids per l'algorisme Kmeans.
     * Basat en l'algorisme Kmeans++.
     * @param respostesNoRepetides Mapa de respostes dels usuaris a les preguntes de l'enquesta.
     * @param k Nombre de centroids a inicialitzar.
     * @return Llista de centroids inicials sense repeticions.
     */
    private List<ArrayList<Resposta<?>>> inicialitzaCentroids(List<ArrayList<Resposta<?>>> respostesNoRepetides, int k) {
        List<ArrayList<Resposta<?>>> centroids = new ArrayList<>();
        //Si no hi ha respostes -> retornem centroids buids. Si hi ha menys respostes que k, retornem totes les respostes com a centroids
        if (respostesNoRepetides == null || respostesNoRepetides.isEmpty()) return centroids;
        else if (respostesNoRepetides.size() <= k) {
            //Afegim totes les respostes com a centroids
            //Cost O(m)
            centroids.addAll(respostesNoRepetides);
            return centroids;
        }

        //Escollim el primer centroid aleatoriament
        int rand = (int) (Math.random() * respostesNoRepetides.size());
        //O(1)
        centroids.add(new ArrayList<>(respostesNoRepetides.get(rand)));
        //O(1) -> fem intercanvi de primer i ultim per evitar O(m)
        ArrayList<Resposta<?>> ultimElement = respostesNoRepetides.getLast();
        respostesNoRepetides.set(rand, ultimElement);
        respostesNoRepetides.removeLast();

        // Seleccionem el seguent centroid segons la distancia minima al centroid ja escollit
        // Tot i aixo, els centroids restants s'escullen segons probabilitat, i a mes distancia mes probabilitat
        while (centroids.size() < k) {
            ArrayList<Double> distancies = new ArrayList<>();
            double suma = 0;

            //Cost O(c * n * m * l^2) on m es el numero de usuaris i l la longitud de les respostes de text
            for (int i = 0; i < respostesNoRepetides.size(); i++) {
                double minDist = Double.MAX_VALUE;
                for (ArrayList<Resposta<?>> centroid : centroids) {
                    double dist = distancia.calcularDistancia(respostesNoRepetides.get(i), centroid);
                    if (dist < minDist) minDist = dist;
                }
                distancies.add(minDist * minDist);
                suma += minDist * minDist;
            }

            //Agafem seguent centroid segons probabilitat
            double r = Math.random() * suma;
            double acumulat = 0;

            //Cost O(m)
            for (int i = 0; i < respostesNoRepetides.size(); i++) {
                acumulat += distancies.get(i);
                if (acumulat >= r) {
                    centroids.add(new ArrayList<>(respostesNoRepetides.get(i)));
                    ultimElement = respostesNoRepetides.getLast();
                    respostesNoRepetides.set(i, ultimElement);
                    respostesNoRepetides.removeLast();

                    break;
                }
            }
        }

        //Cost O(c^2 * n * m * l^2)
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
    private List<ArrayList<Resposta<?>>> calculaNousCentroids(List<Cluster> clusters, Map<String, ArrayList<Resposta<?>>> respostes, ArrayList<Pregunta> preguntes) {

        //Resultat dels nous centroids
        List<ArrayList<Resposta<?>>> centroids = new ArrayList<>();
        int nCols = preguntes.size();

        for (Cluster c : clusters) {
            //Son els membres que pertanyen al cluster c (aquells que s'apropen mes al seu centroide)
            ArrayList<String> membresCluster = c.getMembres();


            /*
            Per tal de calcular el nou centroid, cal agrupar les respostes dels usuaris per pregunta
            Es a dir, per cada pregunta, tenir una llista amb les respostes de tots els usuaris que pertanyen al cluster
             */

            //O(n)
            ArrayList<ArrayList<Resposta<?>>> respostesCluster = new ArrayList<>();
            for (int i = 0; i < nCols; ++i) {
                respostesCluster.add(new ArrayList<>());
            }

            //Cost O(n*m/c) on n es el numero de preguntes, c els clusters i m el numero de membres del cluster
            //Per cada usuari membre del cluster, afegim les seves respostes a les llistes corresponents
            for (String membre : membresCluster) {
                //Les respostes del usuari membre
                ArrayList<Resposta<?>> respostaMembre = respostes.get(membre);

                int i_Pregunta = 0;
                for (Resposta<?> r : respostaMembre) {
                    respostesCluster.get(i_Pregunta++).add(r);
                }
            }

            ArrayList<Resposta<?>>  nouCentroid = new ArrayList<>();

            //Cost O(n * m * p) on n es el numero de preguntes, m el numero de membres i p numero de paraules en una resposta textual
            //Calculem el nou centroid per cada pregunta
            for (int i = 0; i < nCols; ++i) {
                //Cost O(m * p) on m es el numero de membres i p numero de paraules en una resposta textual
                Resposta<?> r = preguntes.get(i).calculaCentroid(respostesCluster.get(i));
                nouCentroid.add(r);
            }
            centroids.add(nouCentroid);
        }

        //Cost total O(n*m*p) ja que c * O(n * m/c * p) = O(n*m*p)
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
    private List<Cluster> assignarCentroids(List<ArrayList<Resposta<?>>> centroids, Map<String, ArrayList<Resposta<?>>> respostes) {
        List<Cluster> clusters = new ArrayList<>();

        //Els centroids segueixen sent els mateixos. Inicialitzem els clusters amb aquests centroids
        for (ArrayList<Resposta<?>> centroid : centroids) {
            clusters.add(new Cluster(centroid));
        }

        //Per cada resposta a una enquesta d'un usuari, calcula la distancia a cada centroid i l'assigna al cluster més proper
        //Cost O(m*c) -> m = numero d'usuaris que han respost a l'enquesta i c = numero de clusters
        //O(n * m * c * l^2) on l es la longitud de les respostes de text
        for (Map.Entry<String, ArrayList<Resposta<?>>> resposta : respostes.entrySet()) {
            double minDistancia = Double.MAX_VALUE;
            int clusterMesProper = -1;

            //Calculem el centroid que esta a la distancia més propera (c)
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
        //Cost O(c * n * m * l^2)
        return clusters;
    }

    /**
     * Mètode que calcula els representants de cada clúster.
     * El representant és l'usuari dins del clúster que està més proper al centroid del clúster.
     * Ho actualitza directament al atribut del cluster.
     * @param clusters Llista de clústers actuals.
     * @param respostes Mapa de respostes dels usuaris a les preguntes de l'enquesta.
     */
    public void calculaRepresentantsClusters(List<Cluster> clusters, Map<String, ArrayList<Resposta<?>>> respostes) {
        //Per cada cluster, busquem el membre més proper al centroid, aquest sera el representant del cluster (c it.)
        for (Cluster c : clusters) {
            double minDistancia = Double.MAX_VALUE;
            String representant = null;


            /*
            Fem m/c iteracions on m es el numero de membres del cluster i c els clusters
            Cost O(m/c) -> Si el cost de distancia es O(n*l^2) on l es la longitud de les respostes de text
            O(c * m/c * n * l^2) ->  O(n * m * l^2)
            Aleshores el cost total es O(n * m * l^2)
            */
            for (int i = 0; i < c.getMembres().size(); ++i) {
                String u = c.getMembres().get(i);
                double dist = distancia.calcularDistancia(respostes.get(u), c.getCentroid());
                if (dist < minDistancia) {
                    minDistancia = dist;
                    representant = u;
                }
            }

            c.setRepresentant(representant);
        }
        //Cost total O(n * m * l^2)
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
    private double calcularWCSS(List<Cluster> clusters, Map<String, ArrayList<Resposta<?>>> respostes) {
        double wcss = 0.0;

        //El cost d'aquest bucle es O(n * m * l^2) on m es el numero d'usuaris i l la longitud de les respostes de text
        for (Cluster c : clusters) {
            // Obtenim el centroide d'aquest clúster
            ArrayList<Resposta<?>> centroid = c.getCentroid();
            // Sumem les distàncies al quadrat de cada membre al seu centroide
            for (String membre : c.getMembres()) {
                double dist = distancia.calcularDistancia(respostes.get(membre), centroid);
                wcss += dist*dist;
            }
        }
        //Cost O(n * m * l^2)
        //Això ens retorna la distancia entre els membres d'un cluster i el seu centroide.
        //Que correspon a la distancia interior del cluster.
        return wcss;
    }

    /**
     * Determina el valor òptim de k (nombre de clústers) segons el mètode del colze,
     * analitzant la corba WCSS en funció de k.
     * Es calcula WCSS per diversos valors de k i es busca el punt on la disminució de WCSS s’alenteix de manera significativa ("colze"),
     * que indica una bona agrupació. En cas de molt poques dades, retorna 2 per defecte.
     * @param preguntes Llista de preguntes de l'enquesta.
     * @param respostes Mapa de respostes dels usuaris.
     * @return Valor òptim de k determinat pel mètode del colze.
     */
    private int elbowMethod(ArrayList<Pregunta> preguntes, Map<String, ArrayList<Resposta<?>>> respostes) {
        int maxK = Math.min(respostes.size() - 1, 10);
        // Si tenim poques dades, no podem fer-ho.
        if (maxK < 2) return 1;
        if (maxK < 3) return 2;

        // Guardarem el WCSS per a cada K
        ArrayList<Double> wcssPerK = new ArrayList<>();

        // Calcul wcss x K. Amb cost O(m*l^2) on m es el numero d'usuaris i l es la longitud dels strings de les respostes de text
        for (int k = 1; k <= maxK; k++) {
            //O(n*m*l^2)
            List<Cluster> clusters = kmeansStrat(preguntes, respostes, k);
            //O(n*m*l^2)
            double wcss = calcularWCSS(clusters, respostes);
            wcssPerK.add(wcss);
        }
        /*
        Ara al arrays wcssPerK tenim el WCSS per cada K des de 1 fins a maxK
        wcssPerK[0] = WCSS per K=1
        wcssPerK[1] = WCSS per K=2
        ...
        wcssPerK[maxK-1] = WCSS per K=maxK = 10 o respostes.size()-1

        El que volem calcular es el punt on la caiguda del WCSS es frena mes
        Aixo es tradueix a trobar el punt on la "segona derivada" es maxima
        Com no calculem la segona derivada, la intentem simular
        Mirem el canvi de pendent de cada segment i seleccionarem aquell amb el canvi mes gran
         */
        double canviMaxim = -1.0;
        int kOptima = 2; // Comencem assumint K=2

        for (int k = 2; k < maxK; k++) {
            double wcssLastK = wcssPerK.get(k - 2);
            double wcssK = wcssPerK.get(k-1);
            double wcssNextK = wcssPerK.get(k);

            //Calculem els pendents entre els punts p1 -> (k-2 - k-1) i p2 -> (k-1 - k)
            double pendent1 = wcssLastK - wcssK;
            double pendent2 = wcssK - wcssNextK;


            // Busquem el punt on la caiguda es frena més.
            double canvi = pendent1 - pendent2;

            if (canvi > canviMaxim) {
                canviMaxim = canvi;
                kOptima = k; // Aquest 'k' és el nostre colze ja que calculem el canvi de k.
            }
        }

        //O(n*m*l^2)
        return kOptima;
    }
}
