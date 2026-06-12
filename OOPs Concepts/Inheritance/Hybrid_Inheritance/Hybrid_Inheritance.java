package Inheritance.Hybrid_Inheritance;

class Animal {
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
class Puppy extends Dog{
    public void sleep(){
        System.out.println("The puppy is sleeping");
    }
}
class Cat extends Animal{
    public void meow(){
        System.out.println("The cat is meowing");
    }
}
public class Hybrid_Inheritance {
    public static void main(String[] args) {
        Puppy puppy = new Puppy();
        Cat cat = new Cat();
        puppy.eat();
        puppy.jump();
        puppy.bark();
        puppy.sleep();
        cat.eat();
        cat.jump();
        cat.meow();
    }
}