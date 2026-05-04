package com.natwest.ocean;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DirectionTest {
    @Test
    void shouldTurnRightFromNorth() {
        assertEquals(Direction.EAST, Direction.NORTH.turnRight());
    }

    @Test
    void shouldTurnRightFromEast() {
        assertEquals(Direction.SOUTH, Direction.EAST.turnRight());
    }

    @Test
    void shouldTurnRightFromSouth() {
        assertEquals(Direction.WEST, Direction.SOUTH.turnRight());
    }

    @Test
    void shouldTurnRightFromWest() {
        assertEquals(Direction.NORTH, Direction.WEST.turnRight());
    }

    @Test
    void shouldTurnLeftFromNorth() {
        assertEquals(Direction.WEST, Direction.NORTH.turnLeft());
    }

    @Test
    void shouldTurnLeftFromWest() {
        assertEquals(Direction.SOUTH, Direction.WEST.turnLeft());
    }

    @Test
    void shouldTurnLeftFromSouth() {
        assertEquals(Direction.EAST, Direction.SOUTH.turnLeft());
    }

    @Test
    void shouldTurnLeftFromEast() {
        assertEquals(Direction.NORTH, Direction.EAST.turnLeft());
    }

    @Test
    void shouldReturnToOriginalDirectionAfterFourRightTurns() {
        Direction direction = Direction.NORTH;
        for (int i = 0; i < 4; i++) {
            direction = direction.turnRight();
        }
        assertEquals(Direction.NORTH, direction);
    }

    @Test
    void shouldReturnToOriginalDirectionAfterFourLeftTurns() {
        Direction direction = Direction.SOUTH;
        for (int i = 0; i < 4; i++) {
            direction = direction.turnLeft();
        }
        assertEquals(Direction.SOUTH, direction);
    }
}
