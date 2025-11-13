package marsrover;

enum Orientation {
    EAST {
        @Override
        public Orientation right() {
            return SOUTH;
        }
    },
    SOUTH,
    NORTH {
        @Override
        public Orientation right() {
            return EAST;
        }

        @Override
        public Orientation left() {
            return WEST;
        }
    },
    WEST;

    public Orientation right() {
        return null;
    }

    public Orientation left() {
        return null;
    }
}
