public class Main {
    public static void main(String[] args) {
        System.out.println("Bonjour!");
        Prince prince=new Prince();
        Banque lol=new Banque();
        int choix=0;
        do{
            System.out.println("1: Creer un compte");
            System.out.println("2: Faire un depot");
            System.out.println("3: Faire un retrait");
            System.out.println("4: Consulter votre solde");
            System.out.println("5: Faire un transfer");
            System.out.println("6: Afficher historique");
            System.out.println("7: Quitter");
            choix=prince.entrer_int("Que voulez vous faire ?");
            if(choix==1){
                String nom=prince.entrer_string("Entrer votre nom");
                String preno=prince.entrer_string("Entrer votre prenom");
                int nu=lol.prince.size()+1;
                System.out.println(nu);
                compte alice=new compte(nom,preno,nu,0);
                lol.prince.add(alice);
            } else if (choix==2) {
                lol.prince.get(0).faire_depot();
            } else if (choix==3) {
                lol.prince.get(0).faire_retrait();
            } else if (choix==4) {
                lol.prince.get(0).consulter_compte();
            } else if (choix==5) {
                lol.prince.get(0).faire_transfert();
            } else if (choix==6) {
                lol.prince.get(0).afficher_historique();
            } else if (choix==7) {
                break;
            }
            else{
                System.out.println("Entrer invalide choissisez un bon chiffre");
            }
        }while (choix!=7);
        System.out.println("Fermeture");
    }
}