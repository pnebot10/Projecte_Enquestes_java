import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.*;
import domini.*;

import java.util.ArrayList;

public class ClusterTest {

    private Cluster clusterTest;

    // Stubs de Resposta i Pregunta
    private Resposta<String> ansU1Q1;
    private Resposta<Integer> ansU1Q2;

    private String U1;
    private String U2;

    @Before
    public void setUp() {
        // Inicialitzem

        // Creem mocks per les respostes i preguntes
        ansU1Q1 = (Resposta<String>) mock(Resposta.class);
        ansU1Q2 = (Resposta<Integer>) mock(Resposta.class);
        U1 = "u1";
        U2 = "u2";



    }

    @Test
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
    public void testCreadoraClusterAmbCentroidNull() {
        ArrayList<Resposta<?>> centroid = new ArrayList<>();
        centroid.add(null);
        centroid.add(null);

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
    public void testAfegirMembreNull() {
        clusterTest = new Cluster();
        clusterTest.afegirMembre(null);
        assertNull(clusterTest.getMembres().getFirst());
        assertEquals(1, clusterTest.getMembres().size());
        clusterTest.afegirMembre(null);
        assertEquals(2, clusterTest.getMembres().size());
        assertNull(clusterTest.getMembres().get(0));
        assertNull(clusterTest.getMembres().get(1));
        clusterTest.afegirMembre(U1);
        assertEquals(U1, clusterTest.getMembres().get(2));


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