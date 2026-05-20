
public class Arbol {
    public static void main(String[] args) {

        int miNumero = 9;
        boolean miBoolean = false;
        Nodo G = new Nodo('G');
        Nodo E = new Nodo('E');
        Nodo M = new Nodo('M');


        G.izquierdo = E;
        G.derecho = M;


        Nodo A =new Nodo('A');

        E.izquierdo = A;
        E.derecho = null;

        Nodo I = new Nodo('I');
        Nodo B = new Nodo('B');

        A.izquierdo = I;
        A.derecho = B;


        Nodo C = new Nodo('C');
        Nodo K = new Nodo('K');

        M.izquierdo = C;
        M.derecho = K;

        Nodo L = new Nodo('L');
        Nodo F = new Nodo('F');

        C.izquierdo = L;
        C.derecho = F;

        Nodo D = new Nodo('D');

        L.derecho = D;

        Nodo J = new Nodo('J');

        K.derecho = J;

        Nodo H = new Nodo('H');

        J.izquierdo = H;


        imprimirPosorden(G);
    }

    public static void imprimirPosorden(Nodo raiz ){

        if (raiz == null){
            return;
        }
        imprimirPosorden(raiz.izquierdo);
        imprimirPosorden(raiz.derecho);
        System.out.println(raiz.valor);
    }

}
