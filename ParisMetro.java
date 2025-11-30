import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Comparator;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import net.datastructures.Edge;
import net.datastructures.Vertex;

public class ParisMetro{
    static Graph<Integer,Integer> graph;
    public ParisMetro(){
        graph = new Graph<Integer, Integer>();
    }
    

    // This file reader reads the metro.txt file and initializes the graph accordingly
    public static void readMetro(String txtFile){
        String fileName = txtFile; 
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
        
            String[] header = reader.readLine().split(" ");
            int M = Integer.parseInt(header[1]);
       
            while (true) {
                String[] vertexInfo = reader.readLine().split(" ", 2);
                if (vertexInfo[0].trim().equals("$")) {
                    break;  
                }
                Integer vertexNumber = Integer.parseInt(vertexInfo[0]); 
                graph.insertVertex(vertexNumber);
                
               
            }
            int i = 0;

            while (i < M){
                String[] vertexInfo = reader.readLine().split(" ", 3);
                Integer outgoingVertexNum = Integer.parseInt(vertexInfo[0]); 
                Integer incomingVertexNum = Integer.parseInt(vertexInfo[1]); 
                Integer weight = Integer.parseInt(vertexInfo[2]); 
                Vertex<Integer> outgoingVertex = graph.getInnerVertexByElement(outgoingVertexNum);
                Vertex<Integer> incomingVertex = graph.getInnerVertexByElement(incomingVertexNum);
                

                graph.insertEdge(outgoingVertex,incomingVertex , weight);
                i++;
            }
            reader.close(); 

        } catch (IOException e) {
            e.printStackTrace();

        }
    }

    public Graph<Integer, Integer> getGraph(){return graph;}

    // Holds all vertices that have been visisted already
    Hashtable<Integer,Boolean> visited= new Hashtable<>();

    public Hashtable<Integer,Boolean> sameLineStations(Vertex<Integer> v){
        // System.out.print(v.getElement()+ " ");   Commented out when running N1, N2, N3 all together to avoid confusion
        visited.put(v.getElement(), true);
        for (Edge<Integer> e: graph.outgoingEdges(v)){
            Vertex<Integer> u = graph.opposite(v,e);
            if (!visited.containsKey(u.getElement()) && e.getElement()!= -1){
                sameLineStations(u);
            }
        }
        return visited;
    }

    // Used to print out the findings of DFS
    public void printNearbyStations(Integer vert) {
        System.out.println("run:");
        System.out.println("Test -------------------");
        System.out.println("N1 = "+ vert);
        Vertex<Integer> vt = graph.getInnerVertexByElement(vert);
        sameLineStations(vt);
        System.out.println();
        System.out.println("End of Test ------------");
        return;
    }

    // The rest of the code here is for finding the shortest path ------------------------------------------------------------------------------------------------------------------------

    // A class that allows me to store a vertex and the distance from that vertex 
    // To the start vertex when finding the shortest path
    public class VertexAndDistance{
        int distance;
        Vertex<Integer> v;
        public VertexAndDistance(Vertex<Integer> v, int distance){
            this.v = v;
            this.distance = distance;

        }

        public Vertex<Integer> getVertex(){
            return this.v;
        }

        public int getDistance(){
            return this.distance;
        }
    }

    // This class allows me to store instances of VertexAndDistance in the priority queue
    // In a min heap fashion by comparing distances different distances from the start vertex
    public class VertexAndDistanceComparator implements Comparator<VertexAndDistance> {
        public int compare(VertexAndDistance v1, VertexAndDistance v2) {
            return Integer.compare(v1.getDistance(), v2.getDistance());
            }
        }


    // Shortest path with all functioning line
    public void shortestPath(int start, int end){
        // Printing out for user
        System.out.println("run:");
        System.out.println("Test ----------------------");
        System.out.println("N1 = "+ start);
        System.out.println("N2 = "+ end);

        
        // Initializing the priority queue, the start and end vertex, the distances associated with each vertex
        // And the cloud
        Vertex<Integer> startVertex = graph.getInnerVertexByElement(start);
        Vertex<Integer> endVertex = graph.getInnerVertexByElement(end);
        PriorityQueue<VertexAndDistance> pq = new PriorityQueue<VertexAndDistance>(new VertexAndDistanceComparator());
        Hashtable<Vertex<Integer>, Integer> distances = new Hashtable<Vertex<Integer>, Integer>();
        Hashtable<Integer, Integer> cloud = new Hashtable<Integer, Integer>();

        // Initialize all distances of each vertex within the graph to inifnity
        // Except for the start vertex, which is set to 0
        for (Vertex<Integer> v: graph.vertices()){
            distances.put(v, Integer.MAX_VALUE);
        }
        distances.put(startVertex, 0);

        // Makes an instance of VertexAndDistance for all vertices and their current 
        // Distances to the start vertex inside a priority queue that sorts them in a 
        // Min heap fashion
        for (Vertex<Integer> v: graph.vertices()){
            pq.offer(new VertexAndDistance(v, distances.get(v)));
        }

        // Uses a greedy algorithm by taking out the minimum value in the priority queue
        // And performs the relaxation on all the end vertices of its outgoing edges till it
        // Reaches the end vertex

        while(!pq.isEmpty()){
            VertexAndDistance current = pq.poll();
            Vertex<Integer> currentVertex = current.getVertex();
            for (Edge<Integer> e: graph.outgoingEdges(currentVertex)){

                // Creating all variables necessary for relaxation
                int weight = (e.getElement() == -1) ? 90 : e.getElement();
                int newDistance = distances.get(currentVertex) + weight;
                Vertex<Integer> neighbour = graph.opposite(currentVertex, e);
                int oldDistance = distances.get(neighbour);

                // Performs relaxation 
                if (newDistance < oldDistance){
                    distances.put(neighbour, newDistance);
                    cloud.put(neighbour.getElement(), currentVertex.getElement());
                    pq.offer(new VertexAndDistance(neighbour, newDistance));
                }

                
            }
            
        }
        List<Integer> path = new LinkedList<Integer>();
        Integer current = end; 
        System.out.println("Output: ");
        while (current!= null){
            path.add(0, current);
            current = cloud.get(current);
        }
        for (Integer i: path){
            System.out.print(i+ " ");
        }
        System.out.println();
        System.out.println("Time = " + distances.get(endVertex));
        System.out.println("End of test ---------------");
}
        
    
 
    // Shortest path with a none functioning line ------------------------------------------------------------------------------------------------------------------------

    public void shortestPathWithBlock(int start, int end, int blocked){
        // Printing out for user
        System.out.println("run:");
        System.out.println("Test ----------------------");
        System.out.println("N1 = "+ start);
        System.out.println("N2 = "+ end);
        System.out.println("N3 = "+blocked);

        // Initializing the priority queue, the start and end vertex, the distances associated with each vertex
        // The cloud and all the blocked stations that are not to be visited
        Vertex<Integer> startVertex = graph.getInnerVertexByElement(start);
        Vertex<Integer> endVertex = graph.getInnerVertexByElement(end);
        Hashtable<Integer, Boolean> blockedStations = sameLineStations(graph.getInnerVertexByElement(blocked));;
        PriorityQueue<VertexAndDistance> pq = new PriorityQueue<VertexAndDistance>(new VertexAndDistanceComparator());
        Hashtable<Vertex<Integer>, Integer> distances = new Hashtable<Vertex<Integer>, Integer>();
        Hashtable<Integer, Integer> cloud = new Hashtable<Integer, Integer>();

        // Initialize all distances of each vertex within the graph to inifnity
        // Except for the start vertex, which is set to 0
        for (Vertex<Integer> v: graph.vertices()){
            distances.put(v, Integer.MAX_VALUE);
        }
        distances.put(startVertex, 0);

        // Makes an instance of VertexAndDistance for all vertices and their current 
        // Distances to the start vertex inside a priority queue that sorts them in a 
        // Min heap fashion
        for (Vertex<Integer> v: graph.vertices()){
            pq.offer(new VertexAndDistance(v, distances.get(v)));
        }

        // Uses a greedy algorithm by taking out the minimum value in the priority queue
        // And performs the relaxation on all the end vertices of its outgoing edges
        while(!pq.isEmpty()){
            VertexAndDistance current = pq.poll();
            Vertex<Integer> currentVertex = current.getVertex();

            // If the vertex is part of the line that has the blocked station, skip this 
            // Iteration and go to the next vertex 
            if (blockedStations.containsKey(currentVertex.getElement())){
                    continue;
            }
            for (Edge<Integer> e: graph.outgoingEdges(currentVertex)){
                Vertex<Integer> neighbour = graph.opposite(currentVertex, e);

                // If the vertex is part of the line that has the blocked station, skip this 
                // Iteration and go to the next vertex 
                if (blockedStations.containsKey(currentVertex.getElement())){
                    continue;
                }

                 // Creating all variables necessary for relaxation
                int weight = (e.getElement() == -1) ? 90 : e.getElement();
                int newDistance = distances.get(currentVertex) + weight;
                int oldDistance = distances.get(neighbour);

                // Performs relaxation
                if (newDistance < oldDistance){
                    distances.put(neighbour, newDistance);
                    cloud.put(neighbour.getElement(), currentVertex.getElement());
                    pq.offer(new VertexAndDistance(neighbour, newDistance));
                }
                
            }
            
        }
        
        List<Integer> path = new LinkedList<Integer>();
        Integer current = end; 
        System.out.println("Output: ");
        while (current!= null){
            path.add(0, current);
            current = cloud.get(current);
        }
        for (Integer i: path){
            System.out.print(i+ " ");
        }
        System.out.println();
        System.out.println("Time = " + distances.get(endVertex));
        System.out.println("End of test ---------------");
    
    }

    
     // Main method
    public static void main(String[] args) {
        ParisMetro paris = new ParisMetro();
        readMetro("metro.txt");
        int N1 = Integer.parseInt(args[0]);
        int N2 = Integer.parseInt(args[1]);
        int N3 = Integer.parseInt(args[2]);


        if (N1!= -1 && N2 != -1 && N3!=-1){
            paris.shortestPathWithBlock(N1, N2, N3);
        }
        else if(N1!= -1 && N2 != -1){
            paris.shortestPath(N1, N2);
        }
        else if(N1!=-1){
            paris.printNearbyStations(N1);
            
        }
        else{
            System.out.println("Please enter a number.");
        }


    }
}