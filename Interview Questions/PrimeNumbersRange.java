public class PrimeNumbersRange {

    public static void main(String[] args) {

        int start = 1;
        int end = 50;

        System.out.println("Prime numbers between " + start + " and " + end + " are:");

        for (int num = start; num <= end; num++) {

            int count = 0;

            if (num > 1) {

                for (int i = 1; i <= num; i++) {

                    if (num % i == 0) {
                        count++;
                    }
                }

                if (count == 2) {
                    System.out.print(num + " ");
                }
            }
        }
    }
}
