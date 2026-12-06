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
public final class ba {
    private static byte[] a = new byte[]{17, 18, 19, 20};
    private ax a;
    private int f;
    private int g;
    public boolean a;
    public boolean b;
    public i a;
    public String a;
    public int a;
    public int b;
    public int c;
    private int h;
    private int i;
    public int d;
    private int j;
    private int k;
    private i[] a;
    private int[] a;
    private int[] b;
    private int[] c;
    private byte[] b;
    public byte a;
    public int e;
    private int l;
    private int m;
    private int n;
    public boolean c;
    private boolean d;
    private boolean e;

    public ba(k k2, int n2, int n3, byte by, boolean bl2, int n4) {
        this.a = n2 * 10;
        this.b = n3 * 10;
        this.a = by;
        switch (this.a) {
            case 0: {
                this.a = new i(k2);
                break;
            }
            case 1: {
                this.a = new i(k2);
                this.a.b = (byte)n4;
                break;
            }
            case 2: {
                this.a = new i(k2);
                this.a.a(false, false, (byte)n4);
                break;
            }
            case 3: {
                this.a = new i(k2);
                this.a.a(false, false, (byte)n4);
                break;
            }
            case 4: {
                this.a = new i(k2);
                this.a.a(true, false, (byte)n4);
                break;
            }
            case 5: {
                this.a = new i(k2);
                this.a.a(true, false, (byte)n4);
                break;
            }
            case 6: {
                this.a = new i(k2);
                this.a.a((byte)4, (byte)2);
                break;
            }
            case 7: {
                this.a = new i(k2);
                this.d = 15;
                this.a();
                break;
            }
            case 8: {
                break;
            }
            case 9: {
                this.a = new i[6];
                this.a = new int[6];
                this.b = new int[6];
                this.b = new byte[6];
                for (n2 = 0; n2 < 6; n2 = (int)((byte)(n2 + 1))) {
                    this.a[n2] = new i(k2);
                    this.b[n2] = -1;
                }
                this.e = 50;
                break;
            }
            case 10: {
                this.a = new i[12];
                this.a = new int[12];
                this.b = new int[12];
                this.c = new int[12];
                this.b = new byte[12];
                for (n2 = 0; n2 < 12; n2 = (int)((byte)(n2 + 1))) {
                    this.a[n2] = new i(k2);
                    this.c[n2] = -(n2 << 2);
                    this.b[n2] = -1;
                }
                break;
            }
            case 11: {
                this.a = new i[35];
                this.a = new int[35];
                this.b = new int[35];
                this.c = new int[35];
                this.b = new byte[175];
                for (n4 = 0; n4 < 35; n4 = (int)((byte)(n4 + 1))) {
                    this.a[n4] = new i(k2);
                    n2 = n4 * 36 % 360;
                    double d2 = 0.017444444444444446 * (double)n2;
                    n2 = (int)(Math.cos(d2) * (double)(35 - n4) / 2.0);
                    n3 = (int)(Math.sin(d2) * (double)(35 - n4) / 2.0);
                    by = (byte)(n4 / 3);
                    this.b[n4 * 5] = (byte)n2;
                    this.b[n4 * 5 + 1] = (byte)n3;
                    this.b[n4 * 5 + 2] = by;
                    this.b[n4 * 5 + 3] = (byte)(15 + n4 / 3);
                    if (n4 > 0) {
                        this.c[n4] = 35 / n4;
                    }
                    this.a[n4].a(null, (byte)0, (byte)0, (byte)16, (byte)17, true, false, (byte)0);
                    this.a[n4].b = (byte)be.a.nextInt(17);
                    this.a[n4].a = (byte)be.a.nextInt(17);
                }
                break;
            }
            case 12: {
                this.a = new i(k2);
            }
        }
        this.c = bl2;
        bi.h.addElement(this);
    }

    public final void a() {
        this.l = be.a.nextInt(bi.c * 30) * 10;
        this.m = be.a.nextInt(bi.d * 30) * 10;
        if (this.l - this.a > 0) {
            this.h = this.d;
        } else if (this.l - this.a < 0) {
            this.h = -this.d;
        }
        if (this.m - this.b > 0) {
            this.i = this.d;
        } else if (this.m - this.b < 0) {
            this.i = -this.d;
        }
        int n2 = this.h > 0 ? (this.i > 0 ? 7 : 6) : (this.i > 0 ? 4 : 5);
        switch (n2) {
            case 4: {
                this.a.a = false;
                this.a.a(null, (byte)0, (byte)-1, (byte)-1, (byte)9, true, false, (byte)0);
                break;
            }
            case 5: {
                this.a.a = false;
                this.a.a(null, (byte)9, (byte)-1, (byte)-1, (byte)18, true, false, (byte)0);
                break;
            }
            case 6: {
                this.a.a = false;
                this.a.a(null, (byte)18, (byte)-1, (byte)-1, (byte)27, true, false, (byte)0);
                break;
            }
            default: {
                this.a.a = false;
                this.a.a(null, (byte)27, (byte)-1, (byte)-1, (byte)36, true, false, (byte)0);
            }
        }
        this.e = 5 + be.a.nextInt(20);
    }

    public final void a(ax ax2, int n2, int n3) {
        this.a = ax2;
        this.f = 0;
        this.g = n3;
    }

    public final void b() {
        block70: {
            Object object;
            block71: {
                block80: {
                    block75: {
                        block77: {
                            block78: {
                                block79: {
                                    block76: {
                                        block74: {
                                            block73: {
                                                block72: {
                                                    block69: {
                                                        if (this.a != 1 && this.a != null) {
                                                            this.a.b();
                                                        }
                                                        if (this.a != null) {
                                                            object = this.a;
                                                            this.a = ((ax)object).f / 10 * 10;
                                                            object = this.a;
                                                            this.b = ((ax)object).g / 10 * 10;
                                                            if (this.a instanceof az && ((az)this.a).g()) {
                                                                this.a = null;
                                                                object = this;
                                                                this.a = true;
                                                            }
                                                        }
                                                        if (this.a != 0) break block69;
                                                        this.b -= 10;
                                                        ++this.e;
                                                        if (this.e == 50) {
                                                            if (this.a.b == 0) {
                                                                this.a.a((byte)7, (byte)1);
                                                            }
                                                            if (this.a.b == 8) {
                                                                this.a.a((byte)15, (byte)1);
                                                            }
                                                        }
                                                        if (this.e <= 50 || this.a.a) break block70;
                                                        break block71;
                                                    }
                                                    if (this.a != 2) break block72;
                                                    if (this.a.a) break block70;
                                                    break block71;
                                                }
                                                if (this.a != 3 && this.a != 5 && this.a != 1) break block73;
                                                --this.e;
                                                if (this.e > 0) break block70;
                                                break block71;
                                            }
                                            if (this.a != 6) break block74;
                                            --this.e;
                                            if (this.e == 5) {
                                                this.a.a();
                                                this.a.b = (byte)(this.a.a.g - 4);
                                                this.a.a((byte)(this.a.a.g - 1), (byte)2);
                                            } else if (!this.a.a) {
                                                this.a.a(new byte[]{4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, true, false, (byte)2);
                                            }
                                            if (this.e > 0) break block70;
                                            break block71;
                                        }
                                        if (this.a != 7) break block75;
                                        if (Math.abs(this.l - this.a) >= 60 || Math.abs(this.m - this.b) >= 60) break block76;
                                        if (!this.d) {
                                            this.h = 0;
                                            this.i = 0;
                                            this.j = 0;
                                            this.k = 0;
                                            if (this.c > 0) {
                                                this.c -= 20;
                                            } else {
                                                this.d = true;
                                                this.a.a();
                                                this.e = 20 + be.a.nextInt(150);
                                            }
                                        } else {
                                            --this.e;
                                            if (bi.a % 8L == 0L && this.c <= 300 && az.a(this.a / 10, this.b / 10, null, -1, 60) != null) {
                                                this.e = 0;
                                                this.d = 35;
                                            }
                                            if (this.e <= 0) {
                                                this.a();
                                                this.d = false;
                                            }
                                        }
                                        break block77;
                                    }
                                    if (this.d > 15) {
                                        --this.d;
                                    }
                                    if (this.l - this.a > 10) {
                                        this.h = this.d;
                                    } else if (this.l - this.a < 10) {
                                        this.h = -this.d;
                                    }
                                    if (this.m - this.b > 10) {
                                        this.i = this.d;
                                    } else if (this.m - this.b < 10) {
                                        this.i = -this.d;
                                    }
                                    int n2 = Math.abs(this.l - this.a);
                                    int n3 = Math.abs(this.m - this.b);
                                    if (n3 > n2 && n2 > 0 && n3 / n2 > 0) {
                                        this.h /= n3 / n2;
                                    } else if (n2 > n3 && n3 > 0 && n2 / n3 > 0) {
                                        this.i /= n2 / n3;
                                    }
                                    this.n = 0;
                                    this.c = this.c > 500;
                                    if (n2 < 100 && n3 < 100) {
                                        this.e = true;
                                    } else {
                                        --this.e;
                                        if (this.e <= 0) {
                                            boolean bl2;
                                            ba ba2;
                                            if (this.c > 900) {
                                                ba2 = this;
                                                bl2 = true;
                                            } else {
                                                ba2 = this;
                                                bl2 = !this.e;
                                            }
                                            ba2.e = bl2;
                                            this.e = be.a.nextInt(40);
                                        }
                                    }
                                    if (this.c > 1200) break block78;
                                    if (!this.e) break block79;
                                    if (this.c <= 50) break block77;
                                    break block78;
                                }
                                if (this.c < 1200) {
                                    this.c += 10;
                                }
                                break block77;
                            }
                            this.c -= 10;
                        }
                        this.a += this.h;
                        this.b += this.i;
                        return;
                    }
                    if (this.a != 8) break block80;
                    this.c += 10;
                    ++this.e;
                    if (this.e <= 75) break block70;
                    break block71;
                }
                if (this.a == 9) {
                    if (this.a != null && this.a != null && this.b != null && this.b != null) {
                        int n4;
                        this.c += 5;
                        if (this.c >= 360) {
                            this.c = 0;
                        }
                        if (this.e > 0) {
                            --this.e;
                        }
                        if (this.e == 0 && bi.a % 5L == 0L) {
                            for (n4 = this.a.length - 1; n4 >= 0; --n4) {
                                if (this.a[n4] == null || this.b[n4] != 0) continue;
                                this.b[n4] = 1;
                                this.a[n4].a();
                                this.a[n4].a(a, false, false, (byte)0);
                                break;
                            }
                        }
                        n4 = 1;
                        for (int n5 = 0; n5 < this.a.length; n5 = (int)((byte)(n5 + 1))) {
                            if (this.a[n5] == null) continue;
                            if (this.b[n5] == -1) {
                                this.a[n5].a(null, (byte)be.a.nextInt(17), (byte)0, (byte)16, (byte)17, true, false, (byte)0);
                                this.b[n5] = 0;
                            } else if (this.b[n5] == 1 && !this.a[n5].a) {
                                this.a[n5] = null;
                                continue;
                            }
                            int n6 = (360 / this.a.length * n5 + this.c) % 360;
                            double d2 = 0.017444444444444446 * (double)n6;
                            this.a[n5] = (int)(Math.cos(d2) * 20.0);
                            this.b[n5] = (int)(Math.sin(d2) * 10.0);
                            if (this.a == null) continue;
                            n4 = 0;
                            this.a[n5].b();
                        }
                        if (n4 != 0) {
                            object = this;
                            this.a = true;
                            return;
                        }
                        return;
                    }
                    object = this;
                    this.a = true;
                    return;
                }
                if (this.a == 10) {
                    if (this.a != null && this.a != null && this.b != null && this.c != null && this.b != null) {
                        this.c -= 10;
                        if (this.c <= 0) {
                            this.c = 360;
                        }
                        boolean bl3 = true;
                        for (int n7 = 0; n7 < this.a.length; n7 = (int)((byte)(n7 + 1))) {
                            if (this.a[n7] == null) continue;
                            int n8 = (n7 * 60 + this.c) % 360;
                            double d3 = n8 != 0 ? 0.017444444444444446 * (double)n8 : 0.0;
                            this.a[n7] = (int)(Math.cos(d3) * 20.0);
                            this.b[n7] = (int)(Math.sin(d3) * 15.0);
                            int n9 = n7;
                            this.c[n9] = this.c[n9] + 2;
                            if (this.b[n7] == -1) {
                                if (this.c[n7] >= 0 && !this.a[n7].a) {
                                    this.a[n7].a(a, false, true, (byte)0);
                                    this.b[n7] = 0;
                                }
                            } else if (this.b[n7] == 0) {
                                if (!this.a[n7].a) {
                                    this.a[n7].a(null, (byte)0, (byte)0, (byte)16, (byte)17, true, false, (byte)0);
                                    this.a[n7].c = 1;
                                    this.b[n7] = 1;
                                }
                            } else if (this.b[n7] == 1) {
                                if (!this.a[n7].a) {
                                    this.a[n7].a(a, false, false, (byte)0);
                                    this.b[n7] = 2;
                                }
                            } else if (!this.a[n7].a) {
                                this.a[n7] = null;
                            }
                            if (this.a[n7] == null) continue;
                            bl3 = false;
                            this.a[n7].b();
                        }
                        if (bl3) {
                            object = this;
                            this.a = true;
                            return;
                        }
                        return;
                    }
                    object = this;
                    this.a = true;
                    return;
                }
                if (this.a == 11) {
                    if (this.a != null && this.a != null && this.b != null && this.c != null && this.b != null) {
                        boolean bl4 = true;
                        this.d = true;
                        for (int n10 = 0; n10 < this.a.length; n10 = (int)((byte)(n10 + 1))) {
                            if (this.a[n10] == null) continue;
                            int n11 = n10;
                            this.a[n11] = this.a[n11] + this.b[n10 * 5];
                            int n12 = n10;
                            this.b[n12] = this.b[n12] + this.b[n10 * 5 + 1];
                            int n13 = n10;
                            this.c[n13] = this.c[n13] + this.b[n10 * 5 + 2];
                            int n14 = n10 * 5 + 3;
                            this.b[n14] = (byte)(this.b[n14] - 1);
                            if (this.b[n10 * 5 + 4] == 0) {
                                if (this.b[n10 * 5 + 3] <= 5) {
                                    this.b[n10 * 5 + 4] = 1;
                                    this.a[n10].a();
                                    this.a[n10].a(a, false, false, (byte)0);
                                }
                            } else if (this.b[n10 * 5 + 3] <= 0) {
                                this.a[n10] = null;
                            }
                            if (this.a[n10] == null) continue;
                            bl4 = false;
                            this.a[n10].b();
                        }
                        if (bl4) {
                            ba ba3 = this;
                            this.a = true;
                            return;
                        }
                        return;
                    }
                    object = this;
                    this.a = true;
                    return;
                }
                if (this.a != 12 || this.a != null && this.a.a) break block70;
            }
            object = this;
            this.a = true;
        }
    }

    public final void a(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        Object var2_2 = null;
        if (bi._a0()) {
            return;
        }
        if (this.a != null) {
            n4 = 0;
            if (this.a instanceof c) {
                n4 = ((c)this.a).c;
            }
            ax ax2 = this.a;
            n3 = ax2.f / 10 - bi.j;
            ax2 = this.a;
            n2 = ax2.g / 10 - n4 - bi.k;
            n3 += this.f;
            n2 += this.g;
            if (this.a instanceof az) {
                n2 -= ((az)this.a).e / 10;
            }
        } else {
            n3 = this.a / 10 - bi.j;
            n2 = this.b / 10 - bi.k;
        }
        if (this.a != null) {
            if (this.a == 7 && bi.A != null) {
                bi.A.a(n3 - bi.A.c / 2, n2 - bi.A.d / 2 + 2);
                bi.A.a(graphics);
            }
            this.a.a(graphics, n3, n2 - this.c / 10);
        }
        if (this.a != null) {
            be.a.a(graphics, this.a, n3, n2 - this.c / 10, -1, 2);
        }
        if (this.a != null && this.a != null && this.b != null) {
            for (n4 = 0; n4 < this.a.length; n4 = (int)((byte)(n4 + 1))) {
                int n5;
                int n6;
                int n7;
                Graphics graphics2;
                i i2;
                if (this.a[n4] == null || (this.c == null || this.c[n4] < 0) && this.c != null) continue;
                if (this.a == 11) {
                    i2 = this.a[n4];
                    graphics2 = graphics;
                    n7 = n3 + this.a[n4] / 5;
                    n6 = n2 + this.b[n4] / 5;
                    n5 = this.c[n4] / 5;
                } else {
                    i2 = this.a[n4];
                    graphics2 = graphics;
                    n7 = n3 + this.a[n4];
                    n6 = n2 + this.b[n4];
                    n5 = this.c != null ? this.c[n4] : 0;
                }
                i2.a(graphics2, n7, n6 - n5);
            }
        }
    }

    public final void c() {
        Object var1_1 = null;
        if (bi._a1()) {
            return;
        }
        this.a = true;
    }
}

