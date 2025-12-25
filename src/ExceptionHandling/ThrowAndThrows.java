package ExceptionHandling;

public class ThrowAndThrows {
    public static void main(String[] args) {
        int a[] = new int[5];
        try {
            getNumberFromArray(a);
        }catch(Exception e){
            System.out.println();
        }

    }
    //Throws
    //it means he exception la throw karu shaktay ethe exception yeu shaktoy
     static int getNumberFromArray(int a[]) throws  ArithmeticException{
        return a[8];
     }
}
