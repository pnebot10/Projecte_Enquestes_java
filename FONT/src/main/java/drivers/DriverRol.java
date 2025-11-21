package drivers;

import Excepcions.*;
import controladors.CtrlDomini;
import domini.tipusRol;
import dto.EnquestaDTO;


import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import domini.*;
import persistencia.CtrlPersistencia;
/**
 * Aquest Driver serveix per poder provar les funcionalitats d'assignar i desassignar Rols utilitzant la terminal,
 * ja que permet executar els diferents mètodes de la capa de domini.
 */

public class DriverRol {
    /**Instància del controlador de domini, per poder cridar els metodes*/
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance();
    /**Instància del controlador de persistència, per poder cridar els metodes*/
    private static CtrlPersistencia ctrlPersistencia = CtrlPersistencia.getInstance();
    /**Scanner per llegir les entrades de la terminal*/
    private Scanner s = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        DriverRol d = new DriverRol();
        //per assignar rols a una enquesta haig de ser el creador d'aquesta enquesta
        //PRE: ha d'exisitir un usu
        ctrlDomini.crearUsuari("admin", "admin");
        ctrlDomini.crearUsuari("us1", "us1");
        ctrlDomini.crearUsuari("us2", "us2");

        ctrlDomini.iniciarSessio("admin", "admin");
        //creo una enquesta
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

        //assignem un rol a us1 perque es pugui testejar el dessassignar rol
        EnquestaDTO enq = new EnquestaDTO(enq1.getId(),enq1.getNom(), enq1.getDesc(), enq1.getCreador());
        ctrlDomini.assignarRol("us1", tipusRol.RESPONENT, enq);

        System.out.println("BENVINGUT A EnQ - ANALITZADOR D'ENQUESTES");
        System.out.println("-------------------------------");

        int eleccioRol = 0;
        EnquestaDTO modrol = new EnquestaDTO();
        while(true) {
            try {
                modrol = usuariSeleccionaEnquesta(tipusRol.CREADOR);
                if(modrol == null) break;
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
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 2:
                        try {
                            System.out.print("Introdueix l'usuari que vols desassignar-li un rol:\n");
                            String usuaridesassig = d.s.nextLine().trim();
                            tipusRol rolSeleccionat = d.seleccioRol();
                            ctrlDomini.desassignarRol(usuaridesassig,rolSeleccionat, modrol);
                            System.out.print("S'ha desasignat correctament el rol\n");
                            String infoRols = ctrlPersistencia.getUsuari(usuaridesassig).rolsUsuariToString();
                            System.out.println(infoRols);
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    default:
                        System.out.println("Seleccio d'analisi no valid.");
                        break;
                }
            } catch (NoTeCapEnquesta en) {
                System.out.println(en.getMessage());
            } catch (IllegalArgumentException en) {
                System.out.println(en.getMessage());
            }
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
        System.out.println("Selecciona el numero de l'enquesta on vols modificar els rols:");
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
     * Permet a l'usuari seleccionar un tipus de rol que vol assignar o desassignar.
     * @return El tipus de rol seleccionat (RESPONENT o MODIFICADOR).
     * @throws IllegalArgumentException Si s'introdueix una opció invàlida.
     */
    public tipusRol seleccioRol() throws IllegalArgumentException{
        System.out.println("Escull quin rol vols modificar:");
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
