package test;

import org.junit.Test;
import static org.junit.Assert.*;
import domini.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Test minimal per a la classe StrategyKmeans utilitzant stubs senzills.
 * Usa JUnit 4.
 */
public class StrategyKmeansTest {

    // Stub de Distancia que calcula distancia euclidea sobre valors numerics o 0 si alguna resposta es null
    static class DistanciaStub implements Distancia {
        @Override
        public double calcularDistancia(ArrayList<Resposta<?>> p1, ArrayList<Resposta<?>> p2) {
            if (p1 == null || p2 == null) return Double.MAX_VALUE;
            double sum = 0.0;
            int n = Math.max(p1.size(), p2.size());
            for (int i = 0; i < n; i++) {
                Double v1 = null, v2 = null;
                if (i < p1.size() && p1.get(i) instanceof RespostaNumeric) v1 = ((RespostaNumeric) p1.get(i)).getAnswer();
                if (i < p2.size() && p2.get(i) instanceof RespostaNumeric) v2 = ((RespostaNumeric) p2.get(i)).getAnswer();
                double a = (v1 == null) ? 0.0 : v1;
                double b = (v2 == null) ? 0.0 : v2;
                double d = a - b;
                sum += d * d;
            }
            return Math.sqrt(sum);
        }
    }

    // Pregunta stub que tracta réponses numeriques
    static class PreguntaNumericStub extends Pregunta {
        private double defaultCentroidValue;
        public PreguntaNumericStub() { super(); }
        public PreguntaNumericStub(double defaultCentroidValue) { super(); this.defaultCentroidValue = defaultCentroidValue; }

        @Override
        public double distance(Resposta<?> r1, Resposta<?> r2) {
            Double a = (r1 instanceof RespostaNumeric) ? ((RespostaNumeric) r1).getAnswer() : null;
            Double b = (r2 instanceof RespostaNumeric) ? ((RespostaNumeric) r2).getAnswer() : null;
            if (a == null || b == null) return 0.0;
            return Math.abs(a - b);
        }

        @Override
        public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
            // centroid simple: mitjana de valors numerics
            if (respostes == null || respostes.isEmpty()) return new RespostaNumeric(defaultCentroidValue, this, new Usuari());
            double sum = 0.0;
            int cnt = 0;
            for (Resposta<?> r : respostes) {
                if (r instanceof RespostaNumeric && ((RespostaNumeric) r).getAnswer() != null) {
                    sum += ((RespostaNumeric) r).getAnswer();
                    cnt++;
                }
            }
            double mean = (cnt == 0) ? defaultCentroidValue : sum / cnt;
            return new RespostaNumeric(mean, this, new Usuari());
        }

        @Override
        public Resposta<?> crearResposta(Object resp, Usuari usuariActual) {
            Double v = (resp instanceof Number) ? ((Number) resp).doubleValue() : null;
            return new RespostaNumeric(v, this, usuariActual);
        }
    }

    @Test
    public void testAnalitzaEnKGrups_basic() {
        // Prepare preguntes
        PreguntaNumericStub p1 = new PreguntaNumericStub();
        PreguntaNumericStub p2 = new PreguntaNumericStub();

        ArrayList<Pregunta> preguntes = new ArrayList<>();
        preguntes.add(p1);
        preguntes.add(p2);

        // Prepare users and responses
        Usuari u1 = new Usuari("u1", "p");
        Usuari u2 = new Usuari("u2", "p");
        Usuari u3 = new Usuari("u3", "p");

        // Create numeric responses: u1 (0,0), u2 (0,1), u3 (10,10)
        RespostaNumeric r11 = new RespostaNumeric(0.0, p1, u1);
        RespostaNumeric r12 = new RespostaNumeric(0.0, p2, u1);
        u1.associarRespostes(r11); u1.associarRespostes(r12);
        p1.associarResposta(r11); p2.associarResposta(r12);

        RespostaNumeric r21 = new RespostaNumeric(0.0, p1, u2);
        RespostaNumeric r22 = new RespostaNumeric(1.0, p2, u2);
        u2.associarRespostes(r21); u2.associarRespostes(r22);
        p1.associarResposta(r21); p2.associarResposta(r22);

        RespostaNumeric r31 = new RespostaNumeric(10.0, p1, u3);
        RespostaNumeric r32 = new RespostaNumeric(10.0, p2, u3);
        u3.associarRespostes(r31); u3.associarRespostes(r32);
        p1.associarResposta(r31); p2.associarResposta(r32);

        // StrategyKmeans with stub distance
        StrategyKmeans strat = new StrategyKmeans(new DistanciaStub());

        // Run kmeans with k=2
        List<Cluster> clusters = strat.analitzaEnKGrups(preguntes, 2);

        // Basic assertions: number of clusters == 2
        assertEquals(2, clusters.size());

        // All users assigned
        int totalAssigned = 0;
        for (Cluster c : clusters) {
            totalAssigned += c.getMembres().size();
        }
        assertEquals(3, totalAssigned);

        // Optionally, check that u3 is separated from u1/u2 (u3 should be in a different cluster from u1)
        int clusterOfU1 = -1, clusterOfU3 = -1;
        for (int i = 0; i < clusters.size(); i++) {
            if (clusters.get(i).getMembres().contains(u1)) clusterOfU1 = i;
            if (clusters.get(i).getMembres().contains(u3)) clusterOfU3 = i;
        }
        assertNotEquals(clusterOfU1, clusterOfU3);
    }
}

