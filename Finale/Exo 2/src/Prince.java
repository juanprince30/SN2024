import java.util.InputMismatchException;
import java.util.Scanner;

public class Prince {
    public Prince(){

    }

    public int entrer_int(String message){
        Scanner sc=new Scanner(System.in);
        boolean is_valid=false;
        int n=0;
        while (!is_valid){
            try{

                System.out.println(message);
                n= sc.nextInt();
                sc.nextLine();

                is_valid=true;

            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Entier invalide entrer un nombre valide");
            }
        }

        return n;
    }

    public int entrer_int_positif(String message){
        Scanner sc=new Scanner(System.in);
        boolean is_valid=false;
        int n=0;
        while (!is_valid){
            try{

                System.out.println(message);
                n= sc.nextInt();
                sc.nextLine();
                if(n>=0){
                    is_valid=true;
                }

            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Entier invalide entrer un nombre valide");
            }
        }

        return n;
    }

    public double entrer_double(String message){
        Scanner sc=new Scanner(System.in);
        boolean is_valid=false;
        double n=0;
        while (!is_valid){
            try{

                System.out.println(message);
                n= sc.nextDouble();
                sc.nextLine();

                is_valid=true;

            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Entier invalide entrer un nombre valide");
            }
        }

        return n;
    }

    public String entrer_string(String message){
        Scanner sc=new Scanner(System.in);
        String mot="";
        while(mot.isEmpty()){
            System.out.println(message);
            mot=sc.nextLine();
        }
        return mot;
    }
}