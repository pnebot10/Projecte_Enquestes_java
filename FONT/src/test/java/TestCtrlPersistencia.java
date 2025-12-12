import Excepcions.ContrasenyaIncorrecte;
import Excepcions.UsuariNoExisteix;
import domini.*;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;


import persistencia.CtrlPersistencia;

import java.io.File;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;

import static org.junit.Assert.*;

public class TestCtrlPersistencia {

    private static final String baseTestPath = "src/test/java/dades";
    private static CtrlPersistencia ctrlPersistencia;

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
        ctrlPersistencia = CtrlPersistencia.getInstance(baseTestPath);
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

    private void crearUsuari(String username, String pwd) throws Exception {
        Path pathUsuari = Paths.get(baseTestPath + "/usuari", username);
        Files.createDirectories(pathUsuari);
        //Creem el fitxer .json que contrindra la informacio basica de l'usuari
        Path fitxerUsuari = pathUsuari.resolve(username+".json");
        String usuarienJson = "{\"username\":\"" + username + "\",\"password\":\"" + pwd + "\"}";
        Files.writeString(fitxerUsuari, usuarienJson, StandardCharsets.UTF_8, StandardOpenOption.CREATE);

    }

    @Test
    public void getUsuariWpwd() throws Exception {
        crearUsuari("u1", "u1");
        ctrlPersistencia.getUsuari("u1", "u1");
    }

    @Test (expected = UsuariNoExisteix.class)
    public void getUsuariWpwdNoExisteix() throws Exception {
        ctrlPersistencia.getUsuari("u1", "u1");
    }

    @Test (expected = ContrasenyaIncorrecte.class)
    public void getUsuariWpwdIncorrecte() throws Exception {
        crearUsuari("u1", "u1");
        ctrlPersistencia.getUsuari("u1", "u43");
    }

    @Test (expected = UsuariNoExisteix.class)
    public void getUsuariNoExisteix() throws Exception {
        ctrlPersistencia.getUsuari("u1");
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

    private void crearEnquesta(Integer idEnquesta, String nom, String desc) throws Exception {
        Path base = Paths.get(baseTestPath,"enquesta");
        Path carpetaEnquesta = base.resolve(idEnquesta.toString());
        Files.createDirectories(carpetaEnquesta); //si no existeix la carpeta la creem

        Path fitxerJson = carpetaEnquesta.resolve("info.json");

        String json = "{\"id\":" + idEnquesta + ",\"nom\":\"" + nom + "\",\"desc\":\"" + desc + "\"}";
        //guardem info fitxer json de l'enquesta
        Files.writeString(fitxerJson, json, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING);
    }

    @Test
    public void getUsuari() throws Exception {
        crearUsuari("u1", "u1");
        crearRolUsuari(1, "u1", tipusRol.CREADOR);
        crearRolUsuari(2, "u1", tipusRol.CREADOR);
        crearRolUsuari(3, "u1", tipusRol.CREADOR);
        crearRolUsuari(4, "u1", tipusRol.RESPONENT);
        crearRolUsuari(5, "u1", tipusRol.RESPONENT);
        crearRolUsuari(6, "u1", tipusRol.RESPONENT);
        crearRolUsuari(7, "u1", tipusRol.MODIFICADOR);
        crearRolUsuari(8, "u1", tipusRol.MODIFICADOR);
        crearRolUsuari(9, "u1", tipusRol.MODIFICADOR);
        for (int i = 1; i <= 9; i++) crearEnquesta(i, "enquesta" + i, "desc" + i);

        Usuari u = ctrlPersistencia.getUsuari("u1");
        ArrayList<Rol> rols = new ArrayList<>();
        for (Rol r : u.getRols()) {
            for (Rol rl : u.getRols()) {
                if (rl.getEnquesta().getId() == (rols.size()+1)) rols.add(rl);
            }
        }

        int idEsperat = 1;
        ArrayList<tipusRol> tipusRolsEsperats = new ArrayList<>();
        tipusRolsEsperats.add(tipusRol.CREADOR);
        tipusRolsEsperats.add(tipusRol.RESPONENT);
        tipusRolsEsperats.add(tipusRol.MODIFICADOR);
        for (Rol r : rols) {
            assertEquals(idEsperat, r.getEnquesta().getId());
            assertEquals("u1", r.getUsuari().getUsername());
            assertSame(tipusRolsEsperats.get((idEsperat - 1) / 3), r.gettRol());
            idEsperat++;
        }
    }

    @Test
    public void exportar() throws Exception {
        Path pathExportar = Paths.get(baseTestPath, "exportar");
        Files.createDirectories(pathExportar);
        ctrlPersistencia.exportar(pathExportar.toString(), "dades", "HOOLAAAAA");
        String contingut = Files.readString(Paths.get(pathExportar.toString(), "dades.txt"), StandardCharsets.UTF_8);
        assertEquals("HOOLAAAAA", contingut);
    }

    @Test (expected = IOException.class)
    public void exportarInvalid() throws Exception {
        Path pathExportar = Paths.get(baseTestPath, "exportar");
        ctrlPersistencia.exportar(pathExportar.toString(), "dades", "HOOLAAAAA");
    }

    @Test
    public void getPlantilles () throws Exception {
        Path baseP = Paths.get(baseTestPath,"plantilles.json");
        Files.createDirectories(baseP.getParent());
        String plantilles = "[{\"id\":0,\"nom\":\"Valoracio de satisfaccio\",\"descripcio\":\"L\\u0027enquesta consta d\\u0027un seguit de preguntes que valoren el tracte ofert.\",\"preguntes\":[{\"idPregunta\":-1,\"question\":\"Com et dius?\",\"obligatoria\":false,\"tipus\":\"TEXT\"},{\"idPregunta\":-1,\"question\":\"Quants anys tens?\",\"obligatoria\":true,\"tipus\":\"NUMERIC\"},{\"idPregunta\":-1,\"question\":\"Quin centre has assistit?\",\"obligatoria\":true,\"tipus\":\"NOORDENADAUNICA\",\"opcions\":[\"Vic\",\"Tona\",\"Berga\"]},{\"idPregunta\":-1,\"question\":\"Qui t\\u0027ha ates?\",\"obligatoria\":true,\"tipus\":\"TEXT\"},{\"idPregunta\":-1,\"question\":\"Com valoraries el tracte?\",\"obligatoria\":true,\"tipus\":\"ORDENADA\",\"opcions\":[\"Dolent\",\"Be\",\"Molt be\"]}]},{\"id\":1,\"nom\":\"Introduccio de dades personals\",\"descripcio\":\"Enquesta on es demanen dades per sonals per poder fer tramits\",\"preguntes\":[{\"idPregunta\":-1,\"question\":\"Quin es el teu DNI?\",\"obligatoria\":true,\"tipus\":\"TEXT\"},{\"idPregunta\":-1,\"question\":\"On vius?\",\"obligatoria\":true,\"tipus\":\"TEXT\"},{\"idPregunta\":-1,\"question\":\"Quin es el teu numero de telefon?\",\"obligatoria\":true,\"tipus\":\"NUMERIC\"},{\"idPregunta\":-1,\"question\":\"Quin es el num de la teva targeta de credit?\",\"obligatoria\":true,\"tipus\":\"NUMERIC\"}]}]";
        Files.writeString(baseP, plantilles, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        ArrayList<Plantilla> p = ctrlPersistencia.getPlantilles();
        Plantilla p1 = p.get(0);
        assertEquals(0, p1.getIdPlantilla());
        assertEquals("Valoracio de satisfaccio", p1.getNomPlantilla());
        assertEquals("L'enquesta consta d'un seguit de preguntes que valoren el tracte ofert.", p1.getDescripcioPlantilla());
        assertEquals(5, p1.getPreguntes().size());
        ArrayList<Pregunta> ps = p1.getPreguntes();
        assertEquals("Com et dius?", ps.get(0).getQuestion());
        assertEquals("Quants anys tens?", ps.get(1).getQuestion());
        assertEquals("Quin centre has assistit?", ps.get(2).getQuestion());
        assertEquals("Qui t'ha ates?", ps.get(3).getQuestion());
        assertEquals("Com valoraries el tracte?", ps.get(4).getQuestion());
        assertEquals(PreguntaText.class, ps.get(0).getClass());
        assertEquals(PreguntaNumeric.class, ps.get(1).getClass());
        assertEquals(PreguntaNoOrdenadaUnica.class, ps.get(2).getClass());
        assertEquals(PreguntaText.class, ps.get(3).getClass());
        assertEquals(PreguntaOrdenada.class, ps.get(4).getClass());
        assertEquals(-1, ps.get(0).getIdPregunta());
        assertEquals(-1, ps.get(1).getIdPregunta());
        assertEquals(-1, ps.get(2).getIdPregunta());
        assertEquals(-1, ps.get(3).getIdPregunta());
        assertEquals(-1, ps.get(4).getIdPregunta());
        Plantilla p2 = p.get(1);
        assertEquals(1, p2.getIdPlantilla());
        assertEquals("Introduccio de dades personals", p2.getNomPlantilla());
        assertEquals("Enquesta on es demanen dades per sonals per poder fer tramits", p2.getDescripcioPlantilla());
        assertEquals(4, p2.getPreguntes().size());
        ArrayList<Pregunta> ps2 = p2.getPreguntes();
        assertEquals("Quin es el teu DNI?", ps2.get(0).getQuestion());
        assertEquals("On vius?", ps2.get(1).getQuestion());
        assertEquals("Quin es el teu numero de telefon?", ps2.get(2).getQuestion());
        assertEquals("Quin es el num de la teva targeta de credit?", ps2.get(3).getQuestion());
        assertEquals(PreguntaText.class, ps2.get(0).getClass());
        assertEquals(PreguntaText.class, ps2.get(1).getClass());
        assertEquals(PreguntaNumeric.class, ps2.get(2).getClass());
        assertEquals(PreguntaNumeric.class, ps2.get(3).getClass());
        assertEquals(-1, ps2.get(0).getIdPregunta());
        assertEquals(-1, ps2.get(1).getIdPregunta());
        assertEquals(-1, ps2.get(2).getIdPregunta());
        assertEquals(-1, ps2.get(3).getIdPregunta());
    }

    @Test
    public void setPlantilles() throws Exception {

        ArrayList<Pregunta> ps = new ArrayList<>();
        PreguntaText preg1 = new PreguntaText(-1, "Com et dius?", false);
        PreguntaNumeric preg2 = new PreguntaNumeric(-1, "Quants anys tens?", true);
        ArrayList<String> opcions3 = new ArrayList<>();
        opcions3.add("Vic");
        opcions3.add("Tona");
        opcions3.add("Berga");
        PreguntaNoOrdenadaUnica preg3 = new PreguntaNoOrdenadaUnica(-1, "Quin centre has assistit?", true, opcions3);
        PreguntaText preg4 = new PreguntaText(-1, "Qui t'ha ates?", true);
        ArrayList<String> opcions5 = new ArrayList<>();
        opcions5.add("Dolent");
        opcions5.add("Be");
        opcions5.add("Molt be");
        PreguntaOrdenada preg5 = new PreguntaOrdenada(-1, "Com valoraries el tracte?", true, opcions5);
        ps.add(preg1);
        ps.add(preg2);
        ps.add(preg3);
        ps.add(preg4);
        ps.add(preg5);
        Plantilla p1 = new Plantilla(0, ps, "Valoracio de satisfaccio", "L'enquesta consta d'un seguit de preguntes que valoren el tracte ofert.");
        p1.setIdPlantilla(0);

        ArrayList<Pregunta> ps1 = new ArrayList<>();
        PreguntaText preg6 = new PreguntaText(-1, "Quin es el teu DNI?", true);
        PreguntaText preg7 = new PreguntaText(-1, "On vius?", true);
        PreguntaNumeric preg8 = new PreguntaNumeric(-1, "Quin es el teu numero de telefon?", true);
        PreguntaNumeric preg9 = new PreguntaNumeric(-1, "Quin es el num de la teva targeta de credit?", true);
        ps1.add(preg6);
        ps1.add(preg7);
        ps1.add(preg8);
        ps1.add(preg9);
        Plantilla p2 = new Plantilla(1, ps1, "Introduccio de dades personals", "Enquesta on es demanen dades per sonals per poder fer tramits");
        p2.setIdPlantilla(1);
        ArrayList<Plantilla> plantilles = new ArrayList<>();
        plantilles.add(p1);
        plantilles.add(p2);
        ctrlPersistencia.setPlantilles(plantilles);

        Path baseP = Paths.get(baseTestPath,"plantilles.json");
        String contingut = Files.readString(baseP, StandardCharsets.UTF_8);
        String esperat = "[{\"id\":0,\"nom\":\"Valoracio de satisfaccio\",\"descripcio\":\"L\\u0027enquesta consta d\\u0027un seguit de preguntes que valoren el tracte ofert.\",\"preguntes\":[{\"idPregunta\":-1,\"question\":\"Com et dius?\",\"obligatoria\":false,\"tipus\":\"TEXT\"},{\"idPregunta\":-1,\"question\":\"Quants anys tens?\",\"obligatoria\":true,\"tipus\":\"NUMERIC\"},{\"idPregunta\":-1,\"question\":\"Quin centre has assistit?\",\"obligatoria\":true,\"tipus\":\"NOORDENADAUNICA\",\"opcions\":[\"Vic\",\"Tona\",\"Berga\"]},{\"idPregunta\":-1,\"question\":\"Qui t\\u0027ha ates?\",\"obligatoria\":true,\"tipus\":\"TEXT\"},{\"idPregunta\":-1,\"question\":\"Com valoraries el tracte?\",\"obligatoria\":true,\"tipus\":\"ORDENADA\",\"opcions\":[\"Dolent\",\"Be\",\"Molt be\"]}]},{\"id\":1,\"nom\":\"Introduccio de dades personals\",\"descripcio\":\"Enquesta on es demanen dades per sonals per poder fer tramits\",\"preguntes\":[{\"idPregunta\":-1,\"question\":\"Quin es el teu DNI?\",\"obligatoria\":true,\"tipus\":\"TEXT\"},{\"idPregunta\":-1,\"question\":\"On vius?\",\"obligatoria\":true,\"tipus\":\"TEXT\"},{\"idPregunta\":-1,\"question\":\"Quin es el teu numero de telefon?\",\"obligatoria\":true,\"tipus\":\"NUMERIC\"},{\"idPregunta\":-1,\"question\":\"Quin es el num de la teva targeta de credit?\",\"obligatoria\":true,\"tipus\":\"NUMERIC\"}]}]";
        assertEquals(esperat, contingut);
    }
}
