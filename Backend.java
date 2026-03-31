import java.io.File;
import java.io.IOException;
import java.util.*;

/**
 * This class makes use of a GraphADT to perform shortest path computations.
 */
public class Backend implements BackendInterface {

    private GraphADT<String, Double> graph = null;
    
   /*
   * Constructor for Backend
   * @param graph object to store the backend's graph data
   */
   public Backend(GraphADT<String,Double> graph) {
    this.graph = graph;
   }

   /**
   * Loads graph data from a dot file.  If a graph was previously loaded, this
   * method should first delete the contents (nodes and edges) of the existing 
   * graph before loading a new one.
   * @param filename the path to a dot file to read graph data from
   * @throws IOException if there was any problem reading from this file
   */
   @Override
   public void loadGraphData(String filename) throws IOException {
    
    //Delete all contents of previous graph if there were any.
    List<String> allNodes = graph.getAllNodes();
    if (!allNodes.isEmpty()) {
        for (String node : allNodes) {
            graph.removeNode(node);
        }
    }

    //Add data from dot file into the graph.
    try (Scanner scanner = new Scanner(new File(filename))) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            //Call helper method to parse line and add data to graph.
            parseLine(line);
        }
    } catch (IOException e) {
        throw new IOException("There was a problem with loading the file: " + filename);
    }
   }

   /**
    * Helper method to parse data for each line in the dot file and add its 
    * data to the graph.
    */
    private void parseLine(String line) {
        String predecessor = "";
        String sucessor = "";
        String edgeWeight = "";

        boolean withinQuotes = false;
        boolean withinEdge = false;
        int quoteCount = 0;

        line.trim();
        for (int i = 0; i < line.length(); i++) {
            char currChar = line.charAt(i);

            //Check if current character is within quotes.
            if (currChar == '"') {
                quoteCount++;
                withinQuotes = !withinQuotes;

            //Predecessor should start at the first quotation mark.
            } else if (withinQuotes && quoteCount == 1) {
                predecessor += currChar;
                
            //Sucessor should start at the third quotation mark.
            } else if (withinQuotes && quoteCount == 3) {
                sucessor += currChar;

            //Equal sign signals the start of the edge weight value, bracket signals the end.
            } else if (currChar == '=' || currChar == ']') {
                withinEdge = !withinEdge;
            } else if (withinEdge) {
                edgeWeight += currChar;
            }
        }

        //Insert data into graph
        if (!predecessor.equals("")) { graph.insertNode(predecessor); }
        if (!sucessor.equals("")) { graph.insertNode(sucessor); }
        if (!edgeWeight.equals("")) { graph.insertEdge(predecessor, sucessor, Double.parseDouble(edgeWeight)); }
    }
    

   /**
   * Returns a list of all locations (node data) available in the graph.
   * @return list of all location names
   */
   @Override
   public List<String> getListOfAllLocations() {
    return graph.getAllNodes();
   }

   /**
   * Return the sequence of locations along the shortest path from 
   * startLocation to endLocation, or an empty list if no such path exists.
   * @param startLocation the start location of the path
   * @param endLocation the end location of the path
   * @return a list with the nodes along the shortest path from startLocation 
   *         to endLocation, or an empty list if no such path exists
   */
   @Override
   public List<String> findLocationsOnShortestPath(String startLocation, String endLocation) {
    return graph.shortestPathData(startLocation, endLocation);
   }
   
   /**
   * Return the walking times in seconds between each two nodes on the 
   * shortest path from startLocation to endLocation, or an empty list of no 
   * such path exists.
   * @param startLocation the start location of the path
   * @param endLocation the end location of the path
   * @return a list with the walking times in seconds between two nodes along 
   *         the shortest path from startLocation to endLocation, or an empty 
   *         list if no such path exists
   */
   @Override
   public List<Double> findTimesOnShortestPath(String startLocation, String endLocation) {
    
    //First, get the path itself in terms of its locations.
    List<String> shortestPath = graph.shortestPathData(startLocation, endLocation);
    List<Double> times = new ArrayList<>();

    //End the loop one iteration early to avoid index out of bounds.
    for (int i = 0; i < shortestPath.size()-1; i++) {
        String pred = shortestPath.get(i);
        String suc = shortestPath.get(i+1);

        //Add the current edge weight to list of edges.
        times.add(graph.getEdge(pred, suc));
    }

    return times;
   }

   /**
   * Returns the most distant location (the one that takes the longest time to 
   * reach) when comparing all shortest paths that begin from the provided 
   * startLocation.
   * @param startLocation the location to find the most distant location from
   * @return the most distant location (the one that takes the longest time to 
   *         reach which following the shortest path)
   * @throws NoSuchElementException if startLocation does not exist, or if
   *         there are no other locations that can be reached from there
   */
   @Override
   public String getFurthestDestinationFrom(String startLocation) throws NoSuchElementException {
    //Array to hold travel times to each location.
    List<Double> times = new ArrayList<>();
    String furthestDestination = "";
    
    //Check if given location exists.
    if (!graph.containsNode(startLocation)) {
        throw new NoSuchElementException("Location does not exist.");
    }

     //Check the amount of time it takes to reach each location.
     List<String> allLocations = graph.getAllNodes();
     for (int i = 0; i < allLocations.size(); i++) {
        String currLocation = allLocations.get(i);
        //Compare to each location except the given location.
        if (!currLocation.equals(startLocation)) {

            double currTime = graph.shortestPathCost(startLocation, currLocation);
            times.add(currTime);

            //Iterate through list of times to see if there is a more distant location.
            for (double time : times) {
                if (currTime > time) {
                    furthestDestination = currLocation;
                }
            }
        }
     }
    
     return furthestDestination;
   }
}

