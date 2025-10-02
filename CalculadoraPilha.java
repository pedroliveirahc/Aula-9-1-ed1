import java.util.*;

public class CalculadoraPilha {

    public static int avaliarPosfixa(String expr) {
        Stack<Integer> pilha = new Stack<>();
        for (String token : expr.split(" ")) {
            if (Character.isDigit(token.charAt(0))) {
                pilha.push(Integer.parseInt(token));
            } else {
                int b = pilha.pop();
                int a = pilha.pop();
                switch (token) {
                    case "+": pilha.push(a + b); break;
                    case "-": pilha.push(a - b); break;
                    case "*": pilha.push(a * b); break;
                    case "/": pilha.push(a / b); break;
                }
            }
        }
        return pilha.pop();
    }

    public static int avaliarPrefixa(String expr) {
        Stack<Integer> pilha = new Stack<>();
        String[] tokens = expr.split(" ");
        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i];
            if (Character.isDigit(token.charAt(0))) {
                pilha.push(Integer.parseInt(token));
            } else {
                int a = pilha.pop();
                int b = pilha.pop();
                switch (token) {
                    case "+": pilha.push(a + b); break;
                    case "-": pilha.push(a - b); break;
                    case "*": pilha.push(a * b); break;
                    case "/": pilha.push(a / b); break;
                }
            }
        }
        return pilha.pop();
    }

    public static int avaliarInfixa(String expr) {
        Stack<Integer> valores = new Stack<>();
        Stack<Character> ops = new Stack<>();
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (c == ' ') continue;

            if (Character.isDigit(c)) {
                valores.push(c - '0');
            } else if (c == '(') {
                ops.push(c);
            } else if (c == ')') {
                while (ops.peek() != '(') {
                    int b = valores.pop();
                    int a = valores.pop();
                    char op = ops.pop();
                    valores.push(operar(a, b, op));
                }
                ops.pop();
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                ops.push(c);
            }
        }
        while (!ops.isEmpty()) {
            int b = valores.pop();
            int a = valores.pop();
            char op = ops.pop();
            valores.push(operar(a, b, op));
        }
        return valores.pop();
    }

    private static int operar(int a, int b, char op) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return a / b;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a notacao (infixa, posfixa, prefixa): ");
        String tipo = sc.nextLine();
        System.out.println("Digite a expressao: ");
        String expr = sc.nextLine();

        int resultado = 0;

        if (tipo.equalsIgnoreCase("posfixa")) {
            resultado = avaliarPosfixa(expr);
        } else if (tipo.equalsIgnoreCase("prefixa")) {
            resultado = avaliarPrefixa(expr);
        } else if (tipo.equalsIgnoreCase("infixa")) {
            resultado = avaliarInfixa(expr);
        }

        System.out.println("Resultado: " + resultado);
    }
}
