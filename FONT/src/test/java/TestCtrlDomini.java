import Excepcions.*;
import dto.EnquestaDTO;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import domini.*;
import persistencia.*;
import controladors.*;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;


public class TestCtrlDomini {

    private Usuari u;
    private static CtrlPersistencia ctrlPersistencia;
    private static CtrlDomini ctrlDomini;
    private Enquesta e;
    private EnquestaDTO edto;
    private static String baseTestPath = "src/test/java/dades";

    @BeforeClass
    public static void setUp() {
        borrarCarpeta(Paths.get(baseTestPath));
        ctrlDomini = CtrlDomini.getInstance(baseTestPath);
        ctrlPersistencia = CtrlPersistencia.getInstance(baseTestPath);
        ctrlDomini.crearUsuari("anna", "anna");
        ctrlDomini.iniciarSessio("anna", "anna");
        ctrlDomini.crearEnquestaBuida("hola", "hola");
        ctrlDomini.tancarSessio();


    }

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
    public void beforeEach() {
        ctrlDomini.tancarSessio();
    }

    @AfterClass
    public static void deleteAfter() {
        borrarCarpeta(Paths.get(baseTestPath));
    }

    @Test(expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL1() {
        ctrlDomini.crearUsuari(null, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL2() {
        ctrlDomini.crearUsuari(null, "contrasenya");
    }

    @Test(expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL3() {
        ctrlDomini.crearUsuari("nom_usuari", null);
    }

    @Test(expected = UsuariJaExisteix.class)
    public void crear_usuari_ja_existent() {
        ctrlDomini.crearUsuari("usuari1", "123");
        ctrlDomini.crearUsuari("usuari1", "123");
    }

    @Test
    public void crearUsuariCorrectament() {
        try {

            ctrlDomini.crearUsuari("crearUsuariCorrectament", "crearUsuariCorrectament");
            assertTrue(ctrlPersistencia.existeixUsuari("crearUsuariCorrectament"));
            u = ctrlPersistencia.getUsuari("crearUsuariCorrectament", "crearUsuariCorrectament");
            assertEquals("crearUsuariCorrectament", u.getUsername());
            assertEquals("crearUsuariCorrectament", u.getPassword());
            u = ctrlPersistencia.getUsuari("crearUsuariCorrectament");
            assertEquals("crearUsuariCorrectament", u.getUsername());
            assertEquals("crearUsuariCorrectament", u.getPassword());
        } catch (Exception e) {
            fail();
        }
    }

    @Test(expected = UsuariNoExisteix.class)
    public void iniciaSessio_usuariNULL() {
        ctrlDomini.iniciarSessio(null, null);
    }

    @Test(expected = ContrasenyaIncorrecte.class)
    public void iniciaSessio_usuariPWD() {
        ctrlDomini.iniciarSessio("anna", "pwd");
    }

    @Test(expected = UsuariNoExisteix.class)
    public void iniciaSessio_usuariNOEXISTEIX() {
        ctrlDomini.iniciarSessio("marc", "pwd");
    }

    @Test
    public void iniciaSessio_usuari() {
        try {
            ctrlDomini.iniciarSessio("anna", "anna");
            u = ctrlPersistencia.getUsuari("anna", "anna");
            assertEquals(ctrlDomini.getUsuariActual(), u);
        } catch (Exception e) {
            System.out.println(e);
            fail();
        }
    }

    @Test
    public void comprova_enquesta_actual() {
        try {
            ctrlDomini.iniciarSessio("anna", "anna");
            ctrlDomini.seleccionarEnquesta(0);
            e = ctrlPersistencia.getEnquestaBuida(0);
            Enquesta e2 = ctrlDomini.getEnquestaActual();
            assertEquals(e.getId(), e2.getId());
        } catch (Exception e) {
            fail();
        }
    }

    @Test(expected = NullPointerException.class)
    public void assignar_rols_null() {
        ctrlDomini.assignarRol(null, null, null);
    }

    @Test(expected = UsuariNoExisteix.class)
    public void assignar_rols_us_no_exists() {
        try {
            ctrlDomini.iniciarSessio("anna", "anna");
            e = ctrlPersistencia.getEnquestaBuida(0);
            ctrlDomini.assignarRol("pepito", tipusRol.RESPONENT, new EnquestaDTO(e.getId(), e.getNom(), e.getDesc()));
        } catch (UsuariNoExisteix u) {
            throw u;
        } catch (Exception e) {
            fail();
        }
    }
    @Test
    public void assignar_rols_correct() {
        try {
            ctrlDomini.crearUsuari("assignar_rols_correct", "assignar_rols_correct");
            ctrlDomini.iniciarSessio("assignar_rols_correct", "assignar_rols_correct");
            ctrlDomini.crearEnquestaBuida("a", "b");
            e = ctrlPersistencia.getEnquestaBuida(1);
        } catch (Exception e) {
            fail();
        }
        ctrlDomini.assignarRol("anna", tipusRol.RESPONENT, new EnquestaDTO(e.getId(), e.getNom(), e.getDesc()));
        Usuari aux = null;
        try {
            aux = ctrlPersistencia.getUsuari("assignar_rols_correct");
        } catch (Exception e) {
            fail();
        }
        if (aux == null) fail();
        Enquesta e = aux.getRols().getFirst().getEnquesta();
        Enquesta e2 = ctrlDomini.getEnquestaActual();
        assertEquals(e.getRols().getFirst().gettRol(), e2.getRols().getFirst().gettRol());
        assertEquals(e.getRols().getFirst().getEnquesta().getId(), e2.getRols().getFirst().getEnquesta().getId());
        assertEquals(e.getRols().getFirst().getUsuari().getUsername(), e2.getRols().getFirst().getUsuari().getUsername());
        borrarCarpeta(Path.of(baseTestPath + "/enquesta/" + e.getId()));
        borrarCarpeta(Path.of(baseTestPath + "/usuari/assignar_rols_correct"));
        borrarCarpeta(Path.of(baseTestPath + "/usuari/anna/"+ "anna.RESPONENT." + e.getId() + ".json"));
    }
    @Test (expected = RolJaAssociat.class)
    public void assignar_rol_rol_ja_exists() {

        try {
            ctrlDomini.crearUsuari("u1", "u1");
            ctrlDomini.iniciarSessio("anna", "anna");
            e = ctrlPersistencia.getEnquestaBuida(0);
        } catch (Exception e) {
            fail();
        }
        ctrlDomini.assignarRol("u1", tipusRol.RESPONENT, new EnquestaDTO(e.getId(), e.getNom(), e.getDesc()));

        ctrlDomini.assignarRol("u1", tipusRol.RESPONENT, new EnquestaDTO(e.getId(), e.getNom(), e.getDesc()));
        Enquesta e2 = ctrlDomini.getEnquestaActual();
        assertEquals(e, e2);


    }

    @Test (expected = UsuariNoTePermis.class)
    public void dessasignar_rols_enquesta_no_exists() {
        ctrlDomini.iniciarSessio("anna", "anna");
        ctrlDomini.desassignarRol("anna", tipusRol.RESPONENT, new EnquestaDTO(999, "nom", "desc"));
    }

    @Test (expected = UsuariNoExisteix.class)
    public void dessasignar_rols_UsuariNoExisteix() {
        try {
            ctrlDomini.iniciarSessio("anna", "anna");
            e = ctrlPersistencia.getEnquestaBuida(0);
        } catch (Exception e) {
            System.out.println(e);
            fail();
        }
        ctrlDomini.desassignarRol("dessasignar_rols_UsuariNoExisteix", tipusRol.RESPONENT, new EnquestaDTO(e.getId(), e.getNom(), e.getDesc()));
    }

    @Test (expected = UsuariNoTePermis.class)
    public void dessasignar_rols_UsuariNoTePermis() {
        try {
            ctrlDomini.iniciarSessio("anna", "anna");
            e = ctrlPersistencia.getEnquestaBuida(0);
        } catch (UsuariNoTePermis e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
        ctrlDomini.desassignarRol("anna", tipusRol.RESPONENT, new EnquestaDTO(0, e.getNom(), e.getDesc()));
    }
}
