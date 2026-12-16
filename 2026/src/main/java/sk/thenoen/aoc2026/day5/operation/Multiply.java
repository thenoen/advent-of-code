package sk.thenoen.aoc2026.day5.operation;

import java.math.BigInteger;

public class Multiply extends Operation	{

	private final BigInteger value;

	public Multiply(BigInteger value) {
		this.value = value;
	}

	@Override
	public String apply(String input) {
		final BigInteger bigInteger = new BigInteger(input);
		return bigInteger.multiply(value).toString();
	}
}
