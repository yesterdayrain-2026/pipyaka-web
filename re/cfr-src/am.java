/*
 * Decompiled with CFR 0.152.
 */
final class am
extends Thread {
    private final l a;

    am(l l2) {
        this.a = l2;
    }

    public final void run() {
        this.a.a.e();
        try {
            Thread.sleep(2000L);
        }
        catch (Exception exception) {}
        this.a.a(true, this.a.v == -3);
    }
}

