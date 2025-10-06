public class App {
    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.out.println("debes pasar dos parámetros: saludo y cantidad de veces");
        } else {
            String saludo = args[0];
            int veces = Integer.parseInt(args[1]);
            System.out.println("\nhas dicho " + saludo + " " + veces + " veces");
            System.out.println("has pasado " + args.length + " parámetros");
        }

    }
}
