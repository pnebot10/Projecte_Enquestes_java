import Excepcions.UsuariJaExisteix;
import Excepcions.UsuariNoExisteix;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import persistencia.CtrlPersistencia;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class testCtrlPersistencia {

    private static CtrlPersistencia ctrlPersistencia;
    String __newtestuser__ = "__newtestuser__";

    @Before
    public void setUp() {
        ctrlPersistencia = CtrlPersistencia.getInstance("src/test/java/dades");
    }

    @After
    public void delete() {
        Path pathUsuari = Paths.get("src/main/java/persistencia/dades/usuari", __newtestuser__);
        Path fitxerUsuari = pathUsuari.resolve(__newtestuser__ +".json");
        try {
            Files.deleteIfExists(fitxerUsuari);
            Files.deleteIfExists(pathUsuari);
        } catch (Exception e) {
            fail("No s'ha pogut eliminar l'usuari de test després de les proves.");
        }
    }

    @Test
    public void existeixUsuariTest() {
        assertFalse(ctrlPersistencia.existeixUsuari(__newtestuser__));
        assertFalse(ctrlPersistencia.existeixUsuari(""));
        assertFalse(ctrlPersistencia.existeixUsuari(null));
        Path pathUsuari = Paths.get("src/main/java/persistencia/dades/usuari", __newtestuser__);
        try {
            Files.createDirectories(pathUsuari);
        } catch (Exception e) {
            fail("No s'ha pogut crear el directori de l'usuari de test.");
        }
        assertTrue(ctrlPersistencia.existeixUsuari(__newtestuser__));
        try {
            Files.deleteIfExists(pathUsuari);
        } catch (Exception e) {
            fail("No s'ha pogut eliminar el directori de l'usuari de test.");
        }
    }

    @Test (expected = UsuariJaExisteix.class)
    public void crearUsuariJaExistentTest() {
        ctrlPersistencia.crearUsuari(__newtestuser__, "password123");
        ctrlPersistencia.crearUsuari(__newtestuser__, "password123");
    }

    @Test (expected = IllegalArgumentException.class)
    public void crearUsuariSenseUsuariTest() {
        ctrlPersistencia.crearUsuari("", "password123");
    }

    @Test (expected = IllegalArgumentException.class)
    public void crearUsuariSensePWDTest() {
        ctrlPersistencia.crearUsuari(__newtestuser__, "");
    }

    @Test (expected = IllegalArgumentException.class)
    public void crearUsuariNullUsuariTest() {
        ctrlPersistencia.crearUsuari(null, "password123");
    }

    @Test (expected = IllegalArgumentException.class)
    public void crearUsuariNullPWDTest() {
        ctrlPersistencia.crearUsuari(__newtestuser__, null);
    }

    @Test
    public void crearUsuariCorrecteTest() {
        try {
            ctrlPersistencia.crearUsuari(__newtestuser__, "password123");
        } catch (Exception e) {
            fail("No s'ha pogut crear l'usuari de test.");
        }
        Path pathUsuari = Paths.get("src/main/java/persistencia/dades/usuari", __newtestuser__);
        Path fitxerUsuari = pathUsuari.resolve(__newtestuser__+".json");
        assertTrue(Files.exists(fitxerUsuari));
        assertTrue(Files.exists(pathUsuari));
        assertTrue(Files.isDirectory(pathUsuari));
        String newUserToJSON = "{\"username\":\"__newtestuser__\",\"password\":\"password123\"}";
        try {
            String fitxerContingut = Files.readString(fitxerUsuari);
            assertEquals(newUserToJSON, fitxerContingut);
        } catch (Exception e) {
            fail("No s'ha pogut llegir el fitxer de l'usuari de test.");
        }
    }

    @Test (expected = IllegalArgumentException.class)
    public void getUsuariBuitUsername() {
        ctrlPersistencia.getUsuari("", "password123");
    }

    @Test (expected = IllegalArgumentException.class)
    public void getUsuariNullUsername() {
        ctrlPersistencia.getUsuari(null, "ewqe");
    }

    @Test (expected = IllegalArgumentException.class)
    public void getUsuariBuitPWD() {
        ctrlPersistencia.getUsuari(__newtestuser__, "");
    }

    @Test (expected = IllegalArgumentException.class)
    public void getUsuariNullPWD() {
        ctrlPersistencia.getUsuari(__newtestuser__, null);
    }

    @Test (expected = UsuariNoExisteix.class)
    public void getUsuariInexistent() {
        assertNull(ctrlPersistencia.getUsuari("__nonexistentuser__", "somepassword"));
    }

}
