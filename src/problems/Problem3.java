package problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author Enes Yasin Turan
 * @version 1.0.0
 * @since 22 Jul 2025
 */

public class Problem3 implements Problem {
    @Override
    public String getProblemDescription() {
        return """
               The prime factors of 13195 are 5, 7, 13 and 29.
               
               What is the largest prime factor of the number 600851475143?
               """;
    }

    @Override
    public Object solve() {
        long number = 600_851_475_143L;
        List<Long> primeNumbers = findPrimeNumbers(number);
        System.out.println("primeNumbers = " + primeNumbers);
        long max = 0;
        for (long i = 2; i <= (number / 2); i++) {
            if (isPrime(i)) {
                if (number % i == 0) {
                    max = i;
                }
            }
        }
        return max;
    }

    private List<Long> findPrimeNumbers(long limit) {
        List<Long> primeNumberList = new ArrayList<>();
        primeNumberList.add(1L);
        for (long i = 2; i < limit; i++) {
            if (isPrime(i)) {
                primeNumberList.add(i);
            }
        }
        return primeNumberList;
    }

    private boolean isPrime(long number) {
        double sqrt = Math.sqrt(number);
        for (int i = 2; i <= sqrt; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}
