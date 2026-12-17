package sk.thenoen.aoc2026.day5.operation;

public class Append extends Operation {

	private String value;

	public Append(String value) {
		this.value = value;
	}

	@Override
	public String apply(String input) {
		if (input == "0") {
			return value;
		}
		return input + value;
	}

}
