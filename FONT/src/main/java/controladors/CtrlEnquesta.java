package controladors;

import Excepcions.*;
import domini.*;
import dto.RespostaDTO;
import persistencia.CtrlPersistencia;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
     * Estratègia de clustering utilitzada per l'anàlisi d'enquestes.
     */
    private IntClustering clusteringStrategy;

    /**
     * Instància de l'enquesta que s’està gestionant en aquest moment.
     */
    private Enquesta enquestaActual;

    /**
     * Llistat de plantilles d'enquestes disponibles.
     */
    private ArrayList<Plantilla> plantilles;

    private static String basePath;
    /**
     * Constructora per defecte de CtrlEnquesta. S'encarrega d'inicialitzar els atributs.
     */
    private CtrlEnquesta() {
        this.clusteringStrategy = new StrategyKmeans(); // Assigna l'estratègia de clustering per defecte
        this.plantilles = new ArrayList<>();
    }

    /**
     * Retorna la instància única del controlador d'enquestes.
     * Si la instància no existeix, la crea mitjançant el constructor privat de la classe.
     * @param basePath el path base on està assignada la persistència.
     * @return Instància única de CtrlEnquesta.
     */
    public static CtrlEnquesta getInstance(String basePath) {
        if (singletonObject == null) {
            singletonObject = new CtrlEnquesta();
        }
        CtrlEnquesta.basePath = basePath;
        return singletonObject;
    }
    
    /**
     * Retorna l'enquesta que s'està utilitzant el sistema.
     *
     * @return l'enquesta actual.
     */
    public Enquesta getEnquestaActual() {
        return enquestaActual;
    }

    /**
     *Crear una nova enquesta amb les preguntes d'una plantilla
     *
     *
     * @param titol El titol que volem que tingui la nova instància d'enquesta
     * @param desc La descripció que volem que tingui la nova instància d'enquesta
     * @param UsuariActual L'usuari que volem asociar com a creador a la nova enquesta
     * @param preguntes Les preguntes provinents de la plantilla que volem que tingui l'enquesta
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     * @throws RolJaAssociat si el rol ja existeix.
     * @throws UsuariNoExisteix si l'usuari no existeix.
     */
    public void crearEnquestaplant(String titol, String desc, Usuari UsuariActual, ArrayList<Pregunta> preguntes) throws UsuariNoExisteix, EnquestaNoExisteix, RolJaAssociat, IOException {
        Enquesta novaenq = new Enquesta(desc, titol);
        novaenq.setPreguntes(preguntes);
        //ara hem de crear un rol que tingui la nova enquesta i l'usuari
        Rol rolcreador = new Rol(tipusRol.CREADOR, UsuariActual,novaenq );
        //afegim el rol a la enquesta creada
        novaenq.addRol(rolcreador);
        // afegim el rol a l'usuari
        UsuariActual.afegirRol(rolcreador);
        int id = CtrlPersistencia.getInstance(basePath).guardarEnquesta(novaenq);
        novaenq.setId(id);
        CtrlPersistencia.getInstance(basePath).assignarRol(UsuariActual.getUsername(), tipusRol.CREADOR, novaenq.getId());
        for(Pregunta preg: preguntes) {
            CtrlPersistencia.getInstance(basePath).guardarPregunta(novaenq.getId(), preg);
        }
        enquestaActual = novaenq;
    }
    /**
     *Crear una nova enquesta buida
     *
     *
     * @param titol El titol que volem que tingui la nova instància d'enquesta
     * @param desc La descripció que volem que tingui la nova instància d'enquesta
     * @param UsuariActual L'usuari que volem asociar com a creador a la nova enquesta
     * @throws IllegalArgumentException el titol de l'enquesta no pot ser null.
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     * @throws UsuariNoExisteix si l'usuari no existeix
     * @throws RolJaAssociat si el rol ja existeix.
     */
    public void crearEnquesta(String titol, String desc, Usuari UsuariActual) throws IllegalArgumentException, UsuariNoExisteix, EnquestaNoExisteix, RolJaAssociat, IOException {
        if(titol == null) throw new IllegalArgumentException("El titol de l'enquesta no pot ser null");
        Enquesta novaenq = new Enquesta(desc, titol);
        //ara hem de crear un rol que tingui la nova enquesta i l'usuari
        Rol rolcreador = new Rol(tipusRol.CREADOR, UsuariActual,novaenq );
        //afegim el rol a la enquesta creada
        novaenq.addRol(rolcreador);
        // afegim el rol a l'usuari
        UsuariActual.afegirRol(rolcreador);
        int id = CtrlPersistencia.getInstance(basePath).guardarEnquesta(novaenq);
        novaenq.setId(id);
        CtrlPersistencia.getInstance(basePath).assignarRol(UsuariActual.getUsername(), tipusRol.CREADOR, novaenq.getId());
        enquestaActual = novaenq;
    }


    /**
     * Elimina de la capa de persistència l'enquesta amb l'identificador especificat.
     *
     * @param us identifica l'usuari del qual volem borrar l'enquesta
     * @param idNom el nom de l'usuari
     * @throws IllegalStateException Quan la sessió o l'enquesta no està inicialitzada
     * @throws UsuariNoTePermis Si l'usuari no te permis per esborrar l'enquesta
     * @throws EnquestaNoExisteix Si l'enquesta no existeix
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     */
    public void esborrarEnquesta(Usuari us, String idNom) throws EnquestaNoExisteix,UsuariNoTePermis,IllegalStateException, IOException {
        if (us == null || enquestaActual == null) throw new IllegalStateException("Sessio o enquesta no inicialitzada.");
        Rol r = us.getRolEnquesta(idNom);
        if (r == null) throw new UsuariNoTePermis("");
        enquestaActual = r.getEnquesta();
        if(enquestaActual == null) throw new EnquestaNoExisteix(idNom);
        enquestaActual.eliminarEnquesta();
        CtrlPersistencia.getInstance(basePath).esborrarEnquesta(enquestaActual.getId());

    }

    /**
     *Respondre una enquesta. Es comprova si és possible l'acció i es gestiona
     * @param respostaDTO Resposta en formatDTO, conté també l'entrada de l'usuari
     * @param us l'usuari que respon la pregunta.
     * @throws IllegalStateException quan la sessio o l'enquesta no estan inicialitzades
     * @throws PreguntaNoExisteix quan la pregunta no existeix
     * @throws UsuariJaHaRespostPregunta si l'usuari ja ha respost la pregunta
     */
    public void respondrePregunta(RespostaDTO respostaDTO, Usuari us) throws IllegalStateException, ErrorEnFitxers, UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, NumberFormatException, FormatRespostaIncorrecte, UsuariJaHaRespostPregunta {
        if (us == null || enquestaActual == null) {
            throw new IllegalStateException("Sessio o enquesta no inicialitzada.");
        }

        Pregunta p = null;
        for (Pregunta q : enquestaActual.getPreguntes()) {
            if (q.getIdPregunta() == respostaDTO.getIdPregunta()) {
                p = q;
                break;
            }
        }

        if (p == null) {
            throw new PreguntaNoExisteix(respostaDTO.getIdPregunta());
        }

        for (Resposta<?> r : p.getRespostes()) {
            if (r.getUsuari().getUsername().equals(us.getUsername())) {
                throw new UsuariJaHaRespostPregunta(p.getQuestion());
            }
        }

        p.isRespostaValida(respostaDTO.getResposta());
        Resposta<?> respostaCreada = p.crearResposta(respostaDTO.getResposta(), us);

        //p.associarResposta(respostaCreada);
        us.associarRespostes(respostaCreada);

        try {
            CtrlPersistencia.getInstance(basePath).guardarResposta(
                    us.getUsername(),
                    p.getIdPregunta(),
                    enquestaActual.getId(),
                    respostaCreada
            );
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     *Guarda a persistència el títol de l'enquesta amb id que li passem
     *
     * @param titol El títol que volem que tingui l'enquesta
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     */
    public void setNom(String titol) throws EnquestaNoExisteix, IOException {
        enquestaActual.setNom(titol);
        CtrlPersistencia.getInstance(basePath).setNom(enquestaActual.getId(),titol);
    }
    /**
     * Actualitza la descripció de l'enquesta amb l'identificador indicat.
     *
     * @param desc Nova descripció.
     *  @throws IOException si hi ha hagut algun error amb entrada/sortida.
     *  @throws EnquestaNoExisteix si l'enquesta no existeix.
     */
    public void setDescripcio(String desc) throws EnquestaNoExisteix, IOException {
        enquestaActual.setDesc(desc);
        CtrlPersistencia.getInstance(basePath).setDescripcio(enquestaActual.getId(), desc);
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
     * Du a terme l'analisi per l'enquestaActual
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     * @throws PreguntaNoExisteix si la pregunta no existeix.
     * @throws NoHiHaRespostesSuficients si no hi ha respostes suficients per a fer l'anàlisi.
     * @throws NoTePreguntes si l'enquesta que es vol fer l'anàlisi no té cap pregunta per analitzar.
     */
    public void analitzaEnquesta() throws IOException, EnquestaNoExisteix, PreguntaNoExisteix, NoHiHaRespostesSuficients, NoTePreguntes {
        AnalisiEnquesta analisi = new AnalisiEnquesta(enquestaActual, clusteringStrategy);
        for (Pregunta p : enquestaActual.getPreguntes()) {
            ArrayList<Resposta<?>> respostesRespostes = CtrlPersistencia.getInstance(basePath).getRespostesPregunta(enquestaActual.getId(), p);
            for (Resposta<?> r : respostesRespostes) {
                p.associarResposta(r);
            }
        }
        analisi.executaAnalisiEnquestaOptim();
        enquestaActual.setAnalisiEnquesta(analisi);
        CtrlPersistencia.getInstance(basePath).guardarAnalisiEnquesta(enquestaActual.getId(), analisi);
    }

    /**
     *Du a terme l'analisi per l'enquestaActual buscant la maxima qualitat possible
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     * @throws PreguntaNoExisteix si la pregunta no existeix.
     * @throws NoHiHaRespostesSuficients si no hi ha respostes suficients per a fer l'anàlisi.
     * @throws NoTePreguntes si l'enquesta que es vol fer l'anàlisi no té cap pregunta per analitzar.
     */
    public void analitzaEnquestaMaximaQualitat () throws IOException, EnquestaNoExisteix, PreguntaNoExisteix, NoHiHaRespostesSuficients, NoTePreguntes {
        AnalisiEnquesta analisi = new AnalisiEnquesta(enquestaActual, clusteringStrategy);
        for (Pregunta p : enquestaActual.getPreguntes()) {
            ArrayList<Resposta<?>> respostesRespostes = CtrlPersistencia.getInstance(basePath).getRespostesPregunta(enquestaActual.getId(), p);
            for (Resposta<?> r : respostesRespostes) {
                p.associarResposta(r);
            }
        }
        analisi.executaAnalisiMaximaQualitat();
        enquestaActual.setAnalisiEnquesta(analisi);
        CtrlPersistencia.getInstance(basePath).guardarAnalisiEnquesta(enquestaActual.getId(), analisi);
    }

    /**
     *Du a terme l'anàlisi per l'enquestaActual i determinem el número de clusters que volem
     *
     * @param k Número de clusters que volem a l'anàlisi
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     * @throws PreguntaNoExisteix si la pregunta no existeix.
     * @throws NoHiHaRespostesSuficients si no hi ha respostes suficients per a fer l'anàlisi.
     * @throws NoTePreguntes si l'enquesta que es vol fer l'anàlisi no té cap pregunta per analitzar.
     */
    public void analitzaEnquestaEnKGrups(int k) throws IOException, EnquestaNoExisteix, PreguntaNoExisteix, NoHiHaRespostesSuficients, NoTePreguntes {
        AnalisiEnquesta analisi = new AnalisiEnquesta(enquestaActual, clusteringStrategy);
        for (Pregunta p : enquestaActual.getPreguntes()) {
            ArrayList<Resposta<?>> respostesRespostes = CtrlPersistencia.getInstance(basePath).getRespostesPregunta(enquestaActual.getId(), p);
            for (Resposta<?> r : respostesRespostes) {
                p.associarResposta(r);
            }
        }
        analisi.executaAnalisiEnquestaAmbKClusters(k);
        enquestaActual.setAnalisiEnquesta(analisi);
        CtrlPersistencia.getInstance(basePath).guardarAnalisiEnquesta(enquestaActual.getId(), analisi);
    }

    /**
     * Es comprova la qualitat del clustering aplicat a enquestaActual
     * @return double que defineix la qualitat de l'anàlisi
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     * @throws AnalisiNoExisteix si l'analisi de l'enquesta no existeix.
     * @throws IllegalStateException si no hi ha cap enquesta seleccionada.
     */
    public double qualitatCluster() throws IllegalStateException, EnquestaNoExisteix, AnalisiNoExisteix, IOException {
        AnalisiEnquesta analisi = null;
        if (enquestaActual == null) {
            throw new IllegalStateException("No s'ha seleccionat cap enquesta.");
        } else if (enquestaActual.getAnalisiEnquesta() == null) {
            try {
                analisi = CtrlPersistencia.getInstance(basePath).getAnalisiEnquesta(enquestaActual.getId());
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

        //PLANTILLA 1
        preguntes.add(new PreguntaText("Com et dius?",false));
        preguntes.add(new PreguntaNumeric("Quants anys tens?", true));
        ArrayList<String> op = new ArrayList<>();
        op.add("Vic");
        op.add("Tona");
        op.add("Berga");
        preguntes.add(new PreguntaNoOrdenadaUnica("Quin centre has assistit?",true, op));
        preguntes.add(new PreguntaText("Qui t'ha ates?", true));
        op = new ArrayList<>();
        op.add("Dolent");
        op.add("Be");
        op.add("Molt be");
        preguntes.add(new PreguntaOrdenada("Com valoraries el tracte?", true, op));
        plantilles.add(new Plantilla(0,preguntes,"Valoracio de satisfaccio", "L'enquesta consta d'un seguit de preguntes que valoren el tracte ofert."));

        //PLANTILLA 2
        preguntes = new ArrayList<>();
        preguntes.add(new PreguntaText("Quin es el teu DNI?",true));
        preguntes.add(new PreguntaText("On vius?",true));
        preguntes.add(new PreguntaNumeric("Quin es el teu numero de telefon?", true));
        preguntes.add(new PreguntaNumeric("Quin es el num de la teva targeta de credit?", true));
       plantilles.add(new Plantilla(1,preguntes,"Introduccio de dades personals", "Enquesta on es demanen dades per sonals per poder fer tramits"));

    }

    /**
     * Retorna el llistat de plantilles disponibles.
     *
     * @return Llistat de plantilles.
     */
    public ArrayList<Plantilla> getPlantilles() {
        if(plantilles.isEmpty()){
            plantilles  = CtrlPersistencia.getInstance(basePath).getPlantilles();
        }
        return plantilles;
    }

    /**
     * Retorna la plantilla amb l'identificador especificat.
     *
     * @param idPlantilla Identificador de la plantilla.
     * @return Plantilla amb l'identificador especificat, o null si no existeix.
     */
    public Plantilla getPlantilla(int idPlantilla) {
        for (Plantilla plantilla : plantilles) {
            if (plantilla.getIdPlantilla() == idPlantilla) {
                return plantilla;
            }
        }
        return null; // Retorna null si no es troba cap plantilla amb l'ID especificat -> canviar-ho a excepcio
    }

    /**
     * Es crea un fitxer amb la informació de l'enquesta per exportar
     *
     * @param idNom Nom de l'enquesta que exportem
     * @param path path del lloc on es crea el fitxer
     * @param nomFitxer nom del fitxer
     * @param us usuari que exporta el fitxer
     * @throws IllegalStateException no hi ha cap enquesta o usuari seleccionat
     * @throws UsuariNoTePermis usuari no te permis per exportar enquesta
     *
     */
    public void exportarEnquesta(String idNom,String path, String nomFitxer, Usuari us) throws IllegalStateException, ErrorEnFitxers, UsuariNoTePermis {
        if (enquestaActual == null) throw new IllegalStateException("No hi ha cap enquesta seleccionada per exportar.");
        if (us == null) throw new IllegalStateException("No hi ha cap usuari amb sessio iniciada.");
        Rol r = us.getRolEnquesta(idNom);
        if (r == null) throw new UsuariNoTePermis("");
        enquestaActual = r.getEnquesta();
        String info = enquestaActual.getInfoExportar();
        try {
            System.out.println(path);
            CtrlPersistencia.getInstance(basePath).exportar(path, nomFitxer, info);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }


    /**
     * Es retorna els usuaris que formen part de cada cluster de enquestaActual
     * @throws ErrorEnFitxers si s'ha produit un error amb els fitxers de persistència.
     * @throws EnquestaNoExisteix si l'enquesta no existeix
     * @throws AnalisiNoExisteix si l'analisi no existeix
     * @throws IllegalStateException si no s'ha seleccionat cap enquesta o no s'ha realitzat l'anàlisi de l'enquesta.
     * @return Llistat dels usuaris per cluster
     */
    public List<List<String>> obtenirMembresXCluster() throws EnquestaNoExisteix, AnalisiNoExisteix, ErrorEnFitxers, IllegalStateException {
        AnalisiEnquesta analisi = null;
        if (enquestaActual == null) {
            throw new IllegalStateException("No s'ha seleccionat cap enquesta.");
        } else if (enquestaActual.getAnalisiEnquesta() == null) {
            try {
                analisi = CtrlPersistencia.getInstance(basePath).getAnalisiEnquesta(enquestaActual.getId());
            } catch (AnalisiNoExisteix e) {
                throw new IllegalStateException("No s'ha realitzat l'analisi de l'enquesta.");
            } catch (IOException io) {
                throw  new ErrorEnFitxers(io.getMessage());
            }
        }
        if (analisi == null) analisi = enquestaActual.getAnalisiEnquesta();

        return analisi.getMembresPerCluster();
    }

    /**
     * Retorna els centroid de cada cluster de l'anàlisi de enquestaActual
     *
     * @throws IllegalStateException si no s'ha seleccionat cap enquesta o no s'ha realitzat l'anàlisi de l'enquesta.
     * @throws ErrorEnFitxers si s'ha produit algun error amb els fitxers de persistència.
     * @return Centroid de cada cluster d'un analisi en format List.
     */
    public List<List<String>> obtenirPerfilsXCluster() throws EnquestaNoExisteix, AnalisiNoExisteix, ErrorEnFitxers {
        AnalisiEnquesta analisi = null;
        if (enquestaActual == null) {
            throw new IllegalStateException("No s'ha seleccionat cap enquesta.");
        } else if (enquestaActual.getAnalisiEnquesta() == null) {
            try {
                analisi = CtrlPersistencia.getInstance(basePath).getAnalisiEnquesta(enquestaActual.getId());
            } catch (AnalisiNoExisteix e) {
                throw new IllegalStateException("No s'ha realitzat l'analisi de l'enquesta.");
            } catch (IOException io) {
                throw  new ErrorEnFitxers(io.getMessage());
            }
        }
        if (analisi == null) analisi = enquestaActual.getAnalisiEnquesta();

        return analisi.getPerfilsPerCluster();
    }

    /**
     * Retorna el representant de cada cluster (usuari mes proper al centroid del seu cluster)
     * @throws IllegalStateException si no s'ha seleccionat cap enquesta o no s'ha realitzat l'anàlisi de l'enquesta.
     * @throws ErrorEnFitxers si s'ha produit algun error amb els fitxers de persistència.
     * @return Per cada cluster d'un anàlisi, el username de l'usuari més proper al centroid del seu cluster
     */
    public List<String> representantsXCluster() throws EnquestaNoExisteix, AnalisiNoExisteix, ErrorEnFitxers, IllegalStateException {
        AnalisiEnquesta analisi = null;
        if (enquestaActual == null) {
            throw new IllegalStateException("No s'ha seleccionat cap enquesta.");
        } else if (enquestaActual.getAnalisiEnquesta() == null) {
            try {
                analisi = CtrlPersistencia.getInstance(basePath).getAnalisiEnquesta(enquestaActual.getId());
            } catch (AnalisiNoExisteix e) {
                throw new IllegalStateException("No s'ha realitzat l'analisi de l'enquesta.");
            } catch (IOException e) {
                throw new ErrorEnFitxers(e.getMessage());
            }
        }
        if (analisi == null) analisi = enquestaActual.getAnalisiEnquesta();

        return analisi.getRepresentantsCluster();
    }

    /**
     * S'assigna com a enquestaActual una enquesta seleccionada per l'usuari
     * @param us usuari actual que te la sessio iniciada
     * @param idEnquesta id de l'enquesta que volem com a enquestaActual
     * @throws ErrorEnFitxers si s'ha produit algun error amb els fitxers de persistència.
     * @return retorna l'enquesta actual que s'ha seleccionat.
     */
    public Enquesta seleccionarEnquesta(Usuari us, int idEnquesta) throws PreguntaNoExisteix, EnquestaNoExisteix, ErrorEnFitxers{
        // Busquem entre els rols de l’usuari alguna enquesta amb aquest ID
        for (Rol r : us.getRols()) {
            if (r.getEnquesta().getId() == idEnquesta) {
                enquestaActual = r.getEnquesta();
                //carregar preguntes de les enquestes
                try {
                    enquestaActual.setPreguntes(CtrlPersistencia.getInstance(basePath).getPreguntes(idEnquesta));
                    AnalisiEnquesta ae = CtrlPersistencia.getInstance(basePath).getAnalisiEnquesta(idEnquesta);
                    enquestaActual.setAnalisiEnquesta(ae);
                    for (Cluster c : ae.getClusters()) {
                        for (Resposta<?> resposta : c.getCentroid()) {
                            if (resposta instanceof RespostaOrdenada) {
                                ArrayList<Pregunta> preguntes = enquestaActual.getPreguntes();
                                for (Pregunta po : preguntes) {
                                    if (po.getIdPregunta() == resposta.getPregunta().getIdPregunta()) {
                                        PreguntaOrdenada pregCentroid = ((RespostaOrdenada) resposta).getPreguntaOrdenada();
                                        pregCentroid.setOpcions(((PreguntaOrdenada)po).getOpcions());
                                        break;
                                    }
                                }

                            }
                        }
                    }
                } catch (IOException e) {
                    throw new ErrorEnFitxers(e.getMessage());
                } catch (AnalisiNoExisteix e) {
                    //L'enquesta no te analisi, no passa res
                }
                return enquestaActual;
            }
        }
        //no hauria de saltar mai l'excepcio
        throw new IllegalArgumentException("No existeix l'enquesta.");
    }

}
