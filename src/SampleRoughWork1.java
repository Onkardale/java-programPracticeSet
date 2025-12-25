public class SampleRoughWork1 {
    public static void main(String[] args) {
        int num = 7;
        for (int i = 1; i < num; i++) {

            for (int j = 1; j <num -i ; j++) {
                System.out.print("  ");
            }
            for (int k = 1; k < i ; k++) {
                System.out.print("* ");
            }
            System.out.println();

        }

        for (int i = 0; i < num; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" * ");
            }
            System.out.println();

        }





    }
}

