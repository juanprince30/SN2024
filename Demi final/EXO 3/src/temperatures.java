import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class temperatures {
    ArrayList<Double> temperature_semaine=new ArrayList<>();
    ArrayList<String> jour=new ArrayList<>(Arrays.asList("Lundi","Mardi","Mercredi","Jeudi","Vendredi","Samedi", "Dimanche"));

    public temperatures(){

    }
    public void add_temperature(){
        Prince prince=new Prince();
        for(int i=0; i<7;i++){
            Double temp=prince.entrer_double("Entrer la temperature pour le jour "+jour.get(i));
            this.temperature_semaine.add(temp);
        }
    }

    public void moyenne_temp(){
        double moyenne=0;
        double total=0;
        int no=0;
        for (double te:temperature_semaine){
            no++;
            total=total+te;
        }
        DecimalFormat dc=new DecimalFormat("#.##");
        moyenne=total/no;
        System.out.println("La moyenne donne: "+dc.format(moyenne)+" oC");
    }

    public void max_temp(){
        double max=Collections.max(this.temperature_semaine);
        int index=this.temperature_semaine.indexOf(max);
        System.out.println("La temperature la plus elevee: "+max+" oC ("+jour.get(index)+")");
    }

    public void min_temp(){
        double min=Collections.min(this.temperature_semaine);
        int index=this.temperature_semaine.indexOf(min);
        System.out.println("La temperature la plus base: "+min+" oC ("+jour.get(index)+")");
    }


}
