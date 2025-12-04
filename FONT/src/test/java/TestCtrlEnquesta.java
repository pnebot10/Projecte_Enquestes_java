
import Excepcions.*;
import controladors.*;
import org.junit.Before;
import org.junit.Test;
import static org.mockito.Mockito.*;

import static org.junit.Assert.*;
import domini.*;
import persistencia.*;

public class TestCtrlEnquesta {
    private Enquesta e;
    private Usuari u;
    private static CtrlPersistencia ctrlPersistencia;
    private static CtrlEnquesta ctrlEnquesta;

    @Before
    public void setUp() {
        ctrlEnquesta = CtrlEnquesta.getInstance();
        ctrlPersistencia = CtrlPersistencia.getInstance("src/test/java/dades");
        u = mock(Usuari.class);
    }

    // ------ crear enquesta

    @Test (expected = IllegalArgumentException.class)
    public void crear_enquestaTITOLnull(){
        ctrlEnquesta.crearEnquesta(null,"desc",u);
    }

    @Test
    public void crear_enquesta(){
        e = ctrlEnquesta.crearEnquesta("desc","pwd", u);
        for(Rol r : e.getRols()){
            assertEquals(tipusRol.CREADOR, r.gettRol());
        }
        assertTrue(ctrlPersistencia.existeixEnquesta(e.getId()));
    }

    // ---- esborrar enquesta
    @Test
    public void esborrar_enquesta(){
        Enquesta e = ctrlEnquesta.crearEnquesta("desc1","pwd1",u);
        int idE = e.getId();
        ctrlEnquesta.esborrarEnquesta(idE);
        assertFalse(ctrlPersistencia.existeixEnquesta(idE));
    }

    @Test (expected = EnquestaNoExisteix.class)
    public void esborrar_enquesta_inexistent(){
        ctrlEnquesta.esborrarEnquesta(9999);
    }

}

