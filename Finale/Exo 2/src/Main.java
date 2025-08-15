public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Prince prince=new Prince();
        notes n=new notes();
        int choix=0;
        do{
            System.out.println("Ajouttons une notes");
            n.add_notes();
            System.out.println("Voulez vous continuer ou fini?");
            choix=prince.entrer_int("0: Finir \t 9: Continuer");
        }
        while (choix!=0);
        n.moyenne_note();
        n.mediane();
        n.mode();
        n.pourcentage();
        n.cinq();
    }
}