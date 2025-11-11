import Excepcions.ContrasenyaIncorrecte;
import Excepcions.UsuariJaExisteix;
import Excepcions.UsuariNoExisteix;
import controladors.CtrlDomini;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import domini.*;
import persistencia.*;

import java.util.ArrayList;
import java.util.List;

public class FuncionalitatsUsuariTest {

    private Usuari u;
    private static CtrlPersistencia ctrlPersistencia;
    private static CtrlDomini ctrlDomini;

    @Before
    public void setUp() {
        ctrlDomini = CtrlDomini.getInstance();
        ctrlPersistencia = CtrlPersistencia.getInstance();
    }

    // -------- crear usuari

    @Test (expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL1(){
        ctrlDomini.crearUsuari(null,null);
    }

    @Test (expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL2(){
        ctrlDomini.crearUsuari(null,"contrasenya");
    }

    @Test (expected = IllegalArgumentException.class)
    public void crear_usuari_valors_NULL3(){
        ctrlDomini.crearUsuari("nom_usuari",null);
    }

    @Test (expected = UsuariJaExisteix.class)
    public void crearUsuariJaExistent(){
        ctrlDomini.crearUsuari("anna","anna");
        ctrlDomini.crearUsuari("anna","anna");
    }

    @Test
    public void crearUsuariCorrectament(){
        ctrlDomini.crearUsuari("anna","anna");
        assertTrue(ctrlPersistencia.existeixUsuari("anna"));
        u = ctrlPersistencia.getUsuari("anna","anna");
        assertEquals("anna", u.getUsername());
        assertEquals("anna", u.getPassword());
        u = ctrlPersistencia.getUsuari("anna");
        assertEquals("anna", u.getUsername());
        assertEquals("anna", u.getPassword());
    }

    // ------ iniciar sessio

    @Test (expected = IllegalArgumentException.class)
    public void iniciaSessio_usuariNULL(){
        ctrlDomini.iniciarSessio(null,null);
    }

    @Test (expected = ContrasenyaIncorrecte.class)
    public void iniciaSessio_usuariPWD(){
        ctrlDomini.iniciarSessio("anna","pwd");
    }

    @Test (expected = UsuariNoExisteix.class)
    public void iniciaSessio_usuariNOEXISTEIX(){
        ctrlDomini.iniciarSessio("marc","pwd");
    }

    @Test
    public void iniciaSessio_usuari(){
        ctrlDomini.iniciarSessio("anna","anna");
        u = ctrlPersistencia.getUsuari("anna","anna");
        assertEquals(ctrlDomini.getUsuariActual(),u);
    }
    // ---- tancar sessió
    @Test
    public void tancarSessio(){
        ctrlDomini.tancarSessio();
        assertEquals(ctrlDomini.getUsuariActual(),null);
    }
}
