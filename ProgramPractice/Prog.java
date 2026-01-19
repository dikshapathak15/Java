package ProgramPractice;
 class Box{
    float length, breadth;

    float area() {
        return (length * breadth);
    }
}

public class Prog{
    public static void main(String[] args) {
        Box b1 = new Box();
        b1.length = 5;
        b1.breadth = 7;
        System.out.println("Area: " + b1.area());
    }
}

