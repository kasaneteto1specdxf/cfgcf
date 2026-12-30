package com.velocity;

public class VelocitySettings {
    public boolean enabled = true;
    public boolean horizontalEnabled = true;
    public boolean verticalEnabled = true;
    public float horizontal = 0.80F;
    public float vertical = 0.80F;
    public VelocityMode mode = VelocityMode.SCALE;

    public void reset() {
        enabled = true;
        horizontalEnabled = true;
        verticalEnabled = true;
        horizontal = 0.80F;
        vertical = 0.80F;
        mode = VelocityMode.SCALE;
        VelocityConfig.save();
    }

    public float apply(float impulse, float factor) {
        factor = Math.max(0.0F, Math.min(1.0F, factor));
        switch (mode) {
            case REDUCE: return impulse * (1.0F - factor);
            case LIMIT:
                float cap = 0.42F * factor;
                return Math.copySign(Math.min(Math.abs(impulse), cap), impulse);
            case SCALE:
            default: return impulse * factor;
        }
    }
}
