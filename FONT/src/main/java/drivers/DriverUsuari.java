package drivers;

import Excepcions.ContrasenyaIncorrecte;
import Excepcions.UsuariJaExisteix;
import Excepcions.UsuariNoExisteix;
import controladors.CtrlDomini;
import domini.Pair;

import java.io.IOException;
import java.util.Scanner;

/**
 * Aquest Driver serveix per poder provar les funcionalitats d'iniciar sessio i crear usuaris utilitzant la terminal,
 * ja que permet executar els diferents mètodes de la capa de domini.
 */

public class DriverUsuari {
    /**Instància del controlador de domini, per poder cridar els metodes*/
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance("src/main/java/persistencia/dades");
    /**Scanner per llegir les entrades de la terminal*/
    private Scanner s = new Scanner(System.in);


    public static void main(String[] args) {
        boolean sortir = false;
        int estat = 0;
        ctrlDomini.crearUsuari("admin","admin");
        DriverUsuari d = new DriverUsuari();
        boolean sessioIniciada = false;

        System.out.println("BENVINGUT A EnQ - ANALITZADOR D'ENQUESTES");
        System.out.println("-------------------------------");

        while (!sortir){
            while (!sessioIniciada && !sortir) {
                switch (d.TriaUsuari()){
                    case 0:
                        System.out.println("TANCANT");
                        sortir = true;
                        break;
                    case 1:
                        System.out.println("Creant nou usuari...");
                        System.out.println("---------------------------");
                        try {
                            Pair<String, String> c = d.introduirCredencials();
                            ctrlDomini.crearUsuari(c.getFirst(), c.getSecond());
                        }catch(UsuariJaExisteix e) {
                            System.out.println(e.getMessage());
                        }catch(IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }catch(Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 2:
                        System.out.println("Iniciant sessio...");
                        System.out.println("---------------------------");
                        try {
                            Pair<String, String> credencials = d.introduirCredencials();
                            ctrlDomini.iniciarSessio(credencials.getFirst(), credencials.getSecond());
                            System.out.println("Sessio iniciada correctament amb: " + credencials.getFirst() + "\n");
                            sessioIniciada = true;
                        }
                        catch (ContrasenyaIncorrecte | IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                        catch(UsuariJaExisteix | UsuariNoExisteix e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    default:
                        System.out.println("Has d'introduir un nombre enter que correspongui a una opcio correcte");
                }

            }
            while (sessioIniciada) {
                System.out.println("Has iniciat sessio correctament amb l'usuari " + ctrlDomini.getNomusuariActual());
                if (d.TancaSessio() == 0) {
                    sessioIniciada = false;
                }
                else System.out.println("Has d'introduir un nombre enter que correspongui a una opcio correcte");
            }

        }
    }
    /**
     Mostra el menu inicial i retorna la seleccio de l'usuari

     @return integer amb la opcio triada per l'usuari
     */
    private int TriaUsuari() {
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
     * Tanca la sessio
     * @return retorna -1 quan s'ha tancat la sessio
     */
    private int TancaSessio() {
        System.out.println("0. Sortir");

        String line = s.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Agrupa les credencials per iniciar sessio o crear usuari
     * @return pair de strings amb el username i la contrasenya introduida
     * @throws IllegalArgumentException si s'introdueix una entrada invalida
     */
    private Pair<String, String> introduirCredencials() throws IllegalArgumentException {
        System.out.println("Introdueix el teu nom d'usuari:");
        String usuari = s.nextLine().trim();
        System.out.println("Introdueix la teva contrasenya:");
        String contrasenya = s.nextLine();
        if (contrasenya.isBlank() || usuari.isBlank()) {
            throw new IllegalArgumentException("El nom d'usuari o la contrassenya no poden estar buits.");
        }
        return new Pair<>(usuari, contrasenya);
    }
}