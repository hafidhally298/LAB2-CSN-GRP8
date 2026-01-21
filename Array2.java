
import java.util.Arrays;
public class Array2 {
    public static void main(String[] args) {
        int[][] Matrix = {{10,20,30},{40,50,60}};
          System.out.println("Element at row 0, column 1 is " + Matrix[0][1]);
          System.out.println("Element at row 1, column 2 is " + Matrix[1][2]);

        Matrix[0][1] = 25;  // Change element 20 to 25
          System.out.println(Matrix[0][0] + " " + Matrix[0][1] + " " + Matrix[0][2]);
          System.out.println(Matrix[1][0] + " " + Matrix[1][1] + " " + Matrix[1][2]);

    }
}