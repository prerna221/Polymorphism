public interface Shape{
    public void draw();
}
//All this class are indepemdent to each other//
//xuttai files garyara gara ni hunxa//
 class Square implements Shape{
    @Override
    public void draw(){
        System.out.println("Draw Square");
    }
 }//Square class yaha end hunxa//
    //we can only make one public class//
     class Triangle implements Shape{
@Override
public void draw(){
    System.out.println("Draw Traingle");
}
     }//Traingle class yaha end hunxa//
//Always run the class which has main method//
//But always compile Shape main class or interface//
class Main{
    //Hamla xutai main class nabanyara mathi existing class ma main method lakhyara object banaya ni hunxa//
    public static void main(String[]args){
        Shape s1=new Square();
        Shape s2=new Triangle();
        s1.draw();
        s2.draw();
    }
}
    
