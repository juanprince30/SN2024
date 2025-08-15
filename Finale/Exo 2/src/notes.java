import java.util.ArrayList;
import java.util.Collections;

public class notes {
    public ArrayList<Double> notes=new ArrayList<>();
    public double moyenne;

    public notes(){

    }

    public void add_notes(){
        Prince prince=new Prince();
        double note=prince.entrer_double("Entrer la note");
        this.notes.add(note);
    }

    public void moyenne_note(){
        double total=0;
        int co=0;
        for(double n: this.notes){
            co++;
            total=total+n;
        }
        this.moyenne=total/co;
        System.out.println("La moyenne donne : "+this.moyenne);
    }

    public void mediane(){
        Collections.sort(this.notes);
        double medi=0;
        int taille=this.notes.size();
        if(taille%2==0){
            double n_one=this.notes.get(taille/2);
            double n_two=this.notes.get((taille/2)+1);

            medi=(n_one+n_two)/2;
            System.out.println("LA medianne donne: "+medi);
        }else {
            medi= this.notes.get((taille+1)/2);
            System.out.println("LA medianne donne: "+medi);
        }
    }

    public void mode(){
        int max=0;
        ArrayList<Integer> index=new ArrayList<>();
        ArrayList<Integer> modes=new ArrayList<>();
        ArrayList<Double> notes_passe=new ArrayList<>();
        for(double n:this.notes){
            int comp=0;
            if(notes_passe.contains(n)){

            }
            else{
                for(double t:this.notes){
                    if(t==n){
                        comp++;
                    }
                }
            }
            modes.add(comp);
            if(comp>max){
                max=comp;
            }
            notes_passe.add(n);
        }
        int i=0;
        for(int n:modes){
            i++;
            if(n==max){
                if(index.contains(i)){

                }else{
                    index.add(i);
                }

            }
        }
        if(index.size()<=1){
            System.out.println("LA mode est la note: "+this.notes.get(index.get(0)));
        }
        else{

            System.out.println("L'ensemble est multimodale");
            System.out.println("Les modes sont: ");
            for(int h:index){

                System.out.println(" la note: "+this.notes.get(h));
            }
        }
    }

    public void pourcentage(){
        int etu=0;
        for(double n: this.notes){
            if(n>this.moyenne){
                etu++;
            }
        }
        double pourcent= (double) etu /this.notes.size();
        System.out.println("Le pourcentage d'etudiant avec une note superieur a la Moyenne est de : "+pourcent);
    }

    public void cinq(){
        Collections.sort(this.notes);
        System.out.println("Les cinq meilleurs bonnes notes sont: ");
        int co=0;
        for(int i=0; i<this.notes.size();i++){
            co++;
            if(co>=5){
                System.out.print(this.notes.get(i)+" ");
            }
        }
        System.out.println(" ");

        System.out.println("Les cinq moins bonnes notes sont: ");
        co=0;
        for(int i=this.notes.size(); i>0;i--){
            co++;
            if(co>=5){
                System.out.print(this.notes.get(i-1)+" ");
            }
        }
    }
}
