import sprint.PrimeFinder;

public class Main {

    public static void main(String[] args) {
        int limit = 30;
        List<Integer> primes = PrimeFinder.findPrimesUpTo(limit);
        System.out.println(primes);
    }

}