public class E4 {

    enum Nivel {
        BASICO, INTERMEDIO, AVANZADO
    }

    public static void main(String[] args) {

        for (Nivel nivel : Nivel.values()) {
            System.out.println(nivel);
        }
    }
}