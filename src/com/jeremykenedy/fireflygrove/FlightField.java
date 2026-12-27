package com.jeremykenedy.fireflygrove;

import java.util.Random;

/** Independent smooth paths through three depth bands, without screen-edge resets. */
final class FlightField {
    static final int CAPACITY = 110;
    private final float[] phases = new float[CAPACITY * 6];

    FlightField(long seed) {
        Random random = new Random(seed);
        for (int i = 0; i < phases.length; i++) phases[i] = random.nextFloat() * 6.2831853f;
    }

    void sample(int index, float seconds, float speed, float[] output) {
        int i = index * 6;
        double t = seconds * speed;
        double a = phases[i];
        double b = phases[i + 1];
        float depth = .17f + .78f * (.5f + .5f * (float) Math.sin(t * .043 + phases[i + 4]));
        float x = .5f + .39f * (float) Math.sin(t * (.14 + index % 7 * .011) + a)
                + .065f * (float) Math.sin(t * .71 + b);
        float y = .51f + .29f * (float) Math.sin(t * (.19 + index % 5 * .019) + b)
                + .06f * (float) Math.cos(t * .83 + phases[i + 2]);
        float pulse = .5f + .5f * (float) Math.sin(t * (.73 + index % 9 * .067) + phases[i + 3]);
        output[0] = x;
        output[1] = y;
        output[2] = depth;
        output[3] = .06f + .94f * pulse * pulse * pulse;
        output[4] = (float) Math.sin(t * 36 + phases[i + 5]);
    }
}
