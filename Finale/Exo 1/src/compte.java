import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;

public class compte {
    public String nom;
    public String prenom;
    public int numero;
    public int solde;
    public ArrayList<String> historique=new ArrayList<>();
    Instant now=Instant.now();

    public compte(String nom, String prenom, int numero, int solde){
      this.nom=nom;
      this.prenom=prenom;
      this.numero=numero;
      this.solde=solde;
    }

    public void faire_depot(){
        Prince prince =new Prince();
        int depot=prince.entrer_int("Entrer le montant du depot");
        this.solde=this.solde+depot;
        System.out.println("Depot effectue avec succes");
        this.historique.add("Depot de "+depot+" effectuer le "+ Date.from(now)+ " le solde restant est de "+this.solde);
    }

    public void faire_retrait(){
        Prince prince=new Prince();
        int retrait=prince.entrer_int("Entrer le Montant du retrait");
        if(this.solde>=retrait){
            this.solde=this.solde-retrait;
            System.out.println("Retrait effectue avec succes");
            this.historique.add("retreit de "+retrait+" effectuer le "+ Date.from(now)+ " le solde restant est de "+this.solde);
        }
        else{
            System.out.println("CoMpte inssuffisant");
        }
    }

    public void consulter_compte(){
        System.out.println("Votre compte est de :"+this.solde);
        this.historique.add("Vous avez consulter votre solde le "+ Date.from(now)+ " le solde restant est de "+this.solde);
    }

    public void faire_transfert(){
        Prince prince=new Prince();
        int transfer=prince.entrer_int("Entrer le Montant du transfert");
        int frais= transfer/100;
        if(this.solde>=(transfer+frais)){
            this.solde=this.solde-(transfer+frais);
            System.out.println("Transfert effectue avec succes");
            this.historique.add("Transfert de "+transfer+" effectuer le "+ Date.from(now)+ " le solde restant est de "+this.solde);
        }
        else{
            System.out.println("CoMpte inssuffisant");
        }
    }

    public void afficher_historique(){
        System.out.println("Votre historique est :");
        for (String histo : this.historique){
            System.out.println(histo);
        }
    }
}
