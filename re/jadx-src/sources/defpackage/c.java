package defpackage;

import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:c.class */
public final class c extends ax {
    public boolean a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static byte f590a = 3;
    public static byte b = 1;
    public static byte c = 2;
    public static byte d = 3;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f591b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public i f592a;
    private int k;
    private int l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f593a;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private byte f594l;
    private byte m;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public boolean f595c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public boolean f596d;
    public byte e;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private boolean f597k;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public boolean f598e;
    private byte n;
    private byte o;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f599b;
    public byte f;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public boolean f600f;
    public boolean g;
    public boolean h;
    public boolean i;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f601c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public int f602d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public int f603e;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public byte f604g;
    public boolean j;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private boolean f605l;

    public c(k kVar, byte b2, byte b3, byte b4, int i, int i2, int i3, byte b5, byte b6, boolean z, boolean z2, boolean z3) {
        super(b3, b4, i, i2);
        this.a = false;
        this.h = b3;
        this.i = b4;
        this.f593a = i3;
        if (this.f593a <= 0) {
            this.f593a = 1;
        }
        this.m = b5;
        if (this.m <= 0) {
            this.m = (byte) 1;
        }
        if (this.m > 100) {
            this.m = (byte) 100;
        }
        this.f594l = b6;
        if (this.f594l <= 0) {
            this.f594l = (byte) 1;
        }
        if (this.f594l > 100) {
            this.f594l = (byte) 100;
        }
        this.f595c = z;
        this.f596d = z2;
        this.f597k = z3;
        if (kVar != null) {
            this.h = (byte) -1;
            this.i = (byte) -1;
            this.f592a = new i(kVar);
            this.f592a.f615b = b2;
            this.k = this.f592a.f610a;
            this.l = this.f592a.b;
        }
        this.f599b = -1;
    }

    public final void a(int i, int i2, int i3) {
        this.f87h = i;
        this.f88i = i2;
        if (i3 != 0) {
            this.i = true;
            this.f603e = i3;
        }
        if (this.f > 0) {
            this.f87h /= 10;
            this.f88i /= 10;
            this.f603e /= 10;
        }
        this.j = true;
    }

    public final void a(int i) {
        this.i = true;
        this.f602d = i * 10;
        this.j = true;
    }

    @Override // defpackage.ax
    /* JADX INFO: renamed from: a */
    public final boolean mo28a() {
        return super.mo28a() | this.i;
    }

    @Override // defpackage.ax
    /* JADX INFO: renamed from: b */
    public final boolean mo27b() {
        return ax.m26a(((ax) this).f / 10, (((ax) this).g / 10) - this.f601c, this.k, this.l);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0210  */
    /* JADX WARN: Code duplicated, block: B:84:0x0218  */
    /* JADX WARN: Code duplicated, block: B:86:0x0225  */
    /* JADX WARN: Code duplicated, block: B:87:0x0229  */
    /* JADX WARN: Code duplicated, block: B:94:0x0244  */
    /* JADX WARN: Code duplicated, block: B:96:0x0251  */
    /* JADX WARN: Code duplicated, block: B:97:0x0255  */
    @Override // defpackage.ax
    /* JADX INFO: renamed from: a */
    public final void mo30a() {
        byte b2;
        if (this.f599b != -1) {
            this.f599b--;
            if (this.f599b < 0) {
                this.f599b = 0;
            }
        }
        if (this.j) {
            if (!this.f605l && f()) {
                this.f605l = true;
            }
            if (this.f596d) {
                this.n = this.j;
                this.o = this.k;
            }
            if (this.i) {
                this.f603e -= f590a;
                this.f602d += this.f603e;
                if (this.f602d <= 0) {
                    this.f603e = (((-this.f603e) - f590a) * this.m) / 100;
                    this.f602d = 0;
                    this.f598e = true;
                    if (this.f600f) {
                        this.f595c = true;
                    }
                    if (this.f603e == 0) {
                        this.i = false;
                    }
                }
                this.f601c = this.f602d / 10;
            }
            if (this.f601c >= 5) {
                this.f591b = true;
            } else {
                this.f591b = false;
            }
            if (this.f > 0) {
                if (bi.f355a % ((long) this.f) == 0) {
                    if (this.f87h != 0) {
                        this.f87h -= this.f87h / Math.abs(this.f87h);
                        if (Math.abs(this.f87h) <= 1) {
                            this.f87h = 0;
                        }
                    }
                    if (this.f88i != 0) {
                        this.f88i -= this.f88i / Math.abs(this.f88i);
                        if (Math.abs(this.f88i) <= 1) {
                            this.f88i = 0;
                        }
                    }
                }
            } else if (!this.h || (this.h && this.f602d < 15)) {
                if (this.f87h != 0) {
                    this.f87h -= (this.f87h * this.f594l) / 100;
                    if (Math.abs(this.f87h) <= 10) {
                        this.f87h = 0;
                    }
                }
                if (this.f88i != 0) {
                    this.f88i -= (this.f88i * this.f594l) / 100;
                    if (Math.abs(this.f88i) <= 10) {
                        this.f88i = 0;
                    }
                }
            }
            if (this.f592a != null) {
                this.f592a.b();
            }
            super.mo30a();
            if (this.f596d) {
                byte b3 = this.j;
                byte b4 = this.k;
                if (!a(b3, b4)) {
                    b2 = 0;
                } else if (this.n == b3) {
                    if (this.o == b4) {
                        if (bi.f462a[b3][b4].f606a != null) {
                            b2 = 3;
                        } else {
                            b2 = 0;
                        }
                    } else if (bi.f462a[b3][b4].f606a != null) {
                        b2 = 2;
                    } else if (!this.g && bi.f472a != null && bi.f472a[b3][b4] == 0) {
                        b2 = 2;
                    } else if (bi.f462a[b3][b4].f606a != null) {
                        b2 = 3;
                    } else {
                        b2 = 0;
                    }
                } else if (bi.f462a[b3][b4].f606a != null) {
                    b2 = 1;
                } else if (this.g && bi.f472a != null && bi.f472a[b3][b4] == 0) {
                    b2 = 1;
                } else if (this.o == b4) {
                    if (bi.f462a[b3][b4].f606a != null) {
                        b2 = 3;
                    } else {
                        b2 = 0;
                    }
                } else if (bi.f462a[b3][b4].f606a != null) {
                    b2 = 2;
                } else if (!this.g) {
                    if (bi.f462a[b3][b4].f606a != null) {
                        b2 = 3;
                    } else {
                        b2 = 0;
                    }
                } else if (bi.f462a[b3][b4].f606a != null) {
                    b2 = 3;
                } else {
                    b2 = 0;
                }
                byte b5 = b2;
                if (b2 != 0) {
                    this.f -= this.f87h;
                    this.g -= this.f88i;
                    if (b5 == 1) {
                        this.f87h = ((-this.f87h) * this.m) / 100;
                    }
                    if (b5 == 2) {
                        this.f88i = ((-this.f88i) * this.m) / 100;
                    }
                    this.e = b5;
                }
            }
        }
    }

    @Override // defpackage.ax
    public final void a(Graphics graphics) {
        if (this.f604g != 0) {
            if (this.f604g == b) {
                if (bi.f385A != null) {
                    bi.f385A.a(((((ax) this).f / 10) - (bi.f385A.c / 2)) - bi.f449j, (((((ax) this).g / 10) - (bi.f385A.d / 2)) + 5) - bi.f450k);
                    bi.f385A.a(graphics);
                }
            } else if (this.f604g == c) {
                if (bi.f386B != null) {
                    bi.f386B.a = 2;
                    bi.f386B.a(((((ax) this).f / 10) - (bi.f386B.c / 2)) - bi.f449j, (((((ax) this).g / 10) - (bi.f386B.d / 2)) + 8) - bi.f450k);
                    bi.f386B.a(graphics);
                }
            } else if (this.f604g == d && bi.f387C != null) {
                bi.f387C.a = 2;
                bi.f387C.a(((((ax) this).f / 10) - (bi.f387C.c / 2)) - bi.f449j, (((((ax) this).g / 10) - (bi.f387C.d / 2)) + 8) - bi.f450k);
                bi.f387C.a(graphics);
            }
        }
        if (this.f592a == null) {
            super.a(graphics);
            return;
        }
        int i = -bi.f449j;
        int i2 = -bi.f450k;
        this.f592a.a(graphics, (((ax) this).f / 10) + i, ((((ax) this).g / 10) + i2) - this.f601c);
        if (!this.a || bi.bc == null) {
            return;
        }
        bi.bc.a = (int) (bi.f355a % 5);
        bi.bc.a(((((ax) this).f / 10) + i) - 15, ((((((ax) this).g / 10) + i2) - this.f601c) - 3) + (this.f592a.b / 2));
        bi.bc.a(graphics);
    }
}
