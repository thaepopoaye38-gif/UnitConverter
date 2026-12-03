package main;
import java.util.Scanner;

public class Unitconverter{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        char repeat='y';
        do{
    System.out.print("=======UNIT CONVERTER======== \n");
    System.out.print("1.Celsius to Fahrenheit \n"+
                    "2.Fahrenheit to Celsius\n"+
                    "3.Kilometer to Mile \n"+
                    "4.Mile to kilometer \n"+
                    "5.Meter to Centimeter\n"+
                    "6.kilogram to Pound\n"+
                    "7.Hour to Minute:\n"+
                    "8.Minute to Second\n"+
                    "0.Exit\n");
    System.out.print("Enter your choice:");
    int ch=sc.nextInt();
    switch(ch){
        case 1: {
                    System.out.println("Enter Celsius:");
                    float celsius=sc.nextFloat();
                    celsiusToFahrenheit(celsius);//function call
                }
                break;
        case 2:{
                  System.out.println("Enter Fahrenheit:");
                  float fahrenheit=sc.nextFloat();
                  fahrenheitToCelsius(fahrenheit);//function call
               }
               break;
        case 3:{
                System.out.println("Enter Kilometer:");
                float kilometer=sc.nextFloat();
                kmToMile(kilometer);//function call
              }
              break;
        case 4:{
                System.out.println("Enter Mile:");
                float mile=sc.nextFloat();
                mileToKm(mile);//function call
               }
               break;
        case 5:{
                System.out.println("Enter Meter:");
                float  meter=sc.nextFloat();
                meterToCm(meter);//function call
               }
               break;
        case 6:{
                System.out.println("Enter Kilogram");
                float kg=sc.nextFloat();
                kgToPound(kg);//function call
               }
               break;
        case 7:{
                System.out.println("Enter Hour:");
                float hour=sc.nextFloat();
                hourToMinute(hour);//function call
               }
               break;
        case 8:{
                System.out.println("Enter Minute:");
                float minutes=sc.nextFloat();
                minuteToSecond(minutes);//function call
              }
              break;
        case 0:{
              System.out.print("Exit!"+"Bye Bye.");
              repeat='n';
              }break;
        default:
                {
                System.out.println("Invalid choice!");
                }
            break;
            }
            if(ch!=0){
                System.out.println("Do you want to do anymore?");
                repeat=sc.next().charAt(0);
            }
        }while(repeat=='y');
        sc.close();
    }
    //Calculate Celsus Function
    public static void celsiusToFahrenheit(float c){
        float result=(c*9/5)+32;
        System.out.println("Result:  "+result +"  Fahrenheit");
    }
    //Calculate Fahrenheit Function
    public static void fahrenheitToCelsius(float f){
        float result=(f-32)*5/9;
        float rounded=Math.round(result*100.0f)/100.0f;
        System.out.println("Result: "+rounded+" Celsius");
    }
    public static void kmToMile(float km){
        float result=Math.round(km*0.621371f*100.0f)/100.0f;
        System.out.println("Result: "+result+" Mile");
    }
    public static void mileToKm(float mi){
        float result=Math.round(mi*1.60934f*100.0f)/100.0f;
        System.out.println("Result: "+result +" Kilometer");
    }
    public  static void meterToCm(float m){
        float result=m*100;
        System.out.println("Result: "+result+" Centimeter");
    }
    public static  void kgToPound(float kg){
        float result=Math.round(kg*2.20462f*100.0f)/100.0f;
        System.out.println("Result: "+result+" Pound");
    }
    public static void hourToMinute(float h){
        float result=h*60;
        System.out.println("Result: "+result+ " minutes");
    }
    public static void minuteToSecond(float minute){
        float result=minute*60;
        System.out.println("Result: "+result+" seconds");
    }
}
