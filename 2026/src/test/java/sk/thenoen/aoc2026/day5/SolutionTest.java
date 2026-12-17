package sk.thenoen.aoc2026.day5;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.util.List;

import sk.thenoen.aoc2026.day5.operation.Append;
import sk.thenoen.aoc2026.day5.operation.Backspace;
import sk.thenoen.aoc2026.day5.operation.Division;
import sk.thenoen.aoc2026.day5.operation.Multiply;
import sk.thenoen.aoc2026.day5.operation.Oct;
import sk.thenoen.aoc2026.day5.operation.Operation;
import sk.thenoen.aoc2026.day5.operation.Replace;

class SolutionTest {

	@Test
	void sample1() {

		// [9] [*9] [/2] [1->9] [oct] [bksp]

		List<Operation> operations = List.of(new Append("9"),
											  new Multiply(BigInteger.valueOf(9)),
											  new Division(BigInteger.valueOf(2)),
											  new Replace("1", "9"),
											  new Oct(),
											  new Backspace());

		Solution solution = new Solution();
		final long result = solution.solvePart1(operations);
		System.out.println("res: " + result);
		Assertions.assertEquals(4268, result);
	}

	@Test
	void part1() {
		//		[5] [*6] [1->9] [oct] [/3] [3] [*7] [bksp] [0->9]
		List<Operation> operations = List.of(new Append("5"),
											 new Multiply(BigInteger.valueOf(6)),
											 new Replace("1", "9"),
											 new Oct(),
											 new Division(BigInteger.valueOf(3)),
											 new Append("3"),
											 new Multiply(BigInteger.valueOf(7)),
											 new Backspace(),
											 new Replace("0", "9"));

		Solution solution = new Solution();
		final long result = solution.solvePart1(operations);
		System.out.println("res: " + result);
		Assertions.assertEquals(19411, result);
	}

	@Test
	void sample2() {
		// [9] [*9] [/2] [1->9] [oct] [bksp]
		List<Operation> operations = List.of(new Append("9"),
											 new Multiply(BigInteger.valueOf(9)),
											 new Division(BigInteger.valueOf(2)),
											 new Replace("1", "9"),
											 new Oct(),
											 new Backspace());

		Solution solution = new Solution();
		final long result = solution.solvePart2(operations);
		System.out.println("res: " + result);
		Assertions.assertEquals(35332647, result);
	}

	@Test
	void part2() {
		//		[5] [*6] [1->9] [oct] [/3] [3] [*7] [bksp] [0->9]
		List<Operation> operations = List.of(new Append("5"),
											 new Multiply(BigInteger.valueOf(6)),
											 new Replace("1", "9"),
											 new Oct(),
											 new Division(BigInteger.valueOf(3)),
											 new Append("3"),
											 new Multiply(BigInteger.valueOf(7)),
											 new Backspace(),
											 new Replace("0", "9"));

		Solution solution = new Solution();
		final long result = solution.solvePart2(operations);
		System.out.println("res: " + result);
		Assertions.assertEquals(40602650, result);
	}

}