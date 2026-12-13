package sk.thenoen.aoc2026.day3;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

	@Test
	void sample1() {
		final Solution solution = new Solution();
		final long result = solution.solvePart1("day3/sample1.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(1, result);
	}

	@Test
	void sample2() {
		final Solution solution = new Solution();
		final long result = solution.solvePart1("day3/sample2.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(1, result);
	}

	@Test
	void sample3() {
		final Solution solution = new Solution();
		final long result = solution.solvePart1("day3/sample3.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(1, result);
	}

	@Test
	void sample4() {
		final Solution solution = new Solution();
		final long result = solution.solvePart1("day3/sample4.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(1, result);
	}

	@Test
	void sample5() {
		final Solution solution = new Solution();
		final long result = solution.solvePart1("day3/sample5.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(2, result);
	}

	@Test
	void sample6() {
		final Solution solution = new Solution();
		final long result = solution.solvePart1("day3/sample6.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(2, result);
	}

	@Test
	void sample7() {
		final Solution solution = new Solution();
		final long result = solution.solvePart1("day3/sample7.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(2, result);
	}

	@Test
	void sample8() {
		final Solution solution = new Solution();
		final long result = solution.solvePart1("day3/sample8.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(2, result);
	}

	@Test
	void sample9() {
		final Solution solution = new Solution();
		final long result = solution.solvePart1("day3/sample9.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(5, result);
	}

	@Test
	void solution1() {
		final Solution solution = new Solution();
		final long result = solution.solvePart1("day3/input.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(303, result);
	}

	@Test
	void sample4b() {
		final Solution solution = new Solution();
		final long result = solution.solvePart2("day3/sample4b.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(1, result);
	}

	@Test
	void sample8b() {
		final Solution solution = new Solution();
		final long result = solution.solvePart2("day3/sample8b.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(5, result);
	}

	@Test
	void solution2() {
		final Solution solution = new Solution();
		final long result = solution.solvePart2("day3/input.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(1147, result);
	}
}