package presentacio.Controladors;

import Excepcions.*;
import domini.tipusRol;
import dto.EnquestaDTO;
import dto.PreguntaDTO;
import dto.RespostaDTO;
import presentacio.vistes.VistaRespostes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador de la vista de gestió de Respostes.
 * <p>
 * Aquesta classe actua com a intermediari entre la vista {@link VistaRespostes} i el controlador
 * principal de presentació {@link CtrlPresentacio}. Gestiona la lògica de navegació,
 * l'obtenció de dades (enquestes, preguntes) i l'execució d'accions sobre les respostes
 * (guardar, modificar, esborrar, importar i exportar).
 */
public class CtrlVistaRespostes {
    /** Referència al controlador principal de la capa de presentació. */
    private CtrlPresentacio ctrlPresentacio;
    /** Instància de la vista de respostes gestionada per aquest controlador. */
    private VistaRespostes vistaRespostes;

    /**
     * Constructor del controlador.
     * Inicialitza la vista de respostes i li passa la referència d'aquest controlador.
     *
     * @param ctrlPresentacio controlador principal de presentació.
     */
    public CtrlVistaRespostes(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista rep 'this' (el controlador) per gestionar les seves accions
        this.vistaRespostes = new VistaRespostes(this);
    }

    /**
     * Fa visible la vista de gestió de respostes.
     * Si la vista no està inicialitzada, la crea de nou.
     */
    public void arrancar() {
        // Inicialitza la vista si no existeix i es passa a si mateix com a controlador
        if (this.vistaRespostes == null) {
            this.vistaRespostes = new VistaRespostes(this);
        }
        this.vistaRespostes.ferVisible();
    }

    /**
     * Amaga la vista de gestió de respostes (la fa invisible).
     */
    public void ocultar() {
        if (this.vistaRespostes != null) {
            this.vistaRespostes.ferInvisible();
        }
    }

    /**
     * Gestiona l'acció de tornar enrere des de la vista de respostes.
     * Amaga la vista actual i demana al controlador principal que mostri el menú.
     */
    public void tornarEnrerePulsat() {
        this.ocultar();
        ctrlPresentacio.mostrarVistaMenu();
    }

    /**
     * Obté la llista d'enquestes disponibles per a ser respostes o gestionades.
     * Actualment, filtra les enquestes disponibles per al rol {@link tipusRol#RESPONENT}.
     *
     * @return llista d'objectes {@link EnquestaDTO} amb la informació de les enquestes,
     * o una llista buida si hi ha hagut algun error.
     */
    public List<EnquestaDTO> obtenirEnquestesPerSeleccio() {
        // Lògica per mostrar la vista de gestió d'enquestes
        try {
            return ctrlPresentacio.obtenirenquestesxrol(tipusRol.RESPONENT);
        } catch (Exception ex) {
            // En cas d'error, retornem llista buida per no trencar la vista
            // Podria ser convenient loguejar l'error o mostrar un avís
        }
        return new ArrayList<>();
    }

    /**
     * Obté la llista de preguntes d'una enquesta específica.
     * Primer assigna l'enquesta actual al controlador de domini.
     *
     * @param idEnq identificador de l'enquesta.
     * @return llista d'objectes {@link PreguntaDTO} que pertanyen a l'enquesta.
     */
    public List<PreguntaDTO> obtenirPreguntesEnquesta(int idEnq) {
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        return ctrlPresentacio.getPreguntesDeEnquestaActual();
    }

    /**
     * Guarda la modificació d'una resposta concreta.
     *
     * @param idEnq identificador de l'enquesta.
     * @param idPreg identificador de la pregunta resposta.
     * @param novaRes nova resposta en format text.
     * @throws NumberFormatException si la resposta hauria de ser numèrica i no ho és.
     * @throws FormatRespostaIncorrecte si el format de la resposta no és vàlid per al tipus de pregunta.
     */
    public void guardarModificacioResposta(int idEnq, int idPreg, String novaRes) throws NumberFormatException, FormatRespostaIncorrecte {
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        if(novaRes.isBlank()){
            ctrlPresentacio.esborrarResposta(idPreg);
        }
        else ctrlPresentacio.modificarResposta(idPreg, novaRes);
    }

    /**
     * Esborra la resposta d'una pregunta específica.
     *
     * @param idEnq identificador de l'enquesta.
     * @param idPregunta identificador de la pregunta de la qual es vol esborrar la resposta.
     * @throws IllegalArgumentException si els identificadors no són vàlids o hi ha un error lògic.
     */
    public void esborrarResposta(int idEnq, int idPregunta) throws IllegalArgumentException {
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        ctrlPresentacio.esborrarResposta(idPregunta);
    }

    /**
     * Guarda un conjunt de respostes per a una enquesta (habitualment en mode respondre seqüencial).
     * Només guarda les preguntes que han estat respostes per l'usuari o que són obligatòries.
     *
     * @param idEnq identificador de l'enquesta.
     * @param preguntaDTOS llista de DTOs amb les preguntes i les respostes introduïdes.
     * @throws IllegalStateException si l'estat del sistema no permet guardar.
     * @throws ErrorEnFitxers si hi ha problemes de persistència.
     * @throws UsuariNoExisteix si l'usuari actual no és vàlid.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     * @throws PreguntaNoExisteix si alguna pregunta no existeix.
     * @throws NumberFormatException si alguna resposta numèrica té format incorrecte.
     * @throws FormatRespostaIncorrecte si alguna resposta no compleix el format.
     * @throws UsuariJaHaRespostPregunta si s'intenta respondre una pregunta ja resposta sense estar en mode modificació.
     */
    public void guardarRespostesEnquesta(int idEnq, List<PreguntaDTO> preguntaDTOS) throws IllegalStateException, ErrorEnFitxers, UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, NumberFormatException, FormatRespostaIncorrecte, UsuariJaHaRespostPregunta {
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        PreguntaDTO preguntaDTO;
        for (int i = 0; i < preguntaDTOS.size(); i++) {
            preguntaDTO = preguntaDTOS.get(i);
            // Només registrem si hi ha resposta o si és obligatòria (el domini validarà si està buida i és obligatòria)
            if (!preguntaDTO.getRespostaUsuari().isBlank() || preguntaDTO.isObligatoria()) {
                ctrlPresentacio.registrarResposta(preguntaDTO.getIdPregunta(), preguntaDTO.getTipus(), preguntaDTO.getRespostaUsuari());
            }
        }
    }

    /**
     * Importa respostes des d'un fitxer extern per a una enquesta.
     *
     * @param idEnq identificador de l'enquesta destí.
     * @param fitxer objecte {@link File} que conté les respostes a importar.
     * @throws FormatRespostaIncorrecte si el format del fitxer o les respostes no és correcte.
     * @throws NumberFormatException si hi ha errors numèrics en les dades.
     * @throws PreguntaNoExisteix si el fitxer referencia preguntes inexistents.
     * @throws IOException si hi ha un error de lectura del fitxer.
     */
    public void importarRespostes(int idEnq, File fitxer) throws FormatRespostaIncorrecte, NumberFormatException, PreguntaNoExisteix, IOException {
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        ctrlPresentacio.importarResposta(fitxer);
    }

    /**
     * Exporta les respostes d'una enquesta a un fitxer extern.
     *
     * @param idEnq identificador de l'enquesta origen.
     * @param ruta ruta del directori on es guardarà el fitxer.
     * @param nomF nom del fitxer de sortida.
     * @throws IOException si hi ha un error d'escriptura del fitxer.
     */
    public void exportarRespostes(int idEnq, String ruta, String nomF) throws IOException {
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        ctrlPresentacio.exportarResposta(ruta, nomF);
    }
}