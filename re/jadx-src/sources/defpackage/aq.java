package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:aq.class */
public final class aq {
    public boolean a;
    private byte f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f52a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public k f53a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f54a;
    public int b;
    private int d;
    private int e;
    private byte g;
    private byte h;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private int f55f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private int f56g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private int f57h;
    private int i;
    private int j;
    private int k;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private boolean f58j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private boolean f59k;
    private int l;
    private int m;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private boolean f60l;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public byte f61b;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private byte f62i;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private boolean f63m;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f64b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public boolean f65d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public boolean f66e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public boolean f67f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public boolean f68g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public boolean f69h;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private byte f70j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private byte f71k;
    private int n;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f72c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public byte f73c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static byte f74d = 0;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private static byte f75l = 1;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static byte f76e = 2;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f77a;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public boolean f78i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private i f79a;

    public aq(byte b, byte b2, byte b3, byte b4, byte b5, byte b6) {
        this.f = b;
        this.f52a = b2;
        this.f73c = (byte) 0;
        if (b == -1) {
            this.f = (byte) -1;
            this.f52a = (byte) -1;
            return;
        }
        if (this.f == 0) {
            this.f53a = bi.f359a;
        }
        if (this.f == 1) {
            this.f53a = bi.aB;
        }
        if (this.f == 2) {
            this.f53a = bi.aD;
        }
        if (this.f == 3) {
            this.f53a = bi.aE;
            if (b5 == 1) {
                this.f53a = bi.aG;
            }
        }
        if (this.f == 4) {
            this.f53a = bi.f360b;
        }
        if (this.f == 5) {
            this.f53a = bi.aI;
        }
        if (this.f == 7) {
            this.f53a = bi.bg;
        }
        this.f54a = b3 * 30;
        this.b = b4 * 30;
        this.d = ((int[]) ((Vector) be.f311b.elementAt(0)).elementAt(this.f))[0];
        this.e = ((int[]) ((Vector) be.f311b.elementAt(0)).elementAt(this.f))[1];
        this.f61b = b5;
        this.f62i = b6;
        String str = (String) ((Vector) be.f311b.elementAt(1)).elementAt(this.f);
        if (str.equals("gates")) {
            this.f64b = true;
        } else if (str.equals("house")) {
            this.c = true;
        } else if (str.equals("well")) {
            this.f65d = true;
        } else if (str.equals("tree")) {
            this.f66e = true;
        } else if (str.equals("tent")) {
            this.f67f = true;
        } else if (str.equals("ridge")) {
            this.f68g = true;
        } else if (str.equals("chest")) {
            this.f69h = true;
        } else {
            this.f63m = true;
            this.g = (byte) (this.g + (be.f312a.nextInt(2) - 1));
            this.h = (byte) (this.h + (be.f312a.nextInt(2) - 1));
            if (this.f == 0) {
                this.n = 240;
                if (this.f52a >= 5 && this.f52a <= 8) {
                    this.f70j = (byte) 5;
                    this.f71k = (byte) be.f312a.nextInt(3);
                    this.f73c = f75l;
                    this.f72c = (this.n / 4) * (9 - this.f52a);
                } else if (this.f52a >= 9 && this.f52a <= 12) {
                    this.f70j = (byte) 9;
                    this.f71k = (byte) be.f312a.nextInt(3);
                    this.f73c = f75l;
                    this.f72c = (this.n / 4) * (13 - this.f52a);
                }
            } else if (this.f == 1) {
                this.f70j = (byte) -1;
                this.n = 30;
                this.f72c = 30;
                this.f71k = (byte) be.f312a.nextInt(3);
                this.f73c = f76e;
            }
        }
        if (this.f66e) {
            this.g = (byte) (this.g + (be.f312a.nextInt(10) - 5));
            this.h = (byte) (this.h + (be.f312a.nextInt(10) - 5));
        }
        if (this.f65d) {
            this.f78i = this.f61b > 0;
            this.f79a = new i(bi.aJ);
            if (this.f78i) {
                this.f79a.f615b = (byte) (bi.aJ.g - 1);
            } else {
                this.f79a.f615b = (byte) 0;
            }
        }
        if (this.f67f) {
            this.f78i = true;
        }
        if (this.f69h) {
            this.f78i = true;
        }
    }

    public final void a() {
        az azVarA;
        if (this.f52a != -1) {
            if (this.f65d) {
                this.f79a.b();
                if (this.f77a > 0) {
                    this.f77a--;
                }
                if (!this.f78i && this.f77a <= 0) {
                    if (this.f61b <= 0) {
                        this.f79a.f615b = (byte) 0;
                    } else if (!this.f79a.f611a) {
                        if (this.f79a.f615b == 0) {
                            this.f79a.a(false, false, (byte) 2);
                        } else {
                            this.f78i = true;
                        }
                    }
                }
            } else if (this.f67f) {
                if (bi.f355a % 17 == 0) {
                    int i = this.f54a + 58;
                    int i2 = this.b + 48;
                    if (ax.m26a(i, i2, 30, 20) && (azVarA = az.a(i, i2, (az) null, -1, 90)) != null && ((ax) azVarA).g / 10 > i2) {
                        int i3 = 2 - (((((ax) azVarA).f / 10) - i) / 30);
                        int i4 = i3;
                        if (i3 < 0) {
                            i4 = 0;
                        }
                        if (i4 > 4) {
                            i4 = 4;
                        }
                        this.f79a.a();
                        this.f79a.f615b = (byte) i4;
                    }
                }
                this.f79a.b();
            }
            if (this.f63m && this.f60l) {
                if (this.f58j) {
                    this.f57h += this.j / 15;
                }
                if (this.f59k) {
                    this.i += this.k / 15;
                }
                if (this.f58j) {
                    this.f55f += this.f57h;
                    if ((this.f57h > 0 && this.f55f > 0) || (this.f57h < 0 && this.f55f < 0)) {
                        this.f57h = 0;
                        this.f55f = 0;
                        this.f58j = false;
                    }
                }
                if (this.f59k) {
                    this.f56g += this.i;
                    if ((this.i > 0 && this.f56g > 0) || (this.i < 0 && this.f56g < 0)) {
                        this.i = 0;
                        this.f56g = 0;
                        this.f59k = false;
                    }
                }
                if (!this.f58j && !this.f59k) {
                    this.f60l = false;
                }
                this.l = this.f55f / 10;
                this.m = this.f56g / 10;
            }
        }
    }

    public final void a(Graphics graphics) {
        if (bi._a0() || this.f == -1) {
            return;
        }
        int i = -bi.f449j;
        int i2 = -bi.f450k;
        if (this.f67f) {
            this.f79a.a(graphics, this.f54a + i + 58, this.b + i2 + 48);
        }
        this.f53a.a = this.f52a;
        this.f53a.a(this.f54a + this.g + i + this.d + this.l, this.b + this.h + i2 + this.e + this.m);
        this.f53a.a(graphics);
        if (this.f65d) {
            this.f79a.a(graphics, this.f54a + i + 5, this.b + i2 + 15);
        }
    }

    public final void a(int i, int i2) {
        int iAbs;
        int iAbs2;
        while (this.f63m && !this.f60l) {
            this.f60l = true;
            int i3 = 1;
            if (Math.abs(i) > 10 && Math.abs(i2) > 10) {
                i3 = 3;
            }
            this.f57h = 0;
            this.i = 0;
            this.j = (-i) / i3;
            this.k = (-i2) / i3;
            this.f55f = i / i3;
            this.f56g = i2 / i3;
            if (Math.abs(i) > 10) {
                this.f58j = true;
            }
            if (Math.abs(i2) > 10) {
                this.f59k = true;
            }
            int i4 = this.f54a / 30;
            int i5 = this.b / 30;
            if (i != 0 && (iAbs2 = i4 + (Math.abs(i) / i)) >= 0 && iAbs2 < bi.f460c && bi.f462a != null && bi.f462a[iAbs2][i5].f606a != null) {
                bi.f462a[iAbs2][i5].f606a.a(i / 2, 0);
            }
            int i6 = this.f54a / 30;
            int i7 = this.b / 30;
            if (i2 == 0 || (iAbs = i7 + (Math.abs(i2) / i2)) < 0 || iAbs >= bi.f461d || bi.f462a == null || bi.f462a[i6][iAbs].f606a == null) {
                return;
            }
            i2 /= 2;
            i = 0;
            this = bi.f462a[i6][iAbs].f606a;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final int m13a() {
        return this.f54a + 15 + this.g;
    }

    public final int b() {
        return this.b + 15 + this.h;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final boolean m14a() {
        if (this.f == -1) {
            return false;
        }
        return ax.m26a(this.f54a + this.d + this.l + (this.f53a.c / 2), this.b + this.e + this.m + (this.f53a.d / 2), this.f53a.c, this.f53a.d);
    }

    public static void a(Graphics graphics, aq aqVar) {
        int i = -bi.f449j;
        int i2 = -bi.f450k;
        if (aqVar.f61b == 0) {
            bi.aF.a = 0;
            bi.aF.a(aqVar.f54a + aqVar.d + i, aqVar.b + aqVar.e + i2);
            bi.aF.a(graphics);
        } else if (aqVar.f61b == 1) {
            bi.aH.a = 0;
            bi.aH.a(aqVar.f54a + aqVar.d + i, aqVar.b + aqVar.e + i2);
            bi.aH.a(graphics);
        }
    }

    public final void a(int i) {
        if (this.f73c != 0) {
            b(this.f72c - i);
        }
    }

    public final void b(int i) {
        this.f72c = i;
        if (this.f72c > 0) {
            int i2 = this.n == 0 ? 99 : ((100 * this.f72c) / this.n) - 1;
            if (this.f70j != -1) {
                this.f52a = (byte) (this.f70j + (3 - (i2 / 25)));
                if (bi.av != null) {
                    for (int i3 = 0; i3 <= 2; i3++) {
                        new bs((byte) 1, bi.av, 5, m13a() + ((be.f312a.nextInt(10) << 1) - (be.f312a.nextInt(10) << 1)), b() + ((be.f312a.nextInt(10) << 1) - (be.f312a.nextInt(10) << 1)), 0, 1);
                    }
                }
            }
        } else {
            if (this.f73c == f75l) {
                if (bi.f361c != null) {
                    new ae(bi.f361c, this.f71k, m13a(), b(), be.ae);
                }
            } else if (this.f73c == f76e) {
                if (bi.aC != null) {
                    new ae(bi.aC, this.f71k, m13a(), b(), be.ae);
                }
                if (bi.av != null) {
                    for (int i4 = 0; i4 <= 3; i4++) {
                        new bs((byte) 1, bi.av, 5, m13a() + ((be.f312a.nextInt(10) << 1) - (be.f312a.nextInt(10) << 1)), b() + ((be.f312a.nextInt(10) << 1) - (be.f312a.nextInt(10) << 1)), 0, 1);
                    }
                }
            }
            m15b();
            this.f72c = 0;
        }
        if (bi.f344b) {
            bi.f341a.a((byte) (this.f54a / 30), (byte) (this.b / 30), this.f72c);
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final void m15b() {
        if (bi.f462a == null || bi.f462a[this.f54a / 30][this.b / 30].f606a == null) {
            return;
        }
        bi.f462a[this.f54a / 30][this.b / 30].f606a = null;
        bi.e();
    }

    public final boolean a(az azVar, boolean z, boolean z2) {
        if (!this.f78i && !z2) {
            return false;
        }
        if (this.f65d) {
            if (z2) {
                c();
                return true;
            }
            if (azVar.d == 0) {
                if (azVar.f179p >= azVar.f178o) {
                    return false;
                }
                if (z) {
                    return true;
                }
                if (bi.f344b || bi.m91c()) {
                    azVar.a(azVar.f178o, -1, -1, true, false);
                }
                c();
                return true;
            }
        }
        if (this.f67f) {
            new ba(null, this.f54a + 45, this.b + 30, (byte) 8, true, 0).f232a = "Use the Force, Pipyaka! :)";
        }
        if (!this.f69h || bi.f406a == null) {
            return false;
        }
        be.f270a.a(bi.f406a, false, !bi.m91c(), true, -1);
        return false;
    }

    private void c() {
        if (this.f65d) {
            this.f77a = this.f62i * 25;
            this.f79a.a(false, true, (byte) 1);
            this.f78i = false;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m16a(int i, int i2) {
        return i < 0 || i >= bi.f460c || i2 < 0 || i2 >= bi.f461d || bi.f462a[i][i2].f606a != null;
    }
}
