# Campus Shortest Path Finder

A Java application that computes shortest walking routes between UW–Madison campus locations using Dijkstra’s algorithm on a directed, weighted graph.

This project models campus buildings and landmarks as graph nodes and walking times as weighted edges. It loads graph data from a `.dot` file, computes shortest paths between locations, and generates HTML fragments for displaying route results in a web-style frontend.

## Features

- Loads campus location and edge-weight data from a DOT-format graph file
- Computes shortest paths between two campus locations
- Returns both:
  - the ordered list of locations on the route
  - the travel times between each step on the route
- Identifies the furthest reachable destination from a starting point
- Generates HTML output for route prompts and route results
- Includes unit and integration-style tests for graph, backend, and frontend behavior

## Technical Highlights

- **Dijkstra’s algorithm** for shortest path computation
- **Directed weighted graph** representation
- **Priority queue-based search**
- **Custom map / hash table abstractions**
- **Interface-based frontend/backend design**
- **JUnit testing**
- Parsing graph data from a real campus dataset (`campus.dot`)

## Project Structure

### Core graph / algorithms
- `BaseGraph.java` — base directed weighted graph implementation
- `GraphADT.java` — graph interface
- `DijkstraGraph.java` — shortest path implementation using Dijkstra’s algorithm
- `MapADT.java` — map interface
- `HashtableMap.java` — custom hash table implementation
- `PlaceholderMap.java` — support map used in staged development/testing

### Backend
- `BackendInterface.java` — backend contract
- `Backend.java` — loads graph data and exposes shortest path / travel-time functionality
- `BackendIntegrationTests.java` — backend-oriented tests

### Frontend
- `FrontendInterface.java` — frontend contract
- `Frontend.java` — generates HTML fragments for prompts and route results
- `FrontendTests.java` — frontend tests

### Support / staged integration files
- `Backend_Placeholder.java`
- `Graph_Placeholder.java`
- `TrialGraph.java`

These placeholder/support files were part of the staged development structure for the assignment and were used to test components independently before full integration.

## My Contributions

My work in this project focused on implementing and integrating shortest-path functionality across the graph, backend, and frontend layers. Key contributions included:

- implementing Dijkstra-based shortest path logic
- reconstructing shortest path routes from predecessor-linked search nodes
- loading campus graph data from a DOT file into the graph structure
- computing path segment travel times from graph edges
- writing tests for correctness and edge cases
- contributing to frontend/backend integration through interface-based design

## How It Works

1. The application loads campus graph data from `campus.dot`
2. Locations are stored as graph nodes
3. Walking times between locations are stored as weighted directed edges
4. Dijkstra’s algorithm computes the lowest-cost path between a start and end location
5. The backend returns route data and travel times
6. The frontend formats the result as HTML for display

## Example Functionality

Example user flow:
- Enter a start location
- Enter a destination
- Request the shortest path
- Receive:
  - an ordered list of locations along the path
  - the total travel time

The project also supports finding the furthest reachable destination from a given starting point.

## Testing

The project includes tests for:
- shortest path correctness
- path cost calculations
- backend integration behavior
- frontend HTML generation
- edge cases and invalid inputs

## Notes

This project was developed as part of a team-based university assignment. Some placeholder classes are included because the assignment used staged role-based development and integration across frontend, backend, and graph components.

## Future Improvements

- package organization / cleanup of support files
- more polished user interface beyond HTML fragments
- clearer command-line or web app entry point
- expanded test coverage and example outputs
