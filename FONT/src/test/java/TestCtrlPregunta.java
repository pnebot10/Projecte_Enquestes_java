import Excepcions.PreguntaNoExisteix;
import com.google.gson.Gson;
import controladors.CtrlPregunta;
import dto.PreguntaDTO;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import domini.*;
import persistencia.CtrlPersistencia;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.*;

public class TestCtrlPregunta {

    private CtrlPregunta ctrlPregunta;
    private PreguntaNumeric pn;
    private PreguntaText pt;
    private PreguntaOrdenada po;
    private PreguntaNoOrdenadaMultiple pnom;
    private PreguntaNoOrdenadaUnica pnou;
    private CtrlPersistencia ctrlPersistencia;
    private static String baseTestPath = "src/test/java/dades";

    private static boolean borrarCarpeta(Path carpeta) {
        File fitxer = carpeta.toFile();
        if (!fitxer.exists()) return false;

        if (fitxer.isDirectory()) {
            File[] fitxers = fitxer.listFiles();
            if (fitxers == null) return false;
            for (File f : fitxers) {
                borrarCarpeta(f.toPath());
            }
        }
       return fitxer.delete();
    }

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

    @AfterClass
    public static void deleteAfter() {
        borrarCarpeta(Paths.get(baseTestPath));
    }

    @Test
    public void testGetInstance() {
        CtrlPregunta ctrl1 = CtrlPregunta.getInstance(baseTestPath);
        CtrlPregunta ctrl2 = CtrlPregunta.getInstance(baseTestPath);
        assertEquals(ctrl1, ctrl2);
        assertNotNull(ctrl1);
    }

    @Test (expected = PreguntaNoExisteix.class)
    public void testGetPregunta() {
        try {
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
        } catch (PreguntaNoExisteix e) {
            throw e;
        }
        catch (Exception e) {
            fail();
        }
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
        try {
            // "Creem" una pregunta
            int idEnquesta = 1;
            int idPregunta = 1;
            Path carpetaPregunta = Paths.get(baseTestPath, "enquesta", String.valueOf(idEnquesta), String.valueOf(idPregunta));
            Files.createDirectories(carpetaPregunta);
            Path fitxer = carpetaPregunta.resolve("info.json");
            Files.writeString(fitxer, "a", StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            Enquesta enq = new Enquesta(1, "nom", "desc");
            PreguntaText pt = new PreguntaText(1, "Pregunta de text", true);
            enq.afegirPregunta(pt);
            ctrlPregunta.esborrarPregunta(enq,idPregunta);
            verify(ctrlPersistencia, times(1)).esborrarPregunta(1, 1);
            assertTrue(borrarCarpeta(carpetaPregunta));
        } catch (Exception e) {
            fail();
        }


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