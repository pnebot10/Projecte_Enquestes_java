package test;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;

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
    @test
    public void testSetAnswer() {
        RespostaNoOrdenadaUnica p = new RespostaNoOrdenadaUnica("Blau", pregunta, usuari);
        p.setAnswer("Vermell");
        assertEquals("Vermell", p.getAnswer());
    }


}