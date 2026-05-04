package com.natwest.ocean;

/**
 * Represents the present direction the probe is facing.
 */
public enum Direction {
    EAST,
    SOUTH,
    WEST,
    NORTH;

    public Direction turnRight() {
        return values()[(this.ordinal() + 1) % 4];
    }

    public Direction turnLeft() {
        return values()[(this.ordinal() + 3) % 4];
    }

}
