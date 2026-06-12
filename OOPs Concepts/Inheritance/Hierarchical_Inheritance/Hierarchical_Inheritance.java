package Inheritance.Hierarchical_Inheritance;

class Animal{
    public void eat(){
        System.out.println("The animal is eating");
    }
    public void jump(){
        System.out.println("The animal is jumping");
    }
}
class Dog extends Animal{
    public void bark(){
        System.out.println("The dog is barking");
    }
}
class Cat extends Animal{
    public void meow(){
        System.out.println("The cat is meowing");
    }
}
public class Hierarchical_Inheritance {
    public static void main(String[] args) {
        Cat c = new Cat();
        Dog d = new Dog();

        c.eat();
        c.jump();
        c.meow();
        d.eat();
        d.jump();
        d.bark();
    }
}
