import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import domini.*;

import java.util.ArrayList;

public class PreguntaOrdenadaTest {

    private PreguntaOrdenada pregunta;

    private RespostaOrdenada r1;
    private RespostaOrdenada r2;
    private RespostaOrdenada r3;
    private RespostaOrdenada r4;
    private RespostaOrdenada r5;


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

        // enquesta no s'utilitza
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

        PreguntaOrdenada p = new PreguntaOrdenada("Pregunta de prova", true, opcions);
        assertEquals("Pregunta de prova", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());

        p = new PreguntaOrdenada(10, "Pregunta de prova", true, opcions);
        assertEquals("Pregunta de prova", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());
        assertEquals(10, p.getIdPregunta());

        opcions.add("Opcio 1");
        opcions.add("Opcio 2");
        p = new PreguntaOrdenada("Pregunta de prova", true, opcions);
        assertEquals("Pregunta de prova", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());

        p = new PreguntaOrdenada(10, "Pregunta de prova", true, opcions);
        assertEquals("Pregunta de prova", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());
        assertEquals(10, p.getIdPregunta());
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
        //1, 2, 3, 4, 5
        ArrayList<String> opcions = new ArrayList<>();
        opcions.add("Opcio 1");
        opcions.add("Opcio 2");
        opcions.add("Opcio 3");
        opcions.add("Opcio 4");
        opcions.add("Opcio 5");
        pregunta.setOpcions(opcions);

        when(r1.getAnswer()).thenReturn(1);
        when(r2.getAnswer()).thenReturn(5); //5 opcions
        //5-1 -> 4 / (5-1) = 1.0 dist. max.
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn(1);
        when(r2.getAnswer()).thenReturn(1); //5 opcions
        assertEquals(0.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn(2);
        when(r2.getAnswer()).thenReturn(1); //5 opcions
        assertEquals(0.25, pregunta.distance(r1, r2), 0.0001);

        assertEquals(0.0, pregunta.distance(null, null), 0.0001);
        when(r1.getAnswer()).thenReturn(2);
        when(r2.getAnswer()).thenReturn(1); //5 opcions
        assertEquals(1.0, pregunta.distance(null, r2), 0.0001);
        assertEquals(1.0, pregunta.distance(r1, null), 0.0001);

        when(r1.getAnswer()).thenReturn(null);
        when(r2.getAnswer()).thenReturn(1); //5 opcions
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);
        assertEquals(1.0, pregunta.distance(r1, null), 0.0001);
        assertEquals(0.0, pregunta.distance(r1, r1), 0.0001);

    }

    @Test
    public void testCalculaCentroidBuit() {
        ArrayList<Resposta<?>> respostes = new ArrayList<>();
        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertEquals(RespostaOrdenada.class, centroid.getClass());
        assertNull(centroid.getAnswer());

        respostes.add(r1);
        when(r1.getAnswer()).thenReturn(null);
        centroid = pregunta.calculaCentroid(respostes);
        assertEquals(RespostaOrdenada.class, centroid.getClass());
        assertNull(centroid.getAnswer());

        respostes.add(r2);
        respostes.add(r3);
        respostes.add(r4);
        when(r1.getAnswer()).thenReturn(1);
        when(r2.getAnswer()).thenReturn(null);
        when(r3.getAnswer()).thenReturn(null);
        when(r4.getAnswer()).thenReturn(3);
        centroid = pregunta.calculaCentroid(respostes);
        assertEquals(RespostaOrdenada.class, centroid.getClass());
        assertEquals(1, centroid.getAnswer());

        centroid = pregunta.calculaCentroid(null);
        assertEquals(RespostaOrdenada.class, centroid.getClass());
        assertNull(centroid.getAnswer());
    }

    @Test
    public void testCalculaCentroid() {
        ArrayList<Resposta<?>> respostes = new ArrayList<>();

        when(r1.getAnswer()).thenReturn(1);
        when(r2.getAnswer()).thenReturn(2);
        when(r3.getAnswer()).thenReturn(1);
        when(r4.getAnswer()).thenReturn(2);
        when(r5.getAnswer()).thenReturn(1);

        respostes.add(r1);
        respostes.add(r2);
        respostes.add(r3);
        respostes.add(r4);
        respostes.add(r5);

        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertNotNull(centroid);
        assertTrue(centroid instanceof RespostaOrdenada);
        assertEquals(Integer.valueOf(1), ((RespostaOrdenada) centroid).getAnswer());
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