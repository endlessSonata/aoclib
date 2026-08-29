package net.roederapp.aoc.lib.geometry;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AreaTest {
	@Test
	public void containTest() {
		BigPoint a = new BigPoint(43, -458);
		BigPoint b = new BigPoint(46, -452);
		Area2D t = new Area2D(a, b);
		assertTrue(t.containsPoint(a));
		assertTrue(t.containsPoint(b));
		assertTrue(t.containsPoint(new Point(44, -457)));
		assertFalse(t.containsPoint(new Point(300, -457)));
		assertFalse(t.containsPoint(new Point(44, 457)));
		assertFalse(t.containsPoint(new Point(0, 0)));
	}
	@Test
	public void normalizeTest() {
		Area2D t = new Area2D(new BigPoint(43, -452), new BigPoint(46, -458));
		assertNotEquals(t, t.normalisePoints());
		assertEquals(new Area2D(new BigPoint(43, -458), new BigPoint(46, -452)),
				t.normalisePoints());
	}
	@SuppressWarnings("unlikely-arg-type")
	@Test
	public void equalTest() {
		Area2D t = new Area2D(new BigPoint(43, -452), new BigPoint(46, -458));
        assertNotEquals(new Area2D(new BigPoint(0, 0), new BigPoint(1, 1)), t);
        assertEquals(new Area2D(new BigPoint(43, -452), new BigPoint(46, -458)), t);
		Area2D tw = t.clone();
        assertNotSame(tw, t);
        assertEquals(tw, t);
	}
}
