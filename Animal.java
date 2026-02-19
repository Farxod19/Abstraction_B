import java.util.Scanner;

public abstract class Animal{

    private String name;

    public Animal(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void sound(){
        System.out.println("Hayvon ovoz chiqarish...");
    }

}