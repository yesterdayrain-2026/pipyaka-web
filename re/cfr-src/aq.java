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
public final class aq {
    public boolean a;
    private byte f;
    public byte a;
    public k a;
    public int a;
    public int b;
    private int d;
    private int e;
    private byte g;
    private byte h;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private boolean l;
    public byte b;
    private byte i;
    private boolean m;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    private byte j;
    private byte k;
    private int n;
    public int c;
    public byte c;
    public static byte d = 0;
    private static byte l = 1;
    public static byte e = (byte)2;
    public long a;
    public boolean i;
    private i a;

    public aq(byte by, byte by2, byte by3, byte by4, byte by5, byte by6) {
        this.f = by;
        this.a = by2;
        this.c = 0;
        if (by != -1) {
            if (this.f == 0) {
                this.a = bi.a;
            }
            if (this.f == 1) {
                this.a = bi.aB;
            }
            if (this.f == 2) {
                this.a = bi.aD;
            }
            if (this.f == 3) {
                this.a = bi.aE;
                if (by5 == 1) {
                    this.a = bi.aG;
                }
            }
            if (this.f == 4) {
                this.a = bi.b;
            }
            if (this.f == 5) {
                this.a = bi.aI;
            }
            if (this.f == 7) {
                this.a = bi.bg;
            }
            this.a = by3 * 30;
            this.b = by4 * 30;
            this.d = ((int[])((Vector)be.b.elementAt(0)).elementAt(this.f))[0];
            this.e = ((int[])((Vector)be.b.elementAt(0)).elementAt(this.f))[1];
            this.b = by5;
            this.i = by6;
            String string = (String)((Vector)be.b.elementAt(1)).elementAt(this.f);
            if (string.equals("gates")) {
                this.b = true;
            } else if (string.equals("house")) {
                this.c = true;
            } else if (string.equals("well")) {
                this.d = true;
            } else if (string.equals("tree")) {
                this.e = true;
            } else if (string.equals("tent")) {
                this.f = true;
            } else if (string.equals("ridge")) {
                this.g = true;
            } else if (string.equals("chest")) {
                this.h = true;
            } else {
                this.m = true;
                this.g = (byte)(this.g + (be.a.nextInt(2) - 1));
                this.h = (byte)(this.h + (be.a.nextInt(2) - 1));
                if (this.f == 0) {
                    this.n = 240;
                    if (this.a >= 5 && this.a <= 8) {
                        this.j = (byte)5;
                        this.k = (byte)be.a.nextInt(3);
                        this.c = l;
                        this.c = this.n / 4 * (9 - this.a);
                    } else if (this.a >= 9 && this.a <= 12) {
                        this.j = (byte)9;
                        this.k = (byte)be.a.nextInt(3);
                        this.c = l;
                        this.c = this.n / 4 * (13 - this.a);
                    }
                } else if (this.f == 1) {
                    this.j = (byte)-1;
                    this.n = 30;
                    this.c = 30;
                    this.k = (byte)be.a.nextInt(3);
                    this.c = e;
                }
            }
            if (this.e) {
                this.g = (byte)(this.g + (be.a.nextInt(10) - 5));
                this.h = (byte)(this.h + (be.a.nextInt(10) - 5));
            }
            if (this.d) {
                this.i = this.b > 0;
                this.a = new i(bi.aJ);
                this.a.b = this.i ? (byte)(bi.aJ.g - 1) : (byte)0;
            }
            if (this.f) {
                this.i = true;
            }
            if (this.h) {
                this.i = true;
            }
            return;
        }
        this.f = (byte)-1;
        this.a = (byte)-1;
    }

    public final void a() {
        if (this.a != -1) {
            if (this.d) {
                this.a.b();
                if (this.a > 0L) {
                    --this.a;
                }
                if (!this.i && this.a <= 0L) {
                    if (this.b > 0) {
                        if (!this.a.a) {
                            if (this.a.b == 0) {
                                this.a.a(false, false, (byte)2);
                            } else {
                                this.i = true;
                            }
                        }
                    } else {
                        this.a.b = 0;
                    }
                }
            } else if (this.f) {
                az az2;
                int n2;
                int n3;
                if (bi.a % 17L == 0L && ax.a(n3 = this.a + 58, n2 = this.b + 48, 30, 20) && (az2 = az.a(n3, n2, null, -1, 90)) != null) {
                    az az3 = az2;
                    if (((ax)az3).g / 10 > n2) {
                        az3 = az2;
                        n2 = 2 - (n3 = ((ax)az3).f / 10 - n3) / 30;
                        if (n2 < 0) {
                            n2 = 0;
                        }
                        if (n2 > 4) {
                            n2 = 4;
                        }
                        this.a.a();
                        this.a.b = (byte)n2;
                    }
                }
                this.a.b();
            }
            if (this.m && this.l) {
                if (this.j) {
                    this.h += this.j / 15;
                }
                if (this.k) {
                    this.i += this.k / 15;
                }
                if (this.j) {
                    this.f += this.h;
                    if (this.h > 0 && this.f > 0 || this.h < 0 && this.f < 0) {
                        this.h = 0;
                        this.f = 0;
                        this.j = false;
                    }
                }
                if (this.k) {
                    this.g += this.i;
                    if (this.i > 0 && this.g > 0 || this.i < 0 && this.g < 0) {
                        this.i = 0;
                        this.g = 0;
                        this.k = false;
                    }
                }
                if (!this.j && !this.k) {
                    this.l = false;
                }
                this.l = this.f / 10;
                this.m = this.g / 10;
            }
        }
    }

    public final void a(Graphics graphics) {
        Object var2_2 = null;
        if (bi._a0()) {
            return;
        }
        if (this.f != -1) {
            int n2 = -bi.j;
            int n3 = -bi.k;
            if (this.f) {
                this.a.a(graphics, this.a + n2 + 58, this.b + n3 + 48);
            }
            this.a.a = this.a;
            this.a.a(this.a + this.g + n2 + this.d + this.l, this.b + this.h + n3 + this.e + this.m);
            this.a.a(graphics);
            if (this.d) {
                this.a.a(graphics, this.a + n2 + 5, this.b + n3 + 15);
            }
        }
    }

    public final void a(int n2, int n3) {
        while (aq2.m && !aq2.l) {
            aq2.l = true;
            byte by = 1;
            if (Math.abs(n2) > 10 && Math.abs(n3) > 10) {
                by = 3;
            }
            aq2.h = 0;
            aq2.i = 0;
            aq2.j = -n2 / by;
            aq2.k = -n3 / by;
            aq2.f = n2 / by;
            aq2.g = n3 / by;
            if (Math.abs(n2) > 10) {
                aq2.j = true;
            }
            if (Math.abs(n3) > 10) {
                aq2.k = true;
            }
            by = aq2.a / 30;
            int n4 = aq2.b / 30;
            if (n2 != 0 && (by += Math.abs(n2) / n2) >= 0 && by < bi.c && bi.a != null && bi.a[by][n4].a != null) {
                bi.a[by][n4].a.a(n2 / 2, 0);
            }
            by = aq2.a / 30;
            n4 = aq2.b / 30;
            if (n3 == 0 || (n4 += Math.abs(n3) / n3) < 0 || n4 >= bi.d || bi.a == null || bi.a[by][n4].a == null) break;
            n3 /= 2;
            n2 = 0;
            aq aq2 = bi.a[by][n4].a;
        }
    }

    public final int a() {
        return this.a + 15 + this.g;
    }

    public final int b() {
        return this.b + 15 + this.h;
    }

    public final boolean a() {
        if (this.f == -1) {
            return false;
        }
        return ax.a(this.a + this.d + this.l + this.a.c / 2, this.b + this.e + this.m + this.a.d / 2, this.a.c, this.a.d);
    }

    public static void a(Graphics graphics, aq aq2) {
        int n2 = -bi.j;
        int n3 = -bi.k;
        if (aq2.b == 0) {
            bi.aF.a = 0;
            bi.aF.a(aq2.a + aq2.d + n2, aq2.b + aq2.e + n3);
            bi.aF.a(graphics);
            return;
        }
        if (aq2.b == 1) {
            bi.aH.a = 0;
            bi.aH.a(aq2.a + aq2.d + n2, aq2.b + aq2.e + n3);
            bi.aH.a(graphics);
        }
    }

    public final void a(int n2) {
        if (this.c != 0) {
            this.b(this.c - n2);
        }
    }

    public final void b(int n2) {
        this.c = n2;
        if (this.c > 0) {
            n2 = this.n == 0 ? 99 : 100 * this.c / this.n - 1;
            if (this.j != -1) {
                this.a = (byte)(this.j + (3 - n2 / 25));
                if (bi.av != null) {
                    for (n2 = 0; n2 <= 2; ++n2) {
                        new bs(1, bi.av, 5, this.a() + ((be.a.nextInt(10) << 1) - (be.a.nextInt(10) << 1)), this.b() + ((be.a.nextInt(10) << 1) - (be.a.nextInt(10) << 1)), 0, 1);
                    }
                }
            }
        } else {
            if (this.c == l) {
                if (bi.c != null) {
                    new ae(bi.c, this.k, this.a(), this.b(), be.ae);
                }
            } else if (this.c == e) {
                if (bi.aC != null) {
                    new ae(bi.aC, this.k, this.a(), this.b(), be.ae);
                }
                if (bi.av != null) {
                    for (n2 = 0; n2 <= 3; ++n2) {
                        new bs(1, bi.av, 5, this.a() + ((be.a.nextInt(10) << 1) - (be.a.nextInt(10) << 1)), this.b() + ((be.a.nextInt(10) << 1) - (be.a.nextInt(10) << 1)), 0, 1);
                    }
                }
            }
            this.b();
            this.c = 0;
        }
        if (bi.b) {
            bi.a.a((byte)(this.a / 30), (byte)(this.b / 30), this.c);
        }
    }

    public final void b() {
        if (bi.a != null && bi.a[this.a / 30][this.b / 30].a != null) {
            bi.a[this.a / 30][this.b / 30].a = null;
            bi.e();
        }
    }

    public final boolean a(az object, boolean bl2, boolean bl3) {
        if (!this.i && !bl3) {
            return false;
        }
        if (this.d) {
            if (bl3) {
                this.c();
                return true;
            }
            if (((az)object).d == 0) {
                if (((az)object).p >= ((az)object).o) {
                    return false;
                }
                if (bl2) {
                    return true;
                }
                if (bi.b || bi.c()) {
                    ((az)object).a(((az)object).o, -1, -1, true, false);
                }
                this.c();
                return true;
            }
        }
        if (this.f) {
            object = new ba(null, this.a + 45, this.b + 30, 8, true, 0);
            new ba(null, this.a + 45, this.b + 30, 8, true, 0).a = "Use the Force, Pipyaka! :)";
        }
        if (this.h && bi.a != null) {
            be.a.a(bi.a, false, !bi.c(), true, -1);
        }
        return false;
    }

    private void c() {
        if (this.d) {
            this.a = this.i * 25;
            this.a.a(false, true, (byte)1);
            this.i = false;
        }
    }

    public static boolean a(int n2, int n3) {
        if (n2 >= 0 && n2 < bi.c && n3 >= 0 && n3 < bi.d) {
            return bi.a[n2][n3].a != null;
        }
        return true;
    }
}

