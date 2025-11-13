package marsrover;

record Position(Coordinates coordinates, Orientation orientation) {

    Position rotateLeft() {
        return new Position(coordinates, orientation().left());
    }

    Position rotateRight() {
        return new Position(coordinates, orientation().right());
    }

    Position move() {
        Coordinates moved = coordinates.move(orientation());
        return new Position(moved, this.orientation());
    }
}
