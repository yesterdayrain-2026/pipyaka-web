package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:au.class */
final class au extends Thread {
    private final ad a;

    au(ad adVar) {
        this.a = adVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (ad.m7a(this.a).size() > 0) {
            if (ad.m8a(this.a)) {
                try {
                    sleep(5000L);
                } catch (Exception unused) {
                }
            }
            if (this.a.b) {
                return;
            }
            ad.a(this.a, true);
            bh bhVar = (bh) ad.m7a(this.a).elementAt(0);
            ad.m7a(this.a).removeElementAt(0);
            if (this.a.a(bhVar)) {
                ad.a(this.a, 0);
            } else {
                if (this.a.b) {
                    return;
                }
                ad.m9a(this.a);
                if (ad.b(this.a) <= 3) {
                    ad.m7a(this.a).insertElementAt(bhVar, ad.m7a(this.a).size());
                } else {
                    ad.a(this.a, 0);
                }
            }
            Thread.yield();
        }
        this.a.a = 4;
        this.a.f33a.a(1, true);
    }
}
