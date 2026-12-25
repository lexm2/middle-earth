package net.sevenstars.middleearth.entity.beasts.fell_beast;

public enum FellBeastAttack {
    BITE(19, 1.5F), LEFT_CLAW(19, 1.5F), RIGHT_CLAW(19, 1.5F), FLY_BITE(1, 1.0F);

    // in ticks
    static final int FADE = 22, LENGTH = 30;
    // clear of vanilla's entity statuses
    private static final byte FIRST_STATUS = 100;

    // the tick the blow lands on, counting the first as 1, and how fast the clip plays
    final int strike;
    final float speed;

    FellBeastAttack(int strike, float speed) {
        this.strike = strike;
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
