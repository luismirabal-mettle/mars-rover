package marsrover;

enum Orientation {
    EAST {
        @Override
        public Orientation right() {
            return SOUTH;
        }
    }, SOUTH, NORTH {
        @Override
        public Orientation right() {
            return EAST;
        }
    }, WEST;

    public Orientation right() {
        return null;
    }
}
