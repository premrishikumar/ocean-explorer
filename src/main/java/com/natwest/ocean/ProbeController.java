package com.natwest.ocean;

import java.util.ArrayList;
import java.util.List;

public class ProbeController {

    private final Grid grid;
    private final Probe probe;
    private final List<String> blockedMoves;

    public ProbeController(Grid grid, Probe probe) {

        if (grid == null) throw new IllegalArgumentException("Grid cannot be null");

        if (probe == null) throw new IllegalArgumentException("Probe cannot be null");

        if (!grid.isPassable(probe.getPosition())) {
            throw new IllegalArgumentException("Probe cannot start on an obstacle or outside the grid: "
                    + probe.getPosition());

        }
        this.grid = grid;
        this.probe = probe;
        this.blockedMoves = new ArrayList<>();
    }

    public NavigationResult execute(List<Command> commands) {

        if (commands == null) throw new IllegalArgumentException("Command list cannot be null");

        for (Command command : commands) {
            if (command == null) {
                throw new IllegalArgumentException("Command cannot be null");
            }
            process(command);
        }
        return new NavigationResult(probe.getPosition(), probe.getDirection(), probe.getVisitedCoordinates(), blockedMoves);
    }

    private void process(Command command) {
        switch (command) {
            case FORWARD -> attemptMove(true);
            case BACKWARD -> attemptMove(false);
            case LEFT -> probe.face(probe.getDirection().turnLeft());
            case RIGHT -> probe.face(probe.getDirection().turnRight());
        }
    }

    private void attemptMove(boolean forward) {
        Coordinate next = calculateNext(forward);
        if (grid.isPassable(next)) {
            probe.moveTo(next);
        } else {
            String reason = !grid.isWithinBounds(next) ? "out of bounds" : "obstacle";
            blockedMoves.add(
                    "Blocked move to " + next + " [" + reason + "] facing " + probe.getDirection());
        }

    }

    private Coordinate calculateNext(boolean forward) {
        int x = probe.getPosition().x();
        int y = probe.getPosition().y();
        int factor = forward ? 1 : -1;

        return switch (probe.getDirection()) {
            case NORTH -> new Coordinate(x, y + factor);
            case SOUTH -> new Coordinate(x, y - factor);
            case EAST -> new Coordinate(x + factor, y);
            case WEST -> new Coordinate(x - factor, y);
        };
    }

}
