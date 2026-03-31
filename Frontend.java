import java.util.List;
import java.util.NoSuchElementException;

public class Frontend implements FrontendInterface {
	
	private BackendInterface backend;
	
	public Frontend(BackendInterface backend) {
        this.backend = backend;
    }
	/**
     * Returns an HTML fragment that can be embedded within the body of a
     * larger html page.  This HTML output should include:
     * - a text input field with the id="start", for the start location
     * - a text input field with the id="end", for the destination
     * - a button labelled "Find Shortest Path" to request this computation
     * Ensure that these text fields are clearly labelled, so that the user
     * can understand how to use them.
     * @return an HTML string that contains input controls that the user can
     *         make use of to request a shortest path computation
     */
	@Override
	public String generateShortestPathPromptHTML() {
		return "<div>" +
        "<label for='start'>Start Location:</label>" + 
        "<input type='text' id='start' name='start'/> <br>" +
        "<label for='end'>End Location:</label>" +
        "<input type='text' id='end' name='end'> <br>" +
        "<button>Find Shortest Path</button>" +
        "</div>";
	}
	/**
	 * Returns an HTML fragment that can be embedded within the body of a
	 * larger html page.  This HTML output should include:
	 * - a paragraph (p) that describes the path's start and end locations
	 * - an ordered list (ol) of locations along that shortest path
	 * - a paragraph (p) that includes the total travel time along this path
	 * Or if there is no such path, the HTML returned should instead indicate 
	 * the kind of problem encountered.
	 * @param start is the starting location to find a shortest path from
	 * @param end is the destination that this shortest path should end at
	 * @return an HTML string that describes the shortest path between these
	 *         two locations
	 */
	@Override
	public String generateShortestPathResponseHTML(String start, String end) {
		//here we set up a try catch block
		 try {
			 //then we call the find locations method and the shortest times method
			 //and we store the locations in the variabe path and the times in the variable times
			 List<String> path = backend.findLocationsOnShortestPath(start, end);
			 List<Double> times = backend.findTimesOnShortestPath(start, end);
			 //we then set up a total time variable
			 double totalTimeAmount = 0.0;
			 //we add to the variable by iterating through our times list
			 for(double i: times) {
				 totalTimeAmount += i;
			 }
			 //we then set up a string builder
			 StringBuilder html = new StringBuilder();
			 //then we append parts of that should be contained in our html along
			 //with the the start and end location variables
			 html.append("<p>Shortest Path From: ").append(start)
			 .append(" to ").append(end).append(":</p>\n");
			 html.append("<ol>\n");
			 //then we set up an ordered list listing all of the paths
			 for(String paths: path) {
				 html.append("<li>").append(paths).append("</li>\n");
			 }
			 //then we end the ordered list
			 html.append("</ol>\n");
			 //after that we append the total time to our html
			 html.append("<p>Total travel time: ").append(totalTimeAmount).append("</p>");
			 //and then we return our html fragment as a string
			 return html.toString();
		 }catch(Exception e) {
			 //if it does not work or an error occurs we return this statement
			 return "<p>Could not find path from " + start + " to " + end + ".</p>";
		 }
	}
	/**
	 * Returns an HTML fragment that can be embedded within the body of a
	 * larger html page.  This HTML output should include:
	 * - a text input field with the id="from", for the start location
	 * - a button labelled "Furthest Destination From" to submit this request
	 * Ensure that this text field is clearly labelled, so that the user
	 * can understand how to use it.
	 * @return an HTML string that contains input controls that the user can
	 *         make use of to request a furthest destination calculation
	 */
	@Override
	public String generateFurthestDestinationFromPromptHTML() {
		return "<div>" +
	               "<label for='from'>Start Location:</label>" +
	               "<input type='text' id='from' name='from'><br>" +
	               "<button>Furthest Destination From</button>" +
	               "</div>";
	}
	/**
	 * Returns an HTML fragment that can be embedded within the body of a
	 * larger html page.  This HTML output should include:
	 * - a paragraph (p) that describes the starting point being searched from
	 * - a paragraph (p) that describes the furthest destination found
	 * - an ordered list (ol) of locations on the path between these locations
	 * Or if there is no such destination, the HTML returned should instead 
	 * indicate the kind of problem encountered.
	 * @param start is the starting location to find the furthest dest from
	 * @return an HTML string that describes the furthest destination from the
	 *        specified start location
	 */
	@Override
	public String generateFurthestDestinationFromResponseHTML(String start) {
		//here we set up a try catch block
		try {
			//then we call the farthest destination method on our backend and name it target destination
			String targetDestination = backend.getFurthestDestinationFrom(start);
			//we then make a list the stores the locations along the path
			List<String> path = backend.findLocationsOnShortestPath(start, targetDestination);
			//we then set up a string builder and call it html
			StringBuilder html = new StringBuilder();
			//then we append parts we want our html to contain
			html.append("<p>Starting Point: ").append(start).append("</p>\n");
			html.append("<p>Furthest destination: ").append(targetDestination).append("</p>\n");
			html.append("<ol>\n");
			//then we iterate through our locations list and make an ordered list
			for(String currentPath: path) {
				html.append("<li>").append(currentPath).append("</li>\n");
			}
			//we then end our ordered list
			html.append("</ol>");
			//we then return our html fragment as a string
			return html.toString();
		}catch(Exception e) {
			//if an error occurs we return this error message
			return "<p>Was not able to find furthest destination from " + start + ".</p>";
		}
	}

}
