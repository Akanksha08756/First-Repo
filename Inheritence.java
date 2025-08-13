 class Shape{
    String color;
}
class Triangle extends Shape{
    public static void Trianglecolor(String color){
        System.out.println("color:"+color);


    }

}
public class Inheritence {
    public static void main(String[] args) {
        // Triangle t1=new Triangle();
        // Shape s1=new Shape();
        Shape s1=new Triangle();
        // t1.Trianglecolor("blue");

        // t1.color="red";
        s1.color="red";
        System.out.println("red");

    }
}
    

