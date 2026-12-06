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
public final class az
extends ax {
    public byte a;
    private boolean r;
    private int q;
    private int r;
    private int s;
    private int t;
    public static byte[][] a;
    public byte b;
    public byte c;
    public String a;
    public String b;
    public int a;
    public int b;
    public byte d;
    private static int u;
    private static int v;
    private static int w;
    private static int x;
    private static int y;
    public static byte[] a;
    public static byte[][] b;
    public static byte[][] c;
    public static byte[][] d;
    public static byte[][] e;
    private byte m;
    private byte n;
    private byte o;
    private static byte[] b;
    private static byte[] c;
    private static byte[] d;
    private byte p;
    private static byte q;
    public boolean a;
    public boolean b;
    public static int c;
    public int d;
    public boolean c;
    private int z;
    private byte r = (byte)5;
    private int A;
    private int B;
    private boolean s;
    private boolean t;
    public boolean d;
    private int C;
    private boolean u;
    public boolean e;
    private int D;
    public boolean f;
    private int E;
    public byte e;
    private byte s;
    private byte t;
    private long b;
    public byte f;
    public i a;
    private i b;
    private i c;
    private i d;
    private i e;
    public at a;
    private at b;
    private boolean v;
    private byte u;
    private byte v;
    public byte g;
    private int F;
    private int G;
    private int H;
    private byte w;
    private int I;
    private byte x;
    public boolean g;
    private int J;
    private int K;
    private boolean w;
    private byte y;
    public int e;
    public int k;
    public int l;
    private boolean x;
    public boolean h;
    public boolean i;
    private byte z;
    public boolean j;
    private int L;
    private byte A;
    private byte B;
    public boolean k;
    private byte C;
    private long c;
    public boolean l;
    public b a;
    private boolean y;
    public boolean m;
    public int[] a;
    public int[] b;
    private long[] a;
    public int[] c;
    public int m = 0;
    public int n;
    public int[] d;
    private static int[] e;
    private byte D;
    public boolean n = -1;
    public boolean o;
    public long a;
    private long d = 0;
    private long e;
    public boolean p;
    public int o;
    public int p;
    private boolean z;
    private int M;
    public byte l;
    private int N;
    private int O;
    private boolean A;
    private boolean B;
    private long f;
    private byte[] e = new byte[]{0, 0, 0, 0, 0, 0};
    private byte[] f = new byte[]{0, 0, 0, 0, 0, 0};
    private byte[] g = new byte[]{2, 2, 2, -1, -1, -1};
    private int P;
    private int Q;
    private int R;
    private boolean C;
    private boolean D = 0;
    private boolean E;
    private boolean F;
    private ba a;
    private ba b;
    private bp a = true;
    public boolean q = false;

    public az(byte by, byte by2) {
        super((byte)-1, (byte)-1, 0, 0);
        this.d = by;
        this.c = by2;
        this.a = "";
        this.b = "";
        if (a == null) {
            a = new byte[bi.c][bi.d];
        }
        switch (this.d) {
            case 0: {
                this.a = new i(bi.g);
                this.b = new i(bi.L);
                break;
            }
            case 1: 
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                this.a = new i(bi.aM);
                this.b = new i(bi.aK);
                break;
            }
            case 2: {
                this.a = new i(bi.bh);
                break;
            }
            case 3: {
                this.a = new i(bi.aV);
                break;
            }
            case 4: {
                this.a = new i(bi.aX);
                break;
            }
            case 9: {
                this.a = new i(bi.bf);
            }
        }
        this.y = true;
        this.m = false;
        this.e = (byte)-1;
        this.o = true;
        this.a = 0L;
        this.d = 0L;
        az az2 = this;
        for (by2 = 1; by2 < 127; by2 = (byte)(by2 + 1)) {
            az az3 = az.a(by2);
            if (az3 != null) continue;
            bi.a.addElement(az2);
            az2.b = by2;
            break;
        }
        this.c = new i(bi.N);
        this.d = new i(bi.O);
        this.e = new i(bi.P);
        if (this.j()) {
            this.a = new int[14];
            this.b = new int[14];
            this.a = new long[14];
            this.c = new int[11];
            this.d = new int[5];
        }
        this.p = this.o = this.d();
    }

    private boolean j() {
        return this.d == 0 || this.k();
    }

    private boolean k() {
        return this.d == 1 || this.d == 7 || this.d == 5 || this.d == 6 || this.d == 8;
    }

    public final void a(int[] nArray, int[] nArray2, int[] nArray3) {
        int n2;
        for (n2 = 0; n2 < 14; ++n2) {
            this.a[n2] = nArray[n2];
        }
        for (n2 = 0; n2 < 11; ++n2) {
            this.c[n2] = nArray2[n2];
        }
        for (n2 = 0; n2 < 5; ++n2) {
            this.d[n2] = nArray3[n2];
        }
        this.o = this.d();
    }

    public final void b(byte by, byte by2) {
        if (az.a(by, by2) && b.a((int)by, (int)by2)) {
            this.e = (byte)2;
            this.s = by;
            this.t = by2;
            this.o = 1;
            this.A = (byte)-1;
            this.g = 0;
            this.n = 0;
            this.G = u;
            this.m = 0;
            this.M = 25;
            this.b.b = (byte)8;
            this.r = true;
            this.b = bi.a;
        }
    }

    public final void a(byte by, byte by2, boolean bl2) {
        if (by >= 0 && by2 >= 0) {
            this.e = 1;
            this.o = 1;
            this.A = (byte)-1;
            this.v = false;
            this.h = true;
            if (bl2) {
                this.a((byte)-1);
                if (this.d && this.C != -2) {
                    this.b((byte)-1, false);
                }
                if (this.e) {
                    this.d((byte)-1, false);
                }
                if (this.c) {
                    this.a(0, 0, 0, false, false, false);
                }
                if (this.f) {
                    this.c((byte)-1, false);
                }
                boolean bl3 = false;
                byte by3 = 0;
                az az2 = this;
                az2.a(by3, bl3, true);
            }
            this.g = 0;
            this.a(by, by2);
            this.d();
            if (bl2) {
                this.p = this.o;
                az by4 = this;
                this.N = ((ax)by4).f / 10;
                az az2 = this;
                this.O = ((ax)az2).g / 10;
                this.A = false;
                this.a(false);
            }
            if (this.d == 0) {
                this.n = 0;
                this.G = u;
                this.m = 0;
                this.M = 25;
                this.b.b = 0;
                by2 = (byte)320;
                az az3 = this;
                this.x = true;
                az3.e = 3200;
                az3.l = 320;
                if (!bi.c()) {
                    this.d = bi.a;
                }
            } else if (this.k()) {
                az[] azArray;
                this.n = 0;
                this.G = u;
                this.m = 0;
                this.M = 25;
                this.b.b = 0;
                az az4 = this;
                byte by3 = this.k;
                by2 = (byte)(this.j ? 1 : 0);
                az az5 = this;
                if ((bi.b || bi.c()) && bi.a != null && (azArray = az.a((byte)(az5.j ? 1 : 0), (byte)az5.k, 0, null)) != null && azArray.length != 0) {
                    byte by4 = (byte)be.a.nextInt(4);
                    for (int i2 = 0; i2 < azArray.length; ++i2) {
                        az az3 = azArray[i2];
                        if (az3 == az4) continue;
                        azArray[i2].a(by2, by3, by4, (byte)6, true, false, true, (byte)0, az5.b, (byte)3, (byte)1);
                        if (azArray[i2].f != 3) {
                            azArray[i2].a(by2, by3, b.c(by4), (byte)6, true, false, true, (byte)0, az4.b, (byte)3, (byte)1);
                        }
                        if (azArray[i2].f == 3) {
                            azArray[i2].J = 30;
                            continue;
                        }
                        azArray[i2].a(30, (int)az5.b, -1, false);
                    }
                }
            } else if (this.d == 2) {
                this.n = (byte)2;
                this.G = v;
                this.m = 0;
                this.M = 50;
                this.e = 0;
                this.o = false;
                this.b((byte)-2, false);
            } else if (this.d == 3) {
                this.n = (byte)2;
                this.G = w;
                this.m = 1;
                this.M = 15;
                this.e = 0;
                this.o = false;
            } else if (this.d == 4) {
                this.o = (byte)2;
                this.n = (byte)2;
                this.G = 0;
                this.m = 0;
                this.M = 25;
                this.e = 0;
                this.o = false;
            } else if (this.d == 9) {
                this.o = 0;
                this.n = 0;
                this.G = w;
                this.m = (byte)2;
                this.M = 15;
                this.e = 0;
                this.o = false;
            }
            if (this.a != null && bl2) {
                this.m = true;
                this.a.a();
            }
        }
    }

    public static void a(byte[] byArray) {
        for (int i2 = 0; i2 < byArray.length / 3; ++i2) {
            az az2 = new az(0, byArray[i2 * 3 + 2]);
            az2.a(byArray[i2 * 3], byArray[i2 * 3 + 1], true);
            az2.b = az2.b;
        }
    }

    public static byte[] a(int n2) {
        byte[] byArray = new byte[n2 * 3];
        byte by = -1;
        for (int i2 = 0; i2 < n2; ++i2) {
            az az2;
            byte[] byArray2;
            if (be.a()) {
                if (be.h == 0) {
                    by = (byte)(i2 % 2);
                }
                if (be.h == 1) {
                    by = bi.a.c((byte)(i2 + 1)) ? (i2 == 0 ? be.g : bi.a.a.a((byte)(i2 + 1))) : (byte)(i2 % 2);
                }
                if (be.h == 2) {
                    by = bi.a.c((byte)(i2 + 1)) ? (byte)0 : 1;
                }
            } else {
                by = (byte)(by + 1);
            }
            if ((byArray2 = az.a(az2 = new az(0, by))) != null) {
                byArray[i2 * 3] = byArray2[0];
                byArray[i2 * 3 + 1] = byArray2[1];
            } else {
                byArray[i2 * 3] = -1;
                byArray[i2 * 3 + 1] = -1;
            }
            byArray[i2 * 3 + 2] = az2.c;
            az2.b = az2.b;
        }
        return byArray;
    }

    public static byte[] a(az az2) {
        block14: {
            boolean bl2 = true;
            boolean bl3 = be.a();
            az az3 = az2;
            if (az3 == null) break block14;
            boolean bl4 = false;
            int n2 = 0;
            for (int i2 = 0; i2 < 2 || bl4; ++i2) {
                if (bl4) {
                    i2 = 3;
                }
                int n3 = 0;
                int n4 = 0;
                for (int i3 = 0; i3 < bi.k.size(); ++i3) {
                    boolean bl5;
                    o o2;
                    block16: {
                        block13: {
                            block15: {
                                byte by;
                                o2 = (o)bi.k.elementAt(i3);
                                if (!bl3 ? o2.c == -1 && az3.c != -1 : o2.c != az3.c || bi.c() && az3 == bi.a && !o2.b) continue;
                                ++n4;
                                if (az.a(o2.a, o2.b, 0, null) == null) {
                                    if (i2 != 1 || ++n3 != n2) continue;
                                    az3.a(o2.a, o2.b, true);
                                    return new byte[]{o2.a, o2.b};
                                }
                                if (!bl4) continue;
                                byte by2 = o2.b;
                                byte by3 = o2.a;
                                if (!bi.b && !bi.c() || bi.a == null) break block13;
                                az[] azArray = az.a(by3, by2, 0, null);
                                if (azArray == null) break block15;
                                int n5 = 0;
                                for (by = 0; by < 4; by = (byte)(by + 1)) {
                                    if (!b.a((int)b.a(by, by3), (int)b.b(by, by2))) continue;
                                    n5 = (byte)(n5 + 1);
                                }
                                if (n5 != 0) {
                                    block3: for (int n6 = 0; n6 < azArray.length; n6 = (int)((byte)(n6 + 1))) {
                                        if (azArray[n6].e != 1) {
                                            by = (byte)be.a.nextInt(n5);
                                            byte by4 = 0;
                                            for (byte by5 = 0; by5 < 4; by5 = (byte)(by5 + 1)) {
                                                if (!b.a((int)b.a(by5, by3), (int)b.b(by5, by2))) continue;
                                                if (by4 == by) {
                                                    azArray[n6].a(by3, by2, by5, (byte)5, false, false, false, (byte)0, (byte)-1, (byte)0, (byte)0);
                                                    continue block3;
                                                }
                                                by4 = (byte)(by4 + 1);
                                            }
                                            continue;
                                        }
                                        break block13;
                                    }
                                }
                                break block13;
                            }
                            bl5 = true;
                            break block16;
                        }
                        bl5 = false;
                    }
                    if (bl5) {
                        az3.a(o2.a, o2.b, true);
                        return new byte[]{o2.a, o2.b};
                    }
                    az3.a = bi.a + 50L;
                }
                if (i2 == 0) {
                    if (n3 == 0) {
                        if (n4 == 0) continue;
                        i2 = 3;
                        bl4 = true;
                        n2 = 0;
                        continue;
                    }
                    n2 = 1 + be.a.nextInt(n3);
                    continue;
                }
                if (i2 == 3) break;
            }
        }
        return null;
    }

    private void e() {
        Object var1_1 = null;
        if (bi._a1()) {
            return;
        }
        if (a != null) {
            for (int n2 = 0; n2 < a.length; n2 = (int)((byte)(n2 + 1))) {
                for (int n3 = 0; n3 < a[0].length; n3 = (int)((byte)(n3 + 1))) {
                    if (a[n2][n3] != this.b) continue;
                    az.a[n2][n3] = 0;
                }
            }
        }
    }

    private void f() {
        Object var1_1 = null;
        if (bi._a0()) {
            return;
        }
        if (a != null) {
            if (this.j == -1 && this.k == -1) {
                this.e();
                return;
            }
            byte by = b.a(this.g, (byte)(this.j ? 1 : 0));
            byte by2 = b.b(this.g, (byte)this.k);
            this.e();
            if (az.a(by, by2) && a[by][by2] == 0) {
                az.a[by][by2] = this.b;
            }
        }
    }

    public final void a(int n2, int n3, int n4, boolean bl2) {
        if (!bi.c() && this.d == 0 && bi.a - this.d <= this.e) {
            return;
        }
        if ((this.d || this.f) && n2 > 1) {
            n2 /= 2;
        }
        if (n2 <= 0) {
            return;
        }
        this.a(this.p - n2, n3, n4, true, false);
        this.F = bl2;
        if (this.a != null) {
            this.a.b();
        }
    }

    public final void a(int n2, int n3, int n4, boolean bl2, boolean bl3) {
        Object var6_6 = null;
        if (bi._a0()) {
            return;
        }
        this.P = n2;
        this.Q = n3;
        this.R = n4;
        this.D = bl2;
        this.E = bl3;
        this.F = false;
        this.C = true;
    }

    public final void a(byte object, byte object2, boolean bl2, boolean n2) {
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        Object object3;
        int n8;
        if (!this.h()) {
            return;
        }
        this.p = 0;
        this.P = 0;
        this.C = false;
        this.a(true);
        if ((bi.c() || bi.b) && bi.b) {
            az az2 = this;
            az n82 = az2;
            n82 = this;
            bi.a.a(this.b, ((ax)az2).f / 10, ((ax)n82).g / 10, (byte)object, (byte)object2, bl2, n8 != 0);
            if (this.a == null && object != -1 && object != this.b && bi.a.c((byte)object)) {
                object = -1;
                object2 = false;
                object3 = this;
                int[] bl3 = new int[2];
                n7 = -1;
                n6 = -1;
                n5 = 0;
                int az5 = 0;
                for (n4 = 0; n4 < 2; ++n4) {
                    for (n3 = 0; n3 < ((az)object3).a.length; ++n3) {
                        if (((az)object3).a[n3] <= 0 || n3 == 0 || n4 != 1 || az5 != ++n5) continue;
                        n7 = n3;
                        n6 = ((az)object3).a[n3];
                        break;
                    }
                    if (n4 != 0) continue;
                    if (n5 == 0) break;
                    az5 = 1;
                    n5 = 0;
                }
                n4 = -1;
                if (n7 != -1 && n6 != -1) {
                    n4 = n6 / 2;
                    if (n4 * bq.c[n7] / bq.a[n7] > 100) {
                        n4 = 100 * bq.a[n7] / bq.c[n7];
                    }
                    if (n4 > n6) {
                        n4 = n6;
                    }
                    ((az)object3).a((byte)n7, ((az)object3).a[n7] - n4, false);
                }
                bl3[0] = n7;
                bl3[1] = n4;
                object3 = bl3;
                if (bl3 != null) {
                    object = object3[0];
                    object2 = object3[1];
                }
                if (object != -1 && object2 > 0) {
                    object3 = new br(16, (byte)(this.j ? 1 : 0), (byte)this.k, false);
                    new br(16, (byte)(this.j ? 1 : 0), (byte)this.k, false).c = object;
                    ((br)object3).d = object2;
                    bi.a.c((byte)16, (byte)(this.j ? 1 : 0), (byte)this.k);
                    be.a(object, -object2);
                }
            }
        }
        this.o = true;
        if (bi.a == this) {
            bi.a.d();
        }
        if (bi.a == this) {
            bi.a(null, bi.c());
        }
        this.a.a();
        this.p = 0;
        this.e = (byte)-1;
        n7 = n8;
        boolean bl3 = bl2;
        object3 = this;
        if (((az)object3).p != -1) {
            n6 = 0;
            n5 = 1;
            if (((az)object3).d == 0) {
                if (((az)object3).p == 0) {
                    az az3 = object3;
                    az object4 = az3;
                    object4 = object3;
                    new ba(bi.h, ((ax)az3).f / 10, ((ax)object4).g / 10, 2, false, 2);
                }
                if (((az)object3).p == 0 && !be.l) {
                    c c2;
                    Object az8;
                    object2 = 0;
                    if (be.m && bi.al != null) {
                        int n9 = object2 = be.a.nextInt() % 2 == 0 ? 1 : 0;
                    }
                    if (object2 != 0) {
                        az az4 = object3;
                        az8 = az4;
                        az8 = object3;
                        c2 = new c(bi.al, (byte)(2 + be.a.nextInt(3)), -1, -1, ((ax)az4).f / 10 - 8, ((ax)az8).g / 10 + 4, 500, 50, 15, true, true, false);
                    } else {
                        az az5 = object3;
                        az8 = az5;
                        az8 = object3;
                        c2 = new c(bi.i, (byte)(2 + be.a.nextInt(3)), -1, -1, ((ax)az5).f / 10 - 8, ((ax)az8).g / 10 + 4, 500, 50, 15, true, true, false);
                    }
                    c2.b = be.ac;
                    c2.a(-50, 0, 0);
                    bi.a.a(c2, true);
                    if (be.m && bi.al != null) {
                        Object object4 = object2 = be.a.nextInt() % 2 == 0 ? 1 : 0;
                    }
                    if (object2 != 0) {
                        Object object5 = object3;
                        az8 = object5;
                        az8 = object3;
                        new c(bi.al, (byte)(2 + be.a.nextInt(3)), -1, -1, ((ax)object5).f / 10 - 8, ((ax)az8).g / 10 + 4, 500, 50, 15, true, true, false);
                    } else {
                        Object object6 = object3;
                        az8 = object6;
                        az8 = object3;
                        new c(bi.i, (byte)(2 + be.a.nextInt(3)), -1, -1, ((ax)object6).f / 10 - 8, ((ax)az8).g / 10 + 4, 500, 50, 15, true, true, false);
                    }
                    Object object7 = object3;
                    az8 = object7;
                    az8 = object3;
                    c2 = new c(bi.i, (byte)(2 + be.a.nextInt(3)), -1, -1, ((ax)object7).f / 10 + 7, ((ax)az8).g / 10 + 4, 500, 50, 15, true, true, false);
                    new c(bi.i, (byte)(2 + be.a.nextInt(3)), -1, -1, ((ax)object7).f / 10 + 7, ((ax)az8).g / 10 + 4, 500, 50, 15, true, true, false).b = be.ac;
                    c2.a(50, 0, 0);
                    bi.a.a(c2, true);
                }
                if (((az)object3).p == 0) {
                    az az10 = object3;
                    object2 = ((ax)az10).f / 10;
                    az10 = object3;
                    int n9 = ((ax)az10).g / 10;
                    if (n7 != 0 && bl3 && bi.K != null && bi.g != null) {
                        for (n8 = 0; n8 < bi.g.size(); ++n8) {
                            ae ae2 = (ae)bi.g.elementAt(n8);
                            if (ae2.a < bi.K.c + object2 && ae2.d + ae2.a > object2 && bi.K.d + n9 > ae2.b && n9 < ae2.e + ae2.b) continue;
                            n7 = 0;
                            break;
                        }
                    }
                    if (n7 != 0 && bl3 && bi.K != null) {
                        new ae(bi.K, 0, (int)object2, n9, be.ae);
                        n5 = 0;
                    } else if (bi.J != null) {
                        c c3 = new c(bi.J, (byte)be.a.nextInt(bi.J.g), -1, -1, (int)object2, n9, 1000, 50, 15, true, true, true);
                        new c(bi.J, (byte)be.a.nextInt(bi.J.g), -1, -1, (int)object2, n9, 1000, 50, 15, true, true, true).b = be.ae;
                        bi.a.a(c3, true);
                    }
                }
                if (((az)object3).p == 0) {
                    n6 = 1;
                }
            }
            if (((az)object3).k()) {
                if (((az)object3).p == 0) {
                    az az6 = object3;
                    az object9 = az6;
                    object9 = object3;
                    new ba(bi.aO, ((ax)az6).f / 10, ((ax)object9).g / 10, 2, false, 2);
                }
                if (((az)object3).p == 0 && bi.aP != null) {
                    az az7 = object3;
                    Object az13 = az7;
                    az13 = object3;
                    c c4 = new c(bi.aP, (byte)be.a.nextInt(bi.aP.g), -1, -1, ((ax)az7).f / 10 - 8, ((ax)az13).g / 10 + 4, 500, 50, 15, true, true, false);
                    new c(bi.aP, (byte)be.a.nextInt(bi.aP.g), -1, -1, ((ax)az7).f / 10 - 8, ((ax)az13).g / 10 + 4, 500, 50, 15, true, true, false).b = be.ac;
                    c4.a(-50, 0, 0);
                    bi.a.a(c4, true);
                    Object object8 = object3;
                    az13 = object8;
                    az13 = object3;
                    c4 = new c(bi.aP, (byte)be.a.nextInt(bi.aP.g), -1, -1, ((ax)object8).f / 10 + 7, ((ax)az13).g / 10 + 4, 500, 50, 15, true, true, false);
                    new c(bi.aP, (byte)be.a.nextInt(bi.aP.g), -1, -1, ((ax)object8).f / 10 + 7, ((ax)az13).g / 10 + 4, 500, 50, 15, true, true, false).b = be.ac;
                    c4.a(50, 0, 0);
                    bi.a.a(c4, true);
                }
                if (((az)object3).p == 0 && bi.aN != null) {
                    az az8 = object3;
                    az az15 = az8;
                    az15 = object3;
                    c c5 = new c(bi.aN, (byte)be.a.nextInt(bi.aN.g), -1, -1, ((ax)az8).f / 10, ((ax)az15).g / 10, 1000, 50, 15, true, true, true);
                    new c(bi.aN, (byte)be.a.nextInt(bi.aN.g), -1, -1, ((ax)az8).f / 10, ((ax)az15).g / 10, 1000, 50, 15, true, true, true).b = be.ae;
                    bi.a.a(c5, true);
                }
            }
            if (((az)object3).d == 3) {
                az az9 = object3;
                az n10 = az9;
                n10 = object3;
                c c6 = new c(bi.aW, (byte)be.a.nextInt(bi.aW.g), -1, -1, ((ax)az9).f / 10, ((ax)n10).g / 10, 5000, 60, 20, true, true, false);
                new c(bi.aW, (byte)be.a.nextInt(bi.aW.g), -1, -1, ((ax)az9).f / 10, ((ax)n10).g / 10, 5000, 60, 20, true, true, false).f = true;
                c6.h = true;
                c6.f = (byte)2;
                c6.g = c.d;
                c6.b = be.ac;
                c6.a(20);
                int object12 = be.a.nextInt(5) - be.a.nextInt(5);
                n4 = be.a.nextInt(5) - be.a.nextInt(5);
                n3 = 4 + be.a.nextInt(3);
                c6.a(object12 * 50, n4 * 50, n3 * 20);
                bi.a.a(c6, true);
                if (!be.m && bi.aR != null) {
                    Object object9 = object3;
                    Object az17 = object9;
                    az17 = object3;
                    new ae((i)new i((k)bi.aR), (int)(((ax)object9).f / 10), (int)(((ax)az17).g / 10 + 10), (int)be.ad, (boolean)false).a.a(new byte[]{0, 0, 1, 2, 3, 4, 5}, false, false, (byte)1);
                }
                n6 = 1;
            }
            if (((az)object3).d == 4) {
                k k2;
                if (bi.ar != null) {
                    az az10 = object3;
                    az az19 = az10;
                    az19 = object3;
                    new ba(bi.ar, ((ax)az10).f / 10, ((ax)az19).g / 10, 2, false, 1);
                }
                if (bi.au != null) {
                    az az11 = object3;
                    az az21 = az11;
                    az21 = object3;
                    new ba(bi.au, ((ax)az11).f / 10, ((ax)az21).g / 10 - 10, 2, false, 2);
                }
                if (bi.aY != null) {
                    az az12 = object3;
                    az object13 = az12;
                    object13 = object3;
                    new ae(bi.aY, (byte)be.a.nextInt(bi.aY.g), ((ax)az12).f / 10, ((ax)object13).g / 10, be.ad);
                }
                if ((k2 = bi.aZ) != null) {
                    for (n8 = 0; n8 <= 5 && (!be.l || ((ax)object3).e()); ++n8) {
                        byte by = (byte)be.a.nextInt(k2.g);
                        double d2 = 0.017444444444444446 * (double)(n8 * 72);
                        Object var27_49 = null;
                        long l2 = 0L;
                        Object var30_51 = null;
                        l2 = bi._n();
                        be.a.setSeed((long)d2 + (long)n8 + l2);
                        Object n11 = object3;
                        int c7 = ((ax)n11).f / 10 + (int)(Math.cos(d2) * (double)(5 + be.a.nextInt(30)));
                        n11 = object3;
                        n7 = ((ax)n11).g / 10 + (int)(Math.sin(d2) * (double)(5 + be.a.nextInt(30)));
                        c c2 = new c(k2, by, -1, -1, c7, n7, 500, 15, 70, true, true, false);
                        new c(k2, by, -1, -1, c7, n7, 500, 15, 70, true, true, false).b = be.a.nextInt(be.ac);
                        c2.h = true;
                        c2.g = c.b;
                        int az23 = be.a.nextInt(10) - be.a.nextInt(10);
                        n4 = be.a.nextInt(10) - be.a.nextInt(10);
                        n3 = be.a.nextInt(10);
                        c2.a(az23 * 10, n4 * 10, n3 * 10);
                        bi.a.a(c2, n8 % 3 == 0);
                    }
                }
                if (bi.aw != null) {
                    az az13 = object3;
                    az az25 = az13;
                    az25 = object3;
                    new bp(null, ((ax)az13).f / 10, ((ax)az25).g / 10 - 10, 0, 0, 10, 50, new bs(0, bi.aw, 5, 0, 0, 4, 0));
                }
            }
            if (((az)object3).d == 9 && bi.be != null) {
                az az14 = object3;
                az object15 = az14;
                object15 = object3;
                new ba(bi.be, ((ax)az14).f / 10, ((ax)object15).g / 10, 2, false, 2);
            }
            if (!be.l) {
                if (n6 != 0) {
                    int n12;
                    n4 = -1 + be.a.nextInt(3);
                    n3 = 2 + be.a.nextInt(5);
                    Object object10 = object3;
                    Object object17 = object10;
                    object17 = object3;
                    c c8 = new c(bi.i, 0, -1, -1, ((ax)object10).f / 10 - 4, ((ax)object17).g / 10 + 10, 150, 50, 70, true, true, false);
                    new c(bi.i, 0, -1, -1, ((ax)object10).f / 10 - 4, ((ax)object17).g / 10 + 10, 150, 50, 70, true, true, false).c = false;
                    c8.f = true;
                    c8.g = c.b;
                    c8.b = be.ac;
                    c8.f = (byte)2;
                    c8.a(20);
                    c8.a(-100, n4 * 10 * 10, n3 * 10 * 10);
                    bi.a.a(c8, true);
                    n4 = -1 + be.a.nextInt(3);
                    while ((n12 = 2 + be.a.nextInt(5)) == n3) {
                    }
                    n3 = n12;
                    Object object11 = object3;
                    object17 = object11;
                    object17 = object3;
                    c8 = new c(bi.i, 1, -1, -1, ((ax)object11).f / 10 + 3, ((ax)object17).g / 10 + 10, 150, 50, 30, true, true, false);
                    new c(bi.i, 1, -1, -1, ((ax)object11).f / 10 + 3, ((ax)object17).g / 10 + 10, 150, 50, 30, true, true, false).c = false;
                    c8.f = true;
                    c8.g = c.b;
                    c8.b = be.ac;
                    c8.f = (byte)2;
                    c8.a(20);
                    c8.a(100, n4 * 10 * 10, n3 * 10 * 10);
                    bi.a.a(c8, false);
                }
                if (be.m && ((az)object3).l() && n5 != 0) {
                    if (bi.an != null && bl3) {
                        az az15 = object3;
                        Object object18 = az15;
                        object18 = object3;
                        ba ba2 = new ba(bi.an, ((ax)az15).f / 10, ((ax)object18).g / 10 - bi.an.d / 2, 12, true, 2);
                        ba2.a.a(new byte[]{0, 1, 2, 3, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 7, 8, 9}, false, false, (byte)2);
                    }
                    if (bi.aj != null) {
                        az az16 = object3;
                        Object object12 = az16;
                        object12 = object3;
                        new ae((i)new i((k)bi.aj), (int)(((ax)az16).f / 10), (int)(((ax)object12).g / 10), (int)be.ad, (boolean)true).a.a(new byte[]{0, 0, 1, 2, 3, 4, 5}, false, false, (byte)2);
                    }
                }
            }
        }
        this.b();
        this.a = bi.a;
        if (ax.b((byte)(this.j ? 1 : 0), (byte)this.k) && this.l()) {
            if (be.a.nextInt(2) == 0) {
                be.a.a(be.i, 0);
            } else {
                be.a.a(be.j, 0);
            }
        }
        if (bi.c() && this.p) {
            if (this.c != 0 && this.d != 2) {
                ++c;
            }
            object3 = this;
            this.b = true;
            return;
        }
        ++this.d;
    }

    private boolean l() {
        return this.d != 4;
    }

    public final void b() {
        Object var1_1 = null;
        if (bi._a1()) {
            return;
        }
        this.a((byte)-1, (byte)-1);
        this.e();
    }

    private void b(int n2) {
        this.f = bi.a + (long)n2;
        this.A = true;
        this.c.a((byte)0, (byte)1);
        this.d.a((byte)0, (byte)1);
        this.e.a((byte)0, (byte)1);
        for (n2 = 0; n2 < this.e.length; n2 = (int)((byte)(n2 + 1))) {
            if (this.g[n2] == 2) {
                this.f[n2] = 7;
                this.e[n2] = 0;
                continue;
            }
            if (this.g[n2] != 1) continue;
            this.f[n2] = 15;
            this.e[n2] = 8;
        }
    }

    private void a(boolean n2) {
        int n3 = 0;
        if (this.p > this.o) {
            n3 = 1;
        }
        int n4 = this.p;
        int n5 = 6;
        int n6 = this.o / 6;
        if (n3 != 0) {
            n5 = n4 / n6;
            if (n4 % n6 != 0) {
                ++n5;
            }
            if (n5 % 2 != 0) {
                ++n5;
            }
        }
        byte[] byArray = null;
        if (n2 != 0) {
            byArray = new byte[this.g.length];
        }
        for (n3 = 0; n3 < this.g.length; ++n3) {
            if (n2 != 0) {
                byArray[n3] = this.g[n3];
            }
            this.g[n3] = n3 < n5 / 2 ? 0 : -1;
        }
        if (n4 <= n6) {
            this.g[0] = 1;
        } else {
            n3 = 0;
            while (n4 >= n6 && n4 != 0) {
                n4 -= n6;
                if (this.g[n3] == 0) {
                    this.g[n3] = 1;
                } else if (this.g[n3] == 1) {
                    this.g[n3] = 2;
                    ++n3;
                }
                if (n3 < this.g.length) continue;
            }
        }
        if (n2 != 0 && byArray != null) {
            for (n3 = 0; n3 < byArray.length; ++n3) {
                n2 = (byte)(byArray[n3] - this.g[n3]);
                if (byArray[n3] == -1 && byArray[n3] != this.g[n3]) {
                    if (n2 == -2) {
                        n2 = -1;
                    }
                    if (n2 == -3) {
                        n2 = -2;
                    }
                }
                if (this.g[n3] == -1 && byArray[n3] != this.g[n3]) {
                    if (n2 == 2) {
                        n2 = 1;
                    }
                    if (n2 == 3) {
                        n2 = 2;
                    }
                }
                if (n2 == 2) {
                    this.a(n3, false);
                    this.f[n3] = -1;
                    this.e[n3] = -1;
                }
                if (n2 == 1) {
                    this.a(n3, true);
                    this.f[n3] = this.g[n3] == 0 ? -1 : 8;
                    this.e[n3] = -1;
                }
                if (n2 == -1) {
                    if (this.g[n3] == 2) {
                        n2 = -2;
                    } else {
                        this.f[n3] = 15;
                        this.e[n3] = 8;
                    }
                }
                if (n2 == -2) {
                    this.f[n3] = 7;
                    this.e[n3] = 0;
                }
                if (n3 < 3 || this.f[n3] != -1) continue;
                this.g[n3] = -1;
            }
        }
    }

    private void a(int n2, boolean bl2) {
        int n3;
        int n4 = 0;
        for (n3 = 0; n3 < this.g.length && this.g[n3] != -1; ++n3) {
            n4 = (byte)(n4 + 1);
        }
        n3 = this.N + (n2 - n4 / 2) * 7;
        ba ba2 = new ba(n2 >= 3 ? bi.T : bi.R, n3, this.O, 0, true, 1);
        if (bl2) {
            ba2.a.b = (byte)8;
        }
    }

    public final boolean a(byte by, byte by2, byte by3) {
        az az2;
        if (this.d == 4) {
            return false;
        }
        switch (by3) {
            case 0: {
                by2 = (byte)(by2 + 1);
                break;
            }
            case 1: {
                by = (byte)(by - 1);
                break;
            }
            case 2: {
                by2 = (byte)(by2 - 1);
                break;
            }
            case 3: {
                by = (byte)(by + 1);
            }
        }
        if (by <= 0 || by2 <= 0 || by >= bi.c - 1 || by2 >= bi.d - 1) {
            return false;
        }
        if (this.y && bi.a != null && bi.a[by][by2].a != null) {
            return false;
        }
        if (this.m && a != null && a[by][by2] != 0 && a[by][by2] != this.b) {
            if (this.d == 9) {
                az az3;
                if (this.a != null && (az3 = az.a(a[by][by2])) != null && !this.a.a(az3)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return a == null || a[by][by2] == 0 || a[by][by2] == this.b || (az2 = az.a(a[by][by2])) == null || az2.d != 4;
    }

    public final boolean a(byte by, boolean bl2) {
        if (this.o) {
            return false;
        }
        if (by < 0 || by > 3) {
            return false;
        }
        if (this.f == 0) {
            boolean bl3 = false;
            this.F = bl2 ? this.G : 0;
            if (by != this.g) {
                this.b(by);
                this.g = by;
                if (!bl2) {
                    this.f = 1;
                    return true;
                }
                bl3 = true;
            }
            if (this.a((byte)(this.j ? 1 : 0), (byte)this.k, this.g)) {
                this.s = this.j + be.a[by];
                this.t = this.k + be.b[by];
                if (!bl2) {
                    this.v = false;
                }
                this.f = (byte)2;
                this.j = !bl2;
                this.f();
                return bi.a != this || br.a == null || !az.a(by = b.a(this.g, (byte)(this.j ? 1 : 0)), (byte)((bl2 = b.b(this.g, (byte)this.k)) ? 1 : 0)) || br.a[by][bl2] != 1 || br.a(by, (byte)(bl2 ? 1 : 0)) == null || !this.a(false, by, (byte)(bl2 ? 1 : 0), false, true);
            }
            return bl3;
        }
        return false;
    }

    private void b(byte by) {
        if (this.g != by && this.d != 9) {
            byte by2 = (byte)(4 * y);
            boolean bl2 = Math.abs(by - this.g) / (by - this.g) == -1;
            if ((by = (byte)(Math.abs(by - this.g) * y)) == y * 3) {
                by = (byte)y;
                bl2 = !bl2;
            }
            this.a.a(null, this.a.b, (byte)0, (byte)(by2 - 1), by, false, bl2, this.o);
        }
    }

    public final void c() {
        this.v = true;
    }

    public final void d() {
        this.H = 0;
        this.a((byte)(this.j ? 1 : 0), (byte)this.k);
        if (this.f == 3) {
            this.G = this.I;
            if (!this.k) {
                this.o = false;
            }
            if (bi.b || bi.c()) {
                this.n = false;
                if (this.J != 0) {
                    this.a(this.J, this.K, -1, false);
                    this.J = 0;
                }
            }
        }
        this.i = false;
        this.h = false;
        this.F = 0;
        this.f = 0;
        this.a.a();
        switch (this.g) {
            case 0: {
                this.a.b = 0;
                break;
            }
            case 1: {
                this.a.b = (byte)3;
                break;
            }
            case 2: {
                this.a.b = (byte)6;
                break;
            }
            case 3: {
                this.a.b = (byte)9;
            }
        }
        this.v = false;
    }

    public final void a(byte by, byte by2) {
        this.s = by;
        this.t = by2;
        if (a != null) {
            this.e();
            if (az.a(by, by2) && a[by][by2] == 0) {
                az.a[by][by2] = this.b;
            }
        }
        super.a(by, by2);
    }

    public final void a(byte by, boolean bl2) {
        Object var3_3 = null;
        if (bi._a1()) {
            return;
        }
        this.g = by;
        if (bl2 && this.h() && this.a != null) {
            this.a.b = a[by];
        }
    }

    public final byte a() {
        Object var1_1 = null;
        if (bi._a0()) {
            return 0;
        }
        if (this.f == 3) {
            return this.w;
        }
        return this.g;
    }

    public final byte b() {
        if (this.a.b < 3) {
            return 0;
        }
        if (this.a.b < 6) {
            return 1;
        }
        if (this.a.b < 9) {
            return 2;
        }
        if (this.a.b < 12) {
            return 3;
        }
        if (this.a.b < 17) {
            return 0;
        }
        if (this.a.b < 22) {
            return 1;
        }
        if (this.a.b < 27) {
            return 2;
        }
        if (this.a.b < 32) {
            return 3;
        }
        return 0;
    }

    public static az a(int n2, int n3, az az2, int n4, int n5) {
        az2 = null;
        if (bi.a != null && bi.a.size() != 0) {
            n4 = n5 == -1 ? 999999999 : n5;
            for (int i2 = 0; i2 < bi.a.size(); ++i2) {
                az az3 = (az)bi.a.elementAt(i2);
                if (az3 == null || !az3.h() || az3.i()) continue;
                az az4 = az3;
                az az5 = az4;
                az5 = az3;
                n5 = ax.a(n2, n3, ((ax)az4).f / 10, ((ax)az5).g / 10);
                if (n5 >= n4) continue;
                az2 = az3;
                n4 = n5;
            }
        }
        return az2;
    }

    public static az a(byte by) {
        if (bi.a != null) {
            for (int i2 = 0; i2 < bi.a.size(); ++i2) {
                az az2 = (az)bi.a.elementAt(i2);
                if (az2.b != by) continue;
                return az2;
            }
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static az[] a(byte by, byte by2, int n2, az az2) {
        if (bi.a == null) {
            return null;
        }
        az[] azArray = null;
        int n3 = 0;
        int n4 = 0;
        while (n4 < 2) {
            n3 = 0;
            block5: for (int n5 = 0; n5 < bi.a.size(); n5 = (int)((byte)(n5 + 1))) {
                az az3 = (az)bi.a.elementAt(n5);
                if (az3 == null || az3.j != by || az3.k != by2) continue;
                switch (n2) {
                    case 1: {
                        if (az3.h()) break;
                        continue block5;
                    }
                    case 2: 
                    case 3: {
                        if (!az3.h() || az3.i() || az2 != null && az2 != az3 && (!be.c || bi.c()) && (az3.c == az2.c || az3.e && n2 == 3)) continue block5;
                    }
                }
                if (n4 == 1) {
                    azArray[n3] = az3;
                }
                n3 = (byte)(n3 + 1);
            }
            if (n4 == 0) {
                if (n3 == 0) {
                    return null;
                }
                azArray = new az[n3];
            }
            n4 = (byte)(n4 + 1);
        }
        return azArray;
    }

    public final void a(byte by, byte by2, byte by3, byte by4, boolean bl2, boolean bl3, boolean bl4, byte by5, byte by6, byte by7, byte by8) {
        int n2;
        if (by4 <= 0) {
            return;
        }
        if (bi.b || bi.c()) {
            if (bl2) {
                while (by4 > 0) {
                    n2 = 0;
                    byte[] byArray = bi.a(by, by2, by3, by4);
                    if (byArray != null) {
                        ag ag2 = ag.a(byArray[0], byArray[1]);
                        if (ag2 != null && ag2.c == 6) {
                            n2 = 1;
                        }
                        if (n2 == 0 && !this.a(byArray[0], byArray[1], (byte)-1)) {
                            by4 = (byte)(by4 - 1);
                            continue;
                        }
                        break;
                    }
                    return;
                }
            } else if (!this.a((byte)(this.j ? 1 : 0), (byte)this.k, by3)) {
                return;
            }
        }
        if (by4 <= 0) {
            return;
        }
        this.d();
        this.e = 0;
        this.k = 0;
        this.l = 0;
        this.a(by, by2);
        this.I = this.G;
        this.w = by3;
        this.w = this.d == 9 ? false : bl4;
        this.G = x;
        if (bl2) {
            if (by4 < 17) {
                n2 = 5;
                if (bl3) {
                    n2 = 9;
                }
                this.G = n2 * (by4 + 1);
            }
        } else {
            this.G += by5 * 10;
        }
        if (bl2) {
            this.a(by3, false);
        }
        this.g = bl2;
        this.x = by4;
        this.K = by6;
        this.e = 0;
        if (bl2) {
            int n3 = by4 * 10 * 30 / this.G;
            if (n3 <= 0) {
                n3 = 1;
            }
            int n4 = n3 * 3 / 2;
            this.a(n4, 3);
        }
        this.f = (byte)3;
        if (bi.b || bi.c()) {
            if (this.a != null || bi.a == this) {
                this.o = true;
            } else {
                this.n = true;
            }
            if (bi.b) {
                bi.a.a(this.b, by, by2, by3, by4, bl2, bl3, bl4, by5, by6, by7, by8);
            }
        } else {
            br br2;
            if (bi.a == this) {
                this.o = true;
            }
            if ((br2 = br.a(by, by2)) != null && br2.a == 1) {
                br2.a.a(false, false, (byte)2);
            }
        }
        if (ax.b((byte)(this.j ? 1 : 0), (byte)this.k)) {
            if (by7 == 1) {
                be.a.a(be.k, 0);
            } else if (by7 == 2) {
                be.a.a(be.m, 0);
            } else if (by7 == 2) {
                be.a.a(be.m, 0);
            }
        }
        if (by8 == 1) {
            this.u = true;
            return;
        }
        if (by8 == 2) {
            this.y = (byte)2;
        }
    }

    public final boolean g() {
        return this.e == -1;
    }

    public final boolean h() {
        return this.e == 0;
    }

    public final boolean a(byte by, byte by2, boolean bl2, boolean bl3) {
        bq[] bqArray;
        br br2;
        w.c = false;
        by = b.a(this.g, (byte)(this.j ? 1 : 0));
        if (!ax.a(by, by2 = b.b(this.g, (byte)this.k))) {
            return false;
        }
        bl2 = false;
        if (bi.a == null) {
            return false;
        }
        if (bi.a[by][by2].a != null) {
            if (bi.a[by][by2].a.d) {
                bl2 = bi.a[by][by2].a.i;
            }
            if (az.a((byte)(by - 1), by2) && bi.a[by - 1][by2].a != null && bi.a[by - 1][by2].a.h) {
                bl2 = bi.a[by - 1][by2].a.i;
                w.c = true;
            } else if (bi.a[by][by2].a.h) {
                bl2 = bi.a[by][by2].a.i;
                w.c = true;
            } else {
                w.c = false;
            }
        }
        if (!bl2 && !bl2 && az.a((byte)(by - 1), (byte)(by2 - 1)) && az.a((byte)(by - 2), (byte)(by2 - 1))) {
            if (bi.a[by - 1][by2 - 1].a != null && bi.a[by - 1][by2 - 1].a.f) {
                bl2 = bi.a[by - 1][by2 - 1].a.i;
            } else if (bi.a[by - 2][by2 - 1].a != null && bi.a[by - 2][by2 - 1].a.f) {
                bl2 = bi.a[by - 2][by2 - 1].a.i;
            }
        }
        if (!bl2 && (br2 = br.a(by, by2)) != null) {
            bl2 = true;
        }
        if (!bl2 && (bqArray = bq.a(by, by2)) != null) {
            for (by = 0; by < bqArray.length; by = (byte)(by + 1)) {
                if (bqArray[by].a != 11) continue;
                bl2 = true;
                break;
            }
        }
        return bl2;
    }

    public final boolean a(boolean bl2, byte by, byte by2, boolean bl3, boolean bl4) {
        boolean bl5;
        boolean bl6;
        block31: {
            bq[] bqArray;
            br br2;
            int n2;
            block30: {
                block32: {
                    if (!bl2 && by == -1 && by2 == -1) {
                        by = b.a(this.g, (byte)(this.j ? 1 : 0));
                        by2 = b.b(this.g, (byte)this.k);
                    }
                    if (!ax.a(by, by2)) {
                        return false;
                    }
                    bl6 = false;
                    if (bi.b || bi.c()) {
                        bl6 = true;
                        bl2 = true;
                        if (bi.j != null) {
                            for (n2 = 0; n2 < bi.j.size(); ++n2) {
                                ay ay2 = (ay)bi.j.elementAt(n2);
                                if (ay2 == null || ay2.a || !ay2.c || !ay2.a(by, by2) || !ay2.a(this)) continue;
                                ay2.a(this);
                            }
                        }
                    }
                    bl5 = false;
                    if (!bl3) break block30;
                    if (bq.a == null) break block31;
                    if (!bq.a[by][by2]) break block32;
                    bq[] bqArray2 = bq.b(by, by2);
                    if (bqArray2 == null) break block31;
                    if (bl2) {
                        if (bi.b && (by != this.j || by2 != this.k)) {
                            this.a(by, by2);
                        }
                        for (int n3 = 0; n3 < bqArray2.length; n3 = (int)((byte)(n3 + 1))) {
                            bqArray2[n3].b = this;
                            bqArray2[n3].a(by, by2, true);
                        }
                    }
                    bl5 = true;
                    break block31;
                }
                return false;
            }
            if (bi.a == null) {
                return false;
            }
            boolean bl7 = true;
            n2 = 1;
            if (bl4) {
                bl7 = false;
                n2 = 0;
            }
            if (bl7) {
                if (bi.a[by][by2].a != null) {
                    if (bi.a[by][by2].a.d) {
                        bl5 = bi.a[by][by2].a.a(this, !bl2, bl2 ? !bl6 : false);
                        if ((!bl2 || bi.c() || bi.b) && bi.a == this && !bl5 && bi.a[by][by2].a.i && !this.A) {
                            this.b(50);
                        }
                    }
                    if (az.a((byte)(by - 1), by2) && bi.a[by - 1][by2].a != null && bi.a[by - 1][by2].a.h) {
                        bl5 = bi.a[by - 1][by2].a.a(this, !bl2, bl2 ? !bl6 : false);
                    } else if (bi.a[by][by2].a.h) {
                        bl5 = bi.a[by][by2].a.a(this, !bl2, bl2 ? !bl6 : false);
                    }
                }
                if (!bl5 && !bl5 && az.a((byte)(by - 1), (byte)(by2 - 1)) && az.a((byte)(by - 2), (byte)(by2 - 1))) {
                    if (bi.a[by - 1][by2 - 1].a != null && bi.a[by - 1][by2 - 1].a.f) {
                        bl5 = bi.a[by - 1][by2 - 1].a.a(this, !bl2, bl2 ? !bl6 : false);
                    } else if (bi.a[by - 2][by2 - 1].a != null && bi.a[by - 2][by2 - 1].a.f) {
                        bl5 = bi.a[by - 2][by2 - 1].a.a(this, !bl2, bl2 ? !bl6 : false);
                    }
                }
            }
            if (!bl5 && (br2 = br.a(by, by2)) != null) {
                bl5 = br2.a(this);
                if (!bi.b && !bi.c() && bl2) {
                    br2.b();
                }
            }
            if (n2 != 0 && !bl5 && (bqArray = bq.a(by, by2)) != null) {
                for (n2 = 0; n2 < bqArray.length; ++n2) {
                    if (bqArray[n2].a != 11) continue;
                    if (bi.b || bi.c()) {
                        this.a(bqArray[n2].a, this.a[bqArray[n2].a] + 1, true);
                        if (bi.b && bi.a != null && bi.a != this) {
                            bi.a.b(this.b, bqArray[n2].a, this.a[bqArray[n2].a]);
                        }
                        bqArray[n2].b();
                    } else if (bl2) {
                        bqArray[n2].b();
                    }
                    bl5 = true;
                    break;
                }
            }
        }
        if ((!bl2 || bl2 && bl6) && !bi.c() && bl5) {
            bi.a.a(this.b, by, by2, bl3, bl4);
        }
        return bl5;
    }

    public final void a(int n2) {
        int n3 = 0;
        if (this.j()) {
            n3 = u;
            if (this.d) {
                n3 += 20;
            }
        } else {
            switch (this.d) {
                case 2: {
                    n3 = v;
                    break;
                }
                case 3: {
                    n3 = w;
                    break;
                }
                case 9: {
                    n3 = u;
                }
            }
        }
        if ((n2 = n3 + n2 * 10) > 120) {
            n2 = 120;
        }
        if (this.f == 3) {
            this.I = n2;
            return;
        }
        this.G = n2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final int a(byte var1_1, boolean var2_2, byte var3_3, byte var4_4, byte[] var5_5) {
        block72: {
            block73: {
                block64: {
                    block65: {
                        if (this.d) {
                            return 1;
                        }
                        if (this.f == 1) {
                            return 1;
                        }
                        if (this == bi.a && !var2_2 || (bi.b || bi.c()) && this.a != null) {
                            var7_8 = var1_1;
                            var6_14 = this;
                            if ((var7_8 == 2 ? 30 - 5 * var6_14.c[2] : (var7_8 == 5 || var7_8 == 6 ? 80 - 10 * var6_14.c[4] : (var7_8 == 3 || var7_8 == 4 ? 30 - 5 * var6_14.c[3] : (var7_8 == 9 ? 80 - 10 * var6_14.c[6] : (var6_15 = var7_8 == 7 || var7_8 == 8 ? 60 - 5 * var6_14.c[5] : 0))))) > 0 && bi.a - this.a[var1_1] < (long)var6_15) {
                                return 1;
                            }
                            this.a[var1_1] = bi.a;
                        }
                        var6_16 = var5_5;
                        if (!var2_2 || bi.b) {
                            if (bq.c(var1_1) != false ? this.x != false : bq.a(var3_3, var4_4) != false || bq.b(var3_3, var4_4) != false) {
                                return 1;
                            }
                            var5_6 = this.a((int)var1_1);
                            if (var5_6 != -1 && this.b[var1_1] >= var5_6) {
                                if (var1_1 == 0 || var1_1 == 11 || var1_1 == 10 || var1_1 == 12 || var1_1 == 7 || var1_1 == 1 || var1_1 == 8) {
                                    return 2;
                                }
                                return 1;
                            }
                            if (this.a[var1_1] == 0) {
                                return 1;
                            }
                            if (var5_6 != -1) {
                                v0 = var1_1;
                                this.b[v0] = this.b[v0] + 1;
                            }
                            if (this.a[var1_1] != -1) {
                                v1 = var1_1;
                                this.a[v1] = this.a[v1] - 1;
                                if (!var2_2) {
                                    be.a(var1_1, -1);
                                }
                            }
                        }
                        var5_7 = bq.c(var1_1);
                        if (ax.b((byte)this.j, (byte)this.k)) {
                            if (bq.c(var1_1)) {
                                be.a.a(be.v, 0);
                            } else {
                                be.a.a(be.s, 0);
                            }
                        }
                        if (var1_1 == 0) {
                            bq.a((byte)0, var3_3, var4_4, this, null, false);
                        }
                        if (var1_1 == 12) {
                            bq.a((byte)12, var3_3, var4_4, this, null, false);
                        }
                        if (var1_1 == 7) {
                            var7_8 = 8;
                            var8_17 = var3_3;
                            var9_18 = var4_4;
                            block0: for (var11_19 = 1; var11_19 < var7_8 && ax.a(var8_17 = b.a(this.g, var8_17), var9_18 = b.b(this.g, var9_18)); var11_19 = (byte)((byte)(var11_19 + 1))) {
                                if (bi.a[var8_17][var9_18] == 0 || (var10_20 = az.a(var8_17, var9_18, 2, this)) == null) continue;
                                for (var12_24 = 0; var12_24 < var10_20.length; ++var12_24) {
                                    if (!b.a(var10_20[var12_24], this)) continue;
                                    var7_8 = var11_19;
                                    continue block0;
                                }
                            }
                            var7_8 = (byte)(var7_8 + 1);
                            bq.a((byte)7, var3_3, var4_4, this, new byte[]{var7_8}, false);
                        }
                        if (var1_1 == 11) {
                            bq.a((byte)11, var3_3, var4_4, this, null, false);
                        }
                        if (var1_1 == 2) {
                            bq.a((byte)2, var3_3, var4_4, this, null, false);
                        }
                        if (var1_1 == 3) {
                            bq.a((byte)3, var3_3, var4_4, this, null, false);
                        }
                        if (var1_1 != 5) break block64;
                        if (var2_2 || bi.a == null) break block65;
                        var7_9 = new byte[]{-1, -1, -1, -1, -1};
                        var10_21 = 0;
                        var11_19 = this.g;
                        var12_24 = (byte)this.j;
                        var13_25 = this.k;
                        while (ax.a(var12_24 = b.a(var11_19, var12_24), var13_25 = b.b(var11_19, var13_25))) {
                            block66: {
                                block68: {
                                    block67: {
                                        block71: {
                                            block69: {
                                                block70: {
                                                    if (bi.a[var12_24][var13_25] != 0) break block66;
                                                    var12_24 = b.c(var11_19, var12_24);
                                                    var13_25 = b.d(var11_19, var13_25);
                                                    var9_18 = 0;
                                                    var8_17 = 0;
                                                    var14_26 = b.a(b.a(var11_19), var12_24);
                                                    if (ax.a(var14_26, var15_27 = b.b(b.a(var11_19), var13_25)) && bi.a[var14_26][var15_27] != 0) {
                                                        var8_17 = 1;
                                                    }
                                                    if (ax.a(var14_26 = b.a(b.b(var11_19), var12_24), var15_27 = b.b(b.b(var11_19), var13_25)) && bi.a[var14_26][var15_27] != 0) {
                                                        var9_18 = 1;
                                                    }
                                                    var16_28 = false;
                                                    if (var8_17 == 0 || var9_18 == 0) break block67;
                                                    for (var20_32 = 0; var20_32 <= 2 && bi.a != null && az.a != null; var20_32 = (int)((byte)(var20_32 + 1))) {
                                                        var19_31 = var20_32 == 0 ? b.a(var11_19) : b.b(var11_19);
                                                        var14_26 = var12_24;
                                                        var15_27 = var13_25;
                                                        while (ax.a(var14_26 = b.a(var19_31, var14_26), var15_27 = b.b(var19_31, var15_27))) {
                                                            if (az.a[var14_26][var15_27] != 0 && (var17_29 = az.a(var14_26, var15_27, 2, this)) != null) {
                                                                for (var18_30 = 0; var18_30 < var17_29.length; var18_30 = (int)((byte)(var18_30 + 1))) {
                                                                    if (!b.a(var17_29[var18_30], this)) continue;
                                                                    var11_19 = var19_31;
                                                                    var16_28 = true;
                                                                    break;
                                                                }
                                                            }
                                                            if (bi.a[var14_26][var15_27] != 0) continue;
                                                        }
                                                        if (var16_28) break;
                                                    }
                                                    if (var16_28) break block68;
                                                    if (this.D == 0) break block69;
                                                    if (this.D != 1) break block70;
                                                    if (be.a.nextInt(6) != 0) {
                                                        var9_18 = 0;
                                                    } else {
                                                        var8_17 = 0;
                                                    }
                                                    break block71;
                                                }
                                                if (be.a.nextInt(6) != 0) ** GOTO lbl-1000
                                                var9_18 = 0;
                                                break block71;
                                            }
                                            if (be.a.nextInt(2) != 0) {
                                                var9_18 = 0;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                var8_17 = 0;
                                            }
                                        }
                                        this.D = var9_18 != 0 ? 1 : (byte)-1;
                                        break block68;
                                    }
                                    this.D = 0;
                                }
                                if (!var16_28) {
                                    var11_19 = var8_17 != 0 ? b.a(var11_19) : (var9_18 != 0 ? b.b(var11_19) : b.c(var11_19));
                                }
                                v2 = var10_21;
                                var10_21 = (byte)(var10_21 + 1);
                                var7_9[v2] = var11_19;
                            }
                            if (var10_21 < var7_9.length) continue;
                        }
                        if (var10_21 > 0) {
                            var6_16 = var7_9;
                        }
                    }
                    bq.a((byte)5, var3_3, var4_4, this, var6_16, false);
                }
                if (var1_1 == 10) {
                    bq.a((byte)10, var3_3, var4_4, this, null, false);
                }
                if (var1_1 == 9) {
                    bq.a((byte)9, var3_3, var4_4, this, null, false);
                }
                if (var1_1 == 13) {
                    bq.a((byte)13, var3_3, var4_4, this, null, false);
                }
                if (var1_1 == 1) {
                    bq.a((byte)1, var3_3, var4_4, this, null, false);
                }
                if (var1_1 == 4) {
                    bq.a((byte)4, var3_3, var4_4, this, null, false);
                }
                if (var1_1 != 6) break block72;
                if (var2_2 || bi.a == null) break block73;
                var7_10 = new byte[]{-1, -1, -1, -1, -1};
                var10_22 = 0;
                var11_19 = this.g;
                var12_24 = (byte)this.j;
                var13_25 = this.k;
                while (ax.a(var12_24 = b.a(var11_19, var12_24), var13_25 = b.b(var11_19, var13_25))) {
                    block74: {
                        block76: {
                            block75: {
                                block79: {
                                    block77: {
                                        block78: {
                                            if (bi.a[var12_24][var13_25] != 0) break block74;
                                            var12_24 = b.c(var11_19, var12_24);
                                            var13_25 = b.d(var11_19, var13_25);
                                            var9_18 = 0;
                                            var8_17 = 0;
                                            var14_26 = b.a(b.a(var11_19), var12_24);
                                            if (ax.a(var14_26, var15_27 = b.b(b.a(var11_19), var13_25)) && bi.a[var14_26][var15_27] != 0) {
                                                var8_17 = 1;
                                            }
                                            if (ax.a(var14_26 = b.a(b.b(var11_19), var12_24), var15_27 = b.b(b.b(var11_19), var13_25)) && bi.a[var14_26][var15_27] != 0) {
                                                var9_18 = 1;
                                            }
                                            var16_28 = false;
                                            if (var8_17 == 0 || var9_18 == 0) break block75;
                                            for (var20_32 = 0; var20_32 <= 2 && bi.a != null && az.a != null; var20_32 = (int)((byte)(var20_32 + 1))) {
                                                var19_31 = var20_32 == 0 ? b.a(var11_19) : b.b(var11_19);
                                                var14_26 = var12_24;
                                                var15_27 = var13_25;
                                                while (ax.a(var14_26 = b.a(var19_31, var14_26), var15_27 = b.b(var19_31, var15_27))) {
                                                    if (az.a[var14_26][var15_27] != 0 && (var17_29 = az.a(var14_26, var15_27, 2, this)) != null) {
                                                        for (var18_30 = 0; var18_30 < var17_29.length; var18_30 = (int)((byte)(var18_30 + 1))) {
                                                            if (!b.a(var17_29[var18_30], this)) continue;
                                                            var11_19 = var19_31;
                                                            var16_28 = true;
                                                            break;
                                                        }
                                                    }
                                                    if (bi.a[var14_26][var15_27] != 0) continue;
                                                }
                                                if (var16_28) break;
                                            }
                                            if (var16_28) break block76;
                                            if (this.D == 0) break block77;
                                            if (this.D != 1) break block78;
                                            if (be.a.nextInt(6) != 0) {
                                                var9_18 = 0;
                                            } else {
                                                var8_17 = 0;
                                            }
                                            break block79;
                                        }
                                        if (be.a.nextInt(6) != 0) ** GOTO lbl-1000
                                        var9_18 = 0;
                                        break block79;
                                    }
                                    if (be.a.nextInt(2) != 0) {
                                        var9_18 = 0;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var8_17 = 0;
                                    }
                                }
                                this.D = var9_18 != 0 ? 1 : (byte)-1;
                                break block76;
                            }
                            this.D = 0;
                        }
                        if (!var16_28) {
                            var11_19 = var8_17 != 0 ? b.a(var11_19) : (var9_18 != 0 ? b.b(var11_19) : b.c(var11_19));
                        }
                        v3 = var10_22;
                        var10_22 = (byte)(var10_22 + 1);
                        var7_10[v3] = var11_19;
                    }
                    if (var10_22 < var7_10.length) continue;
                }
                if (var10_22 > 0) {
                    var6_16 = var7_10;
                }
            }
            bq.a((byte)6, var3_3, var4_4, this, var6_16, false);
        }
        if (var1_1 == 8) {
            var7_11 = 8;
            var8_17 = var3_3;
            var9_18 = var4_4;
            block10: for (var11_19 = 1; var11_19 < var7_11 && ax.a(var8_17 = b.a(this.g, var8_17), var9_18 = b.b(this.g, var9_18)); var11_19 = (byte)(var11_19 + 1)) {
                if (bi.a[var8_17][var9_18] == 0 || (var10_23 = az.a(var8_17, var9_18, 2, this)) == null) continue;
                for (var12_24 = 0; var12_24 < var10_23.length; ++var12_24) {
                    if (!b.a(var10_23[var12_24], this)) continue;
                    var7_11 = var11_19;
                    continue block10;
                }
            }
            var7_11 = (byte)(var7_11 + 1);
            bq.a((byte)8, var3_3, var4_4, this, new byte[]{var7_11}, false);
        }
        if (var5_7) {
            this.a(40, 8);
            var7_12 = bq.a(var3_3, var4_4);
            if (var7_12 != null) {
                for (var8_17 = 0; var8_17 < var7_12.length; ++var8_17) {
                    if (var7_12[var8_17] == null) continue;
                    if (var7_12[var8_17].e) {
                        if (var7_12[var8_17].b) continue;
                        var7_12[var8_17].c = true;
                        continue;
                    }
                    if (!var7_12[var8_17].f) continue;
                    var7_12[var8_17].c = true;
                }
            }
        }
        if ((bi.b || bi.c()) && bi.j != null) {
            for (var8_17 = 0; var8_17 < bi.j.size(); ++var8_17) {
                var7_13 = (ay)bi.j.elementAt(var8_17);
                if (var7_13 == null || var7_13.a || !var7_13.b || !var7_13.a(var3_3, var4_4) || !var7_13.a(this)) continue;
                var7_13.a(this);
            }
        }
        if (!var2_2 && !bi.c()) {
            bi.a.a(this.b, var3_3, var4_4, var1_1, var6_16);
        }
        return 0;
    }

    public final void a(byte by, int n2, boolean bl2) {
        if (this.a[by] == -1 || n2 == this.a[by]) {
            return;
        }
        int n3 = n2 - this.a[by];
        if (n3 > 0) {
            String string;
            if (n2 > this.a[by]) {
                bi.b(10, this.b);
                string = "+";
            } else {
                string = "";
            }
            az az2 = this;
            az2 = this;
            new ba(null, (int)(((ax)this).f / 10), (int)(((ax)az2).g / 10 - 25), (byte)8, (boolean)true, (int)0).a = string + n3 + bq.a((int)by);
        }
        this.a[by] = n2;
        if (ax.b((byte)(this.j ? 1 : 0), (byte)this.k)) {
            be.a.a(be.p, 0);
        }
        if (bi.b && bi.a != null && bi.a != this) {
            bi.a.b(this.b, by, this.a[by]);
        }
        if (bl2) {
            be.a(by, n3);
        }
    }

    public final boolean b(byte by, boolean bl2) {
        az az2 = null;
        if (bi._a1()) {
            return false;
        }
        if (!bl2 || bi.b) {
            if (this.d[by] == 0) {
                return false;
            }
            if (this.d[by] != -1) {
                byte by2 = by;
                this.d[by2] = this.d[by2] - 1;
                if (!bl2) {
                    be.b(by, -1);
                }
            }
            if (bi.b || bi.c()) {
                if (by == 1) {
                    this.b((byte)30, true);
                } else if (by == 2) {
                    this.d((byte)30, true);
                } else if (by == 3) {
                    this.c((byte)30, true);
                } else if (by == 0) {
                    this.a((byte)10, this.a[10] + 1, true);
                    az2 = this;
                    this.a(this.p + (45 + 6 * az2.c[8]), -1, -1, true, false);
                } else if (by == 4) {
                    az2 = this;
                    this.a(this.p + (30 + 6 * az2.c[10]), -1, -1, true, true);
                }
            }
        }
        if (!bl2 && !bi.c()) {
            bi.a.a(this.b, by);
        }
        return true;
    }

    public final void b(byte by, int n2, boolean bl2) {
        int n3;
        if (n2 == -1) {
            this.d[by] = -1;
        }
        if (this.d[by] == -1 || n2 == this.d[by]) {
            return;
        }
        if (n2 > e[by] && e[by] != -1) {
            n2 = e[by];
        }
        if ((n3 = n2 - this.d[by]) != 0) {
            String string;
            if (n2 > this.d[by]) {
                string = "+";
                bi.b(20, this.b);
            } else {
                string = "";
            }
            az az2 = this;
            az2 = this;
            new ba(null, (int)(((ax)this).f / 10), (int)(((ax)az2).g / 10 - 25), (byte)8, (boolean)true, (int)0).a = string + n3 + bq.b((int)by);
        }
        this.d[by] = n2;
        if (this == bi.a && this.d[by] != 0 && bi.c()) {
            be.b[by] = true;
        }
        if (ax.b((byte)(this.j ? 1 : 0), (byte)this.k)) {
            be.a.a(be.p, 0);
        }
        if (bi.b && bi.a != null && bi.a != this) {
            bi.a.c(this.b, by, this.d[by]);
        }
        if (bl2) {
            be.b(by, n3);
        }
    }

    public final boolean a(int n2, int n3) {
        int n4 = n2;
        az az2 = this;
        if (n4 > 0) {
            az2.x = true;
            az2.k = n4;
        }
        this.L = n3;
        if (this.L <= 0) {
            this.L = 1;
        }
        return true;
    }

    public final boolean i() {
        Object var1_1 = null;
        if (bi._a1()) {
            return false;
        }
        return this.e / 10 >= 20;
    }

    public final void a(byte by, byte[] byArray) {
        switch (by) {
            case 0: {
                this.a(byArray[0]);
                if (byArray[0] == -1) break;
                this.d();
                this.a(byArray[1], byArray[2]);
                return;
            }
            case 1: {
                this.b(byArray[0], true);
                return;
            }
            case 2: {
                this.d(byArray[0], true);
                return;
            }
            case 3: {
                this.a(byArray[0], 0, 0, byArray[0] == 2, false, true);
                return;
            }
            case 5: {
                this.c(byArray[0], true);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(byte by) {
        if (this.d == 4) {
            return;
        }
        if (this.d == 2) {
            if (this.a == null) return;
            if (this.a.a > 1) {
                return;
            }
        } else if (this.d || this.f) {
            return;
        }
        if (by != -1) {
            if (this.a != null) {
                this.a.c();
            }
            this.a = new ba(bi.Y, 0, 0, 9, true, 0);
            this.a.a(this, 0, -this.M);
            this.a.e = -1;
            if (bi.b || bi.c()) {
                this.C = by;
                if (!this.a()) {
                    this.g();
                }
            } else {
                this.k = true;
                if (bi.a == this) {
                    this.o = true;
                }
            }
            if (bi.a == this) {
                bi.a(10, 10);
            }
            this.A = 0;
            this.B = 1;
            return;
        }
        if (bi.b || bi.c()) {
            this.k = false;
            this.C = 0;
            this.l = false;
            if (this.a != null) {
                this.a.a();
            }
            if (this.a != null || bi.a == this) {
                this.o = false;
            }
            if (bi.b) {
                this.n = false;
            }
        } else {
            this.k = false;
            if (bi.a == this) {
                this.o = false;
            }
        }
        if (this.a != null) {
            this.a.e = 0;
            this.a = null;
        }
        if (this.b == null) return;
        this.b.c();
        this.b = null;
    }

    private void g() {
        if (bi.b || bi.c()) {
            if (this.C > 0) {
                this.k = true;
                if (this.a != null || bi.a == this) {
                    this.o = true;
                }
                this.l = false;
                if (bi.b) {
                    this.n = true;
                    bi.a.b(this.b, (byte)(this.j ? 1 : 0), (byte)this.k);
                    bi.a.a(this.b, (byte)0, new byte[]{this.C, (byte)(this.j ? 1 : 0), this.k});
                }
                this.c = bi.a + (long)(this.C * 25);
            }
            this.C = 0;
        }
    }

    public final void a(int n2, int n3, int n4, boolean bl2, boolean bl3, boolean bl4) {
        if (this.d == 4) {
            return;
        }
        if (this.a != null) {
            this.a.a = true;
        }
        if (n2 > 0) {
            this.c = true;
            this.z = n2;
            this.B = n3;
            this.A = n4;
            this.s = bl3;
            this.t = bl2;
            if (bl2) {
                bl3 = true;
                n4 = 3;
                az az2 = this;
                az2.a((byte)n4, bl3, true);
            }
            if (bi.ax != null) {
                this.a = new bp(this, 0, 0, 0, 0, 15, -1, new bs(0, bi.ax, 15, 0, 0, 0, 0));
            }
            if (ax.b((byte)(this.j ? 1 : 0), (byte)this.k)) {
                be.a.a(be.r, 0);
            }
        } else {
            this.c = false;
            this.s = false;
            this.z = 0;
            this.B = 0;
            this.A = 0;
            if (this.t) {
                bl3 = false;
                n4 = 3;
                az az3 = this;
                az3.a((byte)n4, bl3, true);
            }
            this.t = false;
        }
        if (bi.b && bl4) {
            byte[] byArray = new byte[1];
            byArray[0] = n2 != 0 ? (bl2 ? 2 : 1) : 0;
            bi.a.a(this.b, (byte)3, byArray);
        }
    }

    public final void b(byte by, boolean bl2) {
        if (by != -1) {
            Object object;
            this.d = true;
            this.C = by * 25;
            if (bi.E != null) {
                az az2 = this;
                object = az2;
                object = this;
                object = new ba(bi.E, ((ax)az2).f / 10, ((ax)object).g / 10, 2, false, 1);
                ((ba)object).a(this, 0, 0);
                ((ba)object).a.a = false;
                ((ba)object).a.a(aj.a, false, false, (byte)1);
            }
            boolean bl3 = true;
            byte by2 = 1;
            object = this;
            ((az)object).a(by2, bl3, true);
        } else {
            this.d = false;
            this.C = 0;
            this.a((byte)1, false, bl2);
        }
        if (bi.b && bl2) {
            bi.a.a(this.b, (byte)1, new byte[]{by});
        }
    }

    public final void c(byte by, boolean bl2) {
        if (by != -1) {
            this.f = true;
            this.E = by * 25;
            boolean bl3 = true;
            byte by2 = 5;
            az az2 = this;
            az2.a(by2, bl3, true);
        } else {
            this.f = false;
            this.E = 0;
            this.a((byte)5, false, bl2);
        }
        if (bi.b && bl2) {
            bi.a.a(this.b, (byte)5, new byte[]{by});
        }
    }

    public final void d(byte by, boolean bl2) {
        if (by != -1) {
            Object object;
            this.e = true;
            this.D = by * 25;
            if (bi.F != null) {
                az az2 = this;
                object = az2;
                object = this;
                object = new ba(bi.F, ((ax)az2).f / 10, ((ax)object).g / 10, 2, false, 1);
                ((ba)object).a(this, 0, 0);
                ((ba)object).a.a = false;
                ((ba)object).a.a(aj.a, false, false, (byte)1);
            }
            boolean bl3 = true;
            byte by2 = 2;
            object = this;
            ((az)object).a(by2, bl3, true);
        } else {
            this.e = false;
            this.D = 0;
            this.a((byte)2, false, bl2);
        }
        if (bi.b && bl2) {
            bi.a.a(this.b, (byte)2, new byte[]{by});
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a() {
        int n2;
        block185: {
            block189: {
                block203: {
                    byte by;
                    block202: {
                        block200: {
                            block201: {
                                block195: {
                                    boolean bl2;
                                    boolean bl3;
                                    block199: {
                                        block196: {
                                            block197: {
                                                ag ag2;
                                                az az2;
                                                int n3;
                                                block198: {
                                                    block191: {
                                                        boolean bl4;
                                                        block183: {
                                                            block193: {
                                                                int n4;
                                                                block194: {
                                                                    block192: {
                                                                        block190: {
                                                                            block188: {
                                                                                Object object;
                                                                                Object object2;
                                                                                block184: {
                                                                                    block187: {
                                                                                        block186: {
                                                                                            if (this.x) {
                                                                                                this.k = this.L == 0 ? (this.k -= c.a << 2) : (this.k -= this.L);
                                                                                                this.e += this.k;
                                                                                                if (this.e <= 0) {
                                                                                                    this.k = 0;
                                                                                                    this.e = 0;
                                                                                                    this.L = 0;
                                                                                                    this.x = false;
                                                                                                }
                                                                                                this.l = this.e / 10;
                                                                                            }
                                                                                            if (this.C) {
                                                                                                int n5;
                                                                                                object2 = this;
                                                                                                if (((az)object2).p == -1) {
                                                                                                    n5 = 0;
                                                                                                } else {
                                                                                                    n2 = ((az)object2).p - ((az)object2).P;
                                                                                                    if (((az)object2).P < 0) {
                                                                                                        ((az)object2).P = 0;
                                                                                                    }
                                                                                                    if (((az)object2).P - ((az)object2).p > 0) {
                                                                                                        if (((az)object2).E) {
                                                                                                            ((az)object2).z = ((az)object2).P > ((az)object2).o;
                                                                                                        } else if (((az)object2).P > ((az)object2).o) {
                                                                                                            ((az)object2).P = !((az)object2).z ? ((az)object2).o : ((az)object2).p;
                                                                                                        }
                                                                                                    }
                                                                                                    if (((az)object2).P > ((az)object2).o << 1) {
                                                                                                        ((az)object2).P = ((az)object2).o << 1;
                                                                                                    }
                                                                                                    if ((n3 = ((az)object2).P - ((az)object2).p) < 0) {
                                                                                                        if (Math.abs(n3) >= 10) {
                                                                                                            if (bi.a == object2) {
                                                                                                                w.a(200, 0);
                                                                                                            }
                                                                                                            if (ax.b((byte)(((az)object2).j ? 1 : 0), (byte)((az)object2).k) && ((az)object2).l() && ((az)object2).P > 0) {
                                                                                                                if (be.a.nextInt(2) == 0) {
                                                                                                                    be.a.a(be.g, 0);
                                                                                                                } else {
                                                                                                                    be.a.a(be.h, 0);
                                                                                                                }
                                                                                                                if (be.m && bi.aj != null && n2 >= ((az)object2).o / 4) {
                                                                                                                    ((az)object2).r = 8;
                                                                                                                    az az3 = object2;
                                                                                                                    object = az3;
                                                                                                                    object = object2;
                                                                                                                    new ae((i)new i((k)bi.aj), (int)(((ax)az3).f / 10), (int)(((ax)object).g / 10), (int)be.ad, (boolean)true).a.a(new byte[]{0, 0, 1, 1, 2, 3}, false, false, (byte)2);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        if (be.m && ((az)object2).P > 0 && bi.am != null) {
                                                                                                            az az4 = object2;
                                                                                                            object = az4;
                                                                                                            object = object2;
                                                                                                            object = new ba(bi.am, ((ax)az4).f / 10, ((ax)object).g / 10 - 8, 12, true, 1);
                                                                                                            ((ba)object).a.a(new byte[]{0, 1, 2, 3, 4, 5}, false, false, (byte)1);
                                                                                                        }
                                                                                                        if (((az)object2).b != ((az)object2).Q) {
                                                                                                            bi.b(n3, ((az)object2).Q);
                                                                                                            if (((az)object2).P <= 0) {
                                                                                                                if (bi.a != null && bi.e == 0 && ((az)object2).Q == bi.a.b) {
                                                                                                                    az az5 = object2;
                                                                                                                    bi.a.a((byte)0, bi.a.a[0] + (az5.d == 3 ? be.a.nextInt(5) + 3 : (az5.d == 9 ? be.a.nextInt(3) + 2 : (az5.d == 4 ? be.a.nextInt(8) + 12 : be.a.nextInt(6) + 7))), false);
                                                                                                                }
                                                                                                                bi.b(((az)object2).o / 2, ((az)object2).Q);
                                                                                                            }
                                                                                                        }
                                                                                                        ((az)object2).a = (byte)4;
                                                                                                    } else if (n3 > 0) {
                                                                                                        if (ax.b((byte)(((az)object2).j ? 1 : 0), (byte)((az)object2).k)) {
                                                                                                            be.a.a(be.q, 0);
                                                                                                        }
                                                                                                        if (((az)object2).D) {
                                                                                                            az az6 = object2;
                                                                                                            object = az6;
                                                                                                            object = object2;
                                                                                                            new ba(bi.X, ((ax)az6).f / 10, ((ax)object).g / 10, 10, true, 0).a((ax)object2, 0, 0);
                                                                                                            if (bi.F != null) {
                                                                                                                az az7 = object2;
                                                                                                                object = az7;
                                                                                                                object = object2;
                                                                                                                object = new ba(bi.F, ((ax)az7).f / 10, ((ax)object).g / 10, 2, false, 1);
                                                                                                                ((ba)object).a((ax)object2, 0, 0);
                                                                                                                ((ba)object).a.a = false;
                                                                                                                ((ba)object).a.a(aj.b, false, false, (byte)1);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    ((az)object2).p = ((az)object2).P;
                                                                                                    if (((az)object2).p <= ((az)object2).o) {
                                                                                                        ((az)object2).z = false;
                                                                                                    }
                                                                                                    if (((az)object2).p > 0) {
                                                                                                        ((az)object2).b(125);
                                                                                                        ((az)object2).B = true;
                                                                                                    } else {
                                                                                                        ((az)object2).B = false;
                                                                                                        ((az)object2).a(true);
                                                                                                    }
                                                                                                    if (bi.b || bi.c()) {
                                                                                                        if (((az)object2).p > 0) {
                                                                                                            if (bi.b) {
                                                                                                                bi.a.a(((az)object2).b, ((az)object2).p, ((az)object2).D, ((az)object2).E);
                                                                                                            }
                                                                                                        } else {
                                                                                                            ((az)object2).a((byte)((az)object2).Q, (byte)((az)object2).R, n2 >= ((az)object2).o / 2, ((az)object2).F);
                                                                                                        }
                                                                                                    }
                                                                                                    n5 = n3;
                                                                                                }
                                                                                                this.C = false;
                                                                                            }
                                                                                            if (this.e != 1 && this.e != 2) break block184;
                                                                                            if (this.b == null) break block185;
                                                                                            this.b.b();
                                                                                            if (this.d != 0) break block186;
                                                                                            if (!this.x && !this.b.a) {
                                                                                                if (this.b.b >= bi.L.g - 1) {
                                                                                                    this.e = 0;
                                                                                                    this.o = false;
                                                                                                    object2 = this;
                                                                                                    if (bi.M != null) {
                                                                                                        n2 = -(3 + be.a.nextInt(7));
                                                                                                        az az8 = object2;
                                                                                                        object = az8;
                                                                                                        object = object2;
                                                                                                        object = new c(bi.M, 0, -1, -1, ((ax)az8).f / 10 - 5, ((ax)object).g / 10 + 5, 300, 70, 15, true, true, false);
                                                                                                        new c(bi.M, 0, -1, -1, ((ax)az8).f / 10 - 5, ((ax)object).g / 10 + 5, 300, 70, 15, true, true, false).b = be.ac;
                                                                                                        ((c)object).a(n2 * 10, 0, be.a.nextInt(5) * 10);
                                                                                                        bi.a.a((c)object, false);
                                                                                                        n2 = 3 + be.a.nextInt(7);
                                                                                                        Object object3 = object2;
                                                                                                        object = object3;
                                                                                                        object = object2;
                                                                                                        object = new c(bi.M, 1, -1, -1, ((ax)object3).f / 10 + 5, ((ax)object).g / 10 + 5, 300, 70, 15, true, true, false);
                                                                                                        new c(bi.M, 1, -1, -1, ((ax)object3).f / 10 + 5, ((ax)object).g / 10 + 5, 300, 70, 15, true, true, false).b = be.ac;
                                                                                                        ((c)object).a(n2 * 10, 0, be.a.nextInt(5) * 10);
                                                                                                        bi.a.a((c)object, true);
                                                                                                        n2 = -(10 + be.a.nextInt(15));
                                                                                                        n3 = be.a.nextInt(10) - be.a.nextInt(10);
                                                                                                        Object object4 = object2;
                                                                                                        object = object4;
                                                                                                        object = object2;
                                                                                                        object = new c(bi.M, 2, -1, -1, ((ax)object4).f / 10 - 5, ((ax)object).g / 10 - 7, 50, 70, 15, true, true, false);
                                                                                                        new c(bi.M, 2, -1, -1, ((ax)object4).f / 10 - 5, ((ax)object).g / 10 - 7, 50, 70, 15, true, true, false).b = be.ac;
                                                                                                        ((c)object).a(n2 * 10, n3 * 10, be.a.nextInt(4) * 10);
                                                                                                        bi.a.a((c)object, false);
                                                                                                        n2 = be.a.nextInt(20) - be.a.nextInt(20);
                                                                                                        n3 = be.a.nextInt(10) - be.a.nextInt(10);
                                                                                                        Object object5 = object2;
                                                                                                        object = object5;
                                                                                                        object = object2;
                                                                                                        object = new c(bi.M, 3, -1, -1, ((ax)object5).f / 10, ((ax)object).g / 10 - 5, 50, 70, 15, true, true, false);
                                                                                                        new c(bi.M, 3, -1, -1, ((ax)object5).f / 10, ((ax)object).g / 10 - 5, 50, 70, 15, true, true, false).b = be.ac;
                                                                                                        ((c)object).a(n2 * 10, n3 * 10, be.a.nextInt(4) * 10);
                                                                                                        bi.a.a((c)object, true);
                                                                                                        n2 = 10 + be.a.nextInt(15);
                                                                                                        n3 = be.a.nextInt(10) - be.a.nextInt(10);
                                                                                                        Object object6 = object2;
                                                                                                        object = object6;
                                                                                                        object = object2;
                                                                                                        object = new c(bi.M, 4, -1, -1, ((ax)object6).f / 10 + 5, ((ax)object).g / 10 - 7, 50, 70, 15, true, true, false);
                                                                                                        new c(bi.M, 4, -1, -1, ((ax)object6).f / 10 + 5, ((ax)object).g / 10 - 7, 50, 70, 15, true, true, false).b = be.ac;
                                                                                                        ((c)object).a(n2 * 10, n3 * 10, be.a.nextInt(4) * 10);
                                                                                                        bi.a.a((c)object, true);
                                                                                                    }
                                                                                                    if (ax.b((byte)(((az)object2).j ? 1 : 0), (byte)((az)object2).k)) {
                                                                                                        be.a.a(be.n, 0);
                                                                                                    }
                                                                                                    if (!bi.b && !bi.c() && bi.a == this) {
                                                                                                        bi.a.f();
                                                                                                    }
                                                                                                    break block185;
                                                                                                } else {
                                                                                                    this.b.a(new byte[]{1, 1, 2}, false, false, (byte)0);
                                                                                                    if (bi.a == this) {
                                                                                                        bi.a(20, 20);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            break block185;
                                                                                        }
                                                                                        if (!this.k() || this.b.a) break block185;
                                                                                        if (this.b.b < bi.aK.g - 1) break block187;
                                                                                        if (this.e == 2) {
                                                                                            this.b.a(d, false, false, (byte)1);
                                                                                            break block185;
                                                                                        } else {
                                                                                            this.e = 0;
                                                                                            this.o = false;
                                                                                            if (bi.aL != null) {
                                                                                                az az9 = this;
                                                                                                object = az9;
                                                                                                object = this;
                                                                                                new ae(bi.aL, 0, ((ax)az9).f / 10, ((ax)object).g / 10, be.ac);
                                                                                            }
                                                                                            if (!bi.b && !bi.c() && bi.a == this) {
                                                                                                bi.a.f();
                                                                                            }
                                                                                        }
                                                                                        break block185;
                                                                                    }
                                                                                    if (this.e == 2) {
                                                                                        if (bi.a - this.b >= 20L) {
                                                                                            this.a(this.s, this.t, false);
                                                                                        }
                                                                                        break block185;
                                                                                    } else {
                                                                                        this.b.a(this.r ? c : b, false, false, (byte)1);
                                                                                        this.r = false;
                                                                                    }
                                                                                    break block185;
                                                                                }
                                                                                if (this.e != 0) break block185;
                                                                                if (bi.a != null && bi.a.e == 0 && az.b((byte)(this.j ? 1 : 0), (byte)this.k)) {
                                                                                    this.q = true;
                                                                                }
                                                                                if (this.l > 0) {
                                                                                    this.l = (byte)(this.l / 2);
                                                                                    if (this.l < 2) {
                                                                                        this.l = 0;
                                                                                    }
                                                                                }
                                                                                if (this.f != 3) {
                                                                                    this.q = 0;
                                                                                    if (this.u) {
                                                                                        this.u = false;
                                                                                    }
                                                                                }
                                                                                if (this.i) {
                                                                                    this.z = (byte)(this.z - 1);
                                                                                    if (this.z <= 0) {
                                                                                        this.i = false;
                                                                                    }
                                                                                }
                                                                                if ((bi.b || bi.c()) && this != bi.a && this.a != null && !this.o) {
                                                                                    this.a.c();
                                                                                }
                                                                                if ((bi.b || bi.c()) && !this.i() && bi.a() == 2 && bi.a != null && bi.b != null) {
                                                                                    if (bi.a.a == null && this.j == bi.a.j && this.k == bi.a.k) {
                                                                                        bi.a.a(this);
                                                                                    }
                                                                                    if (bi.b.a == null && this.j == bi.b.j && this.k == bi.b.k) {
                                                                                        bi.b.a(this);
                                                                                    }
                                                                                }
                                                                                if (this.a != null && this.a.a) {
                                                                                    this.a = null;
                                                                                }
                                                                                if (this.b != null && this.b.a) {
                                                                                    this.b = null;
                                                                                }
                                                                                if (this.u && bi.a % 2L == 0L) {
                                                                                    az az10 = this;
                                                                                    object = az10;
                                                                                    object = this;
                                                                                    object2 = new ba(bi.Z, ((ax)az10).f / 10 + (be.a.nextInt(15) - be.a.nextInt(15)), ((ax)object).g / 10 + (be.a.nextInt(15) - be.a.nextInt(15)), 2, false, 0);
                                                                                    new ba(bi.Z, ((ax)az10).f / 10 + (be.a.nextInt(15) - be.a.nextInt(15)), ((ax)object).g / 10 + (be.a.nextInt(15) - be.a.nextInt(15)), 2, false, 0).a.b = (byte)(10 + be.a.nextInt(5));
                                                                                    ((ba)object2).c = this.e;
                                                                                }
                                                                                if (bi.b || bi.c()) {
                                                                                    if (this.k) {
                                                                                        if (bi.a - this.c >= 0L) {
                                                                                            this.a((byte)0, new byte[]{-1});
                                                                                            if (bi.b) {
                                                                                                bi.a.a(this.b, (byte)0, new byte[]{-1});
                                                                                            }
                                                                                            this.c = bi.a + 100L;
                                                                                        }
                                                                                    } else if (!this.l && bi.a - this.c >= 0L) {
                                                                                        this.l = true;
                                                                                        this.c = 0L;
                                                                                    }
                                                                                    if (this.c && bi.a % 25L == 0L) {
                                                                                        int n6 = this.r;
                                                                                        if (this.z <= n6) {
                                                                                            n6 = this.z;
                                                                                        } else {
                                                                                            this.z -= n6;
                                                                                        }
                                                                                        if (!this.s) {
                                                                                            this.a(n6, this.B, this.A, false);
                                                                                        }
                                                                                        if (this.z <= n6) {
                                                                                            this.a(0, 0, 0, false, false, true);
                                                                                        }
                                                                                    }
                                                                                    if (this.d) {
                                                                                        --this.C;
                                                                                        if (this.C == 0) {
                                                                                            this.b((byte)-1, true);
                                                                                        } else {
                                                                                            az[] azArray;
                                                                                            byte by2;
                                                                                            byte by3 = by2 = this.f == 2 || this.d == 2 && this.f == 1 ? (byte)1 : 0;
                                                                                            if (a != null && by2 != 0 && ax.a((byte)(n2 = (int)b.a(this.g, (byte)(this.j ? 1 : 0))), by2 = b.b(this.g, (byte)this.k)) && a[n2][by2] != 0 && (azArray = az.a((byte)n2, by2, 2, this)) != null) {
                                                                                                for (int n7 = 0; n7 < azArray.length; n7 = (int)((byte)(n7 + 1))) {
                                                                                                    int n8;
                                                                                                    if (azArray[n7] == this || azArray[n7].d == 2 || azArray[n7].d == 4 || this.d == 2 && this.a != null && !this.a.c && azArray[n7].c != 0 || azArray[n7].f != 0 && azArray[n7].f != 2 && azArray[n7].f != 1) continue;
                                                                                                    azArray[n7].a((byte)n2, by2, this.g, (byte)6, true, false, true, (byte)0, this.b, (byte)3, (byte)1);
                                                                                                    if (azArray[n7].f != 3) {
                                                                                                        azArray[n7].a((byte)n2, by2, b.c(this.g), (byte)6, true, false, true, (byte)0, this.b, (byte)3, (byte)1);
                                                                                                    }
                                                                                                    if ((n8 = azArray[n7].o / 2 + this.e()) < 50) {
                                                                                                        n8 = 50;
                                                                                                    }
                                                                                                    if (azArray[n7].f == 3) {
                                                                                                        azArray[n7].J = n8;
                                                                                                        continue;
                                                                                                    }
                                                                                                    azArray[n7].a(n8, (int)this.b, -1, false);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (this.e) {
                                                                                        --this.D;
                                                                                        if (this.D <= 0) {
                                                                                            this.d((byte)-1, true);
                                                                                        }
                                                                                    }
                                                                                    if (this.f) {
                                                                                        --this.E;
                                                                                        if (this.E <= 0) {
                                                                                            this.c((byte)-1, true);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (this.f != 0) break block188;
                                                                                if (this.A != -1) {
                                                                                    this.f = 1;
                                                                                    this.b(this.A);
                                                                                    this.g = this.A;
                                                                                    this.A = (byte)-1;
                                                                                }
                                                                                break block189;
                                                                            }
                                                                            if (this.f != 1) break block190;
                                                                            if (!this.a.a) {
                                                                                this.f = 0;
                                                                                if (this.B != 0) {
                                                                                    if (this.b != null) {
                                                                                        this.b.c();
                                                                                        this.b = null;
                                                                                    }
                                                                                    switch (this.B) {
                                                                                        case 1: {
                                                                                            if (this.g != 0) break;
                                                                                            if (this.d == 0) {
                                                                                                if (bi.ad == null || this.e) break;
                                                                                                this.b = new ba(bi.ad, 0, 0, 4, false, 2);
                                                                                                this.b.a(this, 0, -4);
                                                                                                this.b.b = true;
                                                                                                break;
                                                                                            }
                                                                                            if (this.d != 1 || bi.aQ == null || this.e) break;
                                                                                            this.b = new ba(bi.aQ, 0, 0, 4, false, 2);
                                                                                            this.b.a(this, 0, -1);
                                                                                            this.b.b = true;
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    this.B = 0;
                                                                                }
                                                                            }
                                                                            break block189;
                                                                        }
                                                                        if (this.f != 2 && this.f != 3) break block189;
                                                                        if (!this.a.a) {
                                                                            byte by4 = this.n;
                                                                            n2 = 0;
                                                                            if (this.f == 3 && !this.g) {
                                                                                n2 = 1;
                                                                                by4 = 2;
                                                                            }
                                                                            if (this.f == 2 || n2 != 0) {
                                                                                switch (this.g) {
                                                                                    case 0: {
                                                                                        this.a.a(b[this.m], true, n2 != 0, by4);
                                                                                        break;
                                                                                    }
                                                                                    case 1: {
                                                                                        this.a.a(c[this.m], true, n2 != 0, by4);
                                                                                        break;
                                                                                    }
                                                                                    case 2: {
                                                                                        this.a.a(d[this.m], true, n2 != 0, by4);
                                                                                        break;
                                                                                    }
                                                                                    case 3: {
                                                                                        this.a.a(e[this.m], true, n2 != 0, by4);
                                                                                    }
                                                                                }
                                                                            } else if (this.f == 3 && this.w) {
                                                                                this.a.a(null, (byte)0, (byte)0, (byte)11, (byte)11, true, be.a.nextInt(2) == 0, (byte)0);
                                                                            } else if (this.f == 3 && this.d == 9) {
                                                                                switch (this.g) {
                                                                                    case 0: {
                                                                                        this.a.a(null, (byte)6, (byte)0, (byte)6, (byte)1, true, false, (byte)0);
                                                                                        break;
                                                                                    }
                                                                                    case 1: {
                                                                                        this.a.a(null, (byte)7, (byte)0, (byte)7, (byte)1, true, false, (byte)0);
                                                                                        break;
                                                                                    }
                                                                                    case 2: {
                                                                                        this.a.a(null, (byte)8, (byte)0, (byte)8, (byte)1, true, false, (byte)0);
                                                                                        break;
                                                                                    }
                                                                                    case 3: {
                                                                                        this.a.a(null, (byte)9, (byte)0, (byte)9, (byte)1, true, false, (byte)0);
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (!this.f()) break block191;
                                                                        if (this.f == 2) {
                                                                            this.a((int)bi.a((byte)(this.j ? 1 : 0), (byte)this.k));
                                                                            if (bi.a == this) {
                                                                                be.a.a(be.u, 0);
                                                                            }
                                                                        }
                                                                        if (this.i) {
                                                                            this.i = false;
                                                                        }
                                                                        if (this.f == 3 && this.g) {
                                                                            this.i = true;
                                                                            this.z = (byte)25;
                                                                        }
                                                                        if (this.a != null) {
                                                                            this.a.b = true;
                                                                        }
                                                                        if (!(bi.a != this && this.a == null || this.i() || br.a == null || br.a[this.j][this.k] == 1)) {
                                                                            this.a(false, (byte)(this.j ? 1 : 0), (byte)this.k, false, true);
                                                                        }
                                                                        if (this.f == 3 || !be.m) break block191;
                                                                        if (this.r != 0) break block192;
                                                                        n2 = this.k;
                                                                        n4 = this.j;
                                                                        if (bi.g == null) break block193;
                                                                        break block194;
                                                                    }
                                                                    if (bi.ao != null) {
                                                                        byte by5 = -1;
                                                                        if (this.g == 2) {
                                                                            by5 = 4;
                                                                        } else if (this.g == 0) {
                                                                            by5 = 0;
                                                                        } else if (this.g == 1) {
                                                                            by5 = 2;
                                                                        } else if (this.g == 3) {
                                                                            by5 = 6;
                                                                        }
                                                                        if (by5 >= 0) {
                                                                            if (this.r < 5) {
                                                                                by5 = (byte)(by5 + 8);
                                                                            }
                                                                            --this.r;
                                                                            az az11 = this;
                                                                            az az12 = az11;
                                                                            az12 = this;
                                                                            new ae((i)new i((k)bi.ao), (int)(((ax)az11).f / 10 - 1 + be.a.nextInt((int)3) - 8), (int)(((ax)az12).g / 10 + 10 + be.a.nextInt((int)5)), (int)be.ac, (boolean)false).a.a(new byte[]{by5}, false, false, (byte)1);
                                                                            by5 = (byte)(by5 + 1);
                                                                            az az13 = this;
                                                                            az12 = az13;
                                                                            az12 = this;
                                                                            new ae((i)new i((k)bi.ao), (int)(((ax)az13).f / 10 - 1 + be.a.nextInt((int)3) + 8), (int)(((ax)az12).g / 10 + 4 + be.a.nextInt((int)5)), (int)be.ac, (boolean)false).a.a(new byte[]{by5}, false, false, (byte)1);
                                                                        }
                                                                    }
                                                                    break block191;
                                                                }
                                                                for (int i2 = 0; i2 < bi.g.size(); ++i2) {
                                                                    ae ae2 = (ae)bi.g.elementAt(i2);
                                                                    if (!ae2.a || ae2.a / 30 != n4 || ae2.b / 30 != n2) continue;
                                                                    bl4 = true;
                                                                    break block183;
                                                                }
                                                            }
                                                            bl4 = false;
                                                        }
                                                        if (bl4) {
                                                            this.r = 8;
                                                        }
                                                    }
                                                    if (!bi.b && !bi.c() || !this.i || this.e / 10 > 2 || br.a == null || !az.a((byte)(this.j ? 1 : 0), (byte)this.k) || br.a[this.j][this.k] != 1) break block195;
                                                    this.i = false;
                                                    n3 = this.k;
                                                    n2 = this.j ? 1 : 0;
                                                    az2 = this;
                                                    ag2 = ag.a((byte)n2, (byte)n3);
                                                    bl3 = true;
                                                    if (ag2 == null) break block196;
                                                    if (ag2.c != 2) break block197;
                                                    br br2 = br.a((byte)n2, (byte)n3);
                                                    if (br2 == null || br2.a != 1) break block198;
                                                    br2.a.a(false, false, (byte)2);
                                                    if (!bi.c()) break block198;
                                                    ++az2.q;
                                                    if (az2.q <= 7) break block198;
                                                    az2.a(0, -1, -1, false, false);
                                                    bl2 = false;
                                                    break block195;
                                                }
                                                if (bi.b || bi.c()) {
                                                    az2.a((byte)n2, (byte)n3, ag2.d, ag2.e, true, false, true, (byte)0, (byte)-1, (byte)1, (byte)0);
                                                }
                                                break block199;
                                            }
                                            bl3 = false;
                                            break block199;
                                        }
                                        bl3 = false;
                                    }
                                    bl2 = bl3;
                                }
                                if (this.f != 2) break block200;
                                if (this.F >= this.G) break block201;
                                this.F += this.G / 10;
                                if (this.F < this.G) break block202;
                                break block200;
                            }
                            if (this.F <= this.G) break block202;
                            this.F -= this.G / 10;
                            if (this.F > this.G) break block202;
                        }
                        this.F = this.G;
                    }
                    byte by6 = this.g;
                    if (this.f == 3) {
                        by6 = this.w;
                    }
                    switch (by6) {
                        case 0: {
                            this.h = false;
                            this.i = this.F;
                            break;
                        }
                        case 1: {
                            this.h = -this.F;
                            this.i = false;
                            break;
                        }
                        case 2: {
                            this.h = false;
                            this.i = -this.F;
                            break;
                        }
                        case 3: {
                            this.h = this.F;
                            this.i = false;
                            break;
                        }
                    }
                    this.H += this.F;
                    if (this.H <= 300) break block189;
                    if (this.h) {
                        this.h = false;
                    }
                    if (this.f == 3) {
                        this.x = (byte)(this.x - 1);
                        this.v = this.x <= 0;
                    }
                    if (!this.v) {
                        boolean bl5 = this.v = !this.a((byte)(this.j ? 1 : 0), (byte)this.k, by6);
                    }
                    if (this.f == 3 && this.x > 0) {
                        if (this.g) {
                            this.v = false;
                        } else if (this.v) {
                            n2 = b.a(this.w, (byte)(this.j ? 1 : 0));
                            ag ag3 = ag.a((byte)n2, by6 = b.b(this.w, (byte)this.k));
                            if (ag3 != null && ag3.c == 6) {
                                this.v = false;
                            }
                            if (this.v && (bi.b || bi.c()) && ax.a((byte)n2, by6) && bi.a[n2][by6].a != null && this.y != 0) {
                                this.J = 15;
                                this.a(this.y);
                                this.y = 0;
                            }
                        }
                    }
                    if ((this.f == 2 || this.f == 3 && !this.g) && br.a != null && az.a(by6 = b.a((byte)(n2 = this.f == 3 ? this.w : this.g), (byte)(this.j ? 1 : 0)), by = b.b((byte)n2, (byte)this.k)) && br.a[by6][by] == 1) {
                        boolean bl6 = true;
                        if (!bi.b && !bi.c()) {
                            if (bi.a != this || this.o) {
                                bl6 = false;
                            }
                            if (bl6) {
                                bi.a.b(this.b, (byte)(this.j ? 1 : 0), (byte)this.k);
                            }
                        } else if ((bi.b || bi.c()) && !this.o) {
                            bl6 = false;
                            if (bi.a == this || this.a != null) {
                                bl6 = true;
                            }
                        }
                        if (this.f == 2 && this.v) {
                            bl6 = false;
                        }
                        if (bl6 && br.a(by6, by) != null) {
                            this.a(false, by6, by, false, true);
                        }
                    }
                    if (this.u != -1 && this.j == this.u && this.k == this.v) {
                        this.v = (byte)-1;
                        this.u = (byte)-1;
                        this.v = true;
                    }
                    if (this.f == 2 && this.o && !this.v) {
                        if (bi.a == this) {
                            bi.a.d();
                        }
                        this.v = true;
                    }
                    if ((bi.b || bi.c()) && this.C > 0) {
                        this.v = true;
                    }
                    if (this.j && !this.v) {
                        this.j = false;
                    }
                    if (!this.v) break block203;
                    this.d();
                    if (this.C > 0) {
                        this.g();
                        break block189;
                    } else if (!(bi.c() || bi.a != this && this.a == null)) {
                        bi.a.b(this.b, (byte)(this.j ? 1 : 0), (byte)this.k);
                    }
                    break block189;
                }
                this.s += be.a[this.g];
                this.t += be.b[this.g];
                this.H -= 300;
                if (this.f == 2 || this.f == 3 && !this.g) {
                    this.f();
                }
            }
            super.a();
            this.a.b();
        }
        az az14 = this;
        az14.c.b();
        az14.d.b();
        az14.e.b();
        if (bi.a % 2L == 0L) {
            for (n2 = 0; n2 < az14.e.length; ++n2) {
                if (az14.e[n2] == -1) continue;
                if (az14.f[n2] > az14.e[n2]) {
                    int n9 = n2;
                    az14.f[n9] = (byte)(az14.f[n9] - 1);
                }
                if (az14.f[n2] < az14.e[n2]) {
                    int n10 = n2;
                    az14.f[n10] = (byte)(az14.f[n10] + 1);
                }
                if (az14.f[n2] != az14.e[n2]) continue;
                az14.e[n2] = -1;
            }
        }
        az az15 = az14;
        n2 = ((ax)az15).f / 10 - az14.N;
        az15 = az14;
        int n11 = ((ax)az15).g / 10 - az14.O - 30 - az14.l;
        if (Math.abs(n2) < 3) {
            az15 = az14;
            az14.N = ((ax)az15).f / 10;
        } else {
            az14.N += n2 / 3;
        }
        if (Math.abs(n11) < 3) {
            az15 = az14;
            az14.O = ((ax)az15).g / 10 - 30 - az14.l;
        } else {
            az14.O += n11 / 3;
        }
        if (!az14.A) return;
        if (bi.a - az14.f >= 0L) {
            if (az14.c.a) return;
            if (az14.c.b != 0) {
                az14.A = false;
                return;
            }
            az14.c.a((byte)7, (byte)3);
            az14.d.a((byte)7, (byte)3);
            az14.e.a((byte)7, (byte)3);
        } else {
            if (az14.c.b != 0 || !az14.B) return;
            az14.B = false;
            az14.a(true);
            return;
        }
        for (n2 = 0; n2 < az14.e.length; ++n2) {
            az14.e[n2] = az14.g[n2] == 2 ? 7 : 15;
        }
    }

    public final void a(Graphics graphics) {
        az az2;
        int n2;
        if (!this.e || this.e && bi.a == this) {
            k k2 = bi.B;
            if (this.d == 2) {
                k2 = bi.D;
            }
            if (this.d == 3) {
                k2 = bi.C;
            }
            if (k2 != null) {
                n2 = this.l / 20;
                if (n2 > 3) {
                    n2 = 3;
                }
                if (this.e) {
                    n2 = 3;
                }
                k2.a = n2;
                az az3 = this;
                az2 = az3;
                az2 = this;
                k2.a(((ax)az3).f / 10 - bi.j - k2.c / 2, ((ax)az2).g / 10 + 7 - k2.d / 2 - bi.k);
                k2.a(graphics);
            }
        }
        if (this.e == 0) {
            byte by = 0;
            n2 = 0;
            if (this.l != 0) {
                switch (this.g) {
                    case 0: {
                        n2 = -this.l;
                        break;
                    }
                    case 1: {
                        by = this.l;
                        break;
                    }
                    case 2: {
                        n2 = this.l;
                        break;
                    }
                    case 3: {
                        by = -this.l;
                    }
                }
            }
            if (this.j() && this.d && bi.E != null && this.l < 20) {
                bi.E.a = 0;
                az az4 = this;
                az2 = az4;
                az2 = this;
                bi.E.a(((ax)az4).f / 10 - bi.j - bi.E.c / 2, ((ax)az2).g / 10 - bi.E.d / 2 + 5 - bi.k);
                bi.E.a(graphics);
            }
            if (!this.e || this.e && bi.a == this) {
                if (!this.e) {
                    az az5 = this;
                    az2 = az5;
                    az2 = this;
                    this.a.a(graphics, ((ax)az5).f / 10 - bi.j + by, ((ax)az2).g / 10 - bi.k - this.l + n2);
                }
                if (this.j()) {
                    if (this.b != null && this.b.b) {
                        this.b.a(graphics);
                    }
                    if (this.d == 0 && bi.d != null && this.p < 2 * this.o / 3) {
                        bi.d.a(graphics, this);
                        if (this.p < this.o / 2) {
                            bi.e.a(graphics, this);
                        }
                    }
                    if (!this.e && this.b != null) {
                        this.b.a(graphics, this);
                    }
                    if (this.a != null) {
                        this.a.a(graphics, this);
                    }
                }
            }
            return;
        }
        if ((this.e == 1 || this.e == 2) && this.b != null) {
            az az6 = this;
            az2 = az6;
            az2 = this;
            this.b.a(graphics, ((ax)az6).f / 10 - bi.j, ((ax)az2).g / 10 - bi.k - this.l);
        }
    }

    public final void b(Graphics object) {
        if (!bi.c() && this.d == 0 && this.e == 0 && bi.a - this.d <= this.e && !this.A) {
            this.b(5);
        }
        if (this.A && this.e == 0 && this.g != null) {
            int n2;
            int n3 = 0;
            for (n2 = 0; n2 < this.g.length && this.g[n2] != -1; n2 = (int)((byte)(n2 + 1))) {
                n3 = (byte)(n3 + 1);
            }
            int n4 = (n3 - 2) * this.d.a;
            this.c.a((Graphics)object, this.N - bi.j + 1 - n4 / 2 - this.c.a / 2 - 1, this.O - bi.k);
            for (n2 = 0; n2 < n3 - 2; n2 = (int)((byte)(n2 + 1))) {
                this.d.a((Graphics)object, this.N - bi.j + 1 - n4 / 2 + this.d.a / 2 + n2 * this.d.a, this.O - bi.k);
            }
            this.e.a((Graphics)object, this.N - bi.j + 1 + n4 / 2 + this.c.a / 2, this.O - bi.k);
            if (n3 > 0) {
                for (n2 = 0; n2 < this.g.length; n2 = (int)((byte)(n2 + 1))) {
                    if (this.f[n2] == -1 || this.g[n2] != 1 && this.g[n2] != 2) continue;
                    k k2 = n2 >= 3 ? bi.S : bi.Q;
                    k2.a = this.f[n2];
                    k2.a(this.N + 1 - bi.j - n3 * this.d.a / 2 + n2 * 6, this.O - bi.k - k2.d / 2);
                    k2.a((Graphics)object);
                }
            }
        }
        if (bi.a.m != 0) {
            object.setColor(0xFFFFFF);
            Graphics graphics = object;
            az az2 = this;
            object = az2;
            object = this;
            graphics.drawString("take=" + (this.a == null ? "-" : "" + this.a.d), ((ax)az2).f / 10 - bi.j, object.g / 10 - bi.k - 50, 17);
        }
    }

    public final int c() {
        if (be.a()) {
            if (this.c == 0) {
                return 7;
            }
            return 2;
        }
        return this.c % 9;
    }

    private void a(byte by, boolean bl2, boolean bl3) {
        if (this.d == 6) {
            this.a = null;
            this.b = bi.g;
            return;
        }
        if (this.d == 7) {
            this.a = null;
            this.b = bi.h;
            return;
        }
        if (this.d == 5) {
            this.a = null;
            this.b = bi.i;
            return;
        }
        if (by == 0) {
            this.a = null;
            this.b = null;
            return;
        }
        if (by == 1) {
            if (bl2) {
                if (this.e) {
                    return;
                }
                this.a = bi.a;
            } else {
                if (bl3) {
                    this.a = null;
                }
                if (this.e) {
                    by = (byte)2;
                    bl2 = true;
                }
                if (this.c && this.t) {
                    by = (byte)3;
                    bl2 = true;
                }
            }
        }
        if (by == 2) {
            if (bl2) {
                if (this.d) {
                    return;
                }
                this.a = bi.b;
            } else {
                if (bl3) {
                    this.a = null;
                }
                if (this.c && this.t) {
                    by = (byte)3;
                    bl2 = true;
                }
            }
        }
        if (by == 5) {
            if (bl2) {
                if (this.d || this.e) {
                    return;
                }
                this.a = bi.f;
            } else {
                if (bl3) {
                    this.a = null;
                }
                if (this.c && this.t) {
                    by = (byte)3;
                    bl2 = true;
                }
            }
        }
        if (by == 3) {
            if (bl2) {
                if (this.a != null) {
                    return;
                }
                this.a = bi.c;
                return;
            }
            if (this.a == bi.c) {
                this.a = null;
            }
        }
    }

    public final void a(String string) {
        this.a = be.a(string);
        this.b = be.a(string, be.c - 80, be.a);
    }

    public final String a() {
        return "^" + this.c() + "~ ";
    }

    public final int a(int n2) {
        if (n2 == 10) {
            return 3 + this.c[8];
        }
        if (n2 == 0 || n2 == 1) {
            return 3 + this.c[1];
        }
        if (n2 == 11) {
            return 3 + this.c[7];
        }
        if (n2 == 12) {
            return 3;
        }
        if (n2 == 13) {
            return 3;
        }
        return -1;
    }

    public final int d() {
        if (this.d == 0) {
            return 90 + 15 * this.c[0];
        }
        if (this.d == 1) {
            return 90;
        }
        if (this.d == 3) {
            return 50;
        }
        if (this.d == 2) {
            return -1;
        }
        if (this.d == 4) {
            return 240;
        }
        if (this.d == 5) {
            return 60;
        }
        if (this.d == 6) {
            return 120;
        }
        if (this.d == 7) {
            return 90;
        }
        if (this.d == 8) {
            return 90;
        }
        if (this.d == 9) {
            return 30;
        }
        return -1;
    }

    public static int a(az az2, int n2) {
        int n3 = 0;
        if (n2 == 0 || n2 == 1) {
            n3 = 90;
            if (az2 != null) {
                n3 = 90 + 18 * az2.c[1];
            }
            if (n2 == 1) {
                n3 = n3 * 3 >> 1;
            }
        } else if (n2 == 3 || n2 == 4) {
            n3 = 30;
            if (az2 != null) {
                n3 = 30 + 6 * az2.c[3];
            }
            if (n2 == 4) {
                n3 = n3 * 3 >> 1;
            }
        } else if (n2 == 5 || n2 == 6) {
            n3 = 60;
            if (az2 != null) {
                n3 = 60 + 12 * az2.c[4];
            }
            if (n2 == 6) {
                n3 = n3 * 3 >> 1;
            }
        } else if (n2 == 2) {
            n3 = 15;
            if (az2 != null) {
                n3 = 15 + 5 * az2.c[2];
            }
        } else if (n2 == 11) {
            n3 = 60;
            if (az2 != null) {
                n3 = 60 + 12 * az2.c[7];
            }
        } else if (n2 == 9) {
            n3 = 90;
            if (az2 != null) {
                n3 = 90 + 18 * az2.c[6];
            }
        } else if (n2 == 7 || n2 == 8) {
            n3 = 90;
            if (az2 != null) {
                n3 = 90 + 18 * az2.c[5];
            }
            if (n2 == 8) {
                n3 = n3 * 3 >> 1;
            }
        } else if (n2 == 12) {
            n3 = 90;
        } else if (n2 == 13) {
            n3 = 60;
        }
        return n3;
    }

    public static int a(az az2) {
        int n2 = 3;
        if (az2 != null) {
            n2 = 3 + az2.c[7];
        }
        return n2;
    }

    public static int b(az az2, int n2) {
        if (n2 == 2) {
            n2 = 5;
            if (az2 != null) {
                n2 = 5 + az2.c[2];
            }
            return n2;
        }
        return 0;
    }

    private int e() {
        try {
            return 0 + 15 * this.c[9];
        }
        catch (Exception exception) {
            return 0;
        }
    }

    static {
        u = 40;
        v = 20;
        w = 30;
        x = 80;
        y = 3;
        a = new byte[]{0, 3, 6, 9};
        b = new byte[][]{{12, 13, 14, 15, 16}, {12, 13, 14, 15}, {0, 1, 2, 3, 4, 5}};
        c = new byte[][]{{17, 18, 19, 20, 21}, {16, 17, 18, 19}, {0, 1, 2, 3, 4, 5}};
        d = new byte[][]{{22, 23, 24, 25, 26}, {20, 21, 22, 23}, {0, 1, 2, 3, 4, 5}};
        e = new byte[][]{{27, 28, 29, 30, 31}, {24, 25, 26, 27}, {0, 1, 2, 3, 4, 5}};
        byte[] byArray = new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        b = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8};
        c = new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8};
        d = new byte[]{8, 7, 6, 5, 4, 3, 2, 1, 0};
        q = 0;
        c = 0;
        e = new int[]{-1, -1, -1, -1, -1, -1};
    }
}

