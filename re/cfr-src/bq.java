/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bq {
    public static int[] a;
    public static int[] b;
    public static int[] c;
    public static int[] d;
    public static final int[] e;
    public static int[] f;
    public static int[] g;
    private byte d;
    private int[] h;
    private int[] i;
    private int[] j;
    private static int a;
    private static byte e;
    private static byte f;
    private static int b;
    private static int c;
    private static byte g;
    private static byte h;
    private static int d;
    private static int e;
    private static byte[] a;
    private static byte[] b;
    private static int f;
    private static int g;
    private static byte i;
    private static byte[] c;
    private static int h;
    private static int i;
    private static byte j;
    private static int j;
    private static int k;
    private static byte k;
    private static byte l;
    private static int l;
    private static int m;
    public byte a;
    public boolean a;
    public byte b;
    public byte c;
    private byte m;
    private byte n;
    private boolean g;
    private c a;
    private i a;
    public az a;
    private az c;
    public az b;
    private boolean h;
    private boolean i;
    private boolean j;
    private int n;
    public boolean b;
    public boolean c;
    public boolean d;
    private byte[] d;
    private byte o;
    private boolean k;
    private boolean l;
    private int o;
    private int p;
    private int q;
    private byte p;
    private byte q;
    private boolean m;
    public static boolean[][] a;
    public boolean e;
    public boolean f;
    private boolean n;
    private static byte[] e;
    private bp a;

    private bq(byte by, byte by2, byte by3, az az2, byte[] byArray) {
        this.a = by;
        this.m = this.b = by2;
        this.n = this.c = by3;
        by = (byte)(by2 * 30 + 15);
        int n2 = by3 * 30 + 15;
        if (a == null) {
            a = new boolean[bi.c][bi.d];
        }
        this.a = az2;
        this.c = az2;
        this.d = byArray;
        this.p = -1;
        this.n = -1;
        this.q = az.a(this.a, (int)this.a);
        switch (this.a) {
            case -1: {
                this.f = true;
                this.i = true;
                this.p = (byte)-1;
                break;
            }
            case -3: {
                this.f = true;
                this.i = true;
                break;
            }
            case -4: {
                this.a = new c(bi.aS, 0, -1, -1, by, n2, 20, 0, 5, false, true, true);
                this.o = 150;
                this.q = 5;
                this.p = 0;
                if (this.a != null) {
                    this.a(this.a.a(), this.a);
                }
                this.n = true;
                this.l = true;
                break;
            }
            case -5: {
                this.a = new c(bi.ba, 0, -1, -1, by, n2, 500, 0, 100, false, true, false);
                this.a.g = c.c;
                this.a.h = true;
                this.o = 100;
                this.p = -1;
                this.n = -1;
                this.q = 30;
                this.p = (byte)2;
                this.q = (byte)4;
                this.h = new int[30];
                this.i = new int[30];
                this.j = new int[30];
                if (this.a != null) {
                    this.a(this.a.a(), this.a);
                }
                this.n = true;
                break;
            }
            case -6: {
                this.a = new c(bi.bb, 0, -1, -1, by, n2, 1, 1, 1, false, false, false);
                this.a.h = true;
                this.i = false;
                this.j = false;
                this.a.g = c.b;
                this.q = (byte)6;
                this.q = 45;
                this.p = (byte)3;
                this.g = true;
                this.p = -1;
                this.n = -1;
                if (this.a == null) break;
                this.a(this.a.a(), this.a);
                break;
            }
            case 0: {
                this.a = new c(bi.j, 2, -1, -1, by, n2, a, e, f, false, true, false);
                this.a.g = c.c;
                this.o = b;
                this.n = this.p = c;
                this.p = g;
                this.q = 1;
                this.e = true;
                break;
            }
            case 3: {
                this.a = new c(bi.o, 2, -1, -1, by, n2, a, 0, i, false, true, false);
                this.a.g = c.c;
                this.o = d;
                this.p = -1;
                this.n = -1;
                this.p = (byte)2;
                this.q = 1;
                if (this.a != null) {
                    this.a(this.a.a(), this.a);
                }
                this.n = true;
                break;
            }
            case 7: {
                this.a = new c(bi.p, 0, -1, -1, by, n2, a, 0, l, false, false, false);
                this.a.g = c.c;
                this.o = this.d != null ? this.d[0] * 6 : 60;
                this.p = -1;
                this.n = -1;
                this.p = g;
                this.q = (byte)5;
                if (this.a != null) {
                    this.a(this.a.a(), this.a);
                }
                this.a.h = true;
                this.n = true;
                this.g = true;
                break;
            }
            case 2: {
                this.a = new c(bi.V, 0, -1, -1, by, n2, g, 0, i, false, true, false);
                this.a.g = c.c;
                this.a.a.b = (byte)be.a.nextInt(this.a.a.a.g);
                this.o = f;
                this.p = 1;
                this.q = (byte)2;
                if (this.a != null) {
                    this.a(this.a.a(), this.a);
                }
                this.n = true;
                break;
            }
            case 11: {
                this.a = new i(bi.U);
                this.q = 0;
                this.n = this.p = az.a(this.a);
                this.p = 0;
                if (az2 == null) {
                    this.i = true;
                }
                this.b = false;
                this.j = true;
                this.f = true;
                break;
            }
            case 5: {
                this.a = new c(bi.k, 2, -1, -1, by, n2, a, 100, 0, false, true, false);
                this.a.g = c.c;
                this.a.g = true;
                this.o = h;
                this.p = g;
                this.q = 1;
                if (this.a != null) {
                    this.a(this.a.a(), this.a);
                }
                this.n = true;
                break;
            }
            case 10: {
                this.a = new i(bi.af);
                this.a.b = (byte)be.a.nextInt(this.a.a.g);
                this.q = 6;
                this.p = 0;
                if (az2 == null) {
                    this.i = true;
                }
                this.j = true;
                this.f = true;
                break;
            }
            case 9: {
                this.a = new c(bi.ah, 0, -1, -1, by, n2, i, 0, j, false, true, false);
                this.a.g = c.b;
                this.a.a.b = (byte)be.a.nextInt(this.a.a.a.g);
                this.o = 100;
                this.n = this.p = j;
                this.p = (byte)2;
                this.q = (byte)3;
                if (this.a != null) {
                    this.a(this.a.a(), this.a);
                    this.c = null;
                }
                this.n = true;
                break;
            }
            case 12: {
                this.a = new c(bi.ap, (byte)be.a.nextInt(bi.ap.g), -1, -1, by, n2, k, 0, l, false, true, false);
                this.a.g = c.c;
                this.a.h = true;
                this.o = l;
                this.n = this.p = c;
                this.p = g;
                this.q = (byte)4;
                this.e = true;
                break;
            }
            case 13: {
                this.a = new i(bi.ay);
                this.q = (byte)6;
                this.p = (byte)2;
                if (az2 == null) {
                    this.i = true;
                }
                this.b = false;
                this.j = true;
                this.f = true;
                break;
            }
            case 1: {
                this.a = new c(bi.s, 2, -1, -1, by, n2, a, e, f, false, true, false);
                this.a.g = c.c;
                this.o = b;
                this.n = this.p = c;
                this.p = g;
                this.q = (byte)8;
                this.e = true;
                break;
            }
            case 4: {
                this.a = new c(bi.t, 2, -1, -1, by, n2, a, 0, i, false, true, false);
                this.a.g = c.c;
                this.o = d;
                this.p = -1;
                this.n = -1;
                this.p = (byte)2;
                this.q = (byte)8;
                if (this.a != null) {
                    this.a(this.a.a(), this.a);
                }
                this.n = true;
                break;
            }
            case 6: {
                this.a = new c(bi.u, 2, -1, -1, by, n2, a, 100, 0, false, true, false);
                this.a.g = c.c;
                this.a.g = true;
                this.o = h;
                this.p = g;
                this.q = (byte)8;
                if (this.a != null) {
                    this.a(this.a.a(), this.a);
                }
                this.n = true;
                break;
            }
            case 8: {
                this.a = new c(bi.v, 0, -1, -1, by, n2, a, 0, l, false, false, false);
                this.a.g = c.c;
                this.o = this.d != null ? this.d[0] * 6 : 60;
                this.p = -1;
                this.n = -1;
                this.p = g;
                this.q = (byte)7;
                if (this.a != null) {
                    this.a(this.a.a(), this.a);
                }
                this.a.h = true;
                this.n = true;
                this.g = true;
            }
        }
        if (this.a != null && this.n && this.a == -5) {
            this.m = this.a.d;
            this.a.d = false;
        }
        if (this.f) {
            bq.b(by2, by3, false);
        }
        if (bi.e != null) {
            bi.e.addElement(this);
        }
    }

    public static bq a(byte by, byte by2, byte by3, az az2, byte[] byArray, boolean bl2) {
        bq bq2 = new bq(by, by2, by3, az2, byArray);
        new bq(by, by2, by3, az2, byArray).d = bl2;
        return bq2;
    }

    private static void b(byte by, byte by2, boolean bl2) {
        if (a != null && ax.a(by, by2) && a[by][by2] == bl2) {
            bq.a[by][by2] = !bl2;
        }
    }

    public static boolean a(byte by) {
        return by == 0 || by == 12 || by == 1;
    }

    public static boolean b(byte by) {
        return by == 10 || by == 11 || by == -1 || by == -3 || by == 13;
    }

    public static boolean c(byte by) {
        return by == 2 || by == 9 || by == 5 || by == 3 || by == 7 || by == 4 || by == 6 || by == 8 || by == -4 || by == -5;
    }

    public static boolean d(byte by) {
        return by == 7 || by == 8;
    }

    public static boolean e(byte by) {
        return by == 0 || by == 5 || by == 12 || by == 7 || by == 1 || by == 6 || by == 8;
    }

    public final boolean a() {
        return this.g && (this.a == 7 || this.a == 8);
    }

    public static bq[] a(byte by, byte by2) {
        bq bq2;
        int n2;
        int n3 = 0;
        for (n2 = 0; n2 < bi.e.size(); ++n2) {
            bq2 = (bq)bi.e.elementAt(n2);
            if (bq2 == null || bq2.b != by || bq2.c != by2) continue;
            ++n3;
        }
        bq[] bqArray = new bq[n3];
        n3 = 0;
        for (n2 = 0; n2 < bi.e.size(); ++n2) {
            bq2 = (bq)bi.e.elementAt(n2);
            if (bq2 == null || bq2.b != by || bq2.c != by2) continue;
            bqArray[n3++] = bq2;
        }
        return bqArray;
    }

    public static bq[] b(byte by, byte by2) {
        bq[] bqArray = bq.a(by, by2);
        if (bqArray != null) {
            bq[] bqArray2 = null;
            for (int n2 = 0; n2 < 2; n2 = (int)((byte)(n2 + 1))) {
                by2 = 0;
                for (int n3 = 0; n3 < bqArray.length; n3 = (int)((byte)(n3 + 1))) {
                    if (!bqArray[n3].f || !bqArray[n3].j) continue;
                    if (n2 == 0) {
                        by2 = (byte)(by2 + 1);
                        continue;
                    }
                    byte by3 = by2;
                    by2 = (byte)(by2 + 1);
                    bqArray2[by3] = bqArray[n3];
                }
                if (n2 != 0) continue;
                if (by2 == 0) {
                    return null;
                }
                bqArray2 = new bq[by2];
            }
            return bqArray2;
        }
        return null;
    }

    public static boolean a(byte by, byte by2) {
        bq[] bqArray = bq.a(by, by2);
        if (bqArray != null) {
            for (by2 = 0; by2 < bqArray.length; by2 = (byte)(by2 + 1)) {
                if (!bqArray[by2].e || bqArray[by2].b) continue;
                return true;
            }
        }
        return false;
    }

    public static boolean b(byte by, byte by2) {
        bq[] bqArray = bq.a(by, by2);
        if (bqArray != null) {
            for (by2 = 0; by2 < bqArray.length; by2 = (byte)(by2 + 1)) {
                if (!bqArray[by2].f) continue;
                return true;
            }
        }
        return false;
    }

    private void a(byte by, az az2) {
        int n2;
        if (this.b) {
            return;
        }
        if (bq.a(this.a) && az2 != null && this.a != az2) {
            n2 = 0;
            if (az2.a != null && (az2.d == 3 && az2.a.a == 1 || az2.d == 9)) {
                this.p = 1;
                this.q /= 3;
                n2 = 1;
            }
            if (n2 != 0) {
                this.a(this.b, this.c, false, true);
                return;
            }
        }
        n2 = 0;
        if (this.a == -4) {
            n2 = 20;
        }
        if (this.a == -5) {
            n2 = 30;
        }
        if (this.a == -6) {
            n2 = 60;
        }
        if (this.a == 0) {
            n2 = be.a.nextInt(5) * 10;
        }
        if (this.a == 3 || this.a == 4) {
            n2 = 30;
        }
        if (this.a == 2) {
            n2 = 30;
        }
        if (this.a == 5 || this.a == 6) {
            n2 = 40;
        }
        if (this.a == 9) {
            n2 = 30;
        }
        if (this.a == 12) {
            n2 = 30;
        }
        if (this.a == 7 || this.a == 8) {
            n2 = 60;
        }
        if (this.a == 1) {
            n2 = be.a.nextInt(5) * 10;
        }
        if (this.a.i) {
            n2 = 0;
        }
        int n3 = 0;
        int n4 = 0;
        switch (by) {
            case 0: {
                n4 = this.o;
                break;
            }
            case 1: {
                n3 = -this.o;
                break;
            }
            case 2: {
                n4 = -this.o;
                break;
            }
            case 3: {
                n3 = this.o;
            }
        }
        if (this.a == -6) {
            n4 = 0;
            n3 = 0;
        }
        this.a.a(n3, n4, n2);
        this.c = az2;
        if (this.a == 0 || this.a == 3 || this.a == 1 || this.a == 4) {
            by = 0;
            if (this.a.i > true) {
                by = 1;
            } else if (this.a.h < 0) {
                by = 1;
            }
            this.a.a.a(null, (byte)0, (byte)2, (byte)-1, (byte)this.a.a.a.g, true, by != 0, (byte)10);
        }
        if (this.a == 2 || this.a == 9 || this.a == 12) {
            this.a.a.a(true, false, (byte)1);
        }
        this.b = true;
    }

    public final void a(byte by, byte by2, boolean bl2) {
        this.a(by, by2, bl2, false);
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(byte by, byte by2, boolean bl2, boolean bl3) {
        aj aj2;
        int n2;
        if (this.f && !bl2) {
            if (bi.b && this.b != null) {
                if (bi.a.b(this.b.b)) {
                    return;
                }
                this.b.a(false, by, by2, true, false);
            }
            if (!bi.b && !bi.c()) {
                if (bi.a != this.b) return;
                this.b.a(false, by, by2, true, false);
                return;
            }
        }
        if (this.b != null) {
            if (this.a == -1 || this.a == -2) {
                if (!bi.b && !bi.c()) return;
                this.b.a(0, 0, 0, false, false);
                return;
            }
            if (this.a == -3) {
                if (!bi.b && !bi.c() || this.b.j) return;
                this.b.a(0, 0, 0, false, false);
                return;
            }
            if (this.a == 11) {
                if (!this.j) {
                    return;
                }
                if (this.b.h) return;
                if (this.b.d == 2) {
                    this.n = 0;
                }
                if (this.b.i) {
                    this.q = this.b.p;
                    this.n = 0;
                } else {
                    this.g = true;
                    this.a.a = false;
                    this.a.a(a, false, false, (byte)0);
                }
                if (!bi.c() && !b.a(this.b, this.a)) {
                    this.q /= 2;
                }
                --this.n;
                if (this.n <= 0) {
                    this.b();
                }
                this.j = false;
                this.b = true;
                if (ax.b(by, by2)) {
                    be.a.a(be.t, 0);
                }
            } else {
                if (this.a == 10) {
                    if (bi.b || bi.c()) {
                        byte by3;
                        if (this.b.d == 2) {
                            return;
                        }
                        int n3 = 2;
                        byte by4 = -1;
                        if (this.a != null) {
                            by4 = this.a.b;
                        }
                        byte by5 = bi.a(this.b, this.c);
                        if (!(bi.c() || be.c || b.a(this.b, this.a))) {
                            by3 = 0;
                        }
                        this.b.a(this.b, this.c, this.b.g, (byte)this.q, false, false, false, by5, by4, (byte)2, by3);
                    }
                    this.b();
                    return;
                }
                if (!(this.a != 13 || bi.c() || be.c || b.a(this.b, this.a))) {
                    return;
                }
            }
        }
        if (this.h) {
            return;
        }
        this.h = true;
        if (this.a == 11) {
            this.h = false;
        }
        if ((this.a == 0 || this.a == 12 || this.a == 1) && this.b) {
            this.q /= 2;
            this.p = h;
        }
        int n4 = by * 30 + 15;
        int n5 = by2 * 30 + 15;
        int n6 = 0;
        if (this.a != null) {
            c c2 = this.a;
            n2 = ((ax)c2).f / 10;
            c2 = this.a;
            n5 = ((ax)c2).g / 10;
            n6 = this.a.c;
            if (this.a == 2) {
                n6 -= 5;
            }
        }
        if (this.q != 0 && (aj2 = aj.a(this.q, this.p, n2, n5, n6, this.q, this.a, this.c, this.a)) != null) {
            void var4_9;
            aj2.b = var4_9;
            if (this.a == 2) {
                if (ax.b(by, by2)) {
                    be.a.a(be.t, 0);
                }
                aj2.a = (byte)az.b(this.a, (int)this.a);
                if (bi.c()) {
                    aj2.a = (byte)(aj2.a << 1);
                }
            }
            if (this.a == 9) {
                aj2.a(j, this.c);
            }
        }
        if (ax.a(by, by2)) {
            if (this.a == 0 || this.a == 5 || this.a == 3 || this.a == 12 || this.a == 7 || this.a == -6 || this.a == 1 || this.a == 4 || this.a == 6 || this.a == 8) {
                if (ax.b(by, by2)) {
                    be.a.a(be.o, 0);
                }
                if (this.a == 12 || this.a == 7 || this.a == -6 || this.a == -5 || this.a == 8) {
                    if (bi.as != null && ae.a(this.a.j ? 1 : 0, (byte)this.a.k) == 0 && !aq.a(this.a.j ? 1 : 0, this.a.k)) {
                        c c3 = this.a;
                        c c4 = c3;
                        c4 = this.a;
                        new ae(bi.as, (byte)be.a.nextInt(bi.as.g), ((ax)c3).f / 10, ((ax)c4).g / 10, be.ad);
                    }
                } else if (bi.n != null && ae.a(this.a.j ? 1 : 0, (byte)this.a.k) == 0 && !aq.a(this.a.j ? 1 : 0, this.a.k)) {
                    c c5 = this.a;
                    c c6 = c5;
                    c6 = this.a;
                    new ae(bi.n, (byte)be.a.nextInt(bi.n.g), ((ax)c5).f / 10, ((ax)c6).g / 10, be.ad);
                }
            }
            if (this.a == 9 && this.c == null) {
                this.a.a.a();
                this.a.a(0, 0, 0);
                if (bi.ax != null) {
                    c c7 = this.a;
                    c c8 = c7;
                    c8 = this.a;
                    new bp(null, ((ax)c7).f / 10, ((ax)c8).g / 10, 0, 0, 20, j, new bs(0, bi.ax, 15, 0, 0, 0, 0));
                }
                c c9 = this.a;
                c c10 = c9;
                c10 = this.a;
                new ae(bi.ag, (byte)be.a.nextInt(bi.ag.g), ((ax)c9).f / 10, ((ax)c10).g / 10, this.p);
            }
        }
        if (this.a != 11) {
            this.b();
            return;
        }
        if (this.b != bi.a) return;
        bi.a(20, 10);
    }

    private void a(az az2) {
        c c2;
        if (az2 != null) {
            if (bi.b || bi.c()) {
                az2.a(this.q, -1, this.a, false);
            }
            if (this.a == -4 && bi.aU != null) {
                c c3 = this.a;
                c2 = c3;
                c2 = this.a;
                new ba(bi.aU, ((ax)c3).f / 10, ((ax)c2).g / 10 - 10, 2, false, 1);
            }
        }
        if (az2 == null && this.a == -4 && bi.aT != null) {
            c c4 = this.a;
            c2 = c4;
            c2 = this.a;
            new ae(bi.aT, (byte)be.a.nextInt(bi.aT.g), ((ax)c4).f / 10, ((ax)c2).g / 10, be.ac);
        }
        this.b();
    }

    private void a(byte by, int n2, int n3) {
        if (bi.a % 2L == 0L) {
            this.b = az.a(n2, n3, null, -1, -1);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final void a() {
        block75: {
            bq bq2;
            block89: {
                block90: {
                    block85: {
                        bq bq3;
                        block86: {
                            block87: {
                                block88: {
                                    block78: {
                                        bq bq4;
                                        block84: {
                                            block81: {
                                                block82: {
                                                    block83: {
                                                        block79: {
                                                            block80: {
                                                                block74: {
                                                                    int n2;
                                                                    int n3;
                                                                    bq bq5;
                                                                    block76: {
                                                                        block77: {
                                                                            if (!bq.a(this.a)) break block74;
                                                                            bq5 = this;
                                                                            bq5.a.a();
                                                                            c c2 = bq5.a;
                                                                            n3 = ((ax)c2).f / 10;
                                                                            c c3 = bq5.a;
                                                                            n2 = ((ax)c3).g / 10;
                                                                            bq5.b = bq5.a.j ? 1 : 0;
                                                                            bq5.c = (byte)bq5.a.k;
                                                                            if (!bq5.i) {
                                                                                if (bq5.c && bq5.a != null && bq5.a.l <= 5 && bq5.a.k <= 0) {
                                                                                    bq5.c = false;
                                                                                    bq5.a(bq5.a.a(), bq5.a);
                                                                                }
                                                                                if (bq5.a != null) {
                                                                                    az az3 = bq5.a;
                                                                                    az3 = bq5.a;
                                                                                    if (ax.a(((ax)az2).f / 10, ((ax)az3).g / 10, n3, n2) >= m && (bq5.a.j != bq5.a.j || bq5.a.k != bq5.a.k)) {
                                                                                        bq5.i = true;
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (!bq5.i) break block75;
                                                                            bq5.a((byte)-1, n3, n2);
                                                                            if (bq5.j || bq5.b == null || bq5.a != 0 && bq5.a != 12 && bq5.a != 1) break block76;
                                                                            if (bq5.b) break block77;
                                                                            az az5 = bq5.b;
                                                                            az5 = bq5.b;
                                                                            if (ax.a(((ax)az4).f / 10, ((ax)az5).g / 10, n3, n2) >= m) break block76;
                                                                            bq5.a(bq5.b.a(), bq5.b);
                                                                            break block75;
                                                                        }
                                                                        az az7 = bq5.b;
                                                                        az7 = bq5.b;
                                                                        if (ax.a(((ax)az6).f / 10, ((ax)az7).g / 10, n3, n2) > m) {
                                                                            bq5.j = true;
                                                                        }
                                                                    }
                                                                    if (bq5.j && bq5.b != null) {
                                                                        az az9 = bq5.b;
                                                                        az9 = bq5.b;
                                                                        if (ax.a(((ax)az8).f / 10, ((ax)az9).g / 10, n3, n2) < m) {
                                                                            bq5.a(bq5.b.j ? 1 : 0, (byte)bq5.b.k, false);
                                                                        }
                                                                    }
                                                                    bq5.d();
                                                                    if (bq5.n != -1) {
                                                                        --bq5.n;
                                                                        if (bq5.n <= 0) {
                                                                            bq5.a(bq5.b, bq5.c, false);
                                                                        }
                                                                    }
                                                                    break block75;
                                                                }
                                                                if (!bq.b(this.a)) break block78;
                                                                bq4 = this;
                                                                if (bq4.a != null) {
                                                                    bq4.a.b();
                                                                }
                                                                if (bq4.i) break block79;
                                                                if (!bq4.c || bq4.a == null || bq4.a.l > 5 || bq4.a.k > 0) break block80;
                                                                bq4.c = false;
                                                                bq4.b = bq4.a;
                                                                bq4.a(bq4.b, bq4.c, false);
                                                                break block75;
                                                            }
                                                            if (bq4.a != null && (bq4.a.j != bq4.b || bq4.a.k != bq4.c)) {
                                                                bq4.i = true;
                                                            }
                                                        }
                                                        if (!bq4.i) break block81;
                                                        az[] azArray = az.a(bq4.b, bq4.c, 2, null);
                                                        if (azArray != null) {
                                                            bq4.b = azArray[0];
                                                        }
                                                        if (bq4.b == null) break block82;
                                                        if (bq4.a != -1) break block83;
                                                        az az11 = bq4.b;
                                                        az11 = bq4.b;
                                                        if (ax.a(((ax)az10).f / 10, ((ax)az11).g / 10, bq4.b * 30 + 15, bq4.c * 30 + 15) >= m) break block83;
                                                        bq4.a(bq4.b, bq4.c, false);
                                                        break block75;
                                                    }
                                                    if (bq4.b.j != bq4.b || bq4.b.k != bq4.c) break block82;
                                                    bq4.a(bq4.b, bq4.c, false);
                                                    break block75;
                                                }
                                                if (bq4.a == 11 && bq4.b && az.a(bq4.b, bq4.c, 2, null) == null) {
                                                    if (bq4.a.b >= 10) {
                                                        bq4.g = false;
                                                        bq4.a.a = false;
                                                        bq4.a.a(b, false, false, (byte)0);
                                                    }
                                                    bq4.b = false;
                                                    bq4.j = true;
                                                }
                                            }
                                            if (bq4.a != 11) break block75;
                                            if (bi.a == null) break block84;
                                            bq4.g = false;
                                            int n4 = bq4.b * 30 + 15;
                                            int n5 = bq4.c * 30 + 15;
                                            az az13 = bi.a;
                                            az13 = bi.a;
                                            if (ax.a(((ax)az12).f / 10, ((ax)az13).g / 10, n4, n5) < e) {
                                                if (bq4.a.b == 0) {
                                                    bq4.a.a((byte)4, (byte)1);
                                                }
                                                break block75;
                                            } else if (bq4.a.b != 0) {
                                                bq4.a.a((byte)0, (byte)1);
                                            }
                                            break block75;
                                        }
                                        if (bq4.a.b != 0) {
                                            bq4.a.a((byte)0, (byte)1);
                                        }
                                        break block75;
                                    }
                                    if (!bq.c(this.a)) break block85;
                                    bq3 = this;
                                    bq3.a.a();
                                    c c4 = bq3.a;
                                    int n6 = ((ax)c4).f / 10;
                                    c c5 = bq3.a;
                                    int n7 = ((ax)c5).g / 10;
                                    bq3.b = bq3.a.j ? 1 : 0;
                                    bq3.c = (byte)bq3.a.k;
                                    bq3.g = bq3.a.b;
                                    if (bq3.a == -5 && (bq3.b != bq3.m || bq3.c != bq3.n)) {
                                        bq3.a.d = bq3.m;
                                    }
                                    if (bq3.a == -5 && bi.aw != null) {
                                        void var4_22;
                                        boolean bl2 = false;
                                        while (var4_22 < bq3.d) {
                                            void v0 = var4_22++;
                                            bq3.j[v0] = bq3.j[v0] + 1;
                                        }
                                        if (bq3.d < 30) {
                                            bq3.j[bq3.d] = 1;
                                            k k2 = bi.aw;
                                            int n8 = k2.c;
                                            bq3.h[bq3.d] = n6 - n8 / 2;
                                            bq3.i[bq3.d] = n7 - bq3.a.c - bi.aw.d / 2;
                                            bq3.d = (byte)(bq3.d + 1);
                                        }
                                    }
                                    if (!bq3.j) {
                                        if (bq3.a != null) {
                                            az az15 = bq3.a;
                                            az15 = bq3.a;
                                            if (ax.a(((ax)az14).f / 10, ((ax)az15).g / 10, n6, n7) >= m && (bq3.a.j != bq3.b || bq3.a.k != bq3.c)) {
                                                bq3.j = true;
                                            }
                                        } else {
                                            bq3.j = true;
                                        }
                                    }
                                    if (bq3.j && bq3.a != 7 && bq3.a != 8) {
                                        bq3.a((byte)-1, n6, n7);
                                        if (bq3.b != null) {
                                            az az17 = bq3.b;
                                            az17 = bq3.b;
                                            c c7 = bq3.a;
                                            c7 = bq3.a;
                                            if (ax.a(((ax)az16).f / 10, ((ax)az17).g / 10, ((ax)c6).f / 10, ((ax)c7).g / 10) < m) {
                                                if (bq3.a == 9 && bq3.b != bq3.a) {
                                                    bq3.c = bq3.b;
                                                }
                                                if (bq3.l) {
                                                    bq3.a(bq3.b);
                                                } else {
                                                    bq3.a(bq3.b.j ? 1 : 0, (byte)bq3.b.k, false);
                                                }
                                            }
                                        }
                                    }
                                    if (bq3.a != 5 && bq3.a != 6 && (bq3.j || bq3.a != -5) && bq3.b && (bq3.a.e != 0 || bq3.a.e)) {
                                        if (bq3.l) {
                                            bq3.a((az)null);
                                        } else {
                                            bq3.a(bq3.b, bq3.c, false);
                                        }
                                        bq3.a.e = 0;
                                        bq3.a.e = false;
                                    }
                                    if (bq3.a == 3 || bq3.a == 4) {
                                        bq3.d();
                                    }
                                    if (bq3.a != 5 && bq3.a != 6 || !bq3.b) break block86;
                                    if (bq3.a.e != 0 || bq3.a.e) {
                                        bq3.q += 30;
                                    }
                                    if (bq3.a.e != 0) {
                                        boolean bl3;
                                        if (bq3.a.e == 1) {
                                            bq3.a.f = (byte)(bq3.a.f + bq3.a.h / 3);
                                        }
                                        if (bq3.a.e == 2) {
                                            bq3.a.g += bq3.a.i / 3;
                                        }
                                        boolean bl4 = false;
                                        if (bq3.d != null && bq3.o < bq3.d.length) {
                                            bq3.b = false;
                                            bq3.a(bq3.d[bq3.o], bq3.a);
                                            bq3.o = (byte)(bq3.o + 1);
                                            bq3.k = true;
                                        } else {
                                            boolean bl5 = true;
                                        }
                                        if (!bq3.j) {
                                            bl3 = true;
                                        }
                                        if (bl3) {
                                            bq3.a(bq3.b, bq3.c, false);
                                        } else if (ax.b(bq3.b, bq3.c)) {
                                            be.a.a(be.m, 0);
                                        }
                                        bq3.a.e = 0;
                                    }
                                    if (!bq3.k) break block87;
                                    if (Math.abs(bq3.a.i ? 1 : 0) <= Math.abs(bq3.a.h ? 1 : 0)) break block88;
                                    if (bq3.a.f / 10 > bq3.a.j * 30 + 15) {
                                        bq3.a.f = (byte)(bq3.a.f - 5);
                                        break block87;
                                    } else if (bq3.a.f / 10 < bq3.a.j * 30 + 15) {
                                        bq3.a.f = (byte)(bq3.a.f + 5);
                                    }
                                    break block87;
                                }
                                if (bq3.a.g / 10 > bq3.a.k * 30 + 15) {
                                    bq3.a.g -= 5;
                                } else if (bq3.a.g / 10 < bq3.a.k * 30 + 15) {
                                    bq3.a.g += 5;
                                }
                            }
                            if (bq3.a.e) {
                                bq3.a.e = 35;
                                bq3.a.e = false;
                                if (!bq3.a.a.a) {
                                    void var4_38;
                                    boolean bl6 = false;
                                    if (bq3.a.i > true) {
                                        boolean bl7 = true;
                                    } else if (bq3.a.h < 0) {
                                        boolean bl8 = true;
                                    }
                                    bq3.a.a.a(c, true, (boolean)var4_38, (byte)0);
                                }
                            }
                        }
                        if (bq3.a == 9 && bq3.b) {
                            if (bq3.h && bq3.n > 0) {
                                --bq3.n;
                                if (bq3.n <= 0) {
                                    bq3.n = -1;
                                    bq3.b();
                                }
                            }
                            if (bq3.a.e != 0) {
                                if (bq3.a.e == 1) {
                                    bq3.a.f = (byte)(bq3.a.f + bq3.a.h / 3);
                                }
                                if (bq3.a.e == 2) {
                                    bq3.a.g += bq3.a.i / 3;
                                }
                                bq3.a.a(0, 0, 0);
                                bq3.a.e = 0;
                            }
                            if (bq3.a.e) {
                                bq3.a(bq3.b, bq3.c, false);
                                bq3.a.e = false;
                            }
                        }
                        break block75;
                    }
                    bq2 = this;
                    if (bq2.a != null) {
                        bq2.a.a();
                    }
                    if (bq2.a != -6 || bq2.a == null || !bq2.b) break block75;
                    if (bq2.j) break block89;
                    if (bq2.i) break block90;
                    if (bq2.a.e <= 10) {
                        bq2.i = true;
                        bq2.a.a = true;
                        if (bi.av != null) {
                            bq2.a = new bp(bq2.a, 0, 0, 0, 10, 3, -1, new bs(0, bi.av, 0, 0, 0, 0, 30));
                        }
                    }
                    break block75;
                }
                bq2.a.e += 10;
                bq2.a.a(0, 0, bq2.a.e);
                if (!bq2.a.b()) {
                    bq2.a.a = false;
                    if (bq2.a != null) {
                        bq2.a.a = true;
                    }
                    if (bi.aw != null) {
                        bq2.a = new bp(bq2.a, 0, 0, 0, -30, 2, -1, new bs(0, bi.aw, 5, 0, 0, 0, -10));
                    }
                    bq2.j = true;
                    bq2.a.a.b = 1;
                    bq2.a.a(bi.a.j ? 1 : 0, (byte)bi.a.k);
                    bq2.a.a(be.d + 30);
                    bq2.a.a(0, 0, -20);
                }
                break block75;
            }
            if (bq2.a.c <= 0) {
                if (bq2.a != null) {
                    bq2.a.a = true;
                    bq2.a = null;
                }
                bq2.a(bq2.a.j ? 1 : 0, (byte)bq2.a.k, false);
            }
        }
        if (!ax.a(this.b, this.c)) {
            this.b();
        }
    }

    private void d() {
        if ((this.a == 0 || this.a == 3 || this.a == 1 || this.a == 4) && this.b) {
            if (this.a.a.b > 1) {
                if (this.a.i) {
                    if (this.a.e) {
                        this.a.e = false;
                        this.a.a.a = (short)(this.a.a.a + 2);
                    }
                } else {
                    this.a.a.a = this.a.j > 0 ? (short)((byte)(4 / (this.a.j / 100 + 1))) : (short)-1;
                }
            }
            if (this.a.e != 0) {
                this.a.f = (byte)2;
                if (this.a.h) {
                    this.a.h = Math.abs(this.a.h ? 1 : 0) / this.a.h * 10;
                }
                if (this.a.i) {
                    this.a.i = Math.abs(this.a.i ? 1 : 0) / this.a.i * 10;
                }
                this.a.i = true;
                if (Math.abs(this.a.e) < 20) {
                    this.a.e = 30;
                }
                this.a.a.a = 1;
                this.j = true;
                this.a.e = 0;
            }
        }
        if (this.a == 12 && this.b && this.a.a.a && (this.a.e || this.a.e != 0)) {
            this.a.a.a = 1;
            this.a.a.a();
            if (bi.av != null) {
                c c2 = this.a;
                c c3 = c2;
                c3 = this.a;
                new bs(1, bi.av, 3, ((ax)c2).f / 10 - 2, ((ax)c3).g / 10 - this.a.c + 10, -3, 0);
                c c4 = this.a;
                c3 = c4;
                c3 = this.a;
                new bs(1, bi.av, 3, ((ax)c4).f / 10 + 2, ((ax)c3).g / 10 - this.a.c + 13, 5, 2);
            }
        }
    }

    public final void a(Graphics graphics) {
        int n2;
        int n3;
        if (this.a != null) {
            if (this.a == -5) {
                for (n3 = this.d - 1; n3 >= 0; --n3) {
                    if (bi.aw == null || this.j[n3] >= 5 || this.j[n3] <= 1) continue;
                    bi.aw.a = e[this.j[n3] - 2];
                    bi.aw.a(this.h[n3] - bi.j, this.i[n3] - bi.k);
                    bi.aw.a(graphics);
                }
            }
            this.a.a(graphics);
            if (this.a == 12) {
                c c2 = this.a;
                Object object = c2;
                object = this.a;
                bi.at.a(((ax)c2).f / 10 + 1 - bi.j - bi.at.c / 2, ((ax)object).g / 10 - 15 - bi.k - bi.at.d / 2 - this.a.c);
                if (bi.I != null) {
                    object = bi.I;
                    n2 = ((k)object).c;
                    c c3 = this.a;
                    object = c3;
                    object = this.a;
                    bi.I.a(((ax)c3).f / 10 + 1 - bi.j - n2 / 2, ((ax)object).g / 10 - 15 - bi.k - bi.I.d / 2 - this.a.c);
                    bi.I.a(graphics);
                }
                bi.at.a(graphics);
            }
        }
        if (this.a != null) {
            n3 = 0;
            n2 = 0;
            if (this.a == 11) {
                n3 = 10;
                n2 = 5;
            }
            this.a.a(graphics, this.b * 30 + 15 - bi.j + n3, this.c * 30 + 15 - bi.k + n2);
        }
    }

    public final void b() {
        if (this.a != null && this.a.b != null && this.a >= 0 && this.a < this.a.b.length && this.a.b[this.a] != -1) {
            byte by = this.a;
            this.a.b[by] = this.a.b[by] - 1;
        }
        if (this.f) {
            ag ag2;
            bq.b(this.b, this.c, true);
            if ((bi.b || bi.c()) && this.d && (ag2 = ag.a(this.b, this.c)) != null && ag2.c == 1) {
                int n2 = 0;
                if (this.a == 11) {
                    n2 = 60;
                }
                if (this.a == 10) {
                    n2 = 30;
                }
                int n3 = n2 * 25 / 3;
                ag2.f = this.a;
                ag2.a = true;
                ag2.a = n2 * 25 + (n3 != 0 ? be.a.nextInt(n3) : 0);
            }
        }
        this.a = true;
    }

    public static String a(int n2) {
        if (n2 == 0) {
            return "^10~";
        }
        if (n2 == 11) {
            return "^11~";
        }
        if (n2 == 2) {
            return "^12~";
        }
        if (n2 == 5) {
            return "^13~";
        }
        if (n2 == 10) {
            return "^14~";
        }
        if (n2 == 9) {
            return "^15~";
        }
        if (n2 == 3) {
            return "^21~";
        }
        if (n2 == 12) {
            return "^32~";
        }
        if (n2 == 7) {
            return "^34~";
        }
        if (n2 == 1) {
            return "^36~";
        }
        if (n2 == 6) {
            return "^37~";
        }
        if (n2 == 4) {
            return "^38~";
        }
        if (n2 == 8) {
            return "^30~";
        }
        if (n2 == 13) {
            return "^35~";
        }
        return "^9~";
    }

    public static String b(int n2) {
        if (n2 == 2) {
            return "^28~";
        }
        if (n2 == 1) {
            return "^29~";
        }
        if (n2 == 0) {
            return "^22~";
        }
        if (n2 == 4) {
            return "^23~";
        }
        if (n2 == 3) {
            return "^31~";
        }
        return "";
    }

    public static void c() {
        a = new int[14];
        c = new int[14];
        b = new int[5];
        d = new int[5];
        bq.a[0] = 1;
        bq.a[11] = 5;
        bq.a[2] = 5;
        bq.a[5] = 5;
        bq.a[10] = 5;
        bq.a[9] = 5;
        bq.a[3] = 5;
        bq.a[12] = 5;
        bq.a[7] = 5;
        bq.a[13] = 5;
        bq.a[1] = 5;
        bq.a[6] = 5;
        bq.a[4] = 5;
        bq.a[8] = 5;
        bq.c[0] = 1;
        bq.c[11] = 40;
        bq.c[2] = 25;
        bq.c[5] = 35;
        bq.c[10] = 25;
        bq.c[9] = 50;
        bq.c[3] = 20;
        bq.c[12] = 10;
        bq.c[7] = 40;
        bq.c[13] = 30;
        bq.c[1] = 15;
        bq.c[6] = 50;
        bq.c[4] = 30;
        bq.c[8] = 60;
        bq.b[2] = 1;
        bq.b[1] = 1;
        bq.b[0] = 1;
        bq.b[4] = 1;
        bq.b[3] = 1;
        bq.d[2] = 40;
        bq.d[1] = 30;
        bq.d[0] = 15;
        bq.d[4] = 15;
        bq.d[3] = 25;
        f = new int[14];
        g = new int[5];
        bq.f[0] = 200;
        bq.f[11] = 3;
        bq.f[2] = 20;
        bq.f[5] = 15;
        bq.f[10] = 3;
        bq.f[9] = 2;
        bq.f[3] = 20;
        bq.f[12] = 0;
        bq.f[7] = 10;
        bq.f[13] = 2;
        bq.f[1] = 0;
        bq.f[6] = 0;
        bq.f[4] = 0;
        bq.f[8] = 0;
        bq.g[2] = 0;
        bq.g[1] = 1;
        bq.g[0] = 5;
        bq.g[4] = 0;
        bq.g[3] = 0;
    }

    static {
        e = new int[]{1, 4, 3, 6, 5, 8, 7, 2, 9, 12, 0, 13, 11, 10};
        a = 150;
        e = (byte)50;
        f = (byte)5;
        b = 200;
        c = 75;
        g = (byte)5;
        h = (byte)3;
        d = 150;
        e = 37;
        a = new byte[]{10, 13};
        b = new byte[]{12, 11, 10, 9, 8, 7, 6, 5, 4, 6, 6, 6, 5, 4};
        f = 100;
        g = 300;
        i = 1;
        c = new byte[]{8, 8, 9, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 0, 0, 1, 1, 2, 7};
        h = 50;
        i = 50;
        j = (byte)5;
        j = 250;
        k = 1000;
        k = 0;
        l = (byte)100;
        l = 100;
        m = 20;
        e = new byte[]{0, 9, 10};
    }
}

