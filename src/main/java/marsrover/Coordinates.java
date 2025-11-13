package marsrover;

public record Coordinates(int x, int y) {
    Coordinates move(Orientation orientation) {
        int deltaX = switch (orientation) {
            case EAST -> 1;
            case WEST -> -1;
            default -> 0;
        };

        int deltaY = switch (orientation) {
            case NORTH -> 1;
            case SOUTH -> -1;
            default -> 0;
        };

        return new Coordinates(this.x() + deltaX, this.y() + deltaY);
    }

    @Override
    public String toString() {
        return "(%d, %d)".formatted(x, y);
    }
}