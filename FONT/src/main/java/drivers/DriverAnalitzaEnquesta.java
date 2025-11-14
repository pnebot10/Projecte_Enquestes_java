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
                int opcio = -1;
                while (opcio == -1) {
                    System.out.println("Escull una opcio:");
                    System.out.println("0. Sortir.");
                    System.out.println("1. Analitza una enquesta.");
                    System.out.println("2. Mostrar analisi enterior d'una enquesta.");
                    try {
                        opcio = Integer.parseInt(d.s.nextLine().trim());
                    } catch (NumberFormatException nfe) {
                        System.out.println("Selecciona una de les opcions vàlides.");
                    }
                }
                EnquestaDTO escollida3 = usuariSeleccionaEnquesta(tipusRol.CREADOR);

                if (escollida3 != null)

                switch (opcio) {
                    case 0:
                        sortir = true;
                        continue;
                    case 1:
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
                                tipusAnalisi = Integer.parseInt(d.s.nextLine().trim());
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
                            default:
                                System.out.println("Selecció d'analisi no valid.");
                                break;
                        }

                        System.out.println("Analisi completada amb exit!");
                        d.mostraDadesAnalisiEnquesta();
                        break;
                    case 2:
                        System.out.println("Analisi de l'enquesta:\n\t-id:\t" + escollida3.getId() + "\n\t-nom:\t" + escollida3.getNom());
                        d.mostraDadesAnalisiEnquesta();
                        break;
                    default:
                        System.out.println("Opcio no valida.");
                }


            //No te cap enquesta no pot saltar ja que les tenim com a pre
            } catch (KNoValida | NoHiHaRespostesSuficients | NoTeCapEnquesta | NoTePreguntes | IllegalStateException en) {
                System.out.println(en.getMessage());
            } catch (NumberFormatException en1) {
                System.out.println("Seleccio d'enquesta no valida.");
            }
        }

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




