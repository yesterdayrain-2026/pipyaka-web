package defpackage;

import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ba.class */
public final class ba {
    private static byte[] a = {17, 18, 19, 20};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ax f229a;
    private int f;
    private int g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f230a;
    public boolean b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public i f231a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f232a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f233a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f234b;
    public int c;
    private int h;
    private int i;
    public int d;
    private int j;
    private int k;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private i[] f235a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int[] f236a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int[] f237b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private int[] f238c;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f239b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f240a;
    public int e;
    private int l;
    private int m;
    private int n;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public boolean f241c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private boolean f242d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private boolean f243e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [double, i] */
    public ba(k kVar, int i, int i2, byte b, boolean z, int i3) {
        this.f233a = i * 10;
        this.f234b = i2 * 10;
        this.f240a = b;
        switch (this.f240a) {
            case 0:
                this.f231a = new i(kVar);
                break;
            case 1:
                this.f231a = new i(kVar);
                this.f231a.f615b = (byte) i3;
                break;
            case 2:
                this.f231a = new i(kVar);
                this.f231a.a(false, false, (byte) i3);
                break;
            case 3:
                this.f231a = new i(kVar);
                this.f231a.a(false, false, (byte) i3);
                break;
            case 4:
                this.f231a = new i(kVar);
                this.f231a.a(true, false, (byte) i3);
                break;
            case 5:
                this.f231a = new i(kVar);
                this.f231a.a(true, false, (byte) i3);
                break;
            case 6:
                this.f231a = new i(kVar);
                this.f231a.a((byte) 4, (byte) 2);
                break;
            case 7:
                this.f231a = new i(kVar);
                this.d = 15;
                a();
                break;
            case 9:
                this.f235a = new i[6];
                this.f236a = new int[6];
                this.f237b = new int[6];
                this.f239b = new byte[6];
                byte b2 = 0;
                while (true) {
                    byte b3 = b2;
                    if (b3 >= 6) {
                        this.e = 50;
                    } else {
                        this.f235a[b3] = new i(kVar);
                        this.f239b[b3] = -1;
                        b2 = (byte) (b3 + 1);
                    }
                    break;
                }
                break;
            case 10:
                this.f235a = new i[12];
                this.f236a = new int[12];
                this.f237b = new int[12];
                this.f238c = new int[12];
                this.f239b = new byte[12];
                byte b4 = 0;
                while (true) {
                    byte b5 = b4;
                    if (b5 < 12) {
                        this.f235a[b5] = new i(kVar);
                        this.f238c[b5] = -(b5 << 2);
                        this.f239b[b5] = -1;
                        b4 = (byte) (b5 + 1);
                    }
                    break;
                }
                break;
            case 11:
                this.f235a = new i[35];
                this.f236a = new int[35];
                this.f237b = new int[35];
                this.f238c = new int[35];
                this.f239b = new byte[175];
                byte b6 = 0;
                while (true) {
                    byte b7 = b6;
                    if (b7 < 35) {
                        i[] iVarArr = this.f235a;
                        ?? iVar = new i(kVar);
                        iVarArr[b7] = iVar;
                        int iCos = (int) ((Math.cos(0.017444444444444446d * ((double) ((b7 * 36) % 360))) * ((double) (35 - b7))) / 2.0d);
                        int iSin = (int) ((Math.sin(iVar) * ((double) (35 - b7))) / 2.0d);
                        this.f239b[b7 * 5] = (byte) iCos;
                        this.f239b[(b7 * 5) + 1] = (byte) iSin;
                        this.f239b[(b7 * 5) + 2] = (byte) (b7 / 3);
                        this.f239b[(b7 * 5) + 3] = (byte) (15 + (b7 / 3));
                        if (b7 > 0) {
                            this.f238c[b7] = 35 / b7;
                        }
                        this.f235a[b7].a(null, (byte) 0, (byte) 0, (byte) 16, (byte) 17, true, false, (byte) 0);
                        this.f235a[b7].f615b = (byte) be.f312a.nextInt(17);
                        this.f235a[b7].f614a = (byte) be.f312a.nextInt(17);
                        b6 = (byte) (b7 + 1);
                    }
                    break;
                }
                break;
            case 12:
                this.f231a = new i(kVar);
                break;
        }
        this.f241c = z;
        bi.f414h.addElement(this);
    }

    public final void a() {
        char c;
        this.l = be.f312a.nextInt(bi.f460c * 30) * 10;
        this.m = be.f312a.nextInt(bi.f461d * 30) * 10;
        if (this.l - this.f233a > 0) {
            this.h = this.d;
        } else if (this.l - this.f233a < 0) {
            this.h = -this.d;
        }
        if (this.m - this.f234b > 0) {
            this.i = this.d;
        } else if (this.m - this.f234b < 0) {
            this.i = -this.d;
        }
        if (this.h > 0) {
            c = this.i > 0 ? (char) 7 : (char) 6;
        } else {
            c = this.i > 0 ? (char) 4 : (char) 5;
        }
        switch (c) {
            case 4:
                this.f231a.f611a = false;
                this.f231a.a(null, (byte) 0, (byte) -1, (byte) -1, (byte) 9, true, false, (byte) 0);
                break;
            case 5:
                this.f231a.f611a = false;
                this.f231a.a(null, (byte) 9, (byte) -1, (byte) -1, (byte) 18, true, false, (byte) 0);
                break;
            case 6:
                this.f231a.f611a = false;
                this.f231a.a(null, (byte) 18, (byte) -1, (byte) -1, (byte) 27, true, false, (byte) 0);
                break;
            case 7:
            default:
                this.f231a.f611a = false;
                this.f231a.a(null, (byte) 27, (byte) -1, (byte) -1, (byte) 36, true, false, (byte) 0);
                break;
        }
        this.e = 5 + be.f312a.nextInt(20);
    }

    public final void a(ax axVar, int i, int i2) {
        this.f229a = axVar;
        this.f = 0;
        this.g = i2;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x03ed  */
    public final void b() {
        ba baVar;
        boolean z;
        if (this.f240a != 1 && this.f231a != null) {
            this.f231a.b();
        }
        if (this.f229a != null) {
            this.f233a = (this.f229a.f / 10) * 10;
            this.f234b = (this.f229a.g / 10) * 10;
            if ((this.f229a instanceof az) && ((az) this.f229a).g()) {
                this.f229a = null;
                this.f230a = true;
            }
        }
        if (this.f240a == 0) {
            this.f234b -= 10;
            this.e++;
            if (this.e == 50) {
                if (this.f231a.f615b == 0) {
                    this.f231a.a((byte) 7, (byte) 1);
                }
                if (this.f231a.f615b == 8) {
                    this.f231a.a((byte) 15, (byte) 1);
                }
            }
            if (this.e <= 50 || this.f231a.f611a) {
                return;
            }
        } else if (this.f240a == 2) {
            if (this.f231a.f611a) {
                return;
            }
        } else if (this.f240a == 3 || this.f240a == 5 || this.f240a == 1) {
            this.e--;
            if (this.e > 0) {
                return;
            }
        } else if (this.f240a == 6) {
            this.e--;
            if (this.e == 5) {
                this.f231a.a();
                this.f231a.f615b = (byte) (this.f231a.a.g - 4);
                this.f231a.a((byte) (this.f231a.a.g - 1), (byte) 2);
            } else if (!this.f231a.f611a) {
                this.f231a.a(new byte[]{4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, true, false, (byte) 2);
            }
            if (this.e > 0) {
                return;
            }
        } else {
            if (this.f240a == 7) {
                if (Math.abs(this.l - this.f233a) >= 60 || Math.abs(this.m - this.f234b) >= 60) {
                    if (this.d > 15) {
                        this.d--;
                    }
                    if (this.l - this.f233a > 10) {
                        this.h = this.d;
                    } else if (this.l - this.f233a < 10) {
                        this.h = -this.d;
                    }
                    if (this.m - this.f234b > 10) {
                        this.i = this.d;
                    } else if (this.m - this.f234b < 10) {
                        this.i = -this.d;
                    }
                    int iAbs = Math.abs(this.l - this.f233a);
                    int iAbs2 = Math.abs(this.m - this.f234b);
                    if (iAbs2 > iAbs && iAbs > 0 && iAbs2 / iAbs > 0) {
                        this.h /= iAbs2 / iAbs;
                    } else if (iAbs > iAbs2 && iAbs2 > 0 && iAbs / iAbs2 > 0) {
                        this.i /= iAbs / iAbs2;
                    }
                    this.n = 0;
                    if (this.c > 500) {
                        this.f241c = true;
                    } else {
                        this.f241c = false;
                    }
                    if (iAbs >= 100 || iAbs2 >= 100) {
                        this.e--;
                        if (this.e <= 0) {
                            if (this.c > 900) {
                                baVar = this;
                                z = true;
                            } else {
                                baVar = this;
                                z = !this.f243e;
                            }
                            baVar.f243e = z;
                            this.e = be.f312a.nextInt(40);
                        }
                    } else {
                        this.f243e = true;
                    }
                    if (this.c > 1200) {
                        this.c -= 10;
                    } else if (this.f243e) {
                        if (this.c > 50) {
                            this.c -= 10;
                        }
                    } else if (this.c < 1200) {
                        this.c += 10;
                    }
                } else if (this.f242d) {
                    this.e--;
                    if (bi.f355a % 8 == 0 && this.c <= 300 && az.a(this.f233a / 10, this.f234b / 10, (az) null, -1, 60) != null) {
                        this.e = 0;
                        this.d = 35;
                    }
                    if (this.e <= 0) {
                        a();
                        this.f242d = false;
                    }
                } else {
                    this.h = 0;
                    this.i = 0;
                    this.j = 0;
                    this.k = 0;
                    if (this.c > 0) {
                        this.c -= 20;
                    } else {
                        this.f242d = true;
                        this.f231a.a();
                        this.e = 20 + be.f312a.nextInt(150);
                    }
                }
                this.f233a += this.h;
                this.f234b += this.i;
                return;
            }
            if (this.f240a == 8) {
                this.c += 10;
                this.e++;
                if (this.e <= 75) {
                    return;
                }
            } else {
                if (this.f240a == 9) {
                    if (this.f235a == null || this.f236a == null || this.f237b == null || this.f239b == null) {
                        this.f230a = true;
                        return;
                    }
                    this.c += 5;
                    if (this.c >= 360) {
                        this.c = 0;
                    }
                    if (this.e > 0) {
                        this.e--;
                    }
                    if (this.e == 0 && bi.f355a % 5 == 0) {
                        for (int length = this.f235a.length - 1; length >= 0; length--) {
                            if (this.f235a[length] != null && this.f239b[length] == 0) {
                                this.f239b[length] = 1;
                                this.f235a[length].a();
                                this.f235a[length].a(a, false, false, (byte) 0);
                                break;
                            }
                        }
                    }
                    boolean z2 = true;
                    byte b = 0;
                    while (true) {
                        byte b2 = b;
                        if (b2 >= this.f235a.length) {
                            break;
                        }
                        if (this.f235a[b2] != null) {
                            if (this.f239b[b2] == -1) {
                                this.f235a[b2].a(null, (byte) be.f312a.nextInt(17), (byte) 0, (byte) 16, (byte) 17, true, false, (byte) 0);
                                this.f239b[b2] = 0;
                            } else if (this.f239b[b2] == 1 && !this.f235a[b2].f611a) {
                                this.f235a[b2] = null;
                            }
                            double length2 = 0.017444444444444446d * ((double) ((((360 / this.f235a.length) * b2) + this.c) % 360));
                            this.f236a[b2] = (int) (Math.cos(length2) * 20.0d);
                            this.f237b[b2] = (int) (Math.sin(length2) * 10.0d);
                            if (this.f235a != null) {
                                z2 = false;
                                this.f235a[b2].b();
                            }
                        }
                        b = (byte) (b2 + 1);
                    }
                    if (z2) {
                        this.f230a = true;
                        return;
                    }
                    return;
                }
                if (this.f240a == 10) {
                    if (this.f235a == null || this.f236a == null || this.f237b == null || this.f238c == null || this.f239b == null) {
                        this.f230a = true;
                        return;
                    }
                    this.c -= 10;
                    if (this.c <= 0) {
                        this.c = 360;
                    }
                    boolean z3 = true;
                    byte b3 = 0;
                    while (true) {
                        byte b4 = b3;
                        if (b4 >= this.f235a.length) {
                            break;
                        }
                        if (this.f235a[b4] != null) {
                            int i = ((b4 * 60) + this.c) % 360;
                            double d = i != 0 ? 0.017444444444444446d * ((double) i) : 0.0d;
                            this.f236a[b4] = (int) (Math.cos(d) * 20.0d);
                            this.f237b[b4] = (int) (Math.sin(d) * 15.0d);
                            int[] iArr = this.f238c;
                            iArr[b4] = iArr[b4] + 2;
                            if (this.f239b[b4] == -1) {
                                if (this.f238c[b4] >= 0 && !this.f235a[b4].f611a) {
                                    this.f235a[b4].a(a, false, true, (byte) 0);
                                    this.f239b[b4] = 0;
                                }
                            } else if (this.f239b[b4] == 0) {
                                if (!this.f235a[b4].f611a) {
                                    this.f235a[b4].a(null, (byte) 0, (byte) 0, (byte) 16, (byte) 17, true, false, (byte) 0);
                                    this.f235a[b4].f618c = (byte) 1;
                                    this.f239b[b4] = 1;
                                }
                            } else if (this.f239b[b4] == 1) {
                                if (!this.f235a[b4].f611a) {
                                    this.f235a[b4].a(a, false, false, (byte) 0);
                                    this.f239b[b4] = 2;
                                }
                            } else if (!this.f235a[b4].f611a) {
                                this.f235a[b4] = null;
                            }
                            if (this.f235a[b4] != null) {
                                z3 = false;
                                this.f235a[b4].b();
                            }
                        }
                        b3 = (byte) (b4 + 1);
                    }
                    if (z3) {
                        this.f230a = true;
                        return;
                    }
                    return;
                }
                if (this.f240a == 11) {
                    if (this.f235a == null || this.f236a == null || this.f237b == null || this.f238c == null || this.f239b == null) {
                        this.f230a = true;
                        return;
                    }
                    boolean z4 = true;
                    this.f242d = true;
                    byte b5 = 0;
                    while (true) {
                        byte b6 = b5;
                        if (b6 >= this.f235a.length) {
                            break;
                        }
                        if (this.f235a[b6] != null) {
                            int[] iArr2 = this.f236a;
                            iArr2[b6] = iArr2[b6] + this.f239b[b6 * 5];
                            int[] iArr3 = this.f237b;
                            iArr3[b6] = iArr3[b6] + this.f239b[(b6 * 5) + 1];
                            int[] iArr4 = this.f238c;
                            iArr4[b6] = iArr4[b6] + this.f239b[(b6 * 5) + 2];
                            byte[] bArr = this.f239b;
                            int i2 = (b6 * 5) + 3;
                            bArr[i2] = (byte) (bArr[i2] - 1);
                            if (this.f239b[(b6 * 5) + 4] == 0) {
                                if (this.f239b[(b6 * 5) + 3] <= 5) {
                                    this.f239b[(b6 * 5) + 4] = 1;
                                    this.f235a[b6].a();
                                    this.f235a[b6].a(a, false, false, (byte) 0);
                                }
                            } else if (this.f239b[(b6 * 5) + 3] <= 0) {
                                this.f235a[b6] = null;
                            }
                            if (this.f235a[b6] != null) {
                                z4 = false;
                                this.f235a[b6].b();
                            }
                        }
                        b5 = (byte) (b6 + 1);
                    }
                    if (z4) {
                        this.f230a = true;
                        return;
                    }
                    return;
                }
                if (this.f240a != 12) {
                    return;
                }
                if (this.f231a != null && this.f231a.f611a) {
                    return;
                }
            }
        }
        this.f230a = true;
    }

    public final void a(Graphics graphics) {
        int i;
        int i2;
        i iVar;
        Graphics graphics2;
        int i3;
        int i4;
        int i5;
        if (bi._a0()) {
            return;
        }
        if (this.f229a != null) {
            int i6 = 0;
            if (this.f229a instanceof c) {
                i6 = ((c) this.f229a).f601c;
            }
            int i7 = (this.f229a.f / 10) - bi.f449j;
            int i8 = ((this.f229a.g / 10) - i6) - bi.f450k;
            i = i7 + this.f;
            i2 = i8 + this.g;
            if (this.f229a instanceof az) {
                i2 -= ((az) this.f229a).f151e / 10;
            }
        } else {
            i = (this.f233a / 10) - bi.f449j;
            i2 = (this.f234b / 10) - bi.f450k;
        }
        if (this.f231a != null) {
            if (this.f240a == 7 && bi.f385A != null) {
                bi.f385A.a(i - (bi.f385A.c / 2), (i2 - (bi.f385A.d / 2)) + 2);
                bi.f385A.a(graphics);
            }
            this.f231a.a(graphics, i, i2 - (this.c / 10));
        }
        if (this.f232a != null) {
            be.f271a.a(graphics, this.f232a, i, i2 - (this.c / 10), -1, 2);
        }
        if (this.f235a == null || this.f236a == null || this.f237b == null) {
            return;
        }
        byte b = 0;
        while (true) {
            byte b2 = b;
            if (b2 >= this.f235a.length) {
                return;
            }
            if (this.f235a[b2] != null && ((this.f238c != null && this.f238c[b2] >= 0) || this.f238c == null)) {
                if (this.f240a == 11) {
                    iVar = this.f235a[b2];
                    graphics2 = graphics;
                    i3 = i + (this.f236a[b2] / 5);
                    i4 = i2 + (this.f237b[b2] / 5);
                    i5 = this.f238c[b2] / 5;
                } else {
                    iVar = this.f235a[b2];
                    graphics2 = graphics;
                    i3 = i + this.f236a[b2];
                    i4 = i2 + this.f237b[b2];
                    i5 = this.f238c != null ? this.f238c[b2] : 0;
                }
                iVar.a(graphics2, i3, i4 - i5);
            }
            b = (byte) (b2 + 1);
        }
    }

    public final void c() {
        if (bi._a1()) {
            return;
        }
        this.f230a = true;
    }
}
