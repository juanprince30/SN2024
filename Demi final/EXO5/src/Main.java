import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Bonjour!");
        Prince prince=new Prince();
        int matricule=prince.entrer_int("entrer un matricule");
        int fp=prince.entrer_int("Entrer le facteur de ponderation");
        String m_s=String.valueOf(matricule);
        String fp_s=String.valueOf(fp);
        ArrayList<Integer> produit=new ArrayList<>();
        for(int i=0;i<m_s.length();i++){
            int value_i=Integer.parseInt(String.valueOf(m_s.charAt(i)));
            int value_j=Integer.parseInt(String.valueOf(fp_s.charAt(i)));
            int pro=value_i*value_j;
            if(pro>10){
                int tpro=0;
                String pro_M=String.valueOf(pro);
                for(int j=0;j<pro_M.length();j++){
                    int value_pro=Integer.parseInt(String.valueOf(pro_M.charAt(j)));
                    tpro=tpro+value_pro;
                }
                pro=tpro;
            }
            produit.add(pro);
        }

        for(int pro:produit){
            System.out.println(pro);
        }
        int somme=0;
        for (int pro:produit){
            somme=somme+pro;
        }
        System.out.println(somme);
        int reste=somme%10;
        System.out.println(reste);
        int cle=10-reste;

        System.out.println("Matricule securise= "+m_s.concat(String.valueOf(cle)));
    }
}