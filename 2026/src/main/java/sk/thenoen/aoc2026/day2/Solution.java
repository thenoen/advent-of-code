package sk.thenoen.aoc2026.day2;

import sk.thenoen.aoc.Utils;

public class Solution {

	private static final String FIELD = "roygbv";

	long solvePart1(String filename) {

		final String flags = "r" + Utils.loadLines(filename).getFirst();

		long distance = 0;

		for (int i = 0; i < flags.toCharArray().length - 1; i++) {
			char from = flags.charAt(i);
			char to = flags.charAt(i + 1);

			long step = Math.floorMod(FIELD.indexOf(to) - FIELD.indexOf(from) + FIELD.length(), FIELD.length());
			if (step == 0) {
				step = FIELD.length();
			}
			distance += step;
		}

		return distance;
	}

}
