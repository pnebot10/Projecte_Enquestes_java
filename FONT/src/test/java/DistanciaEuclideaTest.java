import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;
import domini.*;

import java.util.ArrayList;

public class DistanciaEuclideaTest {

    private DistanciaEuclidea distanciaEuclideaTest;

    // Stubs de Resposta i Pregunta
    private RespostaNumeric ansU1Q1, ansU2Q1;
    private RespostaText ansU1Q2, ansU2Q2;
    private RespostaNoOrdenadaUnica ansU1Q3, ansU2Q3;
    private RespostaNoOrdenadaMultiple ansU1Q4, ansU2Q4;
    private RespostaOrdenada ansU1Q5, ansU2Q5;

    private PreguntaNumeric Q1;
    private PreguntaText Q2;
    private PreguntaNoOrdenadaUnica Q3;
    private PreguntaNoOrdenadaMultiple Q4;
    private PreguntaOrdenada Q5;


    @Before
    public void setUp() {
        // Inicialitzem
        distanciaEuclideaTest = new DistanciaEuclidea();

        // Creem mocks per les respostes i preguntes
        ansU1Q1 = mock(RespostaNumeric.class);
        ansU2Q1 = mock(RespostaNumeric.class);
        ansU1Q2 = mock(RespostaText.class);
        ansU2Q2 = mock(RespostaText.class);
        ansU1Q3 = mock(RespostaNoOrdenadaUnica.class);
        ansU2Q3 = mock(RespostaNoOrdenadaUnica.class);
        ansU1Q4 = mock(RespostaNoOrdenadaMultiple.class);
        ansU2Q4 = mock(RespostaNoOrdenadaMultiple.class);
        ansU1Q5 = mock(RespostaOrdenada.class);
        ansU2Q5 = mock(RespostaOrdenada.class);

        Q1 = mock(PreguntaNumeric.class);
        Q2 = mock(PreguntaText.class);
        Q3 = mock(PreguntaNoOrdenadaUnica.class);
        Q4 = mock(PreguntaNoOrdenadaMultiple.class);
        Q5 = mock(PreguntaOrdenada.class);

        when(ansU1Q1.getPregunta()).thenReturn(Q1);
        when(ansU2Q1.getPregunta()).thenReturn(Q1);

        when(ansU1Q2.getPregunta()).thenReturn(Q2);
        when(ansU2Q2.getPregunta()).thenReturn(Q2);

        when(ansU1Q3.getPregunta()).thenReturn(Q3);
        when(ansU2Q3.getPregunta()).thenReturn(Q3);

        when(ansU1Q4.getPregunta()).thenReturn(Q4);
        when(ansU2Q4.getPregunta()).thenReturn(Q4);

        when(ansU1Q5.getPregunta()).thenReturn(Q5);
        when(ansU2Q5.getPregunta()).thenReturn(Q5);

        when(Q1.distance(ansU1Q1, ansU2Q1)).thenReturn(0.5);

        when(Q2.distance(ansU1Q2, ansU2Q2)).thenReturn(0.8);

        when(Q3.distance(ansU1Q3, ansU2Q3)).thenReturn(0.3);

        when(Q4.distance(ansU1Q4, ansU2Q4)).thenReturn(0.6);

        when(Q5.distance(ansU1Q5, ansU2Q5)).thenReturn(0.4);
    }

    @Test
    public void testMidesDiferentsHaDeRetornarU() {
        ArrayList<Resposta<?>> persona1 = new ArrayList<>();
        persona1.add(ansU1Q1);

        ArrayList<Resposta<?>> persona2 = new ArrayList<>();
        persona2.add(ansU2Q1);
        persona2.add(ansU2Q2);
        double dist = distanciaEuclideaTest.calcularDistancia(persona1, persona2);
        assertEquals(1.0, dist, 0.0001);
    }

    @Test
    public void testLlistesBuidesRetornaZero() {
        ArrayList<Resposta<?>> persona1 = new ArrayList<>(); // Mida 0
        ArrayList<Resposta<?>> persona2 = new ArrayList<>(); // Mida 0

        double dist = distanciaEuclideaTest.calcularDistancia(persona1, persona2);

        assertEquals(0.0, dist, 0.0001);
    }

    @Test
    public void testCombinat_CalculaDistanciaCorrectament() {
        /*

         creem una llista de 4 respostes:
         1. Amb dues respostes -> ha de sumar 0.5*0.5 = 0.25
         2. Amb dues respostes -> ha de sumar 0.8*0.8 = 0.64
         3. Amb dues respostes -> ha de sumar 0.3*0.3 = 0.09
         4. Amb dues respostes -> ha de sumar 0.6*0.6 = 0.36
         5. Amb dues respostes -> ha de sumar 0.4*0.4 = 0.16
        */


        ArrayList<Resposta<?>> persona1 = new ArrayList<>();
        persona1.add(ansU1Q1);
        persona1.add(ansU1Q2);
        persona1.add(ansU1Q3);
        persona1.add(ansU1Q4);
        persona1.add(ansU1Q5);

        ArrayList<Resposta<?>> persona2 = new ArrayList<>();
        persona2.add(ansU2Q1);
        persona2.add(ansU2Q2);
        persona2.add(ansU2Q3);
        persona2.add(ansU2Q4);
        persona2.add(ansU2Q5);



        int size = persona1.size(); // 5

        double dist = distanciaEuclideaTest.calcularDistancia(persona1, persona2);

        double resultatEsperat = Math.sqrt(0.5*0.5 + 0.8*0.8 + 0.3*0.3 + 0.6*0.6 + 0.4*0.4) / size; // (1.5)^(1/2) / 5 = 0.2449
        assertEquals(resultatEsperat, dist, 0.0001);
    }

    @Test
    public void testCombinat_NullNoRespostResposta() {
        ArrayList<Resposta<?>> persona1 = new ArrayList<>();
        persona1.add(null);
        persona1.add(null);
        persona1.add(null);
        persona1.add(null);
        persona1.add(null);
        persona1.add(null);
        persona1.add(ansU1Q1);
        persona1.add(ansU1Q2);
        persona1.add(ansU1Q3);
        persona1.add(ansU1Q4);
        persona1.add(ansU1Q5);

        ArrayList<Resposta<?>> persona2 = new ArrayList<>();
        persona2.add(null);
        persona2.add(ansU2Q1);
        persona2.add(ansU2Q2);
        persona2.add(ansU2Q3);
        persona2.add(ansU2Q4);
        persona2.add(ansU2Q5);
        persona2.add(null);
        persona2.add(null);
        persona2.add(null);
        persona2.add(null);
        persona2.add(null);

        double dist = distanciaEuclideaTest.calcularDistancia(persona1, persona2);
        double resultatEsperat = Math.sqrt(10) / persona1.size(); // sqrt(10) / 2
        assertEquals(resultatEsperat, dist, 0.0001);
    }
}