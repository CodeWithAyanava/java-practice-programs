package Inheritance.Multilevel_Inheritance;

class Animal{
    public void eat(){
        System.out.println("The animal is eating");
    }
    public void jump(){
        System.out.println("The animal is jumping");
    }
}
class Dog extends Animal {
    public void bark(){
        System.out.println("The dog is barking");
    }
}
class Puppy extends Dog {
    public void sleep(){
        System.out.println("The puppy is sleeping");
    }
}
public class Multilevel_Inheritance {
    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat();
        p.jump();
        p.bark();
        p.sleep();
    }
}
