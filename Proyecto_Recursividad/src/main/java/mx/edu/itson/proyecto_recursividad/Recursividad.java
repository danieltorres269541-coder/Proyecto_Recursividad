package mx.edu.itson.proyecto_recursividad;

public class Recursividad {
    
    public int resolverEcuacion(String ecuacion) {
        if (ecuacion == null) {
            throw new IllegalArgumentException("La ecuacion no puede ser nula.");
        }
        
        String expr = ecuacion.replaceAll("\\s+", "");
        
        if (expr.isEmpty()) {
            throw new IllegalArgumentException("La ecuacion no puede estar vacía.");
        }
        
        validarSintaxis(expr);
        
        return evaluarRecursivo(expr);
    }
    
    private int evaluarRecursivo(String expr) {
        if (expr.isEmpty()) {
            throw new IllegalArgumentException("Expresion incompleta o parentesis vacios.");
        }
        
        if (tieneParentesisExternos(expr)) {
            return evaluarRecursivo(expr.substring(1, expr.length() - 1));
        }
        
        int nivelParentesis = 0;
        for (int i = expr.length() - 1; i >= 0; i--) {
            char c = expr.charAt(i);
            if (c == ')') {
                nivelParentesis++;
            } else if (c == '(') {
                nivelParentesis--;
            } else if (nivelParentesis == 0 && (c == '+' || c == '-')) {
                String izquierda = expr.substring(0, i);
                String derecha = expr.substring(i + 1);
                
                if (izquierda.isEmpty() || derecha.isEmpty()) {
                    throw new IllegalArgumentException("Operador '" + c + "' mal ubicado en: " + expr);
                }
                
                if (c == '+') {
                    return evaluarRecursivo(izquierda) + evaluarRecursivo(derecha);
                } else {
                    return evaluarRecursivo(izquierda) - evaluarRecursivo(derecha);
                }
            }
        }
        
        nivelParentesis = 0;
        for (int i = expr.length() - 1; i >= 0; i--) {
            char c = expr.charAt(i);
            if (c == ')') {
                nivelParentesis++;
            } else if (c == '(') {
                nivelParentesis--;
            } else if (nivelParentesis == 0 && c == '*') {
                String izquierda = expr.substring(0, i);
                String derecha = expr.substring(i + 1);
                
                if (izquierda.isEmpty() || derecha.isEmpty()) {
                    throw new IllegalArgumentException("Operador '*' mal ubicado en: " + expr);
                }
                
                return evaluarRecursivo(izquierda) * evaluarRecursivo(derecha);
            }
        }
        
        for (int i = 0; i < expr.length(); i++) {
            if (!Character.isDigit(expr.charAt(i))) {
                throw new IllegalArgumentException("Formato numerico invalido en: " + expr);
            }
        }
        
        return Integer.parseInt(expr);
    }
    
    private boolean tieneParentesisExternos(String expr) {
        if (expr.charAt(0) != '(' || expr.charAt(expr.length() - 1) != ')') {
            return false;
        }
        int nivel = 0;
        for (int i = 0; i < expr.length() - 1; i++) {
            if (expr.charAt(i) == '(') nivel++;
            else if (expr.charAt(i) == ')') nivel--;
            
            if (nivel == 0) return false;
        }
        return true;
    }
    
    private void validarSintaxis(String expr) {
        int nivel = 0;
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            boolean esDigito = Character.isDigit(c);
            boolean esOperador = (c == '+' || c == '-' || c == '*');

            if (!esDigito && !esOperador && c != '(' && c != ')') {
                throw new IllegalArgumentException("Caracter no permitido: '" + c + "'");
            }

            if (c == '(') {
                
                if (i > 0 && (Character.isDigit(expr.charAt(i - 1)) || expr.charAt(i - 1) == ')')) {
                    throw new IllegalArgumentException("Falta un operador antes de '(' en posicion " + i);
                }
                nivel++;
            } else if (c == ')') {
                
                if (i == 0 || expr.charAt(i - 1) == '(' || "+-*".indexOf(expr.charAt(i - 1)) != -1) {
                    throw new IllegalArgumentException("Parentesis de cierre invalido en posicion " + i);
                }
                nivel--;
                if (nivel < 0) {
                    throw new IllegalArgumentException("Parentesis desbalanceados.");
                }
            } else if (esOperador) {
                
                if (i == 0 || i == expr.length() - 1) {
                    throw new IllegalArgumentException("La ecuacion no puede iniciar ni terminar con operador.");
                }
                char anterior = expr.charAt(i - 1);
                if (anterior == '(' || "+-*".indexOf(anterior) != -1) {
                    throw new IllegalArgumentException("Secuencia invalida de operadores cerca de posicion " + i);
                }
            }
        }

        if (nivel != 0) {
            throw new IllegalArgumentException("Existen parentesis sin cerrar.");
        }
    }
}