import org.junit.Before;

import static org.mockito.Mockito.*;
import static org.junit.Assert.*;
import domini.*;
import org.junit.Test;

import java.util.*;

public class StrategyKmeansTest {
    private StrategyKmeans strategyKmeansTest;
    private DistanciaManhattan distanciaManhattan;
    private DistanciaEuclidea distanciaEuclidea;

    private Usuari u1, u2, u3, u4, u5;
    private PreguntaText p1;
    private PreguntaNumeric p2;
    private PreguntaNoOrdenadaMultiple p3;
    private PreguntaNoOrdenadaUnica p4;
    private PreguntaOrdenada p5;

    /*
        Ordre de les respostes a les preguntes:
        P1: u3, u1;
        P2: u5;
        P3: u2, u5, u1;
        P4: u3, u5, u1, u2
        P5: u1, u2, u3, u4, u5

        FALTA ACABAR
     */
    private RespostaText p1r1u3, p1r2u1;
    private RespostaNumeric p2r1u5;
    private RespostaNoOrdenadaMultiple p3r1u2, p3r2u5, p3r3u1;
    private RespostaNoOrdenadaUnica p4r1u3, p4r2u5, p4r3u1, p4r4u2;
    private RespostaOrdenada p5r1u1, p5r2u2, p5r3u3, p5r4u4, p5r5u5;
    private Cluster c1, c2, c3, c4, c5;

    private ArrayList<Pregunta> preguntes;

    private ArrayList<Resposta<?>> rU1, rU2, rU3, rU4, rU5;


    @Before
    public void setUp() {
        // Inicialitzem
        distanciaManhattan = mock(DistanciaManhattan.class);
        distanciaEuclidea = mock(DistanciaEuclidea.class);
        u1 = mock(Usuari.class);
        u2 = mock(Usuari.class);
        u3 = mock(Usuari.class);
        u4 = mock(Usuari.class);
        u5 = mock(Usuari.class);
        p1 = mock(PreguntaText.class);
        p2 = mock(PreguntaNumeric.class);
        p3 = mock(PreguntaNoOrdenadaMultiple.class);
        p4 = mock(PreguntaNoOrdenadaUnica.class);
        p5 = mock(PreguntaOrdenada.class);
        p1r1u3 = mock(RespostaText.class);
        p1r2u1 = mock(RespostaText.class);
        p2r1u5 = mock(RespostaNumeric.class);
        p3r1u2 = mock(RespostaNoOrdenadaMultiple.class);
        p3r2u5 = mock(RespostaNoOrdenadaMultiple.class);
        p3r3u1 = mock(RespostaNoOrdenadaMultiple.class);
        p4r1u3 = mock(RespostaNoOrdenadaUnica.class);
        p4r2u5 = mock(RespostaNoOrdenadaUnica.class);
        p4r3u1 = mock(RespostaNoOrdenadaUnica.class);
        p4r4u2 = mock(RespostaNoOrdenadaUnica.class);
        p5r1u1 = mock(RespostaOrdenada.class);
        p5r2u2 = mock(RespostaOrdenada.class);
        p5r3u3 = mock(RespostaOrdenada.class);
        p5r4u4 = mock(RespostaOrdenada.class);
        p5r5u5 = mock(RespostaOrdenada.class);
        c1 = mock(Cluster.class);
        c2 = mock(Cluster.class);
        c3 = mock(Cluster.class);
        c4 = mock(Cluster.class);
        c5 = mock(Cluster.class);

        preguntes = new ArrayList<>();
        rU1 = new ArrayList<>();
        rU2 = new ArrayList<>();
        rU3 = new ArrayList<>();
        rU4 = new ArrayList<>();
        rU5 = new ArrayList<>();

        preguntes.add(p1);
        preguntes.add(p2);
        preguntes.add(p3);
        preguntes.add(p4);
        preguntes.add(p5);

        ArrayList<Resposta<?>> p1r = new ArrayList<>();
        ArrayList<Resposta<?>> p2r = new ArrayList<>();
        ArrayList<Resposta<?>> p3r = new ArrayList<>();
        ArrayList<Resposta<?>> p4r = new ArrayList<>();
        ArrayList<Resposta<?>> p5r = new ArrayList<>();

        p1r.add(p1r1u3);
        p1r.add(p1r2u1);
        p2r.add(p2r1u5);
        p3r.add(p3r1u2);
        p3r.add(p3r2u5);
        p3r.add(p3r3u1);
        p4r.add(p4r1u3);
        p4r.add(p4r2u5);
        p4r.add(p4r3u1);
        p4r.add(p4r4u2);
        p5r.add(p5r1u1);
        p5r.add(p5r2u2);
        p5r.add(p5r3u3);
        p5r.add(p5r4u4);
        p5r.add(p5r5u5);
        when(p1.getRespostes()).thenReturn(p1r);
        when(p2.getRespostes()).thenReturn(p2r);
        when(p3.getRespostes()).thenReturn(p3r);
        when(p4.getRespostes()).thenReturn(p4r);
        when(p5.getRespostes()).thenReturn(p5r);

        when(p1r1u3.getUsuari()).thenReturn(u3);
        when(p1r2u1.getUsuari()).thenReturn(u1);
        when(p2r1u5.getUsuari()).thenReturn(u5);
        when(p3r1u2.getUsuari()).thenReturn(u2);
        when(p3r2u5.getUsuari()).thenReturn(u5);
        when(p3r3u1.getUsuari()).thenReturn(u1);
        when(p4r1u3.getUsuari()).thenReturn(u3);
        when(p4r2u5.getUsuari()).thenReturn(u5);
        when(p4r3u1.getUsuari()).thenReturn(u1);
        when(p4r4u2.getUsuari()).thenReturn(u2);
        when(p5r1u1.getUsuari()).thenReturn(u1);
        when(p5r2u2.getUsuari()).thenReturn(u2);
        when(p5r3u3.getUsuari()).thenReturn(u3);
        when(p5r4u4.getUsuari()).thenReturn(u4);
        when(p5r5u5.getUsuari()).thenReturn(u5);

        //Clusters de membres
        /*
        Distancies entre usuaris:
        u1-u2: 0.3
        u1-u3: 0.4
        u1-u4: 0.7
        u1-u5: 0.6
        u2-u3: 0.5
        u2-u4: 0.8
        u2-u5: 0.4
        u3-u4: 0.2
        u3-u5: 0.9
        u4-u5: 0.3
         */
        ArrayList<Usuari> membresC1 = new ArrayList<>();
        ArrayList<Usuari> membresC2 = new ArrayList<>();
        membresC1.add(u1);
        membresC1.add(u2);
        membresC2.add(u3);
        membresC2.add(u4);
        membresC2.add(u5);
        when(c1.getMembres()).thenReturn(membresC1);
        when(c2.getMembres()).thenReturn(membresC2);
        when(c3.getMembres()).thenReturn(new ArrayList<>());

        rU1.add(p1r2u1);
        rU1.add(null);
        rU1.add(p3r3u1);
        rU1.add(p4r3u1);
        rU1.add(p5r1u1);
        rU2.add(null);
        rU2.add(null);
        rU2.add(p3r1u2);
        rU2.add(p4r4u2);
        rU2.add(p5r2u2);
        rU3.add(p1r1u3);
        rU3.add(null);
        rU3.add(null);
        rU3.add(p4r1u3);
        rU3.add(p5r3u3);
        rU4.add(null);
        rU4.add(null);
        rU4.add(null);
        rU4.add(null);
        rU4.add(p5r4u4);
        rU5.add(null);
        rU5.add(p2r1u5);
        rU5.add(p3r2u5);
        rU5.add(p4r2u5);
        rU5.add(p5r5u5);

        when(distanciaEuclidea.calcularDistancia(rU1, rU1)).thenReturn(0.0);
        when(distanciaEuclidea.calcularDistancia(rU2, rU2)).thenReturn(0.0);
        when(distanciaEuclidea.calcularDistancia(rU3, rU3)).thenReturn(0.0);
        when(distanciaEuclidea.calcularDistancia(rU4, rU4)).thenReturn(0.0);
        when(distanciaEuclidea.calcularDistancia(rU5, rU5)).thenReturn(0.0);

        when(distanciaEuclidea.calcularDistancia(rU1, rU2)).thenReturn(0.3);
        when(distanciaEuclidea.calcularDistancia(rU2, rU1)).thenReturn(0.3);

        when(distanciaEuclidea.calcularDistancia(rU1, rU3)).thenReturn(0.4);
        when(distanciaEuclidea.calcularDistancia(rU3, rU1)).thenReturn(0.4);

        when(distanciaEuclidea.calcularDistancia(rU1, rU4)).thenReturn(0.7);
        when(distanciaEuclidea.calcularDistancia(rU4, rU1)).thenReturn(0.7);

        when(distanciaEuclidea.calcularDistancia(rU1, rU5)).thenReturn(0.6);
        when(distanciaEuclidea.calcularDistancia(rU5, rU1)).thenReturn(0.6);

        when(distanciaEuclidea.calcularDistancia(rU2, rU3)).thenReturn(0.5);
        when(distanciaEuclidea.calcularDistancia(rU3, rU2)).thenReturn(0.5);

        when(distanciaEuclidea.calcularDistancia(rU2, rU4)).thenReturn(0.8);
        when(distanciaEuclidea.calcularDistancia(rU4, rU2)).thenReturn(0.8);

        when(distanciaEuclidea.calcularDistancia(rU2, rU5)).thenReturn(0.4);
        when(distanciaEuclidea.calcularDistancia(rU5, rU2)).thenReturn(0.4);

        when(distanciaEuclidea.calcularDistancia(rU3, rU4)).thenReturn(0.2);
        when(distanciaEuclidea.calcularDistancia(rU4, rU3)).thenReturn(0.2);

        when(distanciaEuclidea.calcularDistancia(rU3, rU5)).thenReturn(0.9);
        when(distanciaEuclidea.calcularDistancia(rU5, rU3)).thenReturn(0.9);

        when(distanciaEuclidea.calcularDistancia(rU4, rU5)).thenReturn(0.3);
        when(distanciaEuclidea.calcularDistancia(rU5, rU4)).thenReturn(0.3);



        when(distanciaManhattan.calcularDistancia(rU1, rU1)).thenReturn(0.0);
        when(distanciaManhattan.calcularDistancia(rU2, rU2)).thenReturn(0.0);
        when(distanciaManhattan.calcularDistancia(rU3, rU3)).thenReturn(0.0);
        when(distanciaManhattan.calcularDistancia(rU4, rU4)).thenReturn(0.0);
        when(distanciaManhattan.calcularDistancia(rU5, rU5)).thenReturn(0.0);

        when(distanciaManhattan.calcularDistancia(rU1, rU2)).thenReturn(0.3);
        when(distanciaManhattan.calcularDistancia(rU2, rU1)).thenReturn(0.3);

        when(distanciaManhattan.calcularDistancia(rU1, rU3)).thenReturn(0.4);
        when(distanciaManhattan.calcularDistancia(rU3, rU1)).thenReturn(0.4);

        when(distanciaManhattan.calcularDistancia(rU1, rU4)).thenReturn(0.7);
        when(distanciaManhattan.calcularDistancia(rU4, rU1)).thenReturn(0.7);

        when(distanciaManhattan.calcularDistancia(rU1, rU5)).thenReturn(0.6);
        when(distanciaManhattan.calcularDistancia(rU5, rU1)).thenReturn(0.6);

        when(distanciaManhattan.calcularDistancia(rU2, rU3)).thenReturn(0.5);
        when(distanciaManhattan.calcularDistancia(rU3, rU2)).thenReturn(0.5);

        when(distanciaManhattan.calcularDistancia(rU2, rU4)).thenReturn(0.8);
        when(distanciaManhattan.calcularDistancia(rU4, rU2)).thenReturn(0.8);

        when(distanciaManhattan.calcularDistancia(rU2, rU5)).thenReturn(0.4);
        when(distanciaManhattan.calcularDistancia(rU5, rU2)).thenReturn(0.4);

        when(distanciaManhattan.calcularDistancia(rU3, rU4)).thenReturn(0.2);
        when(distanciaManhattan.calcularDistancia(rU4, rU3)).thenReturn(0.2);

        when(distanciaManhattan.calcularDistancia(rU3, rU5)).thenReturn(0.9);
        when(distanciaManhattan.calcularDistancia(rU5, rU3)).thenReturn(0.9);

        when(distanciaManhattan.calcularDistancia(rU4, rU5)).thenReturn(0.3);
        when(distanciaManhattan.calcularDistancia(rU5, rU4)).thenReturn(0.3);

        //when(distanciaManhattan.calcularDistancia(respostesU1, respostesU2)).thenReturn(0.2);
    }

    @Test
    public void testConstructores() {
        strategyKmeansTest = new StrategyKmeans(distanciaManhattan);
        assertNotNull(strategyKmeansTest);
        strategyKmeansTest = new StrategyKmeans(distanciaEuclidea);
        assertNotNull(strategyKmeansTest);
        strategyKmeansTest = new StrategyKmeans();
        assertNotNull(strategyKmeansTest);
        strategyKmeansTest = new StrategyKmeans(null);
        assertNotNull(strategyKmeansTest);
    }

    //Ja esta implementat
    @Test
    public void testAvaluaQualitatCluster() {
        strategyKmeansTest = new StrategyKmeans(distanciaEuclidea);
        List<Cluster> clusters = new ArrayList<>();
        //que fer si hi ha k clusters i k-1 estan buits o k-2 ...
        assertEquals(0.0, strategyKmeansTest.avaluaQualitatCluster(clusters, preguntes), 0.001);
        clusters.add(c1);
        clusters.add(c2);
        clusters.add(c3);
        assertEquals(0.252, strategyKmeansTest.avaluaQualitatCluster(clusters, preguntes), 0.001);
        strategyKmeansTest = new StrategyKmeans(distanciaManhattan);
        assertEquals(0.252, strategyKmeansTest.avaluaQualitatCluster(clusters, preguntes), 0.001);
    }

    @Test
    public void testAnalitzaOptim() {
        //COMPROVAR JA QUE NO HAURIEM DE CREAR OBJECTES DE DOMINI!!!!!!
        //!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
        strategyKmeansTest = new StrategyKmeans(distanciaEuclidea);
        List<Cluster> result = strategyKmeansTest.analitzaOptim(preguntes);
        assertEquals(2, result.size());
    }

    @Test
    public void testAnalitzaEnKGrups() {
        strategyKmeansTest = new StrategyKmeans(distanciaEuclidea);
        List<Cluster> result = strategyKmeansTest.analitzaEnKGrups(preguntes, 1);
        assertEquals(1, result.size());
        result = strategyKmeansTest.analitzaEnKGrups(preguntes, 2);
        assertEquals(2, result.size());
        result = strategyKmeansTest.analitzaEnKGrups(preguntes, 3);
        assertEquals(3, result.size());
        result = strategyKmeansTest.analitzaEnKGrups(preguntes, 4);
        assertEquals(4, result.size());
        result = strategyKmeansTest.analitzaEnKGrups(preguntes, 5);
        assertEquals(5, result.size());
        strategyKmeansTest = new StrategyKmeans(distanciaManhattan);
        result = strategyKmeansTest.analitzaEnKGrups(preguntes, 1);
        assertEquals(1, result.size());
        result = strategyKmeansTest.analitzaEnKGrups(preguntes, 2);
        assertEquals(2, result.size());
        result = strategyKmeansTest.analitzaEnKGrups(preguntes, 3);
        assertEquals(3, result.size());
        result = strategyKmeansTest.analitzaEnKGrups(preguntes, 4);
        assertEquals(4, result.size());
        result = strategyKmeansTest.analitzaEnKGrups(preguntes, 5);
        assertEquals(5, result.size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAnalitzaEnKGrupsMassaClustersEucl() {
        strategyKmeansTest = new StrategyKmeans(distanciaEuclidea);
        List<Cluster> result = strategyKmeansTest.analitzaEnKGrups(preguntes, 6);
        assertEquals(5, result.size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAnalitzaEnKGrupsMassaClustersManh() {
        strategyKmeansTest = new StrategyKmeans(distanciaManhattan);
        List<Cluster> result = strategyKmeansTest.analitzaEnKGrups(preguntes, 6);
        assertEquals(5, result.size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAnalitzaEnKGrupsPocsClustersEucl() {
        strategyKmeansTest = new StrategyKmeans(distanciaEuclidea);
        List<Cluster> result = strategyKmeansTest.analitzaEnKGrups(preguntes, 0);
        assertEquals(0, result.size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAnalitzaEnKGrupsPocsClustersManh() {
        strategyKmeansTest = new StrategyKmeans(distanciaManhattan);
        List<Cluster> result = strategyKmeansTest.analitzaEnKGrups(preguntes, 0);
        assertEquals(0, result.size());
    }

}
