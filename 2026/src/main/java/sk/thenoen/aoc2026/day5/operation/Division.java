package sk.thenoen.aoc2026.day5.operation;

import java.math.BigInteger;

public class Division extends Operation {

	private BigInteger value;

	public Division(BigInteger value) {
		this.value = value;
	}

	@Override
	public String apply(String input) {
		final BigInteger bigInteger = new BigInteger(input);
		return bigInteger.divide(value).toString();
	}

}
