import Excepcions.*;
import com.google.gson.Gson;

import domini.Usuari;
import domini.tipusRol;

import dto.UsuariDTO;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import persistencia.PersistenciaUsuari;

import java.io.File;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import static org.junit.Assert.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class TestPersistenciaUsuari {
    //private static CtrlPersistencia ctrlPersistencia;
    private static PersistenciaUsuari persistenciaUsuari;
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
        persistenciaUsuari = PersistenciaUsuari.getInstance(baseTestPath);
    }

    @AfterClass
    public static void deleteAfter() {
        borrarCarpeta(Paths.get(baseTestPath));
    }

    @Before
    public void delete() {
        //ctrlDomini = CtrlDomini.getInstance(baseTestPath);
        borrarCarpeta(Paths.get(baseTestPath));
    }

    @Test
    public void existeixUsuariTest() {
        //Subtest1: usuari no existeix
        assertFalse(persistenciaUsuari.existeixUsuari(__newtestuser__));
        //Subtest2: usuari nom buit o null
        assertFalse(persistenciaUsuari.existeixUsuari(""));
        assertFalse(persistenciaUsuari.existeixUsuari(null));
        Path pathUsuari = Paths.get(baseTestPath, "usuari", __newtestuser__);
        try {
            Files.createDirectories(pathUsuari);
            Files.createFile(Path.of(pathUsuari + "/" + __newtestuser__ + ".json"));
        } catch (Exception e) {
            fail("No s'ha pogut crear el directori de l'usuari de test.");
        }
        //Subtest3: usuari existeix
        assertTrue(persistenciaUsuari.existeixUsuari(__newtestuser__));
    }

    @Test (expected = UsuariJaExisteix.class)
    public void crearUsuariJaExistentTest() {
        try {
            persistenciaUsuari.crearUsuari(__newtestuser__, "password123");
            persistenciaUsuari.crearUsuari(__newtestuser__, "password123");
        } catch (UsuariJaExisteix e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = IllegalArgumentException.class)
    public void crearUsuariSenseUsuariTest() {
        try {
            persistenciaUsuari.crearUsuari("", "password123");
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = IllegalArgumentException.class)
    public void crearUsuariSensePWDTest() {
        try {
            persistenciaUsuari.crearUsuari(__newtestuser__, "");
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = IllegalArgumentException.class)
    public void crearUsuariNullUsuariTest() {
        try {
            persistenciaUsuari.crearUsuari(null, "password123");
        }  catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = IllegalArgumentException.class)
    public void crearUsuariNullPWDTest() {
        try {
            persistenciaUsuari.crearUsuari(__newtestuser__, null);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test
    public void crearUsuariCorrecteTest() {
        try {
            persistenciaUsuari.crearUsuari(__newtestuser__, "password123");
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
            persistenciaUsuari.getUsuari("");
        } catch (UsuariNoExisteix e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = UsuariNoExisteix.class)
    public void getUsuariNullUsername() {
        try {
            persistenciaUsuari.getUsuari(null);
        } catch (UsuariNoExisteix e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = UsuariNoExisteix.class)
    public void getUsuariInexistent() {
        try {
            persistenciaUsuari.getUsuari("__nonexistentuser__");
        } catch (UsuariNoExisteix e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test
    public void getUsuariExistent() throws Exception {
        crearUsuari("a", "a");
        Usuari u = persistenciaUsuari.getUsuari("a");
        assertEquals("a", u.getUsername());
        assertEquals("a", u.getPassword());
    }

    private void crearUsuari(String username, String pwd) throws Exception {
        Path pathUsuari = Paths.get(baseTestPath + "/usuari", username);
        Files.createDirectories(pathUsuari);
        //Creem el fitxer .json que contrindra la informacio basica de l'usuari
        Path fitxerUsuari = pathUsuari.resolve(username+".json");
        String usuarienJson = "{\"username\":\"" + username + "\",\"password\":\"" + pwd + "\"}";
        Files.writeString(fitxerUsuari, usuarienJson, StandardCharsets.UTF_8, StandardOpenOption.CREATE);

    }

    private void crearEnquesta(Integer idEnquesta, String nom, String desc) throws Exception {
        Path base = Paths.get(baseTestPath,"enquesta");
        Path carpetaEnquesta = base.resolve(idEnquesta.toString());
        Files.createDirectories(carpetaEnquesta); //si no existeix la carpeta la creem

        Path fitxerJson = carpetaEnquesta.resolve("info.json");

        String json = "{\"id\":" + idEnquesta + "0,\"nom\":\"" + nom + "\",\"desc\":\"" + desc + "\"}";
        //guardem info fitxer json de l'enquesta
        Files.writeString(fitxerJson, json, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING);
    }



    @Test
    public void testAssignarRol() {
        try {
            crearUsuari(__newtestuser__, "password123");
            crearEnquesta(1, "TestAssignar", "DescripcioAssignar");
            persistenciaUsuari.assignarRol(__newtestuser__, tipusRol.MODIFICADOR, 1);
            Path prol = Paths.get(baseTestPath, "usuari", __newtestuser__, __newtestuser__ + ".MODIFICADOR.1.json");
            assertTrue(Files.exists(prol));
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = RolJaAssociat.class)
    public void testAssignarRolDuplicat() throws Exception {
        crearUsuari(__newtestuser__, "password123");
        crearEnquesta(1, "TestAssignar", "DescripcioAssignar");
        persistenciaUsuari.assignarRol(__newtestuser__, tipusRol.MODIFICADOR, 1);
        persistenciaUsuari.assignarRol(__newtestuser__, tipusRol.MODIFICADOR, 1);
    }

    @Test (expected = UsuariNoExisteix.class)
    public void testAssignarRolUsuariNoExistent() throws Exception {
        crearEnquesta(1, "TestAssignar", "DescripcioAssignar");
        persistenciaUsuari.assignarRol(__newtestuser__, tipusRol.MODIFICADOR, 1);
        persistenciaUsuari.assignarRol(__newtestuser__, tipusRol.MODIFICADOR, 1);
    }

    @Test
    public void testDessasignarRol() {
        try {
            crearUsuari(__newtestuser__, "password123");
            crearEnquesta(1, "TestAssignar", "DescripcioAssignar");
            String rolC = "{\"tRol\":\"MODIFICADOR\",\"idUsuari\":\"" + __newtestuser__ + "\",\"idEnquesta\":1}";
            Path prol = Paths.get(baseTestPath, "usuari", __newtestuser__, __newtestuser__ + ".MODIFICADOR.1.json");
            Files.writeString(prol, rolC, StandardCharsets.UTF_8, StandardOpenOption.CREATE);
            persistenciaUsuari.desassignarRol(__newtestuser__, 1, tipusRol.MODIFICADOR);
            assertFalse(Files.exists(prol));
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = UsuariNoExisteix.class)
    public void testDessasignarRolUsuariNoExistent() throws Exception {
        crearEnquesta(1, "TestAssignar", "DescripcioAssignar");
        persistenciaUsuari.desassignarRol(__newtestuser__, 1, tipusRol.MODIFICADOR);
    }

    @Test (expected = UsuariNoTePermis.class)
    public void testDessasignarRolUsuariNoTeElPermis() throws Exception {

        crearUsuari(__newtestuser__, "password123");
        crearEnquesta(1, "TestAssignar", "DescripcioAssignar");
        String rolC = "{\"tRol\":\"MODIFICADOR\",\"idUsuari\":\"" + __newtestuser__ + "\",\"idEnquesta\":1}";
        Path prol = Paths.get(baseTestPath, "usuari", __newtestuser__, __newtestuser__ + ".MODIFICADOR.1.json");
        Files.writeString(prol, rolC, StandardCharsets.UTF_8, StandardOpenOption.CREATE);
        persistenciaUsuari.desassignarRol(__newtestuser__, 1, tipusRol.RESPONENT);
        assertFalse(Files.exists(prol));
    }

    @Test
    public void testExisteixRol() throws Exception {
        //Subtest1: rol no existeix
        assertFalse(persistenciaUsuari.existeixRol(__newtestuser__, tipusRol.MODIFICADOR, 1));
        crearUsuari(__newtestuser__, "password123");
        crearEnquesta(1, "TestAssignar", "DescripcioAssignar");
        String rolC = "{\"tRol\":\"MODIFICADOR\",\"idUsuari\":\"" + __newtestuser__ + "\",\"idEnquesta\":1}";
        Path prol = Paths.get(baseTestPath, "usuari", __newtestuser__, __newtestuser__ + ".MODIFICADOR.1.json");
        Files.writeString(prol, rolC, StandardCharsets.UTF_8, StandardOpenOption.CREATE);
        assertTrue(Files.exists(prol));
        //Subtest2: rol existeix
        assertTrue(persistenciaUsuari.existeixRol(__newtestuser__, tipusRol.MODIFICADOR, 1));
    }

    @Test
    public void testSingleton() {
        PersistenciaUsuari instance1 = PersistenciaUsuari.getInstance(baseTestPath);
        PersistenciaUsuari instance2 = PersistenciaUsuari.getInstance(baseTestPath);
        assertSame(instance1, instance2);
    }
}
