import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import domini.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AnalisiEnquestaTest {

    private AnalisiEnquesta analisiEnquesta;

    private IntClustering intClustering;
    private Enquesta enquesta;
    private ArrayList<Pregunta> preguntes;
    private List<Cluster> clusters;
    private PreguntaOrdenada po;
    private PreguntaText pt;
    private PreguntaNoOrdenadaMultiple pnom;
    private PreguntaNoOrdenadaUnica pnou;
    private PreguntaNumeric pnum;
    private Cluster c1,c2,c3;
    private Usuari u1,u2,u3,u4,u5, u6;
    private RespostaOrdenada ro1, ro2;
    private RespostaText rt1, rt2;
    private RespostaNoOrdenadaMultiple rnom1, rnom2;
    private RespostaNoOrdenadaUnica rnou1, rnou2;
    private RespostaNumeric rnum1, rnum2;

    @Before
    public void setUp() {
        intClustering = mock(IntClustering.class);
        enquesta = mock(Enquesta.class);
        c1 = mock(Cluster.class);
        c2 = mock(Cluster.class);
        c3 = mock(Cluster.class);
        po = mock(PreguntaOrdenada.class);
        pt = mock(PreguntaText.class);
        pnom = mock(PreguntaNoOrdenadaMultiple.class);
        pnou = mock(PreguntaNoOrdenadaUnica.class);
        pnum = mock(PreguntaNumeric.class);
        ro1 = mock(RespostaOrdenada.class);
        rt1 = mock(RespostaText.class);
        rnom1 = mock(RespostaNoOrdenadaMultiple.class);
        rnou1 = mock(RespostaNoOrdenadaUnica.class);
        rnum1 = mock(RespostaNumeric.class);
        ro2 = mock(RespostaOrdenada.class);
        rt2 = mock(RespostaText.class);
        rnom2 = mock(RespostaNoOrdenadaMultiple.class);
        rnou2 = mock(RespostaNoOrdenadaUnica.class);
        rnum2 = mock(RespostaNumeric.class);

        preguntes = new ArrayList<>();
        preguntes.add(po);
        preguntes.add(pt);
        preguntes.add(pnom);
        preguntes.add(pnou);
        preguntes.add(pnum);
        clusters = new ArrayList<>();
        clusters.add(c1);
        clusters.add(c2);
        clusters.add(c3);
        u1 = mock(Usuari.class);
        u2 = mock(Usuari.class);
        u3 = mock(Usuari.class);
        u4 = mock(Usuari.class);
        u5 = mock(Usuari.class);
        u6 = mock(Usuari.class);

        when(enquesta.getPreguntes()).thenReturn(preguntes);

        when(intClustering.analitzaOptim(preguntes)).thenReturn(clusters);
        when(intClustering.analitzaEnKGrups(preguntes, 3)).thenReturn(clusters);
        when(intClustering.avaluaQualitatCluster(clusters, preguntes)).thenReturn(0.85);
        ArrayList<Usuari> mC1 = new ArrayList<>();
        mC1.add(u1);
        mC1.add(u2);
        ArrayList<Usuari> mC2 = new ArrayList<>();
        mC2.add(u3);
        mC2.add(u4);
        mC2.add(u5);
        mC2.add(u6);
        ArrayList<Usuari> mC3 = new ArrayList<>();

        ArrayList<Resposta<?>> centroidC1 = new ArrayList<>();
        centroidC1.add(ro1);
        centroidC1.add(rt1);
        centroidC1.add(rnom1);
        centroidC1.add(rnou1);
        centroidC1.add(rnum1);
        ArrayList<Resposta<?>> centroidC2 = new ArrayList<>();
        centroidC2.add(ro2);
        centroidC2.add(rt2);
        centroidC2.add(rnom2);
        centroidC2.add(rnou2);
        centroidC2.add(rnum2);
        ArrayList<Resposta<?>> centroidC3 = new ArrayList<>();

        when(c1.getMembres()).thenReturn(mC1);
        when(c2.getMembres()).thenReturn(mC2);
        when(c3.getMembres()).thenReturn(mC3);
        when(c1.getRepresentant()).thenReturn(u1);
        when(c2.getRepresentant()).thenReturn(u3);
        when(c3.getRepresentant()).thenReturn(null);
        when(c1.getCentroid()).thenReturn(centroidC1);
        when(c2.getCentroid()).thenReturn(centroidC2);
        when(c3.getCentroid()).thenReturn(centroidC3);

        when(u1.getUsername()).thenReturn("u1");
        when(u2.getUsername()).thenReturn("u2");
        when(u3.getUsername()).thenReturn("u3");
        when(u4.getUsername()).thenReturn("u4");
        when(u5.getUsername()).thenReturn("u5");
        when(u6.getUsername()).thenReturn("u6");

        when(rnom1.answerToString()).thenReturn("rnom1");
        when(rnom2.answerToString()).thenReturn("rnom2");
        when(rnou1.answerToString()).thenReturn("rnou1");
        when(rnou2.answerToString()).thenReturn("rnou2");
        when(rt1.answerToString()).thenReturn("rt1");
        when(rt2.answerToString()).thenReturn("rt2");
        when(ro1.answerToString()).thenReturn("ro1");
        when(ro2.answerToString()).thenReturn("ro2");
        when(rnum1.answerToString()).thenReturn("rnum1");
        when(rnum2.answerToString()).thenReturn("rnum2");

        //Aquestes inicialitzacions son per evitar que .getAnswer() retorni null
        Set<String> aux = new HashSet<>();
        when(rnom1.getAnswer()).thenReturn(aux);
        when(rnom2.getAnswer()).thenReturn(aux);
        when(rnou1.getAnswer()).thenReturn("rnou1");
        when(rnou2.getAnswer()).thenReturn("rnou2");
        when(rt1.getAnswer()).thenReturn("rt1");
        when(rt2.getAnswer()).thenReturn("rt2");
        when(ro1.getAnswer()).thenReturn(1);
        when(ro2.getAnswer()).thenReturn(1);
        when(rnum1.getAnswer()).thenReturn(1.0);
        when(rnum2.getAnswer()).thenReturn(1.0);
    }

    @Test
    public void testCreadoraAnalisiEnquesta() {
        analisiEnquesta = new AnalisiEnquesta(enquesta, intClustering);
        assertNotNull(analisiEnquesta);
        analisiEnquesta = new AnalisiEnquesta(null, intClustering);
        assertNotNull(analisiEnquesta);
        analisiEnquesta = new AnalisiEnquesta(enquesta, null);
        assertNotNull(analisiEnquesta);
        analisiEnquesta = new AnalisiEnquesta(null, null);
    }

    @Test
    public void testExecutaAnalisiEnquestaOptim() {
        analisiEnquesta = new AnalisiEnquesta(enquesta, intClustering);
        analisiEnquesta.executaAnalisiEnquestaOptim();

        assertEquals(clusters, analisiEnquesta.getClusters());
        assertEquals(0.85, analisiEnquesta.getQualitatCluster(), 0.001);
    }

    @Test
    public void testExecutaAnalisiEnquestaAmbKClusters() {
        analisiEnquesta = new AnalisiEnquesta(enquesta, intClustering);


        analisiEnquesta.executaAnalisiEnquestaAmbKClusters(3);

        assertEquals(clusters, analisiEnquesta.getClusters());
        assertEquals(0.85, analisiEnquesta.getQualitatCluster(), 0.001);
    }

    @Test
    public void testGetRepresentantsPerCluster() {
        analisiEnquesta = new AnalisiEnquesta(enquesta, intClustering);
        analisiEnquesta.executaAnalisiEnquestaOptim();
        List<List<String>> members = analisiEnquesta.getMembresPerCluster();
        List<List<String>> expected = new ArrayList<>();
        List<String> cluster1 = new ArrayList<>();
        cluster1.add("u1");
        cluster1.add("u2");
        List<String> cluster2 = new ArrayList<>();
        cluster2.add("u3");
        cluster2.add("u4");
        cluster2.add("u5");
        cluster2.add("u6");
        List<String> cluster3 = new ArrayList<>();
        expected.add(cluster1);
        expected.add(cluster2);
        expected.add(cluster3);
        assertEquals(expected, members);
    }

    @Test
    public void testGetRepresentantsCluster() {
        analisiEnquesta = new AnalisiEnquesta(enquesta, intClustering);
        analisiEnquesta.executaAnalisiEnquestaOptim();
        List<String> representants = analisiEnquesta.getRepresentantsCluster();
        List<String> expected = new ArrayList<>();
        expected.add("u1");
        expected.add("u3");
        expected.add("emptyCentroid");
        assertEquals(expected, representants);
    }


    @Test
    public void testGetPerfilsPerCluster() {
        analisiEnquesta = new AnalisiEnquesta(enquesta, intClustering);
        analisiEnquesta.executaAnalisiEnquestaOptim();
        List<List<String>> perfils = analisiEnquesta.getPerfilsPerCluster();
        List<List<String>> expected = new ArrayList<>();
        List<String> cluster1 = new ArrayList<>();
        cluster1.add("ro1");
        cluster1.add("rt1");
        cluster1.add("rnom1");
        cluster1.add("rnou1");
        cluster1.add("rnum1");
        List<String> cluster2 = new ArrayList<>();
        cluster2.add("ro2");
        cluster2.add("rt2");
        cluster2.add("rnom2");
        cluster2.add("rnou2");
        cluster2.add("rnum2");
        List<String> cluster3 = new ArrayList<>();
        expected.add(cluster1);
        expected.add(cluster2);
        expected.add(cluster3);
        assertEquals(expected, perfils);
    }
}