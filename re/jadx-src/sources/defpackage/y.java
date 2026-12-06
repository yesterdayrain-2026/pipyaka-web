package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:y.class */
final class y extends Thread {
    private final l a;

    y(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (l.m139b(this.a)) {
            be.f269a.m90b();
        }
        l.m140a(this.a).b();
        l.m140a(this.a).c();
        be.f269a.f345a = null;
        be.f269a = null;
        l.a(this.a, (bg) null);
        System.gc();
        if (l.c(this.a)) {
            this.a.o();
        }
        if (l.d(this.a)) {
            this.a.f665r = 70;
            l.a(this.a, false);
            this.a.m123c(13);
            this.a.f670s = 1;
            this.a.f660o = -1;
        } else if (l.e(this.a)) {
            this.a.f665r = 71;
            l.a(this.a, false);
            this.a.m123c(0);
            this.a.f670s = 1;
            this.a.f660o = -1;
        }
        l.b(this.a, false);
        l.c(this.a, false);
        be.f265d = false;
        if (l.m139b(this.a)) {
            this.a.b(true);
        }
    }
}
