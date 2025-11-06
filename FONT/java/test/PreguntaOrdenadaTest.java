package test;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;

import domini.*;

public class PreguntaOrdenadaTest {
    /*
    !!
    !!
    !!!!
    !!
    FALTA ACABAR
     */

    private PreguntaOrdenada pregunta;

    // Stubs de Resposta i Pregunta
    private RespostaOrdenada r1;
    private RespostaOrdenada r2;
    private RespostaOrdenada r3;
    private RespostaOrdenada r4;
    private RespostaOrdenada r5;

    private Enquesta enquesta;

    @Before
    public void setUp() {
        // Inicialitzem
        ArrayList<String> opcions = new ArrayList<>();
        opcions.add("Opcio 1");
        opcions.add("Opcio 2");
        opcions.add("Opcio 3");
        opcions.add("Opcio 4");
        opcions.add("Opcio 5");
        pregunta = new PreguntaOrdenada();
        pregunta.setOpcions(opcions);

        // Creem mocks per les respostes i preguntes
        r1 = mock(RespostaOrdenada.class);
        r2 = mock(RespostaOrdenada.class);
        r3 = mock(RespostaOrdenada.class);
        r4 = mock(RespostaOrdenada.class);
        r5 = mock(RespostaOrdenada.class);

        enquesta = mock(Enquesta.class);
    }

    @Test
    public void testConstructorSimple() {
        PreguntaOrdenada p = new PreguntaOrdenada();
        assertNull(p.getQuestion());
        assertFalse(p.getObligatori());
    }

    @Test
    public void testConstructorComplet() {
        ArrayList<String> opcions = new ArrayList<>();
        opcions.add("Opcio 1");
        opcions.add("Opcio 2");
        PreguntaOrdenada p = new PreguntaOrdenada("Pregunta de prova", true, enquesta, opcions);
        assertEquals("Pregunta de prova", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());
    }

    @Test
    public void testSettersGetters() {
        PreguntaOrdenada p = new PreguntaOrdenada();
        p.setObligatori(true);
        assertTrue(p.getObligatori());
        ArrayList<String> opcions = new ArrayList<>();
        opcions.add("Opcio A");
        opcions.add("Opcio B");
        p.setOpcions(opcions);
        assertEquals(opcions, p.getOpcions());
        opcions.add("Opcio C");
        p.setOpcio("Opcio C");
        assertEquals(opcions, p.getOpcions());
    }

    @Test
    public void testDistanceComplet() {


        when(r1.getAnswer()).thenReturn(1);
        when(r2.getAnswer()).thenReturn(4); //5 opcions
        double dist = pregunta.distance(r1, r2);
        //(4-1)/(5-1) = 3/4 = 0.75
        assertEquals(0.75, dist, 0.0001);
    }

    @Test
    public void testCalculaCentroidBuit() {
        ArrayList<Resposta<?>> respostes = new ArrayList<>();
        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertEquals(RespostaOrdenada.class, centroid.getClass());
        assertEquals(0 ,centroid.getAnswer());
        respostes.add(r1);
        when(r1.getAnswer()).thenReturn(null);
        centroid = pregunta.calculaCentroid(respostes);
        assertEquals(RespostaOrdenada.class, centroid.getClass());
        assertEquals(0 ,centroid.getAnswer());
    }

    @Test
    public void testCalculaCentroid() {
        ArrayList<Resposta<?>> respostes = new ArrayList<>();

        when(r1.getAnswer()).thenReturn(0);
        when(r2.getAnswer()).thenReturn(2);
        when(r3.getAnswer()).thenReturn(0);
        when(r4.getAnswer()).thenReturn(2);
        when(r5.getAnswer()).thenReturn(0);

        respostes.add(r1);
        respostes.add(r2);
        respostes.add(r3);
        respostes.add(r4);
        respostes.add(r5);

        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertNotNull(centroid);
        assertTrue(centroid instanceof RespostaOrdenada);
        assertEquals(Integer.valueOf(0), ((RespostaOrdenada) centroid).getAnswer());
    }

    @Test
    public void testCrearResposta() {
        Usuari usuari = mock(Usuari.class);
        Resposta<?> resposta = pregunta.crearResposta(10, usuari);
        assertNotNull(resposta);
        assertTrue(resposta instanceof RespostaOrdenada);
        assertEquals(pregunta, resposta.getPregunta());
        assertEquals(usuari, resposta.getUsuari());
    }
}