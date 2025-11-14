package marsrover;

public record Coordinates(int x, int y) {
    Coordinates move(Orientation orientation) {
        return new Coordinates(x + deltaX(orientation), y + deltaY(orientation));
    }

    boolean withinBoundariesOf(Coordinates coordinates) {
        return x < 0 || x > coordinates.x || y < 0 || y > coordinates.y;
    }

    private int deltaX(Orientation orientation) {
        return switch (orientation) {
            case EAST -> 1;
            case WEST -> -1;
            default -> 0;
        };
    }

    private int deltaY(Orientation orientation) {
        return switch (orientation) {
            case NORTH -> 1;
            case SOUTH -> -1;
            default -> 0;
        };
    }

    @Override
    public String toString() {
        return "(%d, %d)".formatted(x(), y());
    }
}
