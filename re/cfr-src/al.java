/*
 * Decompiled with CFR 0.152.
 */
final class al
extends Thread {
    private final l a;

    al(l l2) {
        this.a = l2;
    }

    public final void run() {
        if (l.a(this.a)) {
            be.d();
        }
        be.W = l.a(this.a);
        be.a = new bi();
        bi.b = false;
        bi.e = 0;
        bi.a = be.a(l.a(this.a));
        l.k();
        this.a.a(1, false);
    }
}

