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

        ctrlDomini.crearUsuari("admin", "adminpass");
        ctrlDomini.iniciarSessio("admin", "adminpass");

        ctrlDomini.crearEnquestaBuida("Enquesta de la població", "Enquesta per analitzar la població");
        Enquesta actual = ctrlDomini.getEnquestaActual();
        Pregunta edat = new PreguntaNumeric("Quina edat tens?", true);
        //PreguntaText p1 = new PreguntaText("Com et dius?", true);
       // ArrayList<String> opcions = new ArrayList<>(Arrays.asList("Molt insatisfet", "Insatisfet", "Neutral", "Satisfet", "Molt satisfet"));
        //Pregunta ordenada = new PreguntaOrdenada("Com valores la teva satisfacció amb la vida?", true, opcions);
        //ArrayList<String> opcions2 =
        actual.afegirPregunta(edat);

        while (!sortir) {
            try {
                System.out.println("Mostrant les enquestes que pots analitzar:");
                List<EnquestaDTO> enquestesAnalitzar = ctrlDomini.getEnquestesPerRol(tipusRol.CREADOR);
                if (enquestesAnalitzar.isEmpty()) {
                    System.out.println("No tens cap enquesta per respondre.");
                }
                for (int i = 0; i < enquestesAnalitzar.size(); i++) {
                    System.out.println((i + 1) + ". " + enquestesAnalitzar.get(i).getNom());
                }
                try {
                    // Llegim la selecció de l'usuari
                    System.out.print("Selecciona el numero de l'enquesta a analitzar: ");
                    int seleccio1 = Integer.parseInt(d.s.nextLine().trim()) - 1;
                    EnquestaDTO escollida3 = enquestesAnalitzar.get(seleccio1);
                    // Assignem l'enquesta com a actual

                    System.out.println("Enquesta a analitzar:\n\t-id:\t" + escollida3.getId() + "\n\t-nom:\t" + escollida3.getNom());
                    System.out.println("Per tal de començar l'analisi has d'escollir com vols que s'analitzi.");
                    System.out.println("Selecciona una opcio: ");
                    System.out.println("1. Amb un nombre de clusters K, que representa el numero de grups que vols obtenir, especificat per tu.");
                    System.out.println("2. Amb un nombre optim de clusters. Sera el sistema qui decideixi quin es el millor nombre de grups per a l'enquesta.");

                    //canviar el assignada
                    ctrlDomini.seleccionarEnquesta(escollida3.getId());

                    int tipusAnalisi = Integer.parseInt(d.s.nextLine().trim());

                    switch (tipusAnalisi) {
                        case 1:
                            System.out.print("Introdueix el nombre de clusters K: ");
                            int k = Integer.parseInt(d.s.nextLine().trim());
                            System.out.println("Analitzant enquesta amb " + k + " clusters...");
                            ctrlDomini.analitzaEnquestaAmbKClusters(k);
                            break;
                        case 2:
                            System.out.println("Analitzant enquesta amb nombre optim de clusters...");
                            ctrlDomini.analitzaEnquesta();
                            break;
                        default:
                            System.out.println("Selecció d'analisi no valid.");
                            break;
                    }

                    System.out.println("Analisi completada amb exit!");
                    System.out.println("1. Mostrar analisi complet.");
                    System.out.println("2. Mostrar membres de cada cluster.");
                    System.out.println("3. Mostrar usuaris representatius de cada cluster.");
                    System.out.println("4. Mostrar perfils de cada cluster.");
                    System.out.println("5. Mostrar qualitat del clustering.");
                    System.out.println("Prem qualsevol altre numero per sortir.");

                    int dadesAMostrar = Integer.parseInt(d.s.nextLine().trim());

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
                            System.out.println("Selecció d'analisi no vàlid.");
                            break;
                    }
                } catch (Exception en) {
                    System.out.println("Seleccio d'enquesta no valida.");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

    }
}


