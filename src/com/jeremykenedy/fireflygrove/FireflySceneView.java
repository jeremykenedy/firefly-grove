package com.jeremykenedy.fireflygrove;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.view.View;

import java.io.IOException;
import java.io.InputStream;
import java.util.Random;

final class FireflySceneView extends View {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Paint light = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final RectF destination = new RectF();
    private final float[] particle = new float[5];
    private final FlightField flights = new FlightField(241109L);
    private final SharedPreferences preferences;
    private final FireflyOptions options;
    private Bitmap habitat, halo, haze;
    private long startedAt, elapsed;
    private boolean running;
    private final float bloom, atmosphere, exposure;
    private final boolean wings;
    private final int interval;

    FireflySceneView(Context context) {
        super(context);
        preferences = PreferenceManager.getDefaultSharedPreferences(context);
        options = FireflyOptions.resolve(preferences.getString("density", "handful"),
                preferences.getString("motion", "natural"), preferences.getString("glow_color", "warm"),
                preferences.getString("habitat", "woodland"), preferences.getBoolean("randomize_all", false),
                new Random(System.nanoTime()));
        bloom = level("bloom", "natural", .55f, 1f, 1.65f);
        atmosphere = "off".equals(preferences.getString("mist", "soft")) ? 0f
                : "dense".equals(preferences.getString("mist", "soft")) ? 1f : .4f;
        exposure = level("exposure", "natural", .78f, 1f, 1.22f);
        wings = !"hidden".equals(preferences.getString("wings", "visible"));
        String rate = preferences.getString("frame_rate", "30");
        interval = "24".equals(rate) ? 42 : "60".equals(rate) ? 17 : 33;
        light.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        setWillNotDraw(false);
        setFocusable(false);
    }

    private float level(String key, String fallback, float low, float medium, float high) {
        String value = preferences.getString(key, fallback);
        return "low".equals(value) ? low : "high".equals(value) ? high : medium;
    }

    void start() {
        if (running) return;
        running = true;
        startedAt = SystemClock.uptimeMillis() - elapsed;
        removeCallbacks(invalidator);
        postInvalidateOnAnimation();
    }

    void stop() {
        if (running) elapsed = SystemClock.uptimeMillis() - startedAt;
        running = false;
        removeCallbacks(invalidator);
    }

    private final Runnable invalidator = new Runnable() {
        @Override public void run() { if (running && isAttachedToWindow()) postInvalidateOnAnimation(); }
    };

    @Override protected void onDetachedFromWindow() {
        stop();
        super.onDetachedFromWindow();
    }

    private void prepare() {
        if (halo == null) {
            halo = sprite(new int[]{0xfffff9c4, options.glowColor, options.glowColor & 0xffffff},
                    new float[]{0f, .08f, 1f});
            haze = sprite(new int[]{0x35acc7d1, 0x09acc7d1, 0x00acc7d1},
                    new float[]{0, .45f, 1});
        }
        if (habitat != null) return;
        String name = options.habitat == 1 ? "meadow" : options.habitat == 2 ? "riverbank" : "woodland";
        try (InputStream input = getContext().getAssets().open("habitats/" + name + ".jpg")) {
            habitat = BitmapFactory.decodeStream(input);
        } catch (IOException unavailable) {
            // The packaged asset is optional for rendering flight and glow.
        }
    }

    private static Bitmap sprite(int[] colors, float[] stops) {
        Bitmap image = Bitmap.createBitmap(128, 128, Bitmap.Config.ARGB_8888);
        Paint glow = new Paint(Paint.ANTI_ALIAS_FLAG);
        glow.setShader(new RadialGradient(64, 64, 64, colors, stops, Shader.TileMode.CLAMP));
        new Canvas(image).drawCircle(64, 64, 64, glow);
        return image;
    }

    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getWidth() == 0 || getHeight() == 0) return;
        long frameStart = SystemClock.uptimeMillis();
        prepare();
        float time = (running ? SystemClock.uptimeMillis() - startedAt : elapsed) / 1000f;
        canvas.drawColor(0xff061014);
        if (habitat != null) {
            float scale = Math.max((float) getWidth() / habitat.getWidth(), (float) getHeight() / habitat.getHeight());
            float width = habitat.getWidth() * scale, height = habitat.getHeight() * scale;
            destination.set((getWidth() - width) / 2, (getHeight() - height) / 2,
                    (getWidth() + width) / 2, (getHeight() + height) / 2);
            paint.setAlpha(255);
            canvas.drawBitmap(habitat, null, destination, paint);
            paint.setColor(exposure < 1 ? 0x38000000 : exposure > 1 ? 0x1c90aeac : 0x10020b10);
            canvas.drawRect(0, 0, getWidth(), getHeight(), paint);
        }
        if (atmosphere > 0) drawMist(canvas, time);
        float unit = getHeight() / 1080f;
        for (int i = 0; i < options.count; i++) {
            flights.sample(i, time, options.speed, particle);
            float z = particle[2], strength = particle[3];
            float x = particle[0] * getWidth(), y = particle[1] * getHeight();
            float core = (1.2f + z * z * 3.4f) * unit;
            float radius = (12 + z * z * 36) * unit * bloom;
            light.setAlpha((int) ((70 + z * 110) * strength));
            destination.set(x - radius, y - radius, x + radius, y + radius);
            canvas.drawBitmap(halo, null, destination, light);
            paint.setColor(withAlpha(options.glowColor, (int) ((80 + z * 150) * strength)));
            canvas.drawOval(x - core, y - core * 1.6f, x + core, y + core * 1.6f, paint);
            if (wings && z > .66f && strength > .3f) {
                paint.setColor(withAlpha(0xffbdc6a8, (int) (75 * strength)));
                float span = core * (1.5f + Math.abs(particle[4]) * 1.8f);
                canvas.drawOval(x - span, y - core * .4f, x - core * .3f, y + core * .5f, paint);
                canvas.drawOval(x + core * .3f, y - core * .4f, x + span, y + core * .5f, paint);
            }
            paint.setColor(withAlpha(0xfffff8ce, (int) (255 * strength)));
            canvas.drawCircle(x, y + core * .4f, Math.max(.5f, core * .48f), paint);
        }
        if (running) {
            removeCallbacks(invalidator);
            postDelayed(invalidator, Math.max(0, interval - (SystemClock.uptimeMillis() - frameStart)));
        }
    }

    private void drawMist(Canvas canvas, float time) {
        for (int i = 0; i < 6; i++) {
            float x = getWidth() * (.5f + .48f * (float) Math.sin(time * .023 + i * 2.3));
            float y = getHeight() * (.5f + i * .065f + .025f * (float) Math.sin(time * .061 + i));
            float width = getWidth() * (.33f + (i % 3) * .09f);
            float height = getHeight() * (.07f + i * .008f);
            destination.set(x - width, y - height, x + width, y + height);
            light.setAlpha((int) (255 * atmosphere));
            canvas.drawBitmap(haze, null, destination, light);
        }
    }

    private static int withAlpha(int color, int alpha) {
        return (color & 0x00ffffff) | (Math.max(0, Math.min(255, alpha)) << 24);
    }
}
