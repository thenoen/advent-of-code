package sk.thenoen.aoc2026.day1;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Solution1Test {

	@Test
	void part1Sample() {
		Solution1 solution = new Solution1();
		long result = solution.solvePart1("day1/sample1.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(186276, result);
	}

	@Test
	void part1() {
		Solution1 solution = new Solution1();
		long result = solution.solvePart1("day1/input.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(281965740, result);
	}

	@Test
	void part2Sample() {
		Solution1 solution = new Solution1();
		long result = solution.solvePart2("day1/sample1.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(193050, result);
	}



	@Test
	void part2() {
		Solution1 solution = new Solution1();
		long result = solution.solvePart2("day1/input.txt");
		System.out.println("result: " + result);
		Assertions.assertEquals(143638748, result);
	}

}