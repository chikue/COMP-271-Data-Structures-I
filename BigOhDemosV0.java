/*
Simple, inaccurate, timing using elapsed time on system clock
   ...many variables affect the outcomes here (including other stuff running on your computer
   Play around and see what you can learn about complexity
   W Honig April 2023
 */
public class BigOhDemosV0 {
    public static void main(String[] args) {
        System.out.println("Hello complexity world!");
        System.out.println("Time in milliseconds " + System.currentTimeMillis());
        System.out.printf("Formatted time in milliseconds: %,d\n", System.currentTimeMillis());

        long startTime;
        long endTime;
        startTime = System.currentTimeMillis();
        method0();
        endTime = System.currentTimeMillis();
        System.out.printf("Approximate run time for method0 in ms: %,d\n", endTime - startTime);

        System.out.printf("Approximate run time for method1 in ms: %,d\n", method1(10, 1, 1));
    }

    public static void method0() {
        int sum = 0;
        for (int i = 0; i < 100000; i++) {
            sum = sum + i;
        }
    }

    public static long method1(int n, int m, int p) {
        long startTime;
        long endTime;

        startTime = System.currentTimeMillis();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                for (int k = 0; k < p; k++) {
                    //nothing here
                }
            }
        }
        endTime = System.currentTimeMillis();
        return endTime - startTime;
    }


}