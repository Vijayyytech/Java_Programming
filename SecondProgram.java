public class SecondProgram {

    void change(int[] arr) {
        arr[2] = 99;
    }

    void arraySum(int[] arr) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        System.out.println("Array Sum: " + sum);
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        System.out.println("Array elements are:");

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");
        }

        int[][] matrix = {
            {4, 0, 2},
            {2, 4, 6}
        };

        System.out.println("Matrix elements are:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println(matrix[i][j] + " ");
            }
            System.out.println(" ");
        }

        SecondProgram sc = new SecondProgram();

        sc.arraySum(arr);

        System.out.println(
            "Third value of array before pass by value: " + arr[2]
        );

        sc.change(arr);

        System.out.println(
            "After pass by value: " + arr[2]
        );
    }
}