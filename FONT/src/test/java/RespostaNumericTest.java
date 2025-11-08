import org.junit.Before;
import org.junit.Test;

import static org.mockito.Mockito.*;
import static org.junit.Assert.*;
import domini.*;

public class RespostaNumericTest {

    private Usuari usuari;
    private PreguntaNumeric pregunta;

    @Before
    public void setUp() {

        // Creem mocks per usuari i pregunta
        usuari = mock(Usuari.class);
        pregunta = mock(PreguntaNumeric.class);
    }

    /**
     * Test de constructor simple
     */
    @Test
    public void testConstructorSimple() {
        RespostaNumeric p = new RespostaNumeric();
        assertEquals(RespostaNumeric.class, p.getClass());
    }

    /**
     * Test de constructor complet amb getters
     */
    @Test
    public void testConstructorComplet() {

        RespostaNumeric p = new RespostaNumeric(42.0 , pregunta, usuari);
        assertEquals(42.0 , p.getAnswer(), 0.001);
        assertEquals(pregunta, p.getPreguntaNumeric());

    }

    /**
     * Test del setter de la resposta
     */
    @Test
    public void testSetAnswer() {
        RespostaNumeric p = new RespostaNumeric(42.0 , pregunta, usuari);
        p.setAnswer(3.14);
        assertEquals(3.14, p.getAnswer(), 0.001);
    }

    /**
     * Test de AnswerToString
     */
    @Test
    public void testAnswerToString() {
        RespostaNumeric p = new RespostaNumeric(420.21 , pregunta, usuari);
        assertEquals("420.21", p.AnswerToString());
    }
}