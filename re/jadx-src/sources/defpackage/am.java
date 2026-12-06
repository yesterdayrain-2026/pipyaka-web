package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:am.class */
final class am extends Thread {
    private final l a;

    am(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws ClassNotFoundException {
        this.a.f672a.e();
        try {
            Thread.sleep(2000L);
        } catch (Exception unused) {
        }
        this.a.a(true, this.a.v == -3);
    }
}
