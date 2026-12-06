package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:e.class */
final class e extends Thread {
    private final bd a;

    e(bd bdVar) {
        this.a = bdVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            Thread.yield();
            Thread.sleep(5000L);
        } catch (Exception unused) {
        }
        if (bd.a(this.a)) {
            return;
        }
        bd.m63a(this.a);
    }
}
