import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class FrontendTests {
	
	//this test tests the generateShortestPathPromptHTML method
	@Test
	public void roleTestOne() {
		//here we set up a dummyBackend with the backend placeholder inserting an instance of trial graph
		BackendInterface dummyBackend = new Backend_Placeholder(new TrialGraph());
		//then we set up dummyFronted and instantiate an instance of frontend with the dummyBackend
		Frontend dummyFrontend = new Frontend(dummyBackend);
		//than we run the method were testing on the frontend
		String html = dummyFrontend.generateShortestPathPromptHTML();
		//then we make sure the output equals what we want it to
		assertTrue(html.equals("<div>" +
        "<label for='start'>Start Location:</label>" +
        "<input type='text' id='start' name='start'/> <br>" +
        "<label for='end'>End Location:</label>" +
        "<input type='text' id='end' name='end'> <br>" +
        "<button>Find Shortest Path</button>" +
        "</div>"));
	}
	//this test tests the generateFurthestDestinationFromPromptHTML method
	@Test
	public void roleTestTwo() {
		//here we set up a dummyBackend with the backend placeholder inserting an instance of trial graph
		BackendInterface dummyBackend = new Backend_Placeholder(new TrialGraph());
		//then we set up dummyFronted and instantiate an instance of frontend with the dummyBackend
		Frontend dummyFrontend = new Frontend(dummyBackend);
		//than we run the method were testing on the frontend
		String html = dummyFrontend.generateFurthestDestinationFromPromptHTML();
		//then we make sure the output equals what we want it to
		assertTrue(html.equals("<div>" +
	               "<label for='from'>Start Location:</label>" +
	               "<input type='text' id='from' name='from'><br>" +
	               "<button>Furthest Destination From</button>" +
	               "</div>"));
	}
	//this test tests the generateShortestPathResponseHTML method
	@Test
	public void roleTestThree() {
		//here we set up a dummyBackend with the backend placeholder inserting an instance of trial graph
		BackendInterface dummyBackend = new Backend_Placeholder(new TrialGraph());
		//then we set up dummyFronted and instantiate an instance of frontend with the dummyBackend
		Frontend dummyFrontend = new Frontend(dummyBackend);
		//than we run the method were testing on the frontend
		String html = dummyFrontend.generateShortestPathResponseHTML("Bascom Hall", "Memorial Union");
		//then we make sure the output equals what we want it to
		assertTrue(html.equals("<p>Shortest Path From: Bascom Hall to Memorial Union:</p>" + "\n" +
		"<ol>" + "\n" + "<li>Bascom Hall</li>" + "\n" + "<li>Library Mall</li>" + "\n" +
		"<li>Memorial Union</li>" + "\n" + "</ol>" + "\n" + "<p>Total travel time: 6.0</p>"));
		
	}
	//this test tests the generateFurthestDestinationFromResponseHTML method
	@Test
	public void roleTestFour() {
		//here we set up a dummyBackend with the backend placeholder inserting an instance of trial graph
		BackendInterface dummyBackend = new Backend_Placeholder(new TrialGraph());
		//then we set up dummyFronted and instantiate an instance of frontend with the dummyBackend
		Frontend dummyFrontend = new Frontend(dummyBackend);
		//than we run the method were testing on the frontend
		String html = dummyFrontend.generateFurthestDestinationFromResponseHTML("Bascom Hall");
		//then we make sure the output equals what we want it to
		assertTrue(html.equals(
		  "<p>Starting Point: Bascom Hall</p>" + "\n"
		+ "<p>Furthest destination: Memorial Union</p>" + "\n" 
		+ "<ol>" + "\n" 
		+ "<li>Bascom Hall</li>" + "\n" 
		+ "<li>Library Mall</li>" + "\n" 
		+ "<li>Memorial Union</li>" + "\n" 
		+ "</ol>"));
		
		
		
		
		
		
		
		

		
	}
	
	
	
	
	
        

}
