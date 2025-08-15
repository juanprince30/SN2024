import java.util.ArrayList;
import java.util.Arrays;

public class alimentation {
    public ArrayList<article> articles=new ArrayList<>();
    int sommeTotal=0;
    int sommeRemis=0;


    public alimentation(){

    }

    public void add_article(){
        Prince prince=new Prince();
        String nom=prince.entrer_string("Entrer le nom de l'article :");
        int qte=prince.entrer_int_positif("Entrer la quantite de l'article achete: ");
        int prix=prince.entrer_int_positif("Entrer le prix de l'article achete");
        article articles=new article(nom,prix,qte);
        this.articles.add(articles);
    }

    public void list_articles(){
        for(article arti: articles){
            System.out.println("nom: "+arti.nom+" quantite: "+arti.quantite+" prix: "+arti.prix+" Montant Total: "+ arti.prix*arti.quantite);
        }
        System.out.println("Montant Totals des articles: "+this.sommeTotal);
        System.out.println("Somme remis: "+this.sommeRemis);
        System.out.println("Somme restante: "+(this.sommeRemis-this.sommeTotal));
    }

    public int sommes_article(){
        for (article arti: articles){
            this.sommeTotal=this.sommeTotal+(arti.prix*arti.quantite);
        }
        return this.sommeTotal;
    }

    public void montant_donne(int montant_remis){
        this.sommeRemis=montant_remis;
    }
}
