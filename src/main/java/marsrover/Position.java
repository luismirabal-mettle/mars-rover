package marsrover;

record Position(int x, int y, Orientation orientation) {
    Position move(int deltaX, int deltaY) {
        return new Position(x() + deltaX, y() + deltaY, orientation());
    }

    Position rotateLeft() {
        return new Position(x(), y(), orientation().left());
    }

    Position rotateRight() {
        return new Position(x(), y(), orientation().right());
    }

    Position move() {
        int deltaX;
        if (orientation() == Orientation.EAST) deltaX = 1;
        else if (orientation() == Orientation.WEST) deltaX = -1;
        else deltaX = 0;

        int deltaY;
        if (orientation() == Orientation.NORTH) deltaY = 1;
        else if (orientation() == Orientation.SOUTH) deltaY = -1;
        else deltaY = 0;
        return move(deltaX, deltaY);
    }
}
