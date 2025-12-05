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

    private CtrlVistaGestioAnalisis ctrlVistaGestioAnalisis;

    private static DTOconverter dtoConverter = DTOconverter.getInstance();


    /**

     Constructor. Inicialitza tots els controladors de vista (CtrlVistaGestioUsuari,

     CtrlVistaMenu, CtrlVistaRespostes, CtrlVistaEnquestes, CtrlVistaModificarEnquestaMenu,

     CtrlVistaGestioAnalisis).
     */
    public CtrlPresentacio() {
        this.ctrlVistaGestioUsuaris = new CtrlVistaGestioUsuari(this);
        this.ctrlVistaMenu = new CtrlVistaMenu(this);
        this.ctrlVistaRespostes = new CtrlVistaRespostes(this);
        this.ctrlVistaEnquestes = new CtrlVistaEnquestes(this);
        this.ctrlVistaModificarEnquestaMenu = new CtrlVistaModificarEnquesta(this, null, 0, null);

        this.ctrlVistaGestioAnalisis = new CtrlVistaGestioAnalisis(this);
    }

    /**

     Inicia l'aplicació mostrant la vista inicial de gestió d'usuaris (login/registre).
     */
    public void arrancarAplicacion() {
        ctrlVistaGestioUsuaris.arrancar();
    }

    /**

     Mostra la vista del menú principal. Oculta la vista de gestió d'usuaris.
     */

    public void mostrarVistaMenu() {
        ctrlVistaGestioUsuaris.ocultar();
        ctrlVistaMenu.arrancar();
    }

    /**
     Mostra la vista de pantalla inicial (login/registre).
     */
    public void mostrarVistaPantInicial() {
        ctrlVistaGestioUsuaris.arrancar();
    }

    /**
     Mostra la vista de gestió d'enquestes (llista d'enquestes).
     */
    public void mostrarVistaModificarEnquesta() {
        ctrlVistaEnquestes.arrancar();
    }

    /**

     Mostra la vista detallada per modificar una enquesta específica.

     Selecciona l'enquesta al controlador de domini.

     @param nomenq El nom de l'enquesta a modificar.

     @param idenquesta L'identificador de l'enquesta a modificar.

     @param desc La descripció de l'enquesta.
     */
    public void mostrarVistaModificarEnquestaMenu(String nomenq, int idenquesta, String desc) {
        ctrlVistaEnquestes.ocultar();
        ctrlDomini.seleccionarEnquesta(idenquesta);
        ctrlVistaModificarEnquestaMenu.arrancar(nomenq, idenquesta, desc);
    }

    /**
     Mostra la vista de gestió de respostes. Oculta la vista del menú.
     */

    public void mostrarVistaRespostes() {
        ctrlVistaMenu.ocultar();
        ctrlVistaRespostes.arrancar();
    }


    /**

     Mostra la vista de gestió d'anàlisis d'enquestes. Oculta la vista del menú.
     */
    public void mostrarVistaGestioAnalisis() {
        ctrlVistaMenu.ocultar();
        ctrlVistaGestioAnalisis.arrancar();
    }

    /**

     Crea un nou usuari al domini.

     @param nomUsuari El nom d'usuari del nou compte.

     @param contrasenya La contrasenya del nou compte.
     */
    public void crearUsuari(String nomUsuari, String contrasenya) {
        ctrlDomini.crearUsuari(nomUsuari, contrasenya);
    }

    /**

     Inicia la sessió d'un usuari al domini.

     @param nomUsuari El nom d'usuari.

     @param contrasenya La contrasenya.
     */
    public void iniciarsessio(String nomUsuari, String contrasenya) {
        ctrlDomini.iniciarSessio(nomUsuari, contrasenya);
    }

    /**

     Tanca la sessió de l'usuari actual al domini.
     */

    public void tancasessio() {
        ctrlDomini.tancarSessio();
    }

    /**

     Crea una enquesta nova i buida al domini.

     @param nom El nom de la nova enquesta.

     @param descripcio La descripció de la nova enquesta.
     */
    public void crearenquestanova(String nom, String descripcio) {
        ctrlDomini.crearEnquestaBuida(nom, descripcio);
    }

    /**

     Crea una nova pregunta per a l'enquesta actualment seleccionada.

     La lògica interna gestiona els diferents tipus de pregunta.

     @param tipus El tipus de pregunta (Ex: PreguntaText, PreguntaNumerica, etc.).

     @param textPregunta El text de la pregunta.

     @param opcions Les opcions de resposta (per a preguntes amb opcions).

     @param esObligatoria Indica si la pregunta és obligatòria.
     */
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

    /**

     Obté la llista d'enquestes amb un rol específic assignat a l'usuari actual.

     @param trol El tipus de rol (RESPONENT, MODIFICADOR, PROPIETARI)

     @return Una llista d'objectes EnquestaDTO.
     */

    public List<EnquestaDTO> obtenirenquestesxrol(tipusRol trol) {
        return ctrlDomini.getEnquestesPerRol(trol);
    }

    /**

     Exporta l'enquesta seleccionada actualment a un fitxer.

     @param id L'identificador de l'enquesta.

     @param nomenq El nom de l'enquesta.

     @param path La ruta del directori on exportar.

     @param nomfitxer El nom del fitxer de sortida.
     */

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

    /**

     Importa una enquesta des d'un fitxer.

     @param fitxer El fitxer d'on llegir les dades de l'enquesta.

     @throws NoExisteixTipusPregunta Si el fitxer conté un tipus de pregunta no vàlid.

     @throws IllegalArgumentException Si el format del fitxer és incorrecte.

     @throws PreguntaIncompleta Si la pregunta al fitxer és incompleta.

     @throws PreguntaJaExisteix Si la pregunta ja existeix a l'enquesta.

     @throws IOException Si hi ha un error de lectura/escriptura.
     */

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

    /**

     Esborra una enquesta del domini.

     @param nomenq El nom de l'enquesta a esborrar.

     @param id L'identificador de l'enquesta a esborrar.
     */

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

    /**

     Obté la llista de preguntes (DTO) de l'enquesta actualment seleccionada.

     @return Una llista d'objectes PreguntaDTO.
     */
    public List<PreguntaDTO> getPreguntesDeEnquestaActual() {
        return ctrlDomini.getPreguntesDeEnquestaActual();
    }

    /**

     Esborra una pregunta de l'enquesta actualment seleccionada.

     @param question El text de la pregunta.

     @param idpreg L'identificador de la pregunta a esborrar.
     */

    public void esborrarpregunta(String question, int idpreg) {
        ctrlDomini.esborrarPregunta(question, idpreg);
    }

    /**

     Modifica el títol de l'enquesta actualment seleccionada.

     @param titol El nou títol de l'enquesta.
     */

    public void modificarTitol(String titol) {
        ctrlDomini.setTitol(titol);
    }

    /**

     Modifica la descripció de l'enquesta actualment seleccionada.

     @param desc La nova descripció de l'enquesta.
     */
    public void modificarDesc(String desc) {
        ctrlDomini.setDescripcio(desc);
    }

    /**

     Assigna un rol a un usuari per a l'enquesta actualment seleccionada.

     @param username El nom d'usuari a qui assignar el rol.

     @param rolSeleccionat El rol a assignar (RESPONENT o MODIFICADOR).

     @param enquestaId L'identificador de l'enquesta (actualment es fa servir l'actual).
     */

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

    /**

     Desassigna un rol a un usuari per a l'enquesta actualment seleccionada.

     @param username El nom d'usuari a qui desassignar el rol.

     @param rolSeleccionat El rol a desassignar (RESPONENT o MODIFICADOR).

     @param enquestaId L'identificador de l'enquesta (actualment es fa servir l'actual).
     */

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

    /**

     Registra una resposta per a una pregunta específica de l'enquesta actual.

     @param idPregunta L'identificador de la pregunta.

     @param tipus El tipus de la resposta (per validar).

     @param resp El contingut de la resposta (String, Numeric, Opcions...).

     @throws IllegalStateException Si no hi ha enquesta o pregunta seleccionada.

     @throws ErrorEnFitxers Si hi ha un error al fitxer.

     @throws UsuariNoExisteix Si l'usuari no existeix.

     @throws EnquestaNoExisteix Si l'enquesta no existeix.

     @throws PreguntaNoExisteix Si la pregunta no existeix.

     @throws NumberFormatException Si la resposta numèrica no és un número vàlid.

     @throws FormatRespostaIncorrecte Si la resposta té un format invàlid per al tipus de pregunta.

     @throws UsuariJaHaRespostPregunta Si l'usuari ja ha respost la pregunta.
     */

    public void registrarResposta(int idPregunta, String tipus, String resp) throws IllegalStateException, ErrorEnFitxers, UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, NumberFormatException, FormatRespostaIncorrecte, UsuariJaHaRespostPregunta{
        ctrlDomini.seleccionarPregunta(idPregunta);
        RespostaDTO res = new RespostaDTO(idPregunta, tipus, resp);
        ctrlDomini.respondrePregunta(res);
    }

    /**

     Esborra la resposta de l'usuari actual a una pregunta específica de l'enquesta actual.

     @param idPregunta L'identificador de la pregunta.

     @throws IllegalArgumentException Si no hi ha resposta per esborrar.
     */
    public void esborrarResposta(int idPregunta) throws IllegalArgumentException {
        ctrlDomini.seleccionarPregunta(idPregunta);
        ctrlDomini.eliminarRespostaActual();
    }

    /**

     Modifica la resposta de l'usuari actual a una pregunta específica de l'enquesta actual.

     @param idPregunta L'identificador de la pregunta.

     @param answer El nou contingut de la resposta.

     @throws NumberFormatException Si la resposta numèrica no és un número vàlid.

     @throws FormatRespostaIncorrecte Si la resposta té un format invàlid.
     */

    public void modificarResposta(int idPregunta, String answer) throws NumberFormatException, FormatRespostaIncorrecte {
        ctrlDomini.seleccionarPregunta(idPregunta);
        ctrlDomini.modificarResposta(answer);
    }

    /**

     Importa respostes des d'un fitxer.

     @param fitxer El fitxer d'on llegir les respostes.

     @throws FormatRespostaIncorrecte Si el format de les respostes al fitxer és incorrecte.

     @throws NumberFormatException Si una resposta numèrica no és vàlida.

     @throws PreguntaNoExisteix Si una pregunta referenciada no existeix.

     @throws IOException Si hi ha un error de lectura/escriptura.
     */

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

    /**

     Exporta les respostes de l'usuari actual de l'enquesta actual a un fitxer.

     @param ruta La ruta del directori on exportar.

     @param nomF El nom del fitxer de sortida.

     @throws IOException Si hi ha un error d'escriptura.
     */

    public void exportarResposta(String ruta, String nomF) throws IOException {
        ctrlDomini.exportarRespostes(ruta, nomF);
    }

    /**

     Estableix l'enquesta actual al controlador de domini.

     @param idenquesta L'identificador de l'enquesta a seleccionar.
     */
    public void assignarEnquestaActual(int idenquesta) {
        ctrlDomini.seleccionarEnquesta(idenquesta);
    }

    /**

     Crea i executa un procés de clustering (K-Means) sobre les respostes de l'enquesta actual.

     @param idEnquestaActual L'identificador de l'enquesta a analitzar.

     @param tipusDistancia El tipus de distància a utilitzar ("distancia euclediana" o "distancia manhattan").

     @param tipusAnalisi El mètode per determinar el nombre de clusters ("nombre de clusters específic", "nombre optim de clusters", o "nombre de clusters amb millor qualitat").

     @param numClusters El nombre de clusters desitjat (només si tipusAnalisi és "nombre de clusters específic").
     */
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

    /**

     Obté la llista de membres (usuaris) per a cada cluster del clustering actual.

     @return Una llista de llistes de noms d'usuari, agrupats per cluster.
     */

    public List<List<String>> obtenirMembresXCluster() {
        return ctrlDomini.obtenirMembresXCluster();
    }

    /**

     Obté la descripció del perfil per a cada cluster del clustering actual.

     @return Una llista de llistes de strings, que descriuen el perfil mitjà del cluster.
     */

    public List<List<String>> obtenirPerfilsXCluster() {
        return ctrlDomini.obtenirPerfilsXCluster();
    }

    /**

     Obté els representants (usuaris) seleccionats per a cada cluster del clustering actual.

     @return Una llista de noms d'usuari, un per cada cluster.
     */
    public List<String> representantsXCluster() {
        return ctrlDomini.representantsXCluster();
    }

    /**

     Obté la qualitat (índex de Silueta) del clustering actual.

     @return El valor de la qualitat del clustering.
     */
    public double qualitatClustering() {
        return ctrlDomini.qualitatClustering();
    }

    /**

     Obté l'objecte d'Anàlisi de l'Enquesta actualment seleccionada.

     @return L'objecte AnalisiEnquesta.
     */

    public AnalisiEnquesta getAnalisiEnquestaActual() {
        return ctrlDomini.getAnalisiEnquestaActual();
    }

    /**

     Obté les plantilles d'enquestes de l'usuari actual.

     @return Una llista d'objectes EnquestaDTO que representen les plantilles.

     @throws NoTeCapPlantilla Si l'usuari no té cap plantilla.
     */

    public ArrayList<EnquestaDTO> getPlantillesUsuari() throws NoTeCapPlantilla {
        return ctrlDomini.getPlantillesUsuari();
    }

    /**

     Crea una nova enquesta basada en una plantilla existent.

     @param idPlantilla L'identificador de la plantilla a utilitzar.
     */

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
