import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import domini.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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

    // (enquesta no s'utilitza en aquests tests)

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

        // enquesta no s'utilitza
    }

    @Test
    public void testConstructorSimple() {
        PreguntaText p = new PreguntaText();
        assertNull(p.getQuestion());
        assertFalse(p.getObligatori());
    }

    @Test
    public void testConstructorComplet() {
        PreguntaText p = new PreguntaText("Pregunta de prova", true);
        assertEquals("Pregunta de prova", p.getQuestion());
        assertTrue(p.getObligatori());
    }

    @Test
    public void testSettersGetters() {
        pregunta.setObligatori(true);
        assertTrue(pregunta.getObligatori());
    }

    @Test
    public void testDistanciaComplet() {
        when(r1.getAnswer()).thenReturn("hola");
        when(r2.getAnswer()).thenReturn("holo");
        assertEquals(0.25, pregunta.distance(r1, r2), 0.01);

        when(r1.getAnswer()).thenReturn("ha estat un bon dia i el test m'ha anat be");
        when(r2.getAnswer()).thenReturn("");
        assertEquals(1, pregunta.distance(r1, r2), 0.0);

        when(r2.getAnswer()).thenReturn("ha estat un bon dia i el test m'ha anat be");
        when(r1.getAnswer()).thenReturn("");
        assertEquals(1, pregunta.distance(r1, r2), 0.0);

        //Si son iguals retorna 0, si no 1
        when(r2.getAnswer()).thenReturn("");
        when(r1.getAnswer()).thenReturn("");
        assertEquals(0, pregunta.distance(r1, r2), 0.0);
        assertEquals(0, pregunta.distance(null, null), 0.0);
        assertEquals(1, pregunta.distance(r1, null), 0.0);
        assertEquals(1, pregunta.distance(null, r2), 0.0);

        //Si son iguals retorna 0, si no 1
        when(r2.getAnswer()).thenReturn("a");
        when(r1.getAnswer()).thenReturn("a");
        assertEquals(0, pregunta.distance(r1, r2), 0.0);
        assertEquals(0, pregunta.distance(null, null), 0.0);
        assertEquals(1, pregunta.distance(r1, null), 0.0);
        assertEquals(1, pregunta.distance(null, r2), 0.0);

        //Canvien 4 lletres de 16
        when(r2.getAnswer()).thenReturn("Hola em dic Marc");
        when(r1.getAnswer()).thenReturn("Hola em dic Joan");
        assertEquals(0.25, pregunta.distance(r1, r2), 0.0);

        //Canvien 5 lletres de 5
        when(r2.getAnswer()).thenReturn("Pilota");
        when(r1.getAnswer()).thenReturn("Futbol");
        assertEquals(1, pregunta.distance(r1, r2), 0.0);

        //Canvien 0 lletres
        when(r2.getAnswer()).thenReturn("Gos");
        when(r1.getAnswer()).thenReturn("Gos");
        assertEquals(0, pregunta.distance(r1, r2), 0.0);

        //Diferent longitud
        when(r1.getAnswer()).thenReturn("Test1");
        when(r2.getAnswer()).thenReturn("ha estat un bon dia i el test m'ha anat be");
        assertEquals(0.4, pregunta.distance(r1, r2), 0.0);
    }

    @Test
    public void testCalculaCentroidBuit() {
        //Sense respostes
        ArrayList<Resposta<?>> respostes = new ArrayList<>();
        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertEquals(RespostaText.class, centroid.getClass());
        assertNull(centroid.getAnswer());

        //Amb una resposta null
        respostes.add(r1);
        when(r1.getAnswer()).thenReturn(null);
        centroid = pregunta.calculaCentroid(respostes);
        assertEquals(RespostaText.class, centroid.getClass());
        assertNull(centroid.getAnswer());

        //Amb diverses respostes null i respostes normals
        respostes.add(r2);
        respostes.add(r3);
        respostes.add(r4);
        when(r1.getAnswer()).thenReturn("hola");
        when(r2.getAnswer()).thenReturn("");
        when(r3.getAnswer()).thenReturn(null);
        when(r4.getAnswer()).thenReturn("adeu");
        centroid = pregunta.calculaCentroid(respostes);
        assertEquals(RespostaText.class, centroid.getClass());
        assertEquals("hola adeu", centroid.getAnswer());

        //Amb el cjt de respostes null
        centroid = pregunta.calculaCentroid(null);
        assertEquals(RespostaText.class, centroid.getClass());
        assertNull(centroid.getAnswer());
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
        // Comprovem que hi ha el nombre correcte de paraules
        assertEquals(4, paraulesResultat.size());

        //Comprovem que conté TOTES les paraules esperades (independentment de l'ordre)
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