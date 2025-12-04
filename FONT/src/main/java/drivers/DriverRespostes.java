package drivers;
import Excepcions.*;
import controladors.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import java.util.*;
import domini.*;
import dto.EnquestaDTO;
import dto.PreguntaDTO;
import dto.RespostaDTO;
/**
 * Aquest Driver serveix per poder provar les funcionalitats de respostes d'enquestes (modificar, esborrar,
 * importar i exportar) utilitzant la terminal, ja que permet executar els diferents mètodes de la capa de domini.
 */
public class DriverRespostes {
    /**Instància del controlador de domini*/
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance("src/main/java/persistencia/dades");
    /**Scanner per llegir per terminal*/
    private Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        DriverRespostes d = new DriverRespostes();
        boolean sortir = false;
        boolean b = false;
        // Creem un usuari i iniciem sessio, i creem enquestes varies i les responem
        d.precondicionsDriver();

        System.out.println("BENVINGUT A EnQ - ANALITZADOR D'ENQUESTES");
        System.out.println("-------------------------------");

        while(!sortir){
            switch (d.funcionalitatsRespostes()){
                case 0:
                    sortir = true;
                    break;
                case 1:
                    System.out.println("Funcionalitat d'esborrar resposta");
                        b = false;
                        PreguntaDTO preguntaEscollida = null;
                        EnquestaDTO escollida1 = null;
                        while(!b){
                            try{
                                escollida1 = usuariSeleccionaEnquesta(tipusRol.RESPONENT);
                            }catch (Exception e){
                                System.out.println(e.getMessage());
                                continue;
                            }

                            if(escollida1 == null)break;//Cas que l'usuari vulgui sortir del cas d'us

                            ctrlDomini.seleccionarEnquesta(escollida1.getId());// Assignem l'enquesta com a actual
                            System.out.println("Has seleccionat: " + escollida1.getNom());

                            boolean b2 = false;

                            while (!b2) {
                                System.out.println("Selecciona la pregunta de la qual vols esborrar la resposta:");

                                try{
                                    preguntaEscollida = d.usuariSeleccionaPregunta();
                                } catch(IndexOutOfBoundsException e) {
                                    System.out.println("----------------------------------------------------");
                                    System.out.println("Cal seleccionar una pregunta existent de les opcions");
                                    System.out.println("----------------------------------------------------");
                                    continue;

                                } catch (Exception e){
                                    System.out.println(e.getMessage());
                                    continue;
                                }
                                if(preguntaEscollida == null) continue;
                                try {
                                    ctrlDomini.seleccionarPregunta(preguntaEscollida.getIdPregunta());
                                    ctrlDomini.eliminarRespostaActual();
                                } catch (Exception e) {
                                    System.out.println(e.getMessage());
                                }
                                b2 = true;
                                // ----- a partir d'aqui no
                                /*
                                if(preguntaEscollida == null)b2 = true;//Quan == null, cas que l'usuari vulgui tornar a escollir enquesta
                                if(!b2){
                                    if (!preguntaEscollida.estaResposta()){
                                        System.out.println("---------------------------------------");
                                        System.out.println("La pregunta NO s'ha respost previament.");
                                        System.out.println("---------------------------------------");
                                    }
                                    else{
                                        ctrlDomini.seleccionarPregunta(preguntaEscollida.getIdPregunta());
                                        System.out.println("Has seleccionat la pregunta: " + preguntaEscollida.getQuestion());

                                        System.out.println("Resposta actual: " + preguntaEscollida.getRespostaUsuari());
                                        try{
                                            ctrlDomini.eliminarRespostaActual();
                                            System.out.println("----------------------------");
                                            System.out.println("Resposta " +preguntaEscollida.getRespostaUsuari()+ " esborrada amb exit!");
                                            System.out.println("----------------------------");
                                            b = true;
                                            b2 = true;
                                        }
                                        catch(Exception e){
                                            System.out.println(e.getMessage());
                                            System.out.println("-----------------------------");
                                            System.out.println("NO s'ha esborrat la resposta");
                                            System.out.println("-----------------------------");

                                        }

                                    }
                                }
                                */
                            }
                        }


                    break;
                case 2:

                    b = false;
                    EnquestaDTO enquestaImportar = null;
                    while(!b){
                        try{
                            System.out.println("Funcionalitat d'importar resposta");
                            enquestaImportar = usuariSeleccionaEnquesta(tipusRol.RESPONENT);
                            b = true;
                        }catch (Exception e){
                            System.out.println(e.getMessage());

                        }
                    }
                    if(enquestaImportar == null)break;//Cas que l'usuari vulgui sortir del cas d'us


                    ctrlDomini.seleccionarEnquesta(enquestaImportar.getId());
                    System.out.println("---------------------------");
                    System.out.println("Has seleccionat: " + enquestaImportar.getNom());
                    System.out.println("---------------------------");

                    System.out.println("Formats fitxer d'importacio de respostes: *.txt");
                    System.out.println("Format contingut del fitxer importat en .txt: //FORMAT: idPregunta1/_/resposta1/_/idPregunta2/_/resposta2...");
                    System.out.println("Format resposta NO ordenada multiple: resposta1&resposta2&... (separades per '&' sense espais)");

                    System.out.print("Introdueix PATH del fitxer a importar(amb el fitxer .txt inclos): ");
                    String rutaFitxerRes = d.s.nextLine();
                    StringBuilder respostesImportades =  new StringBuilder();

                    try( BufferedReader br = new BufferedReader(new FileReader(rutaFitxerRes))) {
                        String linia;
                        while ((linia = br.readLine()) != null) {
                            respostesImportades.append(linia);
                        }
                    } catch (IOException ex) {
                        System.out.println("Error en llegir el fitxer: " + ex.getMessage());
                        break;
                    }

                    String infoRespostes = respostesImportades.toString();

                    try{
                        ctrlDomini.importarRespostes(infoRespostes);
                        System.out.println("Respostes importades correctament.");
                        List<PreguntaDTO> preguntes2 = ctrlDomini.getPreguntesDeEnquestaActual();
                        for(int i = 0; i < preguntes2.size(); i++) {
                            PreguntaDTO p = preguntes2.get(i);
                            System.out.println("\n"+(i + 1) + ". " + p.getQuestion());
                            if(p.estaResposta())
                            {

                                System.out.println("Resposta actual: " +p.getRespostaUsuari());

                            }

                        }
                        System.out.println("");
                    }
                    catch (Exception e){
                        System.out.println(e.getMessage());
                        System.out.println("!!!NO s'han importat les respostes!!!");
                    }

                    break;
                case 3:
                    b = false;
                    try{
                        EnquestaDTO enquestaExportarDTO = null;
                        while(!b){
                            try{
                                System.out.println("Funcionalitat d'exportar resposta");
                                enquestaExportarDTO = usuariSeleccionaEnquesta(tipusRol.RESPONENT);
                                b = true;
                            }catch (Exception e){
                                System.out.println(e.getMessage());
                            }
                        }

                        if(enquestaExportarDTO == null)break; //Cas que l'usuari vulgui sortir del cas d'us
                        // Assignem l'enquesta com a actual
                        ctrlDomini.seleccionarEnquesta(enquestaExportarDTO.getId());
                        System.out.println("Has seleccionat: " + enquestaExportarDTO.getNom());

                        System.out.print("Selecciona el PATH on vols exportar les respostes: ");
                        String pathExportar = d.s.nextLine();

                        System.out.print("Introdueix el nom del fitxer on vols exportar les respostes (sense extensio): ");
                        String nomFitxer = d.s.nextLine();

                        ctrlDomini.exportarRespostes(pathExportar, nomFitxer);
                    }
                    catch (Exception e){
                        System.out.println(e.getMessage());
                        System.out.println("No s'han exportat les respostes.");
                    }
                    break;
                case 4:
                    System.out.println("Funcionalitat de modificar resposta");
                        b = false;
                        PreguntaDTO p = null;
                        EnquestaDTO escollida2 = null;
                        while(!b){

                            try {
                                System.out.println("Selecciona el numero de l'enquesta que vols modificar alguna resposta:");
                                escollida2 = usuariSeleccionaEnquesta(tipusRol.RESPONENT);
                            }catch (Exception e){
                                System.out.println(e.getMessage());
                                continue;
                            }

                            if(escollida2 == null)break;//Surt del cas d'us

                            ctrlDomini.seleccionarEnquesta(escollida2.getId());// Assignem l'enquesta com a actual
                            System.out.println("Has seleccionat: " + escollida2.getNom());

                            boolean b3 = false;

                            while (!b3) {
                                System.out.println("Selecciona la pregunta de la qual vols modificar la resposta:");
                                try{
                                    p = d.usuariSeleccionaPregunta();
                                }
                                catch(IndexOutOfBoundsException e) {
                                    System.out.println("----------------------------------------------------");
                                    System.out.println("Cal seleccionar una pregunta existent de les opcions");
                                    System.out.println("----------------------------------------------------");
                                    continue;
                                }

                                if(p == null)b3 = true;//Quan == null, cas que l'usuari vulgui tornar a escollir enquesta
                                if(!b3){
                                    boolean b4 = false;

                                    while(!b4) {
                                        try{
                                            ctrlDomini.seleccionarPregunta(p.getIdPregunta());
                                            System.out.println("Pregunta seleccionada: " + p.getQuestion());
                                            if (p.getOpcions() != null && !p.getOpcions().isEmpty()) {//Cas que sigui pregunta amb opcions les imprimeix
                                                System.out.println("Opcions:");
                                                List<String> opcions1 = p.getOpcions();
                                                for(int i = 0; i < opcions1.size(); ++i){
                                                    System.out.println("\t"+(i+1)+". "+opcions1.get(i));
                                                }
                                            }

                                            if(p.getTipus().equals("NOORDENADAMULTIPLE")){
                                                System.out.println("Selecciona els enters que corresponguin a la resposta que vols seleccionar. En el següent format(separats per una coma i espai): 1, 2.");
                                            }
                                            else if(p.getTipus().equals("NOORDENADAUNICA") || p.getTipus().equals("ORDENADA")){
                                                System.out.println("Selecciona un unic enter que correspongui a la resposta que vols seleccionar.");
                                            }
                                            System.out.print("Nova Resposta(Escrigui:-1 per tornar a escollir pregunta): ");

                                            // Esperem la resposta de l'usuari
                                            String respostaUsuari = d.s.nextLine();
                                            if(respostaUsuari.equals("-1"))b4 = true;

                                            if(!b4){
                                                if(!respostaUsuari.isBlank()){
                                                    if(p.getTipus().equals("NOORDENADAUNICA") || p.getTipus().equals("NOORDENADAMULTIPLE")){
                                                        String[] respostes = respostaUsuari.split(", ");
                                                        respostaUsuari = "";
                                                        List<String> opcions2 = p.getOpcions();
                                                        for(int i = 0; i < respostes.length; ++i){
                                                            if(i == 0)respostaUsuari += opcions2.get(Integer.parseInt(respostes[i])-1);
                                                            else respostaUsuari += "&" + opcions2.get(Integer.parseInt(respostes[i])-1);
                                                        }
                                                    }
                                                    // Creem un DTO per enviar la resposta
                                                    RespostaDTO respostaDTO = new RespostaDTO(
                                                            p.getIdPregunta(),
                                                            p.getTipus(),
                                                            respostaUsuari,
                                                            ctrlDomini.getUsuariActual().getUsername()

                                                    );
                                                    // Enviem la nova resposta al domini
                                                    //ctrlDomini.modificarResposta(respostaDTO);
                                                    b = true;
                                                    b3 = true;
                                                    b4 = true;

                                                }
                                                else if(p.isObligatoria()){
                                                    System.out.println("----------------------------------------");
                                                    System.out.println("La pregunta es obligatoria a respondre");
                                                    System.out.println("----------------------------------------");
                                                }
                                                else{
                                                    b = true;
                                                    b3 = true;
                                                    b4 = true;
                                                }
                                            }

                                        }catch (Exception e){
                                            System.out.println("-----------------------------");
                                            System.out.println(e.getMessage());
                                            System.out.println("NO s'ha modificat la resposta");
                                            System.out.println("-----------------------------");

                                        }
                                    }
                                }
                            }
                            System.out.println("---Resposta modificada amb exit---");

                        }


                    break;
                default:
                    System.out.println("Opcio no valida, torna-ho a intentar.");
                    break;

            }
        }

    }

    /**
     * Mostra les opcions a realitzar i permet seleccionar 1
     * @return integer amb la opcio seleccionada
     */
    private int funcionalitatsRespostes() {
        System.out.println("Tria una opcio:");
        System.out.println("0. Sortir del driver");
        System.out.println("1. Esborrar resposta");
        System.out.println("2. Importar resposta");
        System.out.println("3. Exportar resposta");
        System.out.println("4. Modificar resposta");
        String line = s.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Permet seleccionar una pregunta d’entre les preguntes de l’enquesta actual.
     *
     * @return L’objecte PreguntaDTO corresponent a la pregunta seleccionada.
     * @throws IndexOutOfBoundsException quan l'usuari selecciona una pregunta que no està oferta dins les opcions.
     * @throws NoTePreguntes quan l'enquesta no té cap pregunta per seleccionar.
     * @throws NumberFormatException Si el format es incorrecte
     */
    public PreguntaDTO usuariSeleccionaPregunta() throws IndexOutOfBoundsException, NoTePreguntes, NumberFormatException{
        List<PreguntaDTO> preguntes = ctrlDomini.getPreguntesDeEnquestaActual();
        if(preguntes.size() == 0) throw new NoTePreguntes();
        System.out.println("-1. Tornar a escollir l'enquesta.");
        for(int i = 0; i < preguntes.size(); i++) {
            PreguntaDTO p = preguntes.get(i);
            System.out.println("\n"+(i + 1) + ". " + p.getQuestion());
            if(p.estaResposta())
            {
                System.out.println("Resposta actual: " +p.getRespostaUsuari());
            }

        }

        int preguntaSelect = Integer.parseInt(s.nextLine().trim());
        if(preguntaSelect == -1)return null;

        return preguntes.get(preguntaSelect - 1);
    }
    /**
     * Permet a l’usuari seleccionar una enquesta d’entre les disponibles segons el seu rol.
     *
     * @param trol Tipus de rol amb el qual es filtren les enquestes (CREADOR o RESPONENT).
     * @return L’objecte EnquestaDTO corresponent a l’enquesta seleccionada.
     * @throws NoTeCapEnquesta Si l’usuari no té cap enquesta amb el rol especificat.
     * @throws IllegalArgumentException Si s’introdueix un identificador invàlid.
     */
    public static EnquestaDTO usuariSeleccionaEnquesta(tipusRol trol) throws NoTeCapEnquesta, IllegalArgumentException{
        ArrayList<EnquestaDTO> e = ctrlDomini.getEnquestesPerRol(trol);
        if(e.isEmpty()) {
            throw new NoTeCapEnquesta();
        }
        System.out.println("Selecciona el numero de l'enquesta:");
        System.out.println("-1. Surt del cas d'us.");
        for(EnquestaDTO enDTO : e) {
            System.out.println(enDTO.getId() + ". " + enDTO.getNom());
        }
        Scanner s1 = new Scanner(System.in);

        int idEnq = -2;

        while (idEnq == -2) {
            try {
                String num_enquesta = s1.nextLine();
                idEnq = Integer.parseInt(num_enquesta);
                if(idEnq == -1)return null;
            } catch (NumberFormatException n) {
                System.out.println("Has d'introduir un numero.");
            }
        }

        for(EnquestaDTO enDTO : e) {
            if(enDTO.getId() == idEnq){
                ctrlDomini.seleccionarEnquesta(idEnq);
                return enDTO;
            }
        }
        throw new IllegalArgumentException("No has seleccionat una enquesta existent");
    }

    /**
     * Genera totes les instancies necessaries per a les precondicions del driver
     */

    public void precondicionsDriver(){
        ctrlDomini.crearUsuari("nomUsuari", "contrasenya");
        ctrlDomini.iniciarSessio("nomUsuari", "contrasenya");
        ArrayList<String> opcord =  new ArrayList<>();
        ArrayList<String> opbuit =  new ArrayList<>();
        ArrayList<String> opnoord =  new ArrayList<>();
        opcord.add("Molt be");
        opcord.add("Be");
        opcord.add("Neutre");
        opcord.add("Malament");
        opnoord.add("Vermell");
        opnoord.add("Blau");
        opnoord.add("Groc");
        //Enquesta OBLIGATORIA
        Enquesta enq1 = ctrlDomini.crearEnquestaBuida("TOT OBLIGATORI", "aquesta enquesta te totes les preguntes");
        PreguntaNumeric pn1 = ctrlDomini.crearPreguntaNumeric("Quants anys tens", true);
        PreguntaText pt1 = ctrlDomini.crearPreguntaText("Quin és el teu nom", true);
        PreguntaOrdenada po1 = ctrlDomini.crearPreguntaOrdenada("Que et sembla l'enquesta", true,opcord);
        PreguntaNoOrdenadaUnica pnou1 = ctrlDomini.crearPreguntaNoOrdenadaUnica("Color preferit", true, opnoord );
        PreguntaNoOrdenadaMultiple pnom1 = ctrlDomini.crearPreguntaNoOrdenadaMultiple("Colors que t'agradin", true, opnoord );
        RespostaDTO respostaDTO1 = new RespostaDTO(
                pn1.getIdPregunta(),
                "NUMERIC",
                "10",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);
        respostaDTO1 = new RespostaDTO(
                pt1.getIdPregunta(),
                "TEXT",
                "Pol",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);
        respostaDTO1 = new RespostaDTO(
                po1.getIdPregunta(),
                "ORDENADA",
                "1",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);
        respostaDTO1 = new RespostaDTO(
                pnou1.getIdPregunta(),
                "NOORDENADAUNICA",
                "Vermell",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);
        respostaDTO1 = new RespostaDTO(
                pnom1.getIdPregunta(),
                "NOORDENADAMULTIPLE",
                "Vermell&Blau",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);

        //Enquesta NO OBLIGATORIA
        Enquesta enq2 = ctrlDomini.crearEnquestaBuida("TOT noOBLIGATORI", "aquesta enquesta te totes les preguntes noobligatories");
        PreguntaNumeric pn2 = ctrlDomini.crearPreguntaNumeric("Quin any vas neixer (pregunta no obligatoria)", false);
        PreguntaText pt2 = ctrlDomini.crearPreguntaText("On vius? (pregunta no obligatoria)", false);
        PreguntaOrdenada po2 = ctrlDomini.crearPreguntaOrdenada("Que et sembla l'enquesta (pregunta no obligatoria)",false,opcord);
        PreguntaNoOrdenadaUnica pnou2 = ctrlDomini.crearPreguntaNoOrdenadaUnica("Color preferit (pregunta no obligatoria)",false,opnoord);
        PreguntaNoOrdenadaMultiple pnom2 = ctrlDomini.crearPreguntaNoOrdenadaMultiple("Colors que t'agradin (pregunta no obligatoria)",false,opnoord);

        respostaDTO1 = new RespostaDTO(
                pn2.getIdPregunta(),
                "NUMERIC",
                "2005",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);
        respostaDTO1 = new RespostaDTO(
                pt2.getIdPregunta(),
                "TEXT",
                "Arenys de Munt",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);
        respostaDTO1 = new RespostaDTO(
                po2.getIdPregunta(),
                "ORDENADA",
                "3",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);
        respostaDTO1 = new RespostaDTO(
                pnou2.getIdPregunta(),
                "NOORDENADAUNICA",
                "Groc",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);
        respostaDTO1 = new RespostaDTO(
                pnom2.getIdPregunta(),
                "NOORDENADAMULTIPLE",
                "Groc&Blau",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);

        //Enquesta MIXTA (OBLIGATORIA I NO OBLIGATORIA)
        Enquesta enq3 = ctrlDomini.crearEnquestaBuida("Intercalat", "aquesta enquesta te totes les preguntes noobligatories");
        PreguntaNumeric pn3 = ctrlDomini.crearPreguntaNumeric("Quin any vas neixer (pregunta no obligatoria)", false);
        PreguntaText pt3 = ctrlDomini.crearPreguntaText("Quin és el teu nom", true);
        PreguntaOrdenada po3 = ctrlDomini.crearPreguntaOrdenada("Que et sembla l'enquesta", true,opcord);
        PreguntaNoOrdenadaUnica pnou3 = ctrlDomini.crearPreguntaNoOrdenadaUnica("Color preferit (pregunta no obligatoria)",false,opnoord);
        PreguntaNoOrdenadaMultiple pnom3 = ctrlDomini.crearPreguntaNoOrdenadaMultiple("Color que t'agradin", true, opnoord );

        respostaDTO1 = new RespostaDTO(
                pn3.getIdPregunta(),
                "NUMERIC",
                "2005",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);
        respostaDTO1 = new RespostaDTO(
                pt3.getIdPregunta(),
                "TEXT",
                "Alba",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);
        respostaDTO1 = new RespostaDTO(
                po3.getIdPregunta(),
                "ORDENADA",
                "2",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);
        respostaDTO1 = new RespostaDTO(
                pnom3.getIdPregunta(),
                "NOORDENADAMULTIPLE",
                "Groc&Vermell",
                ctrlDomini.getUsuariActual().getUsername()
        );
        ctrlDomini.respondrePregunta(respostaDTO1);
    }
}
