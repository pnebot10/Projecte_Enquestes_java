package drivers;

import Excepcions.*;
import controladors.CtrlDomini;
import domini.tipusRol;
import dto.EnquestaDTO;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import domini.*;
import dto.PreguntaDTO;
import dto.RespostaDTO;

/**
 * Aquest Driver serveix per poder provar les funcionalitats d'enquesta (crear, modificar, respondre, esborrar,
 * importar i exportar) utilitzant la terminal, ja que permet executar els diferents mètodes de la capa de domini.
 */

public class DriverEnquesta {
    /** Instància del controlador de domini per poder cirdar els metodes de les operacions relacionades amb les enquestes. */
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance("src/main/java/persistencia/dades");
    /** Scanner per llegir les entrades de l'usuari des de la terminal. */
    private Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        DriverEnquesta d = new DriverEnquesta();
        //crear un usuari
        ctrlDomini.crearUsuari("nomUsuari1", "contrasenya1");
        ctrlDomini.crearUsuari("nomUsuari", "contrasenya");
        ctrlDomini.iniciarSessio("nomUsuari1", "contrasenya1");
        Enquesta enqM = ctrlDomini.crearEnquestaBuida("EnquestaProvarRols", "aquesta enquesta es buida");
        ctrlDomini.assignarRol("nomUsuari", tipusRol.MODIFICADOR, new EnquestaDTO(enqM.getId(), enqM.getNom(), enqM.getDesc()));
        ctrlDomini.tancarSessio();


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
        Enquesta enq1 = ctrlDomini.crearEnquestaBuida("TOT OBLIGATORI", "aquesta enquesta te totes les preguntes");
        PreguntaNumeric pn1 = ctrlDomini.crearPreguntaNumeric("Quants anys tens", true);
        PreguntaText pt1 = ctrlDomini.crearPreguntaText("Quin es el teu nom", true);
        PreguntaOrdenada po1 = ctrlDomini.crearPreguntaOrdenada("Que et sembla l'enquesta", true,opcord);
        PreguntaNoOrdenadaUnica pnou1 = ctrlDomini.crearPreguntaNoOrdenadaUnica("Color preferit", true, opnoord );
        PreguntaNoOrdenadaMultiple pnom1 = ctrlDomini.crearPreguntaNoOrdenadaMultiple("Color que t'agradin", true, opnoord );

        Enquesta enq2 = ctrlDomini.crearEnquestaBuida("TOT noOBLIGATORI", "aquesta enquesta te totes les preguntes noobligatories");
        PreguntaNumeric pn2 = ctrlDomini.crearPreguntaNumeric("Quin any vas neixer (pregunta no obligatoria)", false);
        PreguntaText pt2 = ctrlDomini.crearPreguntaText("On vius? (pregunta no obligatoria)", false);
        PreguntaOrdenada po2 = ctrlDomini.crearPreguntaOrdenada("Que et sembla l'enquesta (pregunta no obligatoria)",false,opcord);
        PreguntaNoOrdenadaUnica pnou2 = ctrlDomini.crearPreguntaNoOrdenadaUnica("Color preferit (pregunta no obligatoria",false,opnoord);
        PreguntaNoOrdenadaMultiple pnom2 = ctrlDomini.crearPreguntaNoOrdenadaMultiple("Color preferit (pregunta no obligatoria",false,opnoord);

        Enquesta enq3 = ctrlDomini.crearEnquestaBuida("Intercalat", "aquesta enquesta te totes les preguntes noobligatories");
        PreguntaNumeric pn3 = ctrlDomini.crearPreguntaNumeric("Quin any vas neixer (pregunta no obligatoria)", false);
        PreguntaText pt3 = ctrlDomini.crearPreguntaText("Quin es el teu nom", true);
        PreguntaOrdenada po3 = ctrlDomini.crearPreguntaOrdenada("Que et sembla l'enquesta", true,opcord);
        PreguntaNoOrdenadaUnica pnou3 = ctrlDomini.crearPreguntaNoOrdenadaUnica("Color preferit (pregunta no obligatoria)",false,opnoord);
        PreguntaNoOrdenadaMultiple pnom3 = ctrlDomini.crearPreguntaNoOrdenadaMultiple("Color que t'agradin", true, opnoord );


        Enquesta enq4 = ctrlDomini.crearEnquestaBuida("BUIDA", "no te cap pregunta");
        System.out.println("BENVINGUT A EnQ - ANALITZADOR D'ENQUESTES");
        System.out.println("-------------------------------");
        while(true) {
            switch (d.triaOpcioEnquesta()) {
                case 0:
                    //Crear enquesta plantilla
                    try {
                        System.out.println("Selecciona la plantilla que vols utilitzar:");
                        ArrayList<EnquestaDTO> pl = ctrlDomini.getPlantillesUsuari();
                        // Mostrar llista d'enquestes
                        for (int i = 0; i < pl.size(); i++) {
                            System.out.println((i) + ". " + pl.get(i).getNom());
                        }
                        boolean noCorrecte = false;
                        EnquestaDTO escollida = new EnquestaDTO(-1, null, null, null);
                        int seleccio = 0;
                        while (!noCorrecte) {
                            try {
                                System.out.print("Selecciona el número de la plantilla: ");
                                seleccio = Integer.parseInt(d.s.nextLine().trim());
                                escollida = pl.get(seleccio);
                                noCorrecte = true;
                            } catch (IndexOutOfBoundsException e) {
                                System.out.println("Has seleccionat una plantilla que no existeix");
                            } catch (NumberFormatException e) {
                                System.out.println("Has d'introduir un nombre enter que identifiqui una plantilla");
                            }
                        }
                        if (escollida == null) throw new PlantillaNoExistent(seleccio);

                        System.out.println("Creant enquesta amb preguntes de plantilla...");
                        System.out.println("Introdueix el titol de l'enquesta:");
                        String titolenq = d.s.nextLine().trim();
                        System.out.println("Introdueix la descripcio de l'enquesta:");
                        String descenq = d.s.nextLine();
                        if (titolenq.isBlank())
                            throw new IllegalArgumentException("El nom d'enquesta no pot estar buit.");
                        Enquesta enq = ctrlDomini.crearEnquestaplantilla(titolenq, descenq, seleccio);
                        System.out.println(enq.enquestaToString(false,""));
                    } catch (PlantillaNoExistent e) {
                        System.out.println(e.getMessage());
                    } catch (NoTeCapPlantilla e) {
                        System.out.println(e.getMessage());
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 1:
                    //Crear enquesta
                    try {
                        Scanner sc = new Scanner(System.in);
                        System.out.println("Creant enquesta nova...");
                        System.out.println("Introdueix el titol de l'enquesta:");
                        String titol = d.s.nextLine().trim();
                        if (titol.isBlank()) {
                            throw new IllegalArgumentException("El nom d'enquesta no pot estar buit.");
                        }
                        System.out.println("Introdueix la descripcio de l'enquesta:");
                        String desc = d.s.nextLine();
                        Enquesta enq = ctrlDomini.crearEnquestaBuida(titol, desc);
                        d.crearPreguntes();
                        System.out.println(enq.enquestaToString(false,""));
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    } catch (PreguntaJaExisteix e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    //Exportar enquesta
                    try {
                        //posar un trycatch per si no existeix cap enquesta o no te el rol correcte i escriure que no pot exportar cap enquesta
                        EnquestaDTO e1 = usuariSeleccionaEnquesta(tipusRol.CREADOR);
                        if(e1 == null) break;
                        System.out.println("Has seleccionat: " + e1.getNom());

                        System.out.print("Selecciona el PATH de la carpeta on vols exportar l'enquesta: ");
                        String path = d.s.nextLine().trim();

                        System.out.print("Introdueix el nom del fitxer on vols exportar l'enquesta (sense extensio): ");
                        String nomFitxer = d.s.nextLine().trim();
                        //enq = id.nom
                        ctrlDomini.exportarEnquesta(e1.getId() + "." + e1.getNom(), path, nomFitxer); //CANVIAR A ID NOM
                    }catch(NoTeCapEnquesta e1){
                        System.out.println(e1.getMessage());
                    }catch (IllegalArgumentException e2){
                        System.out.println(e2.getMessage());
                    }
                    catch(Exception ex){
                        System.out.println(ex.getMessage());
                    }
                    break;
                case 3:
                    //Importar enquesta
                    StringBuilder contingut = new StringBuilder();
                    System.out.print("Selecciona el PATH de la carpeta on tens el fitxer amb l'enquesta que vols importar: ");
                    String carpeta = d.s.nextLine().trim();

                    System.out.print("Introdueix el nom del fitxer de l'enquesta que vols importar (sense extensio): ");
                    String line = d.s.nextLine().trim();
                    String rutaFitxer = carpeta + "\\" + line + ".txt";

                    //String rutaFitxer = "exportacions/"+ line;
                    try (BufferedReader br = new BufferedReader(new FileReader(rutaFitxer))) {
                        String linia;
                        while ((linia = br.readLine()) != null) {
                            contingut.append(linia).append("\n");
                        }
                        String infoEnquesta = contingut.toString();
                        //stringToEnquesta a enquesta
                        Enquesta e = ctrlDomini.importarEnquesta(infoEnquesta);
                        System.out.println(e.enquestaToString(false,""));
                    } catch (IOException ex) {
                        System.out.println("Error en llegir el fitxer: " + ex.getMessage());
                    } catch(NoExisteixTipusPregunta e){
                        System.out.println(e.getMessage());
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }catch(PreguntaIncompleta e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    //respondre enquesta
                    try {
                        EnquestaDTO enDTO = usuariSeleccionaEnquesta(tipusRol.RESPONENT);
                        if(enDTO == null)break;
                        //part 0 id, part1 nom
                        // Assignem l'enquesta com a actual
                        Enquesta enq = ctrlDomini.seleccionarEnquesta(enDTO.getId());
                        System.out.println("Has seleccionat: " + enDTO.getNom());

                        // --- Ara demanem les preguntes ---
                        List<PreguntaDTO> preguntes = ctrlDomini.getPreguntesDeEnquestaActual();

                        if (preguntes.isEmpty()) {throw new NoTePreguntes();}
                        // --- Bucle per respondre les preguntes ---
                        for (PreguntaDTO p1 : preguntes) {
                            // Marquem la pregunta actual al domini
                            ctrlDomini.seleccionarPregunta(p1.getIdPregunta());

                            System.out.println("\n-----------------------------------");
                            System.out.println("Pregunta: " + p1.getQuestion());
                            boolean correcte = false;
                            while (!correcte) {
                                if (p1.getOpcions() != null && !p1.getOpcions().isEmpty()) {
                                    System.out.println("Opcions:");
                                    List<String> opcions = p1.getOpcions();
                                    for(int i = 0; i < opcions.size(); ++i){
                                        System.out.println("\t"+(i+1)+". "+opcions.get(i));
                                    }
                                }
                                if(p1.getTipus().equals("NOORDENADAMULTIPLE")){
                                    System.out.println("Selecciona els enters que corresponguin a la resposta que vols seleccionar. En el seguent format(separats per una coma i espai): 1, 2");
                                }
                                else if(p1.getTipus().equals("NOORDENADAUNICA") || p1.getTipus().equals("ORDENADA")){
                                    System.out.println("Selecciona un unic enter que correspongui a la resposta que vols seleccionar.");
                                }
                                System.out.print("Resposta: ");

                                // Esperem la resposta de l'usuari
                                String respostaUsuari1 = d.s.nextLine();


                                //falta comprovar si realment ha escrit una opcio correcte.
                                try{
                                    if (!respostaUsuari1.isBlank()) {
                                        if(p1.getTipus().equals("NOORDENADAUNICA") || p1.getTipus().equals("NOORDENADAMULTIPLE")){
                                            String[] respostes = respostaUsuari1.split(", ");
                                            respostaUsuari1 = "";
                                            List<String> opcions2 = p1.getOpcions();
                                            for(int i = 0; i < respostes.length; ++i){
                                                if(i == 0)respostaUsuari1 += opcions2.get(Integer.parseInt(respostes[i])-1);
                                                else respostaUsuari1 += "&" + opcions2.get(Integer.parseInt(respostes[i])-1);
                                            }
                                        }
                                        System.out.println("\n-----------------------------------");
                                        // Creem un DTO per enviar la resposta
                                        RespostaDTO respostaDTO1 = new RespostaDTO(
                                                p1.getIdPregunta(),
                                                p1.getTipus(),
                                                respostaUsuari1,
                                                ctrlDomini.getUsuariActual().getUsername()
                                                //no estic segur de si es pot comunicar aixi, de moment ho deixo i si cal faig un altre dto de usuari
                                        );
                                        // Enviem la resposta al domini

                                        ctrlDomini.respondrePregunta(respostaDTO1);
                                        correcte = true;

                                    } else if (p1.isObligatoria()) {
                                        System.out.println("\n La pregunta es obligatoria a respondre");

                                    }
                                    else correcte = true;
                                }
                                catch (Exception e) {
                                    System.out.println(e.getMessage());
                                    System.out.println("Format resposta incorrecte.");
                                    correcte = false;

                                }
                            }
                        }
                        System.out.println("\n Has respost totes les preguntes de l'enquesta.");
                        System.out.println(enq.enquestaToString(true,ctrlDomini.getUsuariActual().getUsername()));
                    }catch (NoTePreguntes e) {
                        System.out.println(e.getMessage());
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    //modificar enquesta
                    try {
                        EnquestaDTO e2 = usuariSeleccionaEnquesta(tipusRol.MODIFICADOR);
                        if(e2 == null)break;
                        System.out.println("Modificant enquesta amb nom :" + e2.getNom());
                        d.modificarEnquesta(e2);
                        Enquesta e = ctrlDomini.getEnquestaActual();
                        System.out.println(e.enquestaToString(false, ""));
                    }catch(NoTeCapEnquesta | IllegalArgumentException e2){
                        System.out.println(e2.getMessage());
                    }catch(PreguntaNoExisteix | NoTePreguntes e){
                        System.out.println(e.getMessage());
                    }
                    break;
                    case 6:
                        //esborrar enquesta
                        try{
                            EnquestaDTO e = usuariSeleccionaEnquesta(tipusRol.CREADOR);
                            if(e == null) break;
                            ctrlDomini.esborrarEnquesta(e.getId()+"."+e.getNom());
                        }catch(NoTeCapEnquesta | IllegalArgumentException | EnquestaNoExisteix e){
                            System.out.println(e.getMessage());
                        }
                        break;
                default:
                    System.out.println("Has d'introduir un nombre enter que correspongui a una opcio correcte");
                    break;
            }
        }

    }
    /**
     * Mostra el menú de selecció d'accions a fer
     * @return Un enter que representa l'accio seleccionada
     */
    public int triaOpcioEnquesta(){
        System.out.println("Selecciona quina funcionalitat vols dur a terme:");
        System.out.println("0. Crear enquesta plantilla");
        System.out.println("1. Crear enquesta nova");
        System.out.println("2. Exportar enquesta");
        System.out.println("3. Importar enquesta");
        System.out.println("4. Respondre enquesta");
        System.out.println("5. Modificar enquesta");
        System.out.println("6. Esborrar enquesta");
        String line = s.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    /**
     * Demana a l'usuari tota la informacio necessaria per crear la pregunta, i si es correcte la crea
     * @throws  IllegalArgumentException Si l'entrada no es valida
     * @throws  PreguntaJaExisteix Si la pregunta ja existeix
     */
    public void crearPreguntes() throws IllegalArgumentException, PreguntaJaExisteix{
        int cp;
        int nOpc = 5;
        //Si s'afegeixen mes opcions, canviar-ho també a codiPregunta()
        while((cp = codiPregunta(nOpc)) != 0){
            System.out.println("Creant nova pregunta");
            System.out.println("--------------------");
            System.out.println("Introdueix la pregunta:");
            String pregunta = s.nextLine();
            if (pregunta.isBlank()) {
                throw new IllegalArgumentException("Pregunta invalida");
            }
            boolean noCorrecte = false;
            boolean op = true;
            while(!noCorrecte) {
                System.out.println("Vols que la pregunta sigui obligatoria a l'enquesta?(yes/no)");
                String obligatori = s.nextLine();
                if (obligatori.equals("yes")) {
                    op = true;
                    noCorrecte = true;
                } else if (obligatori.equals("no")) {
                    op = false;
                    noCorrecte = true;
                } else {
                    System.out.println("Has d'introduir yes o no");
                }
            }
            switch(cp){
                case 1:
                    //pregunta numerica
                    ctrlDomini.crearPreguntaNumeric(pregunta, op);
                    break;
                case 2:
                    //pregunta text
                    ctrlDomini.crearPreguntaText(pregunta, op);
                    break;
                case 3:
                    //pregunta ordenada
                    ArrayList<String> oO = introduirOpcionsPregunta();
                    ctrlDomini.crearPreguntaOrdenada(pregunta, op, oO);
                    break;
                case 4:
                    //pregunta no ordenada unica
                    ArrayList<String> oNU = new ArrayList<>(introduirOpcionsPregunta());
                    ctrlDomini.crearPreguntaNoOrdenadaUnica(pregunta, op, oNU);
                    break;
                case 5:
                    //pregunta no ordenada multiple
                    ArrayList<String> oNM = new ArrayList<>(introduirOpcionsPregunta());
                    ctrlDomini.crearPreguntaNoOrdenadaMultiple(pregunta, op, oNM);
                    break;
                default:
                    throw new IllegalArgumentException("Has d'introduir un nombre que correspongui a una opcio possible");
            }
        }

    }

    /**
     * Mostra el menú de selecció del tipus de pregunta a crear.
     * @param nOpc Int que indica el número d'opcions que es poden escollir
     * @return Un enter que representa el tipus de pregunta escollit:
     */
    public int codiPregunta(int nOpc){
        System.out.println("Quin tipus de pregunta vols afegir a l'enquesta?");
        System.out.println("0. No vull afegir mes preguntes");
        System.out.println("1. Pregunta Numerica");
        System.out.println("2. Pregunta Text");
        System.out.println("3. Pregunta Ordenada");
        System.out.println("4. Pregunta No Ordenada Unica");
        System.out.println("5. Pregunta No Ordenada Multiple");
        String line;
        int codi = -1;
        do {
            line = s.nextLine();
            try {
                codi = Integer.parseInt(line.trim());
                if (codi < 0 || codi > nOpc) {
                    System.out.println("Has d'introduir un nombre entre 0 i 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Has d'introduir un numero.");
            }
        } while (codi < 0 || codi > nOpc);

        return codi;
    }

    /**
     * Permet introduir de manera iterativa les opcions d’una pregunta amb respostes predefinides.
     *
     * @return Una llista d’opcions introduïdes per l’usuari.
     */
    public ArrayList<String> introduirOpcionsPregunta(){
        ArrayList<String> op = new ArrayList<>();
        System.out.println("Afegint opcions:");
        boolean afegir_opcio = true;
        while(afegir_opcio){
            int num = op.size() + 1;
            System.out.println( num + "opcio");
            String opcio = s.nextLine();
            op.add(opcio);
            boolean noCorrecte = false;
            //demanar si vol afegir més opcions
            while(!noCorrecte){
                System.out.println("Vols afegir una altre opcio?(yes/no)");
                String line = s.nextLine();
                if(line.equals("no")){
                    afegir_opcio = false;
                    noCorrecte = true;
                }else if(line.equals("yes")){
                    noCorrecte = true;
                }else{
                    System.out.println("Has d'introduir yes o no");
                }
            }

        }
        return op;
    }

    /**
     * Permet a l’usuari seleccionar una enquesta d’entre les disponibles segons el seu rol.
     *
     * @param trol Tipus de rol amb el qual es filtren les enquestes (CREADOR o RESPONENT).
     * @return L’objecte EnquestaDTO corresponent a l’enquesta seleccionada.
     * @throws NoTeCapEnquesta Si l’usuari no té cap enquesta amb el rol especificat.
     * @throws IllegalArgumentException Si s’introdueix un identificador invàlid.
     * @throws NoTeCapEnquesta Si l'usuari no te acces a cap enquesta amb aquest rol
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
 * Permet modificar una enquesta ja existent (esborrar o afegir preguntes, canviar títol o descripció).
 *
 * @param e Enquesta que es vol modificar, en format EnquestaDTO.
 * @throws IllegalArgumentException Si s’introdueixen opcions incorrectes o dades invàlides.
 * @throws PreguntaNoExisteix Si s’intenta eliminar una pregunta que no existeix.
 * @throws NoTePreguntes si intenta esborrar vol esborrar pregunta i no exiteix cap pregunta a l'enquesta.
 */
public void modificarEnquesta(EnquestaDTO e) throws IllegalArgumentException,PreguntaNoExisteix, NoTePreguntes{
        switch(opcio_modificar()){
            case 0:
                break;
            case 1:
                //Esborrar pregunta
                System.out.println("Selecciona el nombre de la pregunta que vulguis esborrar:");
                List<PreguntaDTO> p = e.getPreguntes();
                if (p.size() == 0) throw new NoTePreguntes();
                System.out.println("L'enquesta té " + p.size() + " preguntes");
                for(PreguntaDTO pp : p){
                    System.out.println(pp.getIdPregunta() + "." + pp.getQuestion());
                }
                String preg_a_esborrar = s.nextLine();

                for(PreguntaDTO pp : p){
                    String aux = String.valueOf(pp.getIdPregunta());
                    if(aux.startsWith(preg_a_esborrar)){
                        ctrlDomini.esborrarPregunta(pp.getQuestion(), pp.getIdPregunta());
                        break;
                    }
                }
                break;
            case 2:
                //crear preguntes
                crearPreguntes();
                break;
            case 3:
                //canviar el títol
                System.out.println("Escriu el nou titol de l'enquesta:");
                String titol = s.nextLine();
                if (titol.isBlank()) {
                    throw new IllegalArgumentException("El nom d'enquesta no pot estar buit.");
                }
                ctrlDomini.setTitol(titol);
                break;

            case 4:
                //canviar la descripció
                System.out.println("Escriu la nova descripcio de l'enquesta:");
                String desc = s.nextLine();
                ctrlDomini.setDescripcio(desc);
                break;

            default:
                throw new IllegalArgumentException("Has de triar una opcio correcte");
        }
}
    /**
     * Mostra el menú de modificació d’una enquesta.
     *
     * @return Un enter que indica l’opció escollida per l’usuari:
     */
    public int opcio_modificar(){
        System.out.println("Quina modificacio vols fer a l'enquesta?");
        System.out.println("0. No vull modificar res mes");
        System.out.println("1. Vull esborrar una pregunta");
        System.out.println("2. Vull afegir una o varies preguntes");
        System.out.println("3. Vull canviar el titol");
        System.out.println("4. Vull canviar la descripcio");
        String line = s.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}