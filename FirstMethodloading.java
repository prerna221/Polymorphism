public class FirstMethodloading{
    int sum;
    int mul;
    public int calculator(int a,int b){
        sum=a+b;
        System.out.println("The sum is "+sum);
        return sum;   
    }
    public int calculator(int x,int y,int z){
        mul=x*y*z;
        System.out.println("The multiply is "+mul);
        return mul;
    }
    public static void main(String[]args){
        FirstMethodloading f1=new FirstMethodloading();
         f1.calculator(2,3);
        f1.calculator(2,5,7);

    }
}