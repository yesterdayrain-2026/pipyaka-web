package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ab.class */
final class ab extends Thread {
    ab() {
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        aw awVar = new aw("autosave", false);
        awVar.a("levels completed", be.f293d);
        awVar.a("cur level", be.f294e);
        awVar.a("xp", be.f292c);
        awVar.a("wtypes", (byte) 14);
        for (int i = 0; i < 14; i++) {
            awVar.a(new StringBuffer().append("wcount").append(i).toString(), be.f295b[i]);
            awVar.a(new StringBuffer().append("wknown").append(i).toString(), be.f298a[i]);
        }
        awVar.a("sks", (byte) 11);
        for (int i2 = 0; i2 < 11; i2++) {
            awVar.a(new StringBuffer().append("sk").append(i2).toString(), be.f296c[i2]);
        }
        awVar.a("pitypes", (byte) 5);
        for (int i3 = 0; i3 < 5; i3++) {
            awVar.a(new StringBuffer().append("picount").append(i3).toString(), be.f297d[i3]);
            awVar.a(new StringBuffer().append("piknown").append(i3).toString(), be.f299b[i3]);
        }
        awVar.a("primr", be.f290b);
        awVar.a("secnd", be.f291c);
        awVar.a("lc", be.X);
        awVar.a();
        awVar.b();
    }
}
