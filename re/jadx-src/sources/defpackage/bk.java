package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bk.class */
final class bk extends Thread {
    private final l a;

    bk(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws ClassNotFoundException {
        this.a.f670s = 1;
        be.e();
        l.m();
        this.a.c();
    }
}
