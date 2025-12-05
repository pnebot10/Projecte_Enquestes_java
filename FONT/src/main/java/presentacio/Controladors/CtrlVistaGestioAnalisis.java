package presentacio.Controladors;

import dto.EnquestaDTO;
import presentacio.vistes.VistaGestioAnalisis;
import domini.*;

import javax.swing.*;
import java.text.DecimalFormat;
import java.util.List;

/**
 * Controlador unificat per a la gestió d'anàlisis:
 * - Menú d'anàlisi
 * - Selecció d'enquesta
 * - Configuració d'anàlisi
 * - Visualització de resultats
 *
 * Combina la lògica de:
 *  - CtrlVistaMenuAnalisi
 *  - CtrlVistaSeleccionarEnquestaAnalitzar
 *  - CtrlVistaCrearAnalisi
 *  - CtrlVistaMostrarAnalisi
 */
public class CtrlVistaGestioAnalisis {

    private final CtrlPresentacio ctrlPresentacio;
    private VistaGestioAnalisis vista;

    // Estat intern
    // modeSeleccion = 0 -> veure anàlisi existent
    // modeSeleccion = 1 -> crear anàlisi nou
    private int modeSeleccion = 0;

    private int idEnquestaActual;
    private String nomEnquestaActual;

    // Cache de dades d'anàlisi (abans a CtrlVistaMostrarAnalisi)
    private List<List<String>> membresCache;
    private List<List<String>> perfilsCache;
    private List<String> representantsCache;
    private double qualitatCache;

    private static final DecimalFormat DF = new DecimalFormat("#.###");

    public CtrlVistaGestioAnalisis(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        this.vista = new VistaGestioAnalisis(this);
    }

    // =========================================================
    // CICLE DE VIDA
    // =========================================================
    public void arrancar() {
        if (vista == null) {
            vista = new VistaGestioAnalisis(this);
        }
        vista.mostrarMenu();
        vista.ferVisible();
    }

    public void ocultar() {
        if (vista != null) {
            vista.ferInvisible();
        }
    }

    // =========================================================
    // ACCIONS MENÚ
    // =========================================================
    public void menuTornarPremut() {
        ocultar();
        ctrlPresentacio.mostrarVistaMenu();
    }

    public void menuCrearAnalisiPremut() {
        this.modeSeleccion = 1; // crear
        carregarEnquestesIAnarASeleccio();
    }

    public void menuVeureAnalisisPremut() {
        this.modeSeleccion = 0; // veure
        carregarEnquestesIAnarASeleccio();
    }

    private void carregarEnquestesIAnarASeleccio() {
        try {
            List<EnquestaDTO> enquestes = ctrlPresentacio.obtenirenquestesxrol(domini.tipusRol.CREADOR);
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

    // =========================================================
    // ACCIONS SELECCIÓ ENQUESTA
    // =========================================================
    public void seleccioTornarEnrerePremut() {
        vista.mostrarMenu();
    }

    public void enquestaSeleccionadaPremut(int enquestaId, String enquestaNom) {
        this.idEnquestaActual = enquestaId;
        this.nomEnquestaActual = enquestaNom;

        System.out.println("[CtrlGestioAnalisis] Enquesta seleccionada: " + enquestaNom);

        if (modeSeleccion == 0) {
            // Veure anàlisi existent
            comprovarAnalisiIAnarAResultats();
        } else {
            // Crear anàlisi nou
            anarAConfigAnalisi();
        }
    }

    private void comprovarAnalisiIAnarAResultats() {
        AnalisiEnquesta act = new AnalisiEnquesta();
        try {
            ctrlPresentacio.assignarEnquestaActual(idEnquestaActual);
             act = ctrlPresentacio.getAnalisiEnquestaActual();
        }catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        e.getMessage(),
                        "Error en obtenir analisi actual",
                        JOptionPane.ERROR_MESSAGE
                );
            }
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
    }

    private void anarAConfigAnalisi() {
        vista.actualitzarTitolConfig(nomEnquestaActual);
        vista.mostrarConfigAnalisi();
    }

    // =========================================================
    // ACCIONS CONFIGURACIÓ ANÀLISI
    // =========================================================
    public void configTornarEnrerePremut() {
        // Tornem a la selecció d'enquestes
        carregarEnquestesIAnarASeleccio();
    }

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

        // Deleguem al domini (mateix que CtrlVistaCrearAnalisi)
        try {
            ctrlPresentacio.crearclustering(idEnquestaActual, metrica, criteriClusters, numClusters);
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

    // =========================================================
    // CARREGA DE DADES D'ANÀLISI (abans a CtrlVistaMostrarAnalisi)
    // =========================================================
    private void carregarDadesAnalisi() {
        System.out.println("[CtrlGestioAnalisis] Carregant dades de l'anàlisi.");
        try {
            this.membresCache = ctrlPresentacio.obtenirMembresXCluster();
            this.perfilsCache = ctrlPresentacio.obtenirPerfilsXCluster();
            this.representantsCache = ctrlPresentacio.representantsXCluster();
            this.qualitatCache = ctrlPresentacio.qualitatClustering();

            // Per defecte, anàlisi complet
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

    // =========================================================
    // ACCIONS RESULTATS
    // =========================================================
    public void opcioVisualitzacioCanviada(String opcioSeleccionada) {
        actualitzarVistaResultats(opcioSeleccionada);
    }

    private void actualitzarVistaResultats(String opcioSeleccionada) {
        if (membresCache == null || membresCache.isEmpty()) {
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

    private String generarOutputMembres() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- MEMBRES DELS CLUSTERS ---\n\n");
        for (int i = 0; i < membresCache.size(); i++) {
            sb.append("Cluster ").append(i + 1).append(":\n");
            sb.append("  Membres (").append(membresCache.get(i).size()).append("): ")
                    .append(String.join(", ", membresCache.get(i))).append("\n\n");
        }
        return sb.toString();
    }

    private String generarOutputRepresentants() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- USUARIS REPRESENTATIUS DE CADA CLUSTER ---\n\n");
        for (int i = 0; i < representantsCache.size(); i++) {
            sb.append("Cluster ").append(i + 1).append(":\n");
            sb.append("  Representant: ").append(representantsCache.get(i)).append("\n\n");
        }
        return sb.toString();
    }

    private String generarOutputPerfils() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- PERFILS DELS CLUSTERS ---\n\n");
        for (int i = 0; i < perfilsCache.size(); i++) {
            sb.append("Cluster ").append(i + 1).append(":\n");
            sb.append("  Perfil: ").append(String.join("; ", perfilsCache.get(i))).append("\n\n");
        }
        return sb.toString();
    }

    private String generarOutputQualitat() {
        return "--- QUALITAT DEL CLUSTERING ---\n\n" +
                "  Qualitat (Índex de Silueta Simulat): " + DF.format(qualitatCache) + "\n" +
                "  (La qualitat ideal s'aproxima a 1.0)";
    }

    public void resultatsTornarEnrerePremut() {
        // Des de resultats tornem al menú d'anàlisi
        vista.mostrarMenu();
    }
}
