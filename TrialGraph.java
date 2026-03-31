import java.util.List;

public class TrialGraph implements GraphADT<String, Double> {
    @Override
    public List<String> shortestPathData(String start, String end) {
        return List.of("Bascom Hall", "Library Mall", "Memorial Union");
    }

    @Override
    public List<String> getAllNodes() {
        return List.of("Bascom Hall", "Library Mall", "Memorial Union");
    }

	@Override
	public boolean insertNode(String data) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean removeNode(String data) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean containsNode(String data) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int getNodeCount() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean insertEdge(String pred, String succ, Double weight) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean removeEdge(String pred, String succ) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean containsEdge(String pred, String succ) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Double getEdge(String pred, String succ) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int getEdgeCount() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public double shortestPathCost(String start, String end) {
		// TODO Auto-generated method stub
		return 0;
	}

    // Add any other methods your placeholder backend might call
}

