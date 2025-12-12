import domini.*;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.*;

import persistencia.PersistenciaEnquesta;

import java.io.File;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestPersistenciaEnquesta {
    private static PersistenciaEnquesta persistenciaEnquesta;
    private static final String baseTestPath = "src/test/java/dades";

    private void crearEnquesta(Integer idEnquesta, String nom, String desc) throws Exception {
        Path base = Paths.get(baseTestPath,"enquesta");
        Path carpetaEnquesta = base.resolve(idEnquesta.toString());
        Files.createDirectories(carpetaEnquesta); //si no existeix la carpeta la creem

        Path fitxerJson = carpetaEnquesta.resolve("info.json");

        String json = "{\"id\":" + idEnquesta + "0,\"nom\":\"" + nom + "\",\"desc\":\"" + desc + "\"}";
        //guardem info fitxer json de l'enquesta
        Files.writeString(fitxerJson, json, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING);
    }

    private static void borrarCarpeta(Path carpeta) {
        File fitxer = carpeta.toFile();
        if (!fitxer.exists()) return;

        if (fitxer.isDirectory()) {
            File[] fitxers = fitxer.listFiles();
            if (fitxers == null) return;
            for (File f : fitxers) {
                borrarCarpeta(f.toPath());
            }
        }
        fitxer.delete();
    }

    @BeforeClass
    public static void setUp() {
        persistenciaEnquesta = PersistenciaEnquesta.getInstance(baseTestPath);
    }

    @AfterClass
    public static void deleteAfter() {
        borrarCarpeta(Paths.get(baseTestPath));
    }

    @Before
    public void delete() {
        //ctrlDomini = CtrlDomini.getInstance(baseTestPath);
        borrarCarpeta(Paths.get(baseTestPath));
    }

    @Test
    public void testGetEnquestaBuida() throws Exception {

    }

    @Test
    public void testSetNom() throws Exception {
        crearEnquesta(1, "Enquesta Test", "Descripcio Test");
        persistenciaEnquesta.setNom(1, "JoCrecQueAraFunciona");
        Path base = Paths.get(baseTestPath,"enquesta", "1", "info.json");
        String contingut = Files.readString(base, StandardCharsets.UTF_8);
        assertTrue(contingut.contains("JoCrecQueAraFunciona"));
        assertFalse(contingut.contains("Enquesta Test"));
    }

    @Test (expected = Excepcions.EnquestaNoExisteix.class)
    public void testSetNomEnquestaNoExisteix() throws Exception {
        persistenciaEnquesta.setNom(1, "JoCrecQueAraFunciona");
    }

    @Test
    public void testSetDesc() throws Exception {
        crearEnquesta(1, "Enquesta Test", "Descripcio Test");
        persistenciaEnquesta.setDescripcio(1, "JoCrecQueAraFunciona");
        Path base = Paths.get(baseTestPath,"enquesta", "1", "info.json");
        String contingut = Files.readString(base, StandardCharsets.UTF_8);
        assertTrue(contingut.contains("JoCrecQueAraFunciona"));
        assertFalse(contingut.contains("Descripcio Test"));
    }

    @Test (expected = Excepcions.EnquestaNoExisteix.class)
    public void testSetDescEnquestaNoExisteix() throws Exception {
        persistenciaEnquesta.setDescripcio(1, "JoCrecQueAraFunciona");
    }

    @Test
    public void testGuardarEnquesta() throws Exception {
        Enquesta e = new Enquesta(1, "Enquesta Test", "Descripcio Test");
        persistenciaEnquesta.guardarEnquesta(1, e);
        Path base = Paths.get(baseTestPath,"enquesta", "1", "info.json");
        String contingut = Files.readString(base, StandardCharsets.UTF_8);
        String esperat = "{\"id\":1,\"nom\":\"Enquesta Test\",\"desc\":\"Descripcio Test\"}";
        assertEquals(esperat, contingut);
    }

    private void crearRolUsuari(Integer idEnquesta, String username, tipusRol trol) throws Exception {
        Path base = Paths.get(baseTestPath,"usuari", username);
        Files.createDirectories(base); //si no existeix la carpeta la creem

        Path fitxerRols = base.resolve(username + "." + trol + "." + idEnquesta + ".json");
        //guardem info fitxer json de l'enquesta
        Files.writeString(fitxerRols, "", StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING);
    }

    @Test
    public void testEliminarRolsEnquesta() throws Exception {
        crearEnquesta(1, "Enquesta Test", "Descripcio Test");
        crearRolUsuari(1, "u1", tipusRol.RESPONENT);
        crearRolUsuari(1, "u2", tipusRol.RESPONENT);
        crearRolUsuari(1, "u3", tipusRol.RESPONENT);

        persistenciaEnquesta.esborrarRolsEnquesta(1);
        Path u1 = Paths.get(baseTestPath,"usuari", "u1", "u1.RESPONENT.1.json");
        Path u2 = Paths.get(baseTestPath,"usuari", "u2", "u2.RESPONENT.1.json");
        Path u3 = Paths.get(baseTestPath,"usuari", "u3", "u3.RESPONENT.1.json");
        assertFalse(Files.exists(u1));
        assertFalse(Files.exists(u2));
        assertFalse(Files.exists(u3));
    }

    @Test (expected = Excepcions.EnquestaNoExisteix.class)
    public void testEliminarEnquestaINoExisteix() throws  Exception {
        persistenciaEnquesta.esborrarRolsEnquesta(1);
        Path base = Paths.get(baseTestPath,"enquesta", "1");;
        assertFalse(Files.exists(base));
    }

    @Test
    public void testExisteixEnquesta() throws Exception {
        crearEnquesta(1, "Enquesta Test", "Descripcio Test");
        assertTrue(persistenciaEnquesta.existeixEnquesta(1));
        assertFalse(persistenciaEnquesta.existeixEnquesta(2));
    }

    @Test (expected = Excepcions.EnquestaNoExisteix.class)
    public void testGuardarAnalisiEnquestaNoExisteixEnquesta() throws  Exception {
        persistenciaEnquesta.getAnalisiEnquesta(1);
    }

    @Test
    public void testGuardarAnalisiEnquesta() throws  Exception {
        crearEnquesta(1, "Enquesta Test", "Descripcio Test");
        Enquesta e = new Enquesta(1, "Enquesta Test", "Descripcio Test");
        PreguntaNumeric pn = new PreguntaNumeric(1, "Pregunta Numeric Test", false);
        pn.crearResposta(123.2, new Usuari ("u1", "pass"));
        pn.crearResposta(1223.2, new Usuari ("u2", "pass"));
        e.afegirPregunta(pn);
        AnalisiEnquesta ae = new AnalisiEnquesta(e, new StrategyKmeans());
        ae.executaAnalisiEnquestaAmbKClusters(2);
        persistenciaEnquesta.guardarAnalisiEnquesta(1, ae);
        Path base = Paths.get(baseTestPath,"enquesta", "1", "analisi.json");
        assertTrue(Files.exists(base));
        String contingut = Files.readString(base, StandardCharsets.UTF_8);
        assertTrue(contingut.contains("123.2"));
        assertTrue(contingut.contains("1223.2"));
        assertTrue(contingut.contains("u1"));
        assertTrue(contingut.contains("u2"));
        assertTrue(contingut.contains("RespostaNumeric"));
        assertTrue(contingut.contains("clusters"));
        assertTrue(contingut.contains("representant"));
        assertTrue(contingut.contains("centroid"));
        assertTrue(contingut.contains("idPregunta"));
        assertTrue(contingut.contains("tipus"));
        assertTrue(contingut.contains("resposta"));
        assertTrue(contingut.contains("usuari"));
        assertTrue(contingut.contains("membres"));
        assertTrue(contingut.contains("qualitatCluster"));
    }

    @Test
    public void testGetAnalisiEnquesta() throws Exception {
        crearEnquesta(1, "Enquesta Test", "Descripcio Test");
        Path base = Paths.get(baseTestPath,"enquesta", "1", "analisi.json");
        String contingut = "{\"clusters\":[{\"representant\":\"u2\",\"centroid\":[{\"idPregunta\":1,\"tipus\":\"RespostaNumeric\",\"resposta\":\"1223.2\",\"usuari\":\"u2\"}],\"membres\":[\"u2\"]},{\"representant\":\"u1\",\"centroid\":[{\"idPregunta\":1,\"tipus\":\"RespostaNumeric\",\"resposta\":\"123.2\",\"usuari\":\"u1\"}],\"membres\":[\"u1\"]}],\"qualitatCluster\":0.0}";
        Files.writeString(base, contingut, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        AnalisiEnquesta ae = persistenciaEnquesta.getAnalisiEnquesta(1);
        assertEquals(2, ae.getClusters().size());
        Cluster c1 = ae.getClusters().getFirst();
        Cluster c2 = ae.getClusters().get(1);
        assertTrue(c1.getMembres().contains("u2") || c1.getMembres().contains("u1"));
        assertTrue(c2.getMembres().contains("u2") || c2.getMembres().contains("u1"));
        assertTrue(c1.getRepresentant().contains("u1") || c1.getRepresentant().contains("u2"));
        assertTrue(c2.getRepresentant().contains("u1") || c2.getRepresentant().contains("u2"));
        assertTrue(c1.getCentroid().getFirst().getAnswer().equals(123.2) || c1.getCentroid().getFirst().getAnswer().equals(1223.2));
        assertTrue(c2.getCentroid().getFirst().getAnswer().equals(123.2) || c2.getCentroid().getFirst().getAnswer().equals(1223.2));
        assertEquals(0, ae.getQualitatCluster(), 0.0001);

        List<String> aux = ae.getRepresentantsCluster();
        assertTrue(aux.contains("u1"));
        assertTrue(aux.contains("u2"));
        List<List<String>> res = ae.getPerfilsPerCluster();
        assertTrue(res.contains(new ArrayList<String>(Arrays.asList("123.2"))));
        assertTrue(res.contains(new ArrayList<String>(Arrays.asList("1223.2"))));
        List<List<String>> users = ae.getMembresPerCluster();
        assertTrue(users.contains(new ArrayList<String>(Arrays.asList("u1"))));
        assertTrue(users.contains(new ArrayList<String>(Arrays.asList("u2"))));
    }

    @Test (expected = Excepcions.EnquestaNoExisteix.class)
    public void testGetAnalisiEnquestaINoExisteix() throws Exception {
        persistenciaEnquesta.getAnalisiEnquesta(2);
    }

    @Test
    public void testSingleton() {
        PersistenciaEnquesta instance1 = PersistenciaEnquesta.getInstance(baseTestPath);
        PersistenciaEnquesta instance2 = PersistenciaEnquesta.getInstance(baseTestPath);
        assertSame(instance1, instance2);
    }

}




