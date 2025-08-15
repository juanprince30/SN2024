import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class trajets {
    public ArrayList<point> trajet=new ArrayList<>();
    public ArrayList<Double> distance=new ArrayList<>();
    public ArrayList<point> trajet_final=new ArrayList<>();

    public trajets(){
        System.out.println("Bonjour!");
        Prince prince=new Prince();
        int choix=0;
        int co=0;
        do{
            int abs=prince.entrer_int("Ajouttons l'absisse de l'adreese du point "+co);
            int ord=prince.entrer_int("Ajouttons l'absisse de l'ordonne du point "+co);
            point p=new point(abs, ord);
            this.trajet.add(p);
            System.out.println("Voulez vous continuer ou fini?");
            choix=prince.entrer_int("0: Finir \t 9: Continuer");
            co++;
        }
        while (choix!=0);
    }

    public double dist(int a, int c, int b, int d){
        int ba=(b-a);
        int dc=d-c;
        int l=((ba*ba)+(dc*dc));
        return Math.sqrt(l);
    }

    public point calcul_dist(int index, point o){
        int i=0;
        if(index==-1){
            ArrayList<Double> dis= new ArrayList<>();
            for(point t:trajet){
                double dista=dist(0,0,t.abscise,t.ordonnee);
                dis.add(dista);
            }
            Double max=Collections.max(dis);
            i=dis.indexOf(max);
        }else{
            trajet.remove(index);
            ArrayList<Double> dis= new ArrayList<>();
            for(point t:trajet){
                double dista=dist(o.abscise,o.ordonnee,t.abscise,t.ordonnee);
                dis.add(dista);
            }
            Double max=Collections.max(dis);
            i=dis.indexOf(max);
        }
        return trajet.get(i);
    }

    public void trajet(){
        point p=new point(0,0 );
        for(int i=-1; i<(trajet.size());i++){
            if(i!=-1){
                p=calcul_dist(trajet.indexOf(trajet_final.get(i)),trajet_final.get(i));
            }
            else{
                p=calcul_dist(-1,new point(0,0));
            }
            trajet_final.add(p);
        }
    }

    public void afficher_trajet_final(){
        System.out.println("");
        System.out.print("Sortie: [(0,0), ");
        for(point a: trajet_final){
            System.out.print("("+a.abscise+","+a.ordonnee+"), ");
        }
        System.out.print("]");
    }
}
