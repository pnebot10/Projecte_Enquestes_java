
import Excepcions.*;
import controladors.*;
import org.junit.*;

import static org.mockito.Mockito.*;

import static org.junit.Assert.*;
import domini.*;
import persistencia.*;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TestCtrlEnquesta {
    private Enquesta e;
    private static Usuari u;
    private static CtrlPersistencia ctrlPersistencia;
    private static CtrlEnquesta ctrlEnquesta;
    private static CtrlDomini ctrlDomini;
    private static String baseTestPath = "src/test/java/dades";

    @BeforeClass
    public static void setUp() {
        ctrlDomini = CtrlDomini.getInstance(baseTestPath);
        ctrlDomini.crearUsuari("u1", "pwd1");
        ctrlDomini.iniciarSessio("u1", "pwd1");
        u = ctrlDomini.getUsuariActual();
        ctrlEnquesta = CtrlEnquesta.getInstance(baseTestPath);
        ctrlPersistencia = CtrlPersistencia.getInstance(baseTestPath);

        //u = mock(Usuari.class);
    }

    private static boolean borrarCarpeta(Path carpeta) {
        File fitxer = carpeta.toFile();
        if (!fitxer.exists()) return false;

        if (fitxer.isDirectory()) {
            File[] fitxers = fitxer.listFiles();
            if (fitxers == null) return false;
            for (File f : fitxers) {
                borrarCarpeta(f.toPath());
            }
        }
        return fitxer.delete();
    }

    @AfterClass
    public static void deleteAfter() {
        borrarCarpeta(Paths.get(baseTestPath));
    }
        // ------ crear enquesta

    @Test (expected = IllegalArgumentException.class)
    public void crear_enquestaTITOLnull(){
        try {
            ctrlEnquesta.crearEnquesta(null, "desc", u);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    @Test
    public void crear_enquesta(){
        try {
            ctrlEnquesta.crearEnquesta("desc", "pwd", u);
            e = ctrlEnquesta.getEnquestaActual();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            fail(ex.getMessage());
        }
        for(Rol r : e.getRols()){
            assertEquals(tipusRol.CREADOR, r.gettRol());
        }
        assertTrue(ctrlPersistencia.existeixEnquesta(e.getId()));
    }

    // ---- esborrar enquesta
    @Test
    public void esborrar_enquesta(){
        try {
            ctrlEnquesta.crearEnquesta("desc1", "pwd1", u);
            Enquesta e = ctrlEnquesta.getEnquestaActual();
            int idE = e.getId();
            ctrlEnquesta.esborrarEnquesta(u, (idE)+"."+"desc1");
            assertFalse(ctrlPersistencia.existeixEnquesta(idE));
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    @Test (expected = EnquestaNoExisteix.class)
    public void esborrar_enquesta_inexistent(){
        try {
            ctrlEnquesta.esborrarEnquesta(u, "u1");
        } catch (EnquestaNoExisteix e) {
            throw e;
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

}

