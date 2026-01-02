import java.util.Scanner;
abstract class employee{
void calculatesalary(){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
}
void cal(int n){
System.out.println(n);
}
}
class fulltimeemployee extends employee{
     System.out.println("Fulltime");
    employee ob1=new employee();
    ob1.cal(n);
}
class parttimeemployee extends employee{
    System.out.println("Parttime");
     employee ob2=new employee();
    ob2.cal(n);
}
class main extends employee{
    public static void main(){
        employee obj=new employee();
        obj.calculatesalary();
    }
}