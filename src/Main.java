//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import converter.LengthConverter;
import converter.TemperatureConverter;
import converter.WeightConverter;

import java.sql.SQLOutput;
import java.util.Scanner;
import util.MenuUtil;

public class Main {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int choice;
       do{
           MenuUtil.show();
           choice=sc.nextInt();

       switch(choice) {
           case 1:
               LengthConverter.convert(sc);
               break;
           case 2:
               WeightConverter.convert(sc);
               break;
           case 3:
               TemperatureConverter.convert(sc);
               break;

           default:
           System.out.println("invalid choice !");

       }
        }while(choice!=0);
       sc.close();
    }
}