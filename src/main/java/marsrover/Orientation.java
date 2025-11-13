package marsrover;

enum Orientation {
    EAST {
        @Override
        public Orientation right() {
            return SOUTH;
        }

        @Override
        public Orientation left() {
            return NORTH;
        }
    },
    SOUTH {
        @Override
        public Orientation right() {
            return WEST;
        }

        @Override
        public Orientation left() {
            return EAST;
        }
    },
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
    WEST {
        @Override
        public Orientation right() {
            return NORTH;
        }

        @Override
        public Orientation left() {
            return SOUTH;
        }
    };

    public Orientation right() {
        return null;
    }

    public Orientation left() {
        return null;
    }
}
