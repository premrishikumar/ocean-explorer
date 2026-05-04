package com.natwest.ocean;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoordinateTest {
    @Test
    void shouldCreateValidCoordinate() {
        Coordinate c = new Coordinate(3, 4);
        assertEquals(3, c.x());
        assertEquals(4, c.y());
    }

    @Test
    void shouldAllowZeroCoordinate() {
        Coordinate c = new Coordinate(0, 0);
        assertEquals(0, c.x());
        assertEquals(0, c.y());
    }


    @Test
    void shouldBeEqualByValue() {
        Coordinate a = new Coordinate(2, 3);
        Coordinate b = new Coordinate(2, 3);
        assertEquals(a, b);
    }

    @Test
    void shouldNotBeEqualForDifferentValues() {
        assertNotEquals(new Coordinate(1, 2), new Coordinate(2, 1));
    }

    @Test
    void shouldFormatToStringCorrectly() {
        assertEquals("Coordinate[x=3, y=4]", new Coordinate(3, 4).toString());
    }

}