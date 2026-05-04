# Ocean Explorer Kata

## Requirements

Java 21
Maven 3.8+

## Build and Test

```bash
mvn clean test
```

## Functional Requirements

- Probe navigates a defined grid using x/y coordinates
- Probe is initialised with a starting position and direction it is facing
- Probe accepts a sequence of commands: FORWARD, BACKWARD, LEFT, RIGHT
- Probe stays within the grid boundary at all times
- Probe avoids obstacles placed on the grid
- Navigation produces a summary of all coordinates visited

## Non-Functional Requirements

- Immutability — Coordinate is a record, obstacle set and visit history are unmodifiable
- Fail-fast — invalid construction throws immediately with a clear message
- Audit trail — every visited coordinate and every blocked move is recorded in order
- Defensive API — all public methods guard against null inputs
- Single responsibility — each class owns one concern, no logic leaks across boundaries
- Open for extension — new commands can be added without modifying existing classes
