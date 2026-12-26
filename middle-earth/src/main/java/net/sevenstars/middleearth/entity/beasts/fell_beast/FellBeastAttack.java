package net.sevenstars.middleearth.entity.beasts.fell_beast;

public enum FellBeastAttack {
    BITE(0, FellBeastMarkers.BITE_STRIKE, FellBeastMarkers.BITE_DONE, 1.5F, 1),
    LEFT_CLAW(-1, FellBeastMarkers.LEFT_CLAW_STRIKE, FellBeastMarkers.LEFT_CLAW_DONE, FellBeastMarkers.CLAW_SPEED, FellBeastMarkers.SWEEP.length),
    RIGHT_CLAW(1, FellBeastMarkers.RIGHT_CLAW_STRIKE, FellBeastMarkers.RIGHT_CLAW_DONE, FellBeastMarkers.CLAW_SPEED, FellBeastMarkers.SWEEP.length),
    // stays ready for a while on the rider's order, as one tick is too hard to time
    FLY_BITE(0, FellBeastMarkers.FLY_BITE_STRIKE, FellBeastMarkers.FLY_BITE_DONE, 1.0F, 10);

    // clear of vanilla's entity statuses
    private static final byte FIRST_STATUS = 100;

    // the wing it sweeps with: 1 right, -1 left, 0 none
    final int side;
    // the first tick it can hit on, counting from 1, the last, and the one it starts to recover on
    final int strike, last, done;
    final float speed;

    FellBeastAttack(int side, float strike, float done, float speed, int window) {
        this.side = side;
        this.strike = Math.max(1, Math.round(strike / speed));
        this.last = this.strike + window - 1;
        this.done = Math.round(done / speed);
        this.speed = speed;
    }

    boolean sweeps() {
        return this.side != 0;
    }

    byte status() {
        return (byte) (FIRST_STATUS + this.ordinal());
    }

    static FellBeastAttack fromStatus(byte status) {
        int index = status - FIRST_STATUS;
        return index >= 0 && index < values().length ? values()[index] : null;
    }
}
