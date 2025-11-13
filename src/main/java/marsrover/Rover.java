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
        Position finalPosition = initialPosition;
        for (Instruction instruction : instructions) {
            switch (instruction) {
                case MOVE -> finalPosition = finalPosition.move();
                case LEFT -> finalPosition = finalPosition.rotateLeft();
                case RIGHT -> finalPosition = finalPosition.rotateRight();
            }
            plateau.checkWithinBoundaries(finalPosition.coordinates());
        }
        return finalPosition;
    }

}
