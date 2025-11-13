package marsrover;

class Plateau {
    private final int x;
    private final int y;

    public Plateau(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void checkWithinBoundaries(Coordinates coordinates) {
        if (coordinates.x() < 0 || coordinates.x() > x || coordinates.y() < 0 || coordinates.y() > y) {
            throw new IllegalArgumentException("Coordinates %s are outside the plateau boundaries (%d, %d)".formatted(coordinates, x, y));
        }
    }
}
