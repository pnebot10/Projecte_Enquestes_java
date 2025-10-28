package test;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import domini.*;

import java.util.*;

public class StrategyKmeansTest {
    private StrategyKmeansPlusPlus strategyKmeansPlusPlusTest;
    private DistanciaManhattan distanciaManhattan;
    private DistanciaEuclidea distanciaEuclidea;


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
        distanciaEuclidea = mock(DistanciaEuclidea.class);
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
    public void constructoraTestDefecte() {
        strategyKmeansPlusPlusTest = new StrategyKmeansPlusPlus();
        assertNull(strategyKmeansPlusPlusTest.getDistancia());
        assertEquals(3, strategyKmeansPlusPlusTest.getK());
        assertNull(strategyKmeansPlusPlusTest.getRespostes());
        assertEquals(100, strategyKmeansPlusPlusTest.getMaxIteracions());
    }

    @Test
    public void constructoraTestDistancia() {
        strategyKmeansPlusPlusTest = new StrategyKmeansPlusPlus(distanciaManhattan);
        assertEquals(distanciaManhattan, strategyKmeansPlusPlusTest.getDistancia());
        assertEquals(3, strategyKmeansPlusPlusTest.getK());
        assertNull(strategyKmeansPlusPlusTest.getRespostes());
        assertEquals(100, strategyKmeansPlusPlusTest.getMaxIteracions());
    }
    @Test
    public void constructoraTestDistanciaMaxIteracions() {
        strategyKmeansPlusPlusTest = new StrategyKmeansPlusPlus(distanciaManhattan, 3);
        assertEquals(distanciaManhattan, strategyKmeansPlusPlusTest.getDistancia());
        assertEquals(3, strategyKmeansPlusPlusTest.getK());
        assertNull(strategyKmeansPlusPlusTest.getRespostes());
        assertEquals(3, strategyKmeansPlusPlusTest.getMaxIteracions());
    }

    @Test
    public void settersTest() {
        strategyKmeansPlusPlusTest = new StrategyKmeansPlusPlus(distanciaManhattan, 3);
        assertEquals(distanciaManhattan, strategyKmeansPlusPlusTest.getDistancia());
        assertEquals(3, strategyKmeansPlusPlusTest.getK());
        assertNull(strategyKmeansPlusPlusTest.getRespostes());
        assertEquals(3, strategyKmeansPlusPlusTest.getMaxIteracions());

        strategyKmeansPlusPlusTest.setDistancia(distanciaEuclidea);
        strategyKmeansPlusPlusTest.setMaxIteracions(10);
        assertEquals(distanciaEuclidea, strategyKmeansPlusPlusTest.getDistancia());
        assertEquals(10, strategyKmeansPlusPlusTest.getMaxIteracions());
    }


}
