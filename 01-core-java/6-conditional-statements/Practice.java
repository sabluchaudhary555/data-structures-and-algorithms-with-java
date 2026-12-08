import java.sql.SQLOutput;
import java.util.Scanner;
public class Practice{
    static void main(String[]args){


        Scanner sc = new Scanner(System.in);
        System.out.println("Entre Your Age");
        int age = sc.nextInt();

        if(age>18 ){
            System.out.println("Elligible to vote");
        }else{
            System.out.println("Next time");
        }


    }
}