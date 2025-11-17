package controladors;

import Excepcions.*;
import dto.EnquestaDTO;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import java.util.ArrayList;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.*;
import domini.*;
import persistencia.*;

public class TestCtrlDomini {

    private Usuari u;
    private static CtrlPersistencia ctrlPersistencia;
    private static CtrlDomini ctrlDomini;
    private Enquesta e;
    private EnquestaDTO edto;

    @Before
    public void setUp() {
        ctrlDomini = CtrlDomini.getInstance();
        ctrlPersistencia = CtrlPersistencia.getInstance();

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
        ctrlDomini.crearUsuari("anna", "anna");
        assertTrue(ctrlPersistencia.existeixUsuari("anna"));
        u = ctrlPersistencia.getUsuari("anna", "anna");
        assertEquals("anna", u.getUsername());
        assertEquals("anna", u.getPassword());
        u = ctrlPersistencia.getUsuari("anna");
        assertEquals("anna", u.getUsername());
        assertEquals("anna", u.getPassword());
    }

    @Test(expected = IllegalArgumentException.class)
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
        ctrlDomini.iniciarSessio("anna", "anna");
        u = ctrlPersistencia.getUsuari("anna", "anna");
        assertEquals(ctrlDomini.getUsuariActual(), u);
    }

    @Test
    public void comprovar_usuari_actual() {
        ctrlDomini.iniciarSessio("anna", "anna");
        u = ctrlPersistencia.getUsuari("anna", "anna");
        Usuari u2 = ctrlDomini.getUsuariActual();
        assertEquals(u, u2);
    }

    @Test
    public void comprovar_username_usuari_actual() {
        ctrlDomini.iniciarSessio("anna", "anna");
        u = ctrlPersistencia.getUsuari("anna", "anna");
        String s1 = ctrlDomini.getNomusuariActual();
        assertEquals(s1, u.getUsername());
    }


    @Test
    public void comprova_enquesta_actual() {
        ctrlDomini.iniciarSessio("anna", "anna");
        ctrlDomini.crearEnquestaBuida("hola", "hola");
        e = ctrlPersistencia.getEnquesta(0);
        Enquesta e2 = ctrlDomini.getEnquestaActual();
        assertEquals(e, e2);
    }

    @Test(expected = NullPointerException.class)
    public void assignar_rols_null() {
        ctrlDomini.assignarRol(null, null, null);
    }

    @Test(expected = UsuariNoExisteix.class)
    public void assignar_rols_us_no_exists() {
        ctrlDomini.iniciarSessio("anna", "anna");
        ctrlDomini.crearEnquestaBuida("hola", "hola");
        e = ctrlPersistencia.getEnquesta(0);
        ctrlDomini.assignarRol("pepito", tipusRol.RESPONENT, new EnquestaDTO(e.getId(), e.getNom(), e.getDesc(), e.getCreador()));
    }
    @Test
    public void assignar_rols_correct() {
        ctrlDomini.crearUsuari("arnau", "arnau");
        ctrlDomini.iniciarSessio("anna", "anna");
        ctrlDomini.crearEnquestaBuida("adeu", "hola");
        Enquesta e2 = ctrlPersistencia.getEnquesta(1);
        ctrlDomini.assignarRol("arnau", tipusRol.RESPONENT, new EnquestaDTO(e2.getId(), e2.getNom(), e2.getDesc(), e2.getCreador()));
    }
    @Test (expected = RolJaAssociat.class)
    public void assignar_rol_rol_ja_exists() {
        ctrlDomini.crearUsuari("arnau", "arnau");
        ctrlDomini.iniciarSessio("anna", "anna");
        ctrlDomini.crearEnquestaBuida("aaaaaa", "hola");
        Enquesta e3 = ctrlPersistencia.getEnquesta(2);
        ctrlDomini.assignarRol("arnau", tipusRol.RESPONENT, new EnquestaDTO(e3.getId(), e3.getNom(), e3.getDesc(), e3.getCreador()));

    }

}
