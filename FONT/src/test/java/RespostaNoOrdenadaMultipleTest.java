import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import domini.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class RespostaNoOrdenadaMultipleTest {

    private Usuari usuari;
    private PreguntaNoOrdenadaMultiple pregunta;

    @Before
    public void setUp() {

        // Creem mocks per usuari i pregunta
        usuari = mock(Usuari.class);
        pregunta = mock(PreguntaNoOrdenadaMultiple.class);
    }

    /**
     * Test de constructor simple
     */
    @Test
    public void testConstructorSimple() {
        RespostaNoOrdenadaMultiple p = new RespostaNoOrdenadaMultiple();
        assertEquals(RespostaNoOrdenadaMultiple.class, p.getClass());
        assertNull(p.getAnswer());
    }

    /**
     * Test de constructor complet amb getters
     */
    @Test
    public void testConstructorComplet() {

        Set<String> answers = new LinkedHashSet<>();
        answers.add("Videojocs");
        answers.add("Cinema");

        RespostaNoOrdenadaMultiple p = new RespostaNoOrdenadaMultiple(answers, pregunta, usuari);
        assertEquals(answers, p.getAnswer());
        assertEquals(pregunta, p.getPreguntaNoOrdenadaMultiple());

    }

    /**
     * Test del setter de les respostes
     */
    @Test
    public void testSetAnswer() {
        Set<String> answers = new LinkedHashSet<>();
        answers.add("Videojocs");
        answers.add("Cinema");

        RespostaNoOrdenadaMultiple p = new RespostaNoOrdenadaMultiple(answers, pregunta, usuari);

        Set<String> newAnswers = new LinkedHashSet<>();
        newAnswers.add("Esports");
        newAnswers.add("Música");

        p.setAnswer(newAnswers);
        assertEquals(newAnswers, p.getAnswer());
    }
    /**
     * Test de AnswerToString
     */
    @Test
    public void testAnswerToString() {
        Set<String> answers = new LinkedHashSet<>();
        answers.add("Basquet");
        answers.add("Padel");

        RespostaNoOrdenadaMultiple p = new RespostaNoOrdenadaMultiple(answers, pregunta, usuari);

        String expectedString = "Basquet&Padel";
        assertEquals(expectedString, p.answerToString());
    }
}