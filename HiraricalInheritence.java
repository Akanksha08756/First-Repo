
    class Shape{
    public void area(){

    }

}
class Triangle extends Shape{
    public void area(int l,int h){
        System.out.println(1/2*l*h);
    }
}
class circle extends Shape{


    public void area(int r){
        System.out.println((3.14)*r*r);
    }
}
public class HiraricalInheritence{
    public static void main(String[]args){
        Triangle t1=new Triangle();
        t1.area(10,8);
    

    }

}
    

