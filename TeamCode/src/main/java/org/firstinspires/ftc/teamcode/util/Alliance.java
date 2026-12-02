package org.firstinspires.ftc.teamcode.util;

public enum Alliance {
    RED(-1, 0),
    BLUE(1, 1);

    public final int value;
    public final int pipeline;

    private Alliance(int val, int pipeline) {
        this.value = val;
        this.pipeline = pipeline;
    }
}
