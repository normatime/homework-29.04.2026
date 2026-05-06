import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("Task 1-2");
        System.out.println();
        int[] one = new int[3];
        one[0] = 1;
        one[1] = 2;
        one[2] = 3;
        System.out.println(Arrays.toString(one));
        System.out.println();
        double[] two = {1.57, 7.654, 9.986};

        System.out.println(Arrays.toString(two));
        System.out.println();
        String[] three = {"one", "two", "three"};

        System.out.println(Arrays.toString(three));

        System.out.println();
        System.out.println("Task 3");
        System.out.println();


        for (int i = one.length - 1; i >= 0; i--) {
            if (i != one.length - 1) {
                System.out.print(", ");
            }
            System.out.print(one[i]);
        }

        System.out.println();


        for (int p = two.length - 1; p >= 0; p--) {
            if (p != two.length - 1) {
                System.out.print(", ");
            }
            System.out.print(two[p]);
        }

        System.out.println();


        for (int k = three.length - 1; k >= 0; k--) {
            if (k != three.length - 1) {
                System.out.print(", ");
            }
            System.out.print(three[k]);
        }

        System.out.println();
        System.out.println("Task 4");
        System.out.println();


        for (int j = 0; j < one.length; j++) {
            if (one[j] % 2 != 0) {
                one[j]++;


            }
        }
        for (int j = 0; j < one.length; j++) {
            if (j != 0) {
                System.out.print(", ");
            }
            System.out.print(one[j]);
        }
        System.out.println();
    }
//k
}
//s///
