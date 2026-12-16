package sk.thenoen.aoc2026.day5.operation;

import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.*;

class DivisionTest {

	@Test
	void testApply() {
		final Division division = new Division(BigInteger.valueOf(2));
		assertEquals("1", division.apply("3"));
		assertEquals("1", division.apply("2"));
		assertEquals("0", division.apply("1"));
		assertEquals("0", division.apply("0"));
	}

}