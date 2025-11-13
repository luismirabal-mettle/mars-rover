package marsrover;

import java.util.List;

class Rover {
    private final Position initialPosition;

    public Rover(Plateau plateau, Position initialPosition) {
        this.initialPosition = initialPosition;
    }

    public Position explore(List<Instruction> instructions) {
        Position finalPosition = initialPosition;
        for (Instruction instruction : instructions) {
            switch (instruction) {
                case MOVE -> {
                    var deltaX = finalPosition.orientation() == Orientation.EAST ? 1 : 0;
                    var deltaY = finalPosition.orientation() == Orientation.NORTH ? 1 : 0;
                    finalPosition = finalPosition.move(deltaX, deltaY);
                }
                case LEFT -> finalPosition = finalPosition.rotateLeft();
                case RIGHT -> finalPosition = finalPosition.rotateRight();
            }
        }
        return finalPosition;
    }

}
