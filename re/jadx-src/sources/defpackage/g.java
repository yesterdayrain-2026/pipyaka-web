package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:g.class */
final class g extends Thread {
    private final bd a;

    g(bd bdVar) {
        this.a = bdVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (bd.b(this.a)) {
            try {
                sleep(5000L);
            } catch (Exception unused) {
            }
        }
        if (bd.c(this.a)) {
            return;
        }
        bd.a(this.a, true);
        try {
            bd.a(this.a, bd.m66a(this.a).searchServices((int[]) null, ad.f20a, bd.m64a(this.a), bd.m65a(this.a)));
            bd.b(this.a, true);
        } catch (Exception e) {
            new StringBuffer().append("ss ex ").append(e).toString();
            bd.m67b(this.a);
        }
    }
}
