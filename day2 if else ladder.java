import java.io.*;
import java.util.*;
class movie{
public static void main(String [] args){
int ticket_price=250;
int discount_amt=0,total_amt=0;
Scanner sc=new Scanner(System.in);
System.out.println("Enter the name");
String name=sc.next();
System.out.println("Enter the Age:");
int age=sc.nextInt();
if(age>0){
if(age<=5){
System.out.println("Ticket for free");
}
else if(age>=6 && age<=12){
discount_amt=(ticket_price/100)*50;
total_amt=ticket_price-discount_amt;
}
else if(age>=13 && age<=17){
discount_amt=(ticket_price/100)*25;
total_amt=ticket_price-discount_amt;
}
else if(age>=18 && age<=59){
total_amt=ticket_price;
}
else if(age>=60){
discount_amt=(ticket_price/100)*40;
total_amt=ticket_price-discount_amt;
}
else{
System.out.println("Invalid");
}
System.out.println("Ticket price:"+ticket_price);
System.out.println("discount Amount:"+discount_amt);
System.out.println("Total Amount:"+total_amt);
}
else{
System.out.println("Age must be greater than 0");
}
}
}
