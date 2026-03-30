package pro1;

public class JarnikPrimMST {

    // Počet vrcholů v grafu (a až h je 8 vrcholů)
    private static final int V = 8;

    // Metoda pro nalezení vrcholu s minimální hodnotou hrany z těch,
    // které ještě nejsou zařazeny v kostře
    int minKey(int[] key, boolean[] mstSet) {
        int min = Integer.MAX_VALUE, min_index = -1;

        for (int v = 0; v < V; v++) {
            if (!mstSet[v] && key[v] < min) {
                min = key[v];
                min_index = v;
            }
        }
        return min_index;
    }

    // Metoda pro vypsání výsledné minimální kostry
    void printMST(int[] parent, int[][] graph) {
        System.out.println("Hrana \tVáha");
        int totalWeight = 0;
        // Začínáme od 1, protože vrchol 0 (a) je kořen
        for (int i = 1; i < V; i++) {
            // Převod indexů (0-7) zpět na písmena (a-h) pro hezčí výpis
            char u = (char) (parent[i] + 'a');
            char v = (char) (i + 'a');
            int weight = graph[i][parent[i]];

            System.out.println(u + " - " + v + "\t  " + weight);
            totalWeight += weight;
        }
        System.out.println("-----------------");
        System.out.println("Celková váha: " + totalWeight);
    }

    // Hlavní metoda pro konstrukci a vytištění MST pomocí matice sousednosti
    void jarnikPrim(int[][] graph) {
        int[] parent = new int[V]; // Pole pro uložení kostry
        int[] key = new int[V];    // Klíče pro výběr minimální hrany
        boolean[] mstSet = new boolean[V]; // Záznam uzlů zahrnutých v kostře

        // Inicializace všech klíčů na nekonečno a mstSet na false
        for (int i = 0; i < V; i++) {
            key[i] = Integer.MAX_VALUE;
            mstSet[i] = false;
        }

        // Začneme od prvního vrcholu (uzel 'a')
        key[0] = 0; // Klíč 0, aby byl vybrán jako první
        parent[0] = -1; // První uzel je kořen MST, nemá předka

        // Kostra bude mít V vrcholů
        for (int count = 0; count < V - 1; count++) {
            // Vybereme uzel s minimálním klíčem z uzlů, které ještě nejsou v MST
            int u = minKey(key, mstSet);

            // Přidáme vybraný uzel do MST
            mstSet[u] = true;

            // Aktualizujeme hodnoty klíčů a rodičů pro sousedy vybraného uzlu
            for (int v = 0; v < V; v++) {
                // graph[u][v] je nenulové pouze pokud existuje hrana
                // mstSet[v] je false, pokud uzel ještě není v kostře
                // Aktualizujeme klíč, pokud je váha hrany menší než současný klíč
                if (graph[u][v] != 0 && !mstSet[v] && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }

        // Vypíšeme výsledek
        printMST(parent, graph);
    }

    public static void main(String[] args) {
        JarnikPrimMST mst = new JarnikPrimMST();

        /* Matice sousednosti z obrázku.
           Indexy odpovídají: 0=a, 1=b, 2=c, 3=d, 4=e, 5=f, 6=g, 7=h
           0 znamená, že tam hrana nevede.
        */
        int[][] graph = new int[][] {
                // a, b, c, d, e, f, g, h
                {  0, 4, 2, 0, 0, 6, 0, 0 }, // a
                {  4, 0, 4, 0, 0, 0, 0, 0 }, // b
                {  2, 4, 0, 2, 0, 0, 0, 5 }, // c
                {  0, 0, 2, 0, 0, 0, 3, 0 }, // d
                {  0, 0, 0, 0, 0, 1, 2, 0 }, // e
                {  6, 0, 0, 0, 1, 0, 0, 2 }, // f
                {  0, 0, 0, 3, 2, 0, 0, 1 }, // g
                {  0, 0, 5, 0, 0, 2, 1, 0 }  // h
        };

        // Spuštění algoritmu
        mst.jarnikPrim(graph);
    }
}
