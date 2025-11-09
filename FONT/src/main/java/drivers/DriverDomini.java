package drivers;
import controladors.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Array;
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

public class DriverDomini {
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance();
    private Scanner s = new Scanner(System.in);


    public static void main(String[] args) {
        DriverDomini d = new DriverDomini();
        boolean sortir = false;
        boolean sessioIniciada = false;
        int estat = 0;
        System.out.println("BENVINGUT A GESTIONAR ENQUESTES");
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
                        Pair<String, String> c = d.introduirCredencials();
                        ctrlDomini.crearUsuari(c.getFirst(), c.getSecond());
                        ctrlDomini.iniciarPlantilles();
                        //TRACTAR EXCEPCIONS AQUI
                    case 2:
                        //iniciar sessio
                        System.out.println("Iniciant sessió...");
                        System.out.println("---------------------------");
                        Pair<String, String> credencials = d.introduirCredencials();
                        ctrlDomini.iniciarSessio(credencials.getFirst(), credencials.getSecond());
                        //TRACTAR EXCEPCIONS AQUI
                        sessioIniciada = true; //s'haurà de canviar pq hi poden haver excepcions
                        break;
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
                        System.out.println("Creant enquesta nova...");
                        System.out.println("Introdueix el títol de l'enquesta:");
                        String titol = d.s.nextLine();
                        System.out.println("Introdueix la descripció de l'enquesta:");
                        String desc = d.s.nextLine();
                        ctrlDomini.crearEnquestaBuida(titol, desc);
                        //MIRAR SI HI HA ALGUNA EXCEPCIÓ A TRACTAR
                        d.crearPreguntes();
                        break;
                    case 3:
                        //crear enquesta plantilla
                        System.out.println("Selecciona la plantilla que vols utilitzar:");
                        ArrayList<EnquestaDTO> pl = ctrlDomini.getPlantillesUsuari();
                        if (pl.isEmpty()) {
                            System.out.println("No tens cap plantilla per utilitzar.");
                            break;
                        }

                        // Mostrar llista d'enquestes
                        for (int i = 1; i <= pl.size(); i++) {
                            System.out.println((i) + ". " + pl.get(i).getId());
                        }
                        System.out.print("Selecciona el número de la plantilla: ");
                        //la s no deixa, com s'ha de fer
                        int seleccio = Integer.parseInt(d.s.nextLine().trim());
                        EnquestaDTO escollida = pl.get(seleccio);
                        if (escollida == null) {
                            System.out.println("Entrada incorrecte.");
                            //excepcio
                        }
                        System.out.println("Creant enquesta amb preguntes de plantilla...");
                        System.out.println("Introdueix el títol de l'enquesta:");
                        String titolenq = d.s.nextLine();
                        System.out.println("Introdueix la descripció de l'enquesta:");
                        String descenq = d.s.nextLine();

                        ctrlDomini.crearEnquestaplantilla(titolenq, descenq, seleccio);
                        //MIRAR SI HI HA ALGUNA EXCEPCIÓ A TRACTAR
                        break;
                    case 4:
                        //esborrar enquesta
                        System.out.println("Selecciona el número de l'enquesta que vols borrar:");
                        //id.nom
                        /*
                        ArrayList<String> e = ctrlDomini.getEnquestesCreador();
                        if(e.isEmpty()) { // escriure per pantalla que no pot esborrar cap enquesta
                            }
                        for(String e1 : e) {
                            System.out.println(e1);
                        }
                        Scanner sc1 = new Scanner(System.in);
                        String num_enquesta = sc1.nextLine();
                        for(String e1 : e) {
                            if(e1.startsWith(num_enquesta)){
                                ctrlDomini.esborrarEnquesta(e1);
                                break;
                            }
                        }*/
                        //abans hi havia lo de dalt però ara esta en una funcio pq també ho haig de fer servir per exportar enquesta.
                        String e = usuariSeleccionaEnquesta();
                        ctrlDomini.esborrarEnquesta(e);
                        break;
                    case 5:
                        //importar enquesta
                        StringBuilder contingut = new StringBuilder();
                        String rutaFitxer = "src/dades.txt"; //CANVIAR LA RUTA AL FITXER QUE VULGUEM
                        try (BufferedReader br = new BufferedReader(new FileReader(rutaFitxer))) {
                            String linia;
                            while ((linia = br.readLine()) != null) {
                                contingut.append(linia).append("\n");
                            }
                        } catch (IOException ex) {
                            System.out.println("Error en llegir el fitxer: " + ex.getMessage());
                        }
                        String infoEnquesta = contingut.toString();

                        //stringToEnquesta a enquesta
                        ctrlDomini.importarEnquesta(infoEnquesta);
                        break;

                    case 6:
                        //exportar enquesta
                        System.out.println("Selecciona el número de l'enquesta que vols exportar:");
                        //enq = id.nom
                        String enq = usuariSeleccionaEnquesta();
                        ctrlDomini.exportarEnquesta(enq);
                        break;

                    case 7:
                        //modificar enquesta
                        break;
                    case 8:
                        //esborrar resposta
                        break;
                    case 9:
                        //importar resposta
                        break;
                    case 10:
                        //exportar resposta
                        break;
                    case 11:
                        //modificar resposta
                        break;
                    case 12:
                        // respondre enquesta

                        System.out.println("Mostrant enquestes a les quals pots respondre...");
                        List<EnquestaDTO> enquestes = ctrlDomini.getEnquestesQuePotRespondre();

                        if (enquestes.isEmpty()) {
                            System.out.println("No tens cap enquesta per respondre.");
                            break;
                        }

                        // Mostrar llista d'enquestes
                        for (int i = 0; i < enquestes.size(); i++) {
                            System.out.println((i + 1) + ". " + enquestes.get(i).getNom());
                        }

                        try {
                            // Llegim la selecció de l'usuari

                            System.out.print("Selecciona el número de l'enquesta: ");
                            //la s no deixa, com s'ha de fer
                            int seleccio1 = Integer.parseInt(d.s.nextLine().trim());
                            EnquestaDTO escollida1 = enquestes.get(seleccio1 - 1);

                            // Assignem l'enquesta com a actual
                            ctrlDomini.seleccionarEnquestaPerRespondre(escollida1.getId());
                            System.out.println("Has seleccionat: " + escollida1.getNom());

                            // --- Ara demanem les preguntes ---
                            List<PreguntaDTO> preguntes = ctrlDomini.getPreguntesDeEnquestaActual();

                            if (preguntes.isEmpty()) {
                                System.out.println("Aquesta enquesta no té preguntes.");
                                break;
                            }

                            // --- Bucle per respondre les preguntes ---
                            for (PreguntaDTO p : preguntes) {
                                // Marquem la pregunta actual al domini
                                ctrlDomini.seleccionarPregunta(p.getIdPregunta());

                                System.out.println("\n-----------------------------------");
                                System.out.println("Pregunta: " + p.getQuestion());
                                if (p.getOpcions() != null && !p.getOpcions().isEmpty()) {
                                    System.out.println("Opcions: " + String.join(", ", p.getOpcions()));
                                }
                                System.out.print("Resposta: ");

                                // Esperem la resposta de l'usuari
                                String respostaUsuari = d.s.nextLine();

                                // Creem un DTO per enviar la resposta
                                RespostaDTO respostaDTO = new RespostaDTO(
                                        p.getIdPregunta(),
                                        p.getTipus(),
                                        respostaUsuari,
                                        ctrlDomini.getUsuariActual().getUsername()
                                        //no estic segur de si es pot comunicar aixi, de moment ho deixo i si cal faig un altre dto de usuari
                                );

                                // Enviem la resposta al domini
                                ctrlDomini.respondrePregunta(respostaDTO);
                            }

                            System.out.println("\n Has respost totes les preguntes de l'enquesta.");

                        } catch (Exception exc) {
                            System.out.println("Selecció no vàlida.");
                        }

                        break;

                    case 13:
                        //analitzar enquestes
                        break;

                    case 14:
                        System.out.println("\n✅ Has respost totes les preguntes de l'enquesta.");
                }
            }
        }
    }

    private int paginaInicial() {
        System.out.println("Tria una opció:");
        System.out.println("0. Sortir");
        System.out.println("1. Crear usuari");
        System.out.println("2. Iniciar sessió");
        String line = s.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private Pair<String, String> introduirCredencials() {
        System.out.println("Introdueix el teu nom d'usuari:");
        String usuari = s.nextLine();
        System.out.println("Introdueix la teva contrasenya:");
        String contrasenya = s.nextLine();
        return new Pair<>(usuari, contrasenya);
    }

    private int funcionalitatsSistema() {
        System.out.println("Tria una opció:");
        System.out.println("1. Tancar sessió");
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
        System.out.println("14. Modificar permissos");
        String line = s.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static String usuariSeleccionaEnquesta(){
        ArrayList<String> e = ctrlDomini.getEnquestesCreador();
        if(e.isEmpty()) { // escriure per pantalla que no pot esborrar cap enquesta
        }
        for(String e1 : e) {
            System.out.println(e1);
        }
        Scanner s = new Scanner(System.in);
        String num_enquesta = s.nextLine();
        for(String e1 : e) {
            if(e1.startsWith(num_enquesta)){
                return e1;
            }
        }
        // tractar excepcio si no hi ha return
        return "";
    }

    public void crearPreguntes(){
        int cp;
        while((cp = codiPregunta()) != 0){
            System.out.println("Creant nova pregunta");
            System.out.println("--------------------");
            System.out.println("Introdueix la pregunta:");
            String pregunta = s.nextLine();
            System.out.println("Vols que la pregunta sigui obligatòria a l'enquesta?(yes/no)");
            String obligatori = s.nextLine();
            boolean ob = true;
            if(obligatori.equals("yes")){
                ob = true;
            }else if(obligatori.equals("no")){
                ob = false;
            }else{
                //cas que no ha posat ni yes ni no
                //fer saltar excepció dient que ha de introduir un correcte
            }
            switch(cp){
                case 1:
                    //pregunta numerica
                    ctrlDomini.crearPreguntaNumeric(pregunta, ob);
                    break;
                case 2:
                    //pregunta text
                    ctrlDomini.crearPreguntaText(pregunta, ob);
                    break;
                case 3:
                    //pregunta ordenada
                    break;
                case 4:
                    //pregunta no ordenada unica
                    break;
                case 5:
                    //pregunta no ordenada multiple
                    break;
                default:
                    //excepcio, ha inserit una cosa que no toca
            }
        }

    }

    public int codiPregunta(){
        System.out.println("Quin tipus vols afegir a l'enquesta?");
        System.out.println("0. No vull afegir més preguntes");
        System.out.println("1. Pregunta Numerica");
        System.out.println("2. Pregunta Text");
        System.out.println("3. Pregunta Ordenada");
        System.out.println("4. Pregunta No Ordenada Unica");
        System.out.println("5. Pregunta No Ordenada Multiple");
        String line = s.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }


}

