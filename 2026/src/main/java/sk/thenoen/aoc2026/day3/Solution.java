package sk.thenoen.aoc2026.day3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import sk.thenoen.aoc.Utils;

public class Solution {

	long solvePart1(String fileName) {

		final ArrayList<String> lines = Utils.loadLines(fileName);

		char[][] forest = new char[lines.size()][lines.getFirst().length()];

		for (int i = 0; i < lines.size(); i++) {
			for (int j = 0; j < lines.get(i).length(); j++) {
				forest[i][j] = lines.get(i).charAt(j);
			}
		}

		long count = 0;

		for (int i = 0; i < forest.length - 1; i++) {
			for (int j = 0; j < forest[i].length - 1; j++) {
				//test if is corner
				if (forest[i][j] == '#') {

					for (int x = i + 1; x < forest.length; x++) {

						if (forest[x][j] == '#' &&
							(j + x - i) < forest[i].length &&
							forest[i][j + x - i] == '#' &&
							forest[x][j + x - i] == '#') {
							count++;
						}
					}

				}
			}
		}

		return count;
	}

	long solvePart2(String fileName) {
		final ArrayList<String> lines = Utils.loadLines(fileName);

		//		char[][] forest = new char[lines.size()][lines.getFirst().length()];

		List<Corner> corners = new ArrayList<>();

		for (int i = 0; i < lines.size(); i++) {
			for (int j = 0; j < lines.get(i).length(); j++) {
				if (lines.get(i).charAt(j) == '#') {
					corners.add(new Corner(i, j));
				}
			}
		}

		List<Touple> toupleList = new ArrayList<>();

		for (Corner corner : corners) {
			for (Corner otherCorner : corners) {
				if (corner != otherCorner) {
					toupleList.add(new Touple(corner, otherCorner));
				}
			}
		}

		Map<Vector, Touple> parallel = new HashMap<>();

		final Map<Vector, List<Touple>> sameVectors = toupleList.stream()
																.collect(Collectors.groupingBy(
																		touple -> new Vector(touple.corner2.x - touple.corner1.x,
																							 touple.corner2.y - touple.corner1.y),
																		Collectors.toList()));
		List<List<Corner>> squares = new ArrayList<>();

		for (Map.Entry<Vector, List<Touple>> vectorListEntry : sameVectors.entrySet()) {
			if (vectorListEntry.getValue().size() > 1) {
				//find which make square
				int length = vectorListEntry.getKey().x * vectorListEntry.getKey().x + vectorListEntry.getKey().y * vectorListEntry.getKey().y;
//				System.out.println(vectorListEntry.getKey());
				for (Touple touple1 : vectorListEntry.getValue()) {
					for (Touple touple2 : vectorListEntry.getValue()) {
						if (touple1.corner1.x == touple2.corner1.x && touple1.corner1.y == touple2.corner1.y) {
							continue;
						} else {
							final Vector vector = new Vector(touple1.corner1.x - touple2.corner1.x, touple1.corner1.y - touple2.corner1.y);
							final int vectorLength = vector.x * vector.x + vector.y * vector.y;
							final int hypotenuseLength = (touple1.corner1.x - touple2.corner2.x) * (touple1.corner1.x - touple2.corner2.x) +
														 (touple1.corner1.y - touple2.corner2.y) * (touple1.corner1.y - touple2.corner2.y);
							if (length == vectorLength && (length + vectorLength) == hypotenuseLength) {
								squares.add(List.of(touple1.corner1, touple1.corner2, touple2.corner1, touple2.corner2));
							}
						}
					}
				}
			}
		}

		return squares.size() / 8;
	}

	private static record Corner(int x, int y) {

	}

	private static record Vector(int x, int y) {

	}

	private static record Touple(Corner corner1,
								 Corner corner2) {

	}

}
