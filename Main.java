import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Animal MyDog = new Dog("Tuzik");
        Animal MyDuck = new Duck("G'ozvoy");
        Animal MyCat = new Cat("Baraqvoy");

        MyDog.sound();
        MyDuck.sound();
        MyCat.sound();
    }
    
}
