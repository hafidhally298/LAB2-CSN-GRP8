import java.util.Arrays;
public class Array6 {
    public static void main(String[] args) {
        int[][] cube = {{1, 2,}, {3, 4}, {5, 6}};
        System.out.println("element 6 is: " + cube[2][1]);
        cube[1][1] = 40;
        System.out.println("replaced 4 is " + cube[1][1]);
        System.out.println(cube[0][0] + " " + cube[0][1]);


    }
}