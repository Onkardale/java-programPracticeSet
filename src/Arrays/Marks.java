package Arrays;

public class Marks {
    public static void main(String[] args) {
        int[] marks = new int[10];
        marks [0] = 7;
        marks [1] = 197;
        marks [2] = 57;
        marks [3] = 67;
        marks [4] = 55;
        marks [5] = 66;
        marks [6] = 78;
        marks [7] = 970;
        marks [8] = 557;
        marks [9] = 37;
        try{
        for (int i = 0; i < marks.length +1; i++) {
//            if (marks[i] % 3 == 0) {
//                System.out.println("It is divided by: " + i);
//            }
            System.out.println(marks[i]);
        }
        } catch (Exception e) {
            System.out.println("Ghe Samjun");
        }
    }
}
