import Excepcions.ContrasenyaIncorrecte;
import Excepcions.UsuariJaExisteix;
import Excepcions.UsuariNoExisteix;
import controladors.CtrlDomini;
import controladors.CtrlUsuari;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import domini.*;
import persistencia.*;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TestCtrlUsuari {

    private Usuari u;
    private static CtrlPersistencia ctrlPersistencia;
    private static CtrlDomini ctrlDomini;
    private static CtrlUsuari ctrlUsuari;
    private static String baseTestPath = "src/test/java/dades";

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

    @Before
    public void setUp() {
        ctrlPersistencia = CtrlPersistencia.getInstance(baseTestPath);
        ctrlUsuari = CtrlUsuari.getInstance(baseTestPath);
        ctrlDomini = CtrlDomini.getInstance(baseTestPath);
    }

    @AfterClass
    public static void deleteAfter() {
        borrarCarpeta(Paths.get(baseTestPath));
    }

    // -------- crear usuari

    @Test (expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL1(){
        try {
            ctrlUsuari.crearUsuari(null, null);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL2(){
        try {
        ctrlUsuari.crearUsuari(null,"contrasenya");
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL3(){
        try {
            ctrlUsuari.crearUsuari("nom_usuari",null);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = UsuariJaExisteix.class)
    public void crearUsuariJaExistent(){
        try {
            ctrlUsuari.crearUsuari("a", "a");
            ctrlUsuari.crearUsuari("a", "a");
        } catch (UsuariJaExisteix u) {
            throw u;
        } catch (Exception e) {
            fail();
        }
    }

    @Test
    public void crearUsuariCorrectament(){
        try {
            ctrlUsuari.crearUsuari("a","a");
            assertTrue(ctrlPersistencia.existeixUsuari("a"));
            u = ctrlPersistencia.getUsuari("a","a");
            assertEquals("a", u.getUsername());
            assertEquals("a", u.getPassword());
            u = ctrlPersistencia.getUsuari("a");
            assertEquals("a", u.getUsername());
            assertEquals("a", u.getPassword());
        } catch (Exception e) {
            fail();
        }

    }

    // ------ iniciar sessio

    @Test (expected = UsuariNoExisteix.class)
    public void iniciaSessio_usuariNULL(){
        try {
            ctrlUsuari.iniciarSessio(null, null);
        } catch (UsuariNoExisteix e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = ContrasenyaIncorrecte.class)
    public void iniciaSessio_usuariPWD(){
        try {
            ctrlUsuari.iniciarSessio("a", "p");
        } catch (ContrasenyaIncorrecte c) {
            throw c;
        } catch (Exception e) {
            fail();
        }
    }

    @Test (expected = UsuariNoExisteix.class)
    public void iniciaSessio_usuariNOEXISTEIX(){
        try {
            ctrlUsuari.iniciarSessio("m", "p");
        } catch (UsuariNoExisteix u) {
            throw u;
        } catch (Exception e) {
            fail();
        }
    }

    @Test
    public void iniciaSessio_usuari(){
        ctrlDomini.iniciarSessio("a","a");
        try {
            u = ctrlPersistencia.getUsuari("a", "a");
        } catch (Exception e) {
            fail();
        }
        assertEquals(ctrlDomini.getUsuariActual(),u);
    }

    // ---- tancar sessió
    @Test
    public void tancarSessio(){
        ctrlDomini.tancarSessio();
        assertNull(ctrlDomini.getUsuariActual());
    }
}

