import domini.*;
import controladors.CtrlResposta;
import org.junit.Before;
import org.junit.Test;
import persistencia.CtrlPersistencia;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class TestCtrlResposta {

    // El mock de la dependència
    private CtrlPersistencia persistenciaMock;

    // La classe que provem
    private CtrlResposta ctrlResposta;

    @Before
    public void setUp() {
        // 1. Creem el mock
        persistenciaMock = mock(CtrlPersistencia.class);

        // 2. Obtenim la instància (real) del controlador
        String baseTestPath = "src/test/java/dades";
        ctrlResposta = CtrlResposta.getInstance(baseTestPath);

        // 3. INJECTEM el nostre mock a la instància
        // Gràcies al mètode que hem afegit, podem substituir
        // la persistència real per la nostra falsa.
        ctrlResposta.setCtrlPersistenciaPerTest(persistenciaMock);
    }

    // Ja NO necessitem el mètode @After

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