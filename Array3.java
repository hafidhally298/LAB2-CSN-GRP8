public class Array3 {
    public static void main(String[] args) {
        String[][] names = {{"Alice", "Bob"}, {"Carol", "David"}};


        System.out.println(names[0][1]);
        names[1][0] = ("Eve");

        System.out.println(names[1][0]);
        System.out.println(names[0][0] + " " + names[0][1]);
        System.out.println(names[1][0] + " " + names[1][1]);
    }
}

