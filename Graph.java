// GRAPH => NETWORK OF NODES
// intutive data structure
// application of graphs 
//1  => maps
//2 => social NETWORK
//3 => delivery NETWORK
// vertex 
// edge are two type 
//1 => uni directional => that type of directional have one direction THATS ALSO CALLED DIRECTED GRAPJ
// 2 => BI DIRECTIONAL / UNDIRECTIONAL => HAVE 2 DIRECTION THATS ALSO CALLED UNDIRECTED GRAPJ  

// EDGES BASED ON WEIGHT
// WEIGHted => which graph give weight (shortest path choose krne m help)
// UN-WEIGHTED => which not give weight 

// STORING A GRAPH
// ADJACENCY list => array of array list (list of list ) =>O(X)
// no extra space  
// time complexity => O(x)

//ADJACENCY matrix
// EDGE LIST
//2d MATRIX 
// import java.util.*;
// public class Graph{
//     static class Edge{
//         int src;
//         int dest;

//         public Edge(int s, int d){
//             this.src = s;
//             this.dest = d;
//         }
//     }
//     public static void create(ArrayList<Edge> graph[]){
//         for(int i=0;i<graph.length;i++){ 
//             graph[i] = new ArrayList<Edge>();
//         }
//         graph[0].add(new Edge(0, 2 ));
//         graph[1].add(new Edge(1, 2));
//         graph[1].add(new Edge(1,3));
//         graph[2].add(new Edge(2,0));
//         graph[2].add(new Edge( 2,1));
//         graph[2].add(new Edge(2,3));
//         graph[3].add(new Edge(3,1));
//         graph[3].add(new Edge(3, 2));
//     }
//     public static void main(String args[]){
//         int v = 4;
//         ArrayList<Edge>graph[] = new ArrayList[v];
//         create(graph);
//         // print 2 neighour
//         for(int i=0; i<graph[2].size(); i++){
//             Edge e = graph[2].get(i);
//             System.out.println(e.dest+" ");
//         }
//     }
// }


// with weightr
// import java.util.*;
// public class Graph{
//     static class Edge{
//         int src;
//         int dest;
//         int wt;
//         public Edge(int s, int d, int w){
//             this.src = s;
//             this.dest = d;
//             this.wt = w;
//         }
//     }
//     public static void create( ArrayList<Edge> graph[]){
//         for(int i=0;i<graph.length;i++){
//             graph[i] = new ArrayList<Edge>();
//         }
//         graph[0].add(new Edge(0,2,2));
//         graph[1].add(new Edge(1, 2,10));
//         graph[1].add(new Edge(1,3,0));
//         graph[2].add(new Edge(2,0,2));
//         graph[2].add(new Edge( 2,1,10));
//         graph[2].add(new Edge(2,3-1));
//         graph[3].add(new Edge(3,1,0));
//         graph[3].add(new Edge(3, 2,-1));

//     }
//     public static void main(String args[]){
//         int v=4;
//         ArrayList<Edge> graph[] = new ArrayList[v];
//         create(graph);
//         for(int i=0; i<graph[2].size(); i++){
//             Edge e = graph[2].get(i);
//             System.out.println(e.dest+" "+e.wt);
        
//     }
// }
// }



// ADJACENCY MATRIX

//it is 2D matrix and V*V
// very space used O(V^2)
// neighbourhood time complexity(O(v))

// EDGE LIST
// help in minimum spanning tree(MST) edge sort

// implicit graph (2d matrix) => fllod fill algorithm


// BFS (BREADTH FirST TRAVERSAL / SERCH) => go to immediate neighour first
//time complexity O(V+E)

// import java.util.*;
// class Graph{
//     static class Edge{
//         int src;
//         int dest;

//         public Edge(int s, int d){
//             this.src = s;
//             this.dest = d;
//         }
//     }
//     public static void create(ArrayList<Edge> graph[]){
//         for(int i=0; i<graph.length; i++){
//             graph[i] = new ArrayList<Edge>();
//         }
//         graph[0].add(new Edge(0,1));
//         graph[0].add(new Edge(0,2));

//         graph[1].add(new Edge(1,0));
//         graph[1].add(new Edge(1,3));

//         graph[2].add(new Edge(2,0));
//         graph[2].add(new Edge(2,4));

//         graph[3].add(new Edge(3,1));
//         graph[3].add(new Edge(3,4));
//         graph[3].add(new Edge(3,5));

//         graph[4].add(new Edge(4,2));
//         graph[4].add(new Edge(4,3));
//         graph[4].add(new Edge(5,3));

//         graph[5].add(new Edge(5,4));
//         graph[5].add(new Edge(5,6));
//         graph[5].add(new Edge(4,5));

//         graph[6].add(new Edge(6,5));

//     }
//     public static void bfs(ArrayList<Edge> graph[],int v,boolean vis[],int start){
//         Queue<Integer> q = new LinkedList<>();
//         // boolean vis[] = new boolean[v];
//         // q.add(0);
//         q.add(start);
//         while(!q.isEmpty()){
//             int curr = q.remove();
//             if(vis[curr] == false) {
//                 System.out.print(curr+" ");
//                 vis[curr] = true;

//                 for(int i=0;i<graph[curr].size();i++){
//                     Edge e = graph[curr].get(i);
//                     q.add(e.dest);
//                 }
//             }
//         }
//     }
//     public static void main(String args[]){
//         int v = 7;
//         @SuppressWarnings("unchecked")
//         ArrayList<Edge> graph[] = new ArrayList[v];
//         create(graph);

//         //2
//         boolean vis[] = new boolean[v];
//         for(int i=0;i<4;i++){
//             if(vis[i] == false){
//                 bfs(graph, v, vis,i);
//             }
//         }
//         // bfs(graph, v);
//     }
// }



// DFS (DEPTH FIRST SEARCH) => keep going to the 1st neighour
// time complexity O(V+E)


// import java.util.*;
// class Graph{
//     static class Edge{
//         int src;
//         int dest;

//         public Edge(int s, int d){
//             this.src = s;
//             this.dest = d;
//         }
//     }
//     public static void create(ArrayList<Edge> graph[]){
//         for(int i=0; i<graph.length; i++){
//             graph[i] = new ArrayList<Edge>();
//         }
//         graph[0].add(new Edge(0,1));
//         graph[0].add(new Edge(0,2));

//         graph[1].add(new Edge(1,0));
//         graph[1].add(new Edge(1,3));

//         graph[2].add(new Edge(2,0));
//         graph[2].add(new Edge(2,4));

//         graph[3].add(new Edge(3,1));
//         graph[3].add(new Edge(3,4));
//         graph[3].add(new Edge(3,5));

//         graph[4].add(new Edge(4,2));
//         graph[4].add(new Edge(4,3));
//         graph[4].add(new Edge(5,3));

//         graph[5].add(new Edge(5,4));
//         graph[5].add(new Edge(5,6));
//         graph[5].add(new Edge(4,5));

//         graph[6].add(new Edge(6,5));

//     }
//     public static void dfs(ArrayList<Edge> graph[], int curr, boolean vis[]){
//         System.out.print(curr+" ");
//         vis[curr]  = true;
//         for(int i=0;i<graph[curr].size();i++){
//             Edge e = graph[curr].get(i);
//             if(vis[e.dest] == false)
//             dfs(graph,e.dest,vis);
//         }
//         }

//     public static void main(String args[]){
//         int v = 7;
//         @SuppressWarnings("unchecked")
//         ArrayList<Edge> graph[] = new ArrayList[v];
//         create(graph);
//         boolean vis[] = new boolean[v];
//         dfs(graph,0,vis);
        
//     }
// }


// ASSIGMENT 1
// all path from soyrce to target
//  import java.util.*;
// class Graph{
//     static class Edge{
//         int src;
//         int dest;

//         public Edge(int s, int d){
//             this.src = s;
//             this.dest = d;
//         }
//     }
//     public static void create(ArrayList<Edge> graph[]){
//         for(int i=0; i<graph.length; i++){
//             graph[i] = new ArrayList<Edge>();
//         }
//         graph[0].add(new Edge(0,1));
//         graph[0].add(new Edge(0,2));

//         graph[1].add(new Edge(1,0));
//         graph[1].add(new Edge(1,3));

//         graph[2].add(new Edge(2,0));
//         graph[2].add(new Edge(2,4));

//         graph[3].add(new Edge(3,1));
//         graph[3].add(new Edge(3,4));
//         graph[3].add(new Edge(3,5));

//         graph[4].add(new Edge(4,2));
//         graph[4].add(new Edge(4,3));
//         graph[4].add(new Edge(5,3));

//         graph[5].add(new Edge(5,4));
//         graph[5].add(new Edge(5,6));
//         graph[5].add(new Edge(4,5));

//         graph[6].add(new Edge(6,5));

//     }

//     public static void main(String args[]){
//         int v = 7;
//         @SuppressWarnings("unchecked")
//         ArrayList<Edge> graph[] = new ArrayList[v];
//         create(graph);
//         int src = 0, tar = 5;
//     }
// }


// CYCLE DETECTION(directed graph (dfs))

// why undurected dfs approach fails => 