import Excepcions.FormatRespostaIncorrecte;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import domini.*;

import java.util.ArrayList;
import java.util.FormatFlagsConversionMismatchException;
import java.util.LinkedHashSet;
import java.util.Set;

public class PreguntaNoOrdenadaMultipleTest {

    private PreguntaNoOrdenadaMultiple pregunta;

    private RespostaNoOrdenadaMultiple r1;
    private RespostaNoOrdenadaMultiple r2;
    private RespostaNoOrdenadaMultiple r3;
    private RespostaNoOrdenadaMultiple r4;
    private  RespostaNoOrdenadaMultiple r5;

    // enquesta no s'utilitza en aquests tests

    @Before
    public void setUp() {
        // Inicialitzem
        pregunta = new PreguntaNoOrdenadaMultiple();

        r1 = mock(RespostaNoOrdenadaMultiple.class);
        r2 = mock(RespostaNoOrdenadaMultiple.class);
        r3 = mock(RespostaNoOrdenadaMultiple.class);
        r4 = mock(RespostaNoOrdenadaMultiple.class);
        r5 = mock(RespostaNoOrdenadaMultiple.class);

    }

    @Test
    public void testConstructorSimple() {
        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple();
        assertEquals(PreguntaNoOrdenadaMultiple.class, p.getClass());
    }

    @Test
    public void testConstructorComplet() {
        ArrayList<String> opcions = new ArrayList<>();
        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple("Pregunta Test", true, opcions);
        assertEquals("Pregunta Test", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());
        assertEquals(-1, p.getIdPregunta());
        p = new PreguntaNoOrdenadaMultiple(10,"Pregunta Test", true, opcions);
        assertEquals("Pregunta Test", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());
        assertEquals(10, p.getIdPregunta());

        opcions.add("Opció 1");
        opcions.add("Opció 2");
        opcions.add(null);

        p = new PreguntaNoOrdenadaMultiple("Pregunta Test", true, opcions);
        assertEquals("Pregunta Test", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());

        p = new PreguntaNoOrdenadaMultiple(10,"Pregunta Test", true, opcions);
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
        when(r2.getAnswer()).thenReturn(new LinkedHashSet<>());
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn(new LinkedHashSet<>());
        when(r2.getAnswer()).thenReturn(null);
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn(new LinkedHashSet<>());
        when(r2.getAnswer()).thenReturn(new LinkedHashSet<>());
        assertEquals(0.0, pregunta.distance(r1, r2), 0.0001);

        assertEquals(1.0, pregunta.distance(r1, null), 0.0001);
        assertEquals(1.0, pregunta.distance(null, r1), 0.0001);
        assertEquals(0.0, pregunta.distance(null, null), 0.0001);


        Set<String> ans1 = new LinkedHashSet<>();
        Set<String> ans2 = new LinkedHashSet<>();
        ans1.add("1");
        ans1.add("2");
        ans2.add("3");
        when(r1.getAnswer()).thenReturn(ans1);
        when(r2.getAnswer()).thenReturn(ans2);
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);
        assertEquals(1.0 , pregunta.distance(null, r1), 0.0001);
        assertEquals(1.0 , pregunta.distance(r1, null), 0.0001);

        Set<String> s = new LinkedHashSet<>();
        when(r1.getAnswer()).thenReturn(ans1);
        when(r2.getAnswer()).thenReturn(s);
        assertEquals(1.0 , pregunta.distance(r2, r1), 0.0001);

        ans1.clear();
        ans2.clear();
        ans1.add("A");
        ans1.add("B");
        ans2.add("B");
        ans2.add("C");
        when(r1.getAnswer()).thenReturn(ans1);
        when(r2.getAnswer()).thenReturn(ans2);
        // Intersecció = {B}, Unió = {A, B, C} => Jaccard = 1/3 => Distance = 1 - 1/3 = 2/3
        assertEquals(2.0 / 3.0, pregunta.distance(r1, r2), 0.0001);

        ans1.clear();
        ans2.clear();
        ans1.add("X");
        ans1.add("Y");
        ans2.add("X");
        ans2.add("Y");
        when(r1.getAnswer()).thenReturn(ans1);
        when(r2.getAnswer()).thenReturn(ans2);
        // Intersecció = {X, Y}, Unió = {X, Y} => Jaccard = 2/2 => Distance = 1 - 1 = 0
        assertEquals(0.0, pregunta.distance(r1, r2), 0.0001);

        ans1.clear();
        ans2.clear();
        ans1.add("");
        ans2.add("");
        ans2.add("hola");
        when(r1.getAnswer()).thenReturn(ans1);
        when(r2.getAnswer()).thenReturn(ans2);
        assertEquals(0.5, pregunta.distance(r1, r2), 0.0001);

        assertEquals(1.0, pregunta.distance(r1, null), 0.0001);
        assertEquals(1.0, pregunta.distance(null, r1), 0.0001);


    }

    @Test
    public void testCalculaCentroidBuit() {
        ArrayList<Resposta<?>> respostes = new ArrayList<>();
        Set<String> ans1 = new LinkedHashSet<>();
        when(r1.getAnswer()).thenReturn(ans1);
        when(r2.getAnswer()).thenReturn(null);
        when(r3.getAnswer()).thenReturn(null);
        Set<String> ans4 = new LinkedHashSet<>();
        when(r4.getAnswer()).thenReturn(ans4);
        Set<String> ans5 = new LinkedHashSet<>();
        when(r5.getAnswer()).thenReturn(ans5);

        respostes.add(r1);
        respostes.add(r2);
        respostes.add(r3);
        respostes.add(r4);
        respostes.add(r5);

        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertTrue(centroid instanceof RespostaNoOrdenadaMultiple);
        assertNull(((RespostaNoOrdenadaMultiple) centroid).getAnswer());

        ans5.add("Hola");
        centroid = pregunta.calculaCentroid(respostes);
        assertTrue(centroid instanceof RespostaNoOrdenadaMultiple);
        Set<String> r = new LinkedHashSet<>();
        r.add("Hola");
        assertEquals(r , ((RespostaNoOrdenadaMultiple) centroid).getAnswer());

        //Amb el cjt de respostes null
        centroid = pregunta.calculaCentroid(null);
        assertEquals(RespostaNoOrdenadaMultiple.class, centroid.getClass());
        assertNull(centroid.getAnswer());
    }

    @Test
    public void testCalculaCentroid() {
        ArrayList<Resposta<?>> respostes = new ArrayList<>();

        Set<String> ans1 = new LinkedHashSet<>();
        ans1.add("A");
        ans1.add("B");
        when(r1.getAnswer()).thenReturn(ans1);

        Set<String> ans2 = new LinkedHashSet<>();
        ans2.add("B");
        ans2.add("C");
        when(r2.getAnswer()).thenReturn(ans2);

        Set<String> ans3 = new LinkedHashSet<>();
        ans3.add("A");
        ans3.add("C");
        when(r3.getAnswer()).thenReturn(ans3);

        Set<String> ans4 = new LinkedHashSet<>();
        ans4.add("D");
        ans4.add("E");
        when(r4.getAnswer()).thenReturn(ans4);

        Set<String> ans5 = new LinkedHashSet<>();
        ans5.add("F");
        ans5.add("X");
        when(r5.getAnswer()).thenReturn(ans5);

        respostes.add(r1);
        respostes.add(r2);
        respostes.add(r3);
        respostes.add(r4);
        respostes.add(r5);

        RespostaNoOrdenadaMultiple centroid = (RespostaNoOrdenadaMultiple) pregunta.calculaCentroid(respostes);
        assertNotNull(centroid);

        Set<String> centroidAns = centroid.getAnswer();
        // Les opcions A, B i C apareixen 2 vegades cadascuna, per tant totes haurien d'estar al centroid
        assertTrue(centroidAns.contains("A"));
        assertTrue(centroidAns.contains("B"));
        assertTrue(centroidAns.contains("C"));
        assertEquals(3, centroidAns.size());
    }

    @Test
    public void testCrearResposta() {
        //Format per respondre una pregunta no ordenada multiple: [1, 2, ...](posar nombre opcions en ordre creixent)
        ArrayList<String> opcions = new ArrayList<>();
        opcions.add("Blau");
        opcions.add("Vermell");
        opcions.add("Verd");

        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple("Quin és el teu color preferit?", true, opcions);
        String respostaData = "Blau&Vermell"; // Resposta que selecciona "Blau" i "Vermell"
        Usuari usuari = mock(Usuari.class);

        assertTrue(p.isRespostaValida(respostaData));
        Resposta<?> resposta = p.crearResposta(respostaData, usuari);
        assertNotNull(resposta);
        assertTrue(resposta instanceof RespostaNoOrdenadaMultiple);
        //no cal mirar que es crei be, aixo es comprovat a RespostaNoOrdenadaMultipleTest
    }

    @Test (expected = IllegalArgumentException.class)
    public void testCrearRepostaMalament() {
        pregunta.crearResposta(null, null);
    }

    @Test (expected = IllegalArgumentException.class)
    public void testCrearRepostaMalament2() {
        pregunta.crearResposta(2123.0, null);
    }

    @Test
    public void esborrarPreguntaTest() {
        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple();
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
        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple();
        p.setOpcio("Vermell");
        p.setOpcio("Verd");
        String ans = "Vermell&Verd";
        assertTrue(p.isRespostaValida(ans));
    }

    @Test (expected = FormatRespostaIncorrecte.class)
    public void formatRespostaTestInvalid() {
        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple();
        p.setOpcio("Vermell");
        p.setOpcio("Verd");
        String ans = "Vermell&VerdAWDAWD";
        assertTrue(p.isRespostaValida(ans));
    }

    @Test
    public void desassociarRespostaTest() {
        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple();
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
        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple();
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
        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple("Pregunta de prova", true, opcions);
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