/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class b {
    public static boolean a;
    private static String[] a;
    private az a;
    private long a;
    private boolean e;
    private long b;
    public boolean b;
    private boolean f;
    private byte f;
    public byte a;
    private byte g;
    private boolean g;
    private byte h;
    private short a;
    private byte i;
    private byte j;
    private byte k;
    private static byte l;
    private byte m;
    private byte n;
    private byte o;
    private byte p;
    private byte q;
    private static byte r;
    private static byte s;
    private static byte t;
    private static byte u;
    private static byte v;
    private static byte w;
    private static byte x;
    private int a;
    private boolean h;
    public boolean c;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private az b;
    private byte y;
    private byte z;
    private boolean n;
    private long c;
    private short b;
    public static int[] a;
    public static short[][] a;
    public static short[][] b;
    private static ag a;
    private static ag b;
    public static byte b;
    public static byte c;
    public static byte d;
    public static byte e;
    private int b;
    private int c;
    private short[][] c;
    public boolean d;
    private int d = -1;
    private static boolean o;

    public b(az object, byte by) {
        this.a = object;
        this.a = by;
        this.a.a = "";
        this.a.b = "";
        this.g = (byte)8;
        if (!bi.c()) {
            byte by2;
            object = a[be.a.nextInt(a.length)];
            while (true) {
                boolean bl2 = true;
                for (by = 0; by < bi.a.size(); by = (byte)(by + 1)) {
                    if (!((az)bi.a.elementAt((int)by)).a.startsWith((String)object)) continue;
                    bl2 = false;
                }
                if (bl2) break;
                object = a[be.a.nextInt(a.length)];
            }
            this.a.a = object;
            this.a.a = this.a.a + ((by2 = this.a) > 3 && by2 < 7 ? "^25~" : (by2 > 6 ? "^26~" : "^24~"));
            this.a.a(this.a.a);
            b.b(this.a);
        }
        if (this.b() || bi.c()) {
            object = this;
            this.b = (short)25;
            if (((b)object).a.d == 1) {
                b.b(((b)object).a);
                ((b)object).a.m = 12;
            }
            if (((b)object).a.d == 3) {
                ((b)object).b = (short)50;
            }
            if (((b)object).a.d == 4) {
                ((b)object).b = (short)25;
            }
            if (((b)object).a.d == 7) {
                b.b(((b)object).a);
                ((b)object).a.n = 13;
            }
            if (((b)object).a.d == 6) {
                ((b)object).b = (short)100;
            }
            if (((b)object).a.d == 9) {
                ((b)object).b = (short)50;
            }
            ((b)object).a.o = ((b)object).a.d();
        }
        this.a();
        a = true;
    }

    public static byte a(byte by, byte by2) {
        byte by3 = by2;
        switch (by) {
            case 1: {
                by3 = (byte)(by2 - 1);
                break;
            }
            case 3: {
                by3 = (byte)(by2 + 1);
            }
        }
        return by3;
    }

    public static byte b(byte by, byte by2) {
        byte by3 = by2;
        switch (by) {
            case 0: {
                by3 = (byte)(by2 + 1);
                break;
            }
            case 2: {
                by3 = (byte)(by2 - 1);
            }
        }
        return by3;
    }

    public static byte c(byte by, byte by2) {
        byte by3 = by2;
        switch (by) {
            case 1: {
                by3 = (byte)(by2 + 1);
                break;
            }
            case 3: {
                by3 = (byte)(by2 - 1);
            }
        }
        return by3;
    }

    public static byte d(byte by, byte by2) {
        byte by3 = by2;
        switch (by) {
            case 0: {
                by3 = (byte)(by2 - 1);
                break;
            }
            case 2: {
                by3 = (byte)(by2 + 1);
            }
        }
        return by3;
    }

    private static byte a(byte by, byte by2, byte by3) {
        byte by4 = by2;
        switch (by) {
            case 1: {
                by4 = (byte)(by2 - by3);
                break;
            }
            case 3: {
                by4 = (byte)(by2 + by3);
            }
        }
        return by4;
    }

    private static byte b(byte by, byte by2, byte by3) {
        byte by4 = by2;
        switch (by) {
            case 0: {
                by4 = (byte)(by2 + by3);
                break;
            }
            case 2: {
                by4 = (byte)(by2 - by3);
            }
        }
        return by4;
    }

    public static byte a(byte by, byte by2, byte by3, byte by4) {
        if (by > by3) {
            return 1;
        }
        if (by3 > by) {
            return 3;
        }
        if (by2 > by4) {
            return 2;
        }
        if (by4 > by2) {
            return 0;
        }
        return -1;
    }

    public static byte a(byte by) {
        return (byte)(Math.abs(by - 1 + 4) % 4);
    }

    public static byte b(byte by) {
        return (byte)(Math.abs(by + 1) % 4);
    }

    public static byte c(byte by) {
        return (byte)(Math.abs(by + 2) % 4);
    }

    public static boolean a(int n2, int n3) {
        return ax.a((byte)n2, (byte)n3) && bi.a[n2][n3] != 0;
    }

    private static boolean a(byte by, byte by2) {
        if (!ax.a(by, by2)) {
            return false;
        }
        return br.a != null && (by = br.a[by][by2]) == 1;
    }

    private void f() {
        this.k = 0;
        this.m = (byte)-1;
        this.n = (byte)-1;
        this.o = (byte)-1;
        this.p = 0;
    }

    public final void a() {
        this.a = -1;
        this.i = true;
        this.c = true;
        this.h = true;
        this.j = bi.c() || this.b();
        this.k = true;
        if (this.b()) {
            if (this.a.d == 2) {
                this.c = false;
            }
            if (this.a.d == 4) {
                this.j = false;
                this.h = false;
            }
        } else if (!bi.c()) {
            this.k();
        }
        this.f();
        this.a(10);
        this.b = true;
        if (this.k && be.a == 2 && !bi.c()) {
            this.a.m = false;
            this.a(true);
        }
    }

    private void a(int n2) {
        if (n2 <= 0) {
            return;
        }
        this.a = bi.a + (long)n2;
    }

    private boolean a(byte by) {
        int n2;
        if (by == -1) {
            return false;
        }
        if (this.q == w && (n2 = ax.a(b.a(by, (byte)(this.a.j ? 1 : 0)), b.b(by, (byte)this.a.k), this.i, this.j)) > this.h) {
            if (this.h - n2 > 1) {
                this.k();
            }
            return false;
        }
        return this.a.a((byte)(this.a.j ? 1 : 0), (byte)this.a.k, by);
    }

    private boolean b(byte by) {
        boolean bl2 = false;
        if (by != this.a.g && this.a < 4) {
            bl2 = true;
        }
        return this.a(by, bl2);
    }

    private boolean a(byte by, boolean bl2) {
        if (!this.a.o) {
            if (this.a.g != by) {
                this.g();
                if (bl2) {
                    this.b = 0L;
                }
            } else if (!this.h) {
                return false;
            }
            this.e = false;
            Object var3_3 = null;
            long l2 = 0L;
            Object var6_5 = null;
            l2 = bi._n();
            if (l2 - this.b < 300L) {
                var3_3 = null;
                l2 = 0L;
                var6_5 = null;
                this.b = l2 = bi._n();
                this.e = true;
            }
            bl2 = this.a.a(by, this.e);
            if (bi.b && bl2) {
                bi.a.a(this.a.b, (byte)(this.a.j ? 1 : 0), (byte)this.a.k, by, this.e);
            }
            return bl2;
        }
        return false;
    }

    private void g() {
        if (this.a != null && !this.a.o) {
            Object var1_1 = null;
            long l2 = 0L;
            Object var4_3 = null;
            this.b = l2 = bi._n();
            this.a.c();
        }
    }

    private void a(byte by) {
        if (this.a != null && !this.a.o && this.a.g != by && this.a.f != 1) {
            this.a(by, true);
            this.b = 0L;
        }
    }

    public final boolean a(byte by, int n2) {
        if (n2 == -1) {
            return false;
        }
        int n3 = this.a.a((byte)n2, false, (byte)(this.a.j ? 1 : 0), (byte)this.a.k, null);
        if (n3 == 0 && by != -1 && bq.a((byte)n2) && this.a((byte)(this.a.j ? 1 : 0), (byte)this.a.k, by)) {
            n2 = by;
            b b2 = this;
            this.k = l;
            b2.m = (byte)(b2.a.j ? 1 : 0);
            b2.n = (byte)b2.a.k;
            b2.o = (byte)n2;
            b2.p = 0;
            if (b2.a < 4) {
                b2.g();
                b2.a(5 - b2.a);
            }
        }
        return n3 == 0;
    }

    public final boolean a() {
        if (bi.a - this.c < 0L || this.a.f == 1) {
            return false;
        }
        if (this.a.d == 3) {
            bq.a((byte)-4, (byte)(this.a.j ? 1 : 0), (byte)this.a.k, this.a, null, false);
            this.a.a(30, 8);
        }
        if (this.a.d == 4) {
            bq.a((byte)-5, (byte)(this.a.j ? 1 : 0), (byte)this.a.k, this.a, null, false);
            this.a.l = (byte)10;
            if (bi.av != null) {
                int n2 = 0;
                int n3 = 0;
                int n4 = 0;
                int n5 = 0;
                switch (this.a.g) {
                    case 0: {
                        n2 = 0;
                        n3 = 15;
                        n4 = 0;
                        n5 = 10;
                        break;
                    }
                    case 1: {
                        n2 = -20;
                        n3 = 0;
                        n4 = -10;
                        n5 = 0;
                        break;
                    }
                    case 2: {
                        n2 = 0;
                        n3 = -20;
                        n4 = 0;
                        n5 = -10;
                        break;
                    }
                    case 3: {
                        n2 = 20;
                        n3 = 0;
                        n4 = 10;
                        n5 = 0;
                    }
                }
                az az2 = this.a;
                az az3 = az2;
                az3 = this.a;
                bs bs2 = new bs(1, bi.av, 0, ((ax)az2).f / 10 + n2, ((ax)az3).g / 10 + n3, n4, n5);
                new bs(1, bi.av, 0, ((ax)az2).f / 10 + n2, ((ax)az3).g / 10 + n3, n4, n5).c = 50;
                if (this.a.g == 1) {
                    bs2.b = true;
                }
            }
        }
        if (this.a.d == 5) {
            aj.a((byte)6, (byte)3, this.a.j * 30 + 15, this.a.k * 30 - 15, 0, 40, this.a, this.a, -1);
            aj.a((byte)6, (byte)3, (this.a.j + 1) * 30 + 15, this.a.k * 30 + 15, 0, 40, this.a, this.a, -1);
            aj.a((byte)6, (byte)3, this.a.j * 30 + 15, (this.a.k + 1) * 30 + 15, 0, 40, this.a, this.a, -1);
            aj.a((byte)6, (byte)3, this.a.j * 30 - 15, this.a.k * 30 + 15, 0, 40, this.a, this.a, -1);
            aj.a((byte)6, (byte)3, this.a.j * 30 + 15, this.a.k * 30 + 15, 0, 60, this.a, this.a, -1);
            if (ax.b((byte)(this.a.j ? 1 : 0), (byte)this.a.k)) {
                be.a.a(be.o, 0);
            }
            if (bi.as != null && ae.a((byte)(this.a.j ? 1 : 0), (byte)this.a.k) == 0) {
                new ae(bi.as, (byte)be.a.nextInt(bi.as.g), this.a.k, this.a.j ? 1 : 0, be.ad);
            }
        }
        if (this.a.d == 6) {
            bq.a((byte)-6, (byte)(this.a.j ? 1 : 0), (byte)this.a.k, this.a, null, false);
        }
        if (this.a.d == 8) {
            this.a.b((byte)(bi.a.j ? 1 : 0), (byte)bi.a.k);
        }
        if (this.a.d == 9) {
            this.a.a((byte)(this.a.j ? 1 : 0), (byte)this.a.k, this.z, this.y, true, true, false, (byte)3, (byte)-1, (byte)0, (byte)0);
        }
        this.c = bi.a + (long)this.b;
        return true;
    }

    public final boolean b() {
        return this.a.d == 2 || this.a.d == 3 || this.a.d == 6 || this.a.d == 5 || this.a.d == 8 || this.a.d == 9;
    }

    public final boolean c() {
        return this.a.d == 4;
    }

    public final boolean a(az az2) {
        return b.a(az2, this.a);
    }

    public static boolean a(az az2, az az3) {
        if (az3 == null) {
            return true;
        }
        if (be.a()) {
            if (az2.c == -1) {
                if (az2.a != null && az2.d == 2 && az2.a.c) {
                    return true;
                }
                if (az2.d == 3) {
                    return az3.c != -1;
                }
                return false;
            }
            return az3.c != az2.c;
        }
        return true;
    }

    private boolean c(byte by) {
        boolean bl2;
        if (by < 0) {
            return false;
        }
        int n2 = this.a.a((int)by);
        boolean bl3 = bl2 = this.a.b[by] < n2;
        if (n2 == -1) {
            bl2 = true;
        }
        return this.a.a[by] != 0 && bl2;
    }

    private boolean a(byte by, byte by2, boolean bl2) {
        if (this.a.j != by && this.a.k != by2) {
            return false;
        }
        byte by3 = (byte)ax.a(by, by2, this.a.j ? 1 : 0, this.a.k);
        if (by3 <= 1) {
            return true;
        }
        if (bl2 && by3 > this.g) {
            return false;
        }
        by = b.a((byte)(this.a.j ? 1 : 0), (byte)this.a.k, by, by2);
        for (by2 = 1; by2 < by3; by2 = (byte)(by2 + 1)) {
            if (b.a((int)b.a(by, (byte)(this.a.j ? 1 : 0), by2), (int)b.b(by, (byte)this.a.k, by2))) continue;
            return false;
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean a(byte by, byte by2, byte by3) {
        if (by3 < 0 || by3 > 3 || !this.h) {
            return false;
        }
        if ((by = (byte)ax.a(by, by2, this.a.j ? 1 : 0, this.a.k)) > 1) {
            return false;
        }
        if (by != 0) return true;
        by = b.a(b.c(by3), (byte)(this.a.j ? 1 : 0));
        by2 = b.b(b.c(by3), (byte)this.a.k);
        if (!this.a.a((byte)(this.a.j ? 1 : 0), (byte)this.a.k, b.c(by3))) return false;
        if (this.a <= 2) return true;
        if (b.a(by, by2)) return false;
        return true;
    }

    private byte[] a(byte by, byte by2) {
        if (bi.a == null) {
            return null;
        }
        if (!ax.a(by, by2)) {
            return null;
        }
        byte[] byArray = new byte[4];
        boolean bl2 = true;
        for (byte by3 = 0; by3 < 4; by3 = (byte)(by3 + 1)) {
            byte by4 = b.a(by3, by);
            byte by5 = b.b(by3, by2);
            byArray[by3] = 0;
            if (!ax.a(by4, by5)) continue;
            boolean bl3 = false;
            if (this.a.a(by, by2, by3) && (this.a <= 1 || !b.a(by4, by5))) {
                bl3 = true;
            }
            if (this.q == w && ax.a(by4, by5, this.i, this.j) > this.h) {
                bl3 = false;
            }
            byte by6 = byArray[by3] = bl3 ? be.j : (byte)0;
            if (byArray[by3] == 0) continue;
            bl2 = false;
        }
        if (bl2) {
            return null;
        }
        return byArray;
    }

    public final void b() {
        if (this.q == v) {
            this.k();
        }
        if (this.b() && this.a.d == 2) {
            this.c = true;
            this.a = 500;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void c() {
        block135: {
            block137: {
                block136: {
                    block126: {
                        block134: {
                            block133: {
                                block132: {
                                    block131: {
                                        block130: {
                                            block129: {
                                                block128: {
                                                    block127: {
                                                        block121: {
                                                            block122: {
                                                                block125: {
                                                                    block124: {
                                                                        block123: {
                                                                            if (bi.a - this.a < 0L) {
                                                                                return;
                                                                            }
                                                                            if (this.a != -1) {
                                                                                --this.a;
                                                                                if (this.a <= 0) {
                                                                                    this.a = -1;
                                                                                    this.c = false;
                                                                                }
                                                                            }
                                                                            if (this.k == 0) break block121;
                                                                            var1_1 = this;
                                                                            if (var1_1.k != b.l) break block122;
                                                                            if (var1_1.p != 0) break block123;
                                                                            if (var1_1.a < 4) {
                                                                                var1_1.a(b.c(var1_1.o), true);
                                                                            } else {
                                                                                var1_1.b(b.c(var1_1.o));
                                                                            }
                                                                            if (var1_1.a.j != var1_1.m || var1_1.a.k != var1_1.n) {
                                                                                var1_1.p = 1;
                                                                                var1_1.g();
                                                                                if (var1_1.a > 0) {
                                                                                    var1_1.a(10 / var1_1.a);
                                                                                } else {
                                                                                    var1_1.a(10);
                                                                                }
                                                                            }
                                                                            break block122;
                                                                        }
                                                                        if (var1_1.p != 1) break block122;
                                                                        if (var1_1.a < 4) {
                                                                            var1_1.a(var1_1.o, true);
                                                                        } else {
                                                                            var1_1.b(var1_1.o);
                                                                        }
                                                                        if (var1_1.a.j != var1_1.m || var1_1.a.k != var1_1.n) break block124;
                                                                        var1_1.g();
                                                                        break block125;
                                                                    }
                                                                    if ((var1_1.a.j == var1_1.m || var1_1.a.k == var1_1.n) && Math.abs(var1_1.a.j - var1_1.m) <= 1 && Math.abs(var1_1.a.k - var1_1.n) <= 1) break block122;
                                                                }
                                                                var1_1.f();
                                                            }
                                                            var1_1.b = false;
                                                            return;
                                                        }
                                                        if (this.b()) {
                                                            var1_2 = this;
                                                            if (var1_2.a.d == 2) {
                                                                if (var1_2.c) {
                                                                    var1_2.a.a(3);
                                                                }
                                                            } else if (var1_2.a.d == 9) {
                                                                for (var2_4 = 0; var2_4 < bi.a.size(); ++var2_4) {
                                                                    var3_5 = (az)bi.a.elementAt(var2_4);
                                                                    if (var3_5 == null || var3_5.c == var1_2.a.c || var1_2.a.j != var3_5.j || var1_2.a.k != var3_5.k) continue;
                                                                    aj.a((byte)0, (byte)0, var1_2.a.j * 30 + 15, var1_2.a.k * 30 + 15, 0, 30, var1_2.a, var1_2.a, -1);
                                                                    var1_2.a.a((byte)-1, (byte)-1, false, false);
                                                                    if (!ax.b((byte)var1_2.a.j, (byte)var1_2.a.k)) continue;
                                                                    be.a.a(be.o, 0);
                                                                }
                                                            }
                                                        }
                                                        if (this.c() && this.q != b.v) {
                                                            this.l();
                                                        }
                                                        if (this.c && bi.a % 2L == 0L && bi.a >= 0L) {
                                                            block120: {
                                                                var4_11 = 1;
                                                                var3_6 = this.a.k;
                                                                var2_4 = (short)this.a.j;
                                                                var1_2 = this;
                                                                if (az.a == null || bi.a == null) {
                                                                    v0 = null;
                                                                } else {
                                                                    var10_14 = new boolean[4];
                                                                    block1: for (var8_16 = 0; var8_16 < 4; var8_16 = (byte)(var8_16 + 1)) {
                                                                        for (var7_19 = 1; var7_19 < var1_2.g; var7_19 = (byte)(var7_19 + 1)) {
                                                                            var5_17 = b.a(var8_16, (byte)var2_4, var7_19);
                                                                            if (!ax.a(var5_17, var6_18 = b.b(var8_16, var3_6, var7_19)) || az.a[var5_17][var6_18] == 0 || az.a[var5_17][var6_18] == var1_2.a.b) continue;
                                                                            var10_14[var8_16] = true;
                                                                            continue block1;
                                                                        }
                                                                    }
                                                                    for (var7_19 = 1; var7_19 < var1_2.g; var7_19 = (byte)(var7_19 + 1)) {
                                                                        for (var8_16 = 0; var8_16 < 4; var8_16 = (byte)(var8_16 + 1)) {
                                                                            if (!var10_14[var8_16] || !ax.a(var5_17 = b.a(var8_16, (byte)var2_4, var7_19), var6_18 = b.b(var8_16, var3_6, var7_19)) || (var9_20 = az.a(var5_17, var6_18, 3, var1_2.a)) == null) continue;
                                                                            for (var11_22 = 0; var11_22 < var9_20.length; var11_22 = (int)((byte)(var11_22 + 1))) {
                                                                                if (!var1_2.a(var9_20[var11_22]) || var1_2.a.d == 2 && var9_20[var11_22].d == 4) continue;
                                                                                v0 = var9_20[var11_22];
                                                                                break block120;
                                                                            }
                                                                        }
                                                                    }
                                                                    v0 = this.b = null;
                                                                }
                                                            }
                                                            if (this.b != null) {
                                                                this.y = (byte)ax.a((int)this.b.j, this.b.k, (int)this.a.j, this.a.k);
                                                                this.z = b.a((byte)this.a.j, (byte)this.a.k, (byte)this.b.j, (byte)this.b.k);
                                                                this.l = this.i;
                                                            } else {
                                                                this.y = 0;
                                                                this.l = false;
                                                            }
                                                        }
                                                        if (this.l && this.m) {
                                                            if (this.b) {
                                                                this.m = false;
                                                            } else {
                                                                this.l = false;
                                                            }
                                                        }
                                                        if (!this.l) break block126;
                                                        if (!this.b()) break block127;
                                                        var1_2 = this;
                                                        var2_4 = 0;
                                                        var3_7 = 0;
                                                        if (var1_2.b != null && var1_2.a.d != 8 && var1_2.a.d != 6 && !var1_2.a((byte)var1_2.b.j, (byte)var1_2.b.k, true)) {
                                                            super.h();
                                                        } else {
                                                            if (var1_2.q == b.v) {
                                                                var1_2.k();
                                                            }
                                                            if (var1_2.a.d == 3) {
                                                                var2_4 = 1;
                                                                var3_7 = 5;
                                                            }
                                                            if (var1_2.a.d == 5) {
                                                                var2_4 = 1;
                                                                var3_7 = 1;
                                                            }
                                                            if (var1_2.a.d == 6 || var1_2.a.d == 8) {
                                                                var2_4 = 1;
                                                                var3_7 = 7;
                                                            }
                                                            if (var1_2.a.d == 9) {
                                                                var2_4 = 1;
                                                                var3_7 = 3;
                                                            }
                                                            if (var1_2.a.d != 8 && var1_2.q != b.t && var1_2.q != b.u) {
                                                                var6_18 = var3_7;
                                                                var5_17 = 1;
                                                                var4_12 = var1_2;
                                                                if (var4_12.j) {
                                                                    var4_12.h = var6_18;
                                                                    var4_12.q = b.t;
                                                                }
                                                            }
                                                            if (var1_2.a.g != var1_2.z) {
                                                                super.a(var1_2.z);
                                                            } else if (var2_4 != 0 && var1_2.y <= var3_7) {
                                                                var1_2.a();
                                                            }
                                                        }
                                                        break block126;
                                                    }
                                                    if (!this.c()) break block128;
                                                    var1_2 = this;
                                                    if (var1_2.b != null && !var1_2.a((byte)var1_2.b.j, (byte)var1_2.b.k, true)) {
                                                        var1_2.l = false;
                                                    } else if (var1_2.a.g != var1_2.z) {
                                                        var1_2.a(var1_2.z);
                                                    } else {
                                                        var1_2.a();
                                                    }
                                                    break block126;
                                                }
                                                var1_2 = this;
                                                if (var1_2.b == null) break block126;
                                                if (var1_2.a.j == var1_2.b.j || var1_2.a.k == var1_2.b.k) break block129;
                                                var1_2.h();
                                                break block126;
                                            }
                                            if (var1_2.z != -1) break block130;
                                            var1_2.h();
                                            break block126;
                                        }
                                        if (!bi.c() || var1_2.q != b.v) break block131;
                                        if (var1_2.a((byte)var1_2.b.j, (byte)var1_2.b.k, true)) {
                                            super.k();
                                            var1_2.m = false;
                                        }
                                        break block126;
                                    }
                                    var4_13 = var1_2;
                                    if (var4_13.b == null) ** GOTO lbl-1000
                                    var6_18 = (byte)(Math.abs(var4_13.b.j - var4_13.a.j) + Math.abs(var4_13.b.k - var4_13.a.k));
                                    var7_19 = var4_13.z;
                                    var8_16 = (byte)var4_13.a((byte)var4_13.a.j, (byte)var4_13.a.k, var7_19);
                                    var9_21 = var4_13.a((byte)var4_13.b.j, (byte)var4_13.b.k, false);
                                    var10_15 = var4_13.b.k;
                                    var11_22 = 0;
                                    var5_17 = (byte)var4_13.a.m;
                                    if (var4_13.c(var5_17)) {
                                        if (var9_21) {
                                            if (bq.a(var5_17)) {
                                                if (var10_15 && var6_18 <= 3) {
                                                    var11_22 = 1;
                                                    var4_13.n = false;
                                                } else if (var8_16 != 0 && var6_18 >= 2) {
                                                    var11_22 = 1;
                                                    var4_13.n = true;
                                                }
                                            } else if (bq.c(var5_17)) {
                                                if (bq.d(var5_17)) {
                                                    if (var6_18 > 3) {
                                                        var11_22 = 1;
                                                    }
                                                } else if (var6_18 >= 2) {
                                                    var11_22 = 1;
                                                }
                                            }
                                            if (bq.e(var5_17) && var4_13.a > 3 && var6_18 < 3 && var4_13.b.p >= 25) {
                                                var11_22 = 0;
                                            }
                                        } else if (bq.d(var5_17)) {
                                            var11_22 = 1;
                                        }
                                    }
                                    if (var11_22 == 0 && var4_13.c(var5_17 = (byte)var4_13.a.n) && var9_21) {
                                        if (bq.c(var5_17)) {
                                            var11_22 = 1;
                                        } else if (bq.b(var5_17)) {
                                            var11_22 = 0;
                                            if (var7_19 == b.c(var4_13.a.g) && var6_18 <= 5) {
                                                if (var6_18 <= 0 && be.a.nextInt(3) == 0) {
                                                    var11_22 = 1;
                                                } else if (be.a.nextInt(var6_18) == 0) {
                                                    var11_22 = 1;
                                                }
                                            }
                                        }
                                    }
                                    if (var11_22 != 0) {
                                        v1 = var5_17;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        v1 = var2_4 = -1;
                                    }
                                    if (v1 != -1) break block132;
                                    var1_2.m = true;
                                    super.h();
                                    break block126;
                                }
                                var3_8 = bq.a((byte)var2_4);
                                if (var3_8) break block133;
                                if (var1_2.a.g == var1_2.z) break block134;
                                super.a(var1_2.z);
                                break block126;
                            }
                            super.g();
                        }
                        var1_2.a(var1_2.n != false ? (byte)var1_2.z : -1, var2_4);
                    }
                    if (this.a.n != -1 && this.b && this.c((byte)this.a.n)) {
                        if (be.a.nextInt(15) == 0) {
                            v2 = this.a((byte)this.a.j, (byte)this.a.k);
                            var1_2 = v2;
                            if (v2[b.a(this.a.g)] == 0 && var1_2[b.b(this.a.g)] == false) {
                                this.i();
                            }
                        }
                        if (be.a.nextInt(100) == 0) {
                            this.i();
                        }
                    }
                    if (be.a == 2 && !bi.c()) {
                        if (bi.b.a == null && !bi.a((byte)1) && this.a(b.b, b.c, true)) {
                            if (this.a.j == b.b && this.a.k == b.c) {
                                if (this.a.c == 0) {
                                    this.a(false);
                                }
                            } else {
                                this.b(b.a((byte)this.a.j, (byte)this.a.k, b.b, b.c));
                                return;
                            }
                        }
                        if (bi.a.a == null && !bi.a((byte)0) && this.a(b.d, b.e, true)) {
                            if (this.a.j == b.d && this.a.k == b.e) {
                                if (this.a.c == 1) {
                                    this.a(false);
                                }
                            } else {
                                this.b(b.a((byte)this.a.j, (byte)this.a.k, b.b, b.c));
                                return;
                            }
                        }
                    }
                    if (!this.l) {
                        if (this.q == 0) {
                            this.b(20);
                        }
                        if (this.q == b.v) {
                            var1_2 = this;
                            var1_2.a = (short)(var1_2.a - 1);
                            if (var1_2.a <= 0) {
                                super.a((byte)be.a.nextInt(4));
                                var1_2.a = (short)((1 + be.a.nextInt(5)) * 25);
                            }
                        }
                        if (this.q == b.w) {
                            var1_2 = this;
                            var1_2.b(15);
                        }
                    }
                    if (this.q == b.t || this.q == b.u) {
                        var1_2 = this;
                        var2_4 = 1;
                        var3_9 = false;
                        if (var1_2.q == b.t && var1_2.b != null && super.a((byte)var1_2.b.j, (byte)var1_2.b.k, true)) {
                            var1_2.f = var1_2.z;
                            if (var1_2.y > var1_2.h) {
                                var3_9 = true;
                            }
                            var2_4 = 0;
                        }
                        if (var2_4 != 0) {
                            var1_2.k();
                        }
                        if (var3_9) {
                            super.b(var1_2.f);
                        } else {
                            super.g();
                            super.a(var1_2.f);
                        }
                    }
                    if (this.q != b.x) break block135;
                    var1_2 = this;
                    if (!var1_2.b) ** GOTO lbl-1000
                    if (var1_2.c != null) break block136;
                    super.k();
                    break block135;
                }
                var2_4 = var1_2.c[var1_2.a.j][var1_2.a.k];
                var5_17 = -1;
                for (var6_18 = 0; var6_18 < 4; var6_18 = (byte)(var6_18 + 1)) {
                    var3_10 = b.a(var6_18, (byte)var1_2.a.j);
                    if (!ax.a(var3_10, var4_11 = b.b(var6_18, (byte)var1_2.a.k)) || var1_2.c[var3_10][var4_11] == 0 || var1_2.c[var3_10][var4_11] >= var2_4) continue;
                    var2_4 = var1_2.c[var3_10][var4_11];
                    var5_17 = var6_18;
                }
                if (var5_17 == -1) break block137;
                var1_2.f = var5_17;
                ** GOTO lbl-1000
            }
            if (var1_2.a.j == var1_2.b && var1_2.a.k == var1_2.c) {
                var6_18 = var1_2.a.c;
                if (var1_2.d) {
                    var6_18 = var1_2.a.c == 0 ? 1 : 0;
                    if (bi.a(var6_18)) {
                        super.a(false);
                    } else {
                        var1_2.c = true;
                        var1_2.d = 50;
                        super.b((byte)10, (byte)var1_2.b, (byte)var1_2.c);
                    }
                } else if (bi.a(var6_18)) {
                    super.a(true);
                } else {
                    var1_2.c = true;
                    var1_2.d = 125;
                    super.b((byte)20, (byte)var1_2.b, (byte)var1_2.c);
                }
                var1_2.f = true;
            } else lbl-1000:
            // 3 sources

            {
                super.b(var1_2.f);
            }
        }
        if (be.a == 2 && this.k && !bi.c() && (this.d != -1 || this.q == 0)) {
            if (this.q == 0) {
                this.a(this.d);
                return;
            }
            if (this.d > 0) {
                --this.d;
            }
            if (this.d <= 0) {
                this.d = -1;
                var1_3 = this.a.c;
                if (this.d) {
                    var1_3 = this.a.c == 0 ? 1 : 0;
                    if (b.d(var1_3)) {
                        this.a(true);
                    } else {
                        this.d = 125;
                        this.j();
                        this.b((byte)20, (byte)this.b, (byte)this.c);
                    }
                } else if (b.d(var1_3)) {
                    this.a(false);
                } else {
                    this.d = 50;
                    this.b((byte)10, (byte)this.b, (byte)this.c);
                }
            }
        }
        this.b = this.f;
        this.f = false;
    }

    private void h() {
        this.l = false;
        this.b = null;
    }

    private void i() {
        byte by = (byte)this.a.n;
        if (bq.b(by) && this.c(by)) {
            this.a((byte)-1, (int)by);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void b(int n2) {
        block14: {
            int n3;
            block13: {
                block15: {
                    int n4;
                    byte[] byArray;
                    int n5;
                    b b2;
                    block19: {
                        block18: {
                            block17: {
                                block16: {
                                    if (!this.b && this.a(this.a.g)) break block14;
                                    byte by = 0;
                                    if (!this.a(this.a.g)) {
                                        by = 1;
                                    } else {
                                        if (!this.g) {
                                            boolean bl2 = this.g = be.a.nextInt(n2) == 0;
                                        }
                                        if (this.g) {
                                            by = 1;
                                        }
                                    }
                                    if (by == 0) break block14;
                                    n2 = -1;
                                    b2 = this;
                                    by = this.a.j;
                                    n5 = this.a.k;
                                    byArray = b2.a(by, (byte)n5);
                                    if (byArray == null) break block15;
                                    n5 = 4;
                                    if (byArray[0] == 0) {
                                        n5 = 3;
                                    }
                                    if (byArray[1] == 0) {
                                        n5 = (byte)(n5 - 1);
                                    }
                                    if (byArray[2] == 0) {
                                        n5 = (byte)(n5 - 1);
                                    }
                                    if (byArray[3] == 0) {
                                        n5 = (byte)(n5 - 1);
                                    }
                                    if (n5 != 2) break block16;
                                    byte by2 = b.c(b2.a.g);
                                    n3 = byArray[0] != 0 && by2 != 0 ? 0 : (byArray[1] != 0 && 1 != by2 ? 1 : (byArray[2] != 0 && 2 != by2 ? 2 : (byArray[3] != 0 && 3 != by2 ? 3 : -1)));
                                    break block13;
                                }
                                if (n5 != 1) break block17;
                                break block18;
                            }
                            if (n5 == 0) break block15;
                            n5 = (byte)(n5 - 1);
                            n4 = be.a.nextInt(n5);
                            n5 = 0;
                            break block19;
                        }
                        for (int n6 = 0; n6 < 4; n6 = (int)((byte)(n6 + 1))) {
                            if (byArray[n6] == 0) continue;
                            n3 = n6;
                            break block13;
                        }
                        n3 = -1;
                        break block13;
                    }
                    for (byte by = 0; by < 4; by = (byte)((byte)(by + 1))) {
                        if (byArray[by] == 0 || by == b.c(b2.a.g)) continue;
                        if (n5 == n4) {
                            n3 = by;
                            break block13;
                        }
                        n5 = (byte)(n5 + 1);
                    }
                }
                n3 = -1;
            }
            this.f = (byte)n3;
            if (this.f == -1) {
                this.f = this.a.g;
                this.g();
                this.a(3);
                return;
            }
            if (this.g && this.f != this.a.g) {
                this.g = false;
            }
        }
        this.b(this.f);
    }

    private void j() {
        this.h();
        this.c = false;
        this.q = r;
    }

    private void k() {
        this.h();
        this.q = 0;
    }

    private void l() {
        this.h = false;
        this.q = v;
    }

    private void b(byte by, byte by2, byte by3) {
        this.q = w;
        this.h = by;
        this.i = by2;
        this.j = by3;
    }

    /*
     * Unable to fully structure code
     */
    private void a(boolean var1_1) {
        block7: {
            block6: {
                this.d = var1_1;
                if (this.a.c != 1) break block6;
                if (var1_1) ** GOTO lbl-1000
                v0 = b.a;
                break block7;
            }
            if (var1_1) {
                v0 = b.a;
            } else lbl-1000:
            // 2 sources

            {
                v0 = var1_2 = b.b;
            }
        }
        if (v0 == b.a) {
            this.c = b.a;
        } else if (var1_2 == b.b) {
            this.c = b.b;
        } else {
            return;
        }
        this.b = var1_2.a;
        this.c = var1_2.b;
        this.c = this.d != false ? be.a.nextInt(2) == 0 : false;
        this.d = -1;
        this.q = b.x;
        this.f = true;
    }

    public static void d() {
        int n2;
        if (a == null) {
            a = new short[bi.c][bi.d];
        }
        if (b == null) {
            b = new short[bi.c][bi.d];
        }
        for (n2 = 0; n2 < a.length; ++n2) {
            for (int i2 = 0; i2 < a[0].length; ++i2) {
                b.a[n2][i2] = 0;
                b.b[n2][i2] = 0;
            }
        }
        if (bi.c != null) {
            for (n2 = 0; n2 < bi.c.size(); ++n2) {
                ag ag2 = (ag)bi.c.elementAt(n2);
                if (ag2.c == 5) {
                    a = ag2;
                }
                if (ag2.c != 4) continue;
                b = ag2;
            }
        }
        if (a != null) {
            o = false;
            b.a(a, (int)b.a.a, (int)b.a.b);
            b.a(a, (int)b.a.a, (int)b.a.b);
            b.a(a, (int)b.a.a, (int)b.a.b);
            b.a(a, (int)b.a.a, (int)b.a.b);
        }
        if (b != null) {
            o = false;
            b.a(b, (int)b.b.a, (int)b.b.b);
            b.a(b, (int)b.b.a, (int)b.b.b);
            b.a(b, (int)b.b.a, (int)b.b.b);
            b.a(b, (int)b.b.a, (int)b.b.b);
        }
    }

    private static void a(short[][] sArray, int n2, int n3) {
        o = !o;
        sArray[n2][n3] = 1;
        byte by = bi.c;
        byte by2 = bi.d;
        if (!o) {
            for (byte by3 = 0; by3 < by; by3 = (byte)(by3 + 1)) {
                for (byte by4 = 0; by4 < by2; by4 = (byte)(by4 + 1)) {
                    boolean bl2;
                    if (sArray[by3][by4] <= 0) continue;
                    n2 = sArray[by3][by4];
                    if (by3 + 1 < by) {
                        n3 = 0;
                        bl2 = b.a(by3 + 1, (int)by4);
                        if (bl2) {
                            n3 = n2 + 1;
                        }
                        if (sArray[by3 + 1][by4] == 0 || n3 < sArray[by3 + 1][by4]) {
                            sArray[by3 + 1][by4] = (short)n3;
                        }
                    }
                    if (by4 + 1 >= by2) continue;
                    n3 = 0;
                    bl2 = b.a((int)by3, by4 + 1);
                    if (bl2) {
                        n3 = n2 + 1;
                    }
                    if (sArray[by3][by4 + 1] != 0 && n3 >= sArray[by3][by4 + 1]) continue;
                    sArray[by3][by4 + 1] = (short)n3;
                }
            }
            return;
        }
        for (int i2 = by - 1; i2 >= 0; --i2) {
            for (int i3 = by2 - 1; i3 >= 0; --i3) {
                boolean bl3;
                if (sArray[i2][i3] <= 0) continue;
                n2 = sArray[i2][i3];
                if (i2 - 1 >= 0) {
                    n3 = 0;
                    bl3 = b.a(i2 - 1, i3);
                    if (bl3) {
                        n3 = n2 + 1;
                    }
                    if (sArray[i2 - 1][i3] == 0 || n3 < sArray[i2 - 1][i3]) {
                        sArray[i2 - 1][i3] = (short)n3;
                    }
                }
                if (i3 - 1 < 0) continue;
                n3 = 0;
                bl3 = b.a(i2, i3 - 1);
                if (bl3) {
                    n3 = n2 + 1;
                }
                if (sArray[i2][i3 - 1] != 0 && n3 >= sArray[i2][i3 - 1]) continue;
                sArray[i2][i3 - 1] = (short)n3;
            }
        }
    }

    private static boolean d(byte by) {
        br br2;
        return bi.a(by) && (br2 = by == 1 ? bi.b : bi.a) != null && br2.a == null;
    }

    public final void a(byte by, byte by2, byte by3) {
        if (by == 0) {
            this.k();
        }
        if (by == 1) {
            this.j();
        }
        if (by == 2) {
            this.l();
        }
        if (by == 3) {
            this.b((byte)3, by2, by3);
        }
    }

    private static void b(az az2) {
        az2.m = -1;
        az2.n = -1;
        for (int i2 = 0; i2 < 14; ++i2) {
            az2.a[i2] = -1;
        }
    }

    /*
     * Unable to fully structure code
     */
    public static void a(az var0) {
        block3: {
            block4: {
                block2: {
                    if (var0.m != -1) break block2;
                    v0 = var0;
                    v1 = true;
                    break block3;
                }
                if (var0.n != -1) break block4;
                v0 = var0;
                ** GOTO lbl-1000
            }
            v0 = var0;
            if (be.a.nextInt(2) == 0) {
                v1 = true;
            } else lbl-1000:
            // 2 sources

            {
                v1 = false;
            }
        }
        b.a(v0, v1);
    }

    public static void e() {
        for (int i2 = 1; i2 < 14; ++i2) {
            int n2 = i2;
            a[n2] = a[n2] + a[i2 - 1];
        }
    }

    private static void a(az az2, boolean bl2) {
        int n2;
        if (az2 == null) {
            return;
        }
        do {
            if ((n2 = be.a.nextInt(14)) == 2 || n2 == 7 || n2 == 8) {
                if (be.a.nextInt(3) == 0) continue;
                continue;
            }
            if (n2 != 9 && n2 != 10 && n2 != 11 && n2 != 13) continue;
            be.a.nextInt(6);
        } while (bq.f[n2] == 0);
        if (bl2) {
            az2.m = n2;
            return;
        }
        az2.n = n2;
    }

    static {
        a = new String[]{"Xxxnator", "Major", "DSS-b0t", "ProNoob", "HumanKiller", "SuppaBOT", "General", "Mr.Pip", "Baba-Jaga", "Botters", "Butthead", "Rookie", "XYZB0T", "Cpt.Death", "iddqd", "Ikillyou", "Catchme", "p10ner", "YellowButt", "YellowHead", "upyachka", "R.I.P.", "Brainless", "Bugman", "Mr.Head", "tmp", "c001b0t", "ONOTOLE", "Kruger", "headshot!"};
        l = 1;
        r = (byte)-1;
        s = 0;
        t = 1;
        u = (byte)2;
        v = (byte)4;
        w = (byte)5;
        x = (byte)6;
        a = new int[14];
        o = false;
    }
}

