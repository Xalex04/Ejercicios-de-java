import java.util.HashMap;

public class E3 {
    public static void main(String[] args) {

        HashMap<String, String> paises = new HashMap<>();

        paises.put("Colombia", "Bogota");
        paises.put("Argentina", "Buenos Aires");
        paises.put("Peru", "Lima");
        paises.put("Chile", "Santiago");

        System.out.println("Capital de Colombia: "
                + paises.get("Colombia"));
    }
}