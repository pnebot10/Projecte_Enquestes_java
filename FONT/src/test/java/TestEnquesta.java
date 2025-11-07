import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.*;
import domini.*;

public class TestEnquesta {
    private Enquesta enquesta;

    private Usuari usuariCreador, usuariResponent;

    private Rol rolCreador, rolResponent;

    private PreguntaNoOrdenadaMultiple prNOm;
    private PreguntaNoOrdenadaUnica prNOu;
    private PreguntaNumeric prN;
    private PreguntaOrdenada prO;
    private PreguntaText prT;


    @Before
    public void setup() {
        //resetIdMax(); no se si es necessari
        usuariCreador = mock(Usuari.class);
        usuariResponent = mock(Usuari.class);
        rolCreador = mock(Rol.class);
        rolResponent = mock(Rol.class);

        when(rolCreador.gettRol()).thenReturn(tipusRol.CREADOR);
        when(rolCreador.getUsuari()).thenReturn(usuariCreador);
        when(rolResponent.gettRol()).thenReturn(tipusRol.RESPONENT);
        when(rolResponent.getUsuari()).thenReturn(usuariResponent);

        prNOm = mock(PreguntaNoOrdenadaMultiple.class);
        prNOu = mock(PreguntaNoOrdenadaUnica.class);
        prN = mock(PreguntaNumeric.class);
        prO = mock(PreguntaOrdenada.class);
        prT = mock(PreguntaText.class);
    }

    @Test
    public void creacioEnquesta() {
        enquesta = new Enquesta();
        assertNotNull(enquesta);

        assertEquals(0, enquesta.getPreguntes().size());
        //assertEquals(0, enquesta.getRespostes().size());
    }

    @Test
    public void afegirPregunta() {
        enquesta = new Enquesta();
        enquesta.afegirPregunta(prNOm);
        enquesta.afegirPregunta(prNOu);
        enquesta.afegirPregunta(prN);
        enquesta.afegirPregunta(prO);
        enquesta.afegirPregunta(prT);
        //enquesta.afegirPregunta(prT); // Afegim una pregunta duplicada per veure si es comptabilitza

        assertEquals(5, enquesta.getPreguntes().size());
        assertTrue(enquesta.getPreguntes().contains(prNOm));
        assertTrue(enquesta.getPreguntes().contains(prNOu));
        assertTrue(enquesta.getPreguntes().contains(prN));
        assertTrue(enquesta.getPreguntes().contains(prO));
        assertTrue(enquesta.getPreguntes().contains(prT));
    }

    @Test
    public void eliminarPregunta() {
        enquesta = new Enquesta();
        enquesta.afegirPregunta(prNOm);
        enquesta.afegirPregunta(prNOu);
        enquesta.afegirPregunta(prN);
        assertEquals(3, enquesta.getPreguntes().size());

        enquesta.eliminarPregunta(prNOm);
        assertFalse(enquesta.getPreguntes().contains(prNOm));
        assertTrue(enquesta.getPreguntes().contains(prNOu));
        assertTrue(enquesta.getPreguntes().contains(prN));
        assertEquals(2, enquesta.getPreguntes().size());

        enquesta.eliminarPreguntes();
        assertEquals(0, enquesta.getPreguntes().size());
        assertFalse(enquesta.getPreguntes().contains(prNOm));
        assertFalse(enquesta.getPreguntes().contains(prNOu));
        assertFalse(enquesta.getPreguntes().contains(prN));
        //ACABAR DE FER AIXO QUAN FEM EXCEPCIONS
        /*
        try {
            enquesta.eliminarPregunta(prNOm);
            enquesta.eliminarPregunta(null); // Prova d'eliminar una pregunta null
        }catch(Exception e) { }
        */

    }

    @Test
    public void afegirRol() {
        enquesta = new Enquesta();
        assertTrue(enquesta.getRols().isEmpty());
        enquesta.addRol(rolCreador);
        enquesta.addRol(rolResponent);

        assertEquals(2, enquesta.getRols().size());
        assertTrue(enquesta.getRols().contains(rolCreador));
        assertTrue(enquesta.getRols().contains(rolResponent));
    }

    @Test
    public void eliminarRol() {
        enquesta = new Enquesta();
        enquesta.addRol(rolCreador);
        enquesta.addRol(rolResponent);
        assertEquals(2, enquesta.getRols().size());

        //ENTENC QUE SI DESASOCIES EL ROL DE CREADOR S'HAURIA DE BORRAR L'ENQUESTA??
        enquesta.desassociarRol(rolResponent);
        assertEquals(1, enquesta.getRols().size());
        assertFalse(enquesta.getRols().contains(rolResponent));
        assertTrue(enquesta.getRols().contains(rolCreador));
    }

}
