/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class aj
extends ax {
    public static byte[] a = new byte[]{3, 2, 1, 0, 0, 0, 0, 1, 2, 3, 3};
    public static byte[] b = new byte[]{3, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 3, 3};
    public boolean a;
    private az a;
    private az b;
    private byte b;
    private byte c;
    private i a;
    private i b;
    private int a;
    private int b;
    private int c;
    private byte d;
    private int d;
    private int e;
    public byte a;
    private boolean c;
    private long a;
    public boolean b;

    private aj(byte by, byte by2, int n2, int n3, int n4, int n5, az az2, az az3, int n6) {
        super((byte)-1, (byte)-1, n2, n3);
        this.b = by;
        this.a = n4;
        switch (this.b) {
            case 1: {
                this.a = new i(bi.l);
                this.a.a(false, false, (byte)0);
                if (bi.E != null) {
                    this.b = new i(bi.E);
                    this.b.a(a, false, false, (byte)0);
                }
                this.c = 0;
                if (n5 < 30) {
                    this.e = 10;
                    break;
                }
                this.e = 20;
                break;
            }
            case 2: {
                if (bi.W != null) {
                    this.a = new i(bi.W);
                    this.a.a(false, false, (byte)1);
                }
                if (bi.B != null) {
                    this.b = new i(bi.B);
                    this.b.a(new byte[]{2}, false, false, (byte)3);
                    this.b = 8;
                }
                this.c = 0;
                this.e = 10;
                break;
            }
            case 3: {
                this.c = true;
                break;
            }
            case 4: 
            case 6: {
                this.a = new i(bi.ar);
                this.a.a(false, false, (byte)1);
                if (bi.H != null) {
                    this.b = new i(bi.H);
                    this.b.a(a, false, false, (byte)0);
                }
                if (bi.au != null) {
                    aj aj2 = this;
                    aj2 = this;
                    new ba((k)bi.au, (int)(this.f / 10), (int)(aj2.g / 10 - 10), (byte)2, (boolean)false, (int)2).c = this.a * 10;
                }
                this.c = 0;
                if (n5 < 30) {
                    this.e = 10;
                    break;
                }
                this.e = 20;
                break;
            }
            case 5: {
                this.a = new i(bi.r);
                this.a.a(false, false, (byte)0);
                if (bi.E != null) {
                    this.b = new i(bi.E);
                    this.b.a(a, false, false, (byte)0);
                }
                this.c = 0;
                this.e = 14;
                break;
            }
            case 7: {
                this.a = new i(bi.w);
                this.a.a(false, false, (byte)0);
                if (bi.E != null) {
                    this.b = new i(bi.E);
                    this.b.a(a, false, false, (byte)0);
                }
                this.c = 0;
                this.e = 14;
                break;
            }
            case 8: {
                this.a = new i(bi.y);
                this.a.a(false, false, (byte)0);
                if (bi.E != null) {
                    this.b = new i(bi.E);
                    this.b.a(a, false, false, (byte)0);
                }
                this.c = 0;
                this.e = n5 < 30 ? 10 : 20;
            }
        }
        this.d = by2;
        if (this.d <= 0) {
            this.d = 1;
        }
        this.d = n5;
        this.a = az2;
        this.b = az3;
        this.c = n6;
        if (bi.d != null) {
            bi.d.addElement(this);
        }
    }

    public static aj a(byte by, byte by2, int n2, int n3, int n4, int n5, az az2, az az3, int n6) {
        if (aj.a((byte)(n2 / 30), (byte)(n3 / 30))) {
            return new aj(by, by2, n2, n3, n4, n5, az2, az3, n6);
        }
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a() {
        if (this.a) {
            return;
        }
        if (this.c) {
            if (bi.b || bi.c()) {
                --this.a;
                if (this.b != null) {
                    if (!this.b.h()) {
                        aj aj2 = this;
                        this.a = true;
                        return;
                    }
                    this.a((byte)(this.b.j ? 1 : 0), (byte)this.b.k);
                    if (this.b.i()) {
                        return;
                    }
                }
                if (this.a >= 0L) {
                    if (az.a == null) return;
                    for (byte by = (byte)(-(this.d - 1)); by < this.d; by = (byte)(by + 1)) {
                        for (byte by2 = (byte)(-(this.d - 1)); by2 < this.d; by2 = (byte)(by2 + 1)) {
                            az[] azArray;
                            if (Math.abs(by) + Math.abs(by2) > this.d || !ax.a((byte)(this.j + by), (byte)(this.k + by2)) || az.a[this.j + by][this.k + by2] == 0 || (azArray = az.a((byte)(this.j + by), (byte)(this.k + by2), 2, null)) == null) continue;
                            for (int n2 = 0; n2 < azArray.length; n2 = (int)((byte)(n2 + 1))) {
                                byte by3 = 0;
                                if (be.a()) {
                                    if (this.a != null) {
                                        by3 = this.a.b;
                                    }
                                } else if (this.b == azArray[n2]) {
                                    if (this.a != null) {
                                        by3 = this.a.b;
                                    }
                                } else if (this.b != null) {
                                    by3 = this.b.b;
                                } else if (this.a != null) {
                                    by3 = this.a.b;
                                }
                                if (azArray[n2].c) continue;
                                boolean bl2 = true;
                                boolean bl3 = false;
                                boolean bl4 = false;
                                if (this.b == azArray[n2]) {
                                    bl3 = true;
                                } else {
                                    if (this.a != null && this.a.c == azArray[n2].c) {
                                        bl4 = true;
                                    }
                                    if (this.a == azArray[n2]) {
                                        bl2 = false;
                                    } else if (be.a()) {
                                        if (this.b != null) {
                                            if (azArray[n2].c != this.b.c) {
                                                bl2 = false;
                                            }
                                        } else if (this.a != null && azArray[n2].c == this.a.c) {
                                            bl2 = false;
                                        }
                                    }
                                }
                                if (!bl2) continue;
                                azArray[n2].a(this.d, by3, this.c, bl3, bl4, true);
                            }
                        }
                    }
                    return;
                }
                aj aj3 = this;
                this.a = true;
                return;
            }
            aj aj4 = this;
            this.a = true;
            return;
        }
        if (this.c == 0 || this.a != null && this.a.b == this.c) {
            int n3;
            int n4;
            int n5;
            this.c = (byte)-1;
            aj aj5 = this;
            aj aj6 = aj5;
            aj6 = this;
            int n6 = aj.a(bi.j + be.c / 2, bi.k + be.d / 2, aj5.f / 10, aj6.g / 10);
            int n7 = aj.a(0, 0, be.c, be.d);
            int n8 = this.e;
            if (n6 < n7 && n7 != 0) {
                n8 = n8 * (100 - n6 * 100 / n7) / 100;
                bi.a(n8, n8);
            }
            if (this.b == 1 || this.b == 4 || this.b == 5 || this.b == 7 || this.b == 8) {
                n5 = 0;
                k k2 = null;
                if (this.b == 1) {
                    k2 = bi.m;
                }
                if (this.b == 8) {
                    k2 = bi.z;
                }
                if (this.b == 4) {
                    k2 = bi.aq;
                }
                if (this.b == 5) {
                    k2 = bi.q;
                }
                if (this.b == 7) {
                    k2 = bi.x;
                }
                n4 = this.b == 4 ? (int)(be.aa / 2) : (int)be.aa;
                n3 = 0;
                if (k2 != null) {
                    for (n6 = 0; !(n6 >= n4 || be.l && !this.e() || this.b); ++n6) {
                        byte by = (byte)(5 + be.a.nextInt(k2.g - 5));
                        if (n5 < 3 && be.a.nextInt(2) == 0) {
                            by = (byte)be.a.nextInt(5);
                            n5 = (byte)(n5 + 1);
                        }
                        if (by <= 1 && (this.b == 5 || this.b == 7)) {
                            if (n3 != 0) {
                                by = (byte)(be.a.nextInt(5) + 2);
                            } else {
                                n3 = 1;
                            }
                        }
                        double d2 = 0.017444444444444446 * (double)(360 / n4 * n6);
                        Object var14_43 = null;
                        long l2 = 0L;
                        Object var17_45 = null;
                        l2 = bi._n();
                        be.a.setSeed((long)d2 + (long)n6 + l2);
                        aj aj7 = this;
                        n7 = aj7.f / 10 + (int)(Math.cos(d2) * (double)(5 + be.a.nextInt(30)));
                        aj7 = this;
                        int n9 = aj7.g / 10 + (int)(Math.sin(d2) * (double)(5 + be.a.nextInt(30)));
                        c c2 = new c(k2, by, -1, -1, n7, n9, by < 5 ? 700 : 400, 80, 10, true, true, false);
                        c2.b = be.a.nextInt(5) != 0 ? 250 + be.a.nextInt(be.ac) : be.ad;
                        bi.a.a(c2, n6 % 3 == 0);
                    }
                }
            }
            if (this.d == 1) {
                this.a(this.j, this.k, this.d, true, this.c, true);
            } else {
                boolean[] blArray = new boolean[4];
                int[][] nArray = new int[this.d << 1][this.d << 1];
                nArray[this.d][this.d] = this.d;
                for (n5 = 1; n5 < this.d; ++n5) {
                    for (int i2 = 0; i2 < 4; ++i2) {
                        if (blArray[i2]) continue;
                        n4 = this.j;
                        n3 = this.k;
                        if (i2 == 0) {
                            n3 += n5;
                        }
                        if (i2 == 1) {
                            n4 -= n5;
                        }
                        if (i2 == 2) {
                            n3 -= n5;
                        }
                        if (i2 == 3) {
                            n4 += n5;
                        }
                        if (aj.a((byte)n4, (byte)n3) && bi.a != null) {
                            if (bi.a[n4][n3].a == null) {
                                if (n5 == 1) {
                                    nArray[this.d + n4 - this.j][this.d + n3 - this.k] = this.d;
                                    continue;
                                }
                                nArray[this.d + n4 - this.j][this.d + n3 - this.k] = (this.d + 1 - n5) * ((this.d - this.d * 25 / 100) / this.d);
                                continue;
                            }
                            nArray[this.d + n4 - this.j][this.d + n3 - this.k] = n5 == 1 ? this.d : (this.d + 1 - n5) * ((this.d - this.d * 25 / 100) / this.d);
                        }
                        blArray[i2] = true;
                    }
                }
                int n10 = 0;
                if (this.d > 5) {
                    n10 = 1;
                }
                for (n5 = -1; n5 <= 1; n5 += 2) {
                    for (int i3 = -1; i3 <= 1; i3 += 2) {
                        n4 = this.j + n5;
                        n3 = this.k + i3;
                        if (!aj.a((byte)n4, (byte)n3) || bi.a == null) continue;
                        if (bi.a[n4][n3].a == null) {
                            nArray[this.d + n4 - this.j][this.d + n3 - this.k] = (this.d - 1) * ((this.d - this.d * 25 / 100) / this.d);
                            if (n10 == 0) continue;
                            n4 = this.j + (n5 << 1);
                            n3 = this.k + i3;
                            if (aj.a((byte)n4, (byte)n3) && bi.a != null && bi.a[n4][n3].a == null) {
                                nArray[this.d + n4 - this.j][this.d + n3 - this.k] = (this.d - 2) * ((this.d - this.d * 25 / 100) / this.d);
                            }
                            if (!aj.a((byte)(n4 = this.j + n5), (byte)(n3 = this.k + (i3 << 1))) || bi.a == null || bi.a[n4][n3].a != null) continue;
                            nArray[this.d + n4 - this.j][this.d + n3 - this.k] = (this.d - 2) * ((this.d - this.d * 25 / 100) / this.d);
                            continue;
                        }
                        nArray[this.d + n4 - this.j][this.d + n3 - this.k] = n5 == 1 ? this.d : (this.d + 1 - n5) * ((this.d - this.d * 25 / 100) / this.d);
                    }
                }
                for (n5 = 0; n5 < this.d << 1; ++n5) {
                    for (int i4 = 0; i4 < this.d << 1; ++i4) {
                        bq[] bqArray;
                        int n11;
                        if (nArray[n5][i4] <= 0 || !aj.a((byte)(n4 = this.j + n5 - this.d), (byte)(n3 = this.k + i4 - this.d))) continue;
                        this.a((byte)n4, (byte)n3, nArray[n5][i4], false, this.c, n5 == this.d && i4 == this.d);
                        if (bi.a[n4][n3].a != null) {
                            if (bi.a[n4][n3].a.c == 0 || bi.a[n4][n3].a.c == aq.e) {
                                n10 = n4 - this.j;
                                int n12 = n3 - this.k;
                                int n13 = 200 / this.d;
                                if (n10 != 0) {
                                    n10 = (this.d - Math.abs(n10)) * n13 * (Math.abs(n10) / n10);
                                }
                                if (n12 != 0) {
                                    n12 = (this.d - Math.abs(n12)) * n13 * (Math.abs(n12) / n12);
                                }
                                bi.a[n4][n3].a.a(n10, n12);
                                if ((bi.b || bi.c()) && bi.a[n4][n3].a.c != 0) {
                                    bi.a[n4][n3].a.a(nArray[n5][i4]);
                                }
                            } else if (bi.b || bi.c()) {
                                bi.a[n4][n3].a.a(nArray[n5][i4]);
                            }
                        }
                        if (bi.a[n4][n3].a != null) {
                            for (n11 = 0; n11 < bi.a[n4][n3].a.length; ++n11) {
                                if (bi.a[n4][n3].a[n11] == null || !bi.a[n4][n3].a[n11].b()) continue;
                                c c3 = bi.a[n4][n3].a[n11];
                                if (!c3.c) continue;
                                n10 = c3.f - this.f;
                                int n14 = c3.g - this.g;
                                int n15 = ax.a(c3.f, c3.g ? 1 : 0, this.f, this.g);
                                if (n15 == 0) {
                                    n15 = 10;
                                }
                                int n16 = (this.d - ax.a(this.j, this.k, n4, n3)) * (100 / this.d);
                                n10 = n16 * (n10 * 100 / n15) / 100;
                                n14 = n16 * (n14 * 100 / n15) / 100;
                                n10 = n10 * 1000 / c3.a;
                                n14 = n14 * 1000 / c3.a;
                                c3.a(n10, n14, 0);
                            }
                        }
                        if (bi.h != null && bi.h.size() > 0) {
                            for (n11 = 0; n11 < bi.h.size(); ++n11) {
                                ba ba2 = (ba)bi.h.elementAt(n11);
                                if (ba2.a != 7 || aj.a(ba2.a / 10, ba2.b / 10, this.f / 10, this.g / 10) >= this.d * 30) continue;
                                ba2.d = 40;
                                ba2.a();
                            }
                        }
                        if (this.c != 7 && this.c != 8 || bq.a == null || !bq.a[n4][n3] || ax.a(this.j, this.k, n4, n3) > 1 || (bqArray = bq.b((byte)n4, (byte)n3)) == null) continue;
                        for (n11 = 0; n11 < bqArray.length; ++n11) {
                            if (bqArray[n11].a != 13) continue;
                            bqArray[n11].b();
                        }
                    }
                }
            }
        }
        super.a();
        if (this.a != null) {
            this.a.b();
        }
        if (this.b != null) {
            this.b.b();
        }
        if (!(this.a == null || this.a.a || this.b != null && this.b.a)) {
            aj aj8 = this;
            this.a = true;
            return;
        }
        if (this.a != null || this.b != null) return;
        aj aj9 = this;
        this.a = true;
    }

    /*
     * Enabled aggressive block sorting
     */
    private void a(byte by, byte n2, int n3, boolean bl2, int n4, boolean bl3) {
        Object var7_7 = null;
        if (bi._a0()) {
            return;
        }
        if (bi.b || bi.c()) {
            if (n3 == 0) {
                return;
            }
            int n5 = 0;
            Vector<az> vector = null;
            if (bl2) {
                n5 = 4;
                vector = new Vector<az>();
            }
            for (byte by2 = -1; by2 < n5; by2 = (byte)(by2 + 1)) {
                int n6;
                byte by3;
                if (by2 != -1) {
                    by3 = b.a(by2, by);
                    if (!ax.a(by3, (byte)(n6 = (int)b.b(by2, (byte)n2)))) {
                        continue;
                    }
                } else {
                    by3 = by;
                    n6 = n2;
                }
                az[] azArray = this.b != null ? this.b : this.a;
                if ((azArray = az.a(by3, (byte)n6, 2, (az)azArray)) == null) continue;
                block7: for (n6 = 0; n6 < azArray.length; ++n6) {
                    az az2 = azArray[n6];
                    if (az2 == null) continue;
                    if (bl2) {
                        switch (by2) {
                            case 0: {
                                az az3 = az2;
                                if (((ax)az3).g / 10 % 30 <= 10) break;
                                continue block7;
                            }
                            case 1: {
                                az az4 = az2;
                                if (((ax)az4).f / 10 % 30 >= 20) break;
                                continue block7;
                            }
                            case 2: {
                                az az5 = az2;
                                if (((ax)az5).g / 10 % 30 >= 20) break;
                                continue block7;
                            }
                            case 3: {
                                az az6 = az2;
                                if (((ax)az6).f / 10 % 30 > 10) continue block7;
                            }
                        }
                        if (vector.indexOf(az2) != -1) continue;
                    }
                    int n7 = -1;
                    if (az2 != null && this.b != null) {
                        n7 = az2.b == this.b.b ? (int)this.a.b : (int)this.b.b;
                    }
                    if (this.a != 0) {
                        if (!az2.l) {
                            az2.a(n3 / 3, n7, n4, false);
                        } else {
                            az2.a(n3, n7, n4, false);
                        }
                        if (!az2.k && az2.l) {
                            az2.a(this.a);
                        }
                    } else {
                        az2.a(n3, n7, n4, bl3);
                    }
                    if (!bl2) continue;
                    vector.addElement(az2);
                }
            }
        }
    }

    public final void a(int n2, az az2) {
        if (bi.b || bi.c()) {
            this.c = true;
            this.a = n2;
            this.b = az2;
            return;
        }
        aj aj2 = this;
        this.a = true;
    }

    public final void a(Graphics graphics) {
        aj aj2;
        if (this.b != null && this.b.a) {
            aj aj3 = this;
            aj2 = aj3;
            aj2 = this;
            this.b.a(graphics, aj3.f / 10 - bi.j, aj2.g / 10 + this.b - bi.k);
        }
        if (this.a != null && this.a.a) {
            aj aj4 = this;
            aj2 = aj4;
            aj2 = this;
            this.a.a(graphics, aj4.f / 10 - bi.j, aj2.g / 10 - this.a - bi.k);
        }
    }
}

