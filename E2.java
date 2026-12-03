import java.util.ArrayList;

public class E2 {
    public static void main(String[] args) {

        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Carlos");
        nombres.add("Pedro");
        nombres.add("Juan");
        nombres.add("Andres");

        nombres.remove(2);

        System.out.println(nombres);
    }
} 
