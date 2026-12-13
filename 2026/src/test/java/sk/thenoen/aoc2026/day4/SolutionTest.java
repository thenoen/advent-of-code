package sk.thenoen.aoc2026.day4;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

	@Test
	void sample1() {
		Solution solution = new Solution();
		final long result = solution.solvePart1("day4/sample.txt");
		System.out.println("res: " + result);
		Assertions.assertEquals(16, result);
	}

	@Test
	void part1() {
		Solution solution = new Solution();
		final long result = solution.solvePart1("day4/input.txt");
		System.out.println("res: " + result);
		Assertions.assertEquals(7936, result);
	}

	@Test
	void part2() {
		Solution solution = new Solution();
		final long result = solution.solvePart2("day4/input.txt");
		System.out.println("res: " + result);
		Assertions.assertEquals(1532, result);
	}

}