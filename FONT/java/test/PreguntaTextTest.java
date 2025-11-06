package test;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import domini.*;

public class PreguntaTextTest {
    /*
    !!
    !!
    !!!!
    !!
    FALTA ACABAR
     */

    private PreguntaText pregunta;

    // Stubs de Resposta i Pregunta
    private RespostaText r1;
    private RespostaText r2;
    private RespostaText r3;
    private RespostaText r4;
    private RespostaText r5;
    private RespostaText r6;
    private RespostaText r7;
    private RespostaText r8;

    private Enquesta enquesta;

    @Before
    public void setUp() {
        // Inicialitzem
        pregunta = new PreguntaText();

        // Creem mocks per les respostes i preguntes
        r1 = mock(RespostaText.class);
        r2 = mock(RespostaText.class);
        r3 = mock(RespostaText.class);
        r4 = mock(RespostaText.class);
        r5 = mock(RespostaText.class);
        r6 = mock(RespostaText.class);
        r7 = mock(RespostaText.class);
        r8 = mock(RespostaText.class);

        enquesta = mock(Enquesta.class);
    }

    @Test
    public void testConstructorSimple() {
        PreguntaText p = new PreguntaText();
        assertNull(p.getQuestion());
        assertFalse(p.getObligatori());
    }

    @Test
    public void testConstructorComplet() {
        PreguntaText p = new PreguntaText("Pregunta de prova", true, enquesta);
        assertEquals("Pregunta de prova", p.getQuestion());
        assertTrue(p.getObligatori());
    }

    @Test
    public void testSettersGetters() {
        pregunta.setObligatori(true);
        assertTrue(pregunta.getObligatori());
    }

    @Test
    public void testDistanceComplet() {
        when(r1.getAnswer()).thenReturn("hola");
        when(r2.getAnswer()).thenReturn("holo");

        double dist = pregunta.distance(r1, r2);
        assertTrue(dist >= 0 && dist <= 1);
    }

    @Test
    public void testCalculaCentroidBuit() {
        ArrayList<Resposta<?>> respostes = new ArrayList<>();
        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertEquals(RespostaText.class, centroid.getClass());
        assertEquals("" ,centroid.getAnswer());
        respostes.add(r1);
        when(r1.getAnswer()).thenReturn(null);
        centroid = pregunta.calculaCentroid(respostes);
        assertEquals(RespostaText.class, centroid.getClass());
        assertEquals("" ,centroid.getAnswer());
    }

    @Test
    public void testCalculaCentroid() {
        when(r1.getAnswer()).thenReturn("ha estat un bon dia i el test m'ha anat be");
        when(r2.getAnswer()).thenReturn("dema hi ha partit de basquet");
        when(r3.getAnswer()).thenReturn("avui ha passat de tot");
        when(r4.getAnswer()).thenReturn("Fa dos dies vam tenir el test");
        when(r5.getAnswer()).thenReturn("s'ha passat tot el dia fent el test");
        when(r6.getAnswer()).thenReturn("ha passat de tot al poble");
        when(r7.getAnswer()).thenReturn("no parlem massa del passat");
        when(r8.getAnswer()).thenReturn("vaig a passar la planta al test");


        ArrayList<Resposta<?>> respostes = new ArrayList<>();
        respostes.add(r1);
        respostes.add(r2);
        respostes.add(r3);
        respostes.add(r4);
        respostes.add(r5);
        respostes.add(r6);
        respostes.add(r7);
        respostes.add(r8);

        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertNotNull(centroid);
        assertTrue(centroid instanceof RespostaText);
        RespostaText respostaCentroid = (RespostaText) centroid;
        String s = respostaCentroid.getAnswer();
        List<String> paraulesResultat = Arrays.asList(s.split("\\s+"));
        // 2. Comprovem que hi ha el nombre correcte de paraules
        assertEquals(4, paraulesResultat.size());

        // 3. Comprovem que conté TOTES les paraules esperades (independentment de l'ordre)
        assertTrue(paraulesResultat.contains("ha"));
        assertTrue(paraulesResultat.contains("passat"));
        assertTrue(paraulesResultat.contains("el"));
        assertTrue(paraulesResultat.contains("test"));
    }

    @Test
    public void testCrearResposta() {
        Resposta<?> resposta = pregunta.crearResposta("exemple", null);
        assertNotNull(resposta);
        assertTrue(resposta instanceof RespostaText);
        RespostaText respostaText = (RespostaText) resposta;
        assertEquals("exemple", respostaText.getAnswer());
    }
}