package controladors;

import Excepcions.PlantillaNoExistent;
import domini.*;
import persistencia.CtrlPersistencia;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
/**
 * Classe de control del domini encarregada de gestionar la creació, modificació,
 * accés i anàlisi de les enquestes.
 */
public class CtrlEnquesta {

    private static CtrlEnquesta singletonObject;
    private CtrlPersistencia ctrlPersistencia;
    private IntClustering clusteringStrategy;

    private CtrlEnquesta() {
        ctrlPersistencia = CtrlPersistencia.getInstance();
        this.clusteringStrategy = new StrategyKmeans(); // Assigna l'estratègia de clustering per defecte
    }
    /**
     * Retorna la instància única del controlador d'enquestes.
     * Si la instància no existeix, la crea mitjançant el constructor privat de la classe.
     *
     * @return Instància única de CtrlEnquesta.
     */
    public static CtrlEnquesta getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlEnquesta();
        }
        return singletonObject;
    }

    /**
     *Crear una nova enquesta amb les preguntes d'una plantilla
     *
     *
     * @param titol El titol que volem que tingui la nova instància d'enquesta
     * @param desc La descripció que volem que tingui la nova instància d'enquesta
     * @param UsuariActual L'usuari que volem asociar com a creador a la nova enquesta
     * @param preguntes Les preguntes provinents de la plantilla que volem que tingui l'enquesta
     * @return retorna l'enquesta nova creada.
     */
    public Enquesta crearEnquestaplant(String titol, String desc, Usuari UsuariActual, ArrayList<Pregunta> preguntes) {
        Enquesta novaenq = new Enquesta(desc, titol);
        ArrayList<Pregunta> pr = preguntes;
        novaenq.setPreguntes(pr);
        //ara hem de crear un rol que tingui la nova enquesta i l'usuari
        Rol rolcreador = new Rol(tipusRol.CREADOR, UsuariActual,novaenq );
        //afegim el rol a la enquesta creada
        novaenq.addRol(rolcreador);
        // afegim el rol a l'usuari
        UsuariActual.afegirRol(rolcreador);
        ctrlPersistencia.guardarEnquesta( novaenq.getId(), novaenq);
        return novaenq;
    }
    /**
     *Crear una nova enquesta buida
     *
     *
     * @param titol El titol que volem que tingui la nova instància d'enquesta
     * @param desc La descripció que volem que tingui la nova instància d'enquesta
     * @param UsuariActual L'usuari que volem asociar com a creador a la nova enquesta
     * @return retorna l'enquesta nova creada.
     * @throws  IllegalArgumentException el titol de l'enquesta no pot ser null.
     */
    public Enquesta crearEnquesta(String titol, String desc, Usuari UsuariActual) throws IllegalArgumentException {
        if(titol == null) throw new IllegalArgumentException("El titol de l'enquesta no pot ser null");
        Enquesta novaenq = new Enquesta(desc, titol);
        //ara hem de crear un rol que tingui la nova enquesta i l'usuari
        Rol rolcreador = new Rol(tipusRol.CREADOR, UsuariActual,novaenq );
        //afegim el rol a la enquesta creada
        novaenq.addRol(rolcreador);
        // afegim el rol a l'usuari
        UsuariActual.afegirRol(rolcreador);
        ctrlPersistencia.guardarEnquesta( novaenq.getId(), novaenq);
        return novaenq;
    }

    /**
     *Ens dona l'enquesta amb el id que li passem
     * @param idEnquesta id que identifica l'enquesta que volem obtenir
     * @return Retorna l'enquesta amb idEnquesta
     */
    public Enquesta getEnquesta(int idEnquesta)//throws EnquestaNoExisteix
    {

        return ctrlPersistencia.getEnquesta(idEnquesta);
    }


    /**
     * Elimina de la capa de persistència l'enquesta amb l'identificador especificat.
     *
     * @param idEnquesta L'identificador únic de l'enquesta que es vol eliminar.
     */
    public void esborrarEnquesta(int idEnquesta){
        ctrlPersistencia.esborrarEnquesta(idEnquesta);
    }

    /**
     *Guarda a persistència el títol de l'enquesta amb id que li passem
     *
     *
     * @param titol El títol que volem que tingui l'enquesta
     * @param id Id de l'enquesta on volem guardar el títol
     */
    public void setNom(int id, String titol){
        ctrlPersistencia.setNom(id,titol);
    }
    /**
     * Actualitza la descripció de l'enquesta amb l'identificador indicat.
     *
     * @param desc Nova descripció.
     * @param id Identificador de l'enquesta que volem modificar.
     */
    public void setDescripcio(int id, String desc){
        ctrlPersistencia.setDescripcio(id, desc);
    }

    /*ANALISI ENQUESTA
    !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    Te tota la pinta d'una factoria abstracta
    Si voleu, podem fer aqui la factoria abstracta. Tenim StratKmeans+DEuclidea, StratKmeans+DManhattan, i si es posessin més doncs més combinacions (literalment el que hem fet a AS)
    !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

    He suposat que cridar a analitzaEnquesta fa l'analisi de l'enquesta, pero que no et retorna res, nomes l'assigna a l'enquesta.
    En cas de voler els resultats, s'han de demanar un per un (com la qualitat del cluster)
    */
    /**
     * Assigna l'estratègia de clustering basat en K-means i la distància euclidiana.
     */
    public void setKMeansDistanciaEuclidea() {
        this.clusteringStrategy = new StrategyKmeans(new DistanciaEuclidea());
    }
    /**
     * Assigna l'estratègia de clustering basat en K-means i la distància Manhattan.
     */
    public void setKMeansDistanciaManhattan() {
        this.clusteringStrategy = new StrategyKmeans(new DistanciaManhattan());
    }

    /**
     *Du a terme l'analisi per l'enquestaActual
     *
     *
     * @param enquestaActual Enquesta a la qual fem l'analisi
     */
    public void analitzaEnquesta(Enquesta enquestaActual) {
        AnalisiEnquesta analisi = new AnalisiEnquesta(enquestaActual, clusteringStrategy);
        analisi.executaAnalisiEnquestaOptim();
        enquestaActual.setAnalisiEnquesta(analisi);
    }

    /**
     *Du a terme l'analisi per l'enquestaActual buscant la maxima qualitat possible
     *
     * @param enquestaActual Enquesta a la qual fem l'analisi
     */
    public void analitzaEnquestaMaximaQualitat (Enquesta enquestaActual) {
        AnalisiEnquesta analisi = new AnalisiEnquesta(enquestaActual, clusteringStrategy);
        analisi.executaAnalisiMaximaQualitat();
        enquestaActual.setAnalisiEnquesta(analisi);
    }

    /**
     *Du a terme l'analisi per l'enquestaActual i determinem el numero de clusters que volem
     *
     *
     * @param enquestaActual Enquesta a la qual fem l'anàlisi
     * @param k Número de clusters que volem a l'anàlisi
     */
    public void analitzaEnquestaEnKGrups(Enquesta enquestaActual, int k) {
        AnalisiEnquesta analisi = new AnalisiEnquesta(enquestaActual, clusteringStrategy);
        analisi.executaAnalisiEnquestaAmbKClusters(k);
        enquestaActual.setAnalisiEnquesta(analisi);
    }

    /**
     * Es comprova la qualitat del clustering aplicat a enquestaActual
     * @return double que defineix la qualitat de l'anàlisi
     *
     */
    public double qualitatCluster(Enquesta enquestaActual) {
        AnalisiEnquesta analisi = enquestaActual.getAnalisiEnquesta();
        if (analisi != null) {
            return analisi.getQualitatCluster();
        }
        //AQUI HAURIA DE SALTAR UNA EXCEPCIO
        return -1; // O alguna altra indicació que no hi ha anàlisi disponible
    }

}
