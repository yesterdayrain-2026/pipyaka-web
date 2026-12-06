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
public final class c
extends ax {
    public boolean a;
    public static byte a = (byte)3;
    public static byte b = 1;
    public static byte c = (byte)2;
    public static byte d = (byte)3;
    public boolean b;
    public i a;
    private int k;
    private int l;
    public int a = false;
    private byte l;
    private byte m;
    public boolean c;
    public boolean d;
    public byte e;
    private boolean k;
    public boolean e;
    private byte n;
    private byte o;
    public int b;
    public byte f;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int c;
    public int d;
    public int e;
    public byte g;
    public boolean j;
    private boolean l;

    public c(k k2, byte by, byte by2, byte by3, int n2, int n3, int n4, byte by4, byte by5, boolean bl2, boolean bl3, boolean bl4) {
        super(by2, by3, n2, n3);
        this.h = by2;
        this.i = by3;
        this.a = n4;
        if (this.a <= 0) {
            this.a = 1;
        }
        this.m = by4;
        if (this.m <= 0) {
            this.m = 1;
        }
        if (this.m > 100) {
            this.m = (byte)100;
        }
        this.l = by5;
        if (this.l <= 0) {
            this.l = 1;
        }
        if (this.l > 100) {
            this.l = (byte)100;
        }
        this.c = bl2;
        this.d = bl3;
        this.k = bl4;
        if (k2 != null) {
            this.h = -1;
            this.i = -1;
            this.a = new i(k2);
            this.a.b = by;
            this.k = this.a.a;
            this.l = this.a.b;
        }
        this.b = -1;
    }

    public final void a(int n2, int n3, int n4) {
        this.h = n2;
        this.i = n3;
        if (n4 != 0) {
            this.i = true;
            this.e = n4;
        }
        if (this.f > 0) {
            this.h /= 10;
            this.i /= 10;
            this.e /= 10;
        }
        this.j = true;
    }

    public final void a(int n2) {
        this.i = true;
        this.d = n2 * 10;
        this.j = true;
    }

    public final boolean a() {
        return super.a() | this.i;
    }

    public final boolean b() {
        c c2 = this;
        c c3 = c2;
        c3 = this;
        return ax.a(((ax)c2).f / 10, ((ax)c3).g / 10 - this.c, this.k, this.l);
    }

    /*
     * Unable to fully structure code
     */
    public final void a() {
        block31: {
            block34: {
                block32: {
                    block33: {
                        if (this.b != -1) {
                            --this.b;
                            if (this.b < 0) {
                                this.b = 0;
                            }
                        }
                        if (!this.j) {
                            return;
                        }
                        if (!this.l && this.f()) {
                            this.l = true;
                        }
                        if (this.d) {
                            this.n = (byte)this.j;
                            this.o = (byte)this.k;
                        }
                        if (this.i) {
                            this.e -= c.a;
                            this.d += this.e;
                            if (this.d <= 0) {
                                this.e = (-this.e - c.a) * this.m / 100;
                                this.d = 0;
                                this.e = true;
                                if (this.f) {
                                    this.c = true;
                                }
                                if (this.e == 0) {
                                    this.i = false;
                                }
                            }
                            this.c = this.d / 10;
                        }
                        this.b = this.c >= 5;
                        if (this.f > 0) {
                            if (bi.a % (long)this.f == 0L) {
                                if (this.h) {
                                    this.h -= this.h / Math.abs((int)this.h);
                                    if (Math.abs((int)this.h) <= 1) {
                                        this.h = false;
                                    }
                                }
                                if (this.i) {
                                    this.i -= this.i / Math.abs((int)this.i);
                                    if (Math.abs((int)this.i) <= 1) {
                                        this.i = false;
                                    }
                                }
                            }
                        } else if (!this.h || this.h && this.d < 15) {
                            if (this.h) {
                                this.h -= this.h * this.l / 100;
                                if (Math.abs((int)this.h) <= 10) {
                                    this.h = false;
                                }
                            }
                            if (this.i) {
                                this.i -= this.i * this.l / 100;
                                if (Math.abs((int)this.i) <= 10) {
                                    this.i = false;
                                }
                            }
                        }
                        if (this.a != null) {
                            this.a.b();
                        }
                        super.a();
                        if (!this.d) break block31;
                        var1_1 = this;
                        var2_3 = (byte)var1_1.j;
                        var3_4 = var1_1.k;
                        if (!c.a(var2_3, (byte)var3_4)) ** GOTO lbl-1000
                        if (var1_1.n == var2_3) break block32;
                        if (bi.a[var2_3][var3_4].a == null) break block33;
                        v0 = 1;
                        break block34;
                    }
                    if (!var1_1.g || bi.a == null || bi.a[var2_3][var3_4] != 0) break block32;
                    v0 = 1;
                    break block34;
                }
                if (var1_1.o == var3_4) ** GOTO lbl-1000
                if (bi.a[var2_3][var3_4].a != null) {
                    v0 = 2;
                } else if (var1_1.g && bi.a != null && bi.a[var2_3][var3_4] == 0) {
                    v0 = 2;
                } else if (bi.a[var2_3][var3_4].a != null) {
                    v0 = 3;
                } else lbl-1000:
                // 2 sources

                {
                    v0 = var1_2 = 0;
                }
            }
            if (v0 != 0) {
                this.f = (byte)(this.f - this.h);
                this.g -= this.i;
                if (var1_2 == 1) {
                    this.h = -this.h * this.m / 100;
                }
                if (var1_2 == 2) {
                    this.i = -this.i * this.m / 100;
                }
                this.e = (byte)var1_2;
            }
        }
    }

    public final void a(Graphics graphics) {
        c c2;
        if (this.g != 0) {
            if (this.g == b) {
                if (bi.A != null) {
                    c c3 = this;
                    c2 = c3;
                    c2 = this;
                    bi.A.a(((ax)c3).f / 10 - bi.A.c / 2 - bi.j, ((ax)c2).g / 10 - bi.A.d / 2 + 5 - bi.k);
                    bi.A.a(graphics);
                }
            } else if (this.g == c) {
                if (bi.B != null) {
                    bi.B.a = 2;
                    c c4 = this;
                    c2 = c4;
                    c2 = this;
                    bi.B.a(((ax)c4).f / 10 - bi.B.c / 2 - bi.j, ((ax)c2).g / 10 - bi.B.d / 2 + 8 - bi.k);
                    bi.B.a(graphics);
                }
            } else if (this.g == d && bi.C != null) {
                bi.C.a = 2;
                c c5 = this;
                c2 = c5;
                c2 = this;
                bi.C.a(((ax)c5).f / 10 - bi.C.c / 2 - bi.j, ((ax)c2).g / 10 - bi.C.d / 2 + 8 - bi.k);
                bi.C.a(graphics);
            }
        }
        if (this.a == null) {
            super.a(graphics);
            return;
        }
        int n2 = -bi.j;
        int n3 = -bi.k;
        c c6 = this;
        c2 = c6;
        c2 = this;
        this.a.a(graphics, ((ax)c6).f / 10 + n2, ((ax)c2).g / 10 + n3 - this.c);
        if (this.a && bi.bc != null) {
            bi.bc.a = (int)(bi.a % 5L);
            c c7 = this;
            c2 = c7;
            c2 = this;
            bi.bc.a(((ax)c7).f / 10 + n2 - 15, ((ax)c2).g / 10 + n3 - this.c - 3 + this.a.b / 2);
            bi.bc.a(graphics);
        }
    }
}

