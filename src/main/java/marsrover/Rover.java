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
                    var x = finalPosition.orientation() == Orientation.EAST ? finalPosition.x() + 1 : finalPosition.x();
                    var y = finalPosition.orientation() == Orientation.NORTH ? finalPosition.y() + 1 : finalPosition.y();
                    finalPosition = new Position(x, y, finalPosition.orientation());
                }
                case LEFT -> finalPosition = new Position(finalPosition.x(), finalPosition.y(), finalPosition.orientation().left());
                case RIGHT -> finalPosition = new Position(finalPosition.x(), finalPosition.y(), finalPosition.orientation().right());
            }
        }
        return finalPosition;
    }
}
