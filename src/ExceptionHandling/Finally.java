package ExceptionHandling;
//finally block after the try catch block
//the finally block is always executed whether there is an exception inside the try block or not
//exception yeu nahi yeu tyala finally block execute honar mhanje honar;



public class Finally {
    public static void main(String[] args) {
        int[] a = new int[5];
        try{
            System.out.println(a[3]);
        }catch (Exception e){
            System.out.println("Handle Execution");
        }finally{
            System.out.println("I Am always be executed");
        }
    }
}
