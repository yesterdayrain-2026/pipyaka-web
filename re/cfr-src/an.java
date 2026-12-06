/*
 * Decompiled with CFR 0.152.
 */
final class an
extends Thread {
    private final l a;

    an(l l2) {
        this.a = l2;
    }

    public final void run() {
        l.a(this.a);
        this.a.c();
        be.a.b();
        be.a = null;
        System.gc();
        if (this.a.v == -2) {
            this.a.b(this.a.d);
            this.a.e();
            be.d = false;
            this.a.b(true);
            return;
        }
        if (this.a.v == -3) {
            this.a.o();
            be.d = false;
            this.a.b(true);
            return;
        }
        if (this.a.v == -1) {
            be.d = false;
            this.a.b(true);
            return;
        }
        this.a.a(this.a.v, false, false);
    }
}

