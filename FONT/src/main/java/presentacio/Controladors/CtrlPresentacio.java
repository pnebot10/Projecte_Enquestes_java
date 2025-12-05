package presentacio.Controladors;

import Excepcions.*;
import controladors.CtrlDomini;
import domini.AnalisiEnquesta;
import domini.Enquesta;
import dto.DTOconverter;
import dto.EnquestaDTO;
import dto.PreguntaDTO;

import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import domini.tipusRol;
import dto.RespostaDTO;

public class CtrlPresentacio {

    private CtrlVistaGestioUsuari ctrlVistaGestioUsuaris;
    private CtrlVistaMenu ctrlVistaMenu;
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance("src/main/java/persistencia/dades");
    private CtrlVistaRespostes ctrlVistaRespostes;
    private CtrlVistaEnquestes ctrlVistaEnquestes;
    private CtrlVistaModificarEnquesta ctrlVistaModificarEnquestaMenu;
    private CtrlVistaAssignarRol ctrlVistaAssignarRol;
    private CtrlVistaDesassignarRol ctrlVistaDesassignarRol;
    private CtrlVistaRespondrePregunta ctrlVistaRespondrePregunta;
    private CtrlVistaSeleccionarEnquestaResp ctrlVistaSeleccionarEnquestaResp;
    private CtrlVistaEsborrarResposta ctrlVistaEsborrarResposta;
    private CtrlVistaModificarResposta ctrlVistaModificarResposta;
    private CtrlVistaImportarResposta ctrlVistaImportarResposta;
    private CtrlVistaExportarResposta ctrlVistaExportarResposta;
    private CtrlVistaGestioAnalisis ctrlVistaGestioAnalisis;

    private static DTOconverter dtoConverter = DTOconverter.getInstance();

    public CtrlPresentacio() {
        this.ctrlVistaGestioUsuaris = new CtrlVistaGestioUsuari(this);
        this.ctrlVistaMenu = new CtrlVistaMenu(this);
        this.ctrlVistaRespostes = new CtrlVistaRespostes(this);
        this.ctrlVistaEnquestes = new CtrlVistaEnquestes(this);
        this.ctrlVistaModificarEnquestaMenu = new CtrlVistaModificarEnquesta(this, null, 0, null);
        this.ctrlVistaAssignarRol = new CtrlVistaAssignarRol(this, 0, null);
        this.ctrlVistaDesassignarRol = new CtrlVistaDesassignarRol(this, 0, null);
        this.ctrlVistaRespondrePregunta = new CtrlVistaRespondrePregunta(this);
        this.ctrlVistaSeleccionarEnquestaResp = new CtrlVistaSeleccionarEnquestaResp(this);
        this.ctrlVistaEsborrarResposta = new CtrlVistaEsborrarResposta(this);
        this.ctrlVistaModificarResposta = new CtrlVistaModificarResposta(this);
        this.ctrlVistaImportarResposta = new CtrlVistaImportarResposta(this);
        this.ctrlVistaExportarResposta = new CtrlVistaExportarResposta(this);
        this.ctrlVistaGestioAnalisis = new CtrlVistaGestioAnalisis(this);
    }

    /**
     * Inicia la aplicación mostrando la vista inicial.
     */
    public void arrancarAplicacion() {
        ctrlVistaGestioUsuaris.arrancar();
    }

    public void mostrarVistaMenu() {
        ctrlVistaGestioUsuaris.ocultar();
        ctrlVistaMenu.arrancar();
    }

    public void mostrarVistaPantInicial() {
        ctrlVistaGestioUsuaris.arrancar();
    }

    public void mostrarVistaEnquestes() {
        ctrlVistaMenu.ocultar();
    }

    public void mostrarVistaModificarEnquesta() {
        ctrlVistaEnquestes.arrancar();
    }

    public void mostrarVistaModificarEnquestaMenu(String nomenq, int idenquesta, String desc) {
        ctrlVistaEnquestes.ocultar();
        ctrlDomini.seleccionarEnquesta(idenquesta);
        ctrlVistaModificarEnquestaMenu.arrancar(nomenq, idenquesta, desc);
    }

    // Vista Respostes
    public void mostrarVistaRespostes() {
        ctrlVistaMenu.ocultar();
        ctrlVistaRespostes.arrancar();
    }

    public void mostrarVistaEsborrarResposta() {
        ctrlVistaRespostes.ocultar();
        ctrlVistaEsborrarResposta.arrancar();
    }

    public void mostrarVistaImportarResposta() {
        ctrlVistaRespostes.ocultar();
        ctrlVistaImportarResposta.arrancar();
    }

    public void mostrarVistaExportarResposta() {
        ctrlVistaRespostes.ocultar();
        ctrlVistaExportarResposta.arrancar();
    }

    public void mostrarVistaRespondrePregunta(int idenq, String nomenq) {
        ctrlVistaRespostes.ocultar();
        ctrlDomini.seleccionarEnquesta(idenq);
        ctrlVistaRespondrePregunta.arrancar();
    }

    public void mostrarVistaSeleccionarEnquestaRespondre() {
        ctrlVistaRespostes.ocultar();
        ctrlVistaSeleccionarEnquestaResp.arrancar();
    }

    public void mostrarVistaModificarResposta() {
        ctrlVistaRespostes.ocultar();
        ctrlVistaModificarResposta.arrancar();
    }

    //Vista analisi enquesta
    /**
     * Crida aquest mètode des del menú principal quan l'usuari vulgui
     * gestionar anàlisis d'enquestes.
     */
    public void mostrarVistaGestioAnalisis() {
        ctrlVistaMenu.ocultar();
        ctrlVistaGestioAnalisis.arrancar();
    }

    // =========================================================
    // Domini: usuaris i enquestes
    // =========================================================

    public void crearUsuari(String nomUsuari, String contrasenya) {
        ctrlDomini.crearUsuari(nomUsuari, contrasenya);
    }

    public void iniciarsessio(String nomUsuari, String contrasenya) {
        ctrlDomini.iniciarSessio(nomUsuari, contrasenya);
    }

    public void tancasessio() {
        ctrlDomini.tancarSessio();
    }

    public void crearenquestanova(String nom, String descripcio) {
        ctrlDomini.crearEnquestaBuida(nom, descripcio);
    }

    public void crearpregunta(String tipus, String textPregunta, ArrayList<String> opcions, boolean esObligatoria) {
        switch (tipus) {
            case "PreguntaText":
                try {
                    ctrlDomini.crearPreguntaText(textPregunta, esObligatoria);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "PreguntaNumerica":
                try {
                    ctrlDomini.crearPreguntaNumeric(textPregunta, esObligatoria);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "PreguntaOrdenada":
                try {
                    ctrlDomini.crearPreguntaOrdenada(textPregunta, esObligatoria, opcions);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "PreguntaNoOrdenadaUnica":
                try {
                    ctrlDomini.crearPreguntaNoOrdenadaUnica(textPregunta, esObligatoria, opcions);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "PreguntaNoOrdenadaMultiple":
                try {
                    ctrlDomini.crearPreguntaNoOrdenadaMultiple(textPregunta, esObligatoria, opcions);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                break;
        }
    }

    public List<EnquestaDTO> obtenirenquestesxrol(tipusRol trol) {
        return ctrlDomini.getEnquestesPerRol(trol);
    }

    public void exportarEnquesta(int id, String nomenq, String path, String nomfitxer) {
        try {
            ctrlDomini.seleccionarEnquesta(id);
            ctrlDomini.exportarEnquesta(id + "." + nomenq, path, nomfitxer);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
        JOptionPane.showMessageDialog(
                null,
                "S'ha exportat correctament l'enquesta \"" + nomenq + "\" a \"" + path + nomfitxer + "\"",
                "Enquesta creada",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void importarEnquesta(File fitxer) throws NoExisteixTipusPregunta, IllegalArgumentException,
            PreguntaIncompleta, PreguntaJaExisteix, IOException {
        String contingut = "";

        BufferedReader br = new BufferedReader(new FileReader(fitxer));
        contingut = br.readLine();

        if (contingut == null) {
            contingut = "";
        }

        Enquesta e = ctrlDomini.importarEnquesta(contingut);
        JOptionPane.showMessageDialog(
                null,
                "S'ha importat correctament l'enquesta \"" +  e.getNom() + "\"",
                "Enquesta importada correctemant",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void esborrarenquesta(String nomenq, int id) {
        ctrlDomini.seleccionarEnquesta(id);
        ctrlDomini.esborrarEnquesta(id + "." + nomenq);
        JOptionPane.showMessageDialog(
                null,
                "S'ha esborrat l'enquesta \"" + nomenq + "\" correctament.",
                "Enquesta esborrada",
                JOptionPane.INFORMATION_MESSAGE
        );
        ctrlVistaEnquestes.ocultar();
        mostrarVistaModificarEnquesta();

    }

    public List<PreguntaDTO> getPreguntesDeEnquestaActual() {
        return ctrlDomini.getPreguntesDeEnquestaActual();
    }

    public void esborrarpregunta(String question, int idpreg) {
        ctrlDomini.esborrarPregunta(question, idpreg);
    }

    public void modificarTitol(String titol) {
        ctrlDomini.setTitol(titol);
    }

    public void modificarDesc(String desc) {
        ctrlDomini.setDescripcio(desc);
    }

    public void assignarRol(String username, String rolSeleccionat, int enquestaId) {
        tipusRol trol = null;
        if (rolSeleccionat.equals("RESPONENT")) {
            trol = tipusRol.RESPONENT;
        } else if (rolSeleccionat.equals("MODIFICADOR")) {
            trol = tipusRol.MODIFICADOR;
        }
        Enquesta e = ctrlDomini.getEnquestaActual();
        ctrlDomini.assignarRol(username,trol,dtoConverter.atributsEnquestaToDTO(e));
    }

    public void desassignarRol(String username, String rolSeleccionat, int enquestaId) {
        tipusRol trol = null;
        if (rolSeleccionat.equals("RESPONENT")) {
            trol = tipusRol.RESPONENT;
        } else if (rolSeleccionat.equals("MODIFICADOR")) {
            trol = tipusRol.MODIFICADOR;
        }
        Enquesta e = ctrlDomini.getEnquestaActual();
        ctrlDomini.desassignarRol(username,trol,dtoConverter.atributsEnquestaToDTO(e));
    }

    // =========================================================
    // Respostes
    // =========================================================
    public void registrarResposta(int idPregunta, String tipus, String resp) {
        ctrlDomini.seleccionarPregunta(idPregunta);
        RespostaDTO res = new RespostaDTO(idPregunta, tipus, resp);
        ctrlDomini.respondrePregunta(res);
    }

    public void finalitzarSessioResposta() {
        ctrlVistaRespondrePregunta.ocultar();
        mostrarVistaRespostes();
    }

    public void esborrarResposta(int idPregunta) throws IllegalArgumentException {
        ctrlDomini.seleccionarPregunta(idPregunta);
        ctrlDomini.eliminarRespostaActual();
    }

    public void modificarResposta(int idPregunta, String answer) throws NumberFormatException, FormatRespostaIncorrecte {
        ctrlDomini.seleccionarPregunta(idPregunta);
        ctrlDomini.modificarResposta(answer);
    }

    public void importarResposta(File fitxer) throws FormatRespostaIncorrecte, NumberFormatException,
            PreguntaNoExisteix, IOException {
        String contingut = "";

        BufferedReader br = new BufferedReader(new FileReader(fitxer));
        contingut = br.readLine();

        if (contingut == null) {
            contingut = "";
        }

        ctrlDomini.importarRespostes(contingut);
    }

    public void exportarResposta(String ruta, String nomF) throws IOException {
        ctrlDomini.exportarRespostes(ruta, nomF);
    }

    public void assignarEnquestaActual(int idenquesta) {
        ctrlDomini.seleccionarEnquesta(idenquesta);
    }

    // =========================================================
    // Anàlisi (domini) – usat per CtrlVistaGestioAnalisis
    // =========================================================
    public void crearclustering(int idEnquestaActual, String tipusDistancia, String tipusAnalisi, Integer numClusters) {
        ctrlDomini.seleccionarEnquesta(idEnquestaActual);
        switch (tipusDistancia) {
            case "distancia euclediana":
                ctrlDomini.setKMeansDistanciaEuclidea();
                break;
            case "distancia manhattan":
                ctrlDomini.setKMeansDistanciaManhattan();
                break;
        }
        switch (tipusAnalisi) {
            case "nombre de clusters específic":
                ctrlDomini.analitzaEnquestaAmbKClusters(numClusters);
                break;
            case "nombre optim de clusters":
                ctrlDomini.analitzaEnquesta();
                break;
            case "nombre de clusters amb millor qualitat":
                ctrlDomini.analitzaEnquestaMaximaQualitat();
                break;
            default:
                System.out.println("Selecció d'analisi no válida.");
                break;
        }
    }

    public List<List<String>> obtenirMembresXCluster() {
        return ctrlDomini.obtenirMembresXCluster();
    }

    public List<List<String>> obtenirPerfilsXCluster() {
        return ctrlDomini.obtenirPerfilsXCluster();
    }

    public List<String> representantsXCluster() {
        return ctrlDomini.representantsXCluster();
    }

    public double qualitatClustering() {
        return ctrlDomini.qualitatClustering();
    }

    // Aquest mètode el segueix necessitant la nova vista d'anàlisi
    public AnalisiEnquesta getAnalisiEnquestaActual() {
        return ctrlDomini.getAnalisiEnquestaActual();
    }

    public ArrayList<EnquestaDTO> getPlantillesUsuari() throws NoTeCapPlantilla {
        return ctrlDomini.getPlantillesUsuari();
    }

    public void crearEnquestaplantilla(int idPlantilla) {
        Enquesta novaEnquesta = ctrlDomini.crearEnquestaplantilla(idPlantilla);
        ctrlDomini.seleccionarEnquesta(novaEnquesta.getId());
        JOptionPane.showMessageDialog(
                null,
                "S'ha creat l'enquesta \"" + novaEnquesta.getNom() + "\" correctament.",
                "Enquesta creada",
                JOptionPane.INFORMATION_MESSAGE
        );
        ctrlVistaEnquestes.ocultar();
        ctrlVistaEnquestes.arrancar();
    }

}
