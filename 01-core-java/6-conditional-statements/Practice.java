import java.sql.SQLOutput;
import java.util.Scanner;
public class Practice{
    static void main(String[]args){


        int marks = 80;
        if(marks>=50){
            if(marks>=90){
                System.out.println("Grade A");
            }else if(marks>=80){
                System.out.println("Grade B");
            }else{
                System.out.println("Grade C");
            }
        }else{
            System.out.println("Failed");
        }






    }
}