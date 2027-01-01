package Unit4;

class Animal {
    void sound() { System.out.println("Animal makes sound"); }
}
class Dog extends Animal {
    @Override
    void sound() { System.out.println("Bark"); }
}
class Cat extends Animal {
    @Override
    void sound() { System.out.println("Meow"); }
}

public class OverridingDemo {
    public static void main(String[] args) {
        Animal a;
        a = new Dog();
        System.out.println("Puskar Gurung");
        a.sound(); // Dog's sound
        a = new Cat();
        a.sound(); // Cat's sound
    }
}
