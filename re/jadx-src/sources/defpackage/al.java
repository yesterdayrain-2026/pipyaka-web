package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:al.class */
final class al extends Thread {
    private final l a;

    al(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (l.a(this.a)) {
            be.d();
        }
        be.W = l.m137a(this.a);
        be.f269a = new bi();
        bi.f344b = false;
        bi.f343e = 0;
        bi.f459a = be.m83a(l.m137a(this.a));
        l.k();
        this.a.a(1, false);
    }
}
