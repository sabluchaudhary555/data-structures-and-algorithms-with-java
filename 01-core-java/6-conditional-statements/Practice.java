import java.sql.SQLOutput;
import java.util.Scanner;
public class Practice{
    static void main(String[]args){


        int age =8;
        double weight = 5.0;

        if(age>=18) {
            if (weight >= 50) {
                System.out.println("You are elligible to donate");
            } else {
                System.out.println("Your weight is not 50 at least");
            }
        }else{
            System.out.println("You are not elligible");
        }







    }
}