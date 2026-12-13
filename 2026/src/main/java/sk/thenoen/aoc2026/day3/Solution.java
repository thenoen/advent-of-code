package sk.thenoen.aoc2026.day3;

import java.util.ArrayList;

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
		return 0;
	}

}
