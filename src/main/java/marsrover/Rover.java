package marsrover;

import java.util.List;

class Rover {
    public Rover(Plateau plateau, Position initialPosition) {
    }

    public Position explore(List<Object> instructions) {
        return new Position(0, instructions.size(), Orientation.NORTH);
    }
}
