package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bl.class */
final class bl extends Thread {
    private final l a;

    bl(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            Thread.sleep(be.f312a.nextInt(10000) + 10000);
        } catch (Exception unused) {
        }
        w.a(500, 1);
        this.a.p();
        this.a.h(this.a.m136b());
        l.a(this.a, this.a.m136b());
        this.a.f623b += this.a.m136b();
        be.X = l.m141c(this.a);
        l.b(this.a, 0);
        this.a.w = 0;
    }
}
