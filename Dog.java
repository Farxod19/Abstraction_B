import java.util.Scanner;

public class Dog extends Animal{
    public Dog(String name){
        super(name);
    }

    @Override
    public void sound(){
        System.out.println( getName() + " deydi: Bow bow");
    }
    
}
