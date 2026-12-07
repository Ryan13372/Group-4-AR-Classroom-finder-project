package teamwork_project_wireframe;

import java.util.ArrayList;

//code by Yash
public class Node {
	int x;
	int y;
	int id;
	ArrayList<Node> neighbours;
	
	public Node(int x, int y, int id) {
		this.x = x;
		this.y = y;
		this.id = id;
		this.neighbours = new ArrayList<Node>();
	}
	
	
	
	@Override
	public String toString() {
		return "Node [id = " + id + "]";
	}



	public double distanceTo(Node other) {
		double dx = this.x - other.x;
		double dy = this.y - other.y;
		
		return Math.sqrt(dx * dx + dy * dy);
	}
	
	public ArrayList<Node> pathTo(Node target, ArrayList<Node> currentPath) {
		if (this == target) {
			ArrayList<Node> newPath = new ArrayList<Node>();
			for (Node node : currentPath)
				newPath.add(node);
			newPath.add(this);
			return newPath;
		} else {
			ArrayList<ArrayList<Node>> allPaths = new ArrayList<ArrayList<Node>>();
			for (Node n : this.neighbours) {
				if (!currentPath.contains(n)) {
					ArrayList<Node> newPath = new ArrayList<Node>();
					for (Node node : currentPath)
						newPath.add(node);
					newPath.add(this);
					allPaths.add(n.pathTo(target, newPath));
				}
			}
			double shortestLength = Double.POSITIVE_INFINITY;
			ArrayList<Node> shortestPath = null;
			for (ArrayList<Node> path : allPaths) {
				double pathLength = 0;
				if (path == null)
					continue;
				for (int i = 0; i < path.size() - 1; i++) {
					Node node1 = path.get(i);
					Node node2 = path.get(i + 1);
					pathLength += node1.distanceTo(node2);
				}
				if (pathLength < shortestLength) {
					shortestLength = pathLength;
					shortestPath = path;
				}
			}
			return shortestPath;
		}
	}

}
