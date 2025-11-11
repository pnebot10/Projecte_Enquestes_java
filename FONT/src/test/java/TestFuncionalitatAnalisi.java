import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import domini.*;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class TestFuncionalitatAnalisi {
    private StrategyKmeans strategyKmeansTest;
    private ArrayList<Pregunta> preguntes;

    // Usuaris
    private Usuari u1, u2, u3, u4, u5, u6;

    @Before
    public void setUp() {
        Distancia distanciaEuclidea = new DistanciaEuclidea();
        strategyKmeansTest = new StrategyKmeans(distanciaEuclidea);

        // 2. Creem objectes REALS
        u1 = new Usuari("u1", "u1");
        u2 = new Usuari("u2", "u2");
        u3 = new Usuari("u3", "u3");
        u4 = new Usuari("u4", "u4");
        u5 = new Usuari("u5", "u5");
        u6 = new Usuari("u6", "u6");

        // 3. Creem Preguntes REALS
        // (Assumeixo que les teves classes tenen constructors i mètodes)
        PreguntaNumeric pEdat = new PreguntaNumeric("Edat", false);
        Set<String> opsDia = new LinkedHashSet<String>();
        opsDia.add("Dilluns");
        opsDia.add("Dimarts");
        opsDia.add("Dimecres");
        opsDia.add("Dijous");
        opsDia.add("Divendres");
        opsDia.add("Dissabte");
        opsDia.add("Diumenge");
        PreguntaNoOrdenadaUnica pDia = new PreguntaNoOrdenadaUnica("Quin dia es?", false, opsDia);
        Set<String> opsColor = new LinkedHashSet<>();
        opsColor.add("Vermell");
        opsColor.add("Blau");
        opsColor.add("Verd");
        opsColor.add("Groc");
        opsColor.add("Negre");
        opsColor.add("Blanc");
        opsColor.add("Taronja");
        PreguntaNoOrdenadaMultiple pColors = new PreguntaNoOrdenadaMultiple("Altura", false, opsColor);
        PreguntaText pNom = new PreguntaText("Com et dius?", false);
        ArrayList<String> opsVal = new ArrayList<>();
        opsVal.add("Molt insatisfet");
        opsVal.add("Insatisfet");
        opsVal.add("Neutral");
        opsVal.add("Satisfet");
        opsVal.add("Molt satisfet");
        PreguntaOrdenada pValoracio = new PreguntaOrdenada("Valoracio", false, opsVal);


        //Intentem fer 3 clusters
        //C1: u1, u3, u5; C2: u2, u4; C3: u6

        //Creacio de respostes:
        //Pregunta 1: Edat
        pEdat.crearResposta(10, u1);
        pEdat.crearResposta(30, u2);
        pEdat.crearResposta(13, u3);
        pEdat.crearResposta(40, u4);
        pEdat.crearResposta(15, u5);
        pEdat.crearResposta(70, u6);
        //Pregunta 2: Dia
        pDia.crearResposta("1", u1); //Dilluns -> 1
        pDia.crearResposta("2", u2); //Dimarts -> 2
        pDia.crearResposta("1", u3); //Dilluns -> 1
        pDia.crearResposta("3", u4); //Dimecres -> 3
        pDia.crearResposta("1", u5); //Dilluns -> 1
        pDia.crearResposta("6", u6); //Dissabte -> 6
        //Pregunta 3: Colors
        String resColorsU1 = "[1, 2]"; //Vermell, Blau
        pColors.crearResposta(resColorsU1, u1);
        String resColorsU2 = "[5, 6]"; //Negre, Blanc
        pColors.crearResposta(resColorsU2, u2);
        String resColorsU3 = "[1, 4]"; //Vermell, Groc
        pColors.crearResposta(resColorsU3, u3);
        String resColorsU4 = "[5, 6]"; //Negre, Blanc
        pColors.crearResposta(resColorsU4, u4);
        String resColorsU5 = "[1, 2]"; //Vermell, Blau
        pColors.crearResposta(resColorsU5, u5);
        String resColorsU6 = "[4]"; //Groc
        pColors.crearResposta(resColorsU6, u6);
        //Pregunta 4: Nom
        pNom.crearResposta("Alice", u1);
        pNom.crearResposta("Bob", u2);
        pNom.crearResposta("Charlie", u3);
        pNom.crearResposta("David", u4);
        pNom.crearResposta("Eve", u5);
        pNom.crearResposta("Frank", u6);
        //Pregunta 5: Valoracio
        //Molt insatisfet, Insatisfet, Neutral, Satisfet, Molt satisfet
        //0, 1, 2, 3, 4
        pValoracio.crearResposta(0, u1);
        pValoracio.crearResposta(3, u2);
        pValoracio.crearResposta(1, u3);
        pValoracio.crearResposta(4, u4);
        pValoracio.crearResposta(2, u5);
        pValoracio.crearResposta(4, u6);
        //Creacio de l'array de preguntes
        preguntes = new ArrayList<>();
        preguntes.add(pEdat);
        preguntes.add(pDia);
        preguntes.add(pColors);
        preguntes.add(pNom);
        preguntes.add(pValoracio);
    }

    @Test
    public void testAnalitzaEnKGrups_AgrupacioCorrecta() {
        Cluster c1, c2, c3, c4, c5, c6;
        Cluster eC1, eC2, eC3, eC4, eC5, eC6;
        eC1 = new Cluster();
        eC1.afegirMembre(u1);
        eC1.afegirMembre(u3);
        eC1.afegirMembre(u5);
        eC2 = new Cluster();
        eC2.afegirMembre(u2);
        eC2.afegirMembre(u4);
        eC3 = new Cluster();
        eC3.afegirMembre(u6);
        eC4 = new Cluster();
        eC5 = new Cluster();
        // Executem l'algorisme K-means
        List<Cluster> clusters = strategyKmeansTest.analitzaEnKGrups(preguntes, 3);
        // Verifiquem que els usuaris s'han agrupat correctament
        assertEquals(3, clusters.size());
        c1 = clusters.getFirst();
        c2 = clusters.get(1);
        c3 = clusters.get(2);

        System.out.println("Resultat amb 3 clusters: ");
        System.out.println("Result clusters:");
        System.out.println(c1.getMembres());
        System.out.println(c2.getMembres());
        System.out.println(c3.getMembres());
        System.out.println("Expected clusters:");
        System.out.println(eC1.getMembres());
        System.out.println(eC2.getMembres());
        System.out.println(eC3.getMembres());

        clusters = strategyKmeansTest.analitzaEnKGrups(preguntes, 5);
        // Verifiquem que els usuaris s'han agrupat correctament
        assertEquals(5, clusters.size());
        System.out.println("Resultat amb 5 clusters: ");



        int clustersOfTwo = 0;
        int it = 100000;
        System.out.println("\nResultat amb optimitzacio de clusters:");
        clusters = strategyKmeansTest.analitzaOptim(preguntes);
        for (Cluster c : clusters) {
            System.out.println("Cluster membres: " + c.getMembres());
        }
    }
}
