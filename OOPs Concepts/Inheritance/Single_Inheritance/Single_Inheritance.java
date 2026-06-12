package Inheritance.Single_Inheritance;

class Animal{                                     //Parent/ Base/ Super Class
    public void eat(){
        System.out.println("The animal is eating");
    }
    public void jump(){
        System.out.println("The animal is jumping");
    }
}
class Dog extends Animal{                         //Child/ Derived/ Sub Class
    public void bark(){
        System.out.println("The dog is barking");
    }
}
public class Single_Inheritance {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.jump();
        d.bark();
    }
}