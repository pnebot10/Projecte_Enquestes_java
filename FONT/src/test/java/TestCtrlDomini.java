import Excepcions.*;
import dto.EnquestaDTO;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import domini.*;
import persistencia.*;
import controladors.*;

import java.util.Map;

public class TestCtrlDomini {

    private Usuari u;
    private static CtrlPersistencia ctrlPersistencia;
    private static CtrlDomini ctrlDomini;
    private Enquesta e;
    private EnquestaDTO edto;

    @BeforeClass
    public static void setUp() {
        ctrlDomini = CtrlDomini.getInstance();
        ctrlPersistencia = CtrlPersistencia.getInstance();
        ctrlDomini.crearUsuari("anna", "anna");
        ctrlDomini.iniciarSessio("anna", "anna");
        ctrlDomini.crearEnquestaBuida("hola", "hola");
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
        ctrlDomini.crearUsuari("crearUsuariCorrectament", "crearUsuariCorrectament");
        assertTrue(ctrlPersistencia.existeixUsuari("crearUsuariCorrectament"));
        u = ctrlPersistencia.getUsuari("crearUsuariCorrectament", "crearUsuariCorrectament");
        assertEquals("crearUsuariCorrectament", u.getUsername());
        assertEquals("crearUsuariCorrectament", u.getPassword());
        u = ctrlPersistencia.getUsuari("crearUsuariCorrectament");
        assertEquals("crearUsuariCorrectament", u.getUsername());
        assertEquals("crearUsuariCorrectament", u.getPassword());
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
        u = ctrlPersistencia.getUsuari("anna", "anna");
        assertEquals(ctrlDomini.getUsuariActual(), u);
    }

    @Test
    public void comprova_enquesta_actual() {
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
        e = ctrlPersistencia.getEnquesta(0);
        ctrlDomini.assignarRol("pepito", tipusRol.RESPONENT, new EnquestaDTO(e.getId(), e.getNom(), e.getDesc(), e.getCreador()));
    }
    @Test
    public void assignar_rols_correct() {
        ctrlDomini.crearUsuari("assignar_rols_correct", "assignar_rols_correct");
        e = ctrlPersistencia.getEnquesta(0);

        ctrlDomini.assignarRol("assignar_rols_correct", tipusRol.RESPONENT, new EnquestaDTO(e.getId(), e.getNom(), e.getDesc(), e.getCreador()));

        Enquesta e2 = ctrlDomini.getEnquestaActual();
        assertEquals(e, e2);


    }
    @Test (expected = RolJaAssociat.class)
    public void assignar_rol_rol_ja_exists() {

        e = ctrlPersistencia.getEnquesta(0);
        ctrlDomini.assignarRol("anna", tipusRol.RESPONENT, new EnquestaDTO(e.getId(), e.getNom(), e.getDesc(), e.getCreador()));
        Enquesta e2 = ctrlDomini.getEnquestaActual();
        assertEquals(e, e2);


    }

    @Test (expected = EnquestaNoExisteix.class)
    public void dessasignar_rols_enquesta_no_exists() {
        ctrlDomini.iniciarSessio("anna", "anna");
        ctrlDomini.desassignarRol("anna", tipusRol.RESPONENT, new EnquestaDTO(999, "nom", "desc", "creador"));
    }

    @Test (expected = UsuariNoExisteix.class)
    public void dessasignar_rols_UsuariNoExisteix() {
        e = ctrlPersistencia.getEnquesta(0);
        ctrlDomini.desassignarRol("dessasignar_rols_UsuariNoExisteix", tipusRol.RESPONENT, new EnquestaDTO(e.getId(), e.getNom(), e.getDesc(), e.getCreador()));
    }

    @Test (expected = UsuariNoTePermis.class)
    public void dessasignar_rols_UsuariNoTePermis() {
        e = ctrlPersistencia.getEnquesta(0);
        ctrlDomini.desassignarRol("anna", tipusRol.RESPONENT, new EnquestaDTO(0, e.getNom(), e.getDesc(), e.getCreador()));
    }
}
