package presentacio.Controladors;

import dto.EnquestaDTO;
import presentacio.vistes.VistaGestioAnalisis;
import domini.*;

import javax.swing.*;
import java.text.DecimalFormat;
import java.util.List;

/**
 * Controlador de la vista VistaGestioAnalisis.
 * Centralitza totes les accions relacionades amb la gestió d'anàlisis de
 * clustering sobre una enquesta determinada.
 */
public class CtrlVistaGestioAnalisis {
    /** Vista associada a aquest controlador. */
    private VistaGestioAnalisis vista;
    /**
     * Mode actual de selecció:
     * <ul>
     *     <li>0 – Veure un anàlisi existent.</li>
     *     <li>1 – Crear un anàlisi nou.</li>
     * </ul>
     */
    private int modeSeleccion = 0;
    /** Id de l'enquesta actual que es tracta*/
    private int idEnquestaActual;
    /** Id de l'enquesta actual que es tracta*/
    private String nomEnquestaActual;
    /** Membres de cada clúster (llista de llistes d'identificadors d'usuari). */
    private List<List<String>> membresC;
    /** Perfils descriptius de cada clúster. */
    private List<List<String>> perfilsC;
    /** Usuari representatiu de cada clúster. */
    private List<String> representantsC;
    /** Indicador numèric de la qualitat del clustering */
    private double qualitatC;
    /** Format numèric per mostrar la qualitat del clustering. */
    private static final DecimalFormat DF = new DecimalFormat("#.###");
    /** Instància singleton del controlador. */
    private static CtrlVistaGestioAnalisis ctrlVistaGestioAnalisis;
    /** Constructor*/
    private CtrlVistaGestioAnalisis() {}

    /**
     * Creadora d'un nou controlador per a la vista de gestió d'anàlisis si aquesta no existeix.
     * @return instància singleton del controlador
     */
    public static CtrlVistaGestioAnalisis getInstance() {
        if (ctrlVistaGestioAnalisis == null) {
            ctrlVistaGestioAnalisis = new CtrlVistaGestioAnalisis();
        }
        return ctrlVistaGestioAnalisis;
    }

    //arrencar i ocultar vista

    /**
     * Inicialitza i mostra la vista de gestió d'anàlisis.
     * Crida el menú principal de la vista i la fa visible.
     */
    public void arrancar() {
        if (vista == null) {
            vista = new VistaGestioAnalisis();
        }
        vista.mostrarMenu();
        vista.ferVisible();
    }

    /**
     * Oculta la vista actual de gestió d'anàlisis.
     */
    public void ocultar() {
        if (vista != null) {
            vista.ferInvisible();
        }
    }

    //accions del menu
    /**
     * Acció associada al botó "Tornar a pàgina principal" del menú d'anàlisi.
     * Oculta la vista i torna al menú principal de l'aplicació.
     */
    public void menuTornarPremut() {
        ocultar();
        CtrlPresentacio.getInstance().mostrarVistaMenu();
    }

    /**
     * Acció del menú per iniciar la creació d'un nou anàlisi.
     * Estableix el mode de selecció a "crear" i envia l'usuari a seleccionar
     * l'enquesta sobre la qual es farà el clustering.
     */
    public void menuCrearAnalisiPremut() {
        this.modeSeleccion = 1; // crear
        carregarEnquestesIAnarASeleccio();
    }

    /**
     * Acció per consultar un anàlisi ja existent.
     * Estableix el mode de selecció a "veure" i envia l'usuari a seleccionar
     * l'enquesta de la qual es vol veure l'anàlisi.
     */
    public void menuVeureAnalisisPremut() {
        this.modeSeleccion = 0; // veure
        carregarEnquestesIAnarASeleccio();
    }

    /**
     * Carrega les enquestes del creador actual (rol {@code CREADOR}) des del domini
     * i mostra la pantalla de selecció d'enquesta a la vista.
     * També es selecciona l'enquesta.
     */
    private void carregarEnquestesIAnarASeleccio() {
        try {
            List<EnquestaDTO> enquestes =  CtrlPresentacio.getInstance().obtenirenquestesxrol(domini.tipusRol.CREADOR);
            vista.mostrarEnquestes(enquestes);
            vista.mostrarSeleccioEnquesta();
        }catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Error en carregar enquestes",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Acció del botó "Tornar enrere" de la pantalla de selecció d'enquesta.
     * Retorna al menú principal d'anàlisi.
     */
    public void seleccioTornarEnrerePremut() {
        vista.mostrarMenu();
    }

    /**
     * Acció quan l'usuari selecciona una enquesta de la llista.
     * <p>
     * Segons el mode:
     * <ul>
     *     <li>Si el mode és "veure", comprova si existeix un anàlisi i
     *         en cas afirmatiu mostra els resultats.</li>
     *     <li>Si el mode és "crear", passa a la pantalla de configuració
     *         d'un nou anàlisi.</li>
     * </ul>
     *
     * @param enquestaId  identificador de l'enquesta seleccionada
     * @param enquestaNom nom de l'enquesta seleccionada
     */
    public void enquestaSeleccionadaPremut(int enquestaId, String enquestaNom) {
        this.idEnquestaActual = enquestaId;
        this.nomEnquestaActual = enquestaNom;
        if (modeSeleccion == 0) {
            // Veure anàlisi existent
            comprovarAnalisiIAnarAResultats();
        } else {
            // Crear anàlisi nou
            anarAConfigAnalisi();
        }
    }

    /**
     * Comprova si l'enquesta actual té un anàlisi de clustering associat.
     * <ul>
     *     <li>Si no en té, mostra un missatge informatiu i es queda a la
     *         pantalla de selecció.</li>
     *     <li>Si n'hi ha, carrega les dades de l'anàlisi i mostra la
     *         pantalla de resultats.</li>
     * </ul>
     */
    private void comprovarAnalisiIAnarAResultats() {
        AnalisiEnquesta act = null;
        try {
            CtrlPresentacio.getInstance().assignarEnquestaActual(idEnquestaActual);
             act =  CtrlPresentacio.getInstance().getAnalisiEnquestaActual();
            if (act == null) {
                JOptionPane.showMessageDialog(null,
                        "L'enquesta seleccionada no té cap anàlisi fet.",
                        "Sense Anàlisi",
                        JOptionPane.INFORMATION_MESSAGE);
                // Ens quedem a selecció
            } else {
                // Hi ha anàlisi, anem a resultats
                carregarDadesAnalisi();
                vista.actualitzarTitolResultats(nomEnquestaActual);
                vista.mostrarResultatsAnalisi();
            }
        }catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        e.getMessage(),
                        "Error en obtenir analisi actual",
                        JOptionPane.ERROR_MESSAGE
                );
            }
    }

    //configuracions analisi

    /**
     * Mostra la pantalla de configuració d'un nou anàlisi de clustering
     * per a l'enquesta actual.
     */
    private void anarAConfigAnalisi() {
        vista.actualitzarTitolConfig(nomEnquestaActual);
        vista.mostrarConfigAnalisi();
    }

    /**
     * Acció de "Tornar enrere" des de la pantalla de configuració d'anàlisi.
     * Torna a mostrar la pantalla de selecció d'enquestes.
     */
    public void configTornarEnrerePremut() {
        carregarEnquestesIAnarASeleccio();
    }

    /**
     * Crea un anàlisi de clustering amb la configuració indicada.
     *
     * @param metrica mètrica de distància a utilitzar.
     * @param criteriClusters criteri de selecció del nombre de clústers
     * @param numClusters nombre de clústers desitjat.
     */
    public void crearAnalisiPremut(String metrica, String criteriClusters, Integer numClusters) {
        System.out.println("[CtrlGestioAnalisis] Creant anàlisi per a " + nomEnquestaActual);
        System.out.println("  -> Mètrica: " + metrica);
        System.out.println("  -> Criteri: " + criteriClusters);
        if (numClusters != null) {
            System.out.println("  -> #Clusters: " + numClusters);
        }
        if ("nombre de clusters específic".equals(criteriClusters) && numClusters == null) {
            JOptionPane.showMessageDialog(null,
                    "Heu de seleccionar un número de clústers vàlid.",
                    "Error de Validació",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            CtrlPresentacio.getInstance().crearclustering(idEnquestaActual, metrica, criteriClusters, numClusters);
            carregarDadesAnalisi();
            vista.actualitzarTitolResultats(nomEnquestaActual);
            vista.mostrarResultatsAnalisi();
        }catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Error en crear clustering",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Carrega les dades de l'anàlisi actual des del domini i les guarda
     * a ({@code membresC}, {@code perfilsC},
     * {@code representantsC}, {@code qualitatC}).
     * <p>
     * Un cop carregades, actualitza la vista de resultats mostrant l'anàlisi complet.
     */
    private void carregarDadesAnalisi() {
        System.out.println("[CtrlGestioAnalisis] Carregant dades de l'anàlisi.");
        try {
            this.membresC =  CtrlPresentacio.getInstance().obtenirMembresXCluster();
            this.perfilsC =  CtrlPresentacio.getInstance().obtenirPerfilsXCluster();
            this.representantsC =  CtrlPresentacio.getInstance().representantsXCluster();
            this.qualitatC =  CtrlPresentacio.getInstance().qualitatClustering();
            actualitzarVistaResultats(VistaGestioAnalisis.OPCIO_ANALISI_COMPLET);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Error en carregar les dades de l'anàlisi: ",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Acció cridada quan l'usuari canvia el tipus de visualització.
     *
     * @param opcioSeleccionada identifica l'opció escollida.
     */
    public void opcioVisualitzacioCanviada(String opcioSeleccionada) {
        actualitzarVistaResultats(opcioSeleccionada);
    }

    /**
     * Actualitza el text de resultats mostrat a la vista segons
     * el tipus de visualització seleccionat.
     *
     * @param opcioSeleccionada opció actual de visualització
     */
    private void actualitzarVistaResultats(String opcioSeleccionada) {
        if (membresC == null || membresC.isEmpty()) {
            vista.mostrarResultat("Error: Les dades de l'anàlisi no estan disponibles o el clustering està buit.");
            return;
        }

        String resultat;
        switch (opcioSeleccionada) {
            case VistaGestioAnalisis.OPCIO_ANALISI_COMPLET:
                resultat = generarOutputComplet();
                break;
            case VistaGestioAnalisis.OPCIO_MEMBRES:
                resultat = generarOutputMembres();
                break;
            case VistaGestioAnalisis.OPCIO_REPRESENTANTS:
                resultat = generarOutputRepresentants();
                break;
            case VistaGestioAnalisis.OPCIO_PERFILS:
                resultat = generarOutputPerfils();
                break;
            case VistaGestioAnalisis.OPCIO_QUALITAT:
                resultat = generarOutputQualitat();
                break;
            default:
                resultat = "Opció de visualització desconeguda.";
        }

        vista.mostrarResultat(resultat);
    }

    /**
     * Genera una sortida textual amb totes les parts de l'anàlisi:
     * membres, perfils, representants i qualitat.
     *
     * @return cadena amb l'anàlisi complet.
     */
    private String generarOutputComplet() {
        StringBuilder sb = new StringBuilder();
        sb.append(generarOutputMembres()).append("\n");
        sb.append("-----------------------------------------\n\n");
        sb.append(generarOutputPerfils()).append("\n");
        sb.append("-----------------------------------------\n\n");
        sb.append(generarOutputRepresentants()).append("\n");
        sb.append("-----------------------------------------\n\n");
        sb.append(generarOutputQualitat());
        return sb.toString();
    }

    /**
     * Genera la part de la sortida textual corresponent als membres
     * de cada clúster.
     *
     * @return cadena amb la llista de membres per clúster
     */
    private String generarOutputMembres() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- MEMBRES DELS CLUSTERS ---\n\n");
        for (int i = 0; i < membresC.size(); i++) {
            sb.append("Cluster ").append(i + 1).append(":\n");
            sb.append("  Membres (").append(membresC.get(i).size()).append("): ")
                    .append(String.join(", ", membresC.get(i))).append("\n\n");
        }
        return sb.toString();
    }

    /**
     * Genera la part de la sortida textual que mostra l'usuari
     * representant de cada clúster.
     *
     * @return cadena amb el representant de cada clúster
     */
    private String generarOutputRepresentants() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- USUARIS REPRESENTATIUS DE CADA CLUSTER ---\n\n");
        for (int i = 0; i < representantsC.size(); i++) {
            sb.append("Cluster ").append(i + 1).append(":\n");
            sb.append("  Representant: ").append(representantsC.get(i)).append("\n\n");
        }
        return sb.toString();
    }

    /**
     * Genera la part de la sortida textual corresponent al perfil
     * descriptiu de cada clúster.
     *
     * @return cadena amb els perfils de cada clúster
     */
    private String generarOutputPerfils() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- PERFILS DELS CLUSTERS ---\n\n");
        for (int i = 0; i < perfilsC.size(); i++) {
            sb.append("Cluster ").append(i + 1).append(":\n");
            sb.append("  Perfil: ").append(String.join("; ", perfilsC.get(i))).append("\n\n");
        }
        return sb.toString();
    }

    /**
     * Genera la part de la sortida textual que mostra la qualitat
     * numèrica del clustering.
     *
     * @return la qualitat del clustering en format String.
     */
    private String generarOutputQualitat() {
        return "--- QUALITAT DEL CLUSTERING ---\n\n" +
                "  Qualitat (Índex de Silueta Simulat): " + DF.format(qualitatC) + "\n" +
                "  (La qualitat ideal s'aproxima a 1.0)";
    }

    /**
     * Acció del botó "Tornar enrere" de la pantalla de resultats.
     * Torna al menú principal d'anàlisi.
     */
    public void resultatsTornarEnrerePremut() {
        vista.mostrarMenu();
    }
}
