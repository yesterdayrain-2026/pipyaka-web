package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:v.class */
final class v extends Thread {
    v() {
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        aw awVar = new aw("btautosave", false);
        awVar.a("wtypes", (byte) 14);
        for (int i = 0; i < 14; i++) {
            awVar.a(new StringBuffer().append("wcount").append(i).toString(), be.f306e[i]);
        }
        awVar.a("sks", (byte) 11);
        for (int i2 = 0; i2 < 11; i2++) {
            awVar.a(new StringBuffer().append("sk").append(i2).toString(), be.f307f[i2]);
        }
        awVar.a("pitypes", (byte) 5);
        for (int i3 = 0; i3 < 5; i3++) {
            awVar.a(new StringBuffer().append("picount").append(i3).toString(), be.f308g[i3]);
        }
        awVar.a("bm", be.Y);
        awVar.a();
        awVar.b();
    }
}
