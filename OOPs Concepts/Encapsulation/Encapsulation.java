package Encapsulation;

class Person {
    private String name;
    private int age;

    public void setDetails(String n, int a) {            //Setter Method
        name = n;
        age = a;
    }

    public String getName() {                           // Getter Method
        return name;
    }

    public int getAge() {                               // Getter Method
        return age;
    }

    public void display() {
        System.out.println("Name is " + name);
        System.out.println("Age is " + age);
    }
}
class Encapsulation {
    public static void main(String[] args) {
        Person person = new Person();
        person.setDetails("John", 18);
        person.display();

        System.out.println("Name using Getter Method is " + person.getName());
        System.out.println("Age using Getter Method is " + person.getAge());
    }
}