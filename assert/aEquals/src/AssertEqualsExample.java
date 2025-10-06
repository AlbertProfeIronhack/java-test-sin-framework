public class AssertEqualsExample {
    public static void main(String[] args) {
        String pais = "Francia";

        assert !pais.isEmpty() : "el país no puede estar vacío"; 

        assert pais.equals("España") : "El país debe ser España. País ingresado: " + pais;
        
        System.out.println("Exito! El país es: " + pais);

        // con booleano
        /*boolean probando = false;
        assert probando : "tendría que ser true";
        System.out.println("misión exitosa!");*/
    }
}

