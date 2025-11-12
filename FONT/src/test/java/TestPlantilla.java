import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import static org.mockito.Mockito.*;
import domini.*;

public class TestPlantilla {

    private Plantilla plantilla;
    private PreguntaNoOrdenadaMultiple prNOm;
    private PreguntaNoOrdenadaUnica prNOu;
    private PreguntaNumeric prN;
    private PreguntaOrdenada prO;
    private PreguntaText prT;

    @Before
    public void setUp() {
        plantilla = new Plantilla();
    }

    @Test
    public void testCreacioPlantillaPerDefecte() {
        plantilla = new Plantilla();
        assertNotNull("La plantilla no s'ha creat correctament", plantilla);
        assertNotNull("La llista de preguntes no hauria de ser null", plantilla.getPreguntes());
        assertTrue("La llista de preguntes hauria d'estar buida", plantilla.getPreguntes().isEmpty());
    }

    @Test
    public void testCreacioPlantillaAmbParametres() {
        plantilla = new Plantilla(1, "plantilla de test");
        assertEquals("L'identificador no coincideix", 1, plantilla.getIdPlantilla());
        assertNotNull("La llista de preguntes no hauria de ser null", plantilla.getPreguntes());
        assertTrue("La llista de preguntes hauria d'estar buida", plantilla.getPreguntes().isEmpty());
    }
    @Test
    public void testSetIDiGetID() {
        plantilla = new Plantilla();
        plantilla.setIdPlantilla(10);
        assertEquals("L'id de la plantilla no coincideix", 10, plantilla.getIdPlantilla());
    }
    @Test
    public void testAssociaPreguntesPerArray() {
        ArrayList<Pregunta> preguntes = new ArrayList<>();
        preguntes.add(prN);
        preguntes.add(prT);
        preguntes.add(prO);
        preguntes.add(prNOm);
        preguntes.add(prNOu);

        plantilla.associaPreguntes(preguntes);

        assertEquals("La plantilla hauria de tenir 5 preguntes", 5, plantilla.getPreguntes().size());
        assertTrue("Hauria de contenir la pregunta", plantilla.getPreguntes().contains(prN));
        assertTrue("Hauria de contenir la pregunta", plantilla.getPreguntes().contains(prT));
        assertTrue("Hauria de contenir la pregunta", plantilla.getPreguntes().contains(prO));
        assertTrue("Hauria de contenir la pregunta", plantilla.getPreguntes().contains(prNOm));
        assertTrue("Hauria de contenir la pregunta", plantilla.getPreguntes().contains(prNOu));
    }

    @Test
    public void testAssociaPregunta() {
        plantilla.associaPregunta(prN);

        assertEquals("S'hauria d'afegir una pregunta", 1, plantilla.getPreguntes().size());
        assertTrue("La pregunta hauria d'estar dins la llista", plantilla.getPreguntes().contains(prN));
    }



}
