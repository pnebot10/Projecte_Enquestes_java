package presentacio.Controladors; // Asumimos que el controlador central está en 'presentacio'
import Excepcions.FormatRespostaIncorrecte;
import Excepcions.PreguntaNoExisteix;
import controladors.CtrlDomini; // Nuevo: Importamos el controlador de Dominio
import domini.AnalisiEnquesta;
import domini.Enquesta;
import dto.EnquestaDTO;
import dto.PreguntaDTO;

import javax.swing.JOptionPane; // Necesario para los diálogos de simulación
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import domini.tipusRol;
import dto.RespostaDTO;

public class CtrlPresentacio {

    // Referencias a todos los controladores de vista
    // Estandarizamos el nombre de la variable para que coincida con la clase y el estilo de Java
    private CtrlVistaPantInicial ctrlVistaPantInicial;
    private CtrlVistaInformacio ctrlVistaInformacio;
    private CtrlVistaCrearUsuari ctrlVistaCrearUsuari;
    private static CtrlDomini ctrlDomini = CtrlDomini.getInstance(); // Nuevo: Referencia al controlador de Dominio
    private CtrlVistaIniciarSessio ctrlVistaIniciarSessio;
    private CtrlVistaMenu ctrlVistaMenu;
    private CtrlVistaEnquestes ctrlVistaEnquestes;
    private CtrlVistaRespostes ctrlVistaRespostes;
    //private CtrlVistaModificarResposta ctrlVistaModificarResposta;
    private CtrlVistaCrearEnquesta ctrlVistaCrearEnquesta;
    private CtrlVistaAssignarNomEnquesta ctrlVistaAssignarNomEnquesta;
    private CtrlVistaCrearPregunta ctrlVistaCrearPregunta;
    private CtrlVistaModificarEnquesta ctrlVistaModificarEnquesta;
    private CtrlVistaExportarEnquesta ctrlVistaExportarEnquesta;
    private CtrlVistaEsborrarEnquesta ctrlVistaEsborrarEnquesta;
    private CtrlVistaModificarEnquestaMenu ctrlVistaModificarEnquestaMenu;
    private CtrlVistaEsborrarPregunta ctrlVistaEsborrarPregunta;
    private CtrlVistaCanviarTitol ctrlVistaCanviarTitol;
    private CtrlVistaCanviarDescripcio ctrlVistaCanviarDescripcio;
    private CtrlVistaAssignarRol ctrlVistaAssignarRol;
    private CtrlVistaDesassignarRol ctrlVistaDesassignarRol;
    private CtrlVistaRespondrePregunta ctrlVistaRespondrePregunta;
    private CtrlVistaSeleccionarEnquestaResp ctrlVistaSeleccionarEnquestaResp;
    private CtrlVistaEsborrarResposta ctrlVistaEsborrarResposta;
    private CtrlVistaModificarResposta ctrlVistaModificarResposta;
    private CtrlVistaImportarResposta ctrlVistaImportarResposta;
    private CtrlVistaExportarResposta ctrlVistaExportarResposta;
    private CtrlVistaMenuAnalisi ctrlVistaMenuAnalisi;
    private CtrlVistaSeleccionarEnquestaAnalitzar ctrlVistaSeleccionarEnquestaAnalitzar;
    private CtrlVistaCrearAnalisi ctrlVistaCrearAnalisi;
    private CtrlVistaMostrarAnalisi ctrlVistaMostrarAnalisi;

    public CtrlPresentacio() {
        // Inicializar todos los controladores de vista
        // Creamos la instancia, pasándole una referencia de sí mismo (this)
        //this.ctrlDomini = new CtrlDomini(); // Nuevo: Inicializar el controlador de Dominio
        this.ctrlVistaPantInicial = new CtrlVistaPantInicial(this);
        this.ctrlVistaInformacio = new CtrlVistaInformacio(this);
        this.ctrlVistaCrearUsuari = new CtrlVistaCrearUsuari(this);
        this.ctrlVistaIniciarSessio = new CtrlVistaIniciarSessio(this);
        this.ctrlVistaMenu = new CtrlVistaMenu(this);
        this.ctrlVistaRespostes = new CtrlVistaRespostes(this);
        //this.ctrlVistaModificarResposta = new CtrlVistaModificarResposta(this);
        this.ctrlVistaEnquestes = new CtrlVistaEnquestes(this);
        this.ctrlVistaCrearEnquesta = new CtrlVistaCrearEnquesta(this);
        this.ctrlVistaAssignarNomEnquesta = new CtrlVistaAssignarNomEnquesta(this);
        this.ctrlVistaCrearPregunta = new CtrlVistaCrearPregunta(this);
        this.ctrlVistaModificarEnquesta = new CtrlVistaModificarEnquesta(this);
        this.ctrlVistaExportarEnquesta = new CtrlVistaExportarEnquesta(this);
        this.ctrlVistaEsborrarEnquesta = new CtrlVistaEsborrarEnquesta(this);
        this.ctrlVistaModificarEnquestaMenu = new CtrlVistaModificarEnquestaMenu(this,null, 0);
        this.ctrlVistaEsborrarPregunta = new CtrlVistaEsborrarPregunta(this, null, 0);
        this.ctrlVistaCanviarTitol = new CtrlVistaCanviarTitol(this,0,null);
        this.ctrlVistaCanviarDescripcio = new CtrlVistaCanviarDescripcio(this,0,null,null);
        this.ctrlVistaAssignarRol = new CtrlVistaAssignarRol(this,0,null);
        this.ctrlVistaDesassignarRol = new CtrlVistaDesassignarRol(this,0,null);
        this.ctrlVistaRespondrePregunta = new CtrlVistaRespondrePregunta(this);
        this.ctrlVistaSeleccionarEnquestaResp = new CtrlVistaSeleccionarEnquestaResp(this);
        this.ctrlVistaEsborrarResposta = new CtrlVistaEsborrarResposta(this);
        this.ctrlVistaModificarResposta = new CtrlVistaModificarResposta(this);
        this.ctrlVistaImportarResposta = new CtrlVistaImportarResposta(this);
        this.ctrlVistaExportarResposta = new CtrlVistaExportarResposta(this);
        this.ctrlVistaMenuAnalisi = new CtrlVistaMenuAnalisi(this);
        this.ctrlVistaSeleccionarEnquestaAnalitzar = new CtrlVistaSeleccionarEnquestaAnalitzar(this);
        this. ctrlVistaCrearAnalisi = new CtrlVistaCrearAnalisi(this, 0, null);
        this.ctrlVistaMostrarAnalisi = new CtrlVistaMostrarAnalisi(this, null);
    }

    /**
     * Inicia la aplicación mostrando la vista inicial.
     */
    public void arrancarAplicacion() {
        // Delega la responsabilidad de arrancar la vista a su controlador específico
        ctrlVistaPantInicial.arrancar();
    }

    public void mostrarVistaPantInicial() {
        // Si la vista inicial ya está arrancada, simplemente hazla visible.
        // Para simplificar, simplemente la volvemos a arrancar.
        ctrlVistaPantInicial.arrancar();
    }
    public void mostrarVistaInformacio() {
        ctrlVistaPantInicial.ocultar();
        ctrlVistaInformacio.arrancar(); // <-- Arrancar el nuevo controlador
    }
    public void mostrarVistaMenu() {
        ctrlVistaIniciarSessio.ocultar();
        ctrlVistaMenu.arrancar();
    }
    // -----------------------------------------------------------------
    // Métodos de Navegación (Transiciones entre Vistas)
    // -----------------------------------------------------------------

    public void mostrarVistaLogin() {
        // 1. Ocultar la vista actual
        ctrlVistaPantInicial.ocultar(); // Usamos la variable corregida

        // 2. Arrancar la nueva vista (Simulación)
        // Lógica real: ctrlVistaLogin.arrancar();

        // Devolvemos la vista inicial para simular, ya que la vista de Login no está implementada
        ctrlVistaIniciarSessio.arrancar();
    }

    public void mostrarVistaCrearUsuari() {
        // 1. Ocultar la vista actual
        ctrlVistaPantInicial.ocultar(); // Usamos la variable corregida

        // 2. Arrancar la nueva vista (Simulación)
        ctrlVistaCrearUsuari.arrancar();
    }
    public void mostrarVistaEnquestes() {
        ctrlVistaMenu.ocultar();
        ctrlVistaEnquestes.arrancar();
    }

    public void mostrarVistaCrearEnquesta() {
        ctrlVistaEnquestes.ocultar();
        ctrlVistaCrearEnquesta.arrancar();
    }

    public void mostrarVistaAssignarNomEnquesta() {
        ctrlVistaCrearEnquesta.ocultar();
        ctrlVistaAssignarNomEnquesta.arrancar();
    }

    public void mostrarVistaCrearPregunta() {
        ctrlVistaCrearEnquesta.ocultar();
        ctrlVistaCrearPregunta.arrancar();

    }
    public void mostrarVistaModificarEnquesta() {
        ctrlVistaEnquestes.ocultar();
        ctrlVistaModificarEnquesta.arrancar();
    }
    public void mostrarVistaExportarEnquesta() {
        ctrlVistaEnquestes.ocultar();
        ctrlVistaExportarEnquesta.arrancar();
    }

    public void mostrarVistaEsborrarEnquesta() {
        ctrlVistaEnquestes.ocultar();
        ctrlVistaEsborrarEnquesta.arrancar();
    }
    public void  mostrarVistaModificarEnquestaMenu(String nomenq, int idenquesta) {
        ctrlVistaModificarEnquesta.ocultar();
        ctrlDomini.seleccionarEnquesta(idenquesta);
        ctrlVistaModificarEnquestaMenu.arrancar(nomenq,idenquesta);
    }
    public void mostrarVistaEsborrarPregunta(String nomenq, int idenquesta) {
        ctrlVistaModificarEnquestaMenu.ocultar();
        ctrlDomini.seleccionarEnquesta(idenquesta);
        ctrlVistaEsborrarPregunta.arrancar(nomenq, idenquesta);
    }
    public void mostrarVistaCanviarTitol(String nomenq, int idenquesta) {
        ctrlVistaModificarEnquestaMenu.ocultar();
        ctrlDomini.seleccionarEnquesta(idenquesta);
        ctrlVistaCanviarTitol.arrancar(nomenq,idenquesta);
    }
    public void mostrarVistaCanviarDescripcio(String nomenq, int idenquesta) {
        ctrlVistaModificarEnquestaMenu.ocultar();
        ctrlDomini.seleccionarEnquesta(idenquesta);
        ctrlVistaCanviarDescripcio.arrancar(nomenq,idenquesta);
    }

    public void mostrarVistaAssignarRol(String nomenq, int idenquesta) {
        ctrlVistaModificarEnquestaMenu.ocultar();
        ctrlDomini.seleccionarEnquesta(idenquesta);
        ctrlVistaAssignarRol.arrancar(nomenq,idenquesta);
    }

    public void mostrarVistaDesassignarRol(String nomenq, int idenquesta) {
        ctrlVistaModificarEnquestaMenu.ocultar();
        ctrlDomini.seleccionarEnquesta(idenquesta);
        ctrlVistaDesassignarRol.arrancar(nomenq,idenquesta);
    }

    //Vista Respostes
    public void mostrarVistaRespostes(){
        ctrlVistaMenu.ocultar();
        ctrlVistaRespostes.arrancar();
    }
    public void mostrarVistaEsborrarResposta() {
        ctrlVistaRespostes.ocultar();
        ctrlVistaEsborrarResposta.arrancar();
    }

    public void mostrarVistaImportarResposta(){
        ctrlVistaRespostes.ocultar();
        ctrlVistaImportarResposta.arrancar();
    }
    public void mostrarVistaExportarResposta(){
        ctrlVistaRespostes.ocultar();
        ctrlVistaExportarResposta.arrancar();
    }
    public void mostrarVistaRespondrePregunta(int idenq,String nomenq) {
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
    public void mostrarVistaMenuAnalisi() {
        ctrlVistaMenu.ocultar();
        ctrlVistaMenuAnalisi.arrancar();
    }
    public void mostrarVistaSeleccionarEnquestaAnalitzar() {
        ctrlVistaMenuAnalisi.ocultar();
        ctrlVistaSeleccionarEnquestaAnalitzar.arrancar(1);
    }
    public void mostrarVistaSeleccionarEnquestajaAnalitzada() {
        ctrlVistaMenuAnalisi.ocultar();
        ctrlVistaSeleccionarEnquestaAnalitzar.arrancar(0);
    }

    public void mostarVistaCrearAnalisi(int idenquesta, String nomenq) {
        ctrlVistaCrearAnalisi.arrancar(nomenq,idenquesta);
    }

    public void mostrarVistaMostrarAnalisi(String nomenq, int idenquesta) {
        ctrlVistaCrearAnalisi.ocultar();
        ctrlVistaMostrarAnalisi.arrancar(nomenq);
    }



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

    public void crearpregunta (String tipus, String textPregunta, ArrayList<String> opcions, boolean esObligatoria) {
        switch (tipus) {
            case "PreguntaText":
                try{
                    ctrlDomini.crearPreguntaText(textPregunta,esObligatoria);
                }
                catch(Exception e){
                    JOptionPane.showMessageDialog(null,e.getMessage(),"ERROR",JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "PreguntaNumerica" :
                try{
                    ctrlDomini.crearPreguntaNumeric(textPregunta,esObligatoria);
                }
                catch(Exception e){
                    JOptionPane.showMessageDialog(null,e.getMessage(),"ERROR",JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "PreguntaOrdenada":
                try{
                    ctrlDomini.crearPreguntaOrdenada(textPregunta,esObligatoria,opcions);
                }
                catch(Exception e){
                    JOptionPane.showMessageDialog(null,e.getMessage(),"ERROR",JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "PreguntaNoOrdenadaUnica":
                try{
                    ctrlDomini.crearPreguntaNoOrdenadaUnica(textPregunta,esObligatoria,opcions);
                }
                catch(Exception e){
                    JOptionPane.showMessageDialog(null,e.getMessage(),"ERROR",JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "PreguntaNoOrdenadaMultiple":
                try{
                    ctrlDomini.crearPreguntaNoOrdenadaMultiple(textPregunta,esObligatoria,opcions);
                }
                catch(Exception e){
                    JOptionPane.showMessageDialog(null,e.getMessage(),"ERROR",JOptionPane.ERROR_MESSAGE);
                }
                break;
        }
    }
    public List<EnquestaDTO> obtenirenquestesxrol(tipusRol trol) {
        List <EnquestaDTO> x = ctrlDomini.getEnquestesPerRol(trol);
        return x;
    }
    public void exportarEnquesta(int id,String nomenq, String path, String nomfitxer) {
        try {
            ctrlDomini.seleccionarEnquesta(id);
            ctrlDomini.exportarEnquesta(id + "." + nomenq,path, nomfitxer);

        }catch(Exception e){
            JOptionPane.showMessageDialog(null,e.getMessage(),"ERROR",JOptionPane.ERROR_MESSAGE);
        }
    }
    public void esborrarenquesta(String nomenq,int id) {
        ctrlDomini.esborrarEnquesta(id + "."+ nomenq);
        ctrlVistaEsborrarEnquesta.ocultar();
        mostrarVistaEnquestes();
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
        if (rolSeleccionat.equals("RESPONENT")) {trol = tipusRol.RESPONENT;}
        else if (rolSeleccionat.equals("MODIFICADOR")) {trol = tipusRol.MODIFICADOR;}
        Enquesta e = ctrlDomini.getEnquestaActual();
        EnquestaDTO edto = new EnquestaDTO(e.getId(), e.getNom(), e.getDesc());
        ctrlDomini.assignarRol(username,trol,edto);
    }

    public void desassignarRol(String username, String rolSeleccionat, int enquestaId) {
        tipusRol trol = null;
        if (rolSeleccionat.equals("RESPONENT")) {trol = tipusRol.RESPONENT;}
        else if (rolSeleccionat.equals("MODIFICADOR")) {trol = tipusRol.MODIFICADOR;}
        Enquesta e = ctrlDomini.getEnquestaActual();
        EnquestaDTO edto = new EnquestaDTO(e.getId(), e.getNom(), e.getDesc());
        ctrlDomini.desassignarRol(username,trol,edto);
    }


    public void registrarResposta(int idPregunta, String tipus, String resp) {
        ctrlDomini.seleccionarPregunta(idPregunta);
        RespostaDTO res = new RespostaDTO(idPregunta, tipus, resp);
        ctrlDomini.respondrePregunta(res);
    }

    public void finalitzarSessioResposta() {
        ctrlVistaRespondrePregunta.ocultar();
        mostrarVistaRespostes();
    }
    public void esborrarResposta(int idPregunta)throws IllegalArgumentException{

        ctrlDomini.seleccionarPregunta(idPregunta);

        ctrlDomini.eliminarRespostaActual();

    }
    public void modificarResposta(int idPregunta, String answer)throws NumberFormatException, FormatRespostaIncorrecte{
        ctrlDomini.seleccionarPregunta(idPregunta);

        ctrlDomini.modificarResposta(answer);
    }
    public void importarResposta(File fitxer) throws FormatRespostaIncorrecte, NumberFormatException, PreguntaNoExisteix, IOException {
        String contingut = "";

        BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(fitxer));

            // LLegim la línia (el format acordat és tot en una línia)
            contingut = br.readLine();

            if (contingut == null) {
                contingut = ""; // Per evitar nulls si el fitxer fos buit
            }

            ctrlDomini.importarRespostes(contingut);

    }
    public void exportarResposta(String ruta, String nomF)throws IOException {
        ctrlDomini.exportarRespostes(ruta, nomF);
    }
    public void assignarEnquestaActual(int idenquesta){

        ctrlDomini.seleccionarEnquesta(idenquesta);

    }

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
                System.out.println("Selecció d'analisi no valid.");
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

    /*public void getAnalisiFet(int enquestaId) {
        ctrlDomini.seleccionarEnquesta(enquestaId);
        AnalisiEnquesta analisiEnquesta = ctrlDomini.getAnalisiEnquestaActual();
    }*/

    public void comprovarAnalisi(int enquestaId) {
        ctrlDomini.seleccionarEnquesta(enquestaId);
        AnalisiEnquesta act = ctrlDomini.getAnalisiEnquestaActual();
        if (act == null) {
            JOptionPane.showMessageDialog(null,"L'enquesta no te cap analisi fet");

        }
        else {
            ctrlVistaMostrarAnalisi.arrancar(ctrlDomini.getEnquestaActual().getNom());
        }
    }
}
