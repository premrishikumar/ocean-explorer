package com.natwest.ocean;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ProbeControllerTest {

    private Grid grid;

    @BeforeEach
    void setUp() {
        grid = new Grid(5, 5, Collections.emptySet());
    }

    // --- Construction ---

    @Test
    void shouldThrowOnNullGrid() {
        Probe probe = new Probe(new Coordinate(0, 0), Direction.NORTH);
        assertThrows(IllegalArgumentException.class,
                () -> new ProbeController(null, probe));
    }

    @Test
    void shouldThrowOnNullProbe() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProbeController(grid, null));
    }

    @Test
    void shouldThrowWhenProbeStartsOnObstacle() {
        Grid gridWithObstacle = new Grid(5, 5, Set.of(new Coordinate(2, 2)));
        Probe probe = new Probe(new Coordinate(2, 2), Direction.NORTH);
        assertThrows(IllegalArgumentException.class,
                () -> new ProbeController(gridWithObstacle, probe));
    }

    // --- Command validation ---
    @Test
    void shouldThrowOnNullCommandList() {
        Probe probe = new Probe(new Coordinate(0, 0), Direction.NORTH);
        ProbeController navigator = new ProbeController(grid, probe);
        assertThrows(IllegalArgumentException.class,
                () -> navigator.execute(null));
    }

    @Test
    void shouldThrowOnNullCommandInList() {
        Probe probe = new Probe(new Coordinate(0, 0), Direction.NORTH);
        ProbeController navigator = new ProbeController(grid, probe);
        assertThrows(IllegalArgumentException.class,
                () -> navigator.execute(Arrays.asList(Command.FORWARD, null)));
    }

    // --- Movement: FORWARD ---

    @Test
    void shouldMoveForwardFacingNorth() {
        Probe probe = new Probe(new Coordinate(2, 2), Direction.NORTH);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(Command.FORWARD));
        assertEquals(new Coordinate(2, 3), result.getFinalPosition());
    }

    @Test
    void shouldMoveForwardFacingSouth() {
        Probe probe = new Probe(new Coordinate(2, 2), Direction.SOUTH);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(Command.FORWARD));
        assertEquals(new Coordinate(2, 1), result.getFinalPosition());
    }

    @Test
    void shouldMoveForwardFacingEast() {
        Probe probe = new Probe(new Coordinate(2, 2), Direction.EAST);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(Command.FORWARD));
        assertEquals(new Coordinate(3, 2), result.getFinalPosition());
    }

    @Test
    void shouldMoveForwardFacingWest() {
        Probe probe = new Probe(new Coordinate(2, 2), Direction.WEST);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(Command.FORWARD));
        assertEquals(new Coordinate(1, 2), result.getFinalPosition());
    }

    // --- Movement: BACKWARD ---

    @Test
    void shouldMoveBackwardFacingNorth() {
        Probe probe = new Probe(new Coordinate(2, 2), Direction.NORTH);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(Command.BACKWARD));
        assertEquals(new Coordinate(2, 1), result.getFinalPosition());
    }

    @Test
    void shouldMoveBackwardFacingEast() {
        Probe probe = new Probe(new Coordinate(2, 2), Direction.EAST);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(Command.BACKWARD));
        assertEquals(new Coordinate(1, 2), result.getFinalPosition());
    }

    // --- Turning ---

    @Test
    void shouldTurnLeftWithoutMoving() {
        Probe probe = new Probe(new Coordinate(2, 2), Direction.NORTH);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(Command.LEFT));
        assertEquals(Direction.WEST, result.getFinalDirection());
        assertEquals(new Coordinate(2, 2), result.getFinalPosition());
    }

    @Test
    void shouldTurnRightWithoutMoving() {
        Probe probe = new Probe(new Coordinate(2, 2), Direction.NORTH);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(Command.RIGHT));
        assertEquals(Direction.EAST, result.getFinalDirection());
        assertEquals(new Coordinate(2, 2), result.getFinalPosition());
    }

    // --- Boundary ---

    @Test
    void shouldBlockMoveOffNorthEdge() {
        Probe probe = new Probe(new Coordinate(2, 4), Direction.NORTH);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(Command.FORWARD));
        assertEquals(new Coordinate(2, 4), result.getFinalPosition());
        assertFalse(result.getBlockedMoves().isEmpty());
    }

    @Test
    void shouldBlockMoveOffSouthEdge() {
        Probe probe = new Probe(new Coordinate(2, 0), Direction.SOUTH);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(Command.FORWARD));
        assertEquals(new Coordinate(2, 0), result.getFinalPosition());
        assertFalse(result.getBlockedMoves().isEmpty());
    }

    @Test
    void shouldBlockMoveOffEastEdge() {
        Probe probe = new Probe(new Coordinate(4, 2), Direction.EAST);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(Command.FORWARD));
        assertEquals(new Coordinate(4, 2), result.getFinalPosition());
        assertFalse(result.getBlockedMoves().isEmpty());
    }

    @Test
    void shouldBlockMoveOffWestEdge() {
        Probe probe = new Probe(new Coordinate(0, 2), Direction.WEST);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(Command.FORWARD));
        assertEquals(new Coordinate(0, 2), result.getFinalPosition());
        assertFalse(result.getBlockedMoves().isEmpty());
    }

    // --- Obstacles ---

    @Test
    void shouldBlockMoveIntoObstacle() {
        Grid gridWithObstacle = new Grid(5, 5, Set.of(new Coordinate(2, 3)));
        Probe probe = new Probe(new Coordinate(2, 2), Direction.NORTH);
        NavigationResult result = new ProbeController(gridWithObstacle, probe)
                .execute(List.of(Command.FORWARD));
        assertEquals(new Coordinate(2, 2), result.getFinalPosition());
        assertFalse(result.getBlockedMoves().isEmpty());
    }

    @Test
    void shouldLogBlockedMoveReason() {
        Grid gridWithObstacle = new Grid(5, 5, Set.of(new Coordinate(2, 3)));
        Probe probe = new Probe(new Coordinate(2, 2), Direction.NORTH);
        NavigationResult result = new ProbeController(gridWithObstacle, probe)
                .execute(List.of(Command.FORWARD));
        assertTrue(result.getBlockedMoves().get(0).contains("obstacle"));
    }

    // --- Edge cases ---

    @Test
    void shouldReturnStartPositionForEmptyCommandList() {
        Probe probe = new Probe(new Coordinate(1, 1), Direction.NORTH);
        NavigationResult result = new ProbeController(grid, probe)
                .execute(Collections.emptyList());
        assertEquals(new Coordinate(1, 1), result.getFinalPosition());
        assertEquals(1, result.getVisitedCoordinates().size());
    }

    @Test
    void shouldBlockAllMovesOnOneByOneGrid() {
        Grid tinyGrid = new Grid(1, 1, Collections.emptySet());
        Probe probe = new Probe(new Coordinate(0, 0), Direction.NORTH);
        NavigationResult result = new ProbeController(tinyGrid, probe)
                .execute(List.of(Command.FORWARD, Command.BACKWARD));
        assertEquals(new Coordinate(0, 0), result.getFinalPosition());
        assertEquals(2, result.getBlockedMoves().size());
    }

    @Test
    void shouldStayPutWhenSurroundedByObstacles() {
        Set<Coordinate> obstacles = Set.of(
                new Coordinate(2, 3),
                new Coordinate(2, 1),
                new Coordinate(3, 2),
                new Coordinate(1, 2)
        );
        Grid gridWithObstacles = new Grid(5, 5, obstacles);
        Probe probe = new Probe(new Coordinate(2, 2), Direction.NORTH);
        NavigationResult result = new ProbeController(gridWithObstacles, probe)
                .execute(List.of(
                        Command.FORWARD,
                        Command.RIGHT, Command.FORWARD,
                        Command.RIGHT, Command.FORWARD,
                        Command.RIGHT, Command.FORWARD
                ));
        assertEquals(new Coordinate(2, 2), result.getFinalPosition());
    }

    @Test
    void shouldTrackVisitedCoordinatesAcrossMoves() {
        Probe probe = new Probe(new Coordinate(0, 0), Direction.NORTH);

        NavigationResult result = new ProbeController(grid, probe)
                .execute(List.of(
                        Command.FORWARD,
                        Command.FORWARD,
                        Command.RIGHT,
                        Command.FORWARD
                ));

        assertEquals(new Coordinate(1, 2), result.getFinalPosition());
        assertTrue(result.getVisitedCoordinates().contains(new Coordinate(0, 1)));
        assertTrue(result.getVisitedCoordinates().contains(new Coordinate(0, 2)));
        assertTrue(result.getVisitedCoordinates().contains(new Coordinate(1, 2)));
    }
}




