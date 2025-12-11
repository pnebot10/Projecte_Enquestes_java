import domini.*;
import controladors.CtrlResposta;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.Test;
import persistencia.CtrlPersistencia;

import java.io.File;
import java.lang.reflect.Field;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class TestCtrlResposta {

    // El mock de la dependència
    private CtrlPersistencia persistenciaMock;

    // La classe que provem
    private CtrlResposta ctrlResposta;

    private static String baseTestPath = "src/test/java/dades";


    @Before
    public void setUp() {


        persistenciaMock = mock(CtrlPersistencia.class);

        // Accedim al camp privat static "singletonObject" de la classe CtrlPersistencia i li assignem el mock de persistencia
        Field campSingleton;
        try {
            campSingleton = CtrlPersistencia.class.getDeclaredField("singletonObject");
            campSingleton.setAccessible(true);
            campSingleton.set(null, persistenciaMock);
        } catch (Exception e) {
            fail(e.getMessage());
        }

        ctrlResposta = CtrlResposta.getInstance(baseTestPath);

    }


    @Test
    public void testEsborrarResposta() {
        try {
            ctrlResposta.esborrarResposta("user", 1, 1);
            verify(persistenciaMock, times(1)).eliminarResposta("user", 1, 1);
        } catch (Exception e) {
            fail();
        }
    }

    @Test
    public void testExisteixResposta() {
        when(persistenciaMock.existeixResposta("user", 1, 1)).thenReturn(true);
        boolean resultat = ctrlResposta.existeixResposta("user", 1, 1);
        assertTrue(resultat);
    }

    @Test
    public void testNoExisteixResposta() {
        when(persistenciaMock.existeixResposta("user", 1, 1)).thenReturn(true);
        boolean resultat = ctrlResposta.existeixResposta("user", 1, 1);
        assertTrue(resultat);
    }

    @Test
    public void testGetResposta() {
        try {
            RespostaText respostaTextFalsa = mock(RespostaText.class);
            doReturn(respostaTextFalsa).when(persistenciaMock).getResposta("userGet", 3, 30);

            RespostaText respostaTextObtinguda = (RespostaText) ctrlResposta.getResposta("userGet", 3, 30);
            assertSame(respostaTextFalsa, respostaTextObtinguda);

            RespostaNumeric respostaNumericFalsa = mock(RespostaNumeric.class);
            doReturn(respostaNumericFalsa).when(persistenciaMock).getResposta("userGet", 3, 30);

            RespostaNumeric respostaNumericObtinguda = (RespostaNumeric) ctrlResposta.getResposta("userGet", 3, 30);
            assertSame(respostaNumericFalsa, respostaNumericObtinguda);

            RespostaOrdenada respostaOrdenadaFalsa = mock(RespostaOrdenada.class);
            doReturn(respostaOrdenadaFalsa).when(persistenciaMock).getResposta("userGet", 3, 30);

            RespostaOrdenada respostaOrdenadaObtinguda = (RespostaOrdenada) ctrlResposta.getResposta("userGet", 3, 30);
            assertSame(respostaOrdenadaFalsa, respostaOrdenadaObtinguda);

            RespostaNoOrdenadaMultiple respostaNoOrdenadaMultipleFalsa = mock(RespostaNoOrdenadaMultiple.class);
            doReturn(respostaNoOrdenadaMultipleFalsa).when(persistenciaMock).getResposta("userGet", 3, 30);

            RespostaNoOrdenadaMultiple respostaNoOrdenadaMultipleObtinguda = (RespostaNoOrdenadaMultiple) ctrlResposta.getResposta("userGet", 3, 30);
            assertSame(respostaNoOrdenadaMultipleFalsa, respostaNoOrdenadaMultipleObtinguda);

            RespostaNoOrdenadaUnica respostaNoOrdenadaUnicaFalsa = mock(RespostaNoOrdenadaUnica.class);
            doReturn(respostaNoOrdenadaUnicaFalsa).when(persistenciaMock).getResposta("userGet", 3, 30);

            RespostaNoOrdenadaUnica respostaNoOrdenadaUnicaObtinguda = (RespostaNoOrdenadaUnica) ctrlResposta.getResposta("userGet", 3, 30);
            assertSame(respostaNoOrdenadaUnicaFalsa, respostaNoOrdenadaUnicaObtinguda);
        } catch (Exception e) {
            fail();
        }
    }
}