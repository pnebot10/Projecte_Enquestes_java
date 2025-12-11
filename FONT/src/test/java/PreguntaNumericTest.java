import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import domini.*;

import java.util.ArrayList;

public class PreguntaNumericTest {

    private PreguntaNumeric pregunta;

    private RespostaNumeric r1;
    private RespostaNumeric r2;
    private RespostaNumeric r3;
    private RespostaNumeric r4;
    private  RespostaNumeric r5;


    @Before
    public void setUp() {
        // Inicialitzem
        pregunta = new PreguntaNumeric();

        r1 = mock(RespostaNumeric.class);
        r2 = mock(RespostaNumeric.class);
        r3 = mock(RespostaNumeric.class);
        r4 = mock(RespostaNumeric.class);
        r5 = mock(RespostaNumeric.class);

    }

    @Test
    public void testConstructorSimple() {
        PreguntaNumeric p = new PreguntaNumeric();
        assertEquals(PreguntaNumeric.class, p.getClass());
        assertNull(p.getvMax());
        assertNull(p.getvMin());
    }

    @Test
    public void testConstructorComplet() {
        PreguntaNumeric p = new PreguntaNumeric("Pregunta Test", true);
        assertEquals("Pregunta Test", p.getQuestion());
        assertTrue(p.getObligatori());
        assertNull(p.getvMax());
        assertNull(p.getvMin());
    }

    @Test
    public void testSettersGetters() {
        PreguntaNumeric p = new PreguntaNumeric();
        p.setvMin(10.0);
        p.setvMax(100.0);
        assertEquals(Double.valueOf(10.0), p.getvMin());
        assertEquals(Double.valueOf(100.0), p.getvMax());

        p.setvMin(5.0);
        p.setvMax(150.0);
        assertEquals(Double.valueOf(5.0), p.getvMin());
        assertEquals(Double.valueOf(150.0), p.getvMax());

        p.setvMin(10.0);
        p.setvMax(100.0);
        assertEquals(Double.valueOf(5.0), p.getvMin());
        assertEquals(Double.valueOf(150.0), p.getvMax());
    }

    @Test
    public void testDistanceComplet() {
        //Provant null-null, null-valor, valor-null, valor-valor
        when(r1.getAnswer()).thenReturn(null);
        when(r2.getAnswer()).thenReturn(null);
        pregunta.setvMin(null);
        pregunta.setvMax(null);
        assertEquals(0.0, pregunta.distance(r1, r2), 0.0001);

        when(r1.getAnswer()).thenReturn(null);
        when(r2.getAnswer()).thenReturn(50.0);
        pregunta.setvMin(50.0);
        pregunta.setvMax(50.0);
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);

        when(r1.getAnswer()).thenReturn(50.0);
        when(r2.getAnswer()).thenReturn(null);
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);

        when(r2.getAnswer()).thenReturn(50.0);
        assertEquals(0.0, pregunta.distance(r1, r2), 0.0001);

        when(r1.getAnswer()).thenReturn(20.0);
        when(r2.getAnswer()).thenReturn(80.0);
        pregunta.setvMin(20.0);
        pregunta.setvMax(80.0);
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);

        //posem que el vMax i vMin son mes amplis que les respostes, en algun moment
        //algu ha respost amb aquests valors
        when(r1.getAnswer()).thenReturn(20.0);
        when(r2.getAnswer()).thenReturn(80.0);
        pregunta.setvMin(5.0);
        pregunta.setvMax(195.0);
        assertEquals(6.0/19.0, pregunta.distance(r1, r2), 0.0001);

        assertEquals(0.0, pregunta.distance(null, null), 0.0001);
        assertEquals(1.0, pregunta.distance(r1, null), 0.0001);
        assertEquals(1.0, pregunta.distance(null, r1), 0.0001);

        when(r1.getAnswer()).thenReturn(0.0);
        when(r2.getAnswer()).thenReturn(195.0);
        pregunta.setvMin(0.0);
        pregunta.setvMax(195.0);
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);
    }

    @Test
    public void testDistanciaZero() {
        when(r1.getAnswer()).thenReturn(0.0);
        when(r2.getAnswer()).thenReturn(0.0);
        pregunta.setvMin(0.0);
        pregunta.setvMax(0.0);
        assertEquals(0.0, pregunta.distance(r1, r2), 0.0001);
    }

    @Test
    public void testCalculaCentroidBuit() {
        //Sense respostes
        ArrayList<Resposta<?>> respostesBuides = new ArrayList<>();
        Resposta<?> centroidBuit = pregunta.calculaCentroid(respostesBuides);
        assertEquals(RespostaNumeric.class, centroidBuit.getClass());
        assertNull(null,centroidBuit.getAnswer());

        //Amb una resposta null
        respostesBuides.add(r1);
        when(r1.getAnswer()).thenReturn(null);
        centroidBuit = pregunta.calculaCentroid(respostesBuides);
        assertEquals(RespostaNumeric.class, centroidBuit.getClass());
        assertNull(centroidBuit.getAnswer());

        //Amb diverses respostes null i respostes normals
        respostesBuides.add(r2);
        respostesBuides.add(r3);
        respostesBuides.add(r4);
        when(r1.getAnswer()).thenReturn(1.0);
        when(r2.getAnswer()).thenReturn(null);
        when(r3.getAnswer()).thenReturn(null);
        when(r4.getAnswer()).thenReturn(7.0);
        centroidBuit = pregunta.calculaCentroid(respostesBuides);
        assertEquals(RespostaNumeric.class, centroidBuit.getClass());
        assertEquals(4.0, centroidBuit.getAnswer());

        //Amb el cjt de respostes null
        centroidBuit = pregunta.calculaCentroid(null);
        assertEquals(RespostaNumeric.class, centroidBuit.getClass());
        assertNull(centroidBuit.getAnswer());
    }

    @Test
    public void testCalculaCentroid() {
        ArrayList<Resposta<?>> respostes = new ArrayList<>();
        when(r1.getAnswer()).thenReturn(10.0);
        when(r2.getAnswer()).thenReturn(20.0);
        when(r3.getAnswer()).thenReturn(null);
        when(r4.getAnswer()).thenReturn(30.0);
        when(r5.getAnswer()).thenReturn(40.0);

        respostes.add(r1);
        respostes.add(r2);
        respostes.add(r3);
        respostes.add(r4);
        respostes.add(r5);

        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertNotNull(centroid);
        assertTrue(centroid instanceof RespostaNumeric);
        assertEquals(Double.valueOf(25.0), ((RespostaNumeric) centroid).getAnswer());
    }

    @Test
    public void testCrearResposta() {
        Usuari u = mock(Usuari.class);
        Resposta<?> ra = pregunta.crearResposta(55.0, u);
        pregunta.crearResposta(35.0, u);
        pregunta.crearResposta(28.0, u);
        pregunta.crearResposta(21.0, u);
        assertNotNull(ra);
        assertTrue(ra instanceof RespostaNumeric);
        assertEquals(Double.valueOf(55.0), ((RespostaNumeric) ra).getAnswer());
        assertEquals(21.0, pregunta.getvMin(), 0.0001);
        assertEquals(55.0, pregunta.getvMax(), 0.0001);
    }

    @Test
    public void testDesassociarResposta() {
        Usuari u = mock(Usuari.class);
        Resposta<?> ra = pregunta.crearResposta(55.0, u);
        Resposta<?> rab = pregunta.crearResposta(1000.0, u);
        Resposta<?> rac = pregunta.crearResposta(0.0, u);
        assertNotNull(ra);
        assertTrue(ra instanceof RespostaNumeric);
        assertEquals(Double.valueOf(55.0), ((RespostaNumeric) ra).getAnswer());
        assertEquals(1000.0, pregunta.getvMax(), 0.0001);
        assertEquals(0.0, pregunta.getvMin(), 0.0001);
        pregunta.desassociarResposta(rab);
        assertEquals(55.0, pregunta.getvMax(), 0.0001);
        assertEquals(0.0, pregunta.getvMin(), 0.0001);
        pregunta.desassociarResposta(rac);
        assertEquals(55.0, pregunta.getvMax(), 0.0001);
        assertEquals(55.0, pregunta.getvMin(), 0.0001);
        pregunta.desassociarResposta(ra);
        assertNull(pregunta.getvMax());
        assertNull(pregunta.getvMin());
    }

    @Test
    public void getInfoExportarTest() {
        PreguntaNumeric p = new PreguntaNumeric("Pregunta Test", true);
        p.setvMin(10.0);
        p.setvMax(100.0);
        String infoExportar = p.getInfoExportar();
        String expected = "/_/PreguntaNumeric/_/Pregunta Test/_/true";
        assertEquals(expected, infoExportar);
    }

    @Test
    public void testPreguntaToString() {
        ArrayList<String> opcions = new ArrayList<>();
        opcions.add("Opció 1");
        opcions.add("Opció 2");
        PreguntaNumeric p = new PreguntaNumeric("Pregunta de prova", true);
        String expected = "idPregunta = -1 pregunta: Pregunta de prova obligatoria: true";
        assertEquals(expected, p.preguntaToString(true, "u1"));
        Usuari u1 = mock(Usuari.class);
        when(r1.getUsuari()).thenReturn(u1);
        when(u1.getUsername()).thenReturn("u1");
        when(r1.answerToString()).thenReturn(String.valueOf(134.0));
        p.associarResposta(r1);
        expected += " la resposta es 134.0";
        assertEquals(expected, p.preguntaToString(true, "u1"));

    }
}