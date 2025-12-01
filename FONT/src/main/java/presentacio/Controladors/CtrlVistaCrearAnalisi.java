package presentacio.Controladors;

import presentacio.vistes.VistaAssignarNomEnquesta;
import presentacio.vistes.VistaCrearAnalisi;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Controlador per a la VistaCrearAnalisi.
 * Gestiona la configuració dels paràmetres d'anàlisi de clustering (mètrica, criteri de clústers).
 */
public class CtrlVistaCrearAnalisi {

    private  CtrlPresentacio ctrlPresentacio;
    private  VistaCrearAnalisi vista;

    // Suposem que l'enquesta a analitzar ja s'ha seleccionat en un pas anterior
    private  int idEnquestaActual;
    private  String nomEnquestaActual;

    /**
     * Constructor.
     * @param ctrlPresentacio Referència al controlador de presentació principal.
     * @param idEnquesta ID de l'enquesta que s'està analitzant.
     * @param nomEnquesta Nom de l'enquesta que s'està analitzant.
     */
    public CtrlVistaCrearAnalisi(CtrlPresentacio ctrlPresentacio, int idEnquesta, String nomEnquesta) {
        this.ctrlPresentacio = ctrlPresentacio;
        this.idEnquestaActual = idEnquesta;
        this.nomEnquestaActual = nomEnquesta;
        this.vista = new VistaCrearAnalisi(this, nomEnquesta);
    }

    /**
     * Mètode cridat quan l'usuari prem el botó "Crear Anàlisi".
     * @param metrica La mètrica de distància seleccionada.
     * @param criteriClusters El criteri de selecció de clústers.
     * @param numClusters El nombre de clústers, si s'ha especificat (null altrament).
     */
    public void crearAnalisiPulsat(String metrica, String criteriClusters, Integer numClusters) {
        System.out.println("[CtrlCrearAnalisi] Creant anàlisi per a Enquesta: " + nomEnquestaActual);
        System.out.println("  -> Mètrica: " + metrica);
        System.out.println("  -> Criteri: " + criteriClusters);

        if (numClusters != null) {
            System.out.println("  -> Número de Clústers Especificat: " + numClusters);
        }

        // 1. Validació bàsica (més validació aniria a la capa de Domini)
        if (criteriClusters.equals("nombre de clusters específic") && numClusters == null) {
            JOptionPane.showMessageDialog(vista, "Heu de seleccionar un número de clústers vàlid.", "Error de Validació", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 2. Ocultar la vista actual
        ocultar();

        // 3. Delegar al domini per iniciar el procés de clustering (anàlisi)
        ctrlPresentacio.crearclustering(idEnquestaActual, metrica, criteriClusters, numClusters);
        ctrlPresentacio.mostrarVistaMostrarAnalisi(nomEnquestaActual, idEnquestaActual);
        // 4. Navegar a la vista de resultats o de càrrega
    }

    /**
     * Mètode cridat quan l'usuari prem el botó "Tornar Enrere".
     * Torna a la vista de selecció d'enquestes.
     */
    public void tornarEnrerePulsat() {
        System.out.println("[CtrlCrearAnalisi] Tornant a la selecció d'enquestes.");
        ocultar();
        // Assumim que la presentació té un mètode per tornar a la vista anterior
        ctrlPresentacio.mostrarVistaMenuAnalisi();
    }

    /**
     * Hace visible la vista.
     */
    public void arrancar(String nomenq, int idenq) {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vista == null) {
            this.vista = new VistaCrearAnalisi(this, nomenq);
        }
        this.vista.ferVisible();
        this.nomEnquestaActual = nomenq;
        this.idEnquestaActual = idenq;
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vista != null) {
            this.vista.ferInvisible();
        }
    }
    /**
     * Retorna el títol de l'enquesta per mostrar-lo a la vista.
     */
    public String getNomEnquestaActual() {
        return nomEnquestaActual;
    }
}