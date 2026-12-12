package sk.thenoen.aoc2026.day1;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import sk.thenoen.aoc.Utils;

public class Solution1 {

	public long solvePart1(String inputPath) {
		final ArrayList<String> lines = Utils.loadLines(inputPath);

		final Map<Long, List<Long>> collect = lines.stream()
												   .map(Long::parseLong)
												   .collect(Collectors.groupingBy(x -> x));

		final List<List<Long>> sorted = collect.values()
											   .stream()
											   .sorted((a, b) -> b.size() - a.size())
											   .limit(3)
											   .toList();

		return sorted.get(0).get(0) * sorted.get(1).get(0) * sorted.get(2).get(0);
	}

	public long solvePart2(String inputPath) {
		final ArrayList<String> lines = Utils.loadLines(inputPath);

		final Map<Long, List<Long>> collect = lines.stream()
												   .map(Long::parseLong)
												   .collect(Collectors.groupingBy(x -> x));

		final List<List<Long>> sorted = collect.values()
											   .stream()
											   .sorted((a, b) -> a.size() - b.size())
											   .limit(3)
											   .toList();

		return sorted.get(0).get(0) * sorted.get(1).get(0) * sorted.get(2).get(0);
	}

}
