package test;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;

import java.util.ArrayList;

import domini.*;

public class DistanciaManhattanTest {

    private DistanciaManhattan distanciaManhattanTest;

    // Stubs de Resposta i Pregunta
    private Resposta<String> ansU1Q1;
    private Resposta<String> ansU2Q1;
    private Resposta<Integer> ansU1Q2;
    private Resposta<Integer> ansU2Q2;

    private Pregunta Q1;
    private Pregunta Q2;

    @Before
    @SuppressWarnings("unchecked")
    public void setUp() {
        // Inicialitzem
        distanciaManhattanTest = new DistanciaManhattan();

        // Creem mocks per les respostes i preguntes
        ansU1Q1 = (Resposta<String>) mock(Resposta.class);
        ansU2Q1 = (Resposta<String>) mock(Resposta.class);
        ansU1Q2 = (Resposta<Integer>) mock(Resposta.class);
        ansU2Q2 = (Resposta<Integer>) mock(Resposta.class);

        Q1 = mock(Pregunta.class);
        Q2 = mock(Pregunta.class);

        //Configurar el que volem que retornin

        // 1. Diem als stubs de Resposta quina Pregunta han de tornar
        // si es crida a u1q1.getPregunta(), ha de tornar Q1
        when(ansU1Q1.getPregunta()).thenReturn(Q1);
        when(ansU2Q1.getPregunta()).thenReturn(Q1);

        when(ansU1Q2.getPregunta()).thenReturn(Q2);
        when(ansU2Q2.getPregunta()).thenReturn(Q2);

        // 2. Diem als stubs de Pregunta quina distància han de tornar
        // si es crida a Q1.distance(u1q1, u2q1), ha de tornar 5.0
        when(Q1.distance(ansU1Q1, ansU2Q1)).thenReturn(0.5);

        // "QUAN algú cridi a distance() a pregunta2, LLAVORS torna 8.0"
        when(Q2.distance(ansU1Q2, ansU2Q2)).thenReturn(0.8);
    }

    @Test
    //mes tard s'hauria de posar una excepcio
    public void testMidesDiferentsHaDeRetornarU() {
        // Arrange
        ArrayList<Resposta<?>> persona1 = new ArrayList<>();
        persona1.add(ansU1Q1); // Mida 1

        ArrayList<Resposta<?>> persona2 = new ArrayList<>(); // Mida 0

        // Act
        double dist = distanciaManhattanTest.calcularDistancia(persona1, persona2);

        // Assert
        assertEquals(1.0, dist, 0.0001);
    }

    @Test
    public void testLlistesBuidesRetornaZero() {
        ArrayList<Resposta<?>> persona1 = new ArrayList<>(); // Mida 0
        ArrayList<Resposta<?>> persona2 = new ArrayList<>(); // Mida 0

        double dist = distanciaManhattanTest.calcularDistancia(persona1, persona2);

        assertEquals(0.0, dist, 0.0001);
    }

    @Test
    public void testCombinat_CalculaDistanciaCorrectament() {
        // creem una llista de 4 respostes:
        // 1. Amb dues respostes -> ha de sumar (0.5) / 5
        // 2. Amb dues respostes -> ha de sumar (0.8) / 5
        // 3. Una null i una resposta -> ha de sumar 1 / 5
        // 4. Una resposta i un null -> ha de sumar 1 / 5
        // 5. Dues null -> ha de sumar 0 / 5
        // (0.5 + 0.8 + 1 + 1 + 0) / 5 = 3.3 / 5 = 0.66

        ArrayList<Resposta<?>> persona1 = new ArrayList<>();
        persona1.add(ansU1Q1); // Resposta real
        persona1.add(ansU1Q2);
        persona1.add(null);           // Resposta null
        persona1.add(ansU1Q2);
        persona1.add(null);           // Resposta null

        ArrayList<Resposta<?>> persona2 = new ArrayList<>();
        persona2.add(ansU2Q1); // Resposta real
        persona2.add(ansU2Q2);
        persona2.add(ansU2Q2); // Resposta real (tot i que P1 és null)
        persona2.add(null);
        persona2.add(null);           // Resposta null


        int size = persona1.size(); // 5

        // Act
        double dist = distanciaManhattanTest.calcularDistancia(persona1, persona2);

        double resultatEsperat = (0.5 + 0.8 + 1 + 1 + 0) / size; // 3.3 / 5 = 0.66

        assertEquals(resultatEsperat, dist, 0.0001);
    }
}