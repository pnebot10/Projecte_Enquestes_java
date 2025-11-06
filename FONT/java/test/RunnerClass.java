package test;
import domini.PreguntaNumeric;
import domini.StrategyKmeans;
import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

import java.util.ArrayList;

public class RunnerClass {
    public static void main(String[] args) {
        ArrayList<Result> results = new ArrayList<>();
        results.add(JUnitCore.runClasses(TestUsuari.class));
        results.add(JUnitCore.runClasses(DistanciaManhattanTest.class));
        results.add(JUnitCore.runClasses(DistanciaEuclideaTest.class));
        results.add(JUnitCore.runClasses(ClusterTest.class));
        results.add(JUnitCore.runClasses(PreguntaNoOrdenadaUnicaTest.class));
        results.add(JUnitCore.runClasses(PreguntaNoOrdenadaMultipleTest.class));
        results.add(JUnitCore.runClasses(PreguntaOrdenadaTest.class));
        results.add(JUnitCore.runClasses(PreguntaNumericTest.class));
        results.add(JUnitCore.runClasses(PreguntaTextTest.class));
        results.add(JUnitCore.runClasses(StrategyKmeansTest.class));
        results.add(JUnitCore.runClasses(RespostaNoOrdenadaMultipleTest.class));
        results.add(JUnitCore.runClasses(RespostaNoOrdenadaUnicaTest.class));
        results.add(JUnitCore.runClasses(RespostaOrdenadaTest.class));
        results.add(JUnitCore.runClasses(RespostaNumericTest.class));
        results.add(JUnitCore.runClasses(RespostaTextTest.class));


        for (Result result : results) {
            for (Failure failure : result.getFailures()) {
                System.out.println(failure.toString());
            }
            if (result.wasSuccessful()) {
                System.out.println("Tot be!");
            } else {
                System.out.println("Alguna cosa ha anat malament!!!");
            }
        }



    }
}