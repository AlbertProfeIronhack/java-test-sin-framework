public class App {
    public static void main(String[] args) throws Exception {
        // Ejemplo de notas
        double[] notas = { 8.5, 7.0, 9.0, 6 };

        // Calcular la media
        double media = calcularMedia(notas);

        // Aserción para comprobar que la media es válida
        assert media >= 0 && media <= 10 : "La nota media (" + media + ") está fuera del rango permitido (0-10)";

        // Mostrar el resultado
        System.out.println("La nota media es: " + media);
    }

    public static double calcularMedia(double[] notas) {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }
}
