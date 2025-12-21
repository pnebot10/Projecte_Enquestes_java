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
/**
 * Controlador principal de la capa de presentació.
 * <p>
 * Aquesta classe actua com a punt central de coordinació entre les diferents
 * vistes de la interfície gràfica i la capa de domini. S’encarrega de crear
 * i gestionar les vistes, controlar la navegació entre pantalles i delegar
 * les accions de l’usuari als controladors de domini corresponents.
 * <p>
 * Implementa el patró Singleton per garantir que només existeixi una
 * instància del controlador de presentació durant l’execució.
 */
public class CtrlPresentacio {
    /** Instancia que ens permet fer singleton d'aquest controlador */
    private static CtrlPresentacio ctrlPresentacio;
    /** Ruta base per a l'emmagatzematge de dades*/
    private static String basePath = "src/main/java/persistencia/dades";

    /**
     Constructor
     */
    private CtrlPresentacio() {}

    /**
     Retorna la instancia singleton del controlador, creant-la si no existeix.
     @return La instància singleton de CtrlPresentacio.
     */
    public static CtrlPresentacio getInstance() {
        if (ctrlPresentacio == null) {
            ctrlPresentacio = new CtrlPresentacio();
        }
        return ctrlPresentacio;
    }

    /**
     Inicia l'aplicació mostrant la vista inicial de gestió d'usuaris (login/registre).
     */
    public void arrancarAplicacion() {
        CtrlVistaGestioUsuari.getInstance().arrancar();
    }

    /**
     Mostra la vista del menú principal. Oculta la vista de gestió d'usuaris.
     */

    public void mostrarVistaMenu() {
        CtrlVistaGestioUsuari.getInstance().ocultar();
        CtrlVistaMenu.getInstance().arrancar();
    }

    /**
     Mostra la vista de pantalla inicial (login/registre).
     */
    public void mostrarVistaPantInicial() {
        CtrlVistaGestioUsuari.getInstance().arrancar();
    }

    /**
     Mostra la vista de gestió d'enquestes (llista d'enquestes).
     */
    public void mostrarVistaModificarEnquesta() {
        CtrlVistaEnquestes.getInstance().arrancar();
    }

    /**
     Mostra la vista detallada per modificar una enquesta específica.
     Selecciona l'enquesta al controlador de domini.
     @param nomenq El nom de l'enquesta a modificar.
     @param idenquesta L'identificador de l'enquesta a modificar.
     @param desc La descripció de l'enquesta.
     */
    public void mostrarVistaModificarEnquestaMenu(String nomenq, int idenquesta, String desc) {
        CtrlVistaEnquestes.getInstance().ocultar();
        CtrlDomini.getInstance(basePath).seleccionarEnquesta(idenquesta);
        CtrlVistaModificarEnquesta.getInstance().arrancar(nomenq, idenquesta, desc);
    }

    /**
     Mostra la vista de gestió de respostes. Oculta la vista del menú.
     */

    public void mostrarVistaRespostes() {
        CtrlVistaMenu.getInstance().ocultar();
        CtrlVistaRespostes.getInstance().arrancar();
    }

    /**
     Mostra la vista de gestió d'anàlisis d'enquestes. Oculta la vista del menú.
     */
    public void mostrarVistaGestioAnalisis() {
        CtrlVistaMenu.getInstance().ocultar();
        CtrlVistaGestioAnalisis.getInstance().arrancar();
    }

    /**
     Crea un nou usuari al domini.
     @param nomUsuari El nom d'usuari del nou compte.
     @param contrasenya La contrasenya del nou compte.
     */
    public void crearUsuari(String nomUsuari, String contrasenya) {
        CtrlDomini.getInstance(basePath).crearUsuari(nomUsuari, contrasenya);
    }

    /**
     Inicia la sessió d'un usuari al domini.
     @param nomUsuari El nom d'usuari.
     @param contrasenya La contrasenya.
     */
    public void iniciarsessio(String nomUsuari, String contrasenya) {
        CtrlDomini.getInstance(basePath).iniciarSessio(nomUsuari, contrasenya);
    }

    /**
     Tanca la sessió de l'usuari actual al domini.
     */

    public void tancasessio() {
        CtrlDomini.getInstance(basePath).tancarSessio();
    }

    /**
     Crea una enquesta nova i buida al domini.
     @param nom El nom de la nova enquesta.
     @param descripcio La descripció de la nova enquesta.
     */
    public void crearenquestanova(String nom, String descripcio) {
        CtrlDomini.getInstance(basePath).crearEnquestaBuida(nom, descripcio);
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
                    CtrlDomini.getInstance(basePath).crearPreguntaText(textPregunta, esObligatoria);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "PreguntaNumerica":
                try {
                    CtrlDomini.getInstance(basePath).crearPreguntaNumeric(textPregunta, esObligatoria);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "PreguntaOrdenada":
                try {
                    CtrlDomini.getInstance(basePath).crearPreguntaOrdenada(textPregunta, esObligatoria, opcions);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "PreguntaNoOrdenadaUnica":
                try {
                    CtrlDomini.getInstance(basePath).crearPreguntaNoOrdenadaUnica(textPregunta, esObligatoria, opcions);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case "PreguntaNoOrdenadaMultiple":
                try {
                    CtrlDomini.getInstance(basePath).crearPreguntaNoOrdenadaMultiple(textPregunta, esObligatoria, opcions);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                break;
        }
    }

    /**
     Obte l'enquesta actual
     @return Enquesta actual
     */
    public Enquesta getEnquestaActual() {
        return CtrlDomini.getInstance(basePath).getEnquestaActual();
    }

    /**
     Obté la llista d'enquestes amb un rol específic assignat a l'usuari actual.
     @param trol El tipus de rol (RESPONENT, MODIFICADOR, PROPIETARI)
     @return Una llista d'objectes EnquestaDTO.
     */

    public List<EnquestaDTO> obtenirenquestesxrol(tipusRol trol) {
        return CtrlDomini.getInstance(basePath).getEnquestesPerRol(trol);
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
            CtrlDomini.getInstance(basePath).seleccionarEnquesta(id);
            CtrlDomini.getInstance(basePath).exportarEnquesta(id + "." + nomenq, path, nomfitxer);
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
        try {
            Enquesta e = CtrlDomini.getInstance(basePath).importarEnquesta(contingut);
            JOptionPane.showMessageDialog(
                    null,
                    "S'ha importat correctament l'enquesta \"" + e.getNom() + "\"",
                    "Enquesta importada correctemant",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage() + "\"",
                    "Error importació enquesta",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    /**
     Esborra una enquesta del domini.
     @param nomenq El nom de l'enquesta a esborrar.
     @param id L'identificador de l'enquesta a esborrar.
     */

    public void esborrarenquesta(String nomenq, int id) {
        CtrlDomini.getInstance(basePath).seleccionarEnquesta(id);
        CtrlDomini.getInstance(basePath).esborrarEnquesta(id + "." + nomenq);
        JOptionPane.showMessageDialog(
                null,
                "S'ha esborrat l'enquesta \"" + nomenq + "\" correctament.",
                "Enquesta esborrada",
                JOptionPane.INFORMATION_MESSAGE
        );
        CtrlVistaEnquestes.getInstance().ocultar();
        mostrarVistaModificarEnquesta();

    }

    /**
     Obté la llista de preguntes (DTO) de l'enquesta actualment seleccionada.
     @return Una llista d'objectes PreguntaDTO.
     */
    public List<PreguntaDTO> getPreguntesDeEnquestaActual() {
        return CtrlDomini.getInstance(basePath).getPreguntesDeEnquestaActual();
    }

    /**
     Esborra una pregunta de l'enquesta actualment seleccionada.
     @param idpreg L'identificador de la pregunta a esborrar.
     */

    public void esborrarpregunta(int idpreg) {
        CtrlDomini.getInstance(basePath).esborrarPregunta(idpreg);
    }

    /**
     Modifica el títol de l'enquesta actualment seleccionada.
     @param titol El nou títol de l'enquesta.
     */

    public void modificarTitol(String titol) {
        CtrlDomini.getInstance(basePath).setTitol(titol);
    }

    /**
     Modifica la descripció de l'enquesta actualment seleccionada.
     @param desc La nova descripció de l'enquesta.
     @throws EnquestaNoExisteix Si l'enquesta no existeix.
     @throws ErrorEnFitxers Si hi ha un error al fitxer.
     */
    public void modificarDesc(String desc) throws EnquestaNoExisteix, ErrorEnFitxers{
        CtrlDomini.getInstance(basePath).setDescripcio(desc);
    }

    /**
     Assigna un rol a un usuari per a l'enquesta actualment seleccionada.
     @param username El nom d'usuari a qui assignar el rol.
     @param rolSeleccionat El rol a assignar (RESPONENT o MODIFICADOR).
     @param enquestaId L'identificador de l'enquesta (actualment es fa servir l'actual).
        @throws IllegalArgumentException Si hi ha un error en l'assignació del rol.
     */

    public void assignarRol(String username, String rolSeleccionat, int enquestaId) throws IllegalArgumentException{
        try {
            tipusRol trol = null;
            if (rolSeleccionat.equals("RESPONENT")) {
                trol = tipusRol.RESPONENT;
            } else if (rolSeleccionat.equals("MODIFICADOR")) {
                trol = tipusRol.MODIFICADOR;
            }
            Enquesta e = CtrlDomini.getInstance(basePath).getEnquestaActual();
            CtrlDomini.getInstance(basePath).assignarRol(username, trol, DTOconverter.getInstance().atributsEnquestaToDTO(e));
        }catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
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
        Enquesta e = CtrlDomini.getInstance(basePath).getEnquestaActual();
        CtrlDomini.getInstance(basePath).desassignarRol(username,trol,DTOconverter.getInstance().atributsEnquestaToDTO(e));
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
        CtrlDomini.getInstance(basePath).seleccionarPregunta(idPregunta);
        RespostaDTO res = new RespostaDTO(idPregunta, tipus, resp);
        CtrlDomini.getInstance(basePath).respondrePregunta(res);
    }

    /**
     Esborra la resposta de l'usuari actual a una pregunta específica de l'enquesta actual.
     @param idPregunta L'identificador de la pregunta.
     @throws IllegalArgumentException Si no hi ha resposta per esborrar.
     */
    public void esborrarResposta(int idPregunta) throws IllegalArgumentException {
        CtrlDomini.getInstance(basePath).seleccionarPregunta(idPregunta);
        CtrlDomini.getInstance(basePath).eliminarRespostaActual();
    }

    /**
     Modifica la resposta de l'usuari actual a una pregunta específica de l'enquesta actual.
     @param idPregunta L'identificador de la pregunta.
     @param answer El nou contingut de la resposta.
     @throws NumberFormatException Si la resposta numèrica no és un número vàlid.
     @throws FormatRespostaIncorrecte Si la resposta té un format invàlid.
     */

    public void modificarResposta(int idPregunta, String answer) throws NumberFormatException, FormatRespostaIncorrecte {
        CtrlDomini.getInstance(basePath).seleccionarPregunta(idPregunta);
        CtrlDomini.getInstance(basePath).modificarResposta(answer);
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

        CtrlDomini.getInstance(basePath).importarRespostes(contingut);
    }

    /**
     Exporta les respostes de l'usuari actual de l'enquesta actual a un fitxer.
     @param ruta La ruta del directori on exportar.
     @param nomF El nom del fitxer de sortida.
     @throws IOException Si hi ha un error d'escriptura.
     */

    public void exportarResposta(String ruta, String nomF) throws IOException {
        CtrlDomini.getInstance(basePath).exportarRespostes(ruta, nomF);
    }

    /**
     Estableix l'enquesta actual al controlador de domini.
     @param idenquesta L'identificador de l'enquesta a seleccionar.
     */
    public void assignarEnquestaActual(int idenquesta) {
        CtrlDomini.getInstance(basePath).seleccionarEnquesta(idenquesta);
    }

    /**
     Crea i executa un procés de clustering (K-Means) sobre les respostes de l'enquesta actual.
     @param idEnquestaActual L'identificador de l'enquesta a analitzar.
     @param tipusDistancia El tipus de distància a utilitzar ("distancia euclediana" o "distancia manhattan").
     @param tipusAnalisi El mètode per determinar el nombre de clusters ("nombre de clusters específic", "nombre optim de clusters", o "nombre de clusters amb millor qualitat").
     @param numClusters El nombre de clusters desitjat (només si tipusAnalisi és "nombre de clusters específic").
     */
    public void crearclustering(int idEnquestaActual, String tipusDistancia, String tipusAnalisi, Integer numClusters) {
        CtrlDomini.getInstance(basePath).seleccionarEnquesta(idEnquestaActual);
        switch (tipusDistancia) {
            case "distancia euclediana":
                CtrlDomini.getInstance(basePath).setKMeansDistanciaEuclidea();
                break;
            case "distancia manhattan":
                CtrlDomini.getInstance(basePath).setKMeansDistanciaManhattan();
                break;
        }
        switch (tipusAnalisi) {
            case "nombre de clusters específic":
                CtrlDomini.getInstance(basePath).analitzaEnquestaAmbKClusters(numClusters);
                break;
            case "nombre optim de clusters":
                CtrlDomini.getInstance(basePath).analitzaEnquesta();
                break;
            case "nombre de clusters amb millor qualitat":
                CtrlDomini.getInstance(basePath).analitzaEnquestaMaximaQualitat();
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
        return CtrlDomini.getInstance(basePath).obtenirMembresXCluster();
    }

    /**
     Obté la descripció del perfil per a cada cluster del clustering actual.
     @return Una llista de llistes de strings, que descriuen el perfil mitjà del cluster.
     */

    public List<List<String>> obtenirPerfilsXCluster() {
        return CtrlDomini.getInstance(basePath).obtenirPerfilsXCluster();
    }

    /**
     Obté els representants (usuaris) seleccionats per a cada cluster del clustering actual.
     @return Una llista de noms d'usuari, un per cada cluster.
     */
    public List<String> representantsXCluster() {
        return CtrlDomini.getInstance(basePath).representantsXCluster();
    }

    /**
     Obté la qualitat (índex de Silueta) del clustering actual.
     @return El valor de la qualitat del clustering.
     */
    public double qualitatClustering() {
        return CtrlDomini.getInstance(basePath).qualitatClustering();
    }

    /**
     Obté l'objecte d'Anàlisi de l'Enquesta actualment seleccionada.
     @return L'objecte AnalisiEnquesta.
     */

    public AnalisiEnquesta getAnalisiEnquestaActual() {
        return CtrlDomini.getInstance(basePath).getAnalisiEnquestaActual();
    }

    /**
     Obté les plantilles d'enquestes de l'usuari actual.
     @return Una llista d'objectes EnquestaDTO que representen les plantilles.
     @throws NoTeCapPlantilla Si l'usuari no té cap plantilla.
     */

    public ArrayList<EnquestaDTO> getPlantillesUsuari() throws NoTeCapPlantilla {
        return CtrlDomini.getInstance(basePath).getPlantillesUsuari();
    }

    /**
     Crea una nova enquesta basada en una plantilla existent.
     @param idPlantilla L'identificador de la plantilla a utilitzar.
     */

    public void crearEnquestaplantilla(int idPlantilla) {
        Enquesta novaEnquesta = CtrlDomini.getInstance(basePath).crearEnquestaplantilla(idPlantilla);
        CtrlDomini.getInstance(basePath).seleccionarEnquesta(novaEnquesta.getId());
        JOptionPane.showMessageDialog(
                null,
                "S'ha creat l'enquesta \"" + novaEnquesta.getNom() + "\" correctament.",
                "Enquesta creada",
                JOptionPane.INFORMATION_MESSAGE
        );
        CtrlVistaEnquestes.getInstance().ocultar();
        CtrlVistaEnquestes.getInstance().arrancar();
    }

    /**
     * Comprova si l’usuari actual té permisos per esborrar una enquesta concreta.
     * <p>
     * Aquest mètode delega la comprovació al controlador de domini, que és
     * l’encarregat de validar els permisos segons els rols associats a l’usuari.
     *
     * @param idE identificador de l’enquesta que es vol comprovar
     * @return {@code true} si l’usuari actual pot esborrar l’enquesta,
     *         {@code false} en cas contrari
     */
    public boolean potEsborrarEnquesta(int idE){
        return CtrlDomini.getInstance(basePath).potEsborrarEnquesta(idE);
    }

    /**
     * Comprova si l'entrada de text té algun caràcter o paraula invàlida que provoca errors.
     *
     * @param text String que es comprova si té caràcters o paraules prohibides
     * @return Boolea indicant si l'entrada és vàlida o no
     */
    public boolean esEntradaValida(String text) {
        // Llista de caràcters prohibits a Windows i sistemes de fitxers
        String caractersProhibits = "[\\\\/:*?\"<>|]";

        // Noms reservats de Windows (case-insensitive)
        String[] nomsReservats = {"CON", "PRN", "AUX", "NUL", "COM1", "COM2", "COM3",
                "COM4", "COM5", "COM6", "COM7", "COM8", "COM9",
                "LPT1", "LPT2", "LPT3", "LPT4", "LPT5", "LPT6",
                "LPT7", "LPT8", "LPT9"};

        // Comprovar si conté algun caràcter prohibit (Regex)
        if (text.matches(".*" + caractersProhibits + ".*")) {
            return false;
        }

        // Comprovar si el text és un nom reservat
        for (String reservat : nomsReservats) {
            if (text.equalsIgnoreCase(reservat)) {
                return false;
            }
        }

        return true;
    }
}
