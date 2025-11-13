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
}
