package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bm.class */
final class bm extends Thread {
    private final l a;

    bm(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws ClassNotFoundException {
        this.a.f670s = 1;
        be.d();
        l.l();
        this.a.c();
    }
}
