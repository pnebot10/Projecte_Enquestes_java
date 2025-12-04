import Excepcions.ContrasenyaIncorrecte;
import Excepcions.UsuariJaExisteix;
import Excepcions.UsuariNoExisteix;
import controladors.CtrlDomini;

import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.*;

import persistencia.CtrlPersistencia;

import java.io.File;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TestCtrlPersistencia {

    private static CtrlPersistencia ctrlPersistencia;
    private static CtrlDomini ctrlDomini;
    private static final String baseTestPath = "src/test/java/dades";
    private final String __newtestuser__ = "__newtestuser__";

    private static void borrarCarpeta(Path carpeta) {
        File fitxer = carpeta.toFile();
        if (!fitxer.exists()) return;

        if (fitxer.isDirectory()) {
            File[] fitxers = fitxer.listFiles();
            if (fitxers == null) return;
            for (File f : fitxers) {
                borrarCarpeta(f.toPath());
            }
        }
        fitxer.delete();
    }

    @BeforeClass
    public static void setUp() {
        ctrlPersistencia = CtrlPersistencia.getInstance(baseTestPath);
    }

    @AfterClass
    public static void deleteAfter() {
        borrarCarpeta(Paths.get(baseTestPath));
    }

    @Before
    public void delete() {
        ctrlDomini = CtrlDomini.getInstance(baseTestPath);
       // ctrlDomini.tancarSessio();
       // ctrlDomini.crearUsuari("anna", "anna");
        //ctrlDomini.iniciarSessio("anna", "anna");
        //ctrlDomini.crearEnquestaBuida("hola", "hola");
        borrarCarpeta(Paths.get(baseTestPath));
    }

    @Test
    public void existeixUsuariTest() {
        assertFalse(ctrlPersistencia.existeixUsuari(__newtestuser__));
        assertFalse(ctrlPersistencia.existeixUsuari(""));
        assertFalse(ctrlPersistencia.existeixUsuari(null));
        Path pathUsuari = Paths.get(baseTestPath, "usuari", __newtestuser__);
        try {
            Files.createDirectories(pathUsuari);
            Files.createFile(Path.of(pathUsuari + "/" + __newtestuser__ + ".json"));
        } catch (Exception e) {
            fail("No s'ha pogut crear el directori de l'usuari de test.");
        }
        assertTrue(ctrlPersistencia.existeixUsuari(__newtestuser__));
    }

    @Test (expected = UsuariJaExisteix.class)
    public void crearUsuariJaExistentTest() {
        try {
            ctrlPersistencia.crearUsuari(__newtestuser__, "password123");
            ctrlPersistencia.crearUsuari(__newtestuser__, "password123");
        } catch (UsuariJaExisteix e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = IllegalArgumentException.class)
    public void crearUsuariSenseUsuariTest() {
        try {
            ctrlPersistencia.crearUsuari("", "password123");
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = IllegalArgumentException.class)
    public void crearUsuariSensePWDTest() {
        try {
            ctrlPersistencia.crearUsuari(__newtestuser__, "");
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = IllegalArgumentException.class)
    public void crearUsuariNullUsuariTest() {
        try {
            ctrlPersistencia.crearUsuari(null, "password123");
        }  catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = IllegalArgumentException.class)
    public void crearUsuariNullPWDTest() {
        try {
            ctrlPersistencia.crearUsuari(__newtestuser__, null);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test
    public void crearUsuariCorrecteTest() {
        try {
            ctrlPersistencia.crearUsuari(__newtestuser__, "password123");
        } catch (Exception e) {
            fail();
        }
        Path pathUsuari = Paths.get(baseTestPath, "usuari", __newtestuser__);
        Path fitxerUsuari = pathUsuari.resolve(__newtestuser__+".json");
        assertTrue(Files.exists(fitxerUsuari));
        assertTrue(Files.exists(pathUsuari));
        assertTrue(Files.isDirectory(pathUsuari));
        String newUserToJSON = "{\"username\":\"__newtestuser__\",\"password\":\"password123\"}";
        try {
            String fitxerContingut = Files.readString(fitxerUsuari);
            assertEquals(newUserToJSON, fitxerContingut);
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = UsuariNoExisteix.class)
    public void getUsuariBuitUsername() {
        try {
            ctrlPersistencia.getUsuari("", "password123");
        } catch (UsuariNoExisteix e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = UsuariNoExisteix.class)
    public void getUsuariNullUsername() {
        try {


            ctrlPersistencia.getUsuari(null, "ewqe");
        } catch (UsuariNoExisteix e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = ContrasenyaIncorrecte.class)
    public void getUsuariBuitPWD() {
        try {
            ctrlDomini.crearUsuari(__newtestuser__, __newtestuser__);
            ctrlPersistencia.getUsuari(__newtestuser__, "");
        } catch (ContrasenyaIncorrecte e) {
            throw e;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            fail();
        }
    }

    @Test (expected = ContrasenyaIncorrecte.class)
    public void getUsuariNullPWD() {
        try {
            ctrlDomini.crearUsuari(__newtestuser__, __newtestuser__);
            ctrlPersistencia.getUsuari(__newtestuser__, null);
        } catch (ContrasenyaIncorrecte e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = UsuariNoExisteix.class)
    public void getUsuariInexistent() {
        try {
            assertNull(ctrlPersistencia.getUsuari("__nonexistentuser__", "somepassword"));
        } catch (UsuariNoExisteix e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

}
