package com.natwest.ocean;

import java.util.ArrayList;
import java.util.List;

public class Probe {
    private Coordinate position;
    private Direction direction;
    private final List<Coordinate> visitedCoordinates;

    public Probe(Coordinate start, Direction direction) {
        if (start == null) {
            throw new IllegalArgumentException("Start position cannot be null");
        }

        if (direction == null) {
            throw new IllegalArgumentException("Direction cannot be null");
        }

        this.position = start;
        this.direction = direction;
        this.visitedCoordinates = new ArrayList<>();
        this.visitedCoordinates.add(position);
    }

    public Coordinate getPosition() {
        return position;
    }

    public Direction getDirection() {
        return direction;
    }

    public List<Coordinate> getVisitedCoordinates() {
        return List.copyOf(visitedCoordinates);
    }

    public void moveTo(Coordinate next) {
        if (next == null) {
            throw new IllegalArgumentException("Next coordinate cannot be null");
        }
        this.position = next;
        this.visitedCoordinates.add(next);
    }

    public void face(Direction direction) {
        if (direction == null) {
            throw new IllegalArgumentException("Direction cannot be null");
        }
        this.direction = direction;
    }

}
