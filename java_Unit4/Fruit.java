package Unit4;

public class Fruit {
    void eat(){
        System.out.println("Eating Something...");
    }
}
class Apple extends Fruit{
    void eat(){
        super.eat(); System.out.println("Crunchy Apple!");
    }
}
class Orange extends Fruit{
    void eat(){
       super.eat(); System.out.println("Orange is Good.");
    }
}
class Main{
    static void main() {
        System.out.println("Puskar Gurung");
      Apple a = new Apple();
      Orange o = new Orange();
      a.eat();
      o.eat();
    }
}
