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
        int x = initialPosition.x();
        int y = initialPosition.y();
        Orientation o = initialPosition.orientation();
        int mx = plateau.getMX();
        int my = plateau.getMY();

        for (Instruction inst : instructions) {
            if (inst == Instruction.MOVE) {
                int deltaX = 0;
                int deltaY = 0;
                if (o == Orientation.EAST) {
                    deltaX = 1;
                    deltaY = 0;
                } else if (o == Orientation.WEST) {
                    deltaX = -1;
                    deltaY = 0;
                } else if (o == Orientation.NORTH) {
                    deltaX = 0;
                    deltaY = 1;
                } else if (o == Orientation.SOUTH) {
                    deltaX = 0;
                    deltaY = -1;
                }
                x = x + deltaX;
                y = y + deltaY;

                if (x < 0 || x > mx || y < 0 || y > my) {
                    throw new IllegalStateException("Position (%d, %d) is outside the plateau boundaries (%d, %d)".formatted(x, y, mx, my));
                }
            } else if (inst == Instruction.LEFT) {
                if (o == Orientation.NORTH) {
                    o = Orientation.WEST;
                } else if (o == Orientation.WEST) {
                    o = Orientation.SOUTH;
                } else if (o == Orientation.SOUTH) {
                    o = Orientation.EAST;
                } else if (o == Orientation.EAST) {
                    o = Orientation.NORTH;
                }
            } else if (inst == Instruction.RIGHT) {
                if (o == Orientation.NORTH) {
                    o = Orientation.EAST;
                } else if (o == Orientation.EAST) {
                    o = Orientation.SOUTH;
                } else if (o == Orientation.SOUTH) {
                    o = Orientation.WEST;
                } else if (o == Orientation.WEST) {
                    o = Orientation.NORTH;
                }
            }
        }

        return new Position(x, y, o);
    }

}
