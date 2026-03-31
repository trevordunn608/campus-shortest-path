import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

public class BackendIntegrationTests {
	//this is our first test where we test all of locations in a locations list
	//and which locations should be on the lowest path data
	@Test
	public void testOne() {
		//here we set up a trial graph to pass into the backend
		GraphADT trialGraph = new Graph_Placeholder();
		//we instantiate the backend using the constructor and trial graph
		BackendInterface trialBackend = new Backend(trialGraph);
		//we make a list locationsList where we call the getListOfAllLocations on the backend
		List<String> locationsList = trialBackend.getListOfAllLocations();
		//we then make expectedList which is where we insert strings into
		List<String> expectedList = new ArrayList<>();
		expectedList.add("Union South");
		expectedList.add("Computer Sciences and Statistics");
		expectedList.add("Weeks Hall for Geological Sciences");
		//then we make an assertTrue statement making sure the expectedList and locationsList are equal
		assertTrue(locationsList.equals(expectedList));
		//here we make a locationsOnPathList where we call findLocationsOnShortestPath on backend
		List<String> locationsOnPathList = trialBackend.findLocationsOnShortestPath("Union South", "Weeks Hall for Geological Sciences");
		//then we make an assert statement comparing the locationsOnPathList to the expectedList
		assertTrue(locationsOnPathList.equals(expectedList));
	}
	//this is our second test where we test weather the furthest destination
	//is properly returned and weather the times are what we expect them to be
	@Test
	public void testTwo() {
		//here we set up a trial graph to pass into the backend
		GraphADT trialGraph = new Graph_Placeholder();
		//we instantiate the backend using the constructor and trial graph
		BackendInterface trialBackend = new Backend(trialGraph);
		//then we call the getFurthestDestination method on the backend
		String furthestDestination = trialBackend.getFurthestDestinationFrom("Union South");
		//we set up an expected string variable
		String expectedString = "Weeks Hall for Geological Sciences";
		//then we make sure the expected is equal to the string that getFurthestDestination returned
		assertTrue(furthestDestination.equals(expectedString));
		//here we make a list timesList and we call findTimesOnShortestPath
		List<Double> timesList = trialBackend.findTimesOnShortestPath("Union South", "Weeks Hall for Geological Sciences");
		//here we make a list expectedTimesList adding values 1 and 2
		List<Double> expectedTimesList = new ArrayList<>();
		expectedTimesList.add(1.0);
		expectedTimesList.add(2.0);
		//then we use an assert statement to make sure the two lists are equivalent
		assertEquals(timesList, expectedTimesList);
	}
	//this is the test where we test to make sure that the loadGraphData function
	//does not throw an exception
	@Test
	public void testThree() {
		//here we set up a trial graph to pass into the backend
		GraphADT trialGraph = new Graph_Placeholder();
		//we instantiate the backend using the constructor and trial graph
		BackendInterface trialBackend = new Backend(trialGraph);
		//than we make an assert does not throw statement with us calling load graph data on the backend
		assertDoesNotThrow(() -> trialBackend.loadGraphData("/Users/jackblack/workspace 2/P211/src/campus.dot"));
	}
		
		
}
	
	


