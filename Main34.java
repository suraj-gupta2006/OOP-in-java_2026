

interface Flyable {
    void fly();

}

 interface Swimmable{
    void swim();
}

class Duck implements Flyable, Swimmable{
    @Override
   public void fly(){
        System.out.println("Duck is flying.");
    }
    @Override
    public void swim() {
        System.out.println("Duck is swimming.");
    }
}
class Main34{
    static void main() {
        Duck d = new Duck();
        System.out.println("Puskar Gurung");
        d.fly();
        d.swim();
    }
}