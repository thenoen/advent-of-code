package sk.thenoen.aoc2026.day5;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

import sk.thenoen.aoc2026.day5.operation.Append;
import sk.thenoen.aoc2026.day5.operation.Division;
import sk.thenoen.aoc2026.day5.operation.Oct;
import sk.thenoen.aoc2026.day5.operation.Operation;

public class Solution {

	long solvePart1(List<Operation> operations) {

		List<List<Operation>> combinations = new ArrayList<>();
		for (Operation operation : operations) {
			combinations.add(new CopyOnWriteArrayList<>(List.of(operation)));
		}

		for (int lenght = 0; lenght < 2; lenght++) {
			List<List<Operation>> newCombinations = new ArrayList<>();
			for (List<Operation> combination : combinations) {
				for (Operation operation : operations) {
					newCombinations.add(copy(combination, operation));
				}
			}
			combinations.addAll(newCombinations);
		}

		Set<String> options = new HashSet<>();
		combinations.stream()
					.map(this::applyCombination)
					.forEach(options::add);

		final BigInteger sum = options.stream()
									  .map(BigInteger::new)
									  .reduce(BigInteger.ZERO, (BigInteger t, BigInteger u) -> t.add(u));

		return sum.longValue();
	}

	private String applyCombination(List<Operation> operations) {
		String result = "0";
		for (Operation operation : operations) {
			result = operation.apply(result);
		}
		return result;
	}

	private List<Operation> copy(List<Operation> operations, Operation operation) {
		final ArrayList<Operation> newOperations = new ArrayList<>();
		operations.forEach(newOperations::add);
		newOperations.add(operation);
		return newOperations;
	}

	long solvePart2(List<Operation> operations) {

		Set<String> reachableNumbers = new HashSet<>();
		reachableNumbers.add("0");

		List<String> numbersToTest = new ArrayList<>();
		numbersToTest.add("0");

		while (!numbersToTest.isEmpty()) {

			List<String> newNumbersToTest = new ArrayList<>();
			for (String number : numbersToTest) {
				for (Operation operation : operations) {
					final String result = operation.apply(number);
					if (!reachableNumbers.contains(result) && result.length() < 5) {
						reachableNumbers.add(result);
						newNumbersToTest.add(result);
					}
				}
			}
			numbersToTest = newNumbersToTest;
		}

		final BigInteger sum = reachableNumbers.stream()
									  .map(BigInteger::new)
									  .reduce(BigInteger.ZERO, (BigInteger t, BigInteger u) -> t.add(u));

		return sum.longValue();
	}
}
