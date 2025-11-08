import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import static org.mockito.Mockito.*;
import domini.*;

public class TestPlantilla {

    private Plantilla plantilla;

    @Before
    public void setUp() {
        plantilla = new Plantilla();
    }

    @Test
    public void testCreacioPlantillaPerDefecte() {
        plantilla = new Plantilla();
        assertNotNull("La plantilla no s'ha creat correctament", plantilla);
        assertTrue("La llista de preguntes hauria d'estar buida", plantilla.getPreguntes().isEmpty());
    }

    @Test
    public void testCreacioPlantillaAmbParametres() {
        Plantilla plantillaParam = new Plantilla(1);
        assertEquals("L'identificador no coincideix", 1, plantillaParam.getIdPlantilla());
    }
}
