
public class Graph {
    int veritces;
    int[][] adjMatrices;
    public Graph(int v){
        this.veritces = v;
        adjMatrices =  new int[veritces][veritces];
    }

    public void addEdge(int src, int dest){
        adjMatrices[src][dest] = 1;
        adjMatrices[dest][src] = 1;
        System.out.println("Edge added b/w "+ src + " & " + dest);
    }

    public void display(){
        // vertices
        System.out.println("      0 1 2 3");
        System.out.println("-------------");

        for (int i = 0; i < adjMatrices.length; i++) {
            System.out.print(i + " ::: "); // vertices

            for (int j = 0; j < adjMatrices.length; j++) {
                System.out.print(adjMatrices[i][j] + " ");
            }
            System.out.println();
        }
    }

    public int displayConnection(){
        int count= 0;
        for (int i = 0; i < adjMatrices.length; i++) {
            for (int j = 0; j < adjMatrices.length; j++) {
                if (adjMatrices[i][j] == 1) {
                    count++;
                    System.out.println(i + " is connected to "+ j);
                }
            }
        }
        return count/2;
    }
    public int totalFriends(int v){
        int count= 0;
        for (int i = 0; i < adjMatrices.length; i++) {
            if (adjMatrices[v][i] == 1) {
                count++;
            }
        }
        return count;
    }

    public boolean isFriend(int frnd1, int frnd2){
        if (adjMatrices[frnd1][frnd2] == 1) {
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Graph g = new Graph(4);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2);
        g.addEdge(2, 3);

        g.display();
        int c = g.displayConnection();
        System.out.println(" total: " + c);

        System.out.println("total numbers of friends of 0"+g.totalFriends(0));
        System.out.println("is rahul[0] and sonali[1]: "+ g.isFriend(3, 1));
    }
}
