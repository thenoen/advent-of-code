package sk.thenoen.aoc2026.day5.operation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OctTest {

	@Test
	void testApply() {
		Oct oct = new Oct();
		assertEquals("10", oct.apply("8"));
		assertEquals("173", oct.apply("123"));
	}
}