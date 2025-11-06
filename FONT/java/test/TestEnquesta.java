package test;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.*;

import domini.*;

public class TestEnquesta {
    private Enquesta enquesta;

    private Usuari u1;
    private Usuari u2;

    private PreguntaNoOrdenadaMultiple pr1;
    private PreguntaNumeric pr2;
    private PreguntaOrdenada pr3;
    private PreguntaText pr4;
    private PreguntaText pr5;


    @Before
    public void setup() {
        u1 = mock(Usuari.class);
        u2 = mock(Usuari.class);
    }

    @Test
    public void creacioEnquesta() {
        enquesta = new Enquesta();
        assertNotNull(enquesta);

        /*
        assertEquals(0, enquesta.getPreguntes().size());
        assertEquals(0, enquesta.getRespostes().size());
        */

    }

}
