import java.util.Scanner;

public class Duck extends Animal{
    public Duck(String name){
        super(name);
    }

    public void sound(){
        System.out.println(getName() + " deydi: Quack quack");
    }
}
