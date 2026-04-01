# Campus Shortest Path Finder

Java project that finds shortest walking paths between UW–Madison campus locations using Dijkstra’s algorithm and graph data loaded from a `.dot` file.

The project models campus buildings as nodes and walking times as weighted directed edges. It can load campus map data, compute shortest paths between two locations, return the locations and travel times along the route, and generate HTML fragments for displaying results. The repo includes graph, backend, and frontend components along with tests. :contentReference[oaicite:0]{index=0} :contentReference[oaicite:1]{index=1} :contentReference[oaicite:2]{index=2}

## Features

- Load campus graph data from `campus.dot`
- Compute shortest paths between two locations
- Return the ordered list of locations along a route
- Return the travel times between each step of the route
- Find the furthest reachable destination from a starting location
- Generate HTML output for shortest-path and furthest-destination results
- Include tests for graph, backend, and frontend behavior

## Main Concepts Used

- Dijkstra’s shortest path algorithm
- Directed weighted graphs
- Priority queues
- Graph and map abstractions
- Interface-based frontend/backend design
- JUnit testing

## Project Files

- `DijkstraGraph.java` — shortest path logic using Dijkstra’s algorithm
- `BaseGraph.java` — base graph implementation
- `Backend.java` — loads graph data and returns path/timing results
- `Frontend.java` — generates HTML for displaying route results
- `HashtableMap.java` — custom hash table implementation
- `campus.dot` — graph data for campus locations and walking times

## My Work

In this project, I worked on the shortest-path logic, backend graph loading, frontend HTML generation, and testing.

More specifically, I worked with:
- implementing Dijkstra-based shortest path computation
- reconstructing paths from predecessor-linked search nodes
- loading graph data from a DOT file into the backend
- returning both route locations and edge-by-edge travel times
- writing tests for correctness and edge cases

## Notes

Some placeholder and support files are included to reflect the staged development and integration structure used during the project.
