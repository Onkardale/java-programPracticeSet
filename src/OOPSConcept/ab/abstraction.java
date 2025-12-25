package OOPSConcept.ab;

 abstract class abstraction1 {
    void kutta(){
        System.out.println("yala bahi lagt bhuk");
    }
}
class av{
    void dog(){
        System.out.println("dog is hungry");
    }

}
class av1 extends av {
    void cat(){
        System.out.println("cat is also hun");
    }
}
public class abstraction{
    public static void main(String[] args) {
        abstraction1 ab = new abstraction1(){};
        ab.kutta();
        av1 aa = new av1();
        aa.cat();
        aa.dog();

    }

}

