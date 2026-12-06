/*
 * Decompiled with CFR 0.152.
 */
final class bl
extends Thread {
    private final l a;

    bl(l l2) {
        this.a = l2;
    }

    public final void run() {
        try {
            Thread.sleep(be.a.nextInt(10000) + 10000);
        }
        catch (Exception exception) {}
        w.a(500, 1);
        this.a.p();
        this.a.h(this.a.b());
        l.a(this.a, this.a.b());
        this.a.b += this.a.b();
        be.X = l.c(this.a);
        l.b(this.a, 0);
        this.a.w = 0;
    }
}

