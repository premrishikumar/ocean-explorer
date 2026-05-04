package com.natwest.ocean;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProbeTest {

    @Test
    void shouldInitialiseWithStartPositionAndDirection() {
        Coordinate start = new Coordinate(2, 3);
        Probe probe = new Probe(start, Direction.NORTH);
        assertEquals(start, probe.getPosition());
        assertEquals(Direction.NORTH, probe.getDirection());
    }

    @Test
    void shouldRecordStartPositionInVisitHistory() {
        Coordinate start = new Coordinate(1, 1);
        Probe probe = new Probe(start, Direction.EAST);
        assertEquals(1, probe.getVisitedCoordinates().size());
        assertEquals(start, probe.getVisitedCoordinates().get(0));
    }

    @Test
    void shouldThrowOnNullStartPosition() {
        assertThrows(IllegalArgumentException.class,
                () -> new Probe(null, Direction.NORTH));
    }

    @Test
    void shouldThrowOnNullDirection() {
        assertThrows(IllegalArgumentException.class,
                () -> new Probe(new Coordinate(0, 0), null));
    }

    @Test
    void shouldUpdatePositionOnMove() {
        Probe probe = new Probe(new Coordinate(0, 0), Direction.NORTH);
        Coordinate next = new Coordinate(0, 1);
        probe.moveTo(next);
        assertEquals(next, probe.getPosition());
    }

    @Test
    void shouldAppendToVisitHistoryOnMove() {
        Probe probe = new Probe(new Coordinate(0, 0), Direction.NORTH);
        probe.moveTo(new Coordinate(0, 1));
        probe.moveTo(new Coordinate(0, 2));
        assertEquals(3, probe.getVisitedCoordinates().size());
    }

    @Test
    void shouldRecordRevisitedCoordinates() {
        Probe probe = new Probe(new Coordinate(0, 0), Direction.NORTH);
        probe.moveTo(new Coordinate(0, 1));
        probe.moveTo(new Coordinate(0, 0));
        assertEquals(3, probe.getVisitedCoordinates().size());
    }

    @Test
    void shouldUpdateDirectionOnFace() {
        Probe probe = new Probe(new Coordinate(0, 0), Direction.NORTH);
        probe.face(Direction.SOUTH);
        assertEquals(Direction.SOUTH, probe.getDirection());
    }

    @Test
    void shouldReturnUnmodifiableVisitHistory() {
        Probe probe = new Probe(new Coordinate(0, 0), Direction.NORTH);
        assertThrows(UnsupportedOperationException.class,
                () -> probe.getVisitedCoordinates().add(new Coordinate(1, 1)));
    }
}

