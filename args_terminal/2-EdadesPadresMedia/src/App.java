
public class App {
    public static void main(String[] args) throws Exception {
        if (args.length != 4) {
            System.out.println("Debes pasar 4 argumentos: Nombre madre/ nombre padre/ edad madre/ edad padre");
        } else {
            // nombres
            String nMadre = args[0];
            String nPadre = args[1];

            // edades
            int edadMadre = Integer.parseInt(args[2]); // existe Float.parseFloat()
            int edadPadre = Integer.parseInt(args[3]);

            System.out.println("");

            System.out.println("tu padre se llama " + nPadre + " y tiene " + edadPadre + " años");
            System.out.println("tu madre se llama " + nMadre + " y tiene " + edadMadre + " años");

            System.out.println("la edad media de ambos es de " + ((float) (edadPadre + edadMadre) / 2));
        }

    }
}
