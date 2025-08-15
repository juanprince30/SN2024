import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

public class billet {
    public double dist;
    public int age;
    public String jour;
    public double prix;
    ArrayList<String> jours=new ArrayList<>(Arrays.asList("Lundi","Mardi","Mercredi","Jeudi","Vendredi","Samedi", "Dimanche"));


    public billet(double a, int b, String c){
        dist=a;
        age=b;
        if(jours.contains(c)){
            jour=c;
        }
        else{
            jour="Non valide";
        }
    }

    public void calculer_prix(){
        double p=this.dist*680.35;
        if(dist>100 && dist<300){
            p=p-((p*10)/100);
        } else if (dist>300) {
            p=p-((p*15)/100);
        }

        if(age<18){
            p=p-((p*25)/100);
        }

        if(Objects.equals(jour, "Samedi") || Objects.equals(jour, "Dimanche")){
            p=p-((p*5)/100);
        }

        this.prix=p;
        System.out.println("Le prix de votre Billet est: "+this.prix);
    }


}
