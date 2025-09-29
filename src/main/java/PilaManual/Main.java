package PilaManual;

public class Main {

    public static void main(String[] args) {
        // Casos de prueba para verificar
        String expresion1 = "((a+b)+(c+a))";
        String expresion2 = "((()))";
        String expresion3 = "(()";
        String expresion4 = "())(";
        String expresion5 = "";

        System.out.println("Verificacion de Expresiones");
        System.out.println();

        // Verifico cada expresion
        verificarExpresion(expresion1);
        verificarExpresion(expresion2);
        verificarExpresion(expresion3);
        verificarExpresion(expresion4);
        verificarExpresion(expresion5);
    }

    // Metodo auxiliar para imprimir resultados
    public static void verificarExpresion(String expresion) {
        boolean resultado = Balanceo.verificarBalance(expresion);

        if (resultado == true) {
            System.out.println(" --> Esta balanceada correctamente");
        } else {
            System.out.println(" --> NO esta balanceada");
        }
    }
}