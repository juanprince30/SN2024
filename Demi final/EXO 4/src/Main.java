public class Main {
    public static void main(String[] args) {
        System.out.println("Bonjour!");
        Prince prince=new Prince();
        int n=prince.entrer_int("Entrer un nombre");
        String n_s=String.valueOf(n);
        int total=0;
        for(int i=0;i<n_s.length();i++){
            int value=Integer.parseInt(String.valueOf(n_s.charAt(i)));
            int value_total=1;
            for(int j=0;j<n_s.length();j++){
                value_total=value_total*value;
            }
            total=total+value_total;
        }

        if(total==n){
            System.out.println("Nombre narcissique");
        }
        else{
            System.out.println("Pas un Nombre narcissique");
        }
    }
}