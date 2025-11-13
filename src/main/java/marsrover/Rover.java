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
                    int deltaX;
                    if (finalPosition.orientation() == Orientation.EAST) deltaX = 1;
                    else if (finalPosition.orientation() == Orientation.WEST) deltaX = -1;
                    else deltaX = 0;

                    int deltaY;
                    if (finalPosition.orientation() == Orientation.NORTH) deltaY = 1;
                    else if (finalPosition.orientation() == Orientation.SOUTH) deltaY = -1;
                    else deltaY = 0;
                    finalPosition = finalPosition.move(deltaX, deltaY);
                }
                case LEFT -> finalPosition = finalPosition.rotateLeft();
                case RIGHT -> finalPosition = finalPosition.rotateRight();
            }
        }
        return finalPosition;
    }

}
