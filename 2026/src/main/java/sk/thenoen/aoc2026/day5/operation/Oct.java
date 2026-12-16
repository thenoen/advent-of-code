package sk.thenoen.aoc2026.day5.operation;

import java.math.BigInteger;

public class Oct extends Operation {

	public String apply(String input) {
		//transform DEC input to OCT output
		return new BigInteger(input).toString(8);
//		return Long.toOctalString(Long.parseLong(input));
	}
}
