package presentacio.Controladors;

import dto.PreguntaDTO;
import dto.RespostaDTO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import presentacio.vistes.VistaMenuResposta;
import presentacio.vistes.VistaRespondrePregunta;
import javax.swing.JOptionPane;
import java.util.stream.Collectors;

/**
 * Controlador de la Vista Respondre Pregunta.
 * Gestiona la lògica de la sessió de resposta d'una enquesta, utilitzant
 * els DTOs RespostaDTO i PreguntaDTO.
 */
public class CtrlVistaRespondrePregunta {

    private final CtrlPresentacio ctrlPresentacio;
    private VistaRespondrePregunta vista;

    // --- Simulació de l'estat de la sessió de resposta ---
    private int indexPreguntaActual = 0;
    private  List<PreguntaDTO> preguntesEnquesta;

    // Simulació de l'usuari que respon (per al RespostaDTO)
    private final String usuariActual = "usuari_demo";

    /**
     * Constructor.
     * @param ctrlPresentacio El controlador de presentació principal (simulat).
     */
    public CtrlVistaRespondrePregunta(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        this.vista = new VistaRespondrePregunta(this);

        // --- SIMULACIÓ DE getPreguntesEnquestaActual() ---
        this.preguntesEnquesta = new ArrayList<>();
        // ----------------------------------------------------------------------
    }

    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vista == null) {
            this.vista = new VistaRespondrePregunta(this);
        }
        preguntesEnquesta = ctrlPresentacio.getPreguntesDeEnquestaActual();
        iniciarSessioResposta();
        this.vista.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vista != null) {
            this.vista.ferInvisible();
        }
    }
    public void iniciarSessioResposta() {
        indexPreguntaActual = 0;
        vista.carregarPregunta();
        vista.ferVisible();
    }

    /**
     * Obté la DTO de la pregunta actual per a la vista.
     * @return PreguntaDTO de la pregunta actual o null si ha finalitzat.
     */
    public PreguntaDTO obtenirPreguntaActualDTO() {
        if (indexPreguntaActual >= 0 && indexPreguntaActual < preguntesEnquesta.size()) {
            return preguntesEnquesta.get(indexPreguntaActual);
        }
        return null; // Enquesta finalitzada
    }

    /**
     * Obté el número actual de pregunta (1-based).
     */
    public int getNumPreguntaActual() {
        return indexPreguntaActual + 1;
    }

    /**
     * Obté el nombre total de preguntes.
     */
    public int getTotalPreguntes() {
        return preguntesEnquesta.size();
    }

    /**
     * Mètode cridat quan s'envia una resposta.
     * Rep directament la resposta com a String unificada de la Vista.
     * @param preguntaId L'identificador de la pregunta.
     * @param tipusTipus Tipus de pregunta en String (TEXT, NUMERIC, etc.).
     * @param respostaStringUnificada La resposta en format String unificat (o null si és buida).
     */
    public void submitResposta(int preguntaId, String tipusTipus, String respostaStringUnificada) {

        // 1. La resposta ja està en format String (gràcies a la Vista)

        // 2. Construir el RespostaDTO
        RespostaDTO respostaDTO = new RespostaDTO(
                preguntaId,
                tipusTipus,
                respostaStringUnificada, // Utilitzem la String rebuda directament
                usuariActual
        );

        // 3. Cridar la funció de domini (SIMULACIÓ)
        ctrlPresentacio.registrarResposta(preguntaId,tipusTipus,respostaStringUnificada);
        // 4. Avançar a la següent pregunta
        indexPreguntaActual++;

        if (indexPreguntaActual >= preguntesEnquesta.size()) {
            finalitzarSessioResposta();
        } else {
            vista.carregarPregunta();
        }
    }



    /**
     * Mètode cridat quan es prem el botó "Tornar Enrere" o "Cancel·lar".
     */
    public void tornarEnrerePulsat() {
        if (indexPreguntaActual > 0) {
            indexPreguntaActual--;
            vista.carregarPregunta();
        } else {
            vista.ferInvisible();
        }
    }

    /**
     * Finalitza la sessió de resposta i torna a la vista principal.
     */
    private void finalitzarSessioResposta() {
        vista.ferInvisible();
        JOptionPane.showMessageDialog(null, "Has finalitzat l'enquesta. Gràcies!", "Enquesta Finalitzada", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Mètode de simulació necessari per al cicle de vida de les vistes.
     */
    public void ferInvisible() {
        vista.ferInvisible();
    }

}