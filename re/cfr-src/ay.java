/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ay {
    private byte a;
    private byte b;
    private long b;
    private byte c;
    private byte d;
    private byte e;
    private byte f;
    private byte g;
    private byte h;
    private byte i;
    private byte j;
    private byte k;
    private byte l;
    private byte m;
    private boolean f;
    private az b;
    public boolean a;
    private boolean g;
    private boolean h;
    public boolean b;
    public boolean c;
    private boolean i;
    public boolean d;
    public long a;
    public az a;
    private boolean j = true;
    public static boolean e = false;

    public ay(byte by, byte by2, byte by3, byte by4, byte by5, byte by6, byte by7, byte by8, byte by9, byte by10, byte by11, byte by12, byte by13) {
        this.a = by;
        this.b = by2;
        this.c = by3;
        this.d = by4;
        if (!bi.c() && this.d == 0) {
            this.d = (byte)3;
        }
        if (this.d == 1) {
            this.f = false;
        }
        this.e = by5;
        this.f = by6;
        this.g = by7;
        this.h = by8;
        if (!(ax.a(this.g, this.h) || this.c != 1 && this.c != 2 && this.c != 5 && this.c != 6)) {
            this.a = true;
        }
        this.i = by9;
        this.j = by10;
        if (ax.a(this.i, this.j)) {
            this.g = true;
        }
        this.k = by11;
        int[] nArray = be.a(this.k);
        if (nArray != null) {
            this.f = false;
            this.h = false;
            this.b = false;
            this.c = false;
            block6: for (by2 = 0; by2 < nArray.length; by2 = (byte)(by2 + 1)) {
                switch (nArray[by2]) {
                    case 0: {
                        this.f = true;
                        continue block6;
                    }
                    case 1: {
                        this.h = true;
                        continue block6;
                    }
                    case 2: {
                        this.b = true;
                        continue block6;
                    }
                    case 3: {
                        this.c = true;
                    }
                }
            }
        }
        if (this.c == 10) {
            this.j = false;
            e = true;
        }
        this.l = by12;
        if (this.l == 0) {
            this.i = true;
        }
        this.m = by13;
        this.a = this.m * 25;
        this.d = false;
        this.b = null;
        bi.j.addElement(this);
    }

    public final void a() {
        if (!this.f || bi.a == null) {
            return;
        }
        if (this.c == 10) {
            this.a(null);
        }
        if (this.b != null) {
            if (this.c) {
                if (!this.b(this.b)) {
                    this.b = null;
                }
            } else if (!this.a(this.b.j ? 1 : 0, this.b.k)) {
                this.b = null;
            }
        }
        if (this.b == null) {
            for (int i2 = 0; i2 < bi.a.size(); ++i2) {
                az az2 = (az)bi.a.elementAt(i2);
                if (az2 == null || !this.a(az2) || (!this.c ? !this.a(az2.j ? 1 : 0, az2.k) : !this.b(az2))) continue;
                this.b = az2;
                if (this.c || this.b) break;
                this.a(this.b);
                break;
            }
        }
        if (this.a(bi.a.a, bi.a.b) && this.b != null) {
            bi.a.a = true;
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void a(az var1_1) {
        if (this.a > 0L) {
            this.a = var1_1;
            this.d = true;
            return;
        }
        var2_2 = 0;
        var3_5 = 0;
        block0 : switch (this.c) {
            case 0: {
                break;
            }
            case 8: {
                var3_5 = 1;
            }
            case 2: {
                var2_2 = 1;
            }
            case 1: {
                if (bi.j == null) break;
                for (var5_8 = 0; var5_8 < bi.j.size(); ++var5_8) {
                    var4_15 = (ay)bi.j.elementAt(var5_8);
                    if (var4_15 == null || var4_15.a != this.g || var4_15.b != this.h) continue;
                    if (var2_2 != 0) {
                        if (var3_5 != 0 && var4_15.a != 0L) {
                            var4_15.a = 0L;
                        }
                        var4_15.a(var1_1);
                        break block0;
                    }
                    var4_15.f = true;
                    break block0;
                }
                break;
            }
            case 3: {
                bi.a(true);
                break;
            }
            case 4: {
                bi.a(false);
                break;
            }
            case 5: {
                bi.a.c = 0;
                bi.a.a = this.g;
                bi.a.b = this.h;
                bi.a.d = 0;
                var3_5 = this.h;
                var2_2 = this.g;
                var4_16 = null;
                if (bi.j == null) ** GOTO lbl59
                for (var7_23 = 0; var7_23 < 2; ++var7_23) {
                    var5_9 = 0;
                    for (var8_25 = 0; var8_25 < bi.j.size(); ++var8_25) {
                        var6_24 = (ay)bi.j.elementAt(var8_25);
                        if (var6_24 == null || var6_24.a || !var6_24.a(var2_2, var3_5)) continue;
                        if (var7_23 == 1) {
                            var4_16[var5_9] = var6_24;
                        }
                        ++var5_9;
                    }
                    if (var7_23 != 0) ** GOTO lbl55
                    if (var5_9 > 0) ** GOTO lbl57
                    v0 = null;
                    ** GOTO lbl60
lbl55:
                    // 1 sources

                    v0 = var4_16;
                    ** GOTO lbl60
lbl57:
                    // 1 sources

                    var4_16 = new ay[var5_9];
                }
lbl59:
                // 2 sources

                v0 = var4_16 = null;
lbl60:
                // 3 sources

                if (v0 == null) break;
                for (var5_9 = 0; var5_9 < var4_16.length; ++var5_9) {
                    if (var4_16[var5_9] == null) continue;
                    if (var4_16[var5_9].b || var4_16[var5_9].c) {
                        if (!var4_16[var5_9].f && (var4_16[var5_9].f || !this.g || var4_16[var5_9].a != this.i || var4_16[var5_9].b != this.j)) continue;
                        if (var4_16[var5_9].b) {
                            bi.a.c = 1;
                            break block0;
                        }
                        if (!var4_16[var5_9].c) continue;
                        bi.a.c = 2;
                        break block0;
                    }
                    if (!this.g || var4_16[var5_9].a != this.i || var4_16[var5_9].b != this.j || var4_16[var5_9].m <= 0) continue;
                    bi.a.c = 3;
                    break block0;
                }
                break;
            }
            case 6: {
                bi.a.c = -1;
                break;
            }
            case 7: {
                if (var1_1 == null) break;
                var5_10 = var1_1.p / 2;
                if (var5_10 == 0) {
                    var5_10 = 1;
                }
                var1_1.a(var5_10, -1, -1, true, false);
                break;
            }
            case 9: {
                var3_5 = this.h;
                var2_2 = this.g;
                var4_17 = null;
                if (bi.j == null) ** GOTO lbl107
                for (var7_23 = 0; var7_23 < 2; ++var7_23) {
                    var5_11 = 0;
                    for (var8_25 = 0; var8_25 < bi.k.size(); ++var8_25) {
                        var6_24 = (o)bi.k.elementAt(var8_25);
                        if (var6_24 == null || var6_24.a != var2_2 || var6_24.b != var3_5) continue;
                        if (var7_23 == 1) {
                            var4_17[var5_11] = var6_24;
                        }
                        ++var5_11;
                    }
                    if (var7_23 != 0) ** GOTO lbl103
                    if (var5_11 > 0) ** GOTO lbl105
                    v1 = null;
                    ** GOTO lbl108
lbl103:
                    // 1 sources

                    v1 = var4_17;
                    ** GOTO lbl108
lbl105:
                    // 1 sources

                    var4_17 = new o[var5_11];
                }
lbl107:
                // 2 sources

                v1 = var5_12 = null;
lbl108:
                // 3 sources

                if (v1 == null) break;
                for (var2_2 = 0; var2_2 < var5_12.length; ++var2_2) {
                    if (var5_12[var2_2] == null) continue;
                    var5_12[var2_2].a = true;
                }
                break;
            }
            case 10: {
                var2_2 = 0;
                for (var3_5 = 0; var3_5 < bi.k.size(); ++var3_5) {
                    var4_18 = (o)bi.k.elementAt(var3_5);
                    var2_2 += var4_18.d;
                }
                if (var2_2 - az.c == 0) {
                    if (bi.a - this.b < 50L) break;
                    ay.e = false;
                    this.j = true;
                    if (bi.j == null) break;
                    for (var4_19 = 0; var4_19 < bi.j.size(); ++var4_19) {
                        var3_6 = (ay)bi.j.elementAt(var4_19);
                        if (var3_6 == null || var3_6.a != this.g || var3_6.b != this.h) continue;
                        var3_6.f = true;
                        break block0;
                    }
                    break;
                }
                this.b = bi.a;
                break;
            }
            case 11: {
                var3_5 = this.h;
                var2_2 = this.g;
                var4_20 = null;
                for (var7_23 = 0; var7_23 < 2; ++var7_23) {
                    var5_13 = 0;
                    for (var8_25 = 0; var8_25 < bi.l.size(); ++var8_25) {
                        var6_24 = (bp)bi.l.elementAt(var8_25);
                        if (var6_24 == null || var6_24.a || var6_24.j != var2_2 || var6_24.k != var3_5) continue;
                        if (var7_23 == 1) {
                            var4_20[var5_13] = var6_24;
                        }
                        ++var5_13;
                    }
                    if (var7_23 != 0) continue;
                    var4_20 = new bp[var5_13];
                }
                var3_7 = var4_20;
                if (var4_20 == null) break;
                for (var4_21 = 0; var4_21 < var3_7.length; ++var4_21) {
                    if (var3_7[var4_21] == null) continue;
                    var5_13 = 0;
                    var2_3 = var3_7[var4_21];
                    var3_7[var4_21].b = var5_13;
                }
                break;
            }
        }
        if (this.j) {
            if (this.g && bi.j != null) {
                for (var5_14 = 0; var5_14 < bi.j.size(); ++var5_14) {
                    var4_22 = (ay)bi.j.elementAt(var5_14);
                    if (var4_22 == null || var4_22.a != this.i || var4_22.b != this.j) continue;
                    if (this.h) {
                        var4_22.a(var1_1);
                        break;
                    }
                    var4_22.f = true;
                    break;
                }
            }
            if (!this.i) {
                this.l = (byte)(this.l - 1);
                if (this.l == 0) {
                    var2_4 = this;
                    this.a = true;
                }
            }
            if (!this.a) {
                this.d = false;
                this.a = this.m * 25;
            }
        }
    }

    private boolean b(az az2) {
        return az2.g == 0 ? this.a(az2.j ? 1 : 0, az2.k + 1) : (az2.g == 2 ? this.a(az2.j ? 1 : 0, az2.k - 1) : (az2.g == 1 ? this.a(az2.j - 1, az2.k) : az2.g == 3 && this.a(az2.j + 1, az2.k)));
    }

    public final boolean a(az az2) {
        if (az2 == null) {
            return false;
        }
        if (az2.e != 0) {
            return false;
        }
        switch (this.d) {
            case 0: {
                if (az2 != bi.a) break;
                return true;
            }
            case 2: {
                if (az2 == null) break;
                return true;
            }
            case 3: {
                if (az2.c < 0) break;
                return true;
            }
            case 4: {
                if (az2.c >= 0) break;
                return true;
            }
            case 5: {
                if (az2.c != 0) break;
                return true;
            }
            case 6: {
                if (az2.c != 1) break;
                return true;
            }
        }
        return false;
    }

    public final boolean a(int n2, int n3) {
        return n2 >= this.a && n3 >= this.b && n2 < this.a + this.e && n3 < this.b + this.f;
    }
}

