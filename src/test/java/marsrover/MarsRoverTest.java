package marsrover;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MarsRoverTest {

    @Test
    void canMoveOnce() {
        var plateau = new Plateau(new Coordinates(0, 1));
        var rover = new Rover(plateau, new Position(new Coordinates(0, 0), Orientation.NORTH));

        Position finalPosition = rover.explore(List.of(Instruction.MOVE));

        assertEquals(new Position(new Coordinates(0, 1), Orientation.NORTH), finalPosition);
    }

    @Test
    void canMoveTwice() {
        var plateau = new Plateau(new Coordinates(0, 2));
        var rover = new Rover(plateau, new Position(new Coordinates(0, 0), Orientation.NORTH));

        Position finalPosition = rover.explore(List.of(Instruction.MOVE, Instruction.MOVE));

        assertEquals(new Position(new Coordinates(0, 2), Orientation.NORTH), finalPosition);
    }

    @Test
    void canTurnRight() {
        var plateau = new Plateau(new Coordinates(0, 0));
        var rover = new Rover(plateau, new Position(new Coordinates(0, 0), Orientation.NORTH));

        Position finalPosition = rover.explore(List.of(Instruction.RIGHT));

        assertEquals(new Position(new Coordinates(0, 0), Orientation.EAST), finalPosition);
    }

    @Test
    void canTurnLeft() {
        var plateau = new Plateau(new Coordinates(0, 0));
        var rover = new Rover(plateau, new Position(new Coordinates(0, 0), Orientation.NORTH));

        Position finalPosition = rover.explore(List.of(Instruction.LEFT));

        assertEquals(new Position(new Coordinates(0, 0), Orientation.WEST), finalPosition);
    }

    @Test
    void canTurnTwice() {
        var plateau = new Plateau(new Coordinates(0, 0));
        var rover = new Rover(plateau, new Position(new Coordinates(0, 0), Orientation.NORTH));

        Position finalPosition = rover.explore(List.of(Instruction.RIGHT, Instruction.RIGHT));

        assertEquals(new Position(new Coordinates(0, 0), Orientation.SOUTH), finalPosition);
    }

    @Test
    void canTurnAndMove() {
        var plateau = new Plateau(new Coordinates(1, 0));
        var rover = new Rover(plateau, new Position(new Coordinates(0, 0), Orientation.NORTH));

        Position finalPosition = rover.explore(List.of(Instruction.RIGHT, Instruction.MOVE));

        assertEquals(new Position(new Coordinates(1, 0), Orientation.EAST), finalPosition);
    }

    @Test
    void canMoveInBothFromBottomLeft() {
        var plateau = new Plateau(new Coordinates(1, 1));
        var rover = new Rover(plateau, new Position(new Coordinates(0, 0), Orientation.NORTH));

        List<Instruction> instructions = List.of(Instruction.RIGHT, Instruction.MOVE, Instruction.LEFT, Instruction.MOVE);
        Position finalPosition = rover.explore(instructions);

        assertEquals(new Position(new Coordinates(1, 1), Orientation.NORTH), finalPosition);
    }

    @Test
    void canMoveInBothFromBottomRight() {
        var plateau = new Plateau(new Coordinates(1, 1));
        var rover = new Rover(plateau, new Position(new Coordinates(1, 0), Orientation.NORTH));

        List<Instruction> instructions = List.of(Instruction.LEFT, Instruction.MOVE, Instruction.RIGHT, Instruction.MOVE);
        Position finalPosition = rover.explore(instructions);

        assertEquals(new Position(new Coordinates(0, 1), Orientation.NORTH), finalPosition);
    }

    @Test
    void canMoveInBothDirectionsStartingAtTopLeft() {
        var plateau = new Plateau(new Coordinates(1, 1));
        var rover = new Rover(plateau, new Position(new Coordinates(0, 1), Orientation.SOUTH));

        List<Instruction> instructions = List.of(Instruction.LEFT, Instruction.MOVE, Instruction.RIGHT, Instruction.MOVE);
        Position finalPosition = rover.explore(instructions);

        assertEquals(new Position(new Coordinates(1, 0), Orientation.SOUTH), finalPosition);
    }

    @Test
    void canMoveInBothDirectionsStartingAtTopRight() {
        var plateau = new Plateau(new Coordinates(1, 1));
        var rover = new Rover(plateau, new Position(new Coordinates(1, 1), Orientation.SOUTH));

        List<Instruction> instructions = List.of(Instruction.RIGHT, Instruction.MOVE, Instruction.LEFT, Instruction.MOVE);
        Position finalPosition = rover.explore(instructions);

        assertEquals(new Position(new Coordinates(0, 0), Orientation.SOUTH), finalPosition);
    }

    @Test
    void canFollowSeveralInstructions() {
        var plateau = new Plateau(new Coordinates(5, 5));
        var rover = new Rover(plateau, new Position(new Coordinates(1, 2), Orientation.NORTH));

        List<Instruction> instructions = List.of(
                Instruction.LEFT,
                Instruction.MOVE,
                Instruction.LEFT,
                Instruction.MOVE,
                Instruction.LEFT,
                Instruction.MOVE,
                Instruction.LEFT,
                Instruction.MOVE,
                Instruction.MOVE
        );
        Position finalPosition = rover.explore(instructions);

        assertEquals(new Position(new Coordinates(1, 3), Orientation.NORTH), finalPosition);
    }

    @Test
    void canFollowSeveralInstructionsSecondExample() {
        var plateau = new Plateau(new Coordinates(5, 5));
        var rover = new Rover(plateau, new Position(new Coordinates(3, 3), Orientation.EAST));

        List<Instruction> instructions = List.of(
                Instruction.MOVE,
                Instruction.MOVE,
                Instruction.RIGHT,
                Instruction.MOVE,
                Instruction.MOVE,
                Instruction.RIGHT,
                Instruction.MOVE,
                Instruction.RIGHT,
                Instruction.RIGHT,
                Instruction.MOVE
        );
        Position finalPosition = rover.explore(instructions);

        assertEquals(new Position(new Coordinates(5, 1), Orientation.EAST), finalPosition);
    }

    @Test
    void failsIfMoveOutsideThePlateau() {
        var plateau = new Plateau(new Coordinates(0, 0));
        var rover = new Rover(plateau, new Position(new Coordinates(0, 0), Orientation.NORTH));

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> rover.explore(List.of(Instruction.MOVE))
        );
        assertEquals("Position (0, 1) is outside the plateau boundaries (0, 0)", exception.getMessage());
    }
}
