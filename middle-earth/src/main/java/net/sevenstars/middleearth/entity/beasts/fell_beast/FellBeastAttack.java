package net.sevenstars.middleearth.entity.beasts.fell_beast;

public enum FellBeastAttack {
    BITE(FellBeastMarkers.BITE_STRIKE, FellBeastMarkers.BITE_DONE, 1.5F),
    LEFT_CLAW(FellBeastMarkers.LEFT_CLAW_STRIKE, FellBeastMarkers.LEFT_CLAW_DONE, 1.5F),
    RIGHT_CLAW(FellBeastMarkers.RIGHT_CLAW_STRIKE, FellBeastMarkers.RIGHT_CLAW_DONE, 1.5F),
    FLY_BITE(FellBeastMarkers.FLY_BITE_STRIKE, FellBeastMarkers.FLY_BITE_DONE, 1.0F),
    // has no clip of its own, shows as a hover
    WING_BLAST(12, 22, 1.0F);

    // clear of vanilla's entity statuses
    private static final byte FIRST_STATUS = 100;

    // the tick the blow lands on, counting the first as 1, the one it starts to recover on, and how fast the clip plays
    final int strike, done;
    final float speed;

    FellBeastAttack(float strike, float done, float speed) {
        this.strike = Math.max(1, Math.round(strike / speed));
        this.done = Math.round(done / speed);
        this.speed = speed;
    }

    byte status() {
        return (byte) (FIRST_STATUS + this.ordinal());
    }

    static FellBeastAttack fromStatus(byte status) {
        int index = status - FIRST_STATUS;
        return index >= 0 && index < values().length ? values()[index] : null;
    }
}
