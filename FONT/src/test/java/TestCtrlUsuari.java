import Excepcions.ContrasenyaIncorrecte;
import Excepcions.UsuariJaExisteix;
import Excepcions.UsuariNoExisteix;
import controladors.CtrlDomini;
import controladors.CtrlUsuari;
import static org.mockito.Mockito.*;
import org.junit.*;

import static org.junit.Assert.*;
import domini.*;
import persistencia.*;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.lang.reflect.Field;


public class TestCtrlUsuari {

    private Usuari u;
    private CtrlUsuari ctrlUsuari;
    private CtrlPersistencia persistenciaMock;
    private static String baseTestPath = "src/test/java/dades";



    @Before
    public void setUp() {
        //borrarCarpeta(Paths.get(baseTestPath));
        persistenciaMock = mock(CtrlPersistencia.class);
        Field campSingleton;
        try {
            campSingleton = CtrlPersistencia.class.getDeclaredField("singletonObject");
            campSingleton.setAccessible(true);
            campSingleton.set(null, persistenciaMock);
        } catch (Exception e) {
            fail(e.getMessage());
        }
        ctrlUsuari = CtrlUsuari.getInstance(baseTestPath);
    }
    // -------- crear usuari

    @Test (expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL1() throws Exception {
        doThrow(new IllegalArgumentException()).when(persistenciaMock).crearUsuari(null, null);
        ctrlUsuari.crearUsuari(null, null);
    }

    @Test (expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL2(){
        try {
            doThrow(new IllegalArgumentException()).when(persistenciaMock).crearUsuari(null, "contrasenya");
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
            doThrow(new IllegalArgumentException()).when(persistenciaMock).crearUsuari("nom_usuari", null);
            ctrlUsuari.crearUsuari("nom_usuari",null);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            fail();
        }
    }

    @Test
    public void crearUsuariCorrectament() throws Exception{
        ctrlUsuari.crearUsuari("a","a");
        verify(persistenciaMock).crearUsuari("a","a");//  u = ctrlUsuari.getUsuari("a");
    }

    // ------ iniciar sessio

    @Test (expected = UsuariNoExisteix.class)
    public void iniciaSessio_usuariNULL() throws Exception {

            doThrow(new UsuariNoExisteix()).when(persistenciaMock).getUsuari(null, null);
            ctrlUsuari.iniciarSessio(null, null);
    }

    @Test
    public void iniciaSessio_usuariPWD() throws  Exception {
        ctrlUsuari.iniciarSessio("a", "p");
        verify(persistenciaMock).getUsuari("a", "p");

    }

    @Test (expected = UsuariNoExisteix.class)
    public void iniciaSessio_usuariNOEXISTEIX(){
        try {
            doThrow(new UsuariNoExisteix()).when(persistenciaMock).getUsuari("m", "p");
            ctrlUsuari.iniciarSessio("m", "p");
        } catch (UsuariNoExisteix u) {
            throw u;
        } catch (Exception e) {
            fail();
        }
    }

    @Test
    public void iniciaSessio_usuari(){
        try {
            ctrlUsuari.crearUsuari("a", "a");
            ctrlUsuari.iniciarSessio("a","a");
            u = ctrlUsuari.getUsuari("a");
        } catch (Exception e) {
            fail();
        }
        assertEquals(ctrlUsuari.getUsuariActual(),u);
    }

    // ---- tancar sessió
    @Test
    public void tancarSessio(){
        ctrlUsuari.tancarSessio();
        assertNull(ctrlUsuari.getUsuariActual());
    }
}

