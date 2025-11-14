package drivers;
import Excepcions.*;
import controladors.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.file.Path;
import java.util.*;
import domini.*;
import dto.EnquestaDTO;
import dto.PreguntaDTO;
import dto.RespostaDTO;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Aquest Driver serveix per poder provar el sistema general utilitzant la terminal,
 * ja que permet executar els diferents mètodes de la capa de domini.
 *
 * Per poder exectuar els metodes del domini, cal crear el CtrlDomini(conjuntament
 * amb altres controladors relacionats), .....
 */

public class DriverAnalitzaEnquesta {
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance();
    private Scanner s = new Scanner(System.in);

    /**
     * Punt d’entrada del programa.
     * <p>Inicia un bucle d’interacció amb l’usuari que permet executar les diverses funcionalitats
     * del sistema d’enquestes (crear usuari, iniciar sessió, crear enquestes, respondre-les, etc.).</p>
     *
     * @param args Arguments de línia de comandes (no s’utilitzen).
     */
    public static void main(String[] args) {
        DriverAnalitzaEnquesta d = new DriverAnalitzaEnquesta();
        boolean sortir = false;
        System.out.println("BENVINGUT A ANALITZA ENQUESTES");
        System.out.println("-------------------------------");
        d.creaciousers();

        ctrlDomini.iniciarSessio("admin", "adminpass");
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
        PreguntaText pt1 = ctrlDomini.crearPreguntaText("Quin és el teu nom", true);
        PreguntaOrdenada po1 = ctrlDomini.crearPreguntaOrdenada("Que et sembla l'enquesta", true,opcord);
        PreguntaNoOrdenadaUnica pnou1 = ctrlDomini.crearPreguntaNoOrdenadaUnica("Color preferit", true, opnoord );
        PreguntaNoOrdenadaMultiple pnom1 = ctrlDomini.crearPreguntaNoOrdenadaMultiple("Color que t'agradin", true, opnoord );

        Enquesta enq2 = ctrlDomini.crearEnquestaBuida("TOT noOBLIGATORI", "aquesta enquesta te totes les preguntes noobligatories");
        PreguntaNumeric pn2 = ctrlDomini.crearPreguntaNumeric("Quin any vas neixer (pregunta no obligatoria)", false);
        PreguntaText pt2 = ctrlDomini.crearPreguntaText("On vius? (pregunta no obligatoria)", false);
        PreguntaOrdenada po2 = ctrlDomini.crearPreguntaOrdenada("Que et sembla l'enquesta (pregunta no obligatoria)",false,opcord);
        PreguntaNoOrdenadaUnica pnou2 = ctrlDomini.crearPreguntaNoOrdenadaUnica("Color preferit (pregunta no obligatoria)",false,opnoord);
        PreguntaNoOrdenadaMultiple pnom2 = ctrlDomini.crearPreguntaNoOrdenadaMultiple("Color que t'agradin",false,opnoord);

        Enquesta enq3 = ctrlDomini.crearEnquestaBuida("Intercalat", "aquesta enquesta te totes les preguntes noobligatories");
        PreguntaNumeric pn3 = ctrlDomini.crearPreguntaNumeric("Quin any vas neixer (pregunta no obligatoria)", false);
        PreguntaText pt3 = ctrlDomini.crearPreguntaText("Quin és el teu nom", true);
        PreguntaOrdenada po3 = ctrlDomini.crearPreguntaOrdenada("Que et sembla l'enquesta", true,opcord);
        PreguntaNoOrdenadaUnica pnou3 = ctrlDomini.crearPreguntaNoOrdenadaUnica("Color preferit (pregunta no obligatoria)",false,opnoord);
        PreguntaNoOrdenadaMultiple pnom3 = ctrlDomini.crearPreguntaNoOrdenadaMultiple("Color que t'agradin", true, opnoord );
        d.donar_permisos(enq1,enq2,enq3);
        ctrlDomini.tancarSessio();

        d.contestar_pepe(enq1,enq2,enq3);
        d.contestar_paco(enq1,enq2,enq3);
        d.contestar_jose(enq1,enq2,enq3);
        d.contestar_maria(enq1,enq2,enq3);
        d.contestar_laura(enq1,enq2,enq3);
        d.contestar_julia(enq1,enq2,enq3);
        d.contestar_gerard(enq1,enq2,enq3);
        d.contestar_david(enq1,enq2,enq3);
        d.contestar_raul(enq1,enq2,enq3);
        d.contestar_dani(enq1,enq2,enq3);
        d.contestar_nuria(enq1,enq2,enq3);
        //d.contestar_judit(enq1,enq2,enq3);
        //d.contestar_pere(enq1,enq2,enq3);
       // d.contestar_pau(enq1,enq2,enq3);
        ctrlDomini.iniciarSessio("admin", "adminpass");
        d.crearanalisipre();
        //ctrlDomini.respondrePregunta();
       // System.out.println("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA : " + enq1.getPreguntes().getFirst().getIdPregunta());

        /*ctrlDomini.crearEnquestaBuida("Enquesta de la població", "Enquesta per analitzar la població");
        Enquesta actual = ctrlDomini.getEnquestaActual();
        Pregunta edat = new PreguntaNumeric("Quina edat tens?", true);
        //PreguntaText p1 = new PreguntaText("Com et dius?", true);
       // ArrayList<String> opcions = new ArrayList<>(Arrays.asList("Molt insatisfet", "Insatisfet", "Neutral", "Satisfet", "Molt satisfet"));
        //Pregunta ordenada = new PreguntaOrdenada("Com valores la teva satisfacció amb la vida?", true, opcions);
        //ArrayList<String> opcions2 =
        actual.afegirPregunta(edat);*/

        while (!sortir) {
            try {
                int opcio = -1;
                while (opcio == -1) {
                    System.out.println("Escull una opcio:");
                    System.out.println("0. Sortir.");
                    System.out.println("1. Analitza una enquesta.");
                    System.out.println("2. Mostrar analisi anterior d'una enquesta.");
                    try {
                        opcio = Integer.parseInt(d.s.nextLine().trim());
                    } catch (NumberFormatException nfe) {
                        System.out.println("Selecciona una de les opcions vàlides.");
                    }
                }

                switch (opcio) {
                    case 0:
                        System.out.println("Tancant driver...");
                        sortir = true;
                        break;
                    case 1:
                        try {
                            EnquestaDTO escollida3 = usuariSeleccionaEnquesta(tipusRol.CREADOR);

                            if (escollida3 != null)
                            System.out.println("Enquesta a analitzar:\n\t-id:\t" + escollida3.getId() + "\n\t-nom:\t" + escollida3.getNom());

                        ctrlDomini.seleccionarEnquesta(escollida3.getId());
                        }
                        catch (IllegalArgumentException e) {
                            System.out.println("Enquesta no existent");
                            break;
                        }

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

                        int tipusAnalisi = -1;
                        while (tipusAnalisi == -1) {
                            try {
                                System.out.println("Per tal de començar l'analisi has d'escollir com vols que s'analitzi.");
                                System.out.println("Selecciona una opcio: ");
                                System.out.println("1. Amb un nombre de clusters K, que representa el numero de grups que vols obtenir, especificat per tu.");
                                System.out.println("2. Amb un nombre optim de clusters. Sera el sistema qui decideixi quin es el millor nombre de grups per a l'enquesta.");
                                System.out.println("3. Amb un nombre de clusters que dona la maxima qualitat.");
                                tipusAnalisi = Integer.parseInt(d.s.nextLine().trim());
                                if (tipusAnalisi > 3 | tipusAnalisi < 1) {
                                    System.out.println("Has de triar una opcio de les anteriors");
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
                                System.out.println("Analitzant enquesta amb nombre de clusters que dona la maxima qualitat...");
                                ctrlDomini.analitzaEnquestaMaximaQualitat();
                                break;
                            default:
                                System.out.println("Selecció d'analisi no valid.");
                                break;
                        }

                        System.out.println("Analisi completada amb exit!");
                        d.mostraDadesAnalisiEnquesta();
                        break;
                    case 2:
                        try {
                            EnquestaDTO escollida4 = usuariSeleccionaEnquesta(tipusRol.CREADOR);

                            if (escollida4 != null)
                            System.out.println("Analisi de l'enquesta:\n\t-id:\t" + escollida4.getId() + "\n\t-nom:\t" + escollida4.getNom());
                            d.mostraDadesAnalisiEnquesta();

                        }
                        catch (IllegalArgumentException iae) {
                            System.out.println("Enquesta inexistent.");
                            break;
                        }
                        break;
                    default:
                        System.out.println("Opcio no valida.");
                }


            //No te cap enquesta no pot saltar ja que les tenim com a pre
            } catch (KNoValida | NoHiHaRespostesSuficients | NoTeCapEnquesta | NoTePreguntes | IllegalStateException en) {
                System.out.println(en.getMessage());
            } catch (NumberFormatException  en1) {
                System.out.println("Seleccio d'enquesta no valida.");

            }
        }

    }
    public void creaciousers() {
        ctrlDomini.crearUsuari("admin", "adminpass");
        ctrlDomini.crearUsuari("pepe", "123");
        ctrlDomini.crearUsuari("paco", "123");
        ctrlDomini.crearUsuari("jose", "123");
        ctrlDomini.crearUsuari("maria", "123");
        ctrlDomini.crearUsuari("laura", "123");
        ctrlDomini.crearUsuari("julia", "123");
        ctrlDomini.crearUsuari("gerard", "123");
        ctrlDomini.crearUsuari("david", "123");
        ctrlDomini.crearUsuari("alex", "123");
        ctrlDomini.crearUsuari("raul", "123");
        ctrlDomini.crearUsuari("dani", "123");
        ctrlDomini.crearUsuari("nuria", "123");
        ctrlDomini.crearUsuari("judit", "123");
        ctrlDomini.crearUsuari("pere", "123");
        ctrlDomini.crearUsuari("pau", "123");
    }
    public void crearanalisipre() {
        ctrlDomini.seleccionarEnquesta(0);
        ctrlDomini.analitzaEnquesta();
        ctrlDomini.seleccionarEnquesta(1);
        ctrlDomini.analitzaEnquesta();
        ctrlDomini.seleccionarEnquesta(2);
        ctrlDomini.analitzaEnquesta();
    }
    public void donar_permisos(Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        EnquestaDTO enqdto1 = new EnquestaDTO(enq1.getId(),enq1.getNom(), enq1.getDesc(), enq1.getCreador(),ctrlDomini.PreguntaDTOConverter(enq1.getPreguntes()));
        ctrlDomini.assignarRol("pepe",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("paco",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("jose",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("maria",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("laura",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("julia",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("gerard",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("david",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("alex",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("raul",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("dani",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("nuria",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("judit",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("pere",tipusRol.RESPONENT,enqdto1);
        ctrlDomini.assignarRol("pau",tipusRol.RESPONENT,enqdto1);
        EnquestaDTO enqdto2 = new EnquestaDTO(enq2.getId(),enq2.getNom(), enq2.getDesc(), enq2.getCreador(),ctrlDomini.PreguntaDTOConverter(enq2.getPreguntes()));
        ctrlDomini.assignarRol("pepe",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("paco",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("jose",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("maria",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("laura",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("julia",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("gerard",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("david",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("alex",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("raul",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("dani",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("nuria",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("judit",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("pere",tipusRol.RESPONENT,enqdto2);
        ctrlDomini.assignarRol("pau",tipusRol.RESPONENT,enqdto2);
        EnquestaDTO enqdto3 = new EnquestaDTO(enq3.getId(),enq3.getNom(), enq3.getDesc(), enq3.getCreador(),ctrlDomini.PreguntaDTOConverter(enq3.getPreguntes()));
        ctrlDomini.assignarRol("pepe",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("paco",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("jose",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("maria",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("laura",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("julia",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("gerard",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("david",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("alex",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("raul",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("dani",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("nuria",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("judit",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("pere",tipusRol.RESPONENT,enqdto3);
        ctrlDomini.assignarRol("pau",tipusRol.RESPONENT,enqdto3);
    }
    public void contestar_pepe (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("pepe","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "59" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "pepe" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "1" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Blau&Vermell" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "59" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "pepe" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "1" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "Blau&Vermell" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "59" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "pepe" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "1" );
        RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Blau&Vermell" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

        ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
        ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }

    public void contestar_paco (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("paco","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "12" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "paco" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "3" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Groc&Vermell" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "12" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "paco" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "3" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "Groc&Vermell" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "12" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "paco" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "3" );
        RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Groc&Vermell" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

        ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
        ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }
    public void contestar_jose (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("jose","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "55" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "jose" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "1" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Blau&Vermell" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "55" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "jose" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "1" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "Blau&Vermell" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "55" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "jose" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "1" );
        RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Blau&Vermell" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

        ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
        ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }
    public void contestar_maria (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("maria","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "35" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "maria" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "2" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Vermell" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Blau&Groc" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "35" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "maria" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "2" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "Vermell" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "Blau&Groc" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "35" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "maria" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "2" );
        RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "Vermell" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Blau&Groc" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

        ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
        ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }

    public void contestar_laura (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("laura","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "9" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "laura" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "3" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Groc" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "9" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "laura" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "3" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "Groc" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "9" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "laura" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "3" );
        RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Groc" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

        ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
        ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }

    public void contestar_julia (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("julia","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "31" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "julia" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "2" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Vermell" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Vermell&Groc" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "31" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "julia" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "2" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "Vermell" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "Vermell&Groc" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "31" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "julia" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "2" );
        RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "Vermell" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Vermell&Groc" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

        ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
        ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }
    public void contestar_gerard (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("gerard","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "60" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "gerard" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "1" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "60" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "gerard" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "1" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "60" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "gerard" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "1" );
        RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

        ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
        ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }

    public void contestar_david (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("david","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "6" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "david" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "3" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Groc&Vermell" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "6" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "david" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "3" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "Groc&Vermell" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "6" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "david" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "3" );
        RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Groc&Vermell" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

        ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
        ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }

    public void contestar_raul (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("raul","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "58" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "raul" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "1" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Blau&Vermell&Groc" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "58" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "raul" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "1" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "Blau&Vermell&Groc" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "58" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "raul" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "1" );
        RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Blau&Vermell&Groc" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

        ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
        ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }

    public void contestar_dani (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("dani","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "33" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "dani" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "2" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Vermell" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Vermell&Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "33" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "dani" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "2" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "Vermell" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "Vermell&Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "33" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "dani" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "2" );
        RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "Vermell" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Vermell&Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

        ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
        ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }

    public void contestar_nuria (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("nuria","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "2" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "nuria" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "3" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Groc&Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "2" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "nuria" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "3" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "Groc&Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "2" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "nuria" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "3" );
        RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Groc&Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

        ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
        ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }
    public void contestar_judit (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("judit","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "58" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "judit" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "1" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Blau" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        /*ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);*/

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        //RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "judit" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "1" );
       // RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

      //  ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
      //  ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }

    public void contestar_pere (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("pere","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "33" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "pere" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "2" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Vermell" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Vermell&Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        ctrlDomini.seleccionarEnquesta(enq2.getId());
       /* RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);*/

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        //RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "pere" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "2" );
       // RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Vermell&Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

       // ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
       // ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }
    public void contestar_pau (Enquesta enq1, Enquesta enq2, Enquesta enq3) {
        ctrlDomini.iniciarSessio("pau","123");
        RespostaDTO rdto1 = new RespostaDTO(4, "NUMERIC", "11" );
        RespostaDTO rdto2 = new RespostaDTO(5, "TEXT", "pau" );
        RespostaDTO rdto3 = new RespostaDTO(6, "ORDENADA", "3" );
        RespostaDTO rdto4 = new RespostaDTO(7, "NOORDENADAUNICA", "Groc" );
        RespostaDTO rdto5 = new RespostaDTO(8, "NOORDENADAMULTIPLE", "Groc&Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.seleccionarEnquesta(enq1.getId());
        ctrlDomini.respondrePregunta(rdto1);
        ctrlDomini.respondrePregunta(rdto2);
        ctrlDomini.respondrePregunta(rdto3);
        ctrlDomini.respondrePregunta(rdto4);
        ctrlDomini.respondrePregunta(rdto5);
        /*ctrlDomini.seleccionarEnquesta(enq2.getId());
        RespostaDTO rdto6 = new RespostaDTO(9, "NUMERIC", "" );
        RespostaDTO rdto7 = new RespostaDTO(10, "TEXT", "" );
        RespostaDTO rdto8 = new RespostaDTO(11, "ORDENADA", "" );
        RespostaDTO rdto9 = new RespostaDTO(12, "NOORDENADAUNICA", "" );
        RespostaDTO rdto10 = new RespostaDTO(13, "NOORDENADAMULTIPLE", "" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());
        ctrlDomini.respondrePregunta(rdto6);
        ctrlDomini.respondrePregunta(rdto7);
        ctrlDomini.respondrePregunta(rdto8);
        ctrlDomini.respondrePregunta(rdto9);
        ctrlDomini.respondrePregunta(rdto10);*/

        ctrlDomini.seleccionarEnquesta(enq3.getId());
        //RespostaDTO rdto11 = new RespostaDTO(14, "NUMERIC", "" );
        RespostaDTO rdto12 = new RespostaDTO(15, "TEXT", "pau" );
        RespostaDTO rdto13 = new RespostaDTO(16, "ORDENADA", "3" );
        //RespostaDTO rdto14 = new RespostaDTO(17, "NOORDENADAUNICA", "" );
        RespostaDTO rdto15 = new RespostaDTO(18, "NOORDENADAMULTIPLE", "Groc&Blau" );
        //System.out.println("aaaaaaaaaaaaa " + pnou1.getIdPregunta());

        //ctrlDomini.respondrePregunta(rdto11);
        ctrlDomini.respondrePregunta(rdto12);
        ctrlDomini.respondrePregunta(rdto13);
        //ctrlDomini.respondrePregunta(rdto14);
        ctrlDomini.respondrePregunta(rdto15);
        ctrlDomini.tancarSessio();
    }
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
}




