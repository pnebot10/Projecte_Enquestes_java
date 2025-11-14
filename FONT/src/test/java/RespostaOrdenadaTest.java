import org.junit.Before;
import org.junit.Test;

import static org.mockito.Mockito.*;
import static org.junit.Assert.*;
import domini.*;

import java.util.ArrayList;

public class RespostaOrdenadaTest {

    private Usuari usuari;
    private PreguntaOrdenada pregunta;

    @Before
    public void setUp() {

        // Creem mocks per usuari i pregunta
        usuari = mock(Usuari.class);
        pregunta = mock(PreguntaOrdenada.class);
        ArrayList<String> opcions = new ArrayList<>();
        opcions.add("1");
        opcions.add("2");
        opcions.add("3");
        opcions.add("4");
        opcions.add("5");
        when(pregunta.getOpcions()).thenReturn(opcions);
    }

    /**
     * Test de constructor simple
     */
    @Test
    public void testConstructorSimple() {
        RespostaOrdenada p = new RespostaOrdenada();
        assertEquals(RespostaOrdenada.class, p.getClass());

    }

    /**
     * Test de constructor complet amb getters
     */
    @Test
    public void testConstructorComplet() {

        RespostaOrdenada p = new RespostaOrdenada(1, pregunta, usuari);
        assertEquals((Integer) 1, p.getAnswer());
        assertEquals(pregunta, p.getPreguntaOrdenada());

    }

    /**
     * Test del setter de les respostes
     */
    @Test
    public void testSetAnswer() {

        RespostaOrdenada p = new RespostaOrdenada(1, pregunta, usuari);

        p.setAnswer(3);
        assertEquals((Integer) 3, p.getAnswer());
    }

    /**
     * Test de AnswerToString
     */
    @Test
    public void testAnswerToString() {
        RespostaOrdenada p = new RespostaOrdenada(5, pregunta, usuari);
        assertEquals("5", p.answerToString());
    }
}