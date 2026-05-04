package com.natwest.ocean;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GridTest {

    private Grid grid;

    @BeforeEach
    void setUp() {
        grid = new Grid(5, 5);
    }

    @Test
    void shouldCreateValidGrid() {
        assertNotNull(grid);
    }


    @Test
    void shouldThrowOnZeroWidth() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grid(0, 5));
    }

    @Test
    void shouldThrowOnNegativeHeight() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grid(5, -1));
    }

    @Test
    void shouldThrowOnNullObstacles() {
        assertThrows(IllegalArgumentException.class,
                () -> new Grid(5, 5, null));
    }

    @Test
    void shouldThrowWhenObstacleIsOutsideGridBounds() {
        Set<Coordinate> obstacles = Set.of(new Coordinate(6, 6));
        assertThrows(IllegalArgumentException.class,
                () -> new Grid(5, 5, obstacles));
    }

    @Test
    void shouldBeWithinBoundsForValidCoordinate() {
        assertTrue(grid.isWithinBounds(new Coordinate(0, 0)));
        assertTrue(grid.isWithinBounds(new Coordinate(4, 4)));
        assertTrue(grid.isWithinBounds(new Coordinate(2, 3)));
    }

    @Test
    void shouldNotBeWithinBoundsForCoordinateOnEdge() {
        assertFalse(grid.isWithinBounds(new Coordinate(5, 0)));
        assertFalse(grid.isWithinBounds(new Coordinate(0, 5)));
    }

    @Test
    void shouldDetectObstacle() {
        Grid gridWithObstacle = new Grid(5, 5, Set.of(new Coordinate(2, 2)));
        assertTrue(gridWithObstacle.isObstacle(new Coordinate(2, 2)));
    }

    @Test
    void shouldNotDetectObstacleOnEmptyCell() {
        assertFalse(grid.isObstacle(new Coordinate(1, 1)));
    }

    @Test
    void shouldBePassableForEmptyCell() {
        assertTrue(grid.isPassable(new Coordinate(3, 3)));
    }

    @Test
    void shouldNotBePassableForObstacle() {
        Grid gridWithObstacle = new Grid(5, 5, Set.of(new Coordinate(3, 3)));
        assertFalse(gridWithObstacle.isPassable(new Coordinate(3, 3)));
    }

    @Test
    void shouldNotBePassableOutsideBounds() {
        assertFalse(grid.isPassable(new Coordinate(5, 5)));
    }
}
