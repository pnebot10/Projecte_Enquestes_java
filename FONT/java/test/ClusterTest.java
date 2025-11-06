package test;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;

import java.util.ArrayList;

import domini.*;

public class ClusterTest {

    private Cluster clusterTest;

    // Stubs de Resposta i Pregunta
    private Resposta<String> ansU1Q1;
    private Resposta<Integer> ansU1Q2;

    private Usuari U1;
    private Usuari U2;

    @Before
    @SuppressWarnings("unchecked")
    public void setUp() {
        // Inicialitzem

        // Creem mocks per les respostes i preguntes
        ansU1Q1 = (Resposta<String>) mock(Resposta.class);
        ansU1Q2 = (Resposta<Integer>) mock(Resposta.class);
        U1 = mock(Usuari.class);
        U2 = mock(Usuari.class);



    }

    @Test
    //mes tard s'hauria de posar una excepcio
    public void testCreadoraClusterBuit() {
        clusterTest = new Cluster();
        assertEquals(0, clusterTest.getCentroid().size());
        assertEquals(0, clusterTest.getMembres().size());
    }

    @Test
    public void testCreadoraClusterAmbCentroid() {
        ArrayList<Resposta<?>> centroid = new ArrayList<>();
        centroid.add(ansU1Q1);
        centroid.add(ansU1Q2);

        clusterTest = new Cluster(centroid);
        assertEquals(2, clusterTest.getCentroid().size());
        assertEquals(0, clusterTest.getMembres().size());
        assertEquals(centroid, clusterTest.getCentroid());
    }

    @Test
    public void testAfegirMembre() {
        clusterTest = new Cluster();
        clusterTest.afegirMembre(U1);
        assertEquals(U1, clusterTest.getMembres().getFirst());
        assertEquals(1, clusterTest.getMembres().size());
        clusterTest.afegirMembre(U2);
        assertEquals(2, clusterTest.getMembres().size());
        assertEquals(U1, clusterTest.getMembres().get(0));
        assertEquals(U2, clusterTest.getMembres().get(1));
    }

    @Test
    public void testClearMembres() {
        clusterTest = new Cluster();
        clusterTest.afegirMembre(U1);
        assertEquals(U1, clusterTest.getMembres().getFirst());
        assertEquals(1, clusterTest.getMembres().size());
        clusterTest.clearMembres();
        assertEquals(0, clusterTest.getMembres().size());
        clusterTest.afegirMembre(U2);
        assertEquals(1, clusterTest.getMembres().size());
        assertEquals(U2, clusterTest.getMembres().getFirst());
    }

    @Test
    public void testGetCentroid() {
        ArrayList<Resposta<?>> centroid = new ArrayList<>();
        centroid.add(ansU1Q1);
        centroid.add(ansU1Q2);
        clusterTest = new Cluster(centroid);
        assertEquals(centroid, clusterTest.getCentroid());
    }

}