package sk.thenoen.aoc2026.day5.operation;

public class Replace extends Operation {

	private final String replacement;
	private final String replacementWith;

	public Replace(String replacement, String replacementWith) {
		this.replacement = replacement;
		this.replacementWith = replacementWith;
	}

	@Override
	public String apply(String input) {
		return input.replace(replacement, replacementWith);
	}

}
