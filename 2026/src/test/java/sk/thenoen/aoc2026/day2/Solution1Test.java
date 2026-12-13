package sk.thenoen.aoc2026.day2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Solution1Test {

	@Test
	void sample1() {

		final Solution solution = new Solution();

		final long result = solution.solvePart1("day2/sample1.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(11, result);
	}

	@Test
	void sample2() {

		final Solution solution = new Solution();

		final long result = solution.solvePart1("day2/sample2.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(30, result);
	}

	@Test
	void sample3() {

		final Solution solution = new Solution();

		final long result = solution.solvePart1("day2/sample3.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(35, result);
	}

	@Test
	void solution1() {

		final Solution solution = new Solution();

		final long result = solution.solvePart1("day2/input.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(3492, result);
	}

}
