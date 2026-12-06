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
public final class bo {
    public boolean a;
    private int o;
    private int p;
    private int q;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    private l a;
    public int i;
    public int j;
    public int k;
    public int l;
    public String a = "";
    public boolean b;
    public int m;
    private int r;
    private int s;
    private boolean d;
    public boolean c;
    public int n;
    private int t;
    private int u;

    public bo(int n2, l l2, int n3, int n4, String string) {
        this.g = n2;
        this.a = l2;
        this.h = n3;
        this.i = 0;
        this.a = string;
        this.c();
    }

    public bo(int n2, l l2, int n3, int n4) {
        this.g = n2;
        this.a = l2;
        this.h = n3;
        this.i = n4;
        this.c();
    }

    private void c() {
        if (this.h == 10) {
            this.e = be.b() / 10;
        } else if (this.h == 24) {
            this.e = be.a() / 10;
        } else if (this.h == 11) {
            this.e = be.k ? 1 : 0;
        } else if (this.h == 37) {
            this.e = be.h ? 1 : 0;
        } else if (this.h == 18) {
            this.e = be.l ? 0 : 1;
        } else if (this.h == 60) {
            this.e = be.o ? 1 : 0;
        } else if (this.h == 29) {
            this.e = be.V;
        } else if (this.h == 28) {
            this.e = be.U;
        } else if (this.h == 27) {
            this.e = be.T;
        } else if (this.h == 33) {
            this.a = be.g;
        } else if (this.h == 39) {
            this.a = "SMS = " + this.a.b() + bq.a(0);
        } else if (this.h == 17) {
            this.e = be.e;
        } else if (this.h == 47) {
            this.e = be.m ? 1 : 0;
        } else if (this.h == 43) {
            this.e = be.g ? 1 : 0;
        } else if (this.h == 30) {
            this.e = be.n ? 1 : 0;
        } else if (this.h == 58) {
            this.e = be.g;
        } else if (this.h == 59) {
            this.e = be.h;
        } else if (this.h == 57) {
            this.e = be.f;
        }
        if (this.e()) {
            this.u = 18;
            if (this.u < be.a.getHeight() + 4) {
                this.u = be.a.getHeight() + 4;
            }
            this.t = 120;
            return;
        }
        if (this.h == 51) {
            this.t = l.h.c;
            this.u = l.h.d;
            return;
        }
        if (this.h == 54) {
            this.t = be.c - 14;
            if (this.a.b && this.a.w >= 0) {
                this.u = a.b(this.a, this.a()) + 10;
                return;
            }
            this.u = be.a.a(this.a, this.a()) + 10;
            return;
        }
        if (this.h == 21) {
            this.t = l.g.c;
            this.u = l.g.d;
            return;
        }
        if (this.h == 34) {
            this.t = l.i.c;
            this.u = l.i.d;
            return;
        }
        this.t = this.a.g;
        this.u = this.a.h;
    }

    public final int a() {
        if (this.h == 53 && this.a.r == this.h) {
            return this.a.g;
        }
        return this.t;
    }

    public final int b() {
        if (this.h == 53 && this.a.r == this.h) {
            return this.a.h;
        }
        return this.u;
    }

    public final int c() {
        if (this.e()) {
            return this.b() + 6;
        }
        return this.b();
    }

    private boolean e() {
        return this.h == 49 || this.h == 50 || this.h == 52 || this.h == 53 && this.a.r != this.h;
    }

    /*
     * Unable to fully structure code
     */
    public final void a(Graphics var1_1, int var2_2, int var3_3) {
        block155: {
            block154: {
                var10_4 = this;
                var4_7 = var10_4.p;
                var10_4 = this;
                var5_8 = var10_4.q;
                if (this.d()) {
                    var4_7 = be.c / 2 - var2_2;
                }
                var6_9 = var4_7 + var2_2 - this.a() / 2;
                var7_10 = var5_8 + var3_3 - this.b() / 2;
                this.c = var4_7 + var2_2;
                this.d = var5_8 + var3_3;
                var9_11 = var3_3;
                var8_15 = var2_2;
                v0 = var11_18 = this;
                var10_4 = v0;
                var10_4 = var11_18;
                var14_21 = var11_18.b();
                var13_22 = var11_18.a();
                var12_23 = var10_4.q + var9_11 - var11_18.b() / 2;
                var11_19 = v0.p + var8_15 - var11_18.a() / 2;
                var10_5 = be.d;
                var9_11 = be.c;
                var8_15 = 0;
                var8_15 = 0;
                if (!(0 < var13_22 + var11_19 && var9_11 > var11_19 && var14_21 + var12_23 > 0 && var12_23 < var10_5)) {
                    return;
                }
                if (this.h == 54) {
                    if (this.a.b && this.a.w >= 0) {
                        var1_1.setColor(255, 255, 255);
                        a.a(var1_1, this.a, var4_7 + var2_2, var7_10, this.a(), 2);
                        this.c = var4_7 + var2_2;
                        this.d = var7_10;
                        return;
                    }
                    be.a.a(var1_1, this.a, var4_7 + var2_2 - 2, var7_10, this.a(), 2);
                    this.c = var4_7 + var2_2 - 2;
                    this.d = var7_10;
                    return;
                }
                if (this.e()) {
                    var8_16 = this.a;
                    if (!var8_16.equals("")) {
                        if (this.a.b && this.a.w >= 0) {
                            if (this.g == this.a.o) {
                                this.a(var1_1, var8_16, var5_8 + var3_3, this.u);
                            }
                            var1_1.setColor(255, 255, 255);
                            a.a(var1_1, var8_16, (be.c - be.a.stringWidth(var8_16)) / 2, var5_8 + 3 + var3_3, -1, 0);
                            this.c = (be.c - be.a.stringWidth(var8_16)) / 2;
                            this.d = var5_8 + var3_3 + 3;
                            return;
                        }
                        var9_11 = be.a.a(var8_16);
                        if (this.a.o != this.g || this.b || !this.a()) {
                            var8_16 = be.a.c + "~" + var8_16;
                        } else if (this.g == this.a.o) {
                            this.a(var1_1, var8_16, var5_8 + var3_3, this.u);
                        }
                        be.a.a(var1_1, var8_16, (be.c - var9_11) / 2, var5_8 + 3 + var3_3, -1, 0);
                        this.c = (be.c - var9_11) / 2;
                        this.d = var5_8 + var3_3 + 3;
                    }
                    return;
                }
                if (this.h == 21) {
                    l.g.a = this.a.o == this.g ? 0 : 2 + this.e;
                    l.g.a(var6_9, var7_10);
                    l.g.a(var1_1);
                    this.c = var6_9;
                    this.d = var7_10;
                    var8_17 = this.a();
                    if (!var8_17.equals("")) {
                        if (this.a.o != this.g || this.b || !this.a()) {
                            var8_17 = be.a.c + "~" + var8_17;
                        }
                        be.a.a(var1_1, var8_17, var6_9 + this.a() + 4, var5_8 - be.a.a() / 2 + var3_3, -1, 0);
                        this.c = var6_9 + this.a() + 4;
                        this.d = var5_8 - be.a.a() / 2 + var3_3;
                    }
                    return;
                }
                if (this.h == 34) {
                    var8_15 = this.f();
                    if (this.e == 0 && var8_15 != 4) {
                        l.j.a(var4_7 + var2_2, var5_8 + var3_3);
                        l.j.a = var8_15;
                        l.j.a(var1_1);
                        this.c = var4_7 + var2_2;
                        this.d = var5_8 + var3_3;
                    } else {
                        l.i.a(var4_7 + var2_2, var5_8 + var3_3);
                        l.i.a = var8_15;
                        l.i.a(var1_1);
                        this.c = var4_7 + var2_2;
                        this.d = var5_8 + var3_3;
                    }
                    if (this.g <= 14 && this.a.a.m == this.g - 1) {
                        l.i.a(var4_7 + var2_2, var5_8 + var3_3);
                        l.i.a = 0;
                        l.i.a(var1_1);
                    } else if (this.a.a.n == this.g - 1) {
                        l.i.a(var4_7 + var2_2, var5_8 + var3_3);
                        l.i.a = 1;
                        l.i.a(var1_1);
                    }
                    if (this.e != 0) {
                        if (this.e == -1) {
                            var1_1.drawImage(l.c, var4_7 + var2_2 + 39 - l.c.getWidth(), var5_8 + var3_3 + 30, 0);
                            return;
                        }
                        a.a(var1_1, "" + this.e, var4_7 + var2_2 + 39, var5_8 + var3_3 + 30, 1);
                    }
                    return;
                }
                if (this.h == 51) {
                    l.h.a = 22;
                    l.h.b = 0;
                    l.h.a(var6_9, var7_10);
                    l.h.a(var1_1);
                    l.h.b = 0;
                    this.c = var6_9;
                    this.d = var7_10;
                    return;
                }
                var8_15 = 4;
                if (!this.d()) {
                    if (this.b) {
                        var8_15 = 3 - this.m;
                        if (var8_15 < 0) {
                            var8_15 = 0;
                        }
                    } else if (this.a.o == this.g) {
                        if (this.c()) {
                            if (this.k % 2 == 1) {
                                this.a(var1_1, 1, var4_7 + var2_2 - this.s - this.a.p, var5_8 + var3_3 - this.a.q / 2);
                                this.a(var1_1, 3, var4_7 + var2_2 + this.r, var5_8 + var3_3 - this.a.q / 2);
                            } else {
                                this.a(var1_1, 4, var4_7 + var2_2 - this.a.p / 2, var5_8 + var3_3 - this.r - this.a.q);
                                this.a(var1_1, 2, var4_7 + var2_2 - this.a.p / 2, var5_8 + var3_3 + this.s);
                            }
                        }
                        var8_15 = 5;
                    } else if (this.n > 0) {
                        var8_15 = this.n + 5;
                    }
                }
                var1_1.drawRegion(l.e, var8_15 * this.a(), 0, this.a(), this.b(), 0, var6_9, var7_10, 0);
                if (this.h != 42 && this.h != 36) break block154;
                l.a.a = 80;
                l.a.a(var6_9 + this.a.i, var7_10 + this.a.j);
                l.a.a(var1_1);
                this.c = var6_9 + this.a.i;
                this.d = var7_10 + this.a.j;
                var9_11 = this.h == 42 ? this.f() : h.a[this.g - l.u];
                if (var9_11 != -1) {
                    if (this.a.o != this.g) {
                        l.j.a = var9_11;
                        l.j.a(var6_9 + this.a.k, var7_10 + this.a.l);
                        l.j.a(var1_1);
                        this.c = var6_9 + this.a.k;
                        this.d = var7_10 + this.a.l;
                    } else {
                        l.i.a = var9_11;
                        l.i.a(var6_9 + this.a.k, var7_10 + this.a.l);
                        l.i.a(var1_1);
                        this.c = var6_9 + this.a.k;
                        this.d = var7_10 + this.a.l;
                    }
                }
                if (this.h == 36) {
                    l.l.a = this.a.o != this.g ? 1 : 0;
                    l.l.a(var6_9 + 32, var7_10 + 36);
                    l.l.a(var1_1);
                    this.c = var6_9 + 32;
                    this.d = var7_10 + 36;
                    if (!this.b) {
                        var8_15 = this.g - l.u;
                        if (this.c() && this.a.o == this.g) {
                            var9_11 = this.r - 5;
                            if (var9_11 < -10) {
                                var9_11 = -10;
                            }
                        } else {
                            var9_11 = -5;
                        }
                        var10_6 = this;
                        be.a.a(var1_1, "" + this.e + "/" + h.a(var8_15), (var9_11 += this.a() + var6_9) + 3, var10_6.q + var3_3 - be.a.a() / 2, -1, 0);
                        this.c = var6_9 + 3;
                        var10_6 = this;
                        this.d = var10_6.q + var3_3 - this.u / 2;
                    }
                }
                break block155;
            }
            var9_11 = -1;
            if (this.h == 1) {
                var9_11 = 0;
            } else if (this.h == 3) {
                var9_11 = 1;
            } else if (this.h == 26) {
                var9_11 = 2;
            } else if (this.h == 29) {
                var9_11 = this.e + 3;
            } else if (this.h == 28) {
                var9_11 = 6;
            } else if (this.h == 27) {
                var9_11 = 7;
            } else if (this.h == 57) {
                var9_11 = this.e == 0 ? 11 : this.e + 7;
            } else if (this.h == 58) {
                var9_11 = this.e == 0 ? 13 : 12;
            } else if (this.h == 59) {
                var9_11 = this.e != 2 ? (this.e == 0 ? 15 : 14) : 65;
            } else if (this.h == 4) {
                var9_11 = 16;
            } else if (this.h == 23) {
                var9_11 = this.a.a.a == 1 && this.a.a.a() > 0 ? 16 : 74;
            } else if (this.h == 5) {
                var9_11 = 17;
            } else if (this.h == 33) {
                var9_11 = 18;
            } else if (this.h == 56) {
                var9_11 = 19;
            } else if (this.h == 30) {
                var9_11 = this.e == 0 ? 21 : 20;
            } else if (this.h == 9) {
                var9_11 = 22;
            } else if (this.h == 24) {
                var9_11 = this.e + 23;
            } else if (this.h == 10) {
                var9_11 = this.e + 34;
            } else if (this.h == 11) {
                var9_11 = this.e == 0 ? 45 : 46;
            } else if (this.h == 37) {
                var9_11 = this.e == 0 ? 76 : 75;
            } else if (this.h == 18) {
                var9_11 = this.e == 1 ? 47 : 49;
            } else if (this.h == 60) {
                var9_11 = this.e == 0 ? 51 : 50;
            } else if (this.h == 47) {
                var9_11 = this.e == 0 ? 52 : 53;
            } else if (this.h == 25 || this.h == 0 && this.a.r == 25) {
                var9_11 = 54;
            } else if (this.h == 43) {
                var9_11 = this.e == 0 ? 66 : 81;
            } else if (this.h == 38) {
                var9_11 = 55;
            } else if (this.h == 35) {
                var9_11 = 56;
            } else if (this.h == 13 || this.h == 20) {
                var9_11 = 57;
            } else if (this.h == 15) {
                var9_11 = 58;
            } else if (this.h == 16) {
                var9_11 = 59;
            } else if (this.h == 31) {
                var9_11 = this.a.r == 42 && l.a != false ? 16 : 60;
            } else if (this.h == 0 && (this.a.r == 45 || this.a.r == 46)) {
                var9_11 = 0;
            } else if (this.h == 19 || this.h == 22) {
                var9_11 = 62;
            } else if (this.h == 2) {
                var9_11 = 61;
            } else if (this.h == 32) {
                var9_11 = this.a.r == 63 ? 61 : 63;
            } else if (this.h == 0) {
                var9_11 = 63;
            } else if (this.h == 14) {
                var9_11 = 67;
            } else if (this.h == 61) {
                var9_11 = 68;
            } else if (this.h == 62) {
                var9_11 = 69;
            } else if (this.h == 53) {
                var9_11 = 70;
            } else if (this.h == 55) {
                var9_11 = 71;
            } else if (this.h == 39) {
                var9_11 = 77;
            } else if (this.h == 40) {
                var9_11 = 79;
            } else if (this.h == 41) {
                var9_11 = 78;
            } else if (this.h == 17) {
                var9_11 = 73;
            } else if (this.h == 44) {
                var9_11 = 82;
            } else if (this.h == 64) {
                var9_11 = 88;
            }
            var8_15 = var6_9 + this.a.i;
            var10_5 = var7_10 + this.a.j;
            this.c = var6_9;
            this.d = var7_10;
            if (var9_11 == -1) break block155;
            if (!this.a()) ** GOTO lbl-1000
            if (this.a.o != this.g) {
                var11_20 = this;
                ** if (var11_20.g == -2 || this.d()) goto lbl-1000
            }
            ** GOTO lbl-1000
lbl-1000:
            // 2 sources

            {
                l.b.a = var9_11;
                l.b.a(var8_15, var10_5);
                l.b.a(var1_1);
                ** GOTO lbl334
            }
lbl-1000:
            // 2 sources

            {
                l.a.a = var9_11;
                l.a.a(var8_15, var10_5);
                l.a.a(var1_1);
            }
        }
        if (this.h == 27) {
            var9_12 = "" + this.e;
            if (this.a.o != this.g || this.b || !this.a()) {
                var9_12 = be.a.c + "~" + var9_12;
            }
            be.a.a(var1_1, var9_12, var4_7 + var2_2 + 6, var5_8 + var3_3, -1, 2);
        } else if (this.h == 17) {
            var9_13 = "" + (this.e + 1);
            if (this.a.o != this.g || this.b || !this.a()) {
                var9_13 = be.a.c + "~" + var9_13;
            }
            be.a.a(var1_1, var9_13, var4_7 + var2_2 - 1, var5_8 + var3_3 - 5, -1, 2);
        }
        if (!this.a() && !this.b && this.h != 42 && this.h != 36) {
            l.c.a = 1;
            l.c.a(var6_9, var7_10);
            l.c.a(var1_1);
        } else if ((this.h == 38 || this.h == 13) && be.f && !this.b) {
            l.c.a = 0;
            l.c.a(var6_9, var7_10);
            l.c.a(var1_1);
        }
        if (!this.b) {
            var9_14 = this.a();
            if (this.h == 53) {
                var9_14 = this.a;
            }
            if (!var9_14.equals("")) {
                if (this.a.o != this.g || this.b || !this.a()) {
                    var9_14 = be.a.c + "~" + var9_14;
                }
                if (this.c() && this.a.o == this.g) {
                    var8_15 = this.r - 5;
                    if (var8_15 < -10) {
                        var8_15 = -10;
                    }
                } else {
                    var8_15 = -5;
                }
                if (this.k % 2 == 0 || this.h == 53) {
                    be.a.a(var1_1, var9_14, var4_7 + var2_2 + 2, var7_10 + this.b() + var8_15 + 5, -1, 2);
                    return;
                }
                be.a.a(var1_1, var9_14, var6_9 + this.a() + var8_15, var5_8 - be.a.a() / 2 + var3_3, -1, 0);
            }
        }
    }

    private int f() {
        boolean bl2 = true;
        int n2 = 4;
        if (this.h == 34) {
            if (this.g <= 14) {
                if (this.a.a.a[this.g - 1] == 0 && !be.a[n2 = this.g - 1]) {
                    bl2 = false;
                }
                n2 = this.g + 4;
            } else {
                if (this.a.a.d[this.g - 1 - 14] == 0 && !be.b[n2 = this.g - 1 - 14]) {
                    bl2 = false;
                }
                n2 = this.g + 4;
            }
        } else if (this.h == 42) {
            int cfr_ignored_0 = 14 + l.t - 1;
            n2 = this.g - l.t + 6;
        }
        if (!(be.a && this.h == 42 || bl2)) {
            n2 = 4;
        }
        return n2;
    }

    public final boolean a() {
        if (this.a) {
            return false;
        }
        if ((this.h == 4 || this.h == 5 || this.h == 26) && l.d) {
            return false;
        }
        if (this.h == 10 && !q.a) {
            return false;
        }
        if (this.h == 24 && !q.b) {
            return false;
        }
        if (this.h == 34 && this.a.a != null) {
            if (this.g <= 14) {
                if (this.a.a.a[this.g - 1] == 0) {
                    return false;
                }
            } else {
                if (this.a.a.d[this.g - 1 - 14] == 0) {
                    return false;
                }
                if (this.g - 1 - 14 == 0 && this.a.a.p >= this.a.a.o) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void a() {
        int n2;
        int n3 = 4;
        if (this.b) {
            n3 = 2;
        }
        if (this.m > 0) {
            ++this.m;
            if (this.m > 3) {
                this.b = false;
            }
        }
        int n4 = this.a;
        int n5 = this.b;
        if (this.p != n4) {
            n2 = (n4 - this.p) / n3;
            if (n2 == 0) {
                n2 = this.p > n4 ? -1 : 1;
            }
            this.p += n2;
        }
        if (this.q != n5) {
            n2 = (n5 - this.q) / n3;
            if (n2 == 0) {
                n2 = this.q > n5 ? -1 : 1;
            }
            this.q += n2;
        }
        n2 = this.k % 2 == 1 ? this.a() / 2 - 14 : this.b() / 2 - 14;
        if (this.d) {
            if (this.r > 0) {
                this.r -= 4;
            }
        } else if (this.r < n2) {
            this.r += 4;
        }
        if (this.c) {
            if (this.s > 0) {
                this.s -= 4;
            }
        } else if (this.s < n2) {
            this.s += 4;
        }
        if (this.m == 0 && this.p == n4 && this.q == n5) {
            this.m = 1;
        }
        if (this.a.o == this.g) {
            this.o = 0;
            return;
        }
        ++this.o;
        if (this.o > 9) {
            this.o = 9;
        }
    }

    public final boolean b() {
        if (this.h == 21 && this.a.c != -1 && this.a.c != this.g) {
            return false;
        }
        if (this.a.o == -1 || this.a.a[this.a.o] == null || this.a.a[this.a.o].i == -1) {
            return false;
        }
        boolean bl2 = this.b || this.i == this.a.a[this.a.o].i || this.i == this.a.a[this.a.a[this.a.o].i].i || this.i == this.a.o;
        if (!bl2 && this.a.a[this.a.a[this.a.o].i].i != -1) {
            return this.i == this.a.a[this.a.a[this.a.a[this.a.o].i].i].i;
        }
        return bl2;
    }

    public final boolean c() {
        if (!this.a()) {
            return false;
        }
        return this.h == 10 || this.h == 24 || this.h == 47 || this.h == 43 || this.h == 11 || this.h == 18 || this.h == 37 || this.h == 27 || this.h == 29 || this.h == 28 || this.h == 42 || this.h == 36 || this.h == 58 || this.h == 59 || this.h == 57 || this.h == 30 || this.h == 60 || this.h == 17;
    }

    private int g() {
        if (this.h == 10 || this.h == 24) {
            return 10;
        }
        if (this.h == 11 || this.h == 47 || this.h == 58 || this.h == 30 || this.h == 60 || this.h == 37 || this.h == 43) {
            return 1;
        }
        if (this.h == 18) {
            return 1;
        }
        if (this.h == 27) {
            return 10;
        }
        if (this.h == 28) {
            return this.a.a.length - 1;
        }
        if (this.h == 29 || this.h == 59) {
            return 2;
        }
        if (this.h == 42) {
            if (this.e != -1 && (this.g < 14 + l.t - 1 ? this.a.a() / bq.c[this.g - l.t + 1] > 0 : this.a.a() / bq.d[this.g - l.t - 14 + 1] > 0)) {
                return this.e + 1;
            }
            return this.e;
        }
        if (this.h == 36) {
            int n2 = this.g - l.u;
            if (h.a(n2) <= this.e) {
                return this.e;
            }
            if (this.a.a() / 100 > 0) {
                return h.a(n2);
            }
            return this.e;
        }
        if (this.h == 17) {
            return l.a;
        }
        if (this.h == 57) {
            return 3;
        }
        return 0;
    }

    private int h() {
        if (this.h == 42) {
            if (this.e == -1) {
                return this.e;
            }
            return this.f;
        }
        if (this.h == 36) {
            return this.f;
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(int n2, boolean bl2) {
        block34: {
            block37: {
                block36: {
                    block35: {
                        if (this.h != 42) break block35;
                        if (this.g < 14 + l.t - 1) {
                            int n3 = this.g - l.t + 1;
                            if (n2 <= 0 || this.a.a() < bq.c[n3] * n2) {
                                if (n2 >= 0) return;
                                if (this.e <= this.h()) return;
                            }
                            this.a.h(-bq.c[n3] * n2);
                            if (l.a && !this.a.c) {
                                int n4 = n3;
                                l.a[n4] = l.a[n4] + bq.a[n3] * n2;
                            } else {
                                int n5 = n3;
                                this.a.a.a[n5] = this.a.a.a[n5] + bq.a[n3] * n2;
                            }
                            this.e += bq.a[n3] * n2;
                            be.a.a(be.l, 1);
                            break block34;
                        } else {
                            int n6 = this.g - l.t - 14 + 1;
                            if (n2 <= 0 || this.a.a() < bq.d[n6] * n2) {
                                if (n2 >= 0) return;
                                if (this.e <= this.h()) return;
                            }
                            this.a.h(-bq.d[n6] * n2);
                            if (l.a && !this.a.c) {
                                int n7 = n6;
                                l.b[n7] = l.b[n7] + bq.b[n6] * n2;
                            } else {
                                int n8 = n6;
                                this.a.a.d[n8] = this.a.a.d[n8] + bq.b[n6] * n2;
                            }
                            this.e += bq.b[n6] * n2;
                            be.a.a(be.l, 1);
                        }
                        break block34;
                    }
                    if (this.h != 36) break block36;
                    int n9 = this.g - l.u;
                    int n10 = n2 * 100;
                    if (n2 <= 0 || this.a.a() < n10 || this.e + n2 > this.g()) {
                        if (n2 >= 0) return;
                        if (this.e <= this.h()) return;
                    }
                    this.a.h(-n10);
                    if (l.a && !this.a.c) {
                        int n11 = n9;
                        l.c[n11] = l.c[n11] + n2;
                    } else {
                        int n12 = n9;
                        this.a.a.c[n12] = this.a.a.c[n12] + n2;
                    }
                    be.b(n2);
                    this.e += n2;
                    be.a.a(be.l, 1);
                    break block34;
                }
                if (!bl2) break block37;
                this.e += n2;
                if (this.e < this.h()) {
                    this.e = this.g();
                    break block34;
                } else if (this.e > this.g()) {
                    this.e = this.h();
                }
                break block34;
            }
            if (this.e == this.h() && n2 < 0) {
                return;
            }
            if (this.e == this.g() && n2 > 0) {
                return;
            }
            this.e += n2;
        }
        this.d = this.e == this.g();
        boolean bl3 = this.c = this.e == this.h();
        if (this.h == 10) {
            int n13 = be.b();
            be.R = this.e * 10;
            if (n13 == 0 && be.R != 0) {
                be.i = true;
                this.a.n();
                return;
            }
            if (be.b() == 0) {
                be.a.d();
                return;
            }
            be.a.a();
            return;
        }
        if (this.h == 24) {
            be.S = this.e * 10;
            if (this.e > 0) {
                be.j = true;
            }
            if (be.a == null) return;
            be.a.b();
            if (be.a() <= 0) return;
            be.a.a(be.f, 1);
            return;
        }
        if (this.h == 11) {
            be.k = this.e == 1;
            if (!be.k) return;
            w.a(200, 1);
            return;
        }
        if (this.h == 37) {
            be.h = this.e == 1;
            return;
        }
        if (this.h == 18) {
            be.l = this.e == 0;
            return;
        }
        if (this.h == 60) {
            be.o = this.e == 1;
            return;
        }
        if (this.h == 27) {
            be.T = this.e;
            return;
        }
        if (this.h == 29) {
            be.V = this.e;
            be.a = (byte)this.e;
            be.U = 0;
            this.a.g();
            return;
        }
        if (this.h == 28) {
            be.U = this.e;
            return;
        }
        if (this.h == 47) {
            be.m = this.e == 1;
            return;
        }
        if (this.h == 43) {
            be.g = this.e == 1;
            return;
        }
        if (this.h == 58) {
            be.g = (byte)this.e;
            return;
        }
        if (this.h == 57) {
            be.f = (byte)this.e;
            return;
        }
        if (this.h == 30) {
            be.n = this.e == 1;
            be.c = this.e == 1;
            return;
        }
        if (this.h == 59) {
            be.h = (byte)this.e;
            return;
        }
        if (this.h != 17) return;
        be.e = (byte)this.e;
    }

    public final void b() {
        this.r = 0;
        this.s = 0;
        this.d = this.e == this.g();
        this.c = this.e == this.h();
    }

    private void a(Graphics graphics, int n2, int n3, int n4) {
        graphics.drawRegion(l.f, (n2 - 1) * this.a.p, 0, this.a.p, this.a.q, 0, n3, n4, 0);
    }

    private void a(Graphics graphics, String string, int n2, int n3) {
        int n4;
        n2 -= l.k.d - n3 >> 1;
        if (this.a.b && this.a.w >= 2) {
            n4 = a.b(string);
            ++n2;
        } else {
            n4 = be.a.a(string);
            if (!this.a.b) {
                --n2;
            }
        }
        for (n3 = 0; n3 <= n4; n3 += l.k.c) {
        }
        n4 = (be.c - n3) / 2 - l.k.c;
        l.k.a = 0;
        l.k.a(n4, n2);
        l.k.a(graphics);
        n4 += l.k.c;
        while (n4 < (be.c + n3) / 2) {
            l.k.a = 1;
            l.k.a(n4, n2);
            l.k.a(graphics);
            n4 += l.k.c;
        }
        l.k.a = 2;
        l.k.a(n4, n2);
        l.k.a(graphics);
    }

    public final void a(int n2) {
        this.p = n2;
    }

    public final void b(int n2) {
        this.q = n2;
    }

    public final int d() {
        return this.p;
    }

    public final int e() {
        return this.q;
    }

    public final String a() {
        if (this.h == 33 || this.h == 39) {
            return this.a;
        }
        if (this.h == 28) {
            return this.a.a[this.e];
        }
        if (this.h == 21) {
            return this.a;
        }
        if (this.h == 55 && this.a.r == this.h && this.a.a == null) {
            return "+" + this.a;
        }
        if (this.h == 42) {
            return "" + this.e;
        }
        return "";
    }

    public final boolean d() {
        return this.h == 61 || this.h == 62;
    }

    public final String b() {
        if (this.a.r == 49) {
            return "";
        }
        if (this.h == 29) {
            return bt.b(this.e);
        }
        if (this.h == 64) {
            return bt.b(39);
        }
        if (this.h == 59) {
            return bt.b(this.e + 3);
        }
        String string = bt.a(this.h);
        if (this.h == 10 || this.h == 24) {
            string = this.e == 0 ? string + ": " + bt.b(7) : string + ": " + this.e;
        } else if (this.h == 47 || this.h == 11 || this.h == 37 || this.h == 43) {
            string = this.e == 0 ? string + ": " + bt.b(7) : string + ": " + bt.b(6);
        } else if (this.h == 18) {
            string = this.e == 0 ? string + ": " + bt.b(8) : string + ": " + bt.b(10);
        } else if (this.h == 58) {
            string = string + ": " + bt.b(12 + this.e);
        } else if (this.h == 57) {
            string = this.e == 0 ? string + ": " + bt.b(14) : string + ": " + bt.b(7 + this.e);
        } else if (this.h == 60) {
            string = this.e == 0 ? string + ": " + bt.b(8) : string + ": " + bt.b(10);
        } else if (this.h == 30) {
            string = this.e == 1 ? string + ": " + bt.b(6) : string + ": " + bt.b(7);
        }
        return string;
    }

    static {
        int[] nArray = new int[]{16, 9, 3, 0, 0, 4, 10, 17, 24, 28};
        int[] nArray2 = new int[]{29, 28, 24, 18, 10, 4, 0, 0, 3, 9};
    }
}

