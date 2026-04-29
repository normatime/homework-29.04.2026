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

        int[] l = {1, 2, 3};

        for (int i = l.length - 1; i >= 0; i--) {
            if (i != l.length - 1) {
                System.out.print(", ");
            }
            System.out.print(l[i]);
        }

        System.out.println();


        double[] o = {1.57, 7.654, 9.986};

        for (int p = o.length - 1; p>= 0; p--) {
            if (p != o.length - 1) {
                System.out.print(", ");
            }
            System.out.print(o[p]);
        }

        System.out.println();

        String[] u = {"one", "two", "three"};

        for (int k = u.length - 1; k>= 0; k--) {
            if (k != u.length - 1) {
                System.out.print(", ");
            }
            System.out.print(u[k]);
        }

        System.out.println();
        System.out.println("Task 4");
        System.out.println();
        int[] y = {1, 2, 3};

        for ( int j = 0; j < y.length; j++){
            if ( y[j] % 2 != 0) {
                y[j]++;


            }
        }
for (int j = 0; j < y.length; j++){
    if (j !=0){
        System.out.print(", ");
    }
    System.out.print(y[j]);
}
        System.out.println();
    }
//k
}

