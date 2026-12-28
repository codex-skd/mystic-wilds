package com.skd.mysticwilds.loot;

import com.skd.mysticwilds.util.MathUtil;

/**
 * Port of the original {@code loot/Serendipity} helper.
 *
 * <p>Each whole point of the serendipity attribute is an independent chance for one extra
 * looting level: the fractional remainder is the probability of one additional level.</p>
 */
public final class Serendipity {
    public static int calculateAdditional(double value) {
        int additional = 0;
        while (value > 0) {
            if (MathUtil.rand.nextDouble() < value) {
                additional++;
            }
            value--;
        }
        return additional;
    }

    private Serendipity() {
    }
}
