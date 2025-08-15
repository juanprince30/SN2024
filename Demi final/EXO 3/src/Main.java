public class Main {
    public static void main(String[] args) {
        System.out.println("Bonjour!");
        temperatures temp=new temperatures();
        temp.add_temperature();
        temp.moyenne_temp();
        temp.max_temp();
        temp.min_temp();
    }
}