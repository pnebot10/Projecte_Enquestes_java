import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.*;
import domini.*;


/**
 * No esta implementat el test
 * Falta fer-ho be
 */


public class TestUsuari {

    Usuari usuari;
    private RespostaText respostaText;
    private RespostaOrdenada respostaOrdenada;
    private RespostaNumeric respostaNumeric;
    private RespostaNoOrdenadaUnica respostaNoOrdenadaUnica;
    private RespostaNoOrdenadaMultiple respostaNoOrdenadaMultiple;
    private Plantilla plantilla;
    private Rol rCreador, rResponent;


    @Before
    public void setUp() {
        //usuari = new Usuari();
        respostaNoOrdenadaUnica = mock(RespostaNoOrdenadaUnica.class);
        respostaText = mock(RespostaText.class);
        respostaOrdenada = mock(RespostaOrdenada.class);
        respostaNumeric = mock(RespostaNumeric.class);
        respostaNoOrdenadaMultiple = mock(RespostaNoOrdenadaMultiple.class);
        plantilla = mock(Plantilla.class);
        rCreador = mock(Rol.class);
        rResponent = mock(Rol.class);


    }

    @Test
    public void testCreacioUsuariPerDefecte() {
        assertNotNull("L'usuari no s'ha creat correctament", usuari);
        assertEquals("La llista de respostes hauria d'estar buida", 0, usuari.getRespostes().size());
        assertEquals("La llista de rols hauria d'estar buida", 0, usuari.getRols().size());
        assertEquals("La llista de plantilles hauria d'estar buida", 0, usuari.getplantillesusades().size());
    }

    public void testCreacioUsuariAmbParametres() {
        usuari = new Usuari("Pepa", "contra123");
        assertEquals("Pepa", usuari.getUsername());
        assertEquals("contra123", usuari.getPassword());
        assertTrue("Les llistes haurien d'estar buides inicialment",usuari.getRespostes().isEmpty() && usuari.getRols().isEmpty() && usuari.getplantillesusades().isEmpty());
    }

    public void testSetters() {
        usuari = new Usuari();
        usuari.setUsername("Paco");
        usuari.setPassword("1234");

        assertEquals("Paco", usuari.getUsername());
        assertEquals("1234", usuari.getPassword());
    }

    //respostes
    @Test
    public void testGetRespostesInicialmentBuida() {
        usuari = new Usuari();
        assertTrue("Inicialment la llista ha d'estar buida", usuari.getRespostes().isEmpty());
    }

    @Test
    public void testAssociarResposta() {
        usuari = new Usuari();
        usuari.associarRespostes(respostaNoOrdenadaMultiple);
        usuari.associarRespostes(respostaNumeric);
        usuari.associarRespostes(respostaOrdenada);
        usuari.associarRespostes(respostaNoOrdenadaUnica);
        usuari.associarRespostes(respostaText);

        ArrayList<Resposta<?>> respostes = usuari.getRespostes();

        assertEquals("S'hauria d'afegir 5 respostes (una de cada tipus)", 5, respostes.size());
        assertTrue("La llista ha de contenir les respostes afegides", respostes.contains(respostaNoOrdenadaMultiple));
        assertTrue("La llista ha de contenir les respostes afegides", respostes.contains(respostaNumeric));
        assertTrue("La llista ha de contenir les respostes afegides", respostes.contains(respostaText));
        assertTrue("La llista ha de contenir les respostes afegides", respostes.contains(respostaOrdenada));
        assertTrue("La llista ha de contenir les respostes afegides", respostes.contains(respostaNoOrdenadaUnica));
    }

    @Test
    public void testDesassociarResposta() {
        usuari = new Usuari();
        usuari.associarRespostes(respostaNoOrdenadaMultiple);
        usuari.associarRespostes(respostaNumeric);
        usuari.associarRespostes(respostaOrdenada);
        usuari.associarRespostes(respostaNoOrdenadaUnica);
        usuari.associarRespostes(respostaText);

        usuari.desassociarResposta(respostaNoOrdenadaMultiple);
        usuari.desassociarResposta(respostaNumeric);
        usuari.desassociarResposta(respostaOrdenada);
        usuari.desassociarResposta(respostaNoOrdenadaUnica);
        usuari.desassociarResposta(respostaText);

        assertTrue("Després de desassociar, la llista ha d'estar buida", usuari.getRespostes().isEmpty());
    }

    @Test
    public void testGetRespostesDespresDAfegir() {
        usuari = new Usuari();

        usuari.associarRespostes(respostaText);
        usuari.associarRespostes(respostaNumeric);
        usuari.associarRespostes(respostaNoOrdenadaMultiple);
        usuari.associarRespostes(respostaNoOrdenadaUnica);
        usuari.associarRespostes(respostaOrdenada);

        ArrayList<Resposta<?>> respostes = usuari.getRespostes();

        assertNotNull("El getter no hauria de retornar null", respostes);
        assertEquals("Hauria d'haver-hi tres respostes", 5, respostes.size());
        assertTrue("La llista ha de contenir les respostes", respostes.contains(respostaOrdenada));
        assertTrue("La llista ha de contenir les respostes", respostes.contains(respostaText));
        assertTrue("La llista ha de contenir les respostes", respostes.contains(respostaNumeric));
        assertTrue("La llista ha de contenir les respostes", respostes.contains(respostaNoOrdenadaMultiple));
        assertTrue("La llista ha de contenir les respostes", respostes.contains(respostaNoOrdenadaUnica));
    }


    //plantille
    @Test
    public void testGetPlantillesInicialmentBuida() {
        usuari = new Usuari();
        assertTrue("Inicialment no ha d'haver-hi plantilles", usuari.getplantillesusades().isEmpty());
    }

    @Test
    public void testAssociarPlantilla() {
        usuari = new Usuari();
        usuari.associarplantillesusades(plantilla);

        ArrayList<Plantilla> plantilles = usuari.getplantillesusades();
        assertEquals(1, plantilles.size());
        assertTrue(plantilles.contains(plantilla));
    }

    @Test
    public void testGetPlantillesDespresDAfegir() {
        usuari = new Usuari();
        usuari.associarplantillesusades(plantilla);

        ArrayList<Plantilla> plantilles = usuari.getplantillesusades();

        assertNotNull("El getter no hauria de retornar null", plantilles);
        assertEquals("Hauria d'haver-hi exactament una plantilla", 1, plantilles.size());
        assertTrue("La llista hauria de contenir la plantilla afegida", plantilles.contains(plantilla));
    }


    // --- TESTS DE ROLS ---

    @Test
    public void testGetRolsInicialmentBuit() {
        usuari = new Usuari();
        assertTrue("Inicialment no ha d'haver-hi rols", usuari.getRols().isEmpty());
    }

    @Test
    public void testAfegirRoliGetRol() {
        usuari = new Usuari();
        usuari.afegirRol(rCreador);
        usuari.afegirRol(rResponent);

        ArrayList<Rol> rols = usuari.getRols();
        assertEquals(2, rols.size());
        assertTrue(rols.contains(rCreador));
        assertTrue(rols.contains(rResponent));
    }

    @Test
    public void testDesassociarRol() {
        usuari = new Usuari();
        usuari.afegirRol(rCreador);
        usuari.desassociarRol(rCreador);

        assertTrue("Després de desassociar, no hi ha d'haver rols", usuari.getRols().isEmpty());
    }
}


    }





















    /*

    @Test
    public void constructorIGetters() {
        Usuari u = new Usuari("u1", "Oriol");
        assertEquals("u1", u.getUsername());
        assertEquals("Oriol", u.getPassword());
    }

    @Test
    public void setterIToString() {
        Usuari u = new Usuari("u2", "Anna");
        u.setUsername("Anna Maria");
        assertEquals("Anna Maria", u.getUsername());
        assertNotNull(u.toString());
    }

    @Test
    public void manipulacioRespostesSimple() {
        Usuari u = new Usuari("u5", "Test");
        // Si la classe Usuari exposa llista de respostes i mètodes add/remove:
        int inicial = u.getRespostes().size();
        // crear una resposta d'exemple segons la teva implementació
        // RespostaNumerica r = new RespostaNumerica(5);
        // u.addResposta(r);
        // assertTrue(u.getRespostes().contains(r));
        // u.removeResposta(r);
        // assertEquals(inicial, u.getRespostes().size());

        // Si no tens classe Resposta disponible, comprovar només la lògica de la col·lecció:
        assertTrue(inicial >= 0);
    }
    */
     */
}