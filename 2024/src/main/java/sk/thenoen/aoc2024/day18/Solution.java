package sk.thenoen.aoc2024.day18;

import javax.swing.event.InternalFrameListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import sk.thenoen.aoc.Utils;

public class Solution {

	public long solvePart1(String inputPath, int dimension, int byteCount) {
		final List<Traveller> travellersAtEnd = this.solve(inputPath, dimension, byteCount);

		final List<Traveller> sortedTravellers = travellersAtEnd.stream()
																.sorted((t1, t2) -> Long.compare(t1.getPathCost(), t2.getPathCost()))
																.toList();

		final long pathCost = sortedTravellers.getFirst().getPathCost();
		return pathCost + 1;
	}

	public long solvePart2(String inputPath, int dimension, int byteCount) {
		final List<Traveller> travellersAtEnd = this.solve(inputPath, dimension, byteCount);

		final List<Traveller> sortedTravellers = travellersAtEnd.stream()
																.sorted((t1, t2) -> Long.compare(t1.getPathCost(), t2.getPathCost()))
																.toList();

		final long minPathCost = sortedTravellers.getFirst().getPathCost();

		Set<Position> minPathPositions = sortedTravellers.stream()
														 .filter(t -> t.getPathCost() == minPathCost)
														 .map(t -> t.visitedPositions)
														 .flatMap(List::stream)
														 .collect(Collectors.toSet());

		return minPathPositions.size() + 2; // start and end
	}

	public List<Traveller> solve(String inputPath, int dimension, int byteCount) {
		final ArrayList<String> lines = Utils.loadLines(inputPath);

		char[][] maze = new char[dimension + 3][dimension + 3];

		for (int i = 0; i < maze.length; i++) {
			for (int j = 0; j < maze[0].length; j++) {
				maze[i][j] = '.';
			}
		}

		for (int i = 0; i < maze.length; i++) {
			maze[i][0] = '#';
			maze[i][maze.length - 1] = '#';
			maze[0][i] = '#';
			maze[maze.length - 1][i] = '#';
		}

		int bc = 0;
		for (String line : lines) {
			if (bc == byteCount) {
				break;
			}
			bc++;
			final String[] parts = line.split(",");
			final Integer x = Integer.valueOf(parts[0]);
			final Integer y = Integer.valueOf(parts[1]);
			maze[y + 1][x + 1] = '#';
		}
		maze[dimension + 1][dimension + 1] = 'E';
		printMaze(maze, new ArrayList<>());

		Position start = new Position(1, 1);
		//		Position end = new Position(dimension, dimension);

		Traveller traveller = new Traveller(start, Rotation.RIGHT);
		List<Traveller> travellers = new ArrayList<>();
		travellers.add(traveller);

		List<Traveller> travellersAtEnd = new ArrayList<>();
		long minEndPathCost = Long.MAX_VALUE;

		Map<Position, Long> positionCache = new HashMap<>();

		while (!travellers.isEmpty()) {
			List<Traveller> newTravellers = new ArrayList<>();

			List<Traveller> subList = new ArrayList<>();
			final int min = Math.min(travellers.size(), 10);
			for (int i = 0; i < min; i++) {
				subList.add(travellers.removeLast());
			}

			for (int i = 0; i < subList.size(); i++) {
				final Traveller t = subList.get(i);

				for (Rotation rotation : Rotation.values()) {
					final boolean isEnd = searchEnd(rotation, t, maze, newTravellers);
					if (isEnd) {
						travellersAtEnd.add(t);
						minEndPathCost = Math.min(minEndPathCost, t.getPathCost());
					}
				}
			}
			long localMin = minEndPathCost;
			travellers.addAll(newTravellers);
//			travellers.removeIf(t -> t.getPathCost() > localMin);
			travellers.removeIf(t -> t.getPathCost() + (dimension - t.currentPosition.x) + (dimension - t.currentPosition.y) > localMin);
			travellers.removeIf(t -> positionCache.get(t.currentPosition) != null && positionCache.get(t.currentPosition) < t.getPathCost());
			travellers.forEach(t -> positionCache.put(t.currentPosition, t.getPathCost()));
//			System.out.println("cache size: " + positionCache.size());

			//			final List<Map.Entry<String, List<Traveller>>> list = travellers.stream()
			//																			.collect(Collectors.groupingBy(t -> t.visitedPositions.toString()))
			//																			.entrySet()
			//																			.stream()
			//																			.filter(e -> e.getValue().size() > 1)
			//																			.toList();
			//			if(!list.isEmpty()) {
			//				System.out.println("duplicate paths: " + list.size());
			//			}
			//			final Optional<Integer> max = travellers.stream()
			//													.map(t -> t.visitedPositions.size())
			//													.max(Long::compare);

			//			printMaze(maze, travellers);

			if(travellersAtEnd.size() > 100) {
				travellers.sort(Comparator.comparingLong(Traveller::getEndDistanceWithCost));
			} else {
				travellers.sort(Comparator.comparingLong(Traveller::getEndDistance));
			}

			System.out.println("number of travellers: " + travellers.size());
			System.out.println("travelers at end: " + travellersAtEnd.size() + "  - min path cost: " + minEndPathCost);

		}

		return travellersAtEnd;
	}

	private boolean searchEnd(Rotation rotation, Traveller t, char[][] maze, List<Traveller> newTravellers) {
		final Position newPosition = rotation.apply(t.currentPosition);
		if (isFree(newPosition, maze) && !t.visited(newPosition)) {
			final Traveller clonedTraveller = t.clone();
			clonedTraveller.addVisitedPosition(newPosition);
			clonedTraveller.addRotation(rotation);
			newTravellers.add(clonedTraveller);
			if (isEnd(newPosition, maze)) {
				return true;
			}
		}
		return false;
	}

	private boolean isFree(Position position, char[][] maze) {
		return maze[position.x][position.y] == '.' || maze[position.x][position.y] == 'E';
	}

	private boolean isEnd(Position position, char[][] maze) {
		return maze[position.x][position.y] == 'E';
	}

	private static void printMaze(char[][] maze, List<Traveller> travellers) {
		StringBuilder sb = new StringBuilder();

		char[][] mazeCopy = new char[maze.length][maze[0].length];
		for (int x = 0; x < maze.length; x++) {
			for (int y = 0; y < maze[x].length; y++) {
				mazeCopy[x][y] = maze[x][y];
			}
		}

		travellers.stream()
				  .max((t1, t2) -> Long.compare(t1.getPathCost(), t2.getPathCost()))
				  .ifPresent(t -> {
					  for (Position position : t.visitedPositions) {
						  mazeCopy[position.x][position.y] = 'o';
					  }
				  });

		for (int x = 0; x < maze.length; x++) {
			for (int y = 0; y < maze[x].length; y++) {
				sb.append(mazeCopy[x][y]);
			}
			sb.append("\n");
		}
		sb.append("\n");
		System.out.println(sb);
	}

	private record Position(int x, int y) {

		@Override
		public String toString() {
			return "[" + x + "," + y + ']';
		}
	}

	private class Traveller {

		private Position currentPosition;
		private Rotation currentRotation;

		private List<Position> visitedPositions = new ArrayList<>();
		private List<Rotation> rotations = new ArrayList<>();

		public Traveller(Position currentPosition, Rotation currentRotation) {
			this.currentPosition = currentPosition;
			this.currentRotation = currentRotation;
		}

		public void addVisitedPosition(Position position) {
			visitedPositions.add(position);
			currentPosition = position;
		}

		public boolean visited(Position position) {
			return visitedPositions.contains(position);
		}

		public void addRotation(Rotation rotation) {
			if (rotations.isEmpty() || !rotations.getLast().equals(rotation)) {
				rotations.add(rotation);
				currentRotation = rotation;
			}
		}

		public Traveller clone() {
			Traveller cloned = new Traveller(currentPosition, currentRotation);
			cloned.visitedPositions = new ArrayList<>(visitedPositions);
//			cloned.rotations = new ArrayList<>(rotations);
//			cloned.currentRotation = currentRotation;
			cloned.currentPosition = currentPosition;
			return cloned;
		}

		public long getPathCost() {
			return visitedPositions.size();
		}

		public int getEndDistance() {
			return currentPosition.x * currentPosition.y;
		}

		public int getEndDistanceWithCost() {
			return currentPosition.x * currentPosition.y * visitedPositions.size();// * -1;
		}

		@Override
		public String toString() {
			return currentPosition + " " + currentRotation + " " + visitedPositions.subList(0, Math.min(10, visitedPositions.size()));
		}
	}

	private enum Rotation {
		RIGHT(x -> x, y -> y + 1),
		DOWN(x -> x + 1, y -> y),
		UP(x -> x - 1, y -> y),
		LEFT(x -> x, y -> y - 1);

		private Function<Integer, Integer> xDirection;
		private Function<Integer, Integer> yDirection;

		Rotation(Function<Integer, Integer> xDirection, Function<Integer, Integer> yDirection) {
			this.xDirection = xDirection;
			this.yDirection = yDirection;
		}

		private Position[][] cache = new Position[200][200]; // the input is known

		public Position apply(Position position) {
			final Integer newX = xDirection.apply(position.x);
			final Integer newY = yDirection.apply(position.y);
			if (cache[newX][newY] == null) {
				cache[newX][newY] = new Position(newX, newY);
			}
			return cache[newX][newY]; // does not help too much
			//			return new Position(newX, newY);
		}
	}
}
