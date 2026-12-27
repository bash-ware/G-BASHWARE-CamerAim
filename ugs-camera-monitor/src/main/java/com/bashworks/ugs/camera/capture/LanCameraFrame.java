package com.bashworks.ugs.camera.capture;

import java.util.function.Supplier;
import org.openide.util.lookup.ServiceProvider;

/** Optional in-process bridge. Each validated JPEG is immutable after capture. */
@ServiceProvider(service = Supplier.class, path = "G-BASHWARE/CamerAim/Jpeg")
public final class LanCameraFrame implements Supplier<byte[]> {
    private record Snapshot(byte[] data, long time) {}
    private static volatile Snapshot latest;

    static void publish(byte[] jpeg) {
        latest = new Snapshot(jpeg, System.nanoTime());
    }

    static void clear() {
        latest = null;
    }

    @Override public byte[] get() {
        Snapshot frame = latest;
        return frame == null || System.nanoTime() - frame.time() > 2_000_000_000L
                ? null : frame.data();
    }
}
