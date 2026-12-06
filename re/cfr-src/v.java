/*
 * Decompiled with CFR 0.152.
 */
final class v
extends Thread {
    v() {
    }

    public final void run() {
        int n2;
        aw aw2 = new aw("btautosave", false);
        aw2.a("wtypes", (byte)14);
        for (n2 = 0; n2 < 14; ++n2) {
            aw2.a("wcount" + n2, be.e[n2]);
        }
        aw2.a("sks", (byte)11);
        for (n2 = 0; n2 < 11; ++n2) {
            aw2.a("sk" + n2, be.f[n2]);
        }
        aw2.a("pitypes", (byte)5);
        for (n2 = 0; n2 < 5; ++n2) {
            aw2.a("picount" + n2, be.g[n2]);
        }
        aw2.a("bm", be.Y);
        aw2.a();
        aw2.b();
    }
}

