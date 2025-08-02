import problems.Problem;
import problems.Problem3;

public class Main {
    public static void main(String[] args) {
        Problem problem = new Problem3();
        System.out.println("Problem Description:\n" + problem.getProblemDescription());
        Object solution = problem.solve();
        System.out.println("Answer:  " + solution);
    }
}