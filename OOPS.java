import java.awt.geom.Ellipse2D;
import java.net.BindException;

public class OOPS{
    public static void main(String[] args) {
        //Use Pen class
//        Pen p1 = new Pen(); //created a Pen object called p1
//        p1.setColor("Red");
//        System.out.println(p1.getColor());
//        p1.setTip(8);
//        System.out.println(p1.getTip());

//        Student s1 = new Student("Vedant Hage", 53);
//        System.out.println(s1.name);
//        System.out.println(s1.roll);
//
//        Student s2 = new Student();
//
//        Student s3 = new Student("Shradha Khapra");
//        System.out.println(s3.name);

//        Student s1 = new Student();
//        s1.name = "Vedant";
//        s1.roll = 435;
//        s1.password = "abcdef";
//        s1.marks[0] = 100;
//        s1.marks[1] = 90;
//        s1.marks[2] = 80;
//
//        Student s2 = new Student(s1);  //copy
//        s2.password = "xyz";
//        s1.marks[0] = 90;
//        s1.marks[1] = 80;
//        s1.marks[2] = 70;
//
//        for(int i=0; i<3; i++){
//            System.out.println(s2.marks[i]);
//        }

//        Bird b = new Bird();
//        b.eat();
//        b.breathe();
//        b.color = "blue";
//        System.out.println(b.color);

//        Human h = new Human();
//        h.walks();
//        h.eat();
//        h.breathe();
//        h.color = "Skin";
//        System.out.println(h.color);

//        Calculator calc = new Calculator();
//        System.out.println(calc.sum(3,5));
//        System.out.println(calc.sum(3.2f,5.6f));
//        System.out.println(calc.sum(2,4,6));

//        Deer d = new Deer();
//        d.eat(); //calling eat() of Deer class
//        Animal a = new Animal();
//        a.eat(); //calling eat() of Animal class

//        Horse h1 = new Horse();
//        h1.eat();
//        h1.walk();
//        System.out.println(h1.color);
//
//        Chicken c1 = new Chicken();
//        c1.eat();
//        c1.walk();
//        System.out.println(c1.color);

//        Mustang myHorse = new Mustang();

//        Queen q = new Queen();
//        q.moves();
//
//        Bear b = new Bear();
//        b.eatMeat();
//        b.eatGrass();

//        Student s1 = new Student();
//        s1.schoolName = "Alphonsa High School";
//        System.out.println(s1.schoolName);
//
//        Student s2 = new Student();
//        s2.schoolName = "ABC";
//        System.out.println(s2.schoolName);
//        System.out.println(s1.schoolName);
//
//        Student s3 = new Student();
//        System.out.println(s3.schoolName);

//        Horse h  = new Horse();
//        System.out.println(h.color );

//        Temp t = new Temp();

//        Vehicle obj1 = new Car();  //Vehicle reference is given and car object is created
//        obj1.print1();
//
//        Vehicle obj2 = new Vehicle(); //Vehicle reference is given and its own object is created
//        obj2.print();

//        System.out.println(Book.count);
//         Book b1 = new Book(150);
//         Book b2 = new Book(250);
//        System.out.println(Book.count);
//
//        Test t = new Test();
//        t.set_marks(98);
//        System.out.println(Test.marks);
//
//        Test1 t1 = new Test1();
//        t1.changeB();
//        System.out.println(Test1.a + Test1.b);

//        Complex c = new Complex(4,5);
//        Complex d = new Complex(9,4);
//
//        Complex e = Complex.add(c,d);
//        Complex f = Complex.diff(c,d);
//        Complex g = Complex.prod(c,d);
//
//        e.printComplex();
//        f.printComplex();
//        g.printComplex();

    }
}

//class Pen{
//    //properties
//    private String color;
//    private int tip;
//
//    //Getters --> for getting the value
//    String getColor(){
//        return this.color;
//    }
//
//    int getTip(){
//        return this.tip;
//    }
//
//    //Setters --> for setting or modifying the value;
//    void setColor(String color){
//        this.color = color;
//    }
//
//    void setTip(int tip){
//        this.tip = tip;
//    }
//}
//
//class Student{
//    String name;
//    int roll;
//    String password;
//    int marks[];
//
//    //shallow copy constructor
////    Student(Student s1){
////        marks = new int[3];
////        this.name = s1.name;
////        this.roll = s1.roll;
////        this.marks = s1.marks;
////    }
//
//    //deep copy constructor
//    Student(Student s1) {
//        marks = new int[3];
//        this.name = s1.name;
//        this.roll = s1.roll;
//
//        for(int i=0; i< marks.length; i++){
//            this.marks[i] = s1.marks[i];
//        }
//    }
//    //Parameterized Constructor
//    Student(String name, int roll){
//        marks = new int[3];
//        this.name = name;
//        this.roll = roll;
//    }
//
//    //Non-parameterized Constructor
//    Student(){
//        marks = new int[3];
//        System.out.println("Constructor is called...");
//    }
//
//    Student(String name){
//        marks = new int[3];
//        this.name = name;
//    }
//}


//Base class or Superclass or Parent
//class Animal{
//    String color;
//
//    void eat(){
//        System.out.println("Eats");
//    }
//
//    void breathe(){
//        System.out.println("Breathes");
//    }
//}

////Derived class
//class Mammal extends Animal{
//    int legs;  //can be used eat(), breathe(), color + legs
//}
//
////Derived class
//class Dog extends Mammal{
//    String breed;  //can be used eat(), breathe(), color + legs + breed
//}

//class Fish extends Animal{
//    void swim(){
//        System.out.println("Swims");
//    }
//}
//
//class Bird extends Animal{
//    void fly(){
//        System.out.println("Flies");
//    }
//}
//
//class Mammal extends Animal{
//    void walks(){
//        System.out.println("Walks");
//    }
//}
//
//class Tuna extends Fish{
//    int tail;
//}
//
//class Shark extends Fish{
//    int teeth;
//}
//
//class Dog extends Mammal{
//
//}
//
//class Cat extends Mammal{
//
//}
//
//class Human extends Mammal{
//
//}
//
//class Peacock extends Bird{
//    int feathers;
//}

//class Calculator{
//    int sum(int a, int b){
//        return a+b;
//    }
//
//    float sum(float a, float b){
//        return a+b;
//    }
//
//    int sum(int a, int b, int c){
//        return a+b+c;
//    }
//}

//class Animal{
//    void eat(){
//        System.out.println("Eat anything");
//    }
//}
//
//class Deer extends Animal{
//    void eat(){
//        System.out.println("Eats grass");
//    }
//}

//abstract class Animal{
//    String color;
//
//    Animal(){
//        System.out.println("Animal constructor called");
//    }
//    void eat(){
//        System.out.println("Animal eats");
//    }
//
//    abstract void walk();  //only giving idea not implementation
//}
//
//class Horse extends Animal{
//    Horse(){
//        System.out.println("Horse constructor called");
//    }
//    void changeColor(){
//        color = "Dark Brown";
//    }
//    void walk(){
//        System.out.println("Walks on 4 legs");
//    }
//}
//
//class Mustang extends Horse{
//    Mustang(){
//        System.out.println("Mustang constructor called");
//    }
//}
//class Chicken extends Animal{
//    void changeColor(){
//        color = "Yellow";
//    }
//    void walk(){
//        System.out.println("Walks on 2 legs");
//    }
//}

//interface ChessPlayer{
//    void moves();//by default -> public, abstract and without implementation
//}
//
//class Queen implements ChessPlayer{
//    public void moves(){
//        System.out.println("up, down, left, right, diagonal (in all 4 directions)");
//    }
//}
//
//class Rook implements ChessPlayer{
//    public void moves(){
//        System.out.println("up, down, left, right");
//    }
//}
//
//class King implements ChessPlayer{
//    public void moves(){
//        System.out.println("up, down, left, right, diagonal (by 1 step)");
//    }
//}
//
//interface Herbivore{
//    void eatGrass();
//}
//
//interface Carnivore{
//    void eatMeat();
//}
//
//class Bear implements Herbivore,Carnivore{
//    public void eatGrass(){
//        System.out.println("Eating grass means herbivore");
//    }
//
//    public void eatMeat(){
//        System.out.println("Eating meat means carnivore");
//    }
//}

//class Student{
//    static int returnPercentage(int phy, int chem, int math){
//        return (math + phy + chem)/3;
//    }
//    //properties
//    String name;
//    int roll;
//    static String schoolName;
//
//    //functions
//    void setName(String name){
//        this.name = name;
//    }
//
//    String getName() {
//        return this.name;
//    }
//}

//class Animal {
//    String color;
//    Animal(){
//        System.out.println("Animal constructor is called");
//    }
//}
//
//class Horse extends Animal{
//    Horse(){
//        super.color = "Brown";
//        System.out.println("Horse constructor is called");
//        super.color = "Black";
//    }
//
//}

class Temp{
    Temp(){
        this(5);
        System.out.println("default constructor");
    }

    Temp(int x){
        this(6,16);
        System.out.println(x);
    }

    Temp(int x, int y){
        System.out.println(x*y);
    }
}

//class Vehicle{
//    void print(){
//        System.out.println("Base class(Vehicle)");
//    }
//}
//
//class Car extends Vehicle{
//    void print1(){
//        System.out.println("Derived class(Car)");
//    }
//}

class Book{
    int price;
    static int count;

    public Book(int price){
        this.price = price;
        count++;
    }
}

class Test{
    static int marks;
    void set_marks(int marks){
        this.marks = marks;
    }
}

class Test1 {
    static int a=10;
    static int b;
    static void changeB(){
        b = a*3;
    }
}

class Complex{
    int real;
    int imag;
    public Complex(int real, int imag){
        this.real = real;
        this.imag = imag;
    }

    //functions
    public static Complex add(Complex a, Complex b){
        return new Complex((a.real + b.real), (a.imag + b.imag));
    }

    public static Complex diff(Complex a, Complex b){
        return new Complex((a.real - b.real), (a.imag - b.imag));
    }

    public static Complex prod(Complex a, Complex b){
        return new Complex(((a.real * b.real) - (a.imag * b.imag)), ((a.real * b.imag) + (a.imag * b.real)));
    }

    public void printComplex(){
        if(real == 0 && imag != 0){
            System.out.println(imag + "i");
        }
        else if(imag == 0 && real != 0){
            System.out.println(real);
        }
        else{
            System.out.println(real + "+" + imag + "i");
        }
    }
}

