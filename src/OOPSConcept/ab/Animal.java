package OOPSConcept.ab;

 interface Animall {
    void sound();   // abstract method
}
class  Dog implements  Animall{
    public void sound(){
        System.out.println("Dog  barks");
    }

}
 class Cat implements  Animall{
    public void sound(){
        System.out.println("cat meows");
    }
        }
        public class Animal {
            public static void main(String[] args) {
                Animall a1 = new Dog();
                Animall a2 = new Cat();

                a1.sound();
                a2.sound();

            }
        }
