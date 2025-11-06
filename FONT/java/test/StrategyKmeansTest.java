package test;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import domini.*;

import java.util.*;

public class StrategyKmeansTest {
    private StrategyKmeans strategyKmeansTest;
    private DistanciaManhattan distanciaManhattan;
    private DistanciaEuclidea distanciaEuclidea;

    private Usuari u1, u2, u3, u5;
    private PreguntaText p1;
    private PreguntaNumeric p2;
    private PreguntaNoOrdenadaMultiple p3;
    private PreguntaOrdenada p4;

    /*
        Ordre de les respostes a les preguntes:
        P1: u3, u1;
        P2: u5;
        P3: u2;
        P4: u3, u5,u1,u2

        FALTA ACABAR
     */
    private RespostaText p1r1u3, p1r2u1;
    private RespostaNumeric p2r1u5;
    private RespostaNoOrdenadaMultiple p3r1u2;
    private RespostaOrdenada p4r1u3, p4r2u5, p4r3u1, p4r4u2;

    private ArrayList<Pregunta> preguntes;


    @Before
    public void setUp() {
        // Inicialitzem
        distanciaManhattan = mock(DistanciaManhattan.class);
        distanciaEuclidea = mock(DistanciaEuclidea.class);
        u1 = mock(Usuari.class);
        u2 = mock(Usuari.class);
        u3 = mock(Usuari.class);
        u5 = mock(Usuari.class);
        p1 = mock(PreguntaText.class);
        p2 = mock(PreguntaNumeric.class);
        p3 = mock(PreguntaNoOrdenadaMultiple.class);
        p4 = mock(PreguntaOrdenada.class);
        p1r1u3 = mock(RespostaText.class);
        p1r2u1 = mock(RespostaText.class);
        p2r1u5 = mock(RespostaNumeric.class);
        p3r1u2 = mock(RespostaNoOrdenadaMultiple.class);
        p4r1u3 = mock(RespostaOrdenada.class);
        p4r2u5 = mock(RespostaOrdenada.class);
        p4r3u1 = mock(RespostaOrdenada.class);
        p4r4u2 = mock(RespostaOrdenada.class);

        preguntes = new ArrayList<>();

        preguntes.add(p1);
        preguntes.add(p2);
        preguntes.add(p3);
        preguntes.add(p4);

        ArrayList<Resposta<?>> p1r = new ArrayList<>();
        ArrayList<Resposta<?>> p2r = new ArrayList<>();
        ArrayList<Resposta<?>> p3r = new ArrayList<>();
        ArrayList<Resposta<?>> p4r = new ArrayList<>();

        p1r.add(p1r1u3);
        p1r.add(p1r2u1);
        p2r.add(p2r1u5);
        p3r.add(p3r1u2);
        p4r.add(p4r1u3);
        p4r.add(p4r2u5);
        p4r.add(p4r3u1);
        p4r.add(p4r4u2);
        when(p1.getRespostes()).thenReturn(p1r);
        when(p2.getRespostes()).thenReturn(p2r);
        when(p3.getRespostes()).thenReturn(p3r);
        when(p4.getRespostes()).thenReturn(p4r);

        when(p1r1u3.getUsuari()).thenReturn(u3);
        when(p1r2u1.getUsuari()).thenReturn(u1);
        when(p2r1u5.getUsuari()).thenReturn(u5);
        when(p3r1u2.getUsuari()).thenReturn(u2);
        when(p4r1u3.getUsuari()).thenReturn(u3);
        when(p4r2u5.getUsuari()).thenReturn(u5);
        when(p4r3u1.getUsuari()).thenReturn(u1);
        when(p4r4u2.getUsuari()).thenReturn(u2);

        //when(distanciaManhattan.calcularDistancia(respostesU1, respostesU2)).thenReturn(0.2);
     }

/*
    @Test
    public void constructoresGettersSettersTest() {
        strategyKmeansTest = new StrategyKmeans();
        assertNotNull(strategyKmeansTest);
        assertEquals(3, strategyKmeansTest.getK());
        assertEquals(100, strategyKmeansTest.getMaxIteracions());
        assertEquals(StrategyKmeans.class, strategyKmeansTest.getClass());
        assertNull(strategyKmeansTest.getDistancia());

        strategyKmeansTest = new StrategyKmeans(distanciaManhattan);
        assertNotNull(strategyKmeansTest);
        assertEquals(3, strategyKmeansTest.getK());
        assertEquals(100, strategyKmeansTest.getMaxIteracions());
        assertEquals(StrategyKmeans.class, strategyKmeansTest.getClass());
        assertEquals(distanciaManhattan, strategyKmeansTest.getDistancia());

        strategyKmeansTest = new StrategyKmeans(distanciaManhattan, 2304);
        assertNotNull(strategyKmeansTest);
        assertEquals(3, strategyKmeansTest.getK());
        assertEquals(2304, strategyKmeansTest.getMaxIteracions());
        assertEquals(StrategyKmeans.class, strategyKmeansTest.getClass());
        assertEquals(distanciaManhattan, strategyKmeansTest.getDistancia());

        strategyKmeansTest.setDistancia(distanciaEuclidea);
        strategyKmeansTest.setMaxIteracions(11);

        assertEquals(distanciaEuclidea, strategyKmeansTest.getDistancia());
        assertEquals(11, strategyKmeansTest.getMaxIteracions());
    }

    @Test
    public void inicialitzaRespostesTest() {
        strategyKmeansTest = new StrategyKmeans(distanciaManhattan, 10);
        strategyKmeansTest.inicialitzaAtributs(preguntes);

        List<Resposta<?>> resu1 = Arrays.asList(p1r2u1, null, null, p4r3u1);
        List<Resposta<?>> resu2 = Arrays.asList(null, null, p3r1u2, p4r4u2);
        List<Resposta<?>> resu3 = Arrays.asList(p1r1u3, null, null, p4r1u3);
        List<Resposta<?>> resu5 = Arrays.asList(null, p2r1u5, null, p4r2u5);

// Construir el mapa
        Map<Usuari, ArrayList<Resposta<?>>> expected = new HashMap<>();
        expected.put(u1, new ArrayList<>(resu1));
        expected.put(u2, new ArrayList<>(resu2));
        expected.put(u3, new ArrayList<>(resu3));
        expected.put(u5, new ArrayList<>(resu5));

        Map<Usuari, ArrayList<Resposta<?>>> respostes = strategyKmeansTest.getRespostes();
        assertNotNull(respostes);
        assertEquals(4, respostes.size());
        assertTrue(respostes.containsKey(u1));
        assertTrue(respostes.containsKey(u2));
        assertTrue(respostes.containsKey(u3));
        assertTrue(respostes.containsKey(u5));
        assertEquals(expected, respostes);


        for(Map.Entry<Usuari, ArrayList<Resposta<?>>> entry : expected.entrySet()) {
            Usuari usuari = entry.getKey();
            System.out.print("user: \t");
            for (Resposta<?> r : entry.getValue()) {
                if (r != null) System.out.print("yess" + "\t");
                else System.out.print("null" + "\t");
            }
            System.out.println();
        }

    }

    @Test
    public void analitzarTest() {
        //Que s'hauria de fer¿?¿?¿?¿?¿
    }

    @Test
    public void analitzaEnKGrupsTest() {
        //Que s'hauria de fer¿?¿?¿?¿?¿
    }

    @Test
    public void kmeansStratTest() {

    }

    @Test
    public void avaluaQualitatClusterTest() {

    }

    @Test
    public void trobaKOptimaTest() {
        //es privat
    }

    @Test
    public void inicialitzaCentroidsTest() {
        strategyKmeansTest = new StrategyKmeans(distanciaManhattan);
        strategyKmeansTest.inicialitzaAtributs(preguntes);
        List<ArrayList<Resposta<?>>> centroids = strategyKmeansTest.inicialitzaCentroids();

        ArrayList<Resposta<?>> fila1 = new ArrayList<>(Arrays.asList(p1r2u1, null, null, p4r3u1));
        ArrayList<Resposta<?>> fila2 = new ArrayList<>(Arrays.asList(null, null, p3r1u2, p4r4u2));
        ArrayList<Resposta<?>> fila3 = new ArrayList<>(Arrays.asList(p1r1u3, null, null, p4r1u3));

        assertNotNull(centroids);
        assertEquals(3, centroids.size());
        assertTrue(centroids.contains(fila1));
        assertTrue(centroids.contains(fila2));
        assertTrue(centroids.contains(fila3));
    }

    @Test
    public void calciulaNouCentroidTest() {

    }

    @Test
    public void assignarCentroidsTest() {

    }

*/


}
