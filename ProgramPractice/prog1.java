package ProgramPractice;
class Triangle{
    float base,height;
    void area(){
        System.out.println("Area; " + (base*height)/2);
    }
}
public class prog1 {
    public static void main(String[] args) {
        Triangle t1= new Triangle();
        t1.base=6;
        t1.height=7;
        t1.area();

    }
}
