public class Main {
    public static void main(String[] args) {
        System.out.println("Bonjour!");
        alimentation ali=new alimentation();
        Prince prince=new Prince();
        int choix=5;
        while(choix!=0){
            System.out.println("Ajoutons un article");
            ali.add_article();
            boolean is_valid=false;
            while(!is_valid){
                choix=prince.entrer_int("Voulez vous ajouter un articles?\n 1: OUI \t 0: NON");
                if(choix==1 ||choix==0){
                    is_valid=true;
                }
            }
        }
        int somme=ali.sommes_article();
        System.out.println("La somme des articles donne: "+somme);
        int montant_re=prince.entrer_int("Entrer le montant remis par le client:");
        ali.montant_donne(montant_re);
        if(montant_re>=somme){
            ali.list_articles();
        }
        else{
            System.out.println("Montant remis est insuffisant pour solder les articles pris");
        }

    }
}