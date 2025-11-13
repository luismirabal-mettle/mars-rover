package marsrover;

import java.util.List;

class Rover {
    public Rover(Plateau plateau, Position initialPosition) {
    }

    public Position explore(List<Instruction> instructions) {
        Instruction firstInstruction = instructions.get(0);
        var orientation = firstInstruction == Instruction.RIGHT ? Orientation.EAST :  Orientation.NORTH;
        int y = firstInstruction == Instruction.MOVE ? instructions.size() : 0;
        return new Position(0, y, orientation);
    }
}
