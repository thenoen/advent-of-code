package sk.thenoen.aoc2026.day2;

import java.util.Set;
import java.util.stream.Collectors;

import sk.thenoen.aoc.Utils;

public class Solution {

	private static final String FIELD = "roygbv";

	long solvePart1(String filename) {

		final String flags = "r" + Utils.loadLines(filename).getFirst();

		return calculateDistance(flags);
	}

	private static long calculateDistance(String flags) {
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

	long solvePart2(String filename) {

		// r -> r,v,b,...
		// o -> o,r,v,...
		// y -> y,o,r,...
		// g ->
		// b ->
		// v -> v,b,g,...

		final String oldProgram = Utils.loadLines(filename).getFirst();
		final Set<Character> unique = oldProgram
										   .chars()
										   .mapToObj(c -> (char) c)
										   .collect(Collectors.toSet());

		final char[] order = new StringBuilder((FIELD + "r").substring(1))
				.reverse().toString()
				.toCharArray();

		StringBuilder newProgram = new StringBuilder();

		for (int i = 0; i < order.length; i++) {
			final char targetFlag = order[i];
			oldProgram.chars()
					  .filter(c -> c == targetFlag)
					  .forEach(c -> newProgram.append((char) c));
		}

		return calculateDistance("r" + newProgram.toString());
	}

}
