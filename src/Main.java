import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("dados/entrada.txt"));

        int V = sc.nextInt();
        int E = sc.nextInt();

        Graph G = new Graph(V);

        for (int i = 0; i < E; i++) {
            int v = sc.nextInt();
            int w = sc.nextInt();
            G.addEdge(v, w);
        }

        // 1. Lista de adjacência
        System.out.println("Lista de adjacência:");
        G.printGraph();

        // 2. Componentes conexas
        CC cc = new CC(G);
        System.out.println("\nComponentes conexas: " + cc.count());

        for (int i = 0; i < cc.count(); i++) {
            System.out.print("Vértices da componente " + i + ": ");
            for (int v = 0; v < V; v++) {
                if (cc.id(v) == i) {
                    System.out.print(v + " ");
                }
            }
            System.out.println();
        }

        // 3. Distância mínima (0,0)=0 até (2,2)=8
        BFS bfs = new BFS(G, 0);
        System.out.println("\nDistância mínima entre (0,0) e (2,2): " + bfs.distTo(8));

        // 4. Ciclo
        Cycle cycle = new Cycle(G);
        System.out.println("\nO grafo possui ciclo: " + (cycle.hasCycle() ? "Sim" : "Não"));

        if (cycle.hasCycle()) {
            System.out.print("Um ciclo encontrado: ");
            for (int v : cycle.cycle()) {
                System.out.print(v + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}