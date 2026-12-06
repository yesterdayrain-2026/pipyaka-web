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
public final class br
extends ax {
    private static int[] a = new int[]{0, 0, 60, 90, 90, 60, 0, 60, 60, 60, 90, 60, 60, 60, 60, 60, 0};
    public boolean a;
    public boolean b;
    public i a;
    public byte a;
    private boolean d;
    private byte c;
    private byte d;
    public boolean c;
    private boolean e;
    private boolean f;
    public static byte[][] a;
    private boolean g = true;
    public int a;
    public int b;
    private int e;
    public byte b;
    public az a;
    private int[] b;
    public int c = 0;
    public int d = 0;

    public br(byte by, byte by2, byte by3, boolean n2) {
        super((byte)-1, (byte)-1, by2 * 30 + 15, by3 * 30 + 15);
        this.a = by;
        by = 0;
        this.c = n2;
        switch (this.a) {
            case 1: {
                this.a = new i(bi.az);
                this.c = (byte)-7;
                this.d = (byte)-2;
                break;
            }
            case 2: {
                this.a = new i(bi.ab);
                n2 = be.a.nextInt(4);
                this.a.b = n2 < 2 ? (byte)n2 : (byte)(this.a.a.g - 1 - (n2 - 2));
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 3: {
                this.a = new i(bi.ac);
                n2 = be.a.nextInt(4);
                this.a.b = n2 < 2 ? (byte)n2 : (byte)(this.a.a.g - 1 - (n2 - 2));
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 12: {
                this.a = new i(bi.aa);
                n2 = be.a.nextInt(4);
                this.a.b = n2 < 2 ? (byte)n2 : (byte)(this.a.a.g - 1 - (n2 - 2));
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 4: {
                this.a = new i(bi.ae);
                this.a.b = (byte)be.a.nextInt(this.a.a.g);
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 5: {
                this.a = new i(bi.ag);
                this.a.b = (byte)be.a.nextInt(this.a.a.g);
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 6: {
                this.a = new i(bi.ak);
                by = 1;
                this.b = new int[10];
                break;
            }
            case 7: {
                this.a = new i(bi.V);
                this.a.b = (byte)be.a.nextInt(this.a.a.g);
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 8: {
                this.a = new i(bi.k);
                this.a.b = (byte)be.a.nextInt(3);
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 11: {
                this.a = new i(bi.j);
                this.a.b = (byte)(2 + be.a.nextInt(3));
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 9: {
                this.a = new i(bi.o);
                this.a.b = (byte)be.a.nextInt(3);
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 10: {
                this.a = new i(bi.ai);
                this.a.b = (byte)be.a.nextInt(this.a.a.g);
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 13: {
                this.a = new i(bi.p);
                this.a.b = 0;
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 14: {
                this.a = new i(bi.ap);
                this.a.b = 1;
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 15: {
                this.a = new i(bi.ay);
                this.c = (byte)be.a.nextInt(10);
                this.b = true;
                break;
            }
            case 16: {
                this.a = new i(bi.aA);
                this.a.b = (byte)be.a.nextInt(this.a.a.g);
                this.c = 0;
            }
        }
        if (bi.i != null && by == 0) {
            if (a == null) {
                a = new byte[bi.c][bi.d];
            }
            br.a[by2][by3] = this.a;
            bi.i.addElement(this);
        }
        if (this.a == 4) {
            br.a(this.j, this.k, 3, 1);
        } else if (this.a == 7) {
            br.a(this.j, this.k, 4, 1);
        } else if (this.a == 10) {
            br.a(this.j, this.k, 5, 1);
        }
        az[] azArray = az.a(this.j, this.k, 1, null);
        if (azArray != null && azArray.length > 0) {
            this.f = true;
        }
    }

    private boolean g() {
        if (this.a == 4) {
            return bi.a((int)this.j, (int)this.k, 3) != null;
        }
        if (this.a == 7) {
            return bi.a((int)this.j, (int)this.k, 4) != null;
        }
        if (this.a == 10) {
            return bi.a((int)this.j, (int)this.k, 5) != null;
        }
        return false;
    }

    private static void a(int n2, int n3, int n4, int n5) {
        ax ax2 = bi.a(n2, n3, n4);
        if (ax2 != null) {
            if (n5 == 0 && ax2.i < 2) {
                ax2.i = (byte)(ax2.i + 2);
                return;
            }
            if (n5 > 0 && ax2.i > 1) {
                ax2.i = (byte)(ax2.i - 2);
            }
        }
    }

    public final boolean a(az az2) {
        if (az2 == null || this.a) {
            return true;
        }
        if (bi.c() && az2 != bi.a && this.a != 1) {
            return false;
        }
        switch (this.a) {
            case 1: {
                byte by = b.a(az2.j ? 1 : 0, (byte)az2.k, this.j, this.k);
                if (bi.b || bi.c()) {
                    byte by2 = az2.b();
                    boolean bl2 = false;
                    if (by2 != by) {
                        bl2 = true;
                    }
                    az2.a(b.c(by, this.j), b.d(by, this.k));
                    az2.a(az2.j ? 1 : 0, (byte)az2.k, by, (byte)1, true, true, bl2, (byte)1, (byte)-1, (byte)0, (byte)0);
                    this.b();
                } else if (bi.a == az2) {
                    az2.a(b.c(by, this.j), b.d(by, this.k));
                }
                return true;
            }
            case 2: {
                if (az2.d || az2.e || az2.f) {
                    return false;
                }
                if (bi.b || bi.c()) {
                    az2.b((byte)30, true);
                    this.b();
                }
                return true;
            }
            case 3: {
                if (az2.d || az2.e || az2.f) {
                    return false;
                }
                if (bi.b || bi.c()) {
                    az2.d((byte)30, true);
                    this.b();
                }
                return true;
            }
            case 12: {
                if (az2.d || az2.e || az2.f) {
                    return false;
                }
                if (bi.b || bi.c()) {
                    az2.c((byte)30, true);
                    this.b();
                }
                return true;
            }
            case 4: {
                if (bi.b || bi.c()) {
                    az2.b((byte)0, az2.d[0] + 1 + (this.g() ? 2 : 0), true);
                    this.b();
                }
                return true;
            }
            case 5: {
                if (bi.b || bi.c()) {
                    az2.a((byte)9, az2.a[9] + 1 + be.a.nextInt(5), true);
                    this.b();
                }
                return true;
            }
            case 6: {
                if (this.a == null) {
                    if (az2.c != this.b) {
                        if (bi.b || bi.c()) {
                            bi.a.a(this.b, (byte)2, az2.b, this.j, this.k, (byte)1);
                        }
                        bi.b(25, az2.b);
                        return true;
                    }
                    if (bi.a(az2) != -1 && bi.a(az2.c)) {
                        if (bi.b || bi.c()) {
                            bi.a.a(bi.a(az2), (byte)0, az2.b, this.j, this.k, (byte)2);
                        }
                        bi.b(500, az2.b);
                        return true;
                    }
                    if (!bi.a(az2.c)) {
                        if (bi.b || bi.c()) {
                            bi.a.a(az2.c, (byte)0, az2.b, this.j, this.k, (byte)3);
                        }
                        bi.b(25, az2.b);
                        return true;
                    }
                }
                return false;
            }
            case 7: {
                if (bi.b || bi.c()) {
                    az2.a((byte)2, az2.a[2] + (5 + be.a.nextInt(6)) * (this.g() ? 2 : 1), true);
                    this.b();
                }
                return true;
            }
            case 8: {
                if (bi.b || bi.c()) {
                    az2.a((byte)5, az2.a[5] + 5 + be.a.nextInt(11), true);
                    this.b();
                }
                return true;
            }
            case 11: {
                if (bi.b || bi.c()) {
                    int n2 = 8 + be.a.nextInt(7);
                    az2.a((byte)0, az2.a[0] + n2, false);
                    this.b();
                }
                return true;
            }
            case 9: {
                if (bi.b || bi.c()) {
                    az2.a((byte)3, az2.a[3] + 10 + be.a.nextInt(11), true);
                    this.b();
                }
                return true;
            }
            case 10: {
                if (bi.b || bi.c()) {
                    az2.b((byte)4, az2.d[4] + 1 + be.a.nextInt(3) + (this.g() ? 2 : 0), true);
                    this.b();
                }
                return true;
            }
            case 13: {
                if (bi.b || bi.c()) {
                    az2.a((byte)7, az2.a[7] + 5 + be.a.nextInt(11), true);
                    this.b();
                }
                return true;
            }
            case 14: {
                if (bi.b || bi.c()) {
                    az2.a((byte)12, az2.a[12] + 10 + be.a.nextInt(11), true);
                    this.b();
                }
                return true;
            }
            case 15: {
                if (bi.b || bi.c()) {
                    az2.a((byte)13, az2.a[13] + 5 + be.a.nextInt(11), true);
                    this.b();
                }
                return true;
            }
            case 16: {
                if (bi.b || bi.c()) {
                    int n3 = this.d;
                    byte by = (byte)this.c;
                    az2.a(by, az2.a[by] + n3, true);
                    this.b();
                }
                return true;
            }
        }
        return false;
    }

    public static br a(byte by, byte by2) {
        if (bi.i != null && bi.i.size() > 0) {
            for (int i2 = 0; i2 < bi.i.size(); ++i2) {
                if (((br)bi.i.elementAt((int)i2)).j != by || ((br)bi.i.elementAt((int)i2)).k != by2) continue;
                return (br)bi.i.elementAt(i2);
            }
        }
        return null;
    }

    public final void a() {
        az[] azArray = null;
        if (bi._a1()) {
            return;
        }
        if (bi.a != null && !this.c()) {
            this.e = true;
            return;
        }
        super.a();
        if (this.f && (azArray = az.a(this.j, this.k, 1, null)) != null && azArray.length > 0) {
            this.a(azArray[0]);
        }
        if (bi.a != null && this.c()) {
            if (this.a == 6) {
                this.e = false;
            } else {
                this.e = false;
                if (bi.a[this.j][this.k].a != null) {
                    this.e = true;
                }
            }
            if (this.e) {
                return;
            }
        }
        if (this.a != null) {
            this.a.b();
        }
        if (this.a != 6 && this.a != 1 && this.a != 16) {
            boolean bl2 = this.g = !this.g;
            if (this.g) {
                if (!this.d) {
                    if (this.c < 10) {
                        this.c = (byte)(this.c + 1);
                    } else {
                        this.d = true;
                    }
                } else if (this.c > 5) {
                    this.c = (byte)(this.c - 1);
                } else {
                    this.d = false;
                }
            }
        }
        if (this.a == 6) {
            int n2;
            int n3;
            int n4;
            ax ax2;
            if ((bi.b || bi.c()) && this.a != null && this.a.g()) {
                bi.a.a(this.b, (byte)1, this.a.b, this.j, this.k, (byte)0);
            }
            if (this.a != null) {
                az az2 = this.a;
                ax2 = az2;
                ax2 = this.a;
                this.a(((ax)az2).f / 10, ((ax)ax2).g / 10);
                ax2 = this;
                n4 = ((ax)ax2).f / 10 - this.a;
                ax2 = this;
                n3 = ((ax)ax2).g / 10 - this.b;
                n2 = 40 - br.a(0, 0, n4, n3) + this.a.l - this.e + 5;
            } else {
                n4 = this.j * 30 + 15 - this.a;
                n3 = this.k * 30 + 15 - this.b;
                n2 = 30 - this.e;
            }
            if (n4 != 0) {
                if (Math.abs(n4) > 30) {
                    ax2 = this;
                    this.a = ((ax)ax2).f / 10 - Math.abs(n4) / n4 * 30;
                } else {
                    this.d = (byte)10;
                    if (n4 / this.d == 0) {
                        this.d = (byte)Math.abs(n4);
                    }
                    this.a += n4 / this.d;
                }
            }
            if (n3 != 0) {
                if (Math.abs(n3) > 30) {
                    ax2 = this;
                    this.b = ((ax)ax2).g / 10 - Math.abs(n3) / n3 * 30;
                } else {
                    this.d = (byte)10;
                    if (n3 / this.d == 0) {
                        this.d = (byte)Math.abs(n3);
                    }
                    this.b += n3 / this.d;
                }
            }
            if (n2 != 0) {
                this.e += n2 / 5;
            }
            if (this.a == null || this.a != null && !this.a.i()) {
                int n5 = n2 = br.a(0, 0, n4, n3) > 30 ? 1 : 0;
                if (bi.a % 5L == 0L || n2 != 0) {
                    if (!this.d) {
                        if (this.c < (n2 != 0 ? (byte)4 : 5)) {
                            this.c = (byte)(this.c + (n2 != 0 ? 2 : 1));
                        } else {
                            this.d = true;
                        }
                    } else if (this.c > -(n2 != 0 ? (byte)4 : 5)) {
                        this.c = (byte)(this.c - (n2 != 0 ? 2 : 1));
                    } else {
                        this.d = false;
                    }
                }
            }
            n2 = this.a;
            int n6 = this.b - this.e - this.c + 10;
            for (int n7 = 0; n7 < this.b.length / 2; n7 = (int)((byte)(n7 + 1))) {
                this.b[n7 << 1] = n2 * 10 + n4 * 10 / (this.b.length / 2 + 2) * n7;
                this.b[(n7 << 1) + 1] = n6 * 10 + (n3 - (this.a == null ? 0 : this.a.l)) * 10 / (this.b.length / 2 + 2) * n7 + (this.e + this.c - 15) * 10 / (this.b.length / 2 + 2) * n7;
            }
        }
    }

    public final void a(Graphics graphics) {
        br br2;
        if (this.e) {
            return;
        }
        if (this.a == 2 || this.a == 3 || this.a == 8 || this.a == 7 || this.a == 12 || this.a == 13 || this.a == 14 || this.a == 15 || this.a == 11 || this.a == 9 || this.a == 4 || this.a == 10 || this.a == 5) {
            if (bi.B != null) {
                bi.B.a = 2;
                br br3 = this;
                br2 = br3;
                br2 = this;
                bi.B.a(((ax)br3).f / 10 - bi.B.c / 2 - bi.j, ((ax)br2).g / 10 - bi.B.d / 2 + 8 - bi.k);
                bi.B.a(graphics);
            }
        } else if (this.a == 6) {
            this.a.b = this.b;
        }
        if (this.a != 6) {
            if (this.a != null) {
                br br4 = this;
                br2 = br4;
                br2 = this;
                this.a.a(graphics, ((ax)br4).f / 10 - bi.j + this.d, ((ax)br2).g / 10 - bi.k - this.c);
                return;
            }
        } else {
            if (this.b != null) {
                for (int n2 = 0; n2 < this.b.length / 2; n2 = (int)((byte)(n2 + 1))) {
                    graphics.drawImage(bi.a, this.b[n2 << 1] / 10 - bi.j, this.b[(n2 << 1) + 1] / 10 - bi.k, 0);
                }
            }
            this.a.a(graphics, this.a - bi.j, this.b - bi.k - this.c - this.e);
        }
    }

    public final void b(Graphics graphics) {
        if (this.e) {
            return;
        }
        if (bi.G != null) {
            br br2 = this;
            br br3 = br2;
            br3 = this;
            bi.G.a(((ax)br2).f / 10 - bi.G.c / 2 - bi.j, ((ax)br3).g / 10 - bi.G.d / 2 + 8 - bi.k);
            bi.G.a(graphics);
        }
    }

    public final void b() {
        if (this.a == 6) {
            this.a = null;
            bi.a(this.b);
            return;
        }
        if (this.a == 4) {
            br.a(this.j, this.k, 3, 0);
        } else if (this.a == 7) {
            br.a(this.j, this.k, 4, 0);
        } else if (this.a == 10) {
            br.a(this.j, this.k, 5, 0);
        }
        if (this.a != 1) {
            if (ax.b(this.j, this.k)) {
                be.a.a(be.p, 0);
            }
            if (bi.i != null) {
                int n2;
                ag ag2;
                if ((bi.b || bi.c()) && this.c && (ag2 = ag.a(this.j, this.k)) != null && ag2.c == 3 && (n2 = a[this.a]) > 0) {
                    if (this.g()) {
                        n2 = (n2 << 2) / 3;
                    }
                    ag2.f = this.a;
                    ag2.a = true;
                    ag2.a = n2 * 25;
                }
                if (a != null) {
                    br.a[this.j][this.k] = 0;
                }
                this.a = true;
            }
        }
    }
}

