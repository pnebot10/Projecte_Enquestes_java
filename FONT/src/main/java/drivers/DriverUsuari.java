package drivers;

import Excepcions.ContrasenyaIncorrecte;
import Excepcions.UsuariJaExisteix;
import Excepcions.UsuariNoExisteix;
import controladors.CtrlDomini;
import domini.Pair;
import domini.Usuari;

import java.util.Scanner;


public class DriverUsuari {
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance();
    private Scanner s = new Scanner(System.in);


    public static void main(String[] args) {
        boolean sortir = false;
        int estat = 0;
        ctrlDomini.crearUsuari("admin","admin");
        DriverUsuari d = new DriverUsuari();
        boolean sessioIniciada = false;
        System.out.println("Driver Usuari");
        while (!sortir){
            while (!sessioIniciada) {
                switch (d.TriaUsuari()){
                    case 0:
                        sortir = true;
                        break;
                    case 1:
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
            while (sessioIniciada) {
                System.out.println("Has iniciat sessió correctament amb l'usuari " + ctrlDomini.getNomusuariActual());
                if (d.TancaSessio() == 0) {
                        sessioIniciada = false;
                }
                else System.out.println("Has d'introduir un nombre enter que correspongui a una opcio correcte");
            }

        }
    }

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

    private int TancaSessio() {
        System.out.println("0. Sortir");

        String line = s.nextLine();
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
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
}
