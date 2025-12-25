package OOPSConcept;



class  Add1{
   int  add(int a, int b){
        return a +b;
    }
   int mul(int a , int b){
        return  a * b;
    }
     int sub(int a,int b){
        return a-b;
    }
}
public class Polymorphism {
    public static void main(String[] args) {
        Add1 ad = new Add1();
        System.out.println(ad.add(45,65));
        System.out.println(ad.mul(45,65));
        System.out.println(ad.sub(45,65));

    }

}
