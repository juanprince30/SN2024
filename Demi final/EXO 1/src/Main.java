public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        String phrase="Merci mon DIEU pour l'organisation du jeu concours Mini-programme dans le cadre de la Semaine du Numérique.";

        Prince prince=new Prince();
        String mot= prince.entrer_string("Entrer le mot que vous voulez compter?");
        int comp=0;
        int index_debut=0;
        int index_fin=0;
        for(int i=0; i<phrase.length();i++){
            if(phrase.charAt(i)==' ' || phrase.charAt(i)=='\''){
                index_fin=i;
                if(phrase.substring(index_debut,index_fin).equalsIgnoreCase(mot)){
                    comp++;
                }
                index_debut=i+1;
            }

        }
        System.out.println(comp+" occurence(s) de "+mot+" dans cette phrase");
    }
}