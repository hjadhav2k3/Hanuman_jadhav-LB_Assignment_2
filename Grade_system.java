import java.util.*;
class Grade_system{
public static void grade(int m,int s,int h){
int avg=(m+s+h)/3;
System.out.println(avg);
if(avg>=90){
System.out.println("Grade:A");
}else if(avg>=70 && avg<=89){
System.out.println("Grade:B");
}else if(avg>=50&& avg<=69){
System.out.println("Grade:C");
}else if (avg>=30 && avg<=49){
System.out.println("Grade:D");
}else if(avg<=30){
System.out.println("Fail");
}

}
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int m=sc.nextInt();
int s=sc.nextInt();
int h=sc.nextInt();
grade(m,s,h);
}
}