package PilaManual;

public class Balanceo {

    // Metodo para verificar si la expresion esta balanceada
    public static boolean verificarBalance(String expresion) {
        Pila<Character> miPila = new Pila<>();
        // MiPila xd

        // Recorro cada caracter de la expresion
        for (int i = 0; i < expresion.length(); i++) {
            char caracter = expresion.charAt(i);

            // Si encuentro un parentesis que abre
            if (caracter == '(') {
                miPila.push(caracter);
            }
            // Si encuentro un parentesis que cierra
            else if (caracter == ')') {
                // Si la pila esta vacia y hay un cierre, no esta balanceada
                if (miPila.isEmpty() == true) {
                    return false;
                }
                // Saco un elemento de la pila
                miPila.pop();
            }
        }

        // Si la pila quedo vacia esta balanceada
        if (miPila.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }
}