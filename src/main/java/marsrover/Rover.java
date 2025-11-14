package marsrover;

import java.util.List;

class Rover {
    private final Plateau plateau;
    private final Position initialPosition;

    public Rover(Plateau plateau, Position initialPosition) {
        this.plateau = plateau;
        this.initialPosition = initialPosition;
    }

    public Position explore(List<Instruction> instructions) {
        Coordinates currentCoordinates = initialPosition.coordinates();
        Orientation currentOrientation = initialPosition.orientation();

        for (Instruction instruction : instructions) {
            switch (instruction) {
                case MOVE -> {
                    currentCoordinates = currentCoordinates.move(currentOrientation);
                    plateau.checkRoverWithinBoundaries(currentCoordinates);
                }
                case LEFT -> currentOrientation = currentOrientation.rotateLeft();
                case RIGHT -> currentOrientation = currentOrientation.rotateRight();
            }
        }

        return new Position(currentCoordinates, currentOrientation);
    }

}
