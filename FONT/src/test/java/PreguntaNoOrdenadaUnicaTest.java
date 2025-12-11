import Excepcions.FormatRespostaIncorrecte;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import domini.*;

import java.util.ArrayList;


public class PreguntaNoOrdenadaUnicaTest {

    private PreguntaNoOrdenadaUnica pregunta;

    private RespostaNoOrdenadaUnica r1;
    private RespostaNoOrdenadaUnica r2;
    private RespostaNoOrdenadaUnica r3;
    private RespostaNoOrdenadaUnica r4;
    private  RespostaNoOrdenadaUnica r5;


    @Before
    public void setUp() {
        // Inicialitzem
        pregunta = new PreguntaNoOrdenadaUnica();

        // Creem mocks per les respostes i preguntes
        r1 = mock(RespostaNoOrdenadaUnica.class);
        r2 = mock(RespostaNoOrdenadaUnica.class);
        r3 = mock(RespostaNoOrdenadaUnica.class);
        r4 = mock(RespostaNoOrdenadaUnica.class);
        r5 = mock(RespostaNoOrdenadaUnica.class);

    }


    @Test
    public void testConstructorSimple() {
        PreguntaNoOrdenadaUnica p = new PreguntaNoOrdenadaUnica();
        assertEquals(PreguntaNoOrdenadaUnica.class, p.getClass());
    }

    @Test
    public void testConstructorComplet() {
        ArrayList<String> opcions = new ArrayList<String>();


        PreguntaNoOrdenadaUnica p = new PreguntaNoOrdenadaUnica("Pregunta Test", true, opcions);
        assertEquals("Pregunta Test", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());
        assertEquals(-1, p.getIdPregunta());

        p = new PreguntaNoOrdenadaUnica(10, "Pregunta Test", true, opcions);
        assertEquals("Pregunta Test", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());
        assertEquals(10, p.getIdPregunta());

        opcions.add("Opció 1");
        opcions.add("Opció 2");
        opcions.add(null);

        p = new PreguntaNoOrdenadaUnica("Pregunta Test", true, opcions);
        assertEquals("Pregunta Test", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());
        assertEquals(-1, p.getIdPregunta());

        p = new PreguntaNoOrdenadaUnica(10, "Pregunta Test", true, opcions);
        assertEquals("Pregunta Test", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());
        assertEquals(10, p.getIdPregunta());
    }

    @Test
    public void testDistanceComplet() {
        when(r1.getAnswer()).thenReturn(null);
        when(r2.getAnswer()).thenReturn(null);
        assertEquals(0.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn(null);
        when(r2.getAnswer()).thenReturn("");
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn("");
        when(r2.getAnswer()).thenReturn(null);
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn("");
        when(r2.getAnswer()).thenReturn("");
        assertEquals(0.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn("A");
        when(r2.getAnswer()).thenReturn("A");
        assertEquals(0.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn("A");
        when(r2.getAnswer()).thenReturn("B");
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn("");
        when(r2.getAnswer()).thenReturn("A");
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn("A");
        when(r2.getAnswer()).thenReturn("");
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);

        assertEquals(1.0, pregunta.distance(r1, null), 0.0001);
        assertEquals(1.0, pregunta.distance(null, r1), 0.0001);
        assertEquals(0.0, pregunta.distance(null, null), 0.0001);
        assertEquals(1.0, pregunta.distance(r2, null), 0.0001);
        assertEquals(1.0, pregunta.distance(null, r2), 0.0001);

    }

    @Test
    public void testCalculaCentroidBuit() {
        ArrayList<Resposta<?>> respostes = new ArrayList<>();
        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertNotNull(centroid);
        assertTrue(centroid instanceof RespostaNoOrdenadaUnica);
        String centroidAnsStr = (String) centroid.getAnswer();
        assertNull(centroidAnsStr);

        when(r1.getAnswer()).thenReturn(null);
        when(r2.getAnswer()).thenReturn("");
        when(r3.getAnswer()).thenReturn("hola");
        when(r4.getAnswer()).thenReturn("adeu");
        when(r5.getAnswer()).thenReturn(null);
        respostes.add(r1);
        respostes.add(r2);
        respostes.add(r3);
        respostes.add(r4);
        respostes.add(r5);
        centroid = pregunta.calculaCentroid(respostes);
        assertNotNull(centroid);
        assertTrue(centroid instanceof RespostaNoOrdenadaUnica);
        centroidAnsStr = (String) centroid.getAnswer();
        assertEquals("hola", centroidAnsStr);

        when(r1.getAnswer()).thenReturn(null);
        when(r2.getAnswer()).thenReturn(null);
        when(r3.getAnswer()).thenReturn(null);
        when(r4.getAnswer()).thenReturn(null);
        when(r5.getAnswer()).thenReturn(null);
        centroid = pregunta.calculaCentroid(respostes);
        assertNotNull(centroid);
        assertTrue(centroid instanceof RespostaNoOrdenadaUnica);
        centroidAnsStr = (String) centroid.getAnswer();
        assertNull(centroidAnsStr);
        when(r1.getAnswer()).thenReturn("");
        when(r2.getAnswer()).thenReturn("");
        when(r3.getAnswer()).thenReturn("");
        when(r4.getAnswer()).thenReturn("");
        when(r5.getAnswer()).thenReturn("");
        centroid = pregunta.calculaCentroid(respostes);
        assertNotNull(centroid);
        assertTrue(centroid instanceof RespostaNoOrdenadaUnica);
        centroidAnsStr = (String) centroid.getAnswer();
        assertNull(centroidAnsStr);

        centroid = pregunta.calculaCentroid(null);
        assertNotNull(centroid);
        assertTrue(centroid instanceof RespostaNoOrdenadaUnica);
        centroidAnsStr = (String) centroid.getAnswer();
        assertNull(centroidAnsStr);
    }

    @Test
    public void testCalculaCentroid() {
        ArrayList<Resposta<?>> respostes = new ArrayList<>();

        when(r1.getAnswer()).thenReturn("A");
        when(r2.getAnswer()).thenReturn("B");
        when(r3.getAnswer()).thenReturn("A");
        when(r4.getAnswer()).thenReturn("C");
        when(r5.getAnswer()).thenReturn("A");

        respostes.add(r1);
        respostes.add(r2);
        respostes.add(r3);
        respostes.add(r4);
        respostes.add(r5);

        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertNotNull(centroid);
        assertTrue(centroid instanceof RespostaNoOrdenadaUnica);
        assertEquals("A", ((RespostaNoOrdenadaUnica) centroid).getAnswer());
    }

    @Test
    public void testCrearResposta() {
        ArrayList<String> opcions = new ArrayList<String>();
        opcions.add("Blau");
        opcions.add("Vermell");

        PreguntaNoOrdenadaUnica p = new PreguntaNoOrdenadaUnica("Color preferit", true, opcions);
        Usuari usuari = mock(Usuari.class);

        Object respostaObj = "Blau";

        assertTrue(p.isRespostaValida(respostaObj));
        Resposta<?> resposta = p.crearResposta(respostaObj, usuari);
        assertNotNull(resposta);
        assertTrue(resposta instanceof RespostaNoOrdenadaUnica);
        assertEquals("Blau", ((RespostaNoOrdenadaUnica) resposta).getAnswer());
    }

    @Test
    public void esborrarPreguntaTest() {
        PreguntaNoOrdenadaUnica p = new PreguntaNoOrdenadaUnica();
        p.associarResposta(r1);
        p.associarResposta(r2);
        assertEquals(2, p.getRespostes().size());
        p.esborrarPregunta();
        assertEquals(0, p.getRespostes().size());
        p.esborrarPregunta();
        assertEquals(0, p.getRespostes().size());

    }

    @Test
    public void formatRespostaTest() {
        PreguntaNoOrdenadaUnica p = new PreguntaNoOrdenadaUnica();
        p.setOpcio("Vermell");
        p.setOpcio("Verd");
        String ans = "Vermell";
        assertTrue(p.isRespostaValida(ans));
    }

    @Test (expected = FormatRespostaIncorrecte.class)
    public void formatRespostaTestInvalid() {
        PreguntaNoOrdenadaUnica p = new PreguntaNoOrdenadaUnica();
        p.setOpcio("Vermell");
        p.setOpcio("Verd");
        String ans = "Vermell&VerdAWDAWD";
        assertTrue(p.isRespostaValida(ans));
    }

    @Test
    public void desassociarRespostaTest() {
        PreguntaNoOrdenadaUnica p = new PreguntaNoOrdenadaUnica();
        p.associarResposta(r1);
        p.associarResposta(r2);
        assertEquals(2, p.getRespostes().size());
        p.desassociarResposta(r1);
        assertEquals(1, p.getRespostes().size());
        p.desassociarResposta(r1);
        assertEquals(1, p.getRespostes().size());
        p.desassociarResposta(r2);
        assertEquals(0, p.getRespostes().size());
        p.desassociarResposta(r2);
        assertEquals(0, p.getRespostes().size());
        p.desassociarResposta(null);
        assertEquals(0, p.getRespostes().size());
        RespostaText rt = mock(RespostaText.class);
        p.desassociarResposta(rt);
        assertEquals(0, p.getRespostes().size());
    }

    @Test
    public void associarRespostaTest() {
        PreguntaNoOrdenadaUnica p = new PreguntaNoOrdenadaUnica();
        p.associarResposta(r1);
        p.associarResposta(r2);
        p.associarResposta(null);
        RespostaText rt = mock(RespostaText.class);
        p.associarResposta(rt);
        assertEquals(2, p.getRespostes().size());
    }

    @Test
    public void testPreguntaToString() {
        ArrayList<String> opcions = new ArrayList<>();
        opcions.add("Opció 1");
        opcions.add("Opció 2");
        PreguntaNoOrdenadaUnica p = new PreguntaNoOrdenadaUnica("Pregunta de prova", true, opcions);
        String expected = "idPregunta = -1 pregunta: Pregunta de prova obligatoria: true opcions: Opció 1 Opció 2 ";
        assertEquals(expected, p.preguntaToString(true, "u1"));
        Usuari u1 = mock(Usuari.class);
        when(r1.getUsuari()).thenReturn(u1);
        when(u1.getUsername()).thenReturn("u1");
        when(r1.answerToString()).thenReturn("Blau&Verd");
        p.associarResposta(r1);
        expected += "la resposta es Blau&Verd";
        assertEquals(expected, p.preguntaToString(true, "u1"));

    }
}