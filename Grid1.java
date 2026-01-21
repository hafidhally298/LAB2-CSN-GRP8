import java.util.Arrays;
public class Grid1 {
    public static void main(String[] args) {
        int [][] Grid={{1,2,3},{4,5,6},};
        System.out.println("center value: " + Grid[1][1]);
        System.out.println("corner value: " + Grid[0][0]);
        System.out.println("corner value: " + Grid[0][2]);
        System.out.println("corner value: " + Grid[1][0]);
        System.out.println("corner value: " + Grid[1][2]);
        Grid[1][1]=99;
        System.out.println("Bottom right number "+ Grid[1][1]);
        System.out.println( Grid[0][0] + " " + Grid[0][1]+" "+ Grid[0][2]);
        System.out.println( Grid[1][0] + " " + Grid[1][1]+" "+ Grid[1][2]);








    }


}

