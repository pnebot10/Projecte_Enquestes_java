package controladors;

import Excepcions.*;
import domini.*;
import dto.PreguntaDTO;
import dto.RespostaDTO;
import persistencia.CtrlPersistencia;
import dto.EnquestaDTO;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.io.IOException;
/**
 * Controlador principal de la capa de domini.
 * <p>
 * Implementa el patró Singleton i gestiona la comunicació amb els subcontroladors
 * de domini (usuari, enquesta, pregunta, resposta) i la capa de persistència.
 * </p>
 */
public class CtrlDomini {
    /**
     * Controlador encarregat de la gestió dels usuaris.
     */
    /** Constructora de CtrlPregunta per fer la prova unitaria.
     *

     @param ctrlPersistencia el controlador de persistència a utilitzar.*/
    public CtrlDomini(CtrlPersistencia ctrlPersistencia) {
        this.ctrlPersistencia = ctrlPersistencia;
    }

    private CtrlUsuari usuariController;
    /**
     * Controlador encarregat de la gestió de les enquestes.
     */
    private CtrlEnquesta enquestaController;
    /**
     * Controlador responsable de la gestió de les respostes.
     */
    private CtrlResposta respostaController;
    /**
     * Controlador responsable de la gestió de les respostes.
     */
    private CtrlPregunta preguntaController;
    /**
     * Instància única del controlador de domini (patró Singleton).
     */
    private static CtrlDomini singletonObject;
    /**
     * Instància de l'usuari que ha iniciat sessió actualment al sistema.
     */
    private Usuari usuariActual;
    /**
     * Instància de l'enquesta que s’està gestionant en aquest moment.
     */
    private Enquesta enquestaActual;
    /**
     * Instància de la pregunta que s’està creant, borrant o editant actualment dins de l’enquesta.
     */
    private Pregunta preguntaActual;
    /**
     * Instància de la plantilla que l’usuari està utilitzant o modificant actualment.
     */
    private Plantilla plantillaActual;
    /**
     * Resposta seleccionada o gestionada en el context actual.
     */
    private Resposta<?> respostaActual;

    /**
     * Instància del controlador de persistència encarregat de guardar dades.
     */
    private CtrlPersistencia ctrlPersistencia;

    /**
     * Constructora per defecte de CtrlDomini. S'encarrega d'inicialitzar els atributs.
     */
    private CtrlDomini() {
        inicialitzar();
    }

    /**
     * Retorna la instància única de CtrlDomini. Si encara no s'ha creat, la inicialitza.
     * Aquesta funció implementa el patró Singleton per garantir que només hi hagi una instància de CtrlDomini.
     * @return La instància única de CtrlDomini.
     */
    public static CtrlDomini getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlDomini();
        }
        return singletonObject;
    }

    /**
     * Inicialitza tots els controladors i la persistència necessària.
     */
    public void inicialitzar() {
        usuariController = CtrlUsuari.getInstance();
        enquestaController = CtrlEnquesta.getInstance();
        respostaController = CtrlResposta.getInstance();
        preguntaController = CtrlPregunta.getInstance();
        if (ctrlPersistencia == null) ctrlPersistencia = CtrlPersistencia.getInstance();
        Enquesta.setIdMax(ctrlPersistencia.getIdMaxEnquesta());
        // Inicialitza altres atributs si cal
    }

    //USUARI

    /**
     * Crea un nou usuari validant el seu nom d'usuari i la contrasenya.
     * Aquest mètode delega la lògica d'autenticació al controlador d'usuaris (CtrlUsuari),
     *
     * @param nomusuari El nom d'usuari que l'usuari introdueix per crear-lo.
     * @param password La contrasenya associada al nom d'usuari.
     * @throws UsuariJaExisteix Si l'usuari que es vol crear ja existeix
     * @throws IllegalArgumentException Si el paràmetre passat és buit o invàlid
     *
     */
    public void crearUsuari(String nomusuari, String password) throws UsuariJaExisteix, IllegalArgumentException, ErrorEnFitxers {
        try {
            usuariController.crearUsuari(nomusuari, password);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Retorna l'usuari que està utilitzant el sistema i té la sessió iniciada.
     *
     * @return l'usuari actual que te la sessió iniciada
     */
    public Usuari getUsuariActual() {
        return usuariActual;
    }

    /**
     * Retorna el nomusuari que està utilitzant el sistema i té la sessió iniciada.
     *
     * @return l'username de l'usuariactual que té la sessió iniciada
     */
    public String getNomusuariActual() {return usuariActual.getUsername();}
    /**
     * Retorna l'enquesta que s'està utilitzant el sistema.
     *
     * @return l'enquesta actual.
     */
    public Enquesta getEnquestaActual() {
        return enquestaActual;
    }

    /**
     * Inicia la sessió d'un usuari validant el seu nom d'usuari i contrasenya.
     * Deleguem la lògica d'autenticació al controlador d'usuaris (CtrlUsuari).
     *
     * @param nomusuari El nom d'usuari que l'usuari introdueix per iniciar la sessió.
     * @param password La contrasenya associada al nom d'usuari per validar la sessió.
     * @throws IllegalArgumentException Si el paràmetre passat és buit o invàlid
     * @throws ContrasenyaIncorrecte La contrasenya introduida no és correcte
     * @throws UsuariNoExisteix L'usuari nomusuari no existeix
     */
    public void iniciarSessio(String nomusuari, String password) throws UsuariNoExisteix, ContrasenyaIncorrecte, EnquestaNoExisteix, ErrorEnFitxers {
        // Deleguem la lògica d'autenticació al CtrlUsuari (que usa CtrlPersistencia)
        Usuari u;
        try {
            u = usuariController.iniciarSessio(nomusuari, password);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
        if (u != null) {
            usuariActual = u;
        }
    }

    /**
     * Se li assigna a un usuari un rol determinat dins d'una enquesta
     *
     *
     * @param usrol El nom d'usuari al que se li assigna el rol
     * @param rolSeleccionat El rol que tindrà usrol dins l'enquesta
     * @param enq Enquesta en la que se li assigna el rol a l'usuari usrol
     * @throws IllegalArgumentException Si el paràmetre passat és buit o invàlid
     * @throws UsuariNoExisteix L'usuari usrol no existeix
     * @throws RolJaAssociat Usrol ja té el rolSeleccionat a l'enquesta
     *
     */
    public void assignarRol (String usrol, tipusRol rolSeleccionat, EnquestaDTO enq) throws IllegalArgumentException, UsuariNoExisteix, RolJaAssociat, EnquestaNoExisteix, ErrorEnFitxers {
        //agafar l'enquesta
        if (usuariActual.getUsername().equals(usrol)) {
            throw new IllegalArgumentException("L'usuari creador de l'enquesta no es pot assignar un rol a si mateix");
        }

        ArrayList<Rol> rolsusuari = usuariActual.getRols();
        Enquesta enquestaact = null;
        for (Rol r : rolsusuari) { //no cal comprovar q sigui creador, es comprova al domini
            if (r.getEnquesta().getId() == enq.getId()) {
                enquestaact = r.getEnquesta();
                break;
            }
        }
        if (enquestaact == null) {
            throw new EnquestaNoExisteix("");
        }
        /*
        //comprovar si ja existeix el rol
        ArrayList<Rol> rolsenq = enquestaact.getRols();
        for (Rol re : rolsenq) {
            if (re.getUsuari().getUsername().equals(usrol) && (re.gettRol().equals(rolSeleccionat) || re.gettRol().equals(tipusRol.CREADOR))) {
                throw new RolJaAssociat("");
            }
        }*/

        try {
            ctrlPersistencia.assignarRol(usrol, rolSeleccionat, enquestaact.getId());
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
        /*
        Rol rolasignat = new Rol (rolSeleccionat, u, enquestaact);
        rolasignat.setUsuari(u);
        u.afegirRol(rolasignat);
        enquestaact.addRol(rolasignat);
        rolasignat.setEnquesta(enquestaact);
        */
    }

    /**
     * Es desassigna el rol de responent d'un usuari dins d'una enquesta.
     *
     *
     * @param usrol El nom d'usuari al que se li desassigna el rol.
     * @param rolSeleccionat rol que es vol desassignar a l'usuari usrol i enquesta enq.
     * @param enq Enquesta en la que se li desassigna el rol a l'usuari usrol.
     * @throws EnquestaNoExisteix L'enquesta enq no existeix.
     * @throws UsuariNoTePermis El permis que vols desassociar no existeix.
     * @throws UsuariNoExisteix quan l'usuari que es vol desassignar no existeix.
     */
    public void desassignarRol (String usrol,tipusRol rolSeleccionat, EnquestaDTO enq) throws EnquestaNoExisteix, UsuariNoTePermis, UsuariNoExisteix, ErrorEnFitxers {
        if (!ctrlPersistencia.existeixUsuari(usrol)) throw new UsuariNoExisteix(usrol);
        Enquesta enquestaact = null;
        ArrayList<Rol> rolsusuari = usuariActual.getRols();
        for (Rol r : rolsusuari) { //no cal comprovar q sigui creador, es comprova al domini
            if (r.getEnquesta().getId() == enq.getId()) {
                enquestaact = r.getEnquesta();
                break;
            }
        }
        if (enquestaact == null) {
            throw new EnquestaNoExisteix("");
        }

        try {
            ctrlPersistencia.desassignarRol(usrol, enq.getId(), rolSeleccionat);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }


        /*ArrayList<Rol> rolsusuari = usuariActual.getRols();
        Enquesta enquestaact = null;
        for (Rol r : rolsusuari) { //no cal comprovar q sigui creador, es comprova al domini
            if (r.getEnquesta().getId() == enq.getId()) {
                enquestaact = r.getEnquesta();
                break;
            }
        }
        if (enquestaact == null) {
            throw new EnquestaNoExisteix("");
        }
        ArrayList<Rol> rolasignat = enquestaact.getRols();
        if (!ctrlPersistencia.existeixUsuari(usrol)) throw new UsuariNoExisteix(usrol);
        Usuari u = null;
        for (Rol r : rolasignat) {
            if (r.getUsuari().getUsername().equals(usrol) && r.gettRol() == rolSeleccionat) {
                u = r.getUsuari();
                u.desassociarRol(r);
                enquestaact.desassociarRol(r);
                break;
            }
        }
        if (u == null) {
            throw new UsuariNoTePermis(rolSeleccionat.toString());
        }*/

    }
    /**
     * Es tanca la sessió que estava oberta actualment
     */
    public void tancarSessio() {
        usuariActual = null;
    }
    //PLANTILLA

    /**
     * Es creen les plantilles les quals l'usuariActual podrà accedir per crear enquestes
     */
    public void iniciarPlantilles() {
        /*ArrayList<Pregunta> preguntes = new ArrayList<>();
        preguntes.add(new PreguntaText("Com et dius",true));
        preguntes.add(new PreguntaNumeric("Quants anys tens?", true));
        Plantilla plantilla = new Plantilla(0,preguntes,"Predeterminat");
        preguntes.clear();
        preguntes.add(new PreguntaText("On vius?",true));
        preguntes.add(new PreguntaNumeric("Dona'm el num de la teva targeta de credit", true));
        Plantilla plantilla2 = new Plantilla(1,preguntes,"EnquestaEstafa");*/
        //enquestaController.iniciarPlantilles();
    }

    /**
     * Es retorna les plantilles que te acces l'usuari
     * @return Llista de plantilles en format EnquestaDataTransferObject (pel driver)
     * @throws NoTeCapPlantilla L'usuari no te cap plantilla
     *
     */
    public ArrayList<EnquestaDTO> getPlantillesUsuari() throws NoTeCapPlantilla {

        ArrayList<EnquestaDTO> plant = new ArrayList<>();
        ArrayList<Plantilla> plantilles = enquestaController.getPlantilles();
        for (Plantilla p : plantilles) {
            plant.add(new EnquestaDTO(p.getIdPlantilla(),p.getNomPlantilla(), null, null));
        }
        if (plant.isEmpty()) throw new NoTeCapPlantilla();
        return plant;
    }

    //ENQUESTA

    /**
     * Se li assigna un titol a l'enquestaActual
     * @param titol Titol que li assignem a l'enquestaActual
     *
     */
    public void setTitol(String titol) throws EnquestaNoExisteix, ErrorEnFitxers {
        enquestaActual.setNom(titol);
        //persistència
        try {
            enquestaController.setNom(enquestaActual.getId(), titol);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Se li assigna una descripció a l'enquesta actual
     *
     *
     * @param descripcio Descripció que li assignem a l'enquestaActual

     */
    public void setDescripcio(String descripcio) throws EnquestaNoExisteix, ErrorEnFitxers {
        enquestaActual.setDesc(descripcio);
        try {
            enquestaController.setDescripcio(enquestaActual.getId(), descripcio);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     *Crear una nova enquesta amb les preguntes d'una plantilla
     * Deleguem al controlador d'enquesta
     *
     *
     * @param titol El titol que volem que tingui la nova instància d'enquesta
     * @param desc La descripció que volem que tingui la nova instància d'enquesta
     * @return retorna l'enquesta creada.
     * @throws PlantillaNoExistent La plantilla seleccionada no existeix
     */
    public Enquesta crearEnquestaplantilla(String titol,String desc, int seleccio) throws UsuariNoExisteix, EnquestaNoExisteix, RolJaAssociat, PlantillaNoExistent, ErrorEnFitxers {
        plantillaActual = enquestaController.getPlantilla(seleccio);
        if (plantillaActual == null) throw new PlantillaNoExistent(seleccio);
        try {
            enquestaActual = enquestaController.crearEnquestaplant(titol, desc, usuariActual, plantillaActual.getPreguntes());
        }  catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
        return enquestaActual;
    }

    /**
     *Crear una nova enquesta amb les preguntes d'una plantilla
     * Deleguem al controlador d'enquesta
     *
     *
     * @param titol El titol que volem que tingui la nova instància d'enquesta
     * @param desc La descripció que volem que tingui la nova instància d'enquesta
     * @return retorna l'enquesta creada.
     * @throws IllegalArgumentException Si el titol de l'enquesta és null o invàlid
     */
    public Enquesta crearEnquestaBuida(String titol, String desc) throws IllegalArgumentException, UsuariNoExisteix, EnquestaNoExisteix, RolJaAssociat, ErrorEnFitxers {
        try {
            enquestaActual = enquestaController.crearEnquesta(titol, desc, usuariActual);
        }  catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
        return enquestaActual;
    }

    /**
     * Esborra l'enquesta actual si l'usuari actual és el creador de l'enquesta.
     * Aquest mètode comprova la propietat de l'enquesta abans de procedir a l'esborrat.
     * Si l'usuari no és el creador, es llença una excepció.
     * @param idNom Nom de l'enquesta que volem esborrar
     * @throws EnquestaNoExisteix Si l'enquesta no existeix.
     */
    public void esborrarEnquesta(String idNom) throws EnquestaNoExisteix, UsuariNoTePermis, IllegalStateException, ErrorEnFitxers {
        //comprovar si l'usuari actual es el creador de l'enquesta
        if (usuariActual == null || enquestaActual == null) throw new IllegalStateException("Sessio o enquesta no inicialitzada.");
        Rol r = usuariActual.getRolEnquesta(idNom);
        if (r == null) throw new UsuariNoTePermis("");
        enquestaActual = r.getEnquesta();
        if(enquestaActual == null) throw new EnquestaNoExisteix(idNom);
        enquestaActual.eliminarEnquesta();
        try {
            enquestaController.esborrarEnquesta(enquestaActual.getId());
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
        enquestaActual = null; //hem esborrat l'enquesta actual
    }

    /**
     *Respondre una enquesta. Es comprova si és possible l'acció i es gestiona
     * @param respostaDTO Resposta en formatDTO, conté també l'entrada de l'usuari
     *
     */
    public void respondrePregunta(RespostaDTO respostaDTO) throws IllegalStateException, ErrorEnFitxers, UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, NumberFormatException, FormatRespostaIncorrecte, UsuariJaHaRespostPregunta {
        if (usuariActual == null || enquestaActual == null) {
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
            if (r.getUsuari().getUsername().equals(usuariActual.getUsername())) {
                throw new UsuariJaHaRespostPregunta(p.getQuestion());
            }
        }

        p.isRespostaValida(respostaDTO.getResposta());
        Resposta<?> respostaCreada = p.crearResposta(respostaDTO.getResposta(), usuariActual);

        //p.associarResposta(respostaCreada);
        usuariActual.associarRespostes(respostaCreada);


        try {
            ctrlPersistencia.guardarResposta(
                    usuariActual.getUsername(),
                    p.getIdPregunta(),
                    enquestaActual.getId(),
                    respostaCreada
            );
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }

    }

    /**
     * Funcio que retorna les enquestes de l'usuariActual amb un determinat rol
     *
     *
     * @param trol tipusRol que volem que tingui l'usuari a les enquestes que retornem
     * @return Llistat (ArrayList) de les enquestes de l'usuari actual amb el trol, en format de DTO.
     */
    public ArrayList<EnquestaDTO> getEnquestesPerRol(tipusRol trol) {
        ArrayList<Rol> rols = usuariActual.getRols();
        ArrayList<EnquestaDTO> result = new ArrayList<>();
        for (Rol r : rols){
            if(r.gettRol() == tipusRol.CREADOR || r.gettRol() == trol){
                ArrayList<Pregunta> paux = r.getEnquesta().getPreguntes();
                ArrayList<PreguntaDTO> pdto = PreguntaDTOConverter(paux);
                EnquestaDTO e = new EnquestaDTO(
                        r.getEnquesta().getId(),
                        r.getEnquesta().getNom(),
                        r.getEnquesta().getDesc(),
                        pdto
                );
                result.add(e);
            }
        }
        return result;
    }

    /**
     * Es crea una enquesta a partir d'una enquesta introduida per un fitxer
     *
     * @param infoEnquesta Contingut del fitxer en format string
     * @throws NoExisteixTipusPregunta Si el tipus de pregunta no existeix.
     * @throws IllegalArgumentException Si hi ha paràmetres invàlids.
     * @throws PreguntaIncompleta Si falta informació de la pregunta.
     * @throws PreguntaJaExisteix Si la pregunta ja existeix.
     */
    public Enquesta importarEnquesta(String infoEnquesta) throws NoExisteixTipusPregunta, ErrorEnFitxers, IllegalArgumentException, PreguntaIncompleta, PreguntaJaExisteix, UsuariNoExisteix, EnquestaNoExisteix, RolJaAssociat {
        String[] parts = infoEnquesta.split("/_/");
        if(parts.length >= 2) {
            crearEnquestaBuida(parts[0], parts[1]);//part0 = titol part1 = descripcio
            int i = 2;
            while(i < parts.length) {
                String tipuspregunta = parts[i];
                if(!tipuspregunta.isEmpty()) { //comprovar que la resposta no sigui buida

                    switch (tipuspregunta) {
                        case "PreguntaText":
                            //Espera: pregunta/_/obligatori/_/
                            if (i + 2 >= parts.length) {
                                throw new PreguntaIncompleta(tipuspregunta);
                            }
                            String preg = parts[i + 1];
                            boolean oblig = parts[i + 2].equals("true");
                            crearPreguntaText(preg, oblig);
                            i += 3;
                            break;
                        case "PreguntaNumeric":
                            //Espera: pregunta/_/obligatori/_/
                            if (i + 2 >= parts.length) {
                                throw new PreguntaIncompleta(tipuspregunta);
                            }
                            String pregN = parts[i + 1];
                            boolean obligN = parts[i + 2].equals("true");
                            crearPreguntaNumeric(pregN, obligN);
                            i += 3;
                            break;
                        case "PreguntaOrdenada":
                            //Espera: pregunta/_/obligatori/_/numOp/_/op1/_/op2
                            if (i + 3 >= parts.length) {
                                throw new PreguntaIncompleta(tipuspregunta);
                            }
                            String pO = parts[i + 1];
                            boolean obligO = (parts[i + 2]).equals("true");
                            Integer numOp = Integer.parseInt(parts[i + 3]);
                            ArrayList<String> opcions = new ArrayList<>();
                            if (numOp <= 0) {
                                throw new IllegalArgumentException("Numop no pot ser menor que 1");
                            }
                            for (int j = 0; j < numOp; j++) {
                                if (i + 4 + j >= parts.length) {
                                    throw new PreguntaIncompleta(tipuspregunta);
                                }
                                opcions.add(parts[i + 4 + j]);
                            }
                            crearPreguntaOrdenada(pO, obligO, opcions);
                            i = i + 4 + numOp;
                            break;

                        case "PreguntaNoOrdenadaMultiple":
                            //Espera: pregunta/_/obligatori/_/numOp/_/op1/_/op2
                            if (i + 3 >= parts.length) {
                                throw new PreguntaIncompleta(tipuspregunta);
                            }
                            String pNoM = parts[i + 1];
                            boolean obligNoM = (parts[i + 2]).equals("true");
                            Integer numOpNoM = Integer.parseInt(parts[i + 3]);
                            ArrayList<String> opcionsNoM = new ArrayList<>();
                            for (int j = 0; j < numOpNoM; j++) {
                                if (i + 4 + j >= parts.length) {
                                    throw new PreguntaIncompleta(tipuspregunta);
                                }
                                opcionsNoM.add(parts[i + 4 + j]);
                            }
                            crearPreguntaNoOrdenadaMultiple(pNoM, obligNoM, opcionsNoM);
                            i = i + 4 + numOpNoM;
                            break;
                        case "PreguntaNoOrdenadaUnica":
                            //Espera: pregunta/_/obligatori/_/numOp/_/op1/_/op2
                            if (i + 3 >= parts.length) {
                                throw new PreguntaIncompleta(tipuspregunta);
                            }
                            String pNoU = parts[i + 1];
                            boolean obligNoU = (parts[i + 2]).equals("true");
                            Integer numOpNoU = Integer.parseInt(parts[i + 3]);
                            ArrayList<String> opcionsNoU = new ArrayList<>();
                            for (int j = 0; j < numOpNoU; j++) {
                                if (i + 4 + j >= parts.length) {
                                    throw new PreguntaIncompleta(tipuspregunta);
                                }
                                opcionsNoU.add(parts[i + 4 + j]);
                            }
                            crearPreguntaNoOrdenadaUnica(pNoU, obligNoU, opcionsNoU);
                            i = i + 4 + numOpNoU;
                            break;
                        default:
                            throw new NoExisteixTipusPregunta(tipuspregunta);
                    }

                }else{
                    throw new IllegalArgumentException("Per importar correctament ha de assignar un tipus de pregunta valid");
                }
            }

        }
        return enquestaActual;
    }
    /**
     * Es crea un fitxer amb la informació de l'enquesta
     *
     * @param idNom Nom de l'enquesta que exportem
     *
     */
    public void exportarEnquesta(String idNom,String path, String nomFitxer) throws IllegalStateException, ErrorEnFitxers, UsuariNoTePermis {
        if (enquestaActual == null) throw new IllegalStateException("No hi ha cap enquesta seleccionada per exportar.");
        if (usuariActual == null) throw new IllegalStateException("No hi ha cap usuari amb sessio iniciada.");
        Rol r = usuariActual.getRolEnquesta(idNom);
        if (r == null) throw new UsuariNoTePermis("");
        enquestaActual = r.getEnquesta();

        String info = enquestaActual.getInfoExportar();
        try {
            System.out.println(path);
            ctrlPersistencia.exportar(path, nomFitxer, info);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }

    }

    //PREGUNTA
    /**
     * Crea una nova pregunta de tipus "Ordenada" i la guarda en el sistema.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @param op Llistat de les opcions de resposta per a la pregunta.
     * @return Retorna la nova instància de pregunta ordenada
     * @throws  IllegalArgumentException Si algun paràmetre és invàlid.
     * @throws  PreguntaJaExisteix Si la pregunta ja existeix.
     */
    public PreguntaOrdenada crearPreguntaOrdenada(String pregunta,  boolean esObligatoria, ArrayList<String> op) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, ErrorEnFitxers {
        PreguntaOrdenada p;
        try {
             p = preguntaController.crearPreguntaOrdenada(pregunta, esObligatoria, enquestaActual, op);
         } catch (IOException e) {
             throw new ErrorEnFitxers(e.getMessage());
         }
        return p;
    }

    /**
     * Crea una nova pregunta de tipus "NoOrdenadaUnica" i la guarda en el sistema.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @param op Llistat de les opcions de resposta per a la pregunta.
     * @return Nova instància de pregunta no ordenada unica
     * @throws IllegalArgumentException Si algun paràmetre és invàlid
     * @throws PreguntaJaExisteix Si la pregunta ja existeix
     */
    public PreguntaNoOrdenadaUnica crearPreguntaNoOrdenadaUnica(String pregunta,  boolean esObligatoria, ArrayList<String> op) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, ErrorEnFitxers {
        try {
            return preguntaController.crearPreguntaNoOrdenadaUnica(pregunta, esObligatoria, enquestaActual, op);
        }    catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Crea una nova pregunta de tipus "NoOrdenadaMultiple" i la guarda en el sistema.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @param op Llistat de les opcions de resposta per a la pregunta.
     * @return Nova instància de pregunta no ordenada múltiple
     * @throws IllegalArgumentException Si algun paràmetre és invàlid
     * @throws PreguntaJaExisteix Si la pregunta ja existeix
     *
     */
    public PreguntaNoOrdenadaMultiple crearPreguntaNoOrdenadaMultiple(String pregunta,  boolean esObligatoria, ArrayList<String> op) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, ErrorEnFitxers {
       try {
            return preguntaController.crearPreguntaNoOrdenadaMultiple(pregunta, esObligatoria, enquestaActual, op);
       } catch (IOException e){
           throw new ErrorEnFitxers(e.getMessage());
       }
    }

    /**
     * Crea una nova pregunta de tipus "Numeric" i la guarda en el sistema.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @throws IllegalArgumentException Si algun paràmetre és invàlid
     * @throws PreguntaJaExisteix Si la pregunta ja existeix
     */
    public PreguntaNumeric crearPreguntaNumeric(String pregunta,  boolean esObligatoria) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, ErrorEnFitxers {
        try {
            return preguntaController.crearPreguntaNumeric(pregunta, esObligatoria, enquestaActual);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Crea una nova pregunta de tipus "Text" i la guarda en el sistema.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @throws IllegalArgumentException Si algun paràmetre és invàlid
     * @throws PreguntaJaExisteix Si la pregunta ja existeix
     */
    public PreguntaText crearPreguntaText(String pregunta,  boolean esObligatoria) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, ErrorEnFitxers {
        try {
            return preguntaController.crearPreguntaText(pregunta, esObligatoria, enquestaActual);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * S'esborra una pregunta d'una enquesta
     *
     * @param question Enunciat de la pregunta que volem esborrar
     * @param id_question Id de la pregunta que volem esborrar
     * @throws IllegalArgumentException Si algun paràmetre és invàlid
     * @throws PreguntaNoExisteix Si la pregunta ja existeix
     */
    public void esborrarPregunta(String question, int id_question) throws ErrorEnFitxers, EnquestaNoExisteix, PreguntaNoExisteix, IllegalArgumentException {
        //hem d'esborrar directament des de peristencia
        preguntaActual = enquestaActual.getPregunta(question, id_question);
        try {
            preguntaController.esborrarPregunta(preguntaActual, enquestaActual);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }


    /**
     * Fem que una pregunta sigui la preguntaActual
     *
     * @param idPregunta id de la pregunta que volem seleccionar
     * @throws IllegalArgumentException Si algun paràmetre és invàlid
     */
    public void seleccionarPregunta(int idPregunta) throws IllegalArgumentException {
        if (enquestaActual == null) {
            throw new IllegalStateException("No hi ha cap enquesta seleccionada.");
        }

        for (Pregunta p : enquestaActual.getPreguntes()) {
            if (p.getIdPregunta() == idPregunta) {
                preguntaActual = p;
                return;
            }
        }

        throw new IllegalArgumentException("No s'ha trobat cap pregunta amb ID " + idPregunta);
    }
    /**
     * Converteix una llista d'objectes Pregunta en una llista d'objectes PreguntaDTO.
     * Analitza cada pregunta per obtenir el tipus i les opcions (si escau),
     * i construeix l'objecte PreguntaDTO associat amb la informació corresponent.
     *
     * @param preguntas Llista de preguntes (objectes de domini) que es vol convertir.
     * @return Una ArrayList amb cada pregunta convertida a format PreguntaDTO.
     */
    public ArrayList<PreguntaDTO> PreguntaDTOConverter (ArrayList<Pregunta> preguntas) {
        ArrayList<PreguntaDTO> preguntaDTO = new ArrayList<>();
        for (Pregunta p : preguntas) {
            String tipus = p.getClass().getSimpleName().replace("Pregunta", "").toUpperCase();
            List<String> opcions = null;
            if (p instanceof PreguntaNoOrdenada) {
                opcions = ((PreguntaNoOrdenada) p).getOpcions().stream().toList();
            } else if (p instanceof PreguntaOrdenada) {
                opcions = ((PreguntaOrdenada) p).getOpcions();
            }

            PreguntaDTO pdto = new PreguntaDTO (
                    p.getIdPregunta(),
                    p.getQuestion(),
                    p.getObligatori(),
                    tipus,
                    opcions

            );
            preguntaDTO.add(pdto);
        }
        return preguntaDTO;
    }


    //RESPOSTA
    /**
     * Esborrem la respostaActual
     *
     * @throws IllegalArgumentException per indicar que no es pot esborrar la resposta d'una pregunta obligatòria.
     */
    public void eliminarRespostaActual() throws UsuariNoExisteix, EnquestaNoExisteix, UsuariNoHaRespost, PreguntaNoExisteix, ErrorEnFitxers, IllegalArgumentException {
        String username = usuariActual.getUsername();
        int idPregunta = preguntaActual.getIdPregunta();
        int idEnquesta = enquestaActual.getId();
        if(respostaController.existeixResposta(username, idPregunta, idEnquesta)) {
            if(preguntaActual.getObligatori()) {
                throw new IllegalArgumentException("No es pot esborrar la resposta d'una pregunta obligatoria");
            }
            else{
                try {
                    respostaController.esborrarResposta(username, idPregunta, idEnquesta);
                } catch (IOException e) {
                    throw new ErrorEnFitxers(e.getMessage());
                }
            }
        } else {
            throw new IllegalArgumentException("No existeix cap resposta per a aquesta pregunta i usuari");
        }
    }
    /**
     * Modifiquem una resposta existent
     *
     * @param resposta la nova resposta del usuari

     */
    public void modificarResposta(String resposta) throws UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, UsuariJaHaRespostPregunta, ErrorEnFitxers,  NumberFormatException, FormatRespostaIncorrecte {
/*
        if(respostaController.existeixResposta(usuariActual.getUsername(), respostaDTO.getIdPregunta(), enquestaActual.getId())) {

            Resposta<?> respostaExistent = respostaController.getResposta(usuariActual.getUsername(), respostaDTO.getIdPregunta(), enquestaActual.getId());
            usuariActual.desassociarResposta(respostaExistent);
            preguntaActual.desassociarResposta(respostaExistent);
        }

        preguntaActual.isRespostaValida(respostaDTO.getResposta());
        Resposta<?> respostaModificada = preguntaActual.crearResposta(respostaDTO.getResposta(), usuariActual);
        preguntaActual.associarResposta(respostaModificada);
        usuariActual.associarRespostes(respostaModificada);
*/
        preguntaActual.isRespostaValida(resposta);
        Resposta<?> respostaModificada = preguntaActual.crearResposta(resposta, usuariActual);

       try {
           try {
               ctrlPersistencia.eliminarResposta(usuariActual.getUsername(), preguntaActual.getIdPregunta(), enquestaActual.getId());
           } catch (UsuariNoHaRespost e) {
               //
           }
           ctrlPersistencia.guardarResposta(usuariActual.getUsername(), preguntaActual.getIdPregunta(), enquestaActual.getId(), respostaModificada);
        } catch (IOException e) {
           throw new ErrorEnFitxers(e.getMessage());
       }

    }

    /**
     * Importem les respostes a partir d'un fitxer
     *
     * @param infoRespostes Contingut del fitxer del que generem la resposta en format string
     * @throws FormatRespostaIncorrecte si el format de la resposta es incorrecte
     * @throws NumberFormatException Si el format d'un idPregunta no és un nombre enter.
     * @throws PreguntaNoExisteix Si alguna pregunta no existeix a l'enquesta que es vol importar.
     *
     */
    public void importarRespostes(String infoRespostes) throws  UsuariNoExisteix, EnquestaNoExisteix, UsuariJaHaRespostPregunta, ErrorEnFitxers, FormatRespostaIncorrecte, NumberFormatException, PreguntaNoExisteix {

        //FORMAT: idPregunta1/_/resposta1/_/idPregunta2/_/resposta2/_/idPregunta3/_/resposta3...

        String[] parts = infoRespostes.split("/_/");

        if(parts.length < 2){
            throw new FormatRespostaIncorrecte("Insuficients dades per importar respostes.");
        }

        int idEnquesta = enquestaActual.getId();
        String nomUsuari = usuariActual.getUsername();

        int idPregunta;
        ArrayList<Pregunta> preguntesEnquesta = enquestaActual.getPreguntes();
        ArrayList<Pregunta> preguntesRespostes = new  ArrayList<>();

        //COMPROVEM PRIMER SI LA IMPORTACIÓ ES CORRECTA
        for(int i = 0; i < parts.length; i += 2){

            idPregunta = Integer.parseInt(parts[i]);
            if(!preguntaController.existeixPregunta(idPregunta, idEnquesta)){
                throw new FormatRespostaIncorrecte ("La pregunta amb ID " + idPregunta + " no existeix a l'enquesta amb ID " + idEnquesta + ".");
            }
            Pregunta p = preguntesEnquesta.get(idPregunta);
            if(p instanceof PreguntaOrdenada){
                ArrayList<String> opt = ((PreguntaOrdenada) p).getOpcions();
                int answ = opt.indexOf(parts[i+1]);
                parts[i+1] = String.valueOf(answ+1);

            }
            if(p.isRespostaValida(parts[i+1])){
                preguntesRespostes.add(p);
            }

        }
        for(int i = 0; i < preguntesEnquesta.size(); i++){
            Pregunta p1 = preguntesEnquesta.get(i);
            if(p1.getObligatori()){
                if(!preguntesRespostes.contains(p1)){
                    throw new FormatRespostaIncorrecte("Pregunta: "+p1.getQuestion()+" es obligatoria i no s'ha contestat.");
                }
            }

        }
        //CREA LES RESPOSTES SI EL FORMAT ES CORRECTE

        for(int i = 0; i < parts.length; i += 2) {
            Pregunta p = preguntesRespostes.get(i / 2);
            Resposta<?> respostaCreada = p.crearResposta(parts[i + 1], usuariActual);

            usuariActual.associarRespostes(respostaCreada);

            try {
                try {
                    ctrlPersistencia.eliminarResposta(nomUsuari, p.getIdPregunta(), idEnquesta);
                } catch (UsuariNoHaRespost e) {
                    //
                }
                ctrlPersistencia.guardarResposta(
                        usuariActual.getUsername(),
                        p.getIdPregunta(),
                        enquestaActual.getId(),
                        respostaCreada
                );
            } catch (IOException e) {
                throw new ErrorEnFitxers(e.getMessage());
            }
        }



    }

    /**
     * Exporta les respostes a un fitxer, amb el format idPregunta/_/resposta/_/...
     * Només exporta les respostes de l'usuari actual per l'enquesta seleccionada.
     *
     * @param path Ruta on es vol guardar el fitxer.
     * @param nomFitxer Nom del fitxer de sortida.
     * @throws IOException Si no hi ha respostes a exportar o hi ha un error d'escriptura.
     */
    public void exportarRespostes(String path, String nomFitxer) throws ErrorEnFitxers {
        //FORMAT: idPregunta1/_/resposta1/_/idPregunta2/_/resposta2...

        String info = "";
        ArrayList<Pregunta> preguntes = enquestaActual.getPreguntes();

        for(Pregunta p: preguntes){
            Resposta<?> r;
            if(respostaController.existeixResposta(usuariActual.getUsername(), p.getIdPregunta(), enquestaActual.getId())) {
                try {
                    r = respostaController.getResposta(usuariActual.getUsername(), p.getIdPregunta(), enquestaActual.getId());
                } catch (Exception e) {
                    throw new ErrorEnFitxers(e.getMessage());
                }

                r.setUsuari(usuariActual);
                info += p.getIdPregunta() + "/_/" + r.answerToString() + "/_/";
            }
        }
            if(info.isEmpty()){
                throw new ErrorEnFitxers("L'usuari no te respostes a l'enquesta seleccionada.");
            }
            info = info.substring(0, info.length() - 3); //ELIMINEM L'ULTIM /_/

        try {
            ctrlPersistencia.exportar(path, nomFitxer, info);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
        System.out.println("Respostes exportades correctament a " + path + "/" + nomFitxer);
    }


    //ANALISI D'ENQUESTA

    /**
     * Es realitza l'anàlisi de l'enquestaActual
     *
     */
    public void analitzaEnquesta() throws ErrorEnFitxers, EnquestaNoExisteix, PreguntaNoExisteix, NoHiHaRespostesSuficients, NoTePreguntes {
        try {
            enquestaController.analitzaEnquesta(enquestaActual);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Es du a terme l'anàlisi de l'enquestaActual per obtenir la màxima qualitat possible
     */
    public void analitzaEnquestaMaximaQualitat () throws ErrorEnFitxers, EnquestaNoExisteix, PreguntaNoExisteix, NoHiHaRespostesSuficients, NoTePreguntes {
        try {
            enquestaController.analitzaEnquestaMaximaQualitat(enquestaActual);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Es du a terme l'anàlisi de l'enquestaActual donat un número de clusters
     *
     * @param k número de clusters que volguem que tregui l'ànalisi
     */
    public void analitzaEnquestaAmbKClusters(int k) throws ErrorEnFitxers, EnquestaNoExisteix, PreguntaNoExisteix, NoHiHaRespostesSuficients, NoTePreguntes {
        try {
            enquestaController.analitzaEnquestaEnKGrups(enquestaActual, k);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Es comprova la qualitat del clustering aplicat a enquestaActual
     * @return double que defineix la qualitat de l'anàlisi
     */
    public double qualitatClustering() throws IllegalStateException, EnquestaNoExisteix, AnalisiNoExisteix, ErrorEnFitxers {
        try {
            return enquestaController.qualitatCluster(enquestaActual);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }
    /**
     * Es retorna els usuaris que formen part de cada cluster de enquestaActual
     *
     * @throws IllegalStateException si no s'ha seleccionat cap enquesta o no s'ha realitzat l'anàlisi de l'enquesta.
     * @return Llistat dels usuaris per cluster
     */
    public List<List<String>> obtenirMembresXCluster() throws EnquestaNoExisteix, AnalisiNoExisteix, ErrorEnFitxers {
        AnalisiEnquesta analisi = null;
        if (enquestaActual == null) {
            throw new IllegalStateException("No s'ha seleccionat cap enquesta.");
        } else if (enquestaActual.getAnalisiEnquesta() == null) {
            try {
                analisi = ctrlPersistencia.getAnalisiEnquesta(enquestaActual.getId());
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
     *
     * @return Centroid de cada cluster d'un analisi en format List
     */
    public List<List<String>> obtenirPerfilsXCluster() throws EnquestaNoExisteix, AnalisiNoExisteix, ErrorEnFitxers {
        AnalisiEnquesta analisi = null;
        if (enquestaActual == null) {
            throw new IllegalStateException("No s'ha seleccionat cap enquesta.");
        } else if (enquestaActual.getAnalisiEnquesta() == null) {
            try {
                analisi = ctrlPersistencia.getAnalisiEnquesta(enquestaActual.getId());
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
     *
     * @return Per cada cluster d'un anàlisi, el username de l'usuari més proper al centroid del seu cluster
     */
    public List<String> representantsXCluster() throws EnquestaNoExisteix, AnalisiNoExisteix, ErrorEnFitxers {
        AnalisiEnquesta analisi = null;
        if (enquestaActual == null) {
            throw new IllegalStateException("No s'ha seleccionat cap enquesta.");
        } else if (enquestaActual.getAnalisiEnquesta() == null) {
            try {
                analisi = ctrlPersistencia.getAnalisiEnquesta(enquestaActual.getId());
            } catch (AnalisiNoExisteix e) {
                throw new IllegalStateException("No s'ha realitzat l'analisi de l'enquesta.");
            } catch (IOException e) {
                throw new ErrorEnFitxers(e.getMessage());
            }
        }
        if (analisi == null) analisi = enquestaActual.getAnalisiEnquesta();

        return analisi.getRepresentantsCluster();
    }

    public void setKMeansDistanciaEuclidea() {
        enquestaController.setKMeansDistanciaEuclidea();
    }

    public void setKMeansDistanciaManhattan() {
        enquestaController.setKMeansDistanciaManhattan();
    }


    /**
     * S'assigna com a enquestaActual una enquesta seleccionada per l'usuari
     *
     * @param idEnquesta id de l'enquesta que volem com a enquestaActual
     * @return retorna l'enquesta actual que s'ha seleccionat.
     */
    public Enquesta seleccionarEnquesta(int idEnquesta) throws PreguntaNoExisteix, EnquestaNoExisteix, ErrorEnFitxers {
        if (usuariActual == null) {
            throw new IllegalStateException("Cap sessio iniciada.");
        }

        // Busquem entre els rols de l’usuari alguna enquesta amb aquest ID
        for (Rol r : usuariActual.getRols()) {
            if (r.getEnquesta().getId() == idEnquesta) {
                enquestaActual = r.getEnquesta();
                //carregar preguntes de les enquestes
                try {
                    enquestaActual.setPreguntes(ctrlPersistencia.getPreguntes(idEnquesta));
                    AnalisiEnquesta ae = ctrlPersistencia.getAnalisiEnquesta(idEnquesta);
                    enquestaActual.setAnalisiEnquesta(ae);
                    for (Cluster c : ae.getClusters()) {
                        for (Resposta<?> resposta : c.getCentroid()) {
                            if (resposta instanceof RespostaOrdenada) {
                                ArrayList<Pregunta> preguntes = enquestaActual.getPreguntes();
                                PreguntaOrdenada po = (PreguntaOrdenada) preguntes.get(resposta.getPregunta().getIdPregunta());
                                PreguntaOrdenada pregCentroid = ((RespostaOrdenada) resposta).getPreguntaOrdenada();
                                pregCentroid.setOpcions(po.getOpcions());
                            }
                        }
                    }
                } catch (IOException e) {
                    throw new ErrorEnFitxers(e.getMessage());
                } catch (AnalisiNoExisteix e) {
                    //L'enquesta no te analisi, no passa res
                }
                System.out.println("HOLAA ESTOY AQUIIIIIIII TONTO");
                return enquestaActual;
            }
        }
        //no hauria de saltar mai l'excepcio
        throw new IllegalArgumentException("No existeix l'enquesta.");
    }

    /**
     * Ens dona el llistat de preguntes de l'enquestaActual
     *
     *
     * @return Llistat de les preguntes de l'enquestaActual en format DTO
     * @throws NoTePreguntes si l'enquesta no té preguntes
     */

    public List<PreguntaDTO> getPreguntesDeEnquestaActual() throws ErrorEnFitxers, UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, UsuariNoHaRespost, NoTePreguntes, IllegalStateException {
        if (enquestaActual == null) {
            throw new IllegalStateException("No hi ha cap enquesta seleccionada.");
        }

        List<PreguntaDTO> preguntesDTO = new ArrayList<>();
        System.out.println("L'enquesta actual es " + enquestaActual.getNom());
        for (Pregunta p : enquestaActual.getPreguntes()) {
            String tipus = p.getClass().getSimpleName().replace("Pregunta", "").toUpperCase();
            if (enquestaActual.getPreguntes().isEmpty()) throw new NoTePreguntes();
            List<String> opcions = null;

            //Si és una pregunta amb opcions (NoOrdenada o Ordenada)
            if (p instanceof PreguntaNoOrdenada) {
                opcions = ((PreguntaNoOrdenada) p).getOpcions().stream().toList();
            } else if (p instanceof PreguntaOrdenada) {
                opcions = ((PreguntaOrdenada) p).getOpcions();
            }

            PreguntaDTO dto = new PreguntaDTO(
                    p.getIdPregunta(),
                    p.getQuestion(),
                    p.getObligatori(),
                    tipus,
                    opcions
            );
            Resposta<?> resposta;
            if(respostaController.existeixResposta(usuariActual.getUsername(), p.getIdPregunta(), enquestaActual.getId())) {
                try {
                    resposta = respostaController.getResposta(usuariActual.getUsername(), p.getIdPregunta(), enquestaActual.getId());
                } catch (IOException e) {
                    throw new ErrorEnFitxers(e.getMessage());
                }
                 dto.setRespostaUsuari(resposta.answerToString());
            }
            preguntesDTO.add(dto);
        }

        return preguntesDTO;
    }
    public AnalisiEnquesta getAnalisiEnquestaActual() throws EnquestaNoExisteix, AnalisiNoExisteix, ErrorEnFitxers {
        try {
            return ctrlPersistencia.getAnalisiEnquesta(enquestaActual.getId());
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

}