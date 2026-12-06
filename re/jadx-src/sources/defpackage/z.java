package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:z.class */
final class z extends Thread {
    private final l a;

    z(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (l.m139b(this.a)) {
            be.f269a.m90b();
        }
        this.a.f672a.c();
        be.f269a.f346a = null;
        be.f269a = null;
        this.a.f672a = null;
        System.gc();
        if (l.c(this.a)) {
            this.a.o();
        }
        be.f265d = false;
        if (l.m139b(this.a)) {
            this.a.b(true);
        }
    }
}
