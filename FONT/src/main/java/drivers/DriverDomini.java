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
import persistencia.CtrlPersistencia;


/**
 * Aquest Driver serveix per poder provar el sistema general utilitzant la terminal,
 * ja que permet executar els diferents mètodes de la capa de domini.
 *
 * Per poder exectuar els metodes del domini, cal crear el CtrlDomini(conjuntament
 * amb altres controladors relacionats), .....
 */

public class DriverDomini {
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance();
    private static CtrlPersistencia ctrlPersistencia = CtrlPersistencia.getInstance();
    private Scanner s = new Scanner(System.in);

    /**
     * Punt d’entrada del programa.
     * <p>Inicia un bucle d’interacció amb l’usuari que permet executar les diverses funcionalitats
     * del sistema d’enquestes (crear usuari, iniciar sessió, crear enquestes, respondre-les, etc.).</p>
     *
     * @param args Arguments de línia de comandes (no s’utilitzen).
     */
    public static void main(String[] args) {
        DriverDomini d = new DriverDomini();
        boolean sortir = false;
        boolean sessioIniciada = false;
        int estat = 0;


        System.out.println("BENVINGUT A EnQ - ANALITZADOR D'ENQUESTES");
        System.out.println("-------------------------------");

        while (!sortir) {
            while(!sessioIniciada && !sortir) {
                switch (d.paginaInicial()) {
                    case 0:
                        //sortir
                        sortir = true;
                        sessioIniciada = false;
                        break;
                    case 1:
                        //crear usuari
                        System.out.println("Creant nou usuari...");
                        System.out.println("---------------------------");
                        try {
                            Pair<String, String> c = d.introduirCredencials();
                            ctrlDomini.crearUsuari(c.getFirst(), c.getSecond());
                        }catch (UsuariJaExisteix e) {
                            System.out.println(e.getMessage());
                        }catch(IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }catch(Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 2:
                        //iniciar sessio
                        System.out.println("Iniciant sessio...");
                        System.out.println("---------------------------");
                        try {
                            Pair<String, String> credencials = d.introduirCredencials();
                            ctrlDomini.iniciarSessio(credencials.getFirst(), credencials.getSecond());
                            System.out.println("Sessio iniciada correctament amb: " + credencials.getFirst() + "\n");
                            sessioIniciada = true;
                        }
                        catch (ContrasenyaIncorrecte e) {
                            System.out.println(e.getMessage());
                        }
                        catch (IllegalArgumentException e){
                            System.out.println(e.getMessage());
                        }
                        catch(UsuariJaExisteix e) {
                            System.out.println(e.getMessage());
                        }catch(UsuariNoExisteix e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    default:
                        System.out.println("Has d'introduir un nombre enter que correspongui a una opcio correcte");
                }
            }

            //Un cop iniciada la sessió, es podrà accedir a les funcionalitats del sistema
            if(sessioIniciada && !sortir) {
                switch (d.funcionalitatsSistema()) {
                    case 1:
                        //tancar sessió
                        ctrlDomini.tancarSessio();
                        sessioIniciada = false;
                        break;
                    case 2:
                        //crear enquesta nova
                        try {
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Creant enquesta nova...");
                            System.out.println("Introdueix el titol de l'enquesta:");
                            String titol = d.s.nextLine().trim();
                            if (titol.isBlank()) {
                                throw new IllegalArgumentException("El nom d'enquesta no pot estar buit.");
                            }
                            System.out.println("Introdueix la descripció de l'enquesta:");
                            String desc = d.s.nextLine();
                            ctrlDomini.crearEnquestaBuida(titol, desc);
                            d.crearPreguntes();
                        }catch(IllegalArgumentException e){
                            System.out.println(e.getMessage());
                        }catch(PreguntaJaExisteix e){
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 3:
                        //crear enquesta plantilla
                        try {
                            System.out.println("Selecciona la plantilla que vols utilitzar:");
                            ArrayList<EnquestaDTO> pl = ctrlDomini.getPlantillesUsuari();
                            if (pl.isEmpty()) throw new NoTeCapPlantilla();
                            // Mostrar llista d'enquestes
                            for (int i = 0; i < pl.size(); i++) {
                                System.out.println((i) + ". " + pl.get(i).getNom());
                            }
                            boolean noCorrecte = false;
                            EnquestaDTO escollida = new EnquestaDTO(-1,null,null,null);
                            int seleccio = 0;
                            while(!noCorrecte) {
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
                            System.out.println("Introdueix el títol de l'enquesta:");
                            String titolenq = d.s.nextLine().trim();
                            System.out.println("Introdueix la descripció de l'enquesta:");
                            String descenq = d.s.nextLine();
                            if (titolenq.isBlank()) throw new IllegalArgumentException("El nom d'enquesta no pot estar buit.");
                            ctrlDomini.crearEnquestaplantilla(titolenq, descenq, seleccio);

                        } catch (PlantillaNoExistent e) {
                            System.out.println(e.getMessage());
                        }catch(NoTeCapPlantilla e){
                            System.out.println(e.getMessage());
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 4:
                        //esborrar enquesta
                        //id.nom
                        //posar un trycatch per si no existeix cap enquesta o no te el rol correcte i escriure que no pot esborrar cap enquesta
                        try{
                            EnquestaDTO e = usuariSeleccionaEnquesta(tipusRol.CREADOR);
                            if(e == null)break;
                            ctrlDomini.esborrarEnquesta(e.getId()+"."+e.getNom()); //CANVIAR A ID NOM
                        }catch(NoTeCapEnquesta e){
                            System.out.println(e.getMessage());
                        }catch(IllegalArgumentException e){
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 5:
                        //importar enquesta
                        StringBuilder contingut = new StringBuilder();
                        System.out.print("Selecciona el PATH on tens el fitxer amb l'enquesta que vols importar: ");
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
                            ctrlDomini.importarEnquesta(infoEnquesta);
                            System.out.println("Enquesta importada correctament!");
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

                    case 6:
                        //exportar enquesta
                        try {
                            //posar un trycatch per si no existeix cap enquesta o no te el rol correcte i escriure que no pot exportar cap enquesta
                            EnquestaDTO e1 = usuariSeleccionaEnquesta(tipusRol.CREADOR);
                            if(e1 == null)break;
                            System.out.println("Has seleccionat: " + e1.getNom());

                            System.out.print("Selecciona el PATH on vols exportar l'enquesta: ");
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

                    case 7:
                        //modificar enquesta
                        try {
                            EnquestaDTO e2 = usuariSeleccionaEnquesta(tipusRol.MODIFICADOR);
                            if(e2 == null)break;
                            d.modificarEnquesta(e2);
                        }catch(NoTeCapEnquesta e2){
                            System.out.println(e2.getMessage());
                        }catch(IllegalArgumentException e){
                            System.out.println(e.getMessage());
                        }catch(PreguntaNoExisteix e){
                            System.out.println(e.getMessage());
                        }
                        catch (NoTePreguntes e3) {
                            System.out.println(e3.getMessage());
                        }

                        break;
                    case 8:
                        //esborrar resposta
                        try {
                            boolean b = false;
                            PreguntaDTO preguntaEscollida = null;
                            while(!b){
                                EnquestaDTO escollida1 = usuariSeleccionaEnquesta(tipusRol.RESPONENT);
                                if(escollida1 == null)break;
                                // Assignem l'enquesta com a actual
                                ctrlDomini.seleccionarEnquesta(escollida1.getId());
                                System.out.println("Has seleccionat: " + escollida1.getNom());

                                System.out.println("Selecciona la pregunta de la qual vols esborrar la resposta:");

                                preguntaEscollida = d.usuariSeleccionaPregunta();
                                if(preguntaEscollida != null)b = true;
                            }
                            ctrlDomini.seleccionarPregunta(preguntaEscollida.getIdPregunta());
                            System.out.println("Has seleccionat la pregunta: " + preguntaEscollida.getQuestion());
                            if (preguntaEscollida.estaResposta()) {
                                System.out.println("Resposta actual: " + preguntaEscollida.getRespostaUsuari());
                            }

                            ctrlDomini.eliminarRespostaActual();

                            System.out.println("Resposta esborrada amb exit!");
                        }catch(IllegalArgumentException e){
                            System.out.println(e.getMessage());
                        }catch(IndexOutOfBoundsException e){
                            System.out.println("Cal seleccionar una pregunta existent de les opcions");
                        }catch (NoTePreguntes e){
                            System.out.println(e.getMessage());
                        }
                        catch (NoTeCapEnquesta e){
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 9:
                        //importar resposta
                        System.out.println("Important respostes...:");
                        EnquestaDTO enquestaImportar = usuariSeleccionaEnquesta(tipusRol.RESPONENT);
                        if(enquestaImportar == null)break;
                        // Assignem l'enquesta com a actual
                        ctrlDomini.seleccionarEnquesta(enquestaImportar.getId());
                        System.out.println("---------------------------");
                        System.out.println("Has seleccionat: " + enquestaImportar.getNom());
                        System.out.println("---------------------------");

                        System.out.println("Formats fitxer d'importacio de respostes: *.txt");
                        System.out.println("Format contingut del fitxer importat en .txt: //FORMAT: idPregunta1/_/resposta1/_/idPregunta2/_/resposta2...");
                        System.out.println("Format resposta NO ordenada multiple: resposta1&resposta2&... (separades per '&' sense espais)");
                        StringBuilder respostesImportades =  new StringBuilder();

                        System.out.print("Introdueix PATH del fitxer a importar: ");
                        String rutaFitxerRes = d.s.nextLine();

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
                        }
                        catch (Exception e){
                            System.out.println(e.getMessage());
                            System.out.println("No s'han importat les respostes.");
                        }

                        break;
                    case 10:
                        //exportar resposta
                        try{
                        EnquestaDTO enquestaExportarDTO = usuariSeleccionaEnquesta(tipusRol.RESPONENT);
                        if(enquestaExportarDTO == null)break;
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
                    case 11:
                        //modificar resposta
                        try {
                            boolean b1 = false;
                            PreguntaDTO p = null;
                            while(!b1){
                                System.out.println("Selecciona el numero de l'enquesta que vols modificar alguna resposta:");
                                EnquestaDTO escollida2 = usuariSeleccionaEnquesta(tipusRol.RESPONENT);
                                if(escollida2 == null)break;
                                // Assignem l'enquesta com a actual
                                ctrlDomini.seleccionarEnquesta(escollida2.getId());
                                System.out.println("Has seleccionat: " + escollida2.getNom());

                                System.out.println("Selecciona la pregunta de la qual vols modificar la resposta:");

                                p = d.usuariSeleccionaPregunta();

                                if(p != null)b1 = true;
                            }

                            //s'ha de tractar la excepcio indexoutofbounds

                            ctrlDomini.seleccionarPregunta(p.getIdPregunta());

                            System.out.println("Pregunta: " + p.getQuestion());
                            if (p.getOpcions() != null && !p.getOpcions().isEmpty()) {
                                System.out.println("Opcions:");
                                List<String> opcions1 = p.getOpcions();
                                for(int i = 0; i < opcions1.size(); ++i){
                                    System.out.println("\t"+(i+1)+". "+opcions1.get(i));
                                }
                            }
                            if (p.estaResposta()) {
                                if(p.getTipus().equals("ORDENADA")){
                                    List<String> opcions = p.getOpcions();
                                    System.out.println("Resposta actual: " + opcions.get(Integer.parseInt(p.getRespostaUsuari())-1));
                                }
                                else {
                                    System.out.println("Resposta actual: " + p.getRespostaUsuari());
                                }
                            }

                            if(p.getTipus().equals("NOORDENADAMULTIPLE")){
                                System.out.println("Selecciona els enters que corresponguin a la resposta que vols seleccionar. En el següent format(separats per una coma i espai): 1, 2.");
                            }
                            else if(p.getTipus().equals("NOORDENADAUNICA") || p.getTipus().equals("ORDENADA")){
                                System.out.println("Selecciona un unic enter que correspongui a la resposta que vols seleccionar.");
                            }
                            System.out.print("Nova Resposta: ");

                            // Esperem la resposta de l'usuari
                            String respostaUsuari = d.s.nextLine();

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
                            ctrlDomini.modificarResposta(respostaDTO);

                            System.out.println("---Resposta modificada amb exit---");
                        }catch(NoTeCapEnquesta | IllegalArgumentException e){
                            System.out.println(e.getMessage());
                        }catch (EnquestaNoExisteix | NoTePreguntes e){
                            System.out.println(e.getMessage());
                        }catch (Exception e){
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 12:
                        // respondre enquesta
                        try {
                            EnquestaDTO enDTO = usuariSeleccionaEnquesta(tipusRol.RESPONENT);
                            if(enDTO == null)break;
                            //part 0 id, part1 nom
                            // Assignem l'enquesta com a actual
                            ctrlDomini.seleccionarEnquesta(enDTO.getId());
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
                                        System.out.println("Selecciona els enters que corresponguin a la resposta que vols seleccionar. En el següent format(separats per una coma i espai): 1, 2.");
                                    }
                                    else if(p1.getTipus().equals("NOORDENADAUNICA") || p1.getTipus().equals("ORDENADA")){
                                        System.out.println("Selecciona un unic enter que correspongui a la resposta que vols seleccionar.");
                                    }
                                    System.out.print("Resposta: ");

                                    // Esperem la resposta de l'usuari
                                    String respostaUsuari1 = d.s.nextLine();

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
                                    try {
                                        ctrlDomini.respondrePregunta(respostaDTO1);
                                        correcte = true;
                                    } catch (IllegalStateException | IllegalArgumentException | UsuariJaHaRespostPregunta e) {
                                        System.out.println(e.getMessage());
                                    }
                                }

                            }
                            System.out.println("\n Has respost totes les preguntes de l'enquesta.");
                        }catch (NoTePreguntes e) {
                            System.out.println(e.getMessage());
                        }catch (Exception e){
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 13:
                        //Cas de analitzar una enquesta
                        try {

                            EnquestaDTO escollida3 = usuariSeleccionaEnquesta(tipusRol.CREADOR);
                            if (escollida3 == null) break;

                            System.out.println("Enquesta a analitzar:\n\t-id:\t" + escollida3.getId() + "\n\t-nom:\t" + escollida3.getNom());

                            System.out.println("Escull com vols que es calculi la distancia entre respostes:");
                            System.out.println("Selecciona una opcio: ");
                            System.out.println("0. Distancia per defecte (Euclidiana).");
                            System.out.println("1. Distancia Euclidiana.");
                            System.out.println("2. Distancia de Manhattan.");
                            int tipusDistancia = -1;

                            try {
                                tipusDistancia = Integer.parseInt(d.s.nextLine().trim());
                            } catch (NumberFormatException nfe) {
                                tipusDistancia = 0; // Assignem la distancia per defecte si l'entrada no és un número vàlid
                            }

                            switch (tipusDistancia) {
                                case 1:
                                    ctrlDomini.setKMeansDistanciaEuclidea();
                                    System.out.println("Metode de distancia Euclidiana seleccionat.");
                                    break;
                                case 2:
                                    ctrlDomini.setKMeansDistanciaManhattan();
                                    System.out.println("Metode de distancia de Manhattan seleccionat.");
                                    break;
                                default:
                                    System.out.println("Metode per defecte seleccionat: Euclidiana.");
                                    break;
                            }


                            //canviar el assignada
                            ctrlDomini.seleccionarEnquesta(escollida3.getId());

                            int tipusAnalisi = -1;
                            while (tipusAnalisi == -1) {
                                try {
                                    System.out.println("Per tal de començar l'analisi has d'escollir com vols que s'analitzi.");
                                    System.out.println("Selecciona una opcio: ");
                                    System.out.println("1. Amb un nombre de clusters K, que representa el numero de grups que vols obtenir, especificat per tu.");
                                    System.out.println("2. Amb un nombre optim de clusters. Sera el sistema qui decideixi quin es el millor nombre de grups per a l'enquesta.");
                                    System.out.println("3. Amb un nombre de clusters que permet treure la maxima qualitat. Sera el sistema qui decideixi quin es el millor nombre de grups per a l'enquesta.");
                                    tipusAnalisi = Integer.parseInt(d.s.nextLine().trim());
                                    if (tipusAnalisi < 1 || tipusAnalisi > 3) {
                                        System.out.println("Selecciona una de les opcions vàlides.");
                                        tipusAnalisi = -1;
                                    }
                                } catch (NumberFormatException nfe) {
                                    System.out.println("Selecciona una de les opcions vàlides.");
                                }
                            }

                            switch (tipusAnalisi) {
                                case 1:
                                    System.out.print("Introdueix el nombre de clusters K: ");
                                    int k = -1;
                                    while (k == -1) {
                                        try {
                                            k = Integer.parseInt(d.s.nextLine().trim());
                                            if (k <= 0) {
                                                System.out.println("Introdueix un numero enter positiu per K.");
                                                k = -1;
                                            }
                                        } catch (NumberFormatException nfe) {
                                            System.out.println("Introdueix un numero enter vàlid per K.");
                                        }

                                    }
                                    System.out.println("Analitzant enquesta amb " + k + " clusters...");
                                    ctrlDomini.analitzaEnquestaAmbKClusters(k);

                                    break;
                                case 2:
                                    System.out.println("Analitzant enquesta amb nombre optim de clusters...");
                                    ctrlDomini.analitzaEnquesta();
                                    break;
                                case 3:
                                    System.out.println("Analitzant enquesta per treure la maxima qualitat...");
                                    ctrlDomini.analitzaEnquestaMaximaQualitat();
                                    break;
                                default:
                                    System.out.println("Selecció d'analisi no valid.");
                                    break;
                            }

                            System.out.println("Analisi completada amb exit!");
                            d.mostraDadesAnalisiEnquesta();

                        } catch (KNoValida | NoHiHaRespostesSuficients | NoTeCapEnquesta | NoTePreguntes | IllegalStateException en) {
                            System.out.println(en.getMessage());
                        } catch (NumberFormatException en1) {
                            System.out.println("Seleccio d'enquesta no valida.");
                        }
                        break;
                    case 14:
                        //Cas mostra analisi enquesta
                        try {
                            EnquestaDTO escollida3 = usuariSeleccionaEnquesta(tipusRol.CREADOR);
                            if (escollida3 == null) break;
                            System.out.println("Analisi de l'enquesta:\n\t-id:\t" + escollida3.getId() + "\n\t-nom:\t" + escollida3.getNom());
                            d.mostraDadesAnalisiEnquesta();

                        } catch (NoTeCapEnquesta | IllegalStateException en) {
                            System.out.println(en.getMessage());
                        } catch (NumberFormatException en1) {
                            System.out.println("Seleccio d'enquesta no valida.");
                        }
                        break;
                    case 15:
                        int eleccioRol = 0;
                        EnquestaDTO modrol = new EnquestaDTO();
                        try {
                            modrol = usuariSeleccionaEnquesta(tipusRol.CREADOR);
                            if(modrol == null)break;
                            System.out.println("Selecciona una opcio: ");
                            System.out.println("1. Donar un rol a un usuari");
                            System.out.println("2. Treure un rol a un usuari");
                            eleccioRol = Integer.parseInt(d.s.nextLine().trim());

                        switch (eleccioRol) {
                            case 1:
                                try {
                                    System.out.print("Introdueix l'usuari que vols assignar-li un rol:\n");
                                    String usuariObjectiu = d.s.nextLine().trim();
                                    tipusRol rolSeleccionat = d.seleccioRol();
                                    ctrlDomini.assignarRol(usuariObjectiu, rolSeleccionat, modrol);
                                    String infoRols = ctrlPersistencia.getUsuari(usuariObjectiu).rolsUsuariToString();
                                    System.out.println(infoRols);
                                    ctrlDomini.assignarRol(usuariObjectiu, rolSeleccionat, modrol);
                                } catch (Exception e) {
                                    System.out.println(e.getMessage());
                                }
                                break;
                            case 2:
                                try {
                                    System.out.print("Introdueix l'usuari que vols desassignar-li el rol de responent");
                                    String usuaridesassig = d.s.nextLine().trim();
                                    tipusRol rolSeleccionat = d.seleccioRol();
                                    ctrlDomini.desassignarRol(usuaridesassig,rolSeleccionat, modrol);
                                }catch (Exception e) {
                                    System.out.println(e.getMessage());
                                }
                                break;
                            default:
                                System.out.println("Seleccio d'analisi no vàlid.");
                                break;
                        }
                        }catch (NoTeCapEnquesta en) {
                            System.out.println(en.getMessage());
                        }catch (IllegalArgumentException en) {
                            System.out.println(en.getMessage());
                        }
                        break;
                    default:
                        System.out.println("Has de introduir un nombre enter que correspongui a una opcio");

                }
            }
        }
    }
    /**
     * Mostra el menú inicial per gestionar la sessió d’usuari (crear o iniciar sessió).
     *
     * @return Un enter que indica l’opció escollida per l’usuari:
     */
    private int paginaInicial() {
        System.out.println("Tria una opcio:");
        System.out.println("0. Sortir");
        System.out.println("1. Crear usuari");
        System.out.println("2. Iniciar sessio");
        String line = s.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    /**
     * Demana a l’usuari les seves credencials per crear o iniciar sessió.
     *
     * @return Un Pair amb el nom d’usuari i la contrasenya.
     * @throws IllegalArgumentException Si algun dels camps introduïts està buit.
     */
    private Pair<String, String> introduirCredencials() {
        System.out.println("Introdueix el teu nom d'usuari:");
        String usuari = s.nextLine().trim();
        System.out.println("Introdueix la teva contrasenya:");
        String contrasenya = s.nextLine();
        if (contrasenya.isBlank() || usuari.isBlank()) {
            throw new IllegalArgumentException("El nom d'usuari o la contrassenya no poden estar buits.");
        }
        return new Pair<>(usuari, contrasenya);
    }
    /**
     * Mostra el menú principal amb totes les funcionalitats disponibles un cop iniciada la sessió.
     *
     * @return Un enter que representa l’opció seleccionada per l’usuari.
     */
    private int funcionalitatsSistema() {
        System.out.println("Tria una opcio:");
        System.out.println("1. Tancar sessio");
        System.out.println("2. Crear enquesta nova");
        System.out.println("3. Crear enquesta plantilla");
        System.out.println("4. Esborrar enquesta");
        System.out.println("5. Importar enquesta");
        System.out.println("6. Exportar enquesta");
        System.out.println("7. Modificar enquesta");
        System.out.println("8. Esborrar resposta");
        System.out.println("9. Importar resposta");
        System.out.println("10. Exportar resposta");
        System.out.println("11. Modificar resposta");
        System.out.println("12. Respondre enquesta");
        System.out.println("13. Analitzar enquesta");
        System.out.println("14. Mostrar analisi enquesta");
        System.out.println("15. Modificar permissos");
        String line = s.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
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
     * Permet seleccionar una pregunta d’entre les preguntes de l’enquesta actual.
     *
     * @return L’objecte PreguntaDTO corresponent a la pregunta seleccionada.
     * @throws IndexOutOfBoundsException quan l'usuari selecciona una pregunta que no està oferta dins les opcions.
     * @throws NoTePreguntes quan l'enquesta no té cap pregunta per seleccionar.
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
                if(p.getTipus().equals("ORDENADA")){
                    List<String> opcions = p.getOpcions();
                    System.out.println(opcions.get(Integer.parseInt(p.getRespostaUsuari())-1));
                }
                else{
                    System.out.println("Resposta actual: " +p.getRespostaUsuari());
                }
            }
        }

        int preguntaSelect = Integer.parseInt(s.nextLine().trim());
        if(preguntaSelect == -1)return null;

        return preguntes.get(preguntaSelect - 1);
    }
    /**
     * <p>Permet a l’usuari definir el tipus de pregunta (numèrica, text, ordenada, no ordenada, etc.),
     * el seu enunciat i si és obligatòria o no. I llavors, crear la pregunta</p>
     *
     * @throws IllegalArgumentException Si s’introdueix un tipus de pregunta no vàlid.
     * @throws PreguntaJaExisteix Si ja existeix una pregunta amb el mateix contingut.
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
     *
     * @return Un enter que representa el tipus de pregunta escollit:
     */
    public int codiPregunta(int nOpc){
        System.out.println("Quin tipus de pregunta vols afegir a l'enquesta?");
        System.out.println("0. No vull afegir més preguntes");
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
     * Permet modificar una enquesta ja existent (esborrar o afegir preguntes, canviar títol o descripció).
     *
     * @param e Enquesta que es vol modificar, en format EnquestaDTO.
     * @throws IllegalArgumentException Si s’introdueixen opcions incorrectes o dades invàlides.
     * @throws PreguntaNoExisteix Si s’intenta eliminar una pregunta que no existeix.
     */
    public void modificarEnquesta(EnquestaDTO e) throws IllegalArgumentException,PreguntaNoExisteix, NoTePreguntes{
        int op;
        while((op = opcio_modificar()) != 0){
            switch(op){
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

                case 4:
                    //canviar la descripció
                    System.out.println("Escriu la nova descripcio de l'enquesta:");
                    String desc = s.nextLine();
                    ctrlDomini.setDescripcio(desc);

                default:
                    //excepcio ha triat una opció que no existeix
            }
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

    /**
     * Mostra les dades resultants de l’anàlisi d’una enquesta segons l’opció escollida per l’usuari.
     */
    public void mostraDadesAnalisiEnquesta() {
        System.out.println("1. Mostrar analisi complet.");
        System.out.println("2. Mostrar membres de cada cluster.");
        System.out.println("3. Mostrar usuaris representatius de cada cluster.");
        System.out.println("4. Mostrar perfils de cada cluster.");
        System.out.println("5. Mostrar qualitat del clustering.");
        System.out.println("Prem qualsevol altre numero per sortir.");


        int dadesAMostrar = -1;
        while (dadesAMostrar == -1) {
            try {
                dadesAMostrar = Integer.parseInt(s.nextLine().trim());
            } catch (NumberFormatException nfe) {
                System.out.println("Selecciona una de les opcions vàlides.");
            }
        }

        List<List<String>> membres = ctrlDomini.obtenirMembresXCluster();
        List<List<String>> perfils = ctrlDomini.obtenirPerfilsXCluster();
        List<String> representants = ctrlDomini.representantsXCluster();
        double qualitat = ctrlDomini.qualitatClustering();
        switch (dadesAMostrar) {
            case 1:
                System.out.println("Mostrant analisi complet...");
                for (int i = 0; i < membres.size(); i++) {
                    System.out.println("Cluster " + (i + 1) + ":");
                    System.out.println("Membres: " + String.join(", ", membres.get(i)));
                    System.out.println("Perfil: " + String.join(", ", perfils.get(i)));
                    System.out.println("Representant: " + representants.get(i));
                    System.out.println();
                }
                System.out.println("Qualitat del clustering: " + qualitat);
                break;
            case 2:
                System.out.println("Mostrant membres dels clusters...");
                for (int i = 0; i < membres.size(); i++) {
                    System.out.println("Cluster " + (i + 1) + ":");
                    System.out.println("Membres: " + String.join(", ", membres.get(i)));
                    System.out.println();
                }
                break;
            case 3:
                System.out.println("Mostrant usuaris representatius de cada cluster...");
                for (int i = 0; i < membres.size(); i++) {
                    System.out.println("Cluster " + (i + 1) + ":");
                    System.out.println("Representant: " + representants.get(i));
                    System.out.println();
                }
                break;
            case 4:
                System.out.println("Mostrant perfils de cada cluster...");
                for (int i = 0; i < membres.size(); i++) {
                    System.out.println("Cluster " + (i + 1) + ":");
                    System.out.println("Perfil: " + String.join(", ", perfils.get(i)));
                    System.out.println();
                }
                break;
            case 5:
                System.out.println("Mostrant qualitat del clustering...");
                System.out.println("Qualitat del clustering: " + qualitat);
                break;
            default:
                break;
        }
    }

    /**
     * Permet a l'usuari seleccionar un tipus de rol que vol assignar o desassignar.
     * @return El tipus de rol seleccionat (RESPONENT o MODIFICADOR).
     * @throws IllegalArgumentException Si s'introdueix una opció invàlida.
     */
    public tipusRol seleccioRol() throws IllegalArgumentException{
        System.out.println("Escull quin rol vols assignar:");
        System.out.println("1. RESPONENT");
        System.out.println("2. MODIFICADOR");
        int tipus = Integer.parseInt(s.nextLine().trim());
        tipusRol rolSeleccionat = tipusRol.RESPONENT;
        switch (tipus) {
            case 1:
                rolSeleccionat = tipusRol.RESPONENT;
                break;
            case 2:
                rolSeleccionat = tipusRol.MODIFICADOR;
                break;
            default:
                throw new IllegalArgumentException("Numero indicat no valid, ha de ser un numero del 1 al 2");
        }
        return rolSeleccionat;
    }


}

