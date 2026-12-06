/*
 * Decompiled with CFR 0.152.
 */
final class x
extends Thread {
    x() {
    }

    public final void run() {
        while (t.a >= 0 || be.e) {
            be.a.repaint();
            try {
                Thread.sleep(50L);
            }
            catch (Exception exception) {}
            Thread.yield();
        }
    }
}

