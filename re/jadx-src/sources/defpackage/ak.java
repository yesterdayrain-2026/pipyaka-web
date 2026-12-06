package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ak.class */
final class ak extends Thread {
    private final l a;

    ak(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        this.a.f();
        be.f266b++;
        be.f269a.a(true, true);
        be.f266b += 2;
        be.f269a.a((byte) l.b(this.a), bi.f459a);
        if (be.f294e == 0 || bi.f343e != 0) {
            return;
        }
        this.a.a(bi.f406a, false, false, true, -1);
    }
}
