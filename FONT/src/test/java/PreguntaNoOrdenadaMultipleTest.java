import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import domini.*;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class PreguntaNoOrdenadaMultipleTest {

    private PreguntaNoOrdenadaMultiple pregunta;

    // Stubs de Resposta i Pregunta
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

        // Creem mocks per les respostes i preguntes
        r1 = mock(RespostaNoOrdenadaMultiple.class);
        r2 = mock(RespostaNoOrdenadaMultiple.class);
        r3 = mock(RespostaNoOrdenadaMultiple.class);
        r4 = mock(RespostaNoOrdenadaMultiple.class);
        r5 = mock(RespostaNoOrdenadaMultiple.class);

        // enquesta no s'utilitza
    }

    @Test
    public void testConstructorSimple() {
        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple();
        assertEquals(PreguntaNoOrdenadaMultiple.class, p.getClass());
    }

    @Test
    public void testConstructorComplet() {
        ArrayList<String> opcions = new ArrayList<String>();
        opcions.add("Opció 1");
        opcions.add("Opció 2");

        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple("Pregunta Test", true, opcions);
        assertEquals("Pregunta Test", p.getQuestion());
        assertTrue(p.getObligatori());
        assertEquals(opcions, p.getOpcions());
    }

    @Test
    public void testDistanceComplet() {
        when(r1.getAnswer()).thenReturn(null);
        when(r2.getAnswer()).thenReturn(null);
        assertEquals(0.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn(null);
        when(r2.getAnswer()).thenReturn(new ArrayList<>());
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn(new ArrayList<>());
        when(r2.getAnswer()).thenReturn(null);
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);
        when(r1.getAnswer()).thenReturn(new ArrayList<>());
        when(r2.getAnswer()).thenReturn(new ArrayList<>());
        assertEquals(0.0, pregunta.distance(r1, r2), 0.0001);
        ArrayList<String> ans1 = new ArrayList<>();
        ArrayList<String> ans2 = new ArrayList<>();
        ans1.add("1");
        ans1.add("2");
        ans2.add("3");
        when(r1.getAnswer()).thenReturn(ans1);
        when(r2.getAnswer()).thenReturn(ans2);
        assertEquals(1.0, pregunta.distance(r1, r2), 0.0001);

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
    }

    @Test
    public void testCalculaCentroidBuit() {
        ArrayList<Resposta<?>> respostes = new ArrayList<>();
        ArrayList<String> ans1 = new ArrayList<>();
        when(r1.getAnswer()).thenReturn(ans1);
        when(r2.getAnswer()).thenReturn(null);
        when(r3.getAnswer()).thenReturn(null);
        ArrayList<String> ans4 = new ArrayList<>();
        when(r4.getAnswer()).thenReturn(ans4);
        ArrayList<String> ans5 = new ArrayList<>();
        when(r5.getAnswer()).thenReturn(ans5);

        respostes.add(r1);
        respostes.add(r2);
        respostes.add(r3);
        respostes.add(r4);
        respostes.add(r5);

        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertTrue(centroid instanceof RespostaNoOrdenadaMultiple);
        assertTrue(((RespostaNoOrdenadaMultiple) centroid).getAnswer().isEmpty());
    }

    @Test
    public void testCalculaCentroid() {
        ArrayList<Resposta<?>> respostes = new ArrayList<>();

        ArrayList<String> ans1 = new ArrayList<>();
        ans1.add("A");
        ans1.add("B");
        when(r1.getAnswer()).thenReturn(ans1);

        ArrayList<String> ans2 = new ArrayList<>();
        ans2.add("B");
        ans2.add("C");
        when(r2.getAnswer()).thenReturn(ans2);

        ArrayList<String> ans3 = new ArrayList<>();
        ans3.add("A");
        ans3.add("C");
        when(r3.getAnswer()).thenReturn(ans3);

        ArrayList<String> ans4 = new ArrayList<>();
        ans4.add("D");
        ans4.add("E");
        when(r4.getAnswer()).thenReturn(ans4);

        ArrayList<String> ans5 = new ArrayList<>();
        ans5.add("F");
        ans5.add("X");
        when(r5.getAnswer()).thenReturn(ans5);

        respostes.add(r1);
        respostes.add(r2);
        respostes.add(r3);
        respostes.add(r4);
        respostes.add(r5);

        Resposta<?> centroid = pregunta.calculaCentroid(respostes);
        assertNotNull(centroid);
        assertTrue(centroid instanceof RespostaNoOrdenadaMultiple);

        @SuppressWarnings("unchecked")
        ArrayList<String> centroidAns = (ArrayList<String>) centroid.getAnswer();
        // Les opcions A, B i C apareixen 2 vegades cadascuna, per tant totes haurien d'estar al centroid
        assertTrue(centroidAns.contains("A"));
        assertTrue(centroidAns.contains("B"));
        assertTrue(centroidAns.contains("C"));
        assertEquals(3, centroidAns.size());
    }

    @Test
    public void testCrearResposta() {
        //Format per respondre una pregunta no ordenada multiple: [1, 2, ...](posar nombre opcions en ordre creixent)
        ArrayList<String> opcions = new ArrayList<String>();
        opcions.add("Blau");
        opcions.add("Vermell");
        opcions.add("Verd");

        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple("Quin és el teu color preferit?", true, opcions);
        String respostaData = "[1, 2]"; // Resposta que selecciona "Blau" i "Vermell"
        Usuari usuari = mock(Usuari.class);

        assertTrue(p.isRespostaValida(respostaData));
        Resposta<?> resposta = p.crearResposta(respostaData, usuari);
        assertNotNull(resposta);
        assertTrue(resposta instanceof RespostaNoOrdenadaMultiple);
        //no cal mirar que es crei be, aixo es comprovat a RespostaNoOrdenadaMultipleTest
    }
}