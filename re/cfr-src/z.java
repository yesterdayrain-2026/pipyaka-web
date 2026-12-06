/*
 * Decompiled with CFR 0.152.
 */
final class z
extends Thread {
    private final l a;

    z(l l2) {
        this.a = l2;
    }

    public final void run() {
        if (l.b(this.a)) {
            be.a.b();
        }
        this.a.a.c();
        be.a.a = null;
        be.a = null;
        this.a.a = null;
        System.gc();
        if (l.c(this.a)) {
            this.a.o();
        }
        be.d = false;
        if (l.b(this.a)) {
            this.a.b(true);
        }
    }
}

