package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:an.class */
final class an extends Thread {
    private final l a;

    an(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws ClassNotFoundException {
        l.m138a(this.a);
        this.a.c();
        be.f269a.m90b();
        be.f269a = null;
        System.gc();
        if (this.a.v == -2) {
            this.a.b(this.a.d);
            this.a.e();
            be.f265d = false;
            this.a.b(true);
            return;
        }
        if (this.a.v == -3) {
            this.a.o();
            be.f265d = false;
            this.a.b(true);
        } else if (this.a.v != -1) {
            this.a.a(this.a.v, false, false);
        } else {
            be.f265d = false;
            this.a.b(true);
        }
    }
}
