import org.junit.Before;
import org.junit.Test;

import static org.mockito.Mockito.*;
import static org.junit.Assert.*;
import domini.*;

public class RespostaTextTest {

    private Usuari usuari;
    private PreguntaText pregunta;

    @Before
    public void setUp() {

        // Creem mocks per usuari i pregunta
        usuari = mock(Usuari.class);
        pregunta = mock(PreguntaText.class);
    }

    /**
     * Test de constructor simple
     */
    @Test
    public void testConstructorSimple() {
        RespostaText p = new RespostaText();
        assertEquals(RespostaText.class, p.getClass());
    }

    /**
     * Test de constructor complet amb getters
     */
    @Test
    public void testConstructorComplet() {

        RespostaText p = new RespostaText("Aquesta és una resposta de text.", pregunta, usuari);
        assertEquals("Aquesta és una resposta de text.", p.getAnswer());
        assertEquals(pregunta, p.getPreguntaText());

    }

    /**
     * Test del setter de la resposta
     */
    @Test
    public void testSetAnswer() {
        RespostaText p = new RespostaText("Aquesta és una resposta de text.", pregunta, usuari);
        p.setAnswer("Resposta actualitzada.");
        assertEquals("Resposta actualitzada.", p.getAnswer());
    }

    /**
     * Test de AnswerToString
     */
    @Test
    public void testAnswerToString() {
        RespostaText p = new RespostaText("Aquesta és una resposta de text.", pregunta, usuari);
        assertEquals("Aquesta és una resposta de text.", p.AnswerToString());
    }
}