package defpackage;

import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bo.class */
public final class bo {
    public boolean a;
    private int o;
    private int p;
    private int q;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f487a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private l f488a;
    public int i;
    public int j;
    public int k;
    public int l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f489a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f490b;
    public int m;
    private int r;
    private int s;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private boolean f491d;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public boolean f492c;
    public int n;
    private int t;
    private int u;

    public bo(int i, l lVar, int i2, int i3, String str) {
        this.a = false;
        this.f489a = "";
        this.g = i;
        this.f488a = lVar;
        this.h = i2;
        this.i = 0;
        this.f489a = str;
        c();
    }

    public bo(int i, l lVar, int i2, int i3) {
        this.a = false;
        this.f489a = "";
        this.g = i;
        this.f488a = lVar;
        this.h = i2;
        this.i = i3;
        c();
    }

    private void c() {
        if (this.h == 10) {
            this.e = be.m80b() / 10;
        } else if (this.h == 24) {
            this.e = be.m79a() / 10;
        } else if (this.h == 11) {
            if (be.f287k) {
                this.e = 1;
            } else {
                this.e = 0;
            }
        } else if (this.h == 37) {
            if (be.f284h) {
                this.e = 1;
            } else {
                this.e = 0;
            }
        } else if (this.h == 18) {
            if (be.f288l) {
                this.e = 0;
            } else {
                this.e = 1;
            }
        } else if (this.h == 60) {
            this.e = be.f305o ? 1 : 0;
        } else if (this.h == 29) {
            this.e = be.V;
        } else if (this.h == 28) {
            this.e = be.U;
        } else if (this.h == 27) {
            this.e = be.T;
        } else if (this.h == 33) {
            this.f489a = be.f289g;
        } else if (this.h == 39) {
            this.f489a = new StringBuffer().append("SMS = ").append(this.f488a.m136b()).append(bq.a(0)).toString();
        } else if (this.h == 17) {
            this.e = be.f294e;
        } else if (this.h == 47) {
            if (be.f300m) {
                this.e = 1;
            } else {
                this.e = 0;
            }
        } else if (this.h == 43) {
            if (be.f283g) {
                this.e = 1;
            } else {
                this.e = 0;
            }
        } else if (this.h == 30) {
            if (be.f304n) {
                this.e = 1;
            } else {
                this.e = 0;
            }
        } else if (this.h == 58) {
            this.e = be.f302g;
        } else if (this.h == 59) {
            this.e = be.f303h;
        } else if (this.h == 57) {
            this.e = be.f301f;
        }
        if (e()) {
            this.u = 18;
            if (this.u < be.f274a.getHeight() + 4) {
                this.u = be.f274a.getHeight() + 4;
            }
            this.t = 120;
            return;
        }
        if (this.h == 51) {
            this.t = l.f636h.c;
            this.u = l.f636h.d;
            return;
        }
        if (this.h == 54) {
            this.t = be.f272c - 14;
            if (!this.f488a.f626b || this.f488a.w < 0) {
                this.u = be.f271a.a(this.f489a, a()) + 10;
                return;
            } else {
                this.u = a.b(this.f489a, a()) + 10;
                return;
            }
        }
        if (this.h == 21) {
            this.t = l.f635g.c;
            this.u = l.f635g.d;
        } else if (this.h == 34) {
            this.t = l.i.c;
            this.u = l.i.d;
        } else {
            this.t = this.f488a.f651g;
            this.u = this.f488a.f652h;
        }
    }

    public final int a() {
        return (this.h == 53 && this.f488a.f665r == this.h) ? this.f488a.f651g : this.t;
    }

    public final int b() {
        return (this.h == 53 && this.f488a.f665r == this.h) ? this.f488a.f652h : this.u;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public final int m101c() {
        return e() ? b() + 6 : b();
    }

    private boolean e() {
        if (this.h == 49 || this.h == 50 || this.h == 52) {
            return true;
        }
        return this.h == 53 && this.f488a.f665r != this.h;
    }

    /* JADX WARN: Code duplicated, block: B:370:0x0c18  */
    public final void a(Graphics graphics, int i, int i2) {
        int i3;
        int i4;
        int i5 = this.p;
        int i6 = this.q;
        if (m109d()) {
            i5 = (be.f272c / 2) - i;
        }
        int iA = (i5 + i) - (a() / 2);
        int iB = (i6 + i2) - (b() / 2);
        this.c = i5 + i;
        this.d = i6 + i2;
        int i7 = be.f272c;
        int i8 = be.f273d;
        int iA2 = (this.p + i) - (a() / 2);
        int iB2 = (this.q + i2) - (b() / 2);
        if (0 < a() + iA2 && i7 > iA2 && b() + iB2 > 0 && iB2 < i8) {
            if (this.h == 54) {
                if (!this.f488a.f626b || this.f488a.w < 0) {
                    be.f271a.a(graphics, this.f489a, (i5 + i) - 2, iB, a(), 2);
                    this.c = (i5 + i) - 2;
                    this.d = iB;
                    return;
                } else {
                    graphics.setColor(255, 255, 255);
                    a.m3a(graphics, this.f489a, i5 + i, iB, a(), 2);
                    this.c = i5 + i;
                    this.d = iB;
                    return;
                }
            }
            if (e()) {
                String str = this.f489a;
                String string = str;
                if (str.equals("")) {
                    return;
                }
                if (this.f488a.f626b && this.f488a.w >= 0) {
                    if (this.g == this.f488a.f660o) {
                        a(graphics, string, i6 + i2, this.u);
                    }
                    graphics.setColor(255, 255, 255);
                    a.m3a(graphics, string, (be.f272c - be.f274a.stringWidth(string)) / 2, i6 + 3 + i2, -1, 0);
                    this.c = (be.f272c - be.f274a.stringWidth(string)) / 2;
                    this.d = i6 + i2 + 3;
                    return;
                }
                int iA3 = be.f271a.a(string);
                if (this.f488a.f660o != this.g || this.f490b || !m102a()) {
                    string = new StringBuffer().append(be.f271a.c).append("~").append(string).toString();
                } else if (this.g == this.f488a.f660o) {
                    a(graphics, string, i6 + i2, this.u);
                }
                be.f271a.a(graphics, string, (be.f272c - iA3) / 2, i6 + 3 + i2, -1, 0);
                this.c = (be.f272c - iA3) / 2;
                this.d = i6 + i2 + 3;
                return;
            }
            if (this.h == 21) {
                l.f635g.a = this.f488a.f660o == this.g ? 0 : 2 + this.e;
                l.f635g.a(iA, iB);
                l.f635g.a(graphics);
                this.c = iA;
                this.d = iB;
                String strM108a = m108a();
                String string2 = strM108a;
                if (strM108a.equals("")) {
                    return;
                }
                if (this.f488a.f660o != this.g || this.f490b || !m102a()) {
                    string2 = new StringBuffer().append(be.f271a.c).append("~").append(string2).toString();
                }
                be.f271a.a(graphics, string2, iA + a() + 4, (i6 - (be.f271a.m1a() / 2)) + i2, -1, 0);
                this.c = iA + a() + 4;
                this.d = (i6 - (be.f271a.m1a() / 2)) + i2;
                return;
            }
            if (this.h == 34) {
                int iF = f();
                if (this.e != 0 || iF == 4) {
                    l.i.a(i5 + i, i6 + i2);
                    l.i.a = iF;
                    l.i.a(graphics);
                    this.c = i5 + i;
                    this.d = i6 + i2;
                } else {
                    l.j.a(i5 + i, i6 + i2);
                    l.j.a = iF;
                    l.j.a(graphics);
                    this.c = i5 + i;
                    this.d = i6 + i2;
                }
                if (this.g <= 14 && this.f488a.f674a.f167m == this.g - 1) {
                    l.i.a(i5 + i, i6 + i2);
                    l.i.a = 0;
                    l.i.a(graphics);
                } else if (this.f488a.f674a.f168n == this.g - 1) {
                    l.i.a(i5 + i, i6 + i2);
                    l.i.a = 1;
                    l.i.a(graphics);
                }
                if (this.e != 0) {
                    if (this.e == -1) {
                        graphics.drawImage(l.f641c, ((i5 + i) + 39) - l.f641c.getWidth(), i6 + i2 + 30, 0);
                        return;
                    } else {
                        a.a(graphics, new StringBuffer().append("").append(this.e).toString(), i5 + i + 39, i6 + i2 + 30, 1);
                        return;
                    }
                }
                return;
            }
            if (this.h == 51) {
                l.f636h.a = 22;
                l.f636h.b = 0;
                l.f636h.a(iA, iB);
                l.f636h.a(graphics);
                l.f636h.b = 0;
                this.c = iA;
                this.d = iB;
                return;
            }
            int i9 = 4;
            if (!m109d()) {
                if (this.f490b) {
                    int i10 = 3 - this.m;
                    i9 = i10;
                    if (i10 < 0) {
                        i9 = 0;
                    }
                } else if (this.f488a.f660o == this.g) {
                    if (m105c()) {
                        if (this.k % 2 == 1) {
                            a(graphics, 1, ((i5 + i) - this.s) - this.f488a.f663p, (i6 + i2) - (this.f488a.f664q / 2));
                            a(graphics, 3, i5 + i + this.r, (i6 + i2) - (this.f488a.f664q / 2));
                        } else {
                            a(graphics, 4, (i5 + i) - (this.f488a.f663p / 2), ((i6 + i2) - this.r) - this.f488a.f664q);
                            a(graphics, 2, (i5 + i) - (this.f488a.f663p / 2), i6 + i2 + this.s);
                        }
                    }
                    i9 = 5;
                } else if (this.n > 0) {
                    i9 = this.n + 5;
                }
            }
            graphics.drawRegion(l.f643e, i9 * a(), 0, a(), b(), 0, iA, iB, 0);
            if (this.h == 42 || this.h == 36) {
                l.f629a.a = 80;
                l.f629a.a(iA + this.f488a.f653i, iB + this.f488a.f654j);
                l.f629a.a(graphics);
                this.c = iA + this.f488a.f653i;
                this.d = iB + this.f488a.f654j;
                int iF2 = this.h == 42 ? f() : h.a[this.g - l.u];
                if (iF2 != -1) {
                    if (this.f488a.f660o != this.g) {
                        l.j.a = iF2;
                        l.j.a(iA + this.f488a.f655k, iB + this.f488a.f656l);
                        l.j.a(graphics);
                        this.c = iA + this.f488a.f655k;
                        this.d = iB + this.f488a.f656l;
                    } else {
                        l.i.a = iF2;
                        l.i.a(iA + this.f488a.f655k, iB + this.f488a.f656l);
                        l.i.a(graphics);
                        this.c = iA + this.f488a.f655k;
                        this.d = iB + this.f488a.f656l;
                    }
                }
                if (this.h == 36) {
                    if (this.f488a.f660o != this.g) {
                        l.l.a = 1;
                    } else {
                        l.l.a = 0;
                    }
                    l.l.a(iA + 32, iB + 36);
                    l.l.a(graphics);
                    this.c = iA + 32;
                    this.d = iB + 36;
                    if (!this.f490b) {
                        int i11 = this.g - l.u;
                        if (m105c() && this.f488a.f660o == this.g) {
                            int i12 = this.r - 5;
                            i3 = i12;
                            if (i12 < -10) {
                                i3 = -10;
                            }
                        } else {
                            i3 = -5;
                        }
                        be.f271a.a(graphics, new StringBuffer().append("").append(this.e).append("/").append((int) h.a(i11)).toString(), i3 + a() + iA + 3, (this.q + i2) - (be.f271a.m1a() / 2), -1, 0);
                        this.c = iA + 3;
                        this.d = (this.q + i2) - (this.u / 2);
                    }
                }
            } else {
                int i13 = -1;
                if (this.h == 1) {
                    i13 = 0;
                } else if (this.h == 3) {
                    i13 = 1;
                } else if (this.h == 26) {
                    i13 = 2;
                } else if (this.h == 29) {
                    i13 = this.e + 3;
                } else if (this.h == 28) {
                    i13 = 6;
                } else if (this.h == 27) {
                    i13 = 7;
                } else if (this.h == 57) {
                    i13 = this.e == 0 ? 11 : this.e + 7;
                } else if (this.h == 58) {
                    i13 = this.e == 0 ? 13 : 12;
                } else if (this.h == 59) {
                    if (this.e != 2) {
                        i13 = this.e == 0 ? 15 : 14;
                    } else {
                        i13 = 65;
                    }
                } else if (this.h == 4) {
                    i13 = 16;
                } else if (this.h == 23) {
                    i13 = (this.f488a.f672a.a != 1 || this.f488a.f672a.mo6a() <= 0) ? 74 : 16;
                } else if (this.h == 5) {
                    i13 = 17;
                } else if (this.h == 33) {
                    i13 = 18;
                } else if (this.h == 56) {
                    i13 = 19;
                } else if (this.h == 30) {
                    i13 = this.e == 0 ? 21 : 20;
                } else if (this.h == 9) {
                    i13 = 22;
                } else if (this.h == 24) {
                    i13 = this.e + 23;
                } else if (this.h == 10) {
                    i13 = this.e + 34;
                } else if (this.h == 11) {
                    i13 = this.e == 0 ? 45 : 46;
                } else if (this.h == 37) {
                    i13 = this.e == 0 ? 76 : 75;
                } else if (this.h == 18) {
                    i13 = this.e == 1 ? 47 : 49;
                } else if (this.h == 60) {
                    i13 = this.e == 0 ? 51 : 50;
                } else if (this.h == 47) {
                    i13 = this.e == 0 ? 52 : 53;
                } else if (this.h == 25 || (this.h == 0 && this.f488a.f665r == 25)) {
                    i13 = 54;
                } else if (this.h == 43) {
                    i13 = this.e == 0 ? 66 : 81;
                } else if (this.h == 38) {
                    i13 = 55;
                } else if (this.h == 35) {
                    i13 = 56;
                } else if (this.h == 13 || this.h == 20) {
                    i13 = 57;
                } else if (this.h == 15) {
                    i13 = 58;
                } else if (this.h == 16) {
                    i13 = 59;
                } else if (this.h == 31) {
                    i13 = (this.f488a.f665r == 42 && l.f621a) ? 16 : 60;
                } else if (this.h == 0 && (this.f488a.f665r == 45 || this.f488a.f665r == 46)) {
                    i13 = 0;
                } else if (this.h == 19 || this.h == 22) {
                    i13 = 62;
                } else if (this.h == 2) {
                    i13 = 61;
                } else if (this.h == 32) {
                    i13 = this.f488a.f665r == 63 ? 61 : 63;
                } else if (this.h == 0) {
                    i13 = 63;
                } else if (this.h == 14) {
                    i13 = 67;
                } else if (this.h == 61) {
                    i13 = 68;
                } else if (this.h == 62) {
                    i13 = 69;
                } else if (this.h == 53) {
                    i13 = 70;
                } else if (this.h == 55) {
                    i13 = 71;
                } else if (this.h == 39) {
                    i13 = 77;
                } else if (this.h == 40) {
                    i13 = 79;
                } else if (this.h == 41) {
                    i13 = 78;
                } else if (this.h == 17) {
                    i13 = 73;
                } else if (this.h == 44) {
                    i13 = 82;
                } else if (this.h == 64) {
                    i13 = 88;
                }
                int i14 = iA + this.f488a.f653i;
                int i15 = iB + this.f488a.f654j;
                this.c = iA;
                this.d = iB;
                if (i13 != -1) {
                    if (m102a()) {
                        if (this.f488a.f660o != this.g) {
                            if (!(this.g == -2) && !m109d()) {
                                l.f630b.a = i13;
                                l.f630b.a(i14, i15);
                                l.f630b.a(graphics);
                            }
                        }
                        l.f629a.a = i13;
                        l.f629a.a(i14, i15);
                        l.f629a.a(graphics);
                    } else {
                        l.f630b.a = i13;
                        l.f630b.a(i14, i15);
                        l.f630b.a(graphics);
                    }
                }
            }
            if (this.h == 27) {
                String string3 = new StringBuffer().append("").append(this.e).toString();
                if (this.f488a.f660o != this.g || this.f490b || !m102a()) {
                    string3 = new StringBuffer().append(be.f271a.c).append("~").append(string3).toString();
                }
                be.f271a.a(graphics, string3, i5 + i + 6, i6 + i2, -1, 2);
            } else if (this.h == 17) {
                String string4 = new StringBuffer().append("").append(this.e + 1).toString();
                if (this.f488a.f660o != this.g || this.f490b || !m102a()) {
                    string4 = new StringBuffer().append(be.f271a.c).append("~").append(string4).toString();
                }
                be.f271a.a(graphics, string4, (i5 + i) - 1, (i6 + i2) - 5, -1, 2);
            }
            if (!m102a() && !this.f490b && this.h != 42 && this.h != 36) {
                l.f631c.a = 1;
                l.f631c.a(iA, iB);
                l.f631c.a(graphics);
            } else if ((this.h == 38 || this.h == 13) && be.f279f && !this.f490b) {
                l.f631c.a = 0;
                l.f631c.a(iA, iB);
                l.f631c.a(graphics);
            }
            if (this.f490b) {
                return;
            }
            String strM108a2 = m108a();
            if (this.h == 53) {
                strM108a2 = this.f489a;
            }
            if (strM108a2.equals("")) {
                return;
            }
            if (this.f488a.f660o != this.g || this.f490b || !m102a()) {
                strM108a2 = new StringBuffer().append(be.f271a.c).append("~").append(strM108a2).toString();
            }
            if (m105c() && this.f488a.f660o == this.g) {
                int i16 = this.r - 5;
                i4 = i16;
                if (i16 < -10) {
                    i4 = -10;
                }
            } else {
                i4 = -5;
            }
            if (this.k % 2 == 0 || this.h == 53) {
                be.f271a.a(graphics, strM108a2, i5 + i + 2, iB + b() + i4 + 5, -1, 2);
            } else {
                be.f271a.a(graphics, strM108a2, iA + a() + i4, (i6 - (be.f271a.m1a() / 2)) + i2, -1, 0);
            }
        }
    }

    private int f() {
        boolean z = true;
        int i = 4;
        if (this.h == 34) {
            if (this.g <= 14) {
                if (this.f488a.f674a.f163a[this.g - 1] == 0) {
                    if (!be.f298a[this.g - 1]) {
                        z = false;
                    }
                }
                i = this.g + 4;
            } else {
                if (this.f488a.f674a.f169d[(this.g - 1) - 14] == 0) {
                    if (!be.f299b[(this.g - 1) - 14]) {
                        z = false;
                    }
                }
                i = this.g + 4;
            }
        } else if (this.h == 42) {
            int i2 = this.g;
            int i3 = (14 + l.t) - 1;
            i = (this.g - l.t) + 6;
        }
        if ((!be.a || this.h != 42) && !z) {
            i = 4;
        }
        return i;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final boolean m102a() {
        if (this.a) {
            return false;
        }
        if ((this.h == 4 || this.h == 5 || this.h == 26) && l.f650d) {
            return false;
        }
        if (this.h == 10 && !q.a) {
            return false;
        }
        if (this.h == 24 && !q.b) {
            return false;
        }
        if (this.h != 34 || this.f488a.f674a == null) {
            return true;
        }
        if (this.g <= 14) {
            return this.f488a.f674a.f163a[this.g - 1] != 0;
        }
        if (this.f488a.f674a.f169d[(this.g - 1) - 14] == 0) {
            return false;
        }
        return (this.g - 1) - 14 != 0 || this.f488a.f674a.f179p < this.f488a.f674a.f178o;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final void m103a() {
        int i = 4;
        if (this.f490b) {
            i = 2;
        }
        if (this.m > 0) {
            this.m++;
            if (this.m > 3) {
                this.f490b = false;
            }
        }
        int i2 = this.f487a;
        int i3 = this.b;
        if (this.p != i2) {
            int i4 = (i2 - this.p) / i;
            int i5 = i4;
            if (i4 == 0) {
                i5 = this.p > i2 ? -1 : 1;
            }
            this.p += i5;
        }
        if (this.q != i3) {
            int i6 = (i3 - this.q) / i;
            int i7 = i6;
            if (i6 == 0) {
                i7 = this.q > i3 ? -1 : 1;
            }
            this.q += i7;
        }
        int iA = this.k % 2 == 1 ? (a() / 2) - 14 : (b() / 2) - 14;
        if (this.f491d) {
            if (this.r > 0) {
                this.r -= 4;
            }
        } else if (this.r < iA) {
            this.r += 4;
        }
        if (this.f492c) {
            if (this.s > 0) {
                this.s -= 4;
            }
        } else if (this.s < iA) {
            this.s += 4;
        }
        if (this.m == 0 && this.p == i2 && this.q == i3) {
            this.m = 1;
        }
        if (this.f488a.f660o == this.g) {
            this.o = 0;
            return;
        }
        this.o++;
        if (this.o > 9) {
            this.o = 9;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final boolean m104b() {
        if ((this.h == 21 && this.f488a.f625c != -1 && this.f488a.f625c != this.g) || this.f488a.f660o == -1 || this.f488a.f658a[this.f488a.f660o] == null || this.f488a.f658a[this.f488a.f660o].i == -1) {
            return false;
        }
        boolean z = this.f490b || this.i == this.f488a.f658a[this.f488a.f660o].i || this.i == this.f488a.f658a[this.f488a.f658a[this.f488a.f660o].i].i || this.i == this.f488a.f660o;
        boolean z2 = z;
        if (z || this.f488a.f658a[this.f488a.f658a[this.f488a.f660o].i].i == -1) {
            return z2;
        }
        return this.i == this.f488a.f658a[this.f488a.f658a[this.f488a.f658a[this.f488a.f660o].i].i].i;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public final boolean m105c() {
        if (m102a()) {
            return this.h == 10 || this.h == 24 || this.h == 47 || this.h == 43 || this.h == 11 || this.h == 18 || this.h == 37 || this.h == 27 || this.h == 29 || this.h == 28 || this.h == 42 || this.h == 36 || this.h == 58 || this.h == 59 || this.h == 57 || this.h == 30 || this.h == 60 || this.h == 17;
        }
        return false;
    }

    private int g() {
        if (this.h == 10 || this.h == 24) {
            return 10;
        }
        if (this.h == 11 || this.h == 47 || this.h == 58 || this.h == 30 || this.h == 60 || this.h == 37 || this.h == 43 || this.h == 18) {
            return 1;
        }
        if (this.h == 27) {
            return 10;
        }
        if (this.h == 28) {
            return this.f488a.f673a.length - 1;
        }
        if (this.h == 29 || this.h == 59) {
            return 2;
        }
        if (this.h == 42) {
            if (this.e != -1) {
                if (this.g < (14 + l.t) - 1) {
                    if (this.f488a.m135a() / bq.c[(this.g - l.t) + 1] > 0) {
                        return this.e + 1;
                    }
                } else if (this.f488a.m135a() / bq.d[((this.g - l.t) - 14) + 1] > 0) {
                    return this.e + 1;
                }
            }
            return this.e;
        }
        if (this.h != 36) {
            if (this.h == 17) {
                return l.f622a;
            }
            return this.h == 57 ? 3 : 0;
        }
        int i = this.g - l.u;
        if (h.a(i) > this.e && this.f488a.m135a() / 100 > 0) {
            return h.a(i);
        }
        return this.e;
    }

    private int h() {
        if (this.h == 42) {
            return this.e == -1 ? this.e : this.f;
        }
        if (this.h == 36) {
            return this.f;
        }
        return 0;
    }

    public final void a(int i, boolean z) {
        if (this.h == 42) {
            if (this.g < (14 + l.t) - 1) {
                int i2 = (this.g - l.t) + 1;
                if ((i <= 0 || this.f488a.m135a() < bq.c[i2] * i) && (i >= 0 || this.e <= h())) {
                    return;
                }
                this.f488a.h((-bq.c[i2]) * i);
                if (!l.f621a || this.f488a.f647c) {
                    int[] iArr = this.f488a.f674a.f163a;
                    iArr[i2] = iArr[i2] + (bq.a[i2] * i);
                } else {
                    int[] iArr2 = l.a;
                    iArr2[i2] = iArr2[i2] + (bq.a[i2] * i);
                }
                this.e += bq.a[i2] * i;
                be.f275a.a(be.l, 1);
            } else {
                int i3 = ((this.g - l.t) - 14) + 1;
                if ((i <= 0 || this.f488a.m135a() < bq.d[i3] * i) && (i >= 0 || this.e <= h())) {
                    return;
                }
                this.f488a.h((-bq.d[i3]) * i);
                if (!l.f621a || this.f488a.f647c) {
                    int[] iArr3 = this.f488a.f674a.f169d;
                    iArr3[i3] = iArr3[i3] + (bq.b[i3] * i);
                } else {
                    int[] iArr4 = l.b;
                    iArr4[i3] = iArr4[i3] + (bq.b[i3] * i);
                }
                this.e += bq.b[i3] * i;
                be.f275a.a(be.l, 1);
            }
        } else if (this.h == 36) {
            int i4 = this.g - l.u;
            int i5 = i * 100;
            if ((i <= 0 || this.f488a.m135a() < i5 || this.e + i > g()) && (i >= 0 || this.e <= h())) {
                return;
            }
            this.f488a.h(-i5);
            if (!l.f621a || this.f488a.f647c) {
                int[] iArr5 = this.f488a.f674a.f166c;
                iArr5[i4] = iArr5[i4] + i;
            } else {
                int[] iArr6 = l.c;
                iArr6[i4] = iArr6[i4] + i;
            }
            be.m86b(i);
            this.e += i;
            be.f275a.a(be.l, 1);
        } else if (z) {
            this.e += i;
            if (this.e < h()) {
                this.e = g();
            } else if (this.e > g()) {
                this.e = h();
            }
        } else {
            if (this.e == h() && i < 0) {
                return;
            }
            if (this.e == g() && i > 0) {
                return;
            } else {
                this.e += i;
            }
        }
        this.f491d = this.e == g();
        this.f492c = this.e == h();
        if (this.h == 10) {
            int iM80b = be.m80b();
            be.R = this.e * 10;
            if (iM80b == 0 && be.R != 0) {
                be.f285i = true;
                this.f488a.n();
                return;
            } else if (be.m80b() == 0) {
                be.f275a.d();
                return;
            } else {
                be.f275a.a();
                return;
            }
        }
        if (this.h == 24) {
            be.S = this.e * 10;
            if (this.e > 0) {
                be.f286j = true;
            }
            if (be.f275a != null) {
                be.f275a.b();
                if (be.m79a() > 0) {
                    be.f275a.a(be.f, 1);
                    return;
                }
                return;
            }
            return;
        }
        if (this.h == 11) {
            boolean z2 = this.e == 1;
            be.f287k = z2;
            if (z2) {
                w.a(200, 1);
                return;
            }
            return;
        }
        if (this.h == 37) {
            be.f284h = this.e == 1;
            return;
        }
        if (this.h == 18) {
            be.f288l = this.e == 0;
            return;
        }
        if (this.h == 60) {
            be.f305o = this.e == 1;
            return;
        }
        if (this.h == 27) {
            be.T = this.e;
            return;
        }
        if (this.h == 29) {
            be.V = this.e;
            be.f263a = (byte) this.e;
            be.U = 0;
            this.f488a.g();
            return;
        }
        if (this.h == 28) {
            be.U = this.e;
            return;
        }
        if (this.h == 47) {
            be.f300m = this.e == 1;
            return;
        }
        if (this.h == 43) {
            be.f283g = this.e == 1;
            return;
        }
        if (this.h == 58) {
            be.f302g = (byte) this.e;
            return;
        }
        if (this.h == 57) {
            be.f301f = (byte) this.e;
            return;
        }
        if (this.h == 30) {
            be.f304n = this.e == 1;
            be.f264c = this.e == 1;
        } else if (this.h == 59) {
            be.f303h = (byte) this.e;
        } else if (this.h == 17) {
            be.f294e = (byte) this.e;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final void m106b() {
        this.r = 0;
        this.s = 0;
        this.f491d = this.e == g();
        this.f492c = this.e == h();
    }

    private void a(Graphics graphics, int i, int i2, int i3) {
        graphics.drawRegion(l.f644f, (i - 1) * this.f488a.f663p, 0, this.f488a.f663p, this.f488a.f664q, 0, i2, i3, 0);
    }

    private void a(Graphics graphics, String str, int i, int i2) {
        int iA;
        int i3;
        int i4 = i - ((l.k.d - i2) >> 1);
        if (!this.f488a.f626b || this.f488a.w < 2) {
            iA = be.f271a.a(str);
            if (!this.f488a.f626b) {
                i4--;
            }
        } else {
            iA = a.b(str);
            i4++;
        }
        int i5 = 0;
        while (true) {
            i3 = i5;
            if (i3 > iA) {
                break;
            } else {
                i5 = i3 + l.k.c;
            }
        }
        int i6 = ((be.f272c - i3) / 2) - l.k.c;
        l.k.a = 0;
        l.k.a(i6, i4);
        l.k.a(graphics);
        int i7 = i6;
        int i8 = l.k.c;
        while (true) {
            int i9 = i7 + i8;
            if (i9 >= (be.f272c + i3) / 2) {
                l.k.a = 2;
                l.k.a(i9, i4);
                l.k.a(graphics);
                return;
            } else {
                l.k.a = 1;
                l.k.a(i9, i4);
                l.k.a(graphics);
                i7 = i9;
                i8 = l.k.c;
            }
        }
    }

    public final void a(int i) {
        this.p = i;
    }

    public final void b(int i) {
        this.q = i;
    }

    public final int d() {
        return this.p;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public final int m107e() {
        return this.q;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final String m108a() {
        if (this.h == 33 || this.h == 39) {
            return this.f489a;
        }
        if (this.h == 28) {
            return this.f488a.f673a[this.e];
        }
        if (this.h == 21) {
            return this.f489a;
        }
        if (this.h == 55 && this.f488a.f665r == this.h && this.f488a.f627a == null) {
            return new StringBuffer().append("+").append(this.f489a).toString();
        }
        return this.h == 42 ? new StringBuffer().append("").append(this.e).toString() : "";
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public final boolean m109d() {
        return this.h == 61 || this.h == 62;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final String m110b() {
        if (this.f488a.f665r == 49) {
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
        String strM118a = bt.m118a(this.h);
        if (this.h == 10 || this.h == 24) {
            strM118a = this.e == 0 ? new StringBuffer().append(strM118a).append(": ").append(bt.b(7)).toString() : new StringBuffer().append(strM118a).append(": ").append(this.e).toString();
        } else if (this.h == 47 || this.h == 11 || this.h == 37 || this.h == 43) {
            strM118a = this.e == 0 ? new StringBuffer().append(strM118a).append(": ").append(bt.b(7)).toString() : new StringBuffer().append(strM118a).append(": ").append(bt.b(6)).toString();
        } else if (this.h == 18) {
            strM118a = this.e == 0 ? new StringBuffer().append(strM118a).append(": ").append(bt.b(8)).toString() : new StringBuffer().append(strM118a).append(": ").append(bt.b(10)).toString();
        } else if (this.h == 58) {
            strM118a = new StringBuffer().append(strM118a).append(": ").append(bt.b(12 + this.e)).toString();
        } else if (this.h == 57) {
            strM118a = this.e == 0 ? new StringBuffer().append(strM118a).append(": ").append(bt.b(14)).toString() : new StringBuffer().append(strM118a).append(": ").append(bt.b(7 + this.e)).toString();
        } else if (this.h == 60) {
            strM118a = this.e == 0 ? new StringBuffer().append(strM118a).append(": ").append(bt.b(8)).toString() : new StringBuffer().append(strM118a).append(": ").append(bt.b(10)).toString();
        } else if (this.h == 30) {
            strM118a = this.e == 1 ? new StringBuffer().append(strM118a).append(": ").append(bt.b(6)).toString() : new StringBuffer().append(strM118a).append(": ").append(bt.b(7)).toString();
        }
        return strM118a;
    }

    static {
        int[] iArr = {16, 9, 3, 0, 0, 4, 10, 17, 24, 28};
        int[] iArr2 = {29, 28, 24, 18, 10, 4, 0, 0, 3, 9};
    }
}
