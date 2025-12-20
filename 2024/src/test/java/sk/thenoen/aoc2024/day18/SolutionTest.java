package sk.thenoen.aoc2024.day18;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

	@Test
	void solvePart1Sample() {
		Solution solution = new Solution();
		final long result = solution.solvePart1("day18/sample.txt", 6, 12);
		assertEquals(22L, result);
	}

	@Test
	void solvePart1() {
		Solution solution = new Solution();
		final long result = solution.solvePart1("day18/input.txt", 70, 1024);
		assertEquals(-1L, result);
		// 327 too high
	}

	@Test
	void solvePart2() {
	}
}