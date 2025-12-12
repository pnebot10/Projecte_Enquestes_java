import Excepcions.*;
import com.google.gson.Gson;
import domini.*;
import dto.PreguntaDTO;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import persistencia.PersistenciaPregunta;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.*;

import static org.junit.Assert.*;

public class TestPersistenciaPregunta {

    private static PersistenciaPregunta persistenciaPregunta;
    private static final String baseTestPath = "src/test/java/dades";
    //private final String __newtestuser__ = "__newtestuser__";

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
        persistenciaPregunta = PersistenciaPregunta.getInstance(baseTestPath);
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
    public void guardarPregunta() throws Exception {
        crearEnquesta(1, "1", "1");
        ArrayList<Pregunta> preguntes = creaPreguntesAmbResposta("u1");
        PreguntaNumeric pNum = (PreguntaNumeric) preguntes.get(0);
        PreguntaText pText = (PreguntaText) preguntes.get(1);
        PreguntaOrdenada pOrd = (PreguntaOrdenada) preguntes.get(2);
        PreguntaNoOrdenadaUnica pNOU = (PreguntaNoOrdenadaUnica) preguntes.get(3);
        PreguntaNoOrdenadaMultiple pNOM = (PreguntaNoOrdenadaMultiple) preguntes.get(4);

        persistenciaPregunta.guardarPregunta(1, pNum);
        persistenciaPregunta.guardarPregunta(1, pText);
        persistenciaPregunta.guardarPregunta(1, pOrd);
        persistenciaPregunta.guardarPregunta(1, pNOU);
        persistenciaPregunta.guardarPregunta(1, pNOM);
        String basePathEnquesta = Paths.get(baseTestPath,"enquesta", "1").toString();
        //Comprovem que s'han creat els fitxers correctament
        for (int i = 1; i <=5; ++i) {
            Path carpetaPregunta = Paths.get(basePathEnquesta, String.valueOf(i));
            assertTrue(Files.exists(carpetaPregunta));
            Path fitxerInfo = carpetaPregunta.resolve("info.json");
            assertTrue(Files.exists(fitxerInfo));
        }
    }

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

    private void creaPreguntesPersistencia() throws Exception {
        crearEnquesta(1, "1", "1");
        PreguntaDTO numeric = new PreguntaDTO(1, "numeric", true, "NUMERIC", null);
        PreguntaDTO text = new PreguntaDTO(2, "text", false, "TEXT", null);
        List<String> opc = new ArrayList<>();
        PreguntaDTO ordenada = new PreguntaDTO(3, "ordenada", true, "ORDENADA", opc);
        opc.add("opcio1");
        PreguntaDTO noordenadaunica = new PreguntaDTO(4, "noordenadaunica", false, "NOORDENADAUNICA", opc);
        opc.add("opcio2");
        PreguntaDTO noordenadamultiple = new PreguntaDTO(5, "noordenadamultiple", true, "NOORDENADAMULTIPLE", opc);
        ArrayList<PreguntaDTO> lista = new ArrayList<>();
        lista.add(numeric);
        lista.add(text);
        lista.add(ordenada);
        lista.add(noordenadaunica);
        lista.add(noordenadamultiple);
        for (PreguntaDTO pDTO : lista) {
            int idPregunta = pDTO.getIdPregunta();
            Path carpetaPregunta = Paths.get(baseTestPath ,"enquesta", Integer.toString(1), String.valueOf(idPregunta));
            Files.createDirectories(carpetaPregunta);
            Gson gson = new Gson();
            String json = gson.toJson(pDTO);
            Path fitxer = carpetaPregunta.resolve("info.json");
            Files.writeString(fitxer, json, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        }
    }

    private ArrayList<Pregunta> creaPreguntesAmbResposta(String user) {
        Usuari u1 = new Usuari(user, user);
        PreguntaNumeric pNum = new PreguntaNumeric(1, "numeric", true);
        pNum.setvMin(12.1);
        pNum.setvMax(321.2);
        pNum.crearResposta(12.3, u1);

        PreguntaText pText = new PreguntaText(2, "text", false);
        pText.crearResposta("Resposta de text", u1);

        PreguntaOrdenada pOrd = new PreguntaOrdenada(3, "ordenada", true, null);
        ArrayList<String> opcionsOrd = new ArrayList<>();
        opcionsOrd.add("opcio1");
        opcionsOrd.add("opcio2");
        opcionsOrd.add("opcio3");
        pOrd.setOpcions(opcionsOrd);
        pOrd.crearResposta(1, u1);

        PreguntaNoOrdenadaUnica pNOU = new PreguntaNoOrdenadaUnica(4, "noordenadaunica", false, new ArrayList<>());
        pNOU.setOpcio("opcio1");
        pNOU.setOpcio("opcio2");
        pNOU.crearResposta("opcio1", u1);

        PreguntaNoOrdenadaMultiple pNOM = new PreguntaNoOrdenadaMultiple(5, "noordenadamultiple", true, new ArrayList<>());
        pNOM.setOpcio("opcio1");
        pNOM.setOpcio("opcio2");
        pNOM.crearResposta("opcio1&opcio2", u1);
        ArrayList<Pregunta> preguntes = new ArrayList<>();
        preguntes.add(pNum);
        preguntes.add(pText);
        preguntes.add(pOrd);
        preguntes.add(pNOU);
        preguntes.add(pNOM);
        return preguntes;
    }

    @Test
    public void existeixPregunta() throws Exception {
        creaPreguntesPersistencia();
        assertTrue(persistenciaPregunta.existeixPregunta(1,1));
        assertTrue(persistenciaPregunta.existeixPregunta(2,1));
        assertTrue(persistenciaPregunta.existeixPregunta(3,1));
        assertTrue(persistenciaPregunta.existeixPregunta(4,1));
        assertTrue(persistenciaPregunta.existeixPregunta(5,1));
        //Subtest2: No existeix la pregunta
        assertFalse(persistenciaPregunta.existeixPregunta(6,1));
        //Subtest3: No existeix l'enquesta
        assertFalse(persistenciaPregunta.existeixPregunta(6,3));
    }

    @Test
    public void getPregunta() throws Exception {
        creaPreguntesPersistencia();
        Pregunta p = persistenciaPregunta.getPregunta(1,1);
        assertEquals("numeric", p.getQuestion());
        assertTrue(p instanceof PreguntaNumeric);
        assertEquals(1, p.getIdPregunta());

        p = persistenciaPregunta.getPregunta(2,1);
        assertEquals("text", p.getQuestion());
        assertTrue(p instanceof PreguntaText);
        assertEquals(2, p.getIdPregunta());

        p = persistenciaPregunta.getPregunta(3,1);
        assertEquals("ordenada", p.getQuestion());
        assertTrue(p instanceof PreguntaOrdenada);
        assertEquals(3, p.getIdPregunta());

        p = persistenciaPregunta.getPregunta(4,1);
        assertEquals("noordenadaunica", p.getQuestion());
        assertTrue(p instanceof PreguntaNoOrdenada);
        assertEquals(4, p.getIdPregunta());

        p = persistenciaPregunta.getPregunta(5,1);
        assertEquals("noordenadamultiple", p.getQuestion());
        assertTrue(p instanceof PreguntaNoOrdenadaMultiple);
        assertEquals(5, p.getIdPregunta());
    }

    @Test (expected = PreguntaNoExisteix.class)
    public void getPreguntaNoExisteix() throws Exception {
        creaPreguntesPersistencia();
        Pregunta p = persistenciaPregunta.getPregunta(6,1);
    }

    @Test (expected = PreguntaNoExisteix.class)
    public void getEnquestaNoExisteix() throws Exception {
        creaPreguntesPersistencia();
        Pregunta p = persistenciaPregunta.getPregunta(6,3);
    }

    @Test
    public void getPreguntes() throws Exception {
        creaPreguntesPersistencia();
        ArrayList<Pregunta> preg = persistenciaPregunta.getPreguntes(1);
        ArrayList<String> tipus = new ArrayList<>();
        tipus.add("numeric");
        tipus.add("text");
        tipus.add("ordenada");
        tipus.add("noordenadaunica");
        tipus.add("noordenadamultiple");
        ArrayList<Class> classes = new ArrayList<>();
        classes.add(PreguntaNumeric.class);
        classes.add(PreguntaText.class);
        classes.add(PreguntaOrdenada.class);
        classes.add(PreguntaNoOrdenadaUnica.class);
        classes.add(PreguntaNoOrdenadaMultiple.class);
        for (int i = 0; i < preg.size(); ++i) {
            assertEquals(tipus.get(i), preg.get(i).getQuestion());
            assertEquals(i+1, preg.get(i).getIdPregunta());
            assertEquals(classes.get(i), preg.get(i).getClass());
        }
    }

    @Test (expected = PreguntaNoExisteix.class)
    public void guardarRespostaPreguntaNoExisteix() throws Exception {
        Resposta<?> r = new RespostaNumeric();
        persistenciaPregunta.guardarResposta("u1",1,1, r);
    }

    @Test (expected = UsuariJaHaRespostPregunta.class)
    public void guardarRespostaUsuariJaHaRespostNoExisteix() throws Exception {
        ArrayList<Pregunta> pregs = creaPreguntesAmbResposta("u1");
        creaPreguntesPersistencia();
        PreguntaNumeric pNum = (PreguntaNumeric) pregs.getFirst();
        Resposta<?> r = pNum.getRespostes().getFirst();
        persistenciaPregunta.guardarResposta("u1",1,1, r);
        persistenciaPregunta.guardarResposta("u1",1,1, r);
    }

    @Test
    public void guardarResposta() throws Exception {
        ArrayList<Pregunta> pregs = creaPreguntesAmbResposta("u1");
        creaPreguntesPersistencia();
        PreguntaNumeric pNum = (PreguntaNumeric) pregs.getFirst();
        Resposta<?> rNum = pNum.getRespostes().getFirst();
        persistenciaPregunta.guardarResposta("u1",1,1, rNum);

        PreguntaText pText = (PreguntaText) pregs.get(1);
        Resposta<?> rText = pText.getRespostes().getFirst();
        persistenciaPregunta.guardarResposta("u1",2,1, rText);

        PreguntaOrdenada pOrd = (PreguntaOrdenada) pregs.get(2);
        Resposta<?> rOrd = pOrd.getRespostes().getFirst();
        persistenciaPregunta.guardarResposta("u1",3,1, rOrd);

        PreguntaNoOrdenadaUnica pNOU = (PreguntaNoOrdenadaUnica) pregs.get(3);
        Resposta<?> rNOU = pNOU.getRespostes().getFirst();
        persistenciaPregunta.guardarResposta("u1",4,1, rNOU);

        PreguntaNoOrdenadaMultiple pNOM = (PreguntaNoOrdenadaMultiple) pregs.get(4);
        Resposta<?> rNOM = pNOM.getRespostes().getFirst();
        persistenciaPregunta.guardarResposta("u1",5,1, rNOM);

        Path basePathEnquesta = Paths.get(baseTestPath,"enquesta", "1");
        ArrayList<String> respostesEsperades = new ArrayList<>();
        for (int i = 1; i <= pregs.size(); ++i) {
            String res = "{\"idPregunta\":" + i + "," +
                          "\"tipus\":\"" + pregs.get(i-1).getQuestion().toUpperCase() +
                          "\",\"resposta\":\"" + pregs.get(i-1).getRespostes().getFirst().answerToString() +
                          "\",\"usuari\":\"u1\"}";
            respostesEsperades.add(res);
        }
        //Comprovem que s'han creat els fitxers correctament
        for (int i = 1; i <=5; ++i) {
            Path carpetaPregunta = Paths.get(basePathEnquesta.toString(), String.valueOf(i));
            assertTrue(Files.exists(carpetaPregunta));
            Path fitxerResposta = carpetaPregunta.resolve("u1.json");
            assertTrue(Files.exists(fitxerResposta));
            String resposta = Files.readString(fitxerResposta, StandardCharsets.UTF_8);
            //Quan es resposta mutiple es guarda amb el codi i no amb el &
            resposta = resposta.replace("\\u0026", "&");
            assertEquals(respostesEsperades.get(i-1), resposta);
        }
    }

    @Test
    public void eliminarResposta() throws Exception {
        //Creem les preguntes i respostes
        ArrayList<Pregunta> pregs = creaPreguntesAmbResposta("u1");
        creaPreguntesPersistencia();
        crearEnquesta(1, "1", "1");
        Path basePathEnquesta = Paths.get(baseTestPath,"enquesta", "1");
        ArrayList<String> respostesEsperades = new ArrayList<>();
        for (int i = 1; i <= pregs.size(); ++i) {
            String res = "{\"idPregunta\":" + i + "," +
                    "\"tipus\":\"" + pregs.get(i-1).getQuestion().toUpperCase() +
                    "\",\"resposta\":\"" + pregs.get(i-1).getRespostes().getFirst().answerToString() +
                    "\",\"usuari\":\"u1\"}";
            respostesEsperades.add(res);
            Path carpetaPregunta = Paths.get(basePathEnquesta.toString(), String.valueOf(i));
            Path fitxerResposta = carpetaPregunta.resolve("u1.json");

            Files.writeString(fitxerResposta, res, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        }
        persistenciaPregunta.eliminarResposta("u1",1,1);
        persistenciaPregunta.eliminarResposta("u1",2,1);
        persistenciaPregunta.eliminarResposta("u1",3,1);
        persistenciaPregunta.eliminarResposta("u1",4,1);
        persistenciaPregunta.eliminarResposta("u1",5,1);
        //Comprovem que s'han eliminat els fitxers correctament
        for (int i = 1; i <=5; ++i) {
            Path carpetaPregunta = Paths.get(basePathEnquesta.toString(), String.valueOf(i));
            Path fitxerResposta = carpetaPregunta.resolve("u1.json");
            assertFalse(Files.exists(fitxerResposta));
        }
    }

    @Test (expected = UsuariNoHaRespost.class)
    public void eliminarRespostaNoExistent() throws  Exception {
        creaPreguntesPersistencia();
        persistenciaPregunta.eliminarResposta("u1",1,1);
    }

    @Test (expected = PreguntaNoExisteix.class)
    public void eliminarRespostaPreguntaNoExistent() throws  Exception {
        persistenciaPregunta.eliminarResposta("u1",1,1);
    }

    @Test
    public void existeixRespostaNoExisteixEnquesta() {
        assertFalse(persistenciaPregunta.existeixResposta("u1",1,1));
    }

    @Test
    public void existeixRespostaNoExisteixPregunta() throws Exception {
        crearEnquesta(1, "1", "1");
        assertFalse(persistenciaPregunta.existeixResposta("u1",1,1));
    }

    @Test
    public void existeixRespostaNoExisteixResposta() throws Exception {
        crearEnquesta(1, "1", "1");
        creaPreguntesPersistencia();
        assertFalse(persistenciaPregunta.existeixResposta("u1",1,1));
    }

    @Test
    public void existeixResposta() throws Exception {
        //Creem les preguntes i respostes
        ArrayList<Pregunta> pregs = creaPreguntesAmbResposta("u1");
        creaPreguntesPersistencia();
        crearEnquesta(1, "1", "1");
        Path basePathEnquesta = Paths.get(baseTestPath,"enquesta", "1");
        ArrayList<String> respostesEsperades = new ArrayList<>();
        for (int i = 1; i <= pregs.size(); ++i) {
            String res = "{\"idPregunta\":" + i + "," +
                    "\"tipus\":\"" + pregs.get(i-1).getQuestion().toUpperCase() +
                    "\",\"resposta\":\"" + pregs.get(i-1).getRespostes().getFirst().answerToString() +
                    "\",\"usuari\":\"u1\"}";
            respostesEsperades.add(res);
            Path carpetaPregunta = Paths.get(basePathEnquesta.toString(), String.valueOf(i));
            Path fitxerResposta = carpetaPregunta.resolve("u1.json");

            Files.writeString(fitxerResposta, res, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        }
        assertTrue(persistenciaPregunta.existeixResposta("u1",1,1));
        assertTrue(persistenciaPregunta.existeixResposta("u1",2,1));
        assertTrue(persistenciaPregunta.existeixResposta("u1",3,1));
        assertTrue(persistenciaPregunta.existeixResposta("u1",4,1));
        assertTrue(persistenciaPregunta.existeixResposta("u1",5,1));
        //Comprovem també que detecta els que no existeixen
        assertFalse(persistenciaPregunta.existeixResposta("u2",6,1));
    }



    @Test
    public void getResposta() throws Exception {
        ArrayList<Pregunta> pregs = creaPreguntesAmbResposta("u1");
        creaPreguntesPersistencia();
        crearEnquesta(1, "1", "1");
        Path basePathEnquesta = Paths.get(baseTestPath,"enquesta", "1");
        ArrayList<String> respostesEsperades = new ArrayList<>();
        ArrayList<Class> classesRespostes = new ArrayList<>();
        classesRespostes.add(RespostaNumeric.class);
        classesRespostes.add(RespostaText.class);
        classesRespostes.add(RespostaOrdenada.class);
        classesRespostes.add(RespostaNoOrdenadaUnica.class);
        classesRespostes.add(RespostaNoOrdenadaMultiple.class);
        for (int i = 1; i <= pregs.size(); ++i) {
            String res = "{\"idPregunta\":" + i + "," +
                    "\"tipus\":\"" + pregs.get(i-1).getQuestion().toUpperCase() +
                    "\",\"resposta\":\"" + pregs.get(i-1).getRespostes().getFirst().answerToString() +
                    "\",\"usuari\":\"u1\"}";
            respostesEsperades.add(res);
            Path carpetaPregunta = Paths.get(basePathEnquesta.toString(), String.valueOf(i));
            Path fitxerResposta = carpetaPregunta.resolve("u1.json");

            Files.writeString(fitxerResposta, res, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        }
        for (int i = 1; i <= pregs.size(); ++i) {
            Resposta<?> r = persistenciaPregunta.getResposta("u1", i,1);
            if (r instanceof RespostaNoOrdenadaMultiple) {
                String[] split = r.answerToString().split("&");
                Set<String> resultat = new HashSet<>(Arrays.asList(split));
                Set<String> esperat = new HashSet<>(Arrays.asList(pregs.get(i-1).getRespostes().getFirst().answerToString().split("&")));
                assertEquals(esperat, resultat);
            } else {
                assertEquals(pregs.get(i-1).getRespostes().getFirst().answerToString(), r.answerToString());
            }
            assertEquals(classesRespostes.get(i-1), r.getClass());
        }
    }

    @Test
    public void getRespostesPregunta() throws Exception {
        ArrayList<Pregunta> pregs = creaPreguntesAmbResposta("u1");
        ArrayList<Pregunta> aux = creaPreguntesAmbResposta("u2");
        pregs.addAll(aux);
        creaPreguntesPersistencia();
        crearEnquesta(1, "1", "1");
        Path basePathEnquesta = Paths.get(baseTestPath,"enquesta", "1");
        ArrayList<String> respostesEsperades = new ArrayList<>();
        ArrayList<Class> classesRespostes = new ArrayList<>();
        classesRespostes.add(RespostaNumeric.class);
        classesRespostes.add(RespostaText.class);
        classesRespostes.add(RespostaOrdenada.class);
        classesRespostes.add(RespostaNoOrdenadaUnica.class);
        classesRespostes.add(RespostaNoOrdenadaMultiple.class);
        for (int i = 1; i <= pregs.size()/2; ++i) {
            String res = "{\"idPregunta\":" + i + "," +
                    "\"tipus\":\"" + pregs.get(i-1).getQuestion().toUpperCase() +
                    "\",\"resposta\":\"" + pregs.get(i-1).getRespostes().getFirst().answerToString() +
                    "\",\"usuari\":\"u1\"}";
            respostesEsperades.add(res);
            Path carpetaPregunta = Paths.get(basePathEnquesta.toString(), String.valueOf(i));
            Path fitxerResposta = carpetaPregunta.resolve("u1.json");

            Files.writeString(fitxerResposta, res, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        }

        for (int x = 1; x <= pregs.size()/2; ++x) {
            int i = x + pregs.size()/2;
            String res = "{\"idPregunta\":" + i + "," +
                    "\"tipus\":\"" + pregs.get(i-1).getQuestion().toUpperCase() +
                    "\",\"resposta\":\"" + pregs.get(i-1).getRespostes().getFirst().answerToString() +
                    "\",\"usuari\":\"u2\"}";
            respostesEsperades.add(res);
            Path carpetaPregunta = Paths.get(basePathEnquesta.toString(), String.valueOf(x));
            Path fitxerResposta = carpetaPregunta.resolve("u2.json");

            Files.writeString(fitxerResposta, res, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        }

        for (int i = 1; i <= pregs.size()/2; ++i) {
            String user = (i %2 == 1) ? "u1" : "u2";
            Resposta<?> r = persistenciaPregunta.getResposta(user, i,1);
            if (r instanceof RespostaNoOrdenadaMultiple) {
                String[] split = r.answerToString().split("&");
                Set<String> resultat = new HashSet<>(Arrays.asList(split));
                Set<String> esperat = new HashSet<>(Arrays.asList(pregs.get(i-1).getRespostes().getFirst().answerToString().split("&")));
                assertEquals(esperat, resultat);
            } else {
                assertEquals(pregs.get(i-1).getRespostes().getFirst().answerToString(), r.answerToString());
            }
            assertEquals(classesRespostes.get(i-1), r.getClass());
        }
    }
    @Test (expected = PreguntaNoExisteix.class)
    public void getRespostesPreguntaEnquestaNoExisteix() throws Exception {
        ArrayList<Pregunta> pregs = creaPreguntesAmbResposta("u1");
        persistenciaPregunta.getRespostesPregunta(1,pregs.getFirst());
    }

    @Test (expected = PreguntaNoExisteix.class)
    public void getRespostesPreguntaINoExisteix() throws Exception {
        crearEnquesta(1, "1", "1");
        ArrayList<Pregunta> pregs = creaPreguntesAmbResposta("u1");
        persistenciaPregunta.getRespostesPregunta(1,pregs.getFirst());
    }

    @Test
    public void testSingleton() {
        PersistenciaPregunta instance1 = PersistenciaPregunta.getInstance(baseTestPath);
        PersistenciaPregunta instance2 = PersistenciaPregunta.getInstance(baseTestPath);
        assertSame(instance1, instance2);
    }
}
