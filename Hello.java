/*class Hello{
public static void main(String args[]){
for(int i=1;i<=10;i++){
System.out.println(i);
}
}
}
 
*/
//while loop
/*
class Hello{
public static void main(String args[]){
int i=1;
while(i<=10){
System.out.println(i);
i++;
}

}
}
*/

//Do while loop
/*class Hello{
public static void main(String args[]){
int i=10;
do{
System.out.println(i);
i--;
}
while(i>0);
}
}
*/

//polintrome

/*class Hello{
public static void mai(String [] args){
String str="Amma".toLowerCase();
char ch=' ';
for(int i=str.length();i>0;i--){
ch+=charAt(i);
}
if(str.equals(ch)){
System.out.println("polindrome");
}
else{
System.out.println("not poli");
}
}
}

*/

/*import java.io.* ;
import java.util.*;
class Hello{
public static void main(String [] args){
int unitprice=10000;
Scanner sc=new Scanner(System.in);
System.out.println("Enter the quantity in grams:");
int qty=sc.nextInt();
int total=unitprice*qty;
System.out.println("Total Amt:"+total);
}
}
*/

/*import java.io.*;
import java.util.*;
class Hello{
public static void main(String [] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the Eb uint for this month:");
int unit=sc.nextInt();
if(unit<=100){
System.out.println("Free");
}
else if(unit>100 && unit<=200){
int cost=unit*3;
System.out.println(cost);
}
else if(unit>200 && unit<=300){
int cost=unit*5;
System.out.println(cost);
}

}
*/


/*import java.util.*;
class Hello{
public static void main(String [] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the user color");
String user_color=sc.next();
System.out.println("Enter the my favirate color");
String my_color1=sc.next();
String my_color2=sc.next();

if(user_color.equals(my_color1) ||user_color.equals(my_color2)){
System.out.println("Color is matched");
}
else{
System.out.println("Color is not matched");
}
}
}
*/

/*import java.io.*;
import java.util.*;
class Hello{
public static void main(String [] args){
String username="Anbumani";
String password="Anbu@123";
Scanner sc=new Scanner(System.in);
System.out.println("Enter the username");
String my_username=sc.next();
System.out.println("Enter the Passsword");
String my_password=sc.next();
if(username.equals(my_username) && password.equals(my_password)){
System.out.println("Login successfulli");
}
else{
System.out.println("invali");
}
}
}
*/


import java.io.*;
import java.util.*;
class Hello{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the greater than 2 digits number");
int n=sc.nextInt();
int rev=0;
while(n!=0){
int digits=n%10;
rev=rev*10+digits;
n/=10;
}
System.out.println(rev);
}
}






