package marsrover;

class Plateau {
    private final Coordinates maxCoordinates;

    public Plateau(Coordinates maxCoordinates) {
        this.maxCoordinates = maxCoordinates;
    }

    void checkRoverWithinBoundaries(Coordinates currentCoordinates) {
        if (currentCoordinates.withinBoundariesOf(maxCoordinates)) {
            throw new IllegalStateException(("Position %s is outside the plateau boundaries %s").formatted(currentCoordinates, maxCoordinates));
        }
    }

}
