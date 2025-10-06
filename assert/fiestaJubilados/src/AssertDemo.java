import java.util.Scanner;

public class AssertDemo {
    public static void main(String[] args) throws Exception {
        AssertDemo demo =  new AssertDemo();
        Scanner venga = new Scanner(System.in);
        System.out.println("Fiesta aquí para jubilados! Qué edad tienes?");
        int edad = venga.nextInt();
        demo.isAgeValid(edad);
        venga.close();
    }
    
    public boolean isAgeValid(int age) {
        assert(age>65 && age<125): "Edad entrada:" + age + "\nLa edad debe estar entre 65 y 125 años"; //mensaje cuando da error
        System.out.println("pa'dentro, bienvenid@!");
        return true;
        // if(age>65){
        //     System.out.println("pa'dentro, bienvenid@!");
        // return true;
        // } else{
        // return false;
        // }
    }
}
