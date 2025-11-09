package controladors;

import domini.*;
import persistencia.CtrlPersistencia;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class CtrlEnquesta {

    private static CtrlEnquesta singletonObject;
    private CtrlPersistencia ctrlPersistencia;
    private IntClustering clusteringStrategy;

    private CtrlEnquesta() {
        ctrlPersistencia = CtrlPersistencia.getInstance();
        this.clusteringStrategy = new StrategyKmeans(); // Assigna l'estratègia de clustering per defecte
    }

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
     */
    public void crearEnquestaplant(String titol, String desc, Usuari UsuariActual, ArrayList<Pregunta> preguntes) {
        Enquesta novaenq = new Enquesta(titol, desc);
        ArrayList<Pregunta> pr = preguntes;
        novaenq.setPreguntes(pr);

        //ara hem de crear un rol que tingui la nova enquesta i l'usuari
        Rol rolcreador = new Rol(tipusRol.CREADOR, UsuariActual,novaenq );
        //afegim el rol a la enquesta creada
        novaenq.addRol(rolcreador);
        // afegim el rol a l'usuari
        UsuariActual.afegirRol(rolcreador);
        ctrlPersistencia.guardarEnquesta( novaenq.getId(), novaenq);

        // Aquí aniria la lògica per desar l'enquesta a la base s'ha de guradar al ctrl de persistència?
    }
    /**
     *Crear una nova enquesta buida
     *
     *
     * @param titol El titol que volem que tingui la nova instància d'enquesta
     * @param desc La descripció que volem que tingui la nova instància d'enquesta
     * @param UsuariActual L'usuari que volem asociar com a creador a la nova enquesta
     */
    public Enquesta crearEnquesta(String titol, String desc, Usuari UsuariActual) {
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

    public Enquesta getEnquesta(int idEnquesta)//throws EnquestaNoExisteix
    {

        ctrlPersistencia.getEnquesta(idEnquesta);
    }


    /**
     * Elimina de la capa de persistència l'enquesta amb l'identificador especificat.
     *
     * @param idEnquesta L'identificador únic de l'enquesta que es vol eliminar.
     */
    public void esborrarEnquesta(int idEnquesta){
        ctrlPersistencia.esborrarEnquesta(idEnquesta);
    }

    public void setNom(int id, String titol){
        ctrlPersistencia.setNom(id,titol);
    }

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

    public void setKMeansDistanciaEuclidea() {
        this.clusteringStrategy = new StrategyKmeans(new DistanciaEuclidea());
    }

    public void setKMeansDistanciaManhattan() {
        this.clusteringStrategy = new StrategyKmeans(new DistanciaManhattan());
    }

    public void analitzaEnquesta(Enquesta enquestaActual) {
        AnalisiEnquesta analisi = new AnalisiEnquesta(enquestaActual, clusteringStrategy);
        analisi.executaAnalisiEnquestaOptim();
        enquestaActual.setAnalisiEnquesta(analisi);
    }

    public void analitzaEnquestaEnKGrups(Enquesta enquestaActual, int k) {
        AnalisiEnquesta analisi = new AnalisiEnquesta(enquestaActual, clusteringStrategy);
        analisi.executaAnalisiEnquestaAmbKClusters(k);
        enquestaActual.setAnalisiEnquesta(analisi);
    }

    public double qualitatCluster(Enquesta enquestaActual) {
        AnalisiEnquesta analisi = enquestaActual.getAnalisiEnquesta();
        if (analisi != null) {
            return analisi.getQualitatCluster();
        }
        //AQUI HAURIA DE SALTAR UNA EXCEPCIO
        return -1; // O alguna altra indicació que no hi ha anàlisi disponible
    }

}
