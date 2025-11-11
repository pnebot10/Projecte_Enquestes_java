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

public class FuncionalitatsEnquestaTest {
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
        //s'ha de comprovar algo més??
    }

    // ---- importar enquesta
    @Test
    public void importar_enquesta(){

    }


    // ----- exportar enquesta
    @Test
    public void exportar_enquesta(){

    }

    // ----- modificar enquesta
    @Test
    public void modificar_enquesta(){

    }
}
