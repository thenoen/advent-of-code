package sk.thenoen.aoc2026.day5.operation;

public class Backspace extends Operation {

	@Override
	public String apply(String input) {
		String substring = input.substring(0, input.length() - 1);
		if (substring.length() < 1) {
			substring = "0";
		}
		return substring;
	}
}
