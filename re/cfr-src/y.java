/*
 * Decompiled with CFR 0.152.
 */
final class y
extends Thread {
    private final l a;

    y(l l2) {
        this.a = l2;
    }

    public final void run() {
        if (l.b(this.a)) {
            be.a.b();
        }
        l.a(this.a).b();
        l.a(this.a).c();
        be.a.a = null;
        be.a = null;
        l.a(this.a, null);
        System.gc();
        if (l.c(this.a)) {
            this.a.o();
        }
        if (l.d(this.a)) {
            this.a.r = 70;
            l.a(this.a, false);
            this.a.c(13);
            this.a.s = 1;
            this.a.o = -1;
        } else if (l.e(this.a)) {
            this.a.r = 71;
            l.a(this.a, false);
            this.a.c(0);
            this.a.s = 1;
            this.a.o = -1;
        }
        l.b(this.a, false);
        l.c(this.a, false);
        be.d = false;
        if (l.b(this.a)) {
            this.a.b(true);
        }
    }
}

