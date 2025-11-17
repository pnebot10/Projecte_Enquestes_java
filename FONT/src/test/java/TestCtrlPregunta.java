import Excepcions.PreguntaNoExisteix;
import controladors.CtrlPregunta;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import domini.*;
import persistencia.CtrlPersistencia;

import java.util.*;

public class TestCtrlPregunta {

    private CtrlPregunta ctrlPregunta;
    private PreguntaNumeric pn;
    private PreguntaText pt;
    private PreguntaOrdenada po;
    private PreguntaNoOrdenadaMultiple pnom;
    private PreguntaNoOrdenadaUnica pnou;
    private CtrlPersistencia ctrlPersistencia;

    @Before
    public void setUp() {
        ctrlPersistencia = mock(CtrlPersistencia.class);
        ctrlPregunta = new CtrlPregunta(ctrlPersistencia);
        pn = mock(PreguntaNumeric.class);
        pt = mock(PreguntaText.class);
        po = mock(PreguntaOrdenada.class);
        pnom = mock(PreguntaNoOrdenadaMultiple.class);
        pnou = mock(PreguntaNoOrdenadaUnica.class);
    }

    @Test
    public void testGetInstance() {
        CtrlPregunta ctrl1 = CtrlPregunta.getInstance();
        CtrlPregunta ctrl2 = CtrlPregunta.getInstance();
        assertEquals(ctrl1, ctrl2);
        assertNotNull(ctrl1);
    }

    @Test (expected = PreguntaNoExisteix.class)
    public void testGetPregunta() {
        when(ctrlPersistencia.getPregunta(1, 1)).thenReturn(pn);
        when(ctrlPersistencia.getPregunta(2, 1)).thenReturn(pt);
        when(ctrlPersistencia.getPregunta(3, 1)).thenReturn(po);
        when(ctrlPersistencia.getPregunta(4, 1)).thenReturn(pnom);
        when(ctrlPersistencia.getPregunta(5, 1)).thenReturn(pnou);
        when(ctrlPersistencia.getPregunta(6, 1)).thenThrow(PreguntaNoExisteix.class);

        Pregunta p = ctrlPregunta.getPregunta(1, 1);
        assertEquals(pn, p);
        p = ctrlPregunta.getPregunta(2, 1);
        assertEquals(pt, p);
        p = ctrlPregunta.getPregunta(3, 1);
        assertEquals(po, p);
        p = ctrlPregunta.getPregunta(4, 1);
        assertEquals(pnom, p);
        p = ctrlPregunta.getPregunta(5, 1);
        assertEquals(pnou, p);
        p = ctrlPregunta.getPregunta(6, 1);
        assertNull(p);
    }

    @Test
    public void testExisteixPregunta() {
        when(ctrlPersistencia.existeixPregunta(1, 1)).thenReturn(true);
        when(ctrlPersistencia.existeixPregunta(2, 1)).thenReturn(true);
        when(ctrlPersistencia.existeixPregunta(3, 1)).thenReturn(true);
        when(ctrlPersistencia.existeixPregunta(4, 1)).thenReturn(true);
        when(ctrlPersistencia.existeixPregunta(5, 1)).thenReturn(true);
        when(ctrlPersistencia.existeixPregunta(1, 2)).thenReturn(false);


        assertTrue(ctrlPregunta.existeixPregunta(1, 1));
        assertTrue(ctrlPregunta.existeixPregunta(2, 1));
        assertTrue(ctrlPregunta.existeixPregunta(3, 1));
        assertTrue(ctrlPregunta.existeixPregunta(4, 1));
        assertTrue(ctrlPregunta.existeixPregunta(5, 1));
        assertFalse(ctrlPregunta.existeixPregunta(1, 2));
    }

    @Test
    public void testEsborrarPregunta() {
        Enquesta enq = mock(Enquesta.class);
        Pregunta p = mock(Pregunta.class);
        when(p.getIdPregunta()).thenReturn(1);
        when(enq.getId()).thenReturn(1);
        ctrlPregunta.esborrarPregunta(p, enq);
        verify(ctrlPersistencia, times(1)).esborrarPregunta(1, 1);
        verify(enq, times(1)).eliminarPregunta(p);
        verify(p, times(1)).esborrarPregunta();

    }

    @Test
    public void testCreaPreguntaNoOrdenadaMultiple() {
        ArrayList<String> opcions = new ArrayList<>(Arrays.asList("opcio1", "opcio2", "opcio3"));
        PreguntaNoOrdenadaMultiple p = new PreguntaNoOrdenadaMultiple("Enquesta1", false, opcions);
        assertEquals("Enquesta1", p.getQuestion());
        assertEquals(opcions, p.getOpcions());
        assertFalse(p.getObligatori());
    }

    @Test
    public void testCreaPreguntaNoOrdenadaUnica() {
        ArrayList<String> opcions = new ArrayList<>(Arrays.asList("opcio1", "opcio2", "opcio3"));
        PreguntaNoOrdenadaUnica p = new PreguntaNoOrdenadaUnica("Enquesta1", false, opcions);
        assertEquals("Enquesta1", p.getQuestion());
        assertEquals(opcions, p.getOpcions());
        assertFalse(p.getObligatori());
    }

    @Test
    public void testCreaPreguntaOrdenada() {
        ArrayList<String> opcions = new ArrayList<>(Arrays.asList("opcio1", "opcio2", "opcio3"));
        PreguntaOrdenada p = new PreguntaOrdenada("Enquesta1", false, opcions);
        assertEquals("Enquesta1", p.getQuestion());
        assertEquals(opcions, p.getOpcions());
        assertFalse(p.getObligatori());
    }

    @Test
    public void testCreaPreguntaText() {
        PreguntaText p = new PreguntaText("Enquesta1", false);
        assertEquals("Enquesta1", p.getQuestion());
        assertFalse(p.getObligatori());
    }

    @Test
    public void testCreaPreguntaNumeric() {
        PreguntaNumeric p = new PreguntaNumeric("Enquesta1", false);
        assertEquals("Enquesta1", p.getQuestion());
        assertFalse(p.getObligatori());
    }

}