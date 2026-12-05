
package mx.edu.itson.proyecto_recursividad;

public class Proyecto_Recursividad {

    public static void main(String[] args) {
        Recursividad rec = new Recursividad();

        String[] ecuacionesValidas = {
            "7+10+2",
            "1+5*(7-1)+10",
            "5+7+(1+2*(8-9)+2)-10",
            "9-2*(75-9+(6+3+(1+2)*1)+7)+9"
        };
        
        String[] ecuacionesInvalidas = {
            "5++1+10",
            "-5+10",
            "74-7/7",
            "10+9-A",
            "5*(2+3",
            "5+()"
        };

        System.out.println("=== PRUEBAS DE ECUACIONES VALIDAS ===");
        for (String eq : ecuacionesValidas) {
            int resultado = rec.resolverEcuacion(eq);
            System.out.println(eq + " = " + resultado);
        }   

        System.out.println("\n=== PRUEBAS DE EXCEPCIONES ===");
        for (String eq : ecuacionesInvalidas) {
            try {
                int res = rec.resolverEcuacion(eq);
                System.out.println("ERROR: No lanzo excepcion para -> " + eq + " (dio " + res + ")");
            } catch (IllegalArgumentException e) {
                System.out.println("Excepcion capturada correctamente para \"" + eq + "\": " + e.getMessage());
            }
        }
    }
}
