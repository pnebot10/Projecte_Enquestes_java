package test;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.*;

import domini.*;

public class TestRol {

    private Rol rol;
    private Usuari u;
    private Enquesta e;

    @Before
    public void setup() {
        u = mock(Usuari.class);
        e = mock(Enquesta.class);
    }

    @Test
    public void crecioRol() {
        //comprovar 3 creadores
        rol = new Rol();
        assertNotNull(rol);

        rol = new Rol(tipusRol.RESPONENT);
        assertEquals(tipusRol.RESPONENT, rol.gettRol());

        rol = new Rol(tipusRol.CREADOR, u, e);
        assertEquals(tipusRol.CREADOR, rol.gettRol());
        assertEquals(u, rol.getUsuari());
        assertEquals(e, rol.getEnquesta());
    }

}
