/*
 * Decompiled with CFR 0.152.
 */
final class ab
extends Thread {
    ab() {
    }

    public final void run() {
        int n2;
        aw aw2 = new aw("autosave", false);
        aw2.a("levels completed", be.d);
        aw2.a("cur level", be.e);
        aw2.a("xp", be.c);
        aw2.a("wtypes", (byte)14);
        for (n2 = 0; n2 < 14; ++n2) {
            aw2.a("wcount" + n2, be.b[n2]);
            aw2.a("wknown" + n2, be.a[n2]);
        }
        aw2.a("sks", (byte)11);
        for (n2 = 0; n2 < 11; ++n2) {
            aw2.a("sk" + n2, be.c[n2]);
        }
        aw2.a("pitypes", (byte)5);
        for (n2 = 0; n2 < 5; ++n2) {
            aw2.a("picount" + n2, be.d[n2]);
            aw2.a("piknown" + n2, be.b[n2]);
        }
        aw2.a("primr", be.b);
        aw2.a("secnd", be.c);
        aw2.a("lc", be.X);
        aw2.a();
        aw2.b();
    }
}

