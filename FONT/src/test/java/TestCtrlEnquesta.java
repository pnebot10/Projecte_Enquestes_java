
import Excepcions.*;
import controladors.CtrlDomini;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import domini.*;
import persistencia.*;

public class TestCtrlEnquesta {
    private Enquesta e;
    private static CtrlPersistencia ctrlPersistencia;
    private static CtrlDomini ctrlDomini;

    @Before
    public void setUp() {
        ctrlDomini = CtrlDomini.getInstance();
        ctrlPersistencia = CtrlPersistencia.getInstance();
    }

    // ------ crear enquesta

    @Test (expected = IllegalArgumentException.class)
    public void crear_enquestaTITOLnull(){
        ctrlDomini.crearUsuari("usuari", "pwd");
        ctrlDomini.iniciarSessio("usuari","pwd");
        ctrlDomini.crearEnquestaBuida(null,"desc");
    }

    @Test
    public void crear_enquesta(){
        ctrlDomini.crearEnquestaBuida("desc","pwd");
        int idE = ctrlDomini.getEnquestaActual().getId();
        e = ctrlPersistencia.getEnquesta(idE);
        assertEquals(e,ctrlDomini.getEnquestaActual());
        for(Rol r : e.getRols()){
            assertEquals(tipusRol.CREADOR, r.gettRol());
        }
    }

    // ---- esborrar enquesta
    @Test
    public void esborrar_enquesta(){
        ctrlDomini.crearUsuari("usuari2", "pwd2");
        ctrlDomini.iniciarSessio("usuari2","pwd2");
        ctrlDomini.crearEnquestaBuida("desc1","pwd1");
        int idE = ctrlDomini.getEnquestaActual().getId();
        ctrlDomini.esborrarEnquesta(idE+"."+"desc1");
        assertFalse(ctrlPersistencia.existeixEnquesta(idE));
    }

    @Test (expected = EnquestaNoExisteix.class)
    public void esborrar_enquesta_inexistent(){
        ctrlDomini.crearUsuari("usuari2", "pwd2");
        ctrlDomini.iniciarSessio("usuari2","pwd2");
        ctrlDomini.esborrarEnquesta("9999.enquesta_inexistent");
    }

}

