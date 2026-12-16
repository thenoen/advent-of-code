package sk.thenoen.aoc2026.day5;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

	@Test
	void sample1() {
		Solution solution = new Solution();
		final long result = solution.solvePart1("day5/sample.txt");
		System.out.println("res: " + result);
		Assertions.assertEquals(16, result);
	}

	@Test
	void part1() {
		Solution solution = new Solution();
		final long result = solution.solvePart1("day5/input.txt");
		System.out.println("res: " + result);
		Assertions.assertEquals(0, result);
	}

	@Test
	void part2() {
		Solution solution = new Solution();
		final long result = solution.solvePart2("day5/input.txt");
		System.out.println("res: " + result);
		Assertions.assertEquals(0, result);
	}

}