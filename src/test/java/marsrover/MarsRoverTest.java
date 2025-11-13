package marsrover;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MarsRoverTest {

    @Test
    void canMoveOnce() {
        var plateau = new Plateau(0, 1);
        var rover = new Rover(plateau, new Position(0, 0, Orientation.NORTH));

        Position finalPosition = rover.explore(List.of(Instruction.MOVE));

        assertEquals(new Position(0, 1, Orientation.NORTH), finalPosition);
    }

    private class Plateau {
        public Plateau(int x, int y) {
        }
    }

    private enum Orientation {
        EAST, NORTH
    }

    private record Position(int x, int y, Orientation orientation) {
    }

    private class Rover {
        public Rover(Plateau plateau, Position initialPosition) {
        }

        public Position explore(List<Object> instructions) {
            return new Position(0, 1, Orientation.NORTH);
        }
    }

    private enum Instruction {
        MOVE, RIGHT
    }
}
