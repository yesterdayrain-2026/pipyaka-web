/*
 * Decompiled with CFR 0.152.
 */
final class e
extends Thread {
    private final bd a;

    e(bd bd2) {
        this.a = bd2;
    }

    public final void run() {
        try {
            Thread.yield();
            Thread.sleep(5000L);
        }
        catch (Exception exception) {}
        if (!bd.a(this.a)) {
            bd.a(this.a);
        }
    }
}

