package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:x.class */
final class x extends Thread {
    x() {
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (true) {
            if (t.f718a < 0 && !be.e) {
                return;
            }
            be.f268a.repaint();
            try {
                Thread.sleep(50L);
            } catch (Exception unused) {
            }
            Thread.yield();
        }
    }
}
