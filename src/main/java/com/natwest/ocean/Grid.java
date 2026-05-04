package com.natwest.ocean;

import java.util.Collections;
import java.util.Set;

public class Grid {
    private final int width;
    private final int height;
    private final Set<Coordinate> obstacles;


    public Grid(int width, int height, Set<Coordinate> obstacles) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                    "Grid dimensions must be positive, got: " + width + "x" + height
            );
        }
        if (obstacles == null) {
            throw new IllegalArgumentException("Obstacles set cannot be null");
        }

        this.width = width;
        this.height = height;

        obstacles.forEach(obstacle -> {
            if (!isWithinBounds(obstacle)) {
                throw new IllegalArgumentException(
                        "Obstacle " + obstacle + " is outside grid bounds " + width + "x" + height
                );
            }
        });

        this.obstacles = Set.copyOf(obstacles);
    }

    public Grid(int width, int height) {
        this(width, height, Collections.emptySet());
    }

    public boolean isWithinBounds(Coordinate c) {
        return c.x() >= 0 && c.x() < width
                && c.y() >= 0 && c.y() < height;
    }

    public boolean isObstacle(Coordinate c) {
        return obstacles.contains(c);
    }

    public boolean isPassable(Coordinate c) {
        return isWithinBounds(c) && !isObstacle(c);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }


}
