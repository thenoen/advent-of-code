package sk.thenoen.aoc2026.day4;

import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import sk.thenoen.aoc.Utils;

public class Solution {

	long solvePart1(String inputPath) {
		final ArrayList<String> codes = Utils.loadLines(inputPath);

		long result = 0;

		for (String code : codes) {

			System.out.println("=============");

			boolean allColumnsMatch = true;
			allColumnsMatch:
			for (int testedLength = 1; testedLength <= code.length(); testedLength++) {
				allColumnsMatch = true;
				List<String> subs = new ArrayList<>();

				int x = 0;
				while ((testedLength * x + testedLength) < code.length()) {
					subs.add(code.substring(testedLength * x, testedLength * x + testedLength));
					x++;
				}
				subs.add(code.substring(testedLength * x));
				System.out.println(subs);

				for (int columnIndex = 0; columnIndex < subs.getFirst().length(); columnIndex++) {
					boolean columnMatches = isColumnMatches(subs, columnIndex);
					if (!columnMatches) {
						allColumnsMatch = false;
						break;
					}
				}
				if (allColumnsMatch) {
					result += testedLength;
					break;
				}
			}

		}

		return result;
	}

	long solvePart2(String inputPath) {
		final List<String> codes = List.of(Utils.loadLines(inputPath)
													 .stream()
													 .collect(Collectors.joining()));

		long result = 0;

		for (String code : codes) {

			System.out.println("=============");

			boolean allColumnsMatch = true;
			allColumnsMatch:
			for (int testedLength = 1; testedLength <= code.length(); testedLength++) {
				allColumnsMatch = true;
				List<String> subs = new ArrayList<>();

				int x = 0;
				while ((testedLength * x + testedLength) < code.length()) {
					subs.add(code.substring(testedLength * x, testedLength * x + testedLength));
					x++;
				}
				subs.add(code.substring(testedLength * x));
//				System.out.println(subs);

				for (int columnIndex = 0; columnIndex < subs.getFirst().length(); columnIndex++) {
					boolean columnMatches = isColumnMatches(subs, columnIndex);
					if (!columnMatches) {
						allColumnsMatch = false;
						break;
					}
				}
				if (allColumnsMatch) {
					result += testedLength;
					break;
				}
			}

		}

		return result;
	}

	private static boolean isColumnMatches(List<String> subs, int columnIndex) {
		Set<Character> characters = new HashSet<>();
		for (String sub : subs) {
			if (columnIndex < sub.length()) {
				final Character c = sub.charAt(columnIndex);
				if (c != '?') {
					characters.add(c);
				}
			}
		}
		return characters.size() < 2;
	}

}
