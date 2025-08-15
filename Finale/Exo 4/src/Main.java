public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Prince prince=new Prince();
        double dis=prince.entrer_double("enter la distance");
        int age= prince.entrer_int("Entrer votre age");
        String jour= prince.entrer_string("Entrer le jour");

        billet boss=new billet(dis,age,jour);

        boss.calculer_prix();
    }
}