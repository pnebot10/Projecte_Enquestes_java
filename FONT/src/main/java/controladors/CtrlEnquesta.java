package controladors;

import Excepcions.*;
import domini.*;
import persistencia.CtrlPersistencia;

import java.io.IOException;
import java.util.ArrayList;
/**
 * Classe de control del domini encarregada de gestionar la creació, modificació,
 * accés i anàlisi de les enquestes.
 */
public class CtrlEnquesta {

    /**
     * Instància única del controlador de domini (patró Singleton).
     */
    private static CtrlEnquesta singletonObject;
    /**
     * Instància del controlador de persistència encarregat de guardar dades.
     */
    private CtrlPersistencia ctrlPersistencia;
    /**
     * Estratègia de clustering utilitzada per l'anàlisi d'enquestes.
     */
    private IntClustering clusteringStrategy;


    private ArrayList<Plantilla> plantilles;

    /**
     * Constructora per defecte de CtrlEnquesta. S'encarrega d'inicialitzar els atributs.
     */
    private CtrlEnquesta() {
        ctrlPersistencia = CtrlPersistencia.getInstance();
        this.clusteringStrategy = new StrategyKmeans(); // Assigna l'estratègia de clustering per defecte
        this.plantilles = new ArrayList<>();
        iniciarPlantilles();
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

    /** Constructora de CtrlEnquesta per fer la prova unitaria.
     *
     * @param ctrlPersistencia el controlador de persistència a utilitzar.*/
    public CtrlEnquesta(CtrlPersistencia ctrlPersistencia) {
        this.ctrlPersistencia = ctrlPersistencia;}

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
    public Enquesta crearEnquestaplant(String titol, String desc, Usuari UsuariActual, ArrayList<Pregunta> preguntes) throws UsuariNoExisteix, EnquestaNoExisteix, RolJaAssociat, IOException {
        Enquesta novaenq = new Enquesta(desc, titol);
        novaenq.setPreguntes(preguntes);
        //ara hem de crear un rol que tingui la nova enquesta i l'usuari
        Rol rolcreador = new Rol(tipusRol.CREADOR, UsuariActual,novaenq );
        //afegim el rol a la enquesta creada
        novaenq.addRol(rolcreador);
        // afegim el rol a l'usuari
        UsuariActual.afegirRol(rolcreador);
        ctrlPersistencia.guardarEnquesta( novaenq.getId(), novaenq);
        ctrlPersistencia.assignarRol(UsuariActual.getUsername(), tipusRol.CREADOR, novaenq.getId());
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
    public Enquesta crearEnquesta(String titol, String desc, Usuari UsuariActual) throws IllegalArgumentException, UsuariNoExisteix, EnquestaNoExisteix, RolJaAssociat, IOException {
        if(titol == null) throw new IllegalArgumentException("El titol de l'enquesta no pot ser null");
        Enquesta novaenq = new Enquesta(desc, titol);
        //ara hem de crear un rol que tingui la nova enquesta i l'usuari
        Rol rolcreador = new Rol(tipusRol.CREADOR, UsuariActual,novaenq );
        //afegim el rol a la enquesta creada
        novaenq.addRol(rolcreador);
        // afegim el rol a l'usuari
        UsuariActual.afegirRol(rolcreador);
        ctrlPersistencia.guardarEnquesta( novaenq.getId(), novaenq);
        ctrlPersistencia.assignarRol(UsuariActual.getUsername(), tipusRol.CREADOR, novaenq.getId());
        return novaenq;
    }


    /**
     * Elimina de la capa de persistència l'enquesta amb l'identificador especificat.
     *
     * @param idEnquesta L'identificador únic de l'enquesta que es vol eliminar.
     *
     */
    public void esborrarEnquesta(int idEnquesta) throws EnquestaNoExisteix, IOException {
        ctrlPersistencia.esborrarEnquesta(idEnquesta);
    }

    /**
     *Guarda a persistència el títol de l'enquesta amb id que li passem
     *
     *
     * @param titol El títol que volem que tingui l'enquesta
     * @param id Id de l'enquesta on volem guardar el títol
     */
    public void setNom(int id, String titol) throws EnquestaNoExisteix, IOException {
        ctrlPersistencia.setNom(id,titol);
    }
    /**
     * Actualitza la descripció de l'enquesta amb l'identificador indicat.
     *
     * @param desc Nova descripció.
     * @param id Identificador de l'enquesta que volem modificar.
     */
    public void setDescripcio(int id, String desc) throws EnquestaNoExisteix, IOException {
        ctrlPersistencia.setDescripcio(id, desc);
    }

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
    public void analitzaEnquesta(Enquesta enquestaActual) throws IOException, EnquestaNoExisteix, PreguntaNoExisteix, NoHiHaRespostesSuficients, NoTePreguntes {
        AnalisiEnquesta analisi = new AnalisiEnquesta(enquestaActual, clusteringStrategy);
        for (Pregunta p : enquestaActual.getPreguntes()) {
            ArrayList<Resposta<?>> respostesRespostes = ctrlPersistencia.getRespostesPregunta(enquestaActual.getId(), p);
            for (Resposta<?> r : respostesRespostes) {
                p.associarResposta(r);
            }
        }
        analisi.executaAnalisiEnquestaOptim();
        enquestaActual.setAnalisiEnquesta(analisi);
        ctrlPersistencia.guardarAnalisiEnquesta(enquestaActual.getId(), analisi);
    }

    /**
     *Du a terme l'analisi per l'enquestaActual buscant la maxima qualitat possible
     *
     * @param enquestaActual Enquesta a la qual fem l'analisi
     */
    public void analitzaEnquestaMaximaQualitat (Enquesta enquestaActual) throws IOException, EnquestaNoExisteix, PreguntaNoExisteix, NoHiHaRespostesSuficients, NoTePreguntes {
        AnalisiEnquesta analisi = new AnalisiEnquesta(enquestaActual, clusteringStrategy);
        for (Pregunta p : enquestaActual.getPreguntes()) {
            ArrayList<Resposta<?>> respostesRespostes = ctrlPersistencia.getRespostesPregunta(enquestaActual.getId(), p);
            for (Resposta<?> r : respostesRespostes) {
                p.associarResposta(r);
            }
        }
        analisi.executaAnalisiMaximaQualitat();
        enquestaActual.setAnalisiEnquesta(analisi);
        ctrlPersistencia.guardarAnalisiEnquesta(enquestaActual.getId(), analisi);
    }

    /**
     *Du a terme l'analisi per l'enquestaActual i determinem el numero de clusters que volem
     *
     *
     * @param enquestaActual Enquesta a la qual fem l'anàlisi
     * @param k Número de clusters que volem a l'anàlisi
     */
    public void analitzaEnquestaEnKGrups(Enquesta enquestaActual, int k) throws IOException, EnquestaNoExisteix, PreguntaNoExisteix, NoHiHaRespostesSuficients, NoTePreguntes {
        AnalisiEnquesta analisi = new AnalisiEnquesta(enquestaActual, clusteringStrategy);
        for (Pregunta p : enquestaActual.getPreguntes()) {
            ArrayList<Resposta<?>> respostesRespostes = ctrlPersistencia.getRespostesPregunta(enquestaActual.getId(), p);
            for (Resposta<?> r : respostesRespostes) {
                p.associarResposta(r);
            }
        }
        analisi.executaAnalisiEnquestaAmbKClusters(k);
        enquestaActual.setAnalisiEnquesta(analisi);
        ctrlPersistencia.guardarAnalisiEnquesta(enquestaActual.getId(), analisi);
    }

    /**
     * Es comprova la qualitat del clustering aplicat a enquestaActual
     * @return double que defineix la qualitat de l'anàlisi
     *
     */
    public double qualitatCluster(Enquesta enquestaActual) throws IllegalStateException, EnquestaNoExisteix, AnalisiNoExisteix, IOException {
        AnalisiEnquesta analisi = null;
        if (enquestaActual == null) {
            throw new IllegalStateException("No s'ha seleccionat cap enquesta.");
        } else if (enquestaActual.getAnalisiEnquesta() == null) {
            try {
                analisi = ctrlPersistencia.getAnalisiEnquesta(enquestaActual.getId());
            } catch (AnalisiNoExisteix e) {
                throw new IllegalStateException("No s'ha realitzat l'analisi de l'enquesta.");
            }
        }
         if (analisi == null) analisi = enquestaActual.getAnalisiEnquesta();
        return analisi.getQualitatCluster();
    }


    /**
     * Es creen les plantilles les quals l'usuariActual podrà accedir per crear enquestes
     */
    public void iniciarPlantilles() {
        ArrayList<Pregunta> preguntes = new ArrayList<>();
        preguntes.add(new PreguntaText("Com et dius",true));
        preguntes.add(new PreguntaNumeric("Quants anys tens?", true));
        plantilles.add(new Plantilla(0,preguntes,"Predeterminat"));
        preguntes.clear();
        preguntes.add(new PreguntaText("On vius?",true));
        preguntes.add(new PreguntaNumeric("Dona'm el num de la teva targeta de credit", true));
       plantilles.add(new Plantilla(1,preguntes,"EnquestaEstafa"));
    }

    public ArrayList<Plantilla> getPlantilles() {
        return plantilles;
    }

    public Plantilla getPlantilla(int idPlantilla) {
        for (Plantilla plantilla : plantilles) {
            if (plantilla.getIdPlantilla() == idPlantilla) {
                return plantilla;
            }
        }
        return null; // Retorna null si no es troba cap plantilla amb l'ID especificat -> canviar-ho a excepcio
    }

}
