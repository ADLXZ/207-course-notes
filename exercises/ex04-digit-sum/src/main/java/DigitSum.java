/**
 * Exercise (Chapter 1: Introduction to Java) — while loops and integer
 * arithmetic.
 *
 * Complete {@link #digitSum(int)} below using a while loop.
 *
 * Relevant reading: 1.8.3. while Loops (and 1.2. Variables and Types).
 */
public class DigitSum {

    public static void main(String[] args) {
        // Should print 15 (1 + 2 + 3 + 4 + 5) once digitSum is implemented.
        System.out.println("digitSum(12345) = " + digitSum(12345));
    }

    /**
     * Returns the sum of the decimal digits of {@code n}. Negative numbers are
     * treated by their absolute value, so {@code digitSum(-123) == 6}.
     *
     * @param n any int
     * @return the sum of its decimal digits
     */
    public static int digitSum(int n) {
//        int sum = 0;
//        String nn = String.valueOf(n);
//        for (int i = 0; i < nn.length(); i++){
//            if(nn.charAt(i) != '-'){
//                sum += (int) nn.charAt(i) - '0';
//            }
//        }
//        return sum;

        int sum = 0;
        int i = 10;
        while(n != 0){
            int l = n % i;
            if(l < 0){
                l = -l;
            }
            sum += l;
            n = n / i;
        }
        return sum;
    }
}
