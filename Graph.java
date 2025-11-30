import net.datastructures.AdjacencyMapGraph;
import net.datastructures.Edge;
import net.datastructures.Vertex;

public class Graph<V, E>{
    AdjacencyMapGraph<V,E> graph;
    // Under the assumption that the graph is directed. 
    public Graph(){
        graph = new AdjacencyMapGraph<V,E>(true);
    }

    public Vertex<V> opposite(Vertex<V> v, Edge<E> e){return graph.opposite(v, e);}

    public Iterable<Vertex<V>> vertices() { return graph.vertices(); }

    public int numVertices() { return graph.numVertices(); }

    public int numEdges() {return graph.numEdges();}

    public Iterable<Edge<E>> edges() { return graph.edges(); }

    public int outDegree(Vertex<V> v) throws IllegalArgumentException { return graph.outDegree(v);}

    public Iterable<Edge<E>> outgoingEdges(Vertex<V> v) throws IllegalArgumentException {return graph.outgoingEdges(v);}

    public int inDegree(Vertex<V> v) throws IllegalArgumentException {return graph.inDegree(v);}

    public Iterable<Edge<E>> incomingEdges(Vertex<V> v) throws IllegalArgumentException {return graph.incomingEdges(v);}

    public Vertex<V>[] endVertices(Edge<E> e) throws IllegalArgumentException {return graph.endVertices(e);}

    public Vertex<V> insertVertex(V element) {return graph.insertVertex(element);}

    public Edge<E> insertEdge(Vertex<V> u, Vertex<V> v, E element) throws IllegalArgumentException {return graph.insertEdge(u, v, element);}

    public void removeVertex(Vertex<V> v) throws IllegalArgumentException {graph.removeVertex(v);}

    public void removeEdge(Edge<E> e) throws IllegalArgumentException {graph.removeEdge(e);} 

    // Only method created by student
    public Vertex<V> getInnerVertexByElement(V element) {return graph.getInnerVertexByElement(element);}

    public String toString(){return graph.toString();}








        








}