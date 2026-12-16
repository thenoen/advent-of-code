package sk.thenoen.aoc2026.day5.operation;

public class Backspace extends Operation {

	@Override
	public String apply(String input) {
		return input.substring(0, input.length() - 1);
	}
}
