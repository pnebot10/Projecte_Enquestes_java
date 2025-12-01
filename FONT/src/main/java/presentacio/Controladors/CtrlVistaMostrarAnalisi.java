package presentacio.Controladors;

import domini.AnalisiEnquesta;
import presentacio.vistes.VistaModificarEnquestaMenu;
import presentacio.vistes.VistaMostrarAnalisi;

import java.text.DecimalFormat;
import java.util.List;

/**
 * Controlador per a la VistaMostrarAnalisi.
 * Gestiona la recuperació dels resultats de l'anàlisi des del domini i el seu format
 * per a la visualització segons la selecció de l'usuari, evitant l'ús d'un DTO únic.
 */
public class CtrlVistaMostrarAnalisi {

    private final CtrlPresentacio ctrlPresentacio;
    private  VistaMostrarAnalisi vista;

    // Dades de l'anàlisi (Cache)
    private List<List<String>> membresCache;
    private List<List<String>> perfilsCache;
    private List<String> representantsCache;
    private double qualitatCache;

    private  String nomEnquestaActual;

    private static final DecimalFormat DF = new DecimalFormat("#.###");

    /**
     * Constructor.
     * @param ctrlPresentacion Referència al controlador de presentació principal.
¡     * @param nomEnquesta Nom de l'enquesta associada a l'anàlisi.
     */
    public CtrlVistaMostrarAnalisi(CtrlPresentacio ctrlPresentacion, String nomEnquesta) {
        this.ctrlPresentacio = ctrlPresentacion;
        this.nomEnquestaActual = nomEnquesta;
        this.vista = new VistaMostrarAnalisi(this, nomEnquesta);

        // Carregar les dades un cop s'inicialitza

    }

    /**
     * Carrega les dades de l'anàlisi del domini i les guarda en memòria.
     * Aquesta és l'adaptació clau sense el DTO.
     */
    private void carregarDadesAnalisi() {
        System.out.println("[CtrlMostrarAnalisi] Carregant dades de l'anàlisi...");
        try {
            // Cridem als mètodes individuals del domini
            this.membresCache = ctrlPresentacio.obtenirMembresXCluster();
            this.perfilsCache = ctrlPresentacio.obtenirPerfilsXCluster();
            this.representantsCache = ctrlPresentacio.representantsXCluster();
            this.qualitatCache = ctrlPresentacio.qualitatClustering();

            // Actualitzar la vista amb l'opció per defecte
            actualitzarVista(VistaMostrarAnalisi.OPCIO_ANALISI_COMPLET);
        } catch (Exception e) {
            // En cas d'error, mostrem un missatge a la vista
            vista.mostrarResultat("Error en carregar les dades de l'anàlisi: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Mètode principal cridat per la vista per obtenir el contingut segons l'opció seleccionada.
     * @param opcioSeleccionada La cadena de l'opció de JComboBox.
     */
    public void actualitzarVista(String opcioSeleccionada) {
        if (membresCache == null || membresCache.isEmpty()) {
            vista.mostrarResultat("Error: Les dades de l'anàlisi no estan disponibles o el clustering està buit.");
            return;
        }

        String resultat = "";
        switch (opcioSeleccionada) {
            case VistaMostrarAnalisi.OPCIO_ANALISI_COMPLET:
                resultat = generarOutputComplet();
                break;
            case VistaMostrarAnalisi.OPCIO_MEMBRES:
                resultat = generarOutputMembres();
                break;
            case VistaMostrarAnalisi.OPCIO_REPRESENTANTS:
                resultat = generarOutputRepresentants();
                break;
            case VistaMostrarAnalisi.OPCIO_PERFILS:
                resultat = generarOutputPerfils();
                break;
            case VistaMostrarAnalisi.OPCIO_QUALITAT:
                resultat = generarOutputQualitat();
                break;
            default:
                resultat = "Selecció no vàlida.";
                break;
        }

        vista.mostrarResultat(resultat);
    }

    // ----------------------------------------------------
    // Mètodes de Format (Transformen llistes a String)
    // ----------------------------------------------------

    /**
     * Genera la sortida completa de l'anàlisi, combinant totes les dades.
     */
    private String generarOutputComplet() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- RESULTATS DE L'ANÀLISI COMPLET ---\n\n");

        for (int i = 0; i < membresCache.size(); i++) {
            sb.append("=========================================\n");
            sb.append("Cluster ").append(i + 1).append(" (").append(membresCache.get(i).size()).append(" Membres):\n");
            sb.append("=========================================\n");

            // CONVERSIÓ: List<String> (membres del cluster i) -> String
            sb.append("  Membres: ").append(String.join(", ", membresCache.get(i))).append("\n");

            // CONVERSIÓ: List<String> (perfils del cluster i) -> String
            sb.append("  Perfils: ").append(String.join("; ", perfilsCache.get(i))).append("\n");

            // Accés directe al representant (String)
            sb.append("  Representant: ").append(representantsCache.get(i)).append("\n\n");
        }
        sb.append("-----------------------------------------\n");
        sb.append(generarOutputQualitat());
        return sb.toString();
    }

    /**
     * Genera la sortida dels membres per clúster.
     */
    private String generarOutputMembres() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- MEMBRES DELS CLUSTERS ---\n\n");
        for (int i = 0; i < membresCache.size(); i++) {
            sb.append("Cluster ").append(i + 1).append(":\n");
            // CONVERSIÓ: List<String> -> String
            sb.append("  Membres (").append(membresCache.get(i).size()).append("): ").append(String.join(", ", membresCache.get(i))).append("\n\n");
        }
        return sb.toString();
    }

    /**
     * Genera la sortida dels representants per clúster.
     */
    private String generarOutputRepresentants() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- USUARIS REPRESENTATIUS DE CADA CLUSTER ---\n\n");
        for (int i = 0; i < representantsCache.size(); i++) {
            sb.append("Cluster ").append(i + 1).append(":\n");
            // Accés directe al representant (String)
            sb.append("  Representant: ").append(representantsCache.get(i)).append("\n\n");
        }
        return sb.toString();
    }

    /**
     * Genera la sortida dels perfils per clúster.
     */
    private String generarOutputPerfils() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- PERFILS DELS CLUSTERS ---\n\n");
        for (int i = 0; i < perfilsCache.size(); i++) {
            sb.append("Cluster ").append(i + 1).append(":\n");
            // CONVERSIÓ: List<String> -> String
            sb.append("  Perfil: ").append(String.join("; ", perfilsCache.get(i))).append("\n\n");
        }
        return sb.toString();
    }

    /**
     * Genera la sortida de la qualitat del clustering.
     */
    private String generarOutputQualitat() {
        return "--- QUALITAT DEL CLUSTERING ---\n\n" +
                "  Qualitat (Índex de Silueta Simulat): " + DF.format(qualitatCache) + "\n" +
                "  (La qualitat ideal s'aproxima a 1.0)";
    }


    /**
     * Mètode cridat quan l'usuari prem el botó "Tornar Enrere".
     * Torna al menú principal d'anàlisi.
     */
    public void tornarEnrerePulsat() {
        System.out.println("[CtrlMostrarAnalisi] Tornant al menú principal d'anàlisi.");
        ocultar();
        ctrlPresentacio.mostrarVistaMenuAnalisi();
    }

    public void arrancar(String nomenq) {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vista == null) {
            this.vista = new VistaMostrarAnalisi(this,nomenq);
        }
        this.nomEnquestaActual = nomenq;

        this.vista.ferVisible();
        carregarDadesAnalisi();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vista != null) {
            this.vista.ferInvisible();
        }
    }
}