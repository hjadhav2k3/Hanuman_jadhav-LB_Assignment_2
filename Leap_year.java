import java.util.*;
class Leap_year{
public static void leap(int y){
if(y%4==0 && y%100!=0){
System.out.println("its a leap year");
}else if(y%400==0&&y%100!=0){
System.out.println("Its a Leap year");
}else {
System.out.println("not a leap Year");
}
}
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int y=sc.nextInt();
leap(y);
}
}