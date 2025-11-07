import java.util.Scanner;

class No {
    char dado;
    No prox;

    No(char dado) {
        this.dado = dado;
        this.prox = null;
    }
}

class Pilha {
    private No topo;

    public Pilha() {
        topo = null;
    }

    public void push(char c) {
        No novo = new No(c);
        novo.prox = topo;
        topo = novo;
    }

    public char pop() {
        if (estaVazia()) return '\0'; 
        char valor = topo.dado;
        topo = topo.prox;
        return valor;
    }

    public boolean estaVazia() {
        return topo == null;
    }

    public char topo() {
        if (estaVazia()) return '\0';
        return topo.dado;
    }
}

public class VerificaExpressao {

    public static boolean verificaExpressao(String expressao) {
        Pilha pilha = new Pilha();

        for (int i = 0; i < expressao.length(); i++) {
            char c = expressao.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                pilha.push(c);
            }

            else if (c == ')' || c == ']' || c == '}') {
                if (pilha.estaVazia()) return false;
                char topo = pilha.pop();

                if ((c == ')' && topo != '(') ||
                    (c == ']' && topo != '[') ||
                    (c == '}' && topo != '{')) {
                    return false;
                }
            }
        }

        return pilha.estaVazia();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite uma expressão matemática:");
        String exp = sc.nextLine();

        if (verificaExpressao(exp))
            System.out.println("Expressão CORRETA!");
        else
            System.out.println("Expressão INCORRETA!");

        sc.close();
    }
}
