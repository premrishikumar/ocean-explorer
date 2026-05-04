package com.natwest.ocean;

import java.util.List;

public class NavigationResult {
    private final Coordinate finalPosition;
    private final Direction finalDirection;
    private final List<Coordinate> visitedCoordinates;
    private final List<String> blockedMoves;

    public NavigationResult(
            Coordinate finalPosition,
            Direction finalDirection,
            List<Coordinate> visitedCoordinates,
            List<String> blockedMoves
    ) {
        this.finalPosition = finalPosition;
        this.finalDirection = finalDirection;
        this.visitedCoordinates = visitedCoordinates;
        this.blockedMoves = blockedMoves;
    }

    public Coordinate getFinalPosition() {
        return finalPosition;
    }

    public Direction getFinalDirection() {
        return finalDirection;
    }

    public List<Coordinate> getVisitedCoordinates() {
        return visitedCoordinates;
    }

    public List<String> getBlockedMoves() {
        return blockedMoves;
    }

    public void printSummary() {
        System.out.println("=== Navigation Summary ===");
        System.out.println("Final Position      : " + finalPosition);
        System.out.println("Facing              : " + finalDirection);
        System.out.println("Coordinates Visited : " + visitedCoordinates);
        System.out.println("Blocked Moves       : " + (blockedMoves.isEmpty() ? "none" : blockedMoves));
    }

}
