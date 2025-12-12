package controladors;

import Excepcions.*;
import domini.*;
import dto.DTOconverter;
import dto.PreguntaDTO;
import dto.RespostaDTO;
import persistencia.CtrlPersistencia;
import dto.EnquestaDTO;


import java.util.ArrayList;
import java.util.List;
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

    /**
     * Instància única del controlador de domini (patró Singleton).
     */
    private static CtrlDomini singletonObject;

    /**
     * Instància de la plantilla que l’usuari està utilitzant o modificant actualment.
     */
    private Plantilla plantillaActual;

    /**
     * Ruta base per a la persistència de dades.
     */
    private static String BASE_PATH;

    /**
     * Constructora per defecte de CtrlDomini. S'encarrega d'inicialitzar els atributs.
     */
    private CtrlDomini() {}

    /**
     * Retorna la instància única de CtrlDomini. Si encara no s'ha creat, la inicialitza.
     * Aquesta funció implementa el patró Singleton per garantir que només hi hagi una instància de CtrlDomini.
     * @param basePath Path base de persistència.
     * @return La instància única de CtrlDomini.
     */
    public static CtrlDomini getInstance(String basePath) {
        BASE_PATH = basePath;
        if (singletonObject == null) {
            singletonObject = new CtrlDomini();
        }
        return singletonObject;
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
            CtrlUsuari.getInstance(BASE_PATH).crearUsuari(nomusuari, password);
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
        return CtrlUsuari.getInstance(BASE_PATH).getUsuariActual();
    }

    /**
     * Retorna el nomusuari que està utilitzant el sistema i té la sessió iniciada.
     *
     * @return l'username de l'usuariactual que té la sessió iniciada
     */
    public String getNomusuariActual() {
        return CtrlUsuari.getInstance(BASE_PATH).getNomusuariActual();
    }

    /**
     * Retorna l'enquesta que s'està utilitzant el sistema.
     *
     * @return l'enquesta actual.
     */
    public Enquesta getEnquestaActual() {
        return CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual();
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
    public void iniciarSessio(String nomusuari, String password) throws UsuariNoExisteix, ContrasenyaIncorrecte, ErrorEnFitxers {
        // Deleguem la lògica d'autenticació al CtrlUsuari (que usa CtrlPersistencia)
        try {
            CtrlUsuari.getInstance(BASE_PATH).iniciarSessio(nomusuari, password);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Se li assigna a un usuari un rol determinat dins d'una enquesta
     *
     * @param usrol El nom d'usuari al que se li assigna el rol
     * @param rolSeleccionat El rol que tindrà usrol dins l'enquesta
     * @param enq Enquesta en la que se li assigna el rol a l'usuari usrol
     *
     */
    public void assignarRol (String usrol, tipusRol rolSeleccionat, EnquestaDTO enq) throws IllegalArgumentException, UsuariNoExisteix, RolJaAssociat, EnquestaNoExisteix, ErrorEnFitxers {
        if(!CtrlPersistencia.getInstance(BASE_PATH).existeixRol(getNomusuariActual(), tipusRol.CREADOR, enq.getId())) throw new UsuariNoTePermis("creador");
        CtrlUsuari.getInstance(BASE_PATH).assignarRol(usrol, rolSeleccionat, enq);
    }

    /**
     * Es desassigna el rol de responent d'un usuari dins d'una enquesta.
     *
     * @param usrol El nom d'usuari al que se li desassigna el rol.
     * @param rolSeleccionat rol que es vol desassignar a l'usuari usrol i enquesta enq.
     * @param enq Enquesta en la que se li desassigna el rol a l'usuari usrol.
     */
    public void desassignarRol (String usrol,tipusRol rolSeleccionat, EnquestaDTO enq) throws EnquestaNoExisteix, UsuariNoTePermis, UsuariNoExisteix, ErrorEnFitxers {
        if(!CtrlPersistencia.getInstance(BASE_PATH).existeixRol(getNomusuariActual(), tipusRol.CREADOR, enq.getId())) throw new UsuariNoTePermis("creador");
        CtrlUsuari.getInstance(BASE_PATH).desassignarRol(usrol, rolSeleccionat, enq);
    }

    /**
     * Es tanca la sessió que estava oberta actualment
     */
    public void tancarSessio() {
        CtrlUsuari.getInstance(BASE_PATH).tancarSessio();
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
        //CtrlEnquesta.getInstance(BASE_PATH).iniciarPlantilles();
    }

    /**
     * Es retorna les plantilles que te acces l'usuari
     * @return Llista de plantilles en format EnquestaDataTransferObject (pel driver)
     * @throws NoTeCapPlantilla L'usuari no te cap plantilla
     *
     */
    public ArrayList<EnquestaDTO> getPlantillesUsuari() throws NoTeCapPlantilla {
        ArrayList<EnquestaDTO> plant = new ArrayList<>();
        ArrayList<Plantilla> plantilles = CtrlEnquesta.getInstance(BASE_PATH).getPlantilles();
        for (Plantilla p : plantilles) {
            plant.add(DTOconverter.getInstance().plantillaToDTOEnquesta(p));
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
        try {
            CtrlEnquesta.getInstance(BASE_PATH).setNom(titol);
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
        try {
            CtrlEnquesta.getInstance(BASE_PATH).setDescripcio(descripcio);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     *Crear una nova enquesta amb les preguntes d'una plantilla
     * Deleguem al controlador d'enquesta
     *
     * @param seleccio l'id de la plantilla seleccionada.
     * @return retorna l'enquesta actual.
     * @throws PlantillaNoExistent La plantilla seleccionada no existeix
     */
    public Enquesta crearEnquestaplantilla( int seleccio) throws UsuariNoExisteix, EnquestaNoExisteix, RolJaAssociat, PlantillaNoExistent, ErrorEnFitxers {
        Usuari us = getUsuariActual();
        plantillaActual = CtrlEnquesta.getInstance(BASE_PATH).getPlantilla(seleccio);
        if (plantillaActual == null) throw new PlantillaNoExistent(seleccio);
        try {
            //CtrlEnquesta.getInstance(BASE_PATH).crearEnquestaplant(titol, desc, us, plantillaActual.getPreguntes());
            CtrlEnquesta.getInstance(BASE_PATH).crearEnquestaplant(plantillaActual.getNomPlantilla(), plantillaActual.getDescripcioPlantilla(), us, plantillaActual.getPreguntes());
        }  catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
        return CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual();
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
        Usuari us = getUsuariActual();
        try {
            CtrlEnquesta.getInstance(BASE_PATH).crearEnquesta(titol, desc, us);
        }  catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
        return CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual();
    }

    /**
     * Esborra l'enquesta actual si l'usuari actual és el creador de l'enquesta.
     * Aquest mètode comprova la propietat de l'enquesta abans de procedir a l'esborrat.
     * Si l'usuari no és el creador, es llença una excepció.
     * @param idNom Nom de l'enquesta que volem esborrar
     * @throws EnquestaNoExisteix Si l'enquesta no existeix.
     */
    public void esborrarEnquesta(String idNom) throws EnquestaNoExisteix, UsuariNoTePermis, IllegalStateException, ErrorEnFitxers {
        Usuari us = getUsuariActual();
        try {
            CtrlEnquesta.getInstance(BASE_PATH).esborrarEnquesta(us, idNom);
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     *Respondre una enquesta. Es comprova si és possible l'acció i es gestiona
     * @param respostaDTO Resposta en formatDTO, conté també l'entrada de l'usuari
     *
     */
    public void respondrePregunta(RespostaDTO respostaDTO) throws IllegalStateException, ErrorEnFitxers, UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, NumberFormatException, FormatRespostaIncorrecte, UsuariJaHaRespostPregunta {
        Usuari us = getUsuariActual();
        CtrlEnquesta.getInstance(BASE_PATH).respondrePregunta(respostaDTO, us);
    }

    /**
     * Funcio que retorna les enquestes de l'usuariActual amb un determinat rol
     *
     *
     * @param trol tipusRol que volem que tingui l'usuari a les enquestes que retornem
     * @return Llistat (ArrayList) de les enquestes de l'usuari actual amb el trol, en format de DTO.
     */
    public ArrayList<EnquestaDTO> getEnquestesPerRol(tipusRol trol) {
        Usuari us = CtrlUsuari.getInstance(BASE_PATH).getUsuariActual();
        ArrayList<Rol> rols = us.getRols();
        ArrayList<EnquestaDTO> result = new ArrayList<>();
        for (Rol r : rols){
            if(r.gettRol() == tipusRol.CREADOR || r.gettRol() == trol){
                EnquestaDTO e = DTOconverter.getInstance().enquestaToDTO(r.getEnquesta());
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
     * @return l'enquesta que ha sigut importada
     */
    public Enquesta importarEnquesta(String infoEnquesta) throws NoExisteixTipusPregunta, ErrorEnFitxers, IllegalArgumentException, PreguntaIncompleta, PreguntaJaExisteix, UsuariNoExisteix, EnquestaNoExisteix, RolJaAssociat {
        String[] parts = infoEnquesta.split("/_/");
        if(parts.length >= 1) {
            String desc = "";
            if (parts.length >=2) desc = parts[1];
            crearEnquestaBuida(parts[0], desc);//part0 = titol part1 = descripcio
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
        return CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual();
    }

    /**
     * Es crea un fitxer amb la informació de l'enquesta
     *
     * @param idNom Nom de l'enquesta que exportem
     * @param path el path on es vol exportar l'enquesta
     * @param nomFitxer el nom del fitxer on es vol exportar l'enquesta
     *
     */
    public void exportarEnquesta(String idNom,String path, String nomFitxer) throws IllegalStateException, ErrorEnFitxers, UsuariNoTePermis {
        Usuari us = getUsuariActual();
        CtrlEnquesta.getInstance(BASE_PATH).exportarEnquesta(idNom,path, nomFitxer, us);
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
            p = CtrlPregunta.getInstance(BASE_PATH).crearPreguntaOrdenada(pregunta, esObligatoria, CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual(), op);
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
            return CtrlPregunta.getInstance(BASE_PATH).crearPreguntaNoOrdenadaUnica(pregunta, esObligatoria, CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual(), op);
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
            return CtrlPregunta.getInstance(BASE_PATH).crearPreguntaNoOrdenadaMultiple(pregunta, esObligatoria, CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual(), op);
        } catch (IOException e){
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Crea una nova pregunta de tipus "Numeric" i la guarda en el sistema.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @throws IllegalArgumentException Si algun paràmetre és invàlid.
     * @throws PreguntaJaExisteix Si la pregunta ja existeix.
     * @return La pregunta numerica creada.
     */
    public PreguntaNumeric crearPreguntaNumeric(String pregunta,  boolean esObligatoria) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, ErrorEnFitxers {
        try {
            return CtrlPregunta.getInstance(BASE_PATH).crearPreguntaNumeric(pregunta, esObligatoria, CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual());
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Crea una nova pregunta de tipus "Text" i la guarda en el sistema.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @throws IllegalArgumentException Si algun paràmetre és invàlid.
     * @throws PreguntaJaExisteix Si la pregunta ja existeix.
     * @return la preguna de text creada.
     */
    public PreguntaText crearPreguntaText(String pregunta,  boolean esObligatoria) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, ErrorEnFitxers {
        try {
            return CtrlPregunta.getInstance(BASE_PATH).crearPreguntaText(pregunta, esObligatoria, CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual());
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
        Enquesta e = CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual();
        try {
            CtrlPregunta.getInstance(BASE_PATH).esborrarPregunta(e, id_question);
        } catch (IOException ex) {
            throw new ErrorEnFitxers(ex.getMessage());
        }
    }


    /**
     * Fem que una pregunta sigui la preguntaActual
     *
     * @param idPregunta id de la pregunta que volem seleccionar
     * @throws IllegalArgumentException Si algun paràmetre és invàlid
     */
    public void seleccionarPregunta(int idPregunta) throws IllegalArgumentException {
        Enquesta e = CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual();
        if (e == null) {
            throw new IllegalStateException("No hi ha cap enquesta seleccionada.");
        }
        CtrlPregunta.getInstance(BASE_PATH).seleccionarPregunta(e, idPregunta);
    }

    /*
     * Converteix una llista d'objectes Pregunta en una llista d'objectes PreguntaDTO.
     * Analitza cada pregunta per obtenir el tipus i les opcions (si escau),
     * i construeix l'objecte PreguntaDTO associat amb la informació corresponent.
     *
     * @param preguntas Llista de preguntes (objectes de domini) que es vol convertir.
     * @return Una ArrayList amb cada pregunta convertida a format PreguntaDTO.

    public ArrayList<PreguntaDTO> PreguntaDTOConverter (ArrayList<Pregunta> preguntas) {
        return CtrlPregunta.getInstance(BASE_PATH).PreguntaDTOConverter(preguntas);
    }*/


    //RESPOSTA
    /**
     * Esborrem la respostaActual
     *
     * @throws IllegalArgumentException per indicar que no es pot esborrar la resposta d'una pregunta obligatòria.
     */
    public void eliminarRespostaActual() throws UsuariNoExisteix, EnquestaNoExisteix, UsuariNoHaRespost, PreguntaNoExisteix, ErrorEnFitxers, IllegalArgumentException {
        Usuari us = CtrlUsuari.getInstance(BASE_PATH).getUsuariActual();
        String username = us.getUsername();
        int idPregunta = CtrlPregunta.getInstance(BASE_PATH).getPreguntaActual().getIdPregunta();
        int idEnquesta = CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual().getId();
        if(CtrlResposta.getInstance(BASE_PATH).existeixResposta(username, idPregunta, idEnquesta)) {
            if(CtrlPregunta.getInstance(BASE_PATH).getPreguntaActual().getObligatori()) {
                throw new IllegalArgumentException("No es pot esborrar la resposta d'una pregunta obligatoria");
            }
            else{
                try {
                    CtrlResposta.getInstance(BASE_PATH).esborrarResposta(username, idPregunta, idEnquesta);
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
        Usuari us = CtrlUsuari.getInstance(BASE_PATH).getUsuariActual();
        Enquesta en = CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual();
        Pregunta pr = CtrlPregunta.getInstance(BASE_PATH).getPreguntaActual();

        pr.isRespostaValida(resposta);
        Resposta<?> respostaModificada = pr.crearResposta(resposta, us);

        try {
            try {
                CtrlPersistencia.getInstance(BASE_PATH).eliminarResposta(us.getUsername(), pr.getIdPregunta(), en.getId());
            } catch (UsuariNoHaRespost e) {
                //
            }
            CtrlPersistencia.getInstance(BASE_PATH).guardarResposta(us.getUsername(), pr.getIdPregunta(), en.getId(), respostaModificada);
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
        Usuari us = CtrlUsuari.getInstance(BASE_PATH).getUsuariActual();
        //FORMAT: idPregunta1/_/resposta1/_/idPregunta2/_/resposta2/_/idPregunta3/_/resposta3...
        Enquesta en = CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual();
        String[] parts = infoRespostes.split("/_/");

        if(parts.length < 2){
            throw new FormatRespostaIncorrecte("Insuficients dades per importar respostes.");
        }

        int idEnquesta = en.getId();
        String nomUsuari = us.getUsername();

        int idPregunta;
        ArrayList<Pregunta> preguntesEnquesta = en.getPreguntes();
        ArrayList<Pregunta> preguntesRespostes = new  ArrayList<>();

        //COMPROVEM PRIMER SI LA IMPORTACIÓ ES CORRECTA
        for(int i = 0; i < parts.length; i += 2){

            try{
                idPregunta = Integer.parseInt(parts[i]);
            }catch (Exception e){
                throw new FormatRespostaIncorrecte("Has de posar un ID de pregunta vàlid.\nHas posat: "+parts[i]);
            }
            if(!CtrlPregunta.getInstance(BASE_PATH).existeixPregunta(idPregunta, idEnquesta)){
                throw new FormatRespostaIncorrecte ("La pregunta amb ID " + idPregunta + " no existeix a l'enquesta amb ID " + idEnquesta + ".");
            }

            Pregunta p = null;
            for (Pregunta aux : preguntesEnquesta) {
                if (aux.getIdPregunta() == idPregunta) {
                    p = aux;
                    break;
                }
            }

            if (p == null) {
                throw new FormatRespostaIncorrecte("La pregunta amb ID " + idPregunta + " no existeix a l'enquesta amb ID " + idEnquesta + ".");
            }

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
            Resposta<?> respostaCreada = p.crearResposta(parts[i + 1], us);

            us.associarRespostes(respostaCreada);

            try {
                try {
                    CtrlPersistencia.getInstance(BASE_PATH).eliminarResposta(nomUsuari, p.getIdPregunta(), idEnquesta);
                } catch (UsuariNoHaRespost e) {
                    //
                }
                CtrlPersistencia.getInstance(BASE_PATH).guardarResposta(
                        us.getUsername(),
                        p.getIdPregunta(),
                        en.getId(),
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
     * @throws ErrorEnFitxers Si hi ha un error en fitxers
     */
    public void exportarRespostes(String path, String nomFitxer) throws ErrorEnFitxers {
        //FORMAT: idPregunta1/_/resposta1/_/idPregunta2/_/resposta2...
        Usuari us = CtrlUsuari.getInstance(BASE_PATH).getUsuariActual();
        Enquesta en = CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual();
        String info = "";
        ArrayList<Pregunta> preguntes = en.getPreguntes();

        for(Pregunta p: preguntes){
            Resposta<?> r;
            if(CtrlResposta.getInstance(BASE_PATH).existeixResposta(us.getUsername(), p.getIdPregunta(), en.getId())) {
                try {
                    r = CtrlResposta.getInstance(BASE_PATH).getResposta(us.getUsername(), p.getIdPregunta(), en.getId());
                } catch (Exception e) {
                    throw new ErrorEnFitxers(e.getMessage());
                }

                r.setUsuari(us);
                info += p.getIdPregunta() + "/_/" + r.answerToString() + "/_/";
            }
        }
        if(info.isEmpty()){
            throw new ErrorEnFitxers("L'usuari no te respostes a l'enquesta seleccionada.");
        }
        info = info.substring(0, info.length() - 3); //ELIMINEM L'ULTIM /_/

        try {
            CtrlPersistencia.getInstance(BASE_PATH).exportar(path, nomFitxer, info);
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
            CtrlEnquesta.getInstance(BASE_PATH).analitzaEnquesta();
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Es du a terme l'anàlisi de l'enquestaActual per obtenir la màxima qualitat possible
     */
    public void analitzaEnquestaMaximaQualitat () throws ErrorEnFitxers, EnquestaNoExisteix, PreguntaNoExisteix, NoHiHaRespostesSuficients, NoTePreguntes {
        try {
            CtrlEnquesta.getInstance(BASE_PATH).analitzaEnquestaMaximaQualitat();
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
            CtrlEnquesta.getInstance(BASE_PATH).analitzaEnquestaEnKGrups(k);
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
            return CtrlEnquesta.getInstance(BASE_PATH).qualitatCluster();
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }
    /**
     * Es retorna els usuaris que formen part de cada cluster de enquestaActual
     *
     *
     * @return Llistat dels usuaris per cluster
     */
    public List<List<String>> obtenirMembresXCluster() throws EnquestaNoExisteix, AnalisiNoExisteix, ErrorEnFitxers, IllegalStateException {
        return CtrlEnquesta.getInstance(BASE_PATH).obtenirMembresXCluster();
    }

    /**
     * Retorna els centroid de cada cluster de l'anàlisi de enquestaActual
     *
     *
     * @return Centroid de cada cluster d'un analisi en format List
     */
    public List<List<String>> obtenirPerfilsXCluster() throws EnquestaNoExisteix, AnalisiNoExisteix, ErrorEnFitxers {
        return CtrlEnquesta.getInstance(BASE_PATH).obtenirPerfilsXCluster();
    }

    /**
     * Retorna el representant de cada cluster (usuari mes proper al centroid del seu cluster)
     *
     * @return Per cada cluster d'un anàlisi, el username de l'usuari més proper al centroid del seu cluster
     */
    public List<String> representantsXCluster() throws EnquestaNoExisteix, AnalisiNoExisteix, ErrorEnFitxers {
        return CtrlEnquesta.getInstance(BASE_PATH).representantsXCluster();
    }

    /**
     * Mètode per establir la distància euclidea a utilitzar en el KMeans
     */
    public void setKMeansDistanciaEuclidea() {
        CtrlEnquesta.getInstance(BASE_PATH).setKMeansDistanciaEuclidea();
    }
    /**
     * Mètode per establir la distància manhattan a utilitzar en el KMeans
     */
    public void setKMeansDistanciaManhattan() {
        CtrlEnquesta.getInstance(BASE_PATH).setKMeansDistanciaManhattan();
    }


    /**
     * S'assigna com a enquestaActual una enquesta seleccionada per l'usuari
     *
     * @param idEnquesta id de l'enquesta que volem com a enquestaActual
     * @return retorna l'enquesta actual que s'ha seleccionat.
     */
    public Enquesta seleccionarEnquesta(int idEnquesta) throws PreguntaNoExisteix, EnquestaNoExisteix, ErrorEnFitxers {
        Usuari us = CtrlUsuari.getInstance(BASE_PATH).getUsuariActual();
        if (us == null) {
            throw new IllegalStateException("Cap sessio iniciada.");
        }
        return CtrlEnquesta.getInstance(BASE_PATH).seleccionarEnquesta(us, idEnquesta);
    }

    /**
     * Ens dona el llistat de preguntes de l'enquestaActual
     *
     *
     * @return Llistat de les preguntes de l'enquestaActual en format DTO
     * @throws NoTePreguntes si l'enquesta no té preguntes
     */

    public List<PreguntaDTO> getPreguntesDeEnquestaActual() throws ErrorEnFitxers, UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, UsuariNoHaRespost, NoTePreguntes, IllegalStateException {
        Usuari us = CtrlUsuari.getInstance(BASE_PATH).getUsuariActual();
        Enquesta en = CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual();
        if (en == null) {
            throw new IllegalStateException("No hi ha cap enquesta seleccionada.");
        }

        List<PreguntaDTO> preguntesDTO = new ArrayList<>();
        System.out.println("L'enquesta actual es " + en.getNom());
        //if (en.getPreguntes().isEmpty()) throw new NoTePreguntes();

        for (Pregunta p : en.getPreguntes()) {
            PreguntaDTO dto = DTOconverter.getInstance().preguntaToDTO(p);
            Resposta<?> resposta;
            if(CtrlResposta.getInstance(BASE_PATH).existeixResposta(us.getUsername(), p.getIdPregunta(), en.getId())) {
                try {
                    resposta = CtrlResposta.getInstance(BASE_PATH).getResposta(us.getUsername(), p.getIdPregunta(), en.getId());
                } catch (IOException e) {
                    throw new ErrorEnFitxers(e.getMessage());
                }
                dto.setRespostaUsuari(resposta.answerToString());
            }
            preguntesDTO.add(dto);
        }

        return preguntesDTO;
    }

    /**
     * Funció que retorna l'anàlisi de l'enquestaActual
     *
     * @return Analisi de l'enquestaActual
     */
    public AnalisiEnquesta getAnalisiEnquestaActual() throws EnquestaNoExisteix, AnalisiNoExisteix, ErrorEnFitxers {
        try {
            Enquesta en = CtrlEnquesta.getInstance(BASE_PATH).getEnquestaActual();
            return CtrlPersistencia.getInstance(BASE_PATH).getAnalisiEnquesta(en.getId());
        } catch (IOException e) {
            throw new ErrorEnFitxers(e.getMessage());
        }
    }

    /**
     * Comprova si l’usuari actual té permisos per esborrar una enquesta concreta.
     * <p>
     * Un usuari pot esborrar una enquesta únicament si és el creador d’aquesta.
     * El mètode obté l’usuari actual i revisa els seus rols associats a l’enquesta
     * indicada.
     *
     * @param idE identificador de l’enquesta que es vol comprovar
     * @return {@code true} si l’usuari actual és el creador de l’enquesta,
     *         {@code false} en cas contrari o si no hi ha cap usuari autenticat
     */
    public boolean potEsborrarEnquesta(int idE){
        Usuari usAux = CtrlUsuari.getInstance(BASE_PATH).getUsuariActual();
        if (usAux == null) return false;
        ArrayList<Rol> r = usAux.getRols();
        for(Rol rr : r){
            if(rr.getEnquesta().getId() == idE && rr.gettRol().equals(tipusRol.CREADOR) ) return true;
        }
        return false;
    }

}