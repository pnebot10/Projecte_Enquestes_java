package drivers;
import controladors.*;
import java.util.*;
import domini.*;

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
        boolean sortir = false;
        boolean sessioIniciada = false;
        int estat = 0;
        System.out.println("BENVINGUT A GESTIONAR ENQUESTES");
        System.out.println("-------------------------------");

        while (!sortir) {
            while(!sessioIniciada && !sortir) {
                switch (paginaInicial()) {
                    case 0:
                        //sortir
                        sortir = true;
                        sessioIniciada = false;
                        break;
                    case 1:
                        //crear usuari
                        Pair<String, String> c = introduirCredencials();
                        ctrlDomini.crearUsuari(c.getFirst(), c.getSecond());
                        //TRACTAR EXCEPCIONS AQUI
                    case 2:
                        //iniciar sessio
                        Pair<String, String> credencials = introduirCredencials();
                        ctrlDomini.iniciarSessio(credencials.getFirst(), credencials.getSecond());
                        //TRACTAR EXCEPCIONS AQUI
                        sessioIniciada = true; //s'haurà de canviar pq hi poden haver excepcions
                        break;
                }
            }

            //Un cop iniciada la sessió, es podrà accedir a les funcionalitats del sistema
            if(sessioIniciada && !sortir) {
                switch (funcionalitatsSistema()) {
                    case 1:
                        //tancar sessió
                        ctrlDomini.tancarSessio();
                        sessioIniciada = false;
                        break;
                    case 2:
                        //crear enquesta nova
                        Scanner sc = new Scanner(System.in);
                        System.out.println("Creant enquesta nova...");
                        System.out.println("Introdueix el títol de l'enquesta:");
                        String titol = sc.nextLine();
                        System.out.println("Introdueix la descripció de l'enquesta:");
                        String desc = sc.nextLine();
                        ctrlDomini.crearEnquesta(titol, desc);
                        //MIRAR SI HI HA ALGUNA EXCEPCIÓ A TRACTAR
                        break;
                    case 3:
                        //crear enquesta plantilla
                        break;
                }
            }

        }



    }

    private int paginaInicial() {
        System.out.println("Tria una opció:");
        System.out.println("0. Sortir");
        System.out.println("1. Iniciar sessió");
        System.out.println("2. Crear usuari");
       return (s.nextInt());
    }

    private Pair<String, String> introduirCredencials() {
        System.out.println("Introdueix el teu nom d'usuari:");
        String usuari = s.nextLine();
        System.out.println("Introdueix la teva contrasenya:");
        String contrasenya = s.nextLine();
        return new Pair<>(usuari, contrasenya);
    }

    private int funcionalitatsSistema() {

    }


}

