package test;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.*;

import domini.*;

import java.util.*;

public class StrategyKmeansPlusPlusTest {
    private StrategyKmeansPlusPlus strategyKmeansPlusPlusTest;
    private DistanciaManhattan distanciaManhattan;


    //private StrategyKmeans strategyKmeans;

    private Map<Usuari, ArrayList<Resposta<?>>> respostesCompletes;

    private Usuari u1, u2, u3;
    private RespostaNumeric u1r1, u1r2, u1r3;
    private RespostaNumeric u2r1, u2r2, u2r3;
    private RespostaNumeric u3r1, u3r2, u3r3;


    @Before
    public void setUp() {
        // Inicialitzem


        // Creem mocks per les respostes i preguntes
        distanciaManhattan = mock(DistanciaManhattan.class);
        //strategyKmeans = mock(StrategyKmeans.class);

        u1 = mock(Usuari.class);
        u2 = mock(Usuari.class);
        u3 = mock(Usuari.class);

        u1r1 = mock(RespostaNumeric.class);
        u1r2 = mock(RespostaNumeric.class);
        u1r3 = mock(RespostaNumeric.class);
        u2r1 = mock(RespostaNumeric.class);
        u2r2 = mock(RespostaNumeric.class);
        u2r3 = mock(RespostaNumeric.class);
        u3r1 = mock(RespostaNumeric.class);
        u3r2 = mock(RespostaNumeric.class);
        u3r3 = mock(RespostaNumeric.class);

        respostesCompletes = new LinkedHashMap<>();


       // when(strategyKmeans.getDistancia()).thenReturn(distanciaManhattan);

        ArrayList<Resposta<?>> respostesU1 = new ArrayList<>();
        respostesU1.add(u1r1);
        respostesU1.add(u1r2);
        respostesU1.add(u1r3);
        respostesCompletes.put(u1, respostesU1);
        ArrayList<Resposta<?>> respostesU2 = new ArrayList<>();
        respostesU2.add(u2r1);
        respostesU2.add(u2r2);
        respostesU2.add(u2r3);
        respostesCompletes.put(u2, respostesU2);
        ArrayList<Resposta<?>> respostesU3 = new ArrayList<>();
        respostesU3.add(u3r1);
        respostesU3.add(u3r2);
        respostesU3.add(u3r3);
        respostesCompletes.put(u3, respostesU3);

        when(distanciaManhattan.calcularDistancia(respostesU1, respostesU2)).thenReturn(0.2);
        when(distanciaManhattan.calcularDistancia(respostesU1, respostesU3)).thenReturn(0.8);
        when(distanciaManhattan.calcularDistancia(respostesU2, respostesU3)).thenReturn(0.7);
        when(distanciaManhattan.calcularDistancia(respostesU2, respostesU1)).thenReturn(0.2);
        when(distanciaManhattan.calcularDistancia(respostesU3, respostesU1)).thenReturn(0.8);
        when(distanciaManhattan.calcularDistancia(respostesU3, respostesU2)).thenReturn(0.7);
        when(distanciaManhattan.calcularDistancia(respostesU1, respostesU1)).thenReturn(0.0);
        when(distanciaManhattan.calcularDistancia(respostesU2, respostesU2)).thenReturn(0.0);
        when(distanciaManhattan.calcularDistancia(respostesU3, respostesU3)).thenReturn(0.0);

        StrategyKmeansPlusPlus strategyReal = new StrategyKmeansPlusPlus(distanciaManhattan);
        strategyKmeansPlusPlusTest = spy(strategyReal);
    }

    @Test
    public void constructoraTestDistancia() {
        strategyKmeansPlusPlusTest = new StrategyKmeansPlusPlus(distanciaManhattan);
        assertEquals(distanciaManhattan, strategyKmeansPlusPlusTest.getDistancia());
    }
    @Test
    public void constructoraTestDistanciaMaxIteracions() {
        strategyKmeansPlusPlusTest = new StrategyKmeansPlusPlus(distanciaManhattan, 100);
        assertEquals(distanciaManhattan, strategyKmeansPlusPlusTest.getDistancia());
        assertEquals(100, strategyKmeansPlusPlusTest.getMaxIteracions());
    }

    @Test
    public void inicialitzaTestNull() {
        when(strategyKmeansPlusPlusTest.getRespostes()).thenReturn(new HashMap<>());
        List<ArrayList<Resposta<?>>> test = strategyKmeansPlusPlusTest.inicialitzaCentroids();
        assertNotNull(test);
        assertEquals(0, test.size());
    }

    @Test
    public void inicialitzaTestEmpty() {
        Map<Usuari, ArrayList<Resposta<?>>> respostesBuides = new HashMap<>();
        List<ArrayList<Resposta<?>>> expectedResult = new ArrayList<>();

        when(strategyKmeansPlusPlusTest.getRespostes()).thenReturn(respostesBuides);

        strategyKmeansPlusPlusTest = new StrategyKmeansPlusPlus(distanciaManhattan, 100);
        assertEquals(expectedResult, strategyKmeansPlusPlusTest.inicialitzaCentroids());
    }

    @Test
    public void inicialitzaTestRealK1() {
        Map<Usuari, ArrayList<Resposta<?>>> respostes = new LinkedHashMap<>(respostesCompletes);
        when(strategyKmeansPlusPlusTest.getK()).thenReturn(1);
        when(strategyKmeansPlusPlusTest.getRespostes()).thenReturn(respostes);
        when(strategyKmeansPlusPlusTest.getDoubleRandom()).thenReturn(0.1);
        List<ArrayList<Resposta<?>>> expectedResult = new ArrayList<>();
        expectedResult.add(respostesCompletes.get(u1));

        assertEquals(expectedResult, strategyKmeansPlusPlusTest.inicialitzaCentroids());


    }

    @Test
    public void inicialitzaTestRealK() {
        Map<Usuari, ArrayList<Resposta<?>>> respostes = new LinkedHashMap<>(respostesCompletes);
        when(strategyKmeansPlusPlusTest.getK()).thenReturn(2);
        when(strategyKmeansPlusPlusTest.getRespostes()).thenReturn(respostes);
        when(strategyKmeansPlusPlusTest.getDoubleRandom()).thenReturn(0.1,0.735);
        List<ArrayList<Resposta<?>>> expectedResult = new ArrayList<>();
        expectedResult.add(respostesCompletes.get(u1));
        expectedResult.add(respostesCompletes.get(u3));
        assertEquals(expectedResult, strategyKmeansPlusPlusTest.inicialitzaCentroids());

    }

    @Test
    public void inicialitzaTestRealKMassaGran() {
        Map<Usuari, ArrayList<Resposta<?>>> respostes = new LinkedHashMap<>(respostesCompletes);
        when(strategyKmeansPlusPlusTest.getK()).thenReturn(20);
        when(strategyKmeansPlusPlusTest.getRespostes()).thenReturn(respostes);
        List<ArrayList<Resposta<?>>> expectedResult = new ArrayList<>();
        expectedResult.add(respostesCompletes.get(u1));
        expectedResult.add(respostesCompletes.get(u2));
        expectedResult.add(respostesCompletes.get(u3));

        assertEquals(expectedResult, strategyKmeansPlusPlusTest.inicialitzaCentroids());


    }
}
