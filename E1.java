public class E1 {
    public static void main(String[] args) {

        int[] notas = {3, 4, 5, 2, 4};

        int mayor = notas[0];

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > mayor) {
                mayor = notas[i];
            }
        }

        System.out.println("La nota mas alta es: " + mayor);
    }
}