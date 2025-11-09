import org.junit.Before;
import org.junit.Test;

import static org.mockito.Mockito.*;
import static org.junit.Assert.*;
import domini.*;

public class RespostaNoOrdenadaUnicaTest {


    private Usuari usuari;
    private PreguntaNoOrdenadaUnica pregunta;

    @Before
    public void setUp() {

        // Creem mocks per usuari i pregunta
        usuari = mock(Usuari.class);
        pregunta = mock(PreguntaNoOrdenadaUnica.class);
    }

    /**
     * Test de constructor simple
     */
    @Test
    public void testConstructorSimple() {
        RespostaNoOrdenadaUnica p = new RespostaNoOrdenadaUnica();
        assertEquals(RespostaNoOrdenadaUnica.class, p.getClass());
    }

    /**
     * Test de constructor complet amb getters
     */
    @Test
    public void testConstructorComplet() {

        RespostaNoOrdenadaUnica p = new RespostaNoOrdenadaUnica("Blau", pregunta, usuari);
        assertEquals("Blau", p.getAnswer());
        assertEquals(pregunta, p.getPreguntaNoOrdenadaUnica());

    }

    /**
     * Test del setter de la resposta
     */
    @Test
    public void testSetAnswer() {
        RespostaNoOrdenadaUnica p = new RespostaNoOrdenadaUnica("Blau", pregunta, usuari);
        p.setAnswer("Vermell");
        assertEquals("Vermell", p.getAnswer());
    }

    /**
     * Test de AnswerToString
     */
    @Test
    public void testAnswerToString() {
        RespostaNoOrdenadaUnica p = new RespostaNoOrdenadaUnica("hola" , pregunta, usuari);
        assertEquals("hola", p.answerToString());
    }

}