// === CS400 File Header Information ===
// Name: <your full name>
// Email: <your @wisc.edu email address>
// Group and Team: <your group name: two letters, and team color>
// Group TA: <name of your group's ta>
// Lecturer: <name of your lecturer>
// Notes to Grader: <optional extra notes>

import java.util.PriorityQueue;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


/**
 * This class extends the BaseGraph data structure with additional methods for
 * computing the total cost and list of node data along the shortest path
 * connecting a provided starting to ending nodes. This class makes use of
 * Dijkstra's shortest path algorithm.
 */
public class DijkstraGraph<NodeType, EdgeType extends Number>
        extends BaseGraph<NodeType, EdgeType>
        implements GraphADT<NodeType, EdgeType> {

    /**
     * While searching for the shortest path between two nodes, a SearchNode
     * contains data about one specific path between the start node and another
     * node in the graph. The final node in this path is stored in its node
     * field. The total cost of this path is stored in its cost field. And the
     * predecessor SearchNode within this path is referened by the predecessor
     * field (this field is null within the SearchNode containing the starting
     * node in its node field).
     *
     * SearchNodes are Comparable and are sorted by cost so that the lowest cost
     * SearchNode has the highest priority within a java.util.PriorityQueue.
     */
    protected class SearchNode implements Comparable<SearchNode> {
        public Node node;
        public double cost;
        public SearchNode predecessor;

        public SearchNode(Node node, double cost, SearchNode predecessor) {
            this.node = node;
            this.cost = cost;
            this.predecessor = predecessor;
        }

        public int compareTo(SearchNode other) {
            if (cost > other.cost)
                return +1;
            if (cost < other.cost)
                return -1;
            return 0;
        }
    }

    /**
     * Constructor that sets the map that the graph uses.
     */
    public DijkstraGraph() {
        super(new PlaceholderMap<>());
    }

    /**
     * This helper method creates a network of SearchNodes while computing the
     * shortest path between the provided start and end locations. The
     * SearchNode that is returned by this method is represents the end of the
     * shortest path that is found: it's cost is the cost of that shortest path,
     * and the nodes linked together through predecessor references represent
     * all of the nodes along that shortest path (ordered from end to start).
     *
     * @param start the data item in the starting node for the path
     * @param end   the data item in the destination node for the path
     * @return SearchNode for the final end node within the shortest path
     * @throws NoSuchElementException when no path from start to end is found
     *                                or when either start or end data do not
     *                                correspond to a graph node
     */
    protected SearchNode computeShortestPath(NodeType start, NodeType end) {
    	//here we initialize an empty queue which is where we store the
    	//current search nodes
    	PriorityQueue<SearchNode> storageQueue = new PriorityQueue<>();
    	//then we access the actual node object for the starting node
    	Node startingNode = nodes.get(start);
    	//we create a new search node using the starting node we just created
    	SearchNode startSearchNode = new SearchNode(startingNode, 0.0, null);
    	//this is an instance of the PlaceholderMap which is where we keep
    	//track of nodes we have already visited
    	PlaceholderMap<Node, Boolean> visited = new PlaceholderMap<>();
    	//we declare a new search node variable
    	SearchNode lowestCostSearchNode;
    	//we declare a new node variable
    	Node lowestCostNode;
    	//we declare another new node variable
    	Node neighborNode;
    	//then we make a variable to keep track of the total cost
    	double totalCost;
    	//we start off by adding the search node we created above as the first node to the q
    	storageQueue.add(startSearchNode);
    	//after that a while loop is set up to iterate through the storage queue
    	while(!storageQueue.isEmpty()) {
    		//we then pop the first search node off the queue
    		lowestCostSearchNode = storageQueue.poll();
    		//this is where the actual node is extracted and stored in the variable lowest cost node
    		lowestCostNode = lowestCostSearchNode.node;
    		//here we check if the node has been visited yet and if yes we do not insert
    		if(visited.containsKey(lowestCostNode)) {
    			continue;
    		}else {
    			visited.put(lowestCostNode, true);
    		}
    		//then we check if the node is equal to the end
    		//and if it is we exit and return that node
    		if(lowestCostNode.data.equals(end)) {
    			return lowestCostSearchNode;
    		}else {
    			//if we have not yet found the end node we need to
    			//we search through all of the edges our current node has
    			//so that we can visit through the additional paths we have to
    			//visit and also so we can find the cost of the edges which is 
    			//what we have to store in our total cost variable
    			for (Edge edge : lowestCostNode.edgesLeaving) {
    				neighborNode = edge.successor;
    				if(!visited.containsKey(neighborNode)) {
    					totalCost = lowestCostSearchNode.cost + edge.data.doubleValue();
    					storageQueue.add(new SearchNode(neighborNode, totalCost, lowestCostSearchNode));
    				}
    			    // inside here, you can access:
    			    // edge.successor (neighbor)
    			    // edge.data.doubleValue() (weight)
    			}
    		}
    	}
    	throw new NoSuchElementException("No path found from start to end.");
    }

    /**
     * Returns the list of data values from nodes along the shortest path
     * from the node with the provided start value through the node with the
     * provided end value. This list of data values starts with the start
     * value, ends with the end value, and contains intermediary values in the
     * order they are encountered while traversing this shorteset path. This
     * method uses Dijkstra's shortest path algorithm to find this solution.
     *
     * @param start the data item in the starting node for the path
     * @param end   the data item in the destination node for the path
     * @return list of data item from node along this shortest path
     */
    public List<NodeType> shortestPathData(NodeType start, NodeType end) {
    	//here we call the computeShortestPath method with our start and end node
    	SearchNode currentShortestPathNode = computeShortestPath(start, end);
    	//than we make an empty list called storageList
    	List<NodeType> storageList = new LinkedList<>();
    	//then we continue adding the nodes predecessor to the storage list
    	//until the predecessor is null which means the end of the path
    	while(currentShortestPathNode != null) {
    		storageList.add(currentShortestPathNode.node.data);
    		currentShortestPathNode = currentShortestPathNode.predecessor;
    	}
    	//then we reverse the storage list so that it is in correct order
    	Collections.reverse(storageList);
    	//then we return the list
    	return storageList;
	}

    /**
     * Returns the cost of the path (sum over edge weights) of the shortest
     * path freom the node containing the start data to the node containing the
     * end data. This method uses Dijkstra's shortest path algorithm to find
     * this solution.
     *
     * @param start the data item in the starting node for the path
     * @param end   the data item in the destination node for the path
     * @return the cost of the shortest path between these nodes
     */
    public double shortestPathCost(NodeType start, NodeType end) {
    	//here we call the computeShortestPath method with our start and end node
    	SearchNode shortestPathNode = computeShortestPath(start, end);
    	//then we get the actual cost of that path by using the cost variable
    	double val = shortestPathNode.cost;
    	//we then return the cost
    	return val;
    }

    // TODO: implement 3+ tests in step 4.1
    //this test is based off the graph we went over in lecture
    @Test
    public void testOne() {
    	//here we make an instance of the Dijkstra graph 
    	DijkstraGraph trialGraph = new DijkstraGraph();
    	//here we insert our nodes into the graph
    	trialGraph.insertNode("A");
    	trialGraph.insertNode("B");
    	trialGraph.insertNode("C");
    	trialGraph.insertNode("D");
    	trialGraph.insertNode("E");
    	trialGraph.insertNode("F");
    	trialGraph.insertNode("G");
    	trialGraph.insertNode("H");
    	//then here we insert our edges
    	trialGraph.insertEdge("A", "B", 4);
    	trialGraph.insertEdge("A", "E", 15);
    	trialGraph.insertEdge("A", "C", 2);
    	trialGraph.insertEdge("B", "D", 1);
    	trialGraph.insertEdge("B", "E", 10);
    	trialGraph.insertEdge("C", "D", 5);
    	trialGraph.insertEdge("D", "F", 0);
    	trialGraph.insertEdge("D", "E", 3);
    	trialGraph.insertEdge("E", "F", 2);
    	trialGraph.insertEdge("F", "H", 4);
    	trialGraph.insertEdge("G", "H", 4);
    	//here we call the shortest path data method on the trial graph and 
    	//store it in the variable actual list result
    	List<String> actualListResult = trialGraph.shortestPathData("A", "E");
    	//then we store the cost of the path in the actual cost variable
    	double actualCost = trialGraph.shortestPathCost("A", "E");
    	//then we make an empty list which contains the path were expecting
    	List<String> expectedListResult = new ArrayList<>();
    	//then here we insert our nodes
    	expectedListResult.add("A");
    	expectedListResult.add("B");
    	expectedListResult.add("D");
    	expectedListResult.add("E");
    	//then we set up the expected cost
    	double expectedCost = 8.0;
    	//and here we have our assert statements
    	assertTrue(actualListResult.equals(expectedListResult));
    	assertTrue(actualCost == expectedCost);
    }
    //here we test with the same graph from lecture but with a different path
    @Test
    public void testTwo() {
    	//here we make an instance of the Dijkstra graph 
    	DijkstraGraph trialGraph = new DijkstraGraph();
    	//here we insert our nodes into the graph
    	trialGraph.insertNode("A");
    	trialGraph.insertNode("B");
    	trialGraph.insertNode("C");
    	trialGraph.insertNode("D");
    	trialGraph.insertNode("E");
    	trialGraph.insertNode("F");
    	trialGraph.insertNode("G");
    	trialGraph.insertNode("H");
    	//then here we insert our edges
    	trialGraph.insertEdge("A", "B", 4);
    	trialGraph.insertEdge("A", "E", 15);
    	trialGraph.insertEdge("A", "C", 2);
    	trialGraph.insertEdge("B", "D", 1);
    	trialGraph.insertEdge("B", "E", 10);
    	trialGraph.insertEdge("C", "D", 5);
    	trialGraph.insertEdge("D", "F", 0);
    	trialGraph.insertEdge("D", "E", 3);
    	trialGraph.insertEdge("E", "F", 2);
    	trialGraph.insertEdge("F", "H", 4);
    	trialGraph.insertEdge("G", "H", 4);
    	//here we call the shortest path data method on the trial graph and 
    	//store it in the variable actual list result
    	List<String> actualListResult = trialGraph.shortestPathData("A", "F");
    	//then we store the cost of the path in the actual cost variable
    	double actualCost = trialGraph.shortestPathCost("A", "F");
    	//then we make an empty list which contains the path were expecting
    	List<String> expectedListResult = new ArrayList<>();
    	//then here we insert our nodes
    	expectedListResult.add("A");
    	expectedListResult.add("B");
    	expectedListResult.add("D");
    	expectedListResult.add("F");
    	//then we set up the expected cost
    	double expectedCost = 5.0;
    	//and here we have our assert statements
    	assertTrue(actualListResult.equals(expectedListResult));
    	assertTrue(actualCost == expectedCost);
    }
    //this test makes sure that the shortestPathData
    //method throws an exception when we call the method
    //on a path that does not exist within the graph
    @Test
    public void testThree() {
    	//here we make an instance of the Dijkstra graph 
        DijkstraGraph<String, Integer> trialGraph = new DijkstraGraph<>();
        //here we insert our nodes
        trialGraph.insertNode("A");
        trialGraph.insertNode("B");
        trialGraph.insertNode("C");
        trialGraph.insertNode("D");
        //we insert edges but not connecting A to D because
        //the goal of this test is to make sure an exception is thrown
        trialGraph.insertEdge("A", "B", 1);
        trialGraph.insertEdge("B", "C", 2);
        //then we set up our assert statements
        assertThrows(NoSuchElementException.class, () -> {
        	trialGraph.shortestPathData("A", "D");});
        assertThrows(NoSuchElementException.class, () -> {
        	trialGraph.shortestPathCost("A", "D");
        });
    }
}

