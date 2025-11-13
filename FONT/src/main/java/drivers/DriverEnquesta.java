package drivers;

import Excepcions.*;
import controladors.CtrlDomini;
import domini.tipusRol;
import dto.EnquestaDTO;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import domini.*;

public class DriverEnquesta {
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance();
    private Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        DriverEnquesta d = new DriverEnquesta();
        //crear un usuari
        ctrlDomini.crearUsuari("nomUsuari", "contrasenya");
        ctrlDomini.iniciarSessio("nomUsuari", "contrasenya");

        System.out.println("Driver enquesta");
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
                        System.out.println("Introdueix el títol de l'enquesta:");
                        String titolenq = d.s.nextLine().trim();
                        System.out.println("Introdueix la descripció de l'enquesta:");
                        String descenq = d.s.nextLine();
                        if (titolenq.isBlank())
                            throw new IllegalArgumentException("El nom d'enquesta no pot estar buit.");
                        Enquesta enq = ctrlDomini.crearEnquestaplantilla(titolenq, descenq, seleccio);
                        System.out.println(enq.enquestaToString());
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
                        System.out.println("Introdueix la descripció de l'enquesta:");
                        String desc = d.s.nextLine();
                        Enquesta enq = ctrlDomini.crearEnquestaBuida(titol, desc);
                        d.crearPreguntes();
                        System.out.println(enq.enquestaToString());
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
                case 3:
                    //Importar enquesta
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
                case 4:
                    //Respondre enquesta
                    break;

            }
        }

    }

    public int triaOpcioEnquesta(){
        System.out.println("Selecciona quina funcionalitat vols dur a terme:");
        System.out.println("0. Crear enquesta plantilla");
        System.out.println("1. Crear enquesta nova");
        System.out.println("2. Exportar enquesta");
        System.out.println("3. Importar enquesta");
        System.out.println("4. Respondre enquesta");
        String line = s.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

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
}

