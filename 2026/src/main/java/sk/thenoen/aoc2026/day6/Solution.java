package sk.thenoen.aoc2026.day6;

import org.w3c.dom.Node;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import sk.thenoen.aoc.Utils;

public class Solution {

	public long solvePart1(String filename) {
		List<String> input = Utils.loadLines(filename);

		List<Node> graph = new ArrayList<>();
		Map<String, Node> nodesById = new HashMap<>();

		for (String line : input) {
			String[] parts = line.split("-");
			Node parent;
			if (nodesById.containsKey(parts[0])) {
				parent = nodesById.get(parts[0]);
			} else {
				parent = new Node(parts[0]);
				nodesById.put(parts[0], parent);
			}

			List<String> neighbourIds = Arrays.stream(parts[1].split(",")).toList();
			for (String neighbourId : neighbourIds) {
				Node neighbour;
				if (nodesById.containsKey(neighbourId)) {
					neighbour = nodesById.get(neighbourId);
				} else {
					neighbour = new Node(neighbourId);
					nodesById.put(neighbourId, neighbour);
				}
				parent.addNeighbour(neighbour);
				neighbour.addNeighbour(parent);
			}

		}

		final List<Node> corners = nodesById.values().stream()
											.filter(node -> node.neighbours.size() == 2)
											.toList();

		List<List<Node>> combinations = new ArrayList<>();
		final List<Node> nodes = nodesById.values().stream().toList();

		final Node first = nodes.getFirst();
		combinations.add(new ArrayList<>(List.of(first)));
		final List<Node> remainingNodes = new ArrayList(nodes.subList(1, nodes.size()));

		List<List<Node>> newCombinations = createNewCombinations(combinations, remainingNodes);
		combinations = newCombinations;


		Combination combination = new Combination();
		final List<String[]> strings = combination.possibleWordCombinations(List.of("a", "b", "c", "d", "e"), 3);

		return 0;
	}

	private static List<List<Node>> createNewCombinations(List<List<Node>> combinations, List<Node> remainingNodes) {
		if(combinations.getFirst().size() == 3) {
			return combinations;
		}
		List<List<Node>> newCombinations = new ArrayList<>();
		for (List<Node> combination : combinations) {
			for (Node remainingNode : remainingNodes) {
				List<Node> newCombination = new ArrayList<>(combination);
				newCombination.add(remainingNode);
				List<Node> tmp = new ArrayList<>(remainingNodes);
				tmp.remove(remainingNode);
				newCombinations.addAll(createNewCombinations(List.of(newCombination), tmp));
			}
		}

		return newCombinations;

//		if (combinations.getFirst().size() == 2) {
//			return newCombinations;
//		}
//		remainingNodes.removeFirst();
//		return createNewCombinations(newCombinations, new ArrayList<>(remainingNodes));
	}

	public long solvePart2() {
		return 0;
	}

	private class Node {

		private String id;
		private List<Node> neighbours = new ArrayList<>();

		public Node(String id) {
			this.id = id;
		}

		public void addNeighbour(Node neighbour) {
			neighbours.add(neighbour);
		}

		@Override
		public String toString() {
			return id;
		}
	}

}
