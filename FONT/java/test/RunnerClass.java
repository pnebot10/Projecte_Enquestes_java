package test;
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
        results.add(JUnitCore.runClasses(StrategyKmeansPlusPlusTest.class));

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