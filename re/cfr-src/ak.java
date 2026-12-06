/*
 * Decompiled with CFR 0.152.
 */
final class ak
extends Thread {
    private final l a;

    ak(l l2) {
        this.a = l2;
    }

    public final void run() {
        this.a.f();
        ++be.b;
        be.a.a(true, true);
        be.b += 2;
        be.a.a((byte)l.b(this.a), bi.a);
        if (be.e != 0 && bi.e == 0) {
            this.a.a(bi.a, false, false, true, -1);
        }
    }
}

