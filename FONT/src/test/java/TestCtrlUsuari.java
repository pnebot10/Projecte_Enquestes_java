import Excepcions.ContrasenyaIncorrecte;
import Excepcions.UsuariJaExisteix;
import Excepcions.UsuariNoExisteix;
import controladors.CtrlDomini;
import controladors.CtrlUsuari;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import domini.*;
import persistencia.*;

public class TestCtrlUsuari {

    private Usuari u;
    private static CtrlPersistencia ctrlPersistencia;
    private static CtrlDomini ctrlDomini;
    private static CtrlUsuari ctrlUsuari;

    @Before
    public void setUp() {
        ctrlPersistencia = CtrlPersistencia.getInstance("src/test/java/dades");
        ctrlUsuari = CtrlUsuari.getInstance();
        ctrlDomini = CtrlDomini.getInstance();
    }

    // -------- crear usuari

    @Test (expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL1(){
        ctrlUsuari.crearUsuari(null,null);
    }

    @Test (expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL2(){
        ctrlUsuari.crearUsuari(null,"contrasenya");
    }

    @Test (expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL3(){
        ctrlUsuari.crearUsuari("nom_usuari",null);
    }

    @Test (expected = UsuariJaExisteix.class)
    public void crearUsuariJaExistent(){
        ctrlUsuari.crearUsuari("a","a");
        ctrlUsuari.crearUsuari("a","a");
    }

    @Test
    public void crearUsuariCorrectament(){
        ctrlUsuari.crearUsuari("a","a");
        assertTrue(ctrlPersistencia.existeixUsuari("a"));
        u = ctrlPersistencia.getUsuari("a","a");
        assertEquals("a", u.getUsername());
        assertEquals("a", u.getPassword());
        u = ctrlPersistencia.getUsuari("a");
        assertEquals("a", u.getUsername());
        assertEquals("a", u.getPassword());
        //!!!!!!!!! FALTA ESBORRAR LUSUARI
    }

    // ------ iniciar sessio

    @Test (expected = IllegalArgumentException.class)
    public void iniciaSessio_usuariNULL(){
        ctrlUsuari.iniciarSessio(null,null);
    }

    @Test (expected = ContrasenyaIncorrecte.class)
    public void iniciaSessio_usuariPWD(){
        ctrlUsuari.iniciarSessio("a","p");
    }

    @Test (expected = UsuariNoExisteix.class)
    public void iniciaSessio_usuariNOEXISTEIX(){
        ctrlUsuari.iniciarSessio("m","p");
    }

    @Test
    public void iniciaSessio_usuari(){
        ctrlDomini.iniciarSessio("a","a");
        u = ctrlPersistencia.getUsuari("a","a");
        assertEquals(ctrlDomini.getUsuariActual(),u);
    }

    // ---- tancar sessió
    @Test
    public void tancarSessio(){
        ctrlDomini.tancarSessio();
        assertEquals(ctrlDomini.getUsuariActual(),null);
    }
}

