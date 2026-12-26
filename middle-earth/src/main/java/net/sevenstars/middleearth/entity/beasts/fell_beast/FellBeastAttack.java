package net.sevenstars.middleearth.entity.beasts.fell_beast;

public enum FellBeastAttack {
    BITE(0, FellBeastMarkers.BITE_STRIKE, FellBeastMarkers.BITE_DONE, 1.5F),
    LEFT_CLAW(-1, FellBeastMarkers.LEFT_CLAW_STRIKE, FellBeastMarkers.LEFT_CLAW_DONE, FellBeastMarkers.CLAW_SPEED),
    RIGHT_CLAW(1, FellBeastMarkers.RIGHT_CLAW_STRIKE, FellBeastMarkers.RIGHT_CLAW_DONE, FellBeastMarkers.CLAW_SPEED),
    FLY_BITE(0, FellBeastMarkers.FLY_BITE_STRIKE, FellBeastMarkers.FLY_BITE_DONE, 1.0F);

    // clear of vanilla's entity statuses
    private static final byte FIRST_STATUS = 100;

    // the wing it sweeps with: 1 right, -1 left, 0 none
    final int side;
    // the tick the blow lands on or the wing starts to hit, counting the first as 1, the last it can hit on, and the one it starts to recover on
    final int strike, last, done;
    final float speed;

    FellBeastAttack(int side, float strike, float done, float speed) {
        this.side = side;
        this.strike = Math.max(1, Math.round(strike / speed));
        this.last = side == 0 ? this.strike : this.strike + FellBeastMarkers.SWEEP.length - 1;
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
