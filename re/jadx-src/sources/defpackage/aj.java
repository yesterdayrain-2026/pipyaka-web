package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:aj.class */
public final class aj extends ax {
    public static byte[] a = {3, 2, 1, 0, 0, 0, 0, 1, 2, 3, 3};
    public static byte[] b = {3, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 3, 3};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f37a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private az f38a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private az f39b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte f40b;
    private byte c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private i f41a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private i f42b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f43a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int f44b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private int f45c;
    private byte d;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private int f46d;
    private int e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f47a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private boolean f48c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f49a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f50b;

    private aj(byte b2, byte b3, int i, int i2, int i3, int i4, az azVar, az azVar2, int i5) {
        super((byte) -1, (byte) -1, i, i2);
        this.f40b = b2;
        this.f43a = i3;
        switch (this.f40b) {
            case 1:
                this.f41a = new i(bi.f370l);
                this.f41a.a(false, false, (byte) 0);
                if (bi.f389E != null) {
                    this.f42b = new i(bi.f389E);
                    this.f42b.a(a, false, false, (byte) 0);
                }
                this.c = (byte) 0;
                if (i4 >= 30) {
                    this.e = 20;
                } else {
                    this.e = 10;
                }
                break;
            case 2:
                if (bi.W != null) {
                    this.f41a = new i(bi.W);
                    this.f41a.a(false, false, (byte) 1);
                }
                if (bi.f386B != null) {
                    this.f42b = new i(bi.f386B);
                    this.f42b.a(new byte[]{2}, false, false, (byte) 3);
                    this.f44b = 8;
                }
                this.c = (byte) 0;
                this.e = 10;
                break;
            case 3:
                this.f48c = true;
                break;
            case 4:
            case 6:
                this.f41a = new i(bi.ar);
                this.f41a.a(false, false, (byte) 1);
                if (bi.f392H != null) {
                    this.f42b = new i(bi.f392H);
                    this.f42b.a(a, false, false, (byte) 0);
                }
                if (bi.au != null) {
                    new ba(bi.au, this.f / 10, (this.g / 10) - 10, (byte) 2, false, 2).c = this.f43a * 10;
                }
                this.c = (byte) 0;
                if (i4 >= 30) {
                    this.e = 20;
                } else {
                    this.e = 10;
                }
                break;
            case 5:
                this.f41a = new i(bi.f376r);
                this.f41a.a(false, false, (byte) 0);
                if (bi.f389E != null) {
                    this.f42b = new i(bi.f389E);
                    this.f42b.a(a, false, false, (byte) 0);
                }
                this.c = (byte) 0;
                this.e = 14;
                break;
            case 7:
                this.f41a = new i(bi.f381w);
                this.f41a.a(false, false, (byte) 0);
                if (bi.f389E != null) {
                    this.f42b = new i(bi.f389E);
                    this.f42b.a(a, false, false, (byte) 0);
                }
                this.c = (byte) 0;
                this.e = 14;
                break;
            case 8:
                this.f41a = new i(bi.f383y);
                this.f41a.a(false, false, (byte) 0);
                if (bi.f389E != null) {
                    this.f42b = new i(bi.f389E);
                    this.f42b.a(a, false, false, (byte) 0);
                }
                this.c = (byte) 0;
                if (i4 >= 30) {
                    this.e = 20;
                } else {
                    this.e = 10;
                }
                break;
        }
        this.d = b3;
        if (this.d <= 0) {
            this.d = (byte) 1;
        }
        this.f46d = i4;
        this.f38a = azVar;
        this.f39b = azVar2;
        this.f45c = i5;
        if (bi.f410d != null) {
            bi.f410d.addElement(this);
        }
    }

    public static aj a(byte b2, byte b3, int i, int i2, int i3, int i4, az azVar, az azVar2, int i5) {
        if (a((byte) (i / 30), (byte) (i2 / 30))) {
            return new aj(b2, b3, i, i2, i3, i4, azVar, azVar2, i5);
        }
        return null;
    }

    @Override // defpackage.ax
    /* JADX INFO: renamed from: a */
    public final void mo30a() {
        bq[] bqVarArrB;
        az[] azVarArrA;
        if (this.f37a) {
            return;
        }
        if (!this.f48c) {
            if (this.c == 0 || (this.f41a != null && this.f41a.f615b == this.c)) {
                this.c = (byte) -1;
                int iA = a(bi.f449j + (be.f272c / 2), bi.f450k + (be.f273d / 2), this.f / 10, this.g / 10);
                int iA2 = a(0, 0, be.f272c, be.f273d);
                int i = this.e;
                if (iA < iA2 && iA2 != 0) {
                    int i2 = (i * (100 - ((iA * 100) / iA2))) / 100;
                    bi.a(i2, i2);
                }
                if (this.f40b == 1 || this.f40b == 4 || this.f40b == 5 || this.f40b == 7 || this.f40b == 8) {
                    byte b2 = 0;
                    k kVar = this.f40b == 1 ? bi.f371m : null;
                    if (this.f40b == 8) {
                        kVar = bi.f384z;
                    }
                    if (this.f40b == 4) {
                        kVar = bi.aq;
                    }
                    if (this.f40b == 5) {
                        kVar = bi.f375q;
                    }
                    if (this.f40b == 7) {
                        kVar = bi.f382x;
                    }
                    byte b3 = this.f40b == 4 ? (byte) (be.aa / 2) : (byte) be.aa;
                    boolean z = false;
                    if (kVar != null) {
                        for (int i3 = 0; i3 < b3 && ((!be.f288l || e()) && !this.f50b); i3++) {
                            byte bNextInt = (byte) (5 + be.f312a.nextInt(kVar.g - 5));
                            if (b2 < 3 && be.f312a.nextInt(2) == 0) {
                                bNextInt = (byte) be.f312a.nextInt(5);
                                b2 = (byte) (b2 + 1);
                            }
                            if (bNextInt <= 1 && (this.f40b == 5 || this.f40b == 7)) {
                                if (z) {
                                    bNextInt = (byte) (be.f312a.nextInt(5) + 2);
                                } else {
                                    z = true;
                                }
                            }
                            double d = 0.017444444444444446d * ((double) ((360 / b3) * i3));
                            be.f312a.setSeed(((long) d) + ((long) i3) + bi._n());
                            c cVar = new c(kVar, bNextInt, (byte) -1, (byte) -1, (this.f / 10) + ((int) (Math.cos(d) * ((double) (5 + be.f312a.nextInt(30))))), (this.g / 10) + ((int) (Math.sin(d) * ((double) (5 + be.f312a.nextInt(30))))), bNextInt < 5 ? 700 : 400, (byte) 80, (byte) 10, true, true, false);
                            if (be.f312a.nextInt(5) != 0) {
                                cVar.f599b = 250 + be.f312a.nextInt(be.ac);
                            } else {
                                cVar.f599b = be.ad;
                            }
                            bi.f341a.a(cVar, i3 % 3 == 0);
                        }
                    }
                }
                if (this.d == 1) {
                    a(this.j, this.k, this.f46d, true, this.f45c, true);
                } else {
                    boolean[] zArr = new boolean[4];
                    int[][] iArr = new int[this.d << 1][this.d << 1];
                    iArr[this.d][this.d] = this.f46d;
                    for (int i4 = 1; i4 < this.d; i4++) {
                        for (int i5 = 0; i5 < 4; i5++) {
                            if (!zArr[i5]) {
                                int i6 = this.j;
                                int i7 = this.k;
                                if (i5 == 0) {
                                    i7 += i4;
                                }
                                if (i5 == 1) {
                                    i6 -= i4;
                                }
                                if (i5 == 2) {
                                    i7 -= i4;
                                }
                                if (i5 == 3) {
                                    i6 += i4;
                                }
                                if (!a((byte) i6, (byte) i7) || bi.f462a == null) {
                                    zArr[i5] = true;
                                } else if (bi.f462a[i6][i7].f606a != null) {
                                    if (i4 == 1) {
                                        iArr[(this.d + i6) - this.j][(this.d + i7) - this.k] = this.f46d;
                                    } else {
                                        iArr[(this.d + i6) - this.j][(this.d + i7) - this.k] = ((this.d + 1) - i4) * ((this.f46d - ((this.f46d * 25) / 100)) / this.d);
                                    }
                                    zArr[i5] = true;
                                } else if (i4 == 1) {
                                    iArr[(this.d + i6) - this.j][(this.d + i7) - this.k] = this.f46d;
                                } else {
                                    iArr[(this.d + i6) - this.j][(this.d + i7) - this.k] = ((this.d + 1) - i4) * ((this.f46d - ((this.f46d * 25) / 100)) / this.d);
                                }
                            }
                        }
                    }
                    boolean z2 = this.d > 5;
                    for (int i8 = -1; i8 <= 1; i8 += 2) {
                        for (int i9 = -1; i9 <= 1; i9 += 2) {
                            int i10 = this.j + i8;
                            int i11 = this.k + i9;
                            if (a((byte) i10, (byte) i11) && bi.f462a != null) {
                                if (bi.f462a[i10][i11].f606a == null) {
                                    iArr[(this.d + i10) - this.j][(this.d + i11) - this.k] = (this.d - 1) * ((this.f46d - ((this.f46d * 25) / 100)) / this.d);
                                    if (z2) {
                                        int i12 = this.j + (i8 << 1);
                                        int i13 = this.k + i9;
                                        if (a((byte) i12, (byte) i13) && bi.f462a != null && bi.f462a[i12][i13].f606a == null) {
                                            iArr[(this.d + i12) - this.j][(this.d + i13) - this.k] = (this.d - 2) * ((this.f46d - ((this.f46d * 25) / 100)) / this.d);
                                        }
                                        int i14 = this.j + i8;
                                        int i15 = this.k + (i9 << 1);
                                        if (a((byte) i14, (byte) i15) && bi.f462a != null && bi.f462a[i14][i15].f606a == null) {
                                            iArr[(this.d + i14) - this.j][(this.d + i15) - this.k] = (this.d - 2) * ((this.f46d - ((this.f46d * 25) / 100)) / this.d);
                                        }
                                    }
                                } else if (i8 == 1) {
                                    iArr[(this.d + i10) - this.j][(this.d + i11) - this.k] = this.f46d;
                                } else {
                                    iArr[(this.d + i10) - this.j][(this.d + i11) - this.k] = ((this.d + 1) - i8) * ((this.f46d - ((this.f46d * 25) / 100)) / this.d);
                                }
                            }
                        }
                    }
                    int i16 = 0;
                    while (i16 < (this.d << 1)) {
                        int i17 = 0;
                        while (i17 < (this.d << 1)) {
                            if (iArr[i16][i17] > 0) {
                                int i18 = (this.j + i16) - this.d;
                                int i19 = (this.k + i17) - this.d;
                                if (a((byte) i18, (byte) i19)) {
                                    a((byte) i18, (byte) i19, iArr[i16][i17], false, this.f45c, i16 == this.d && i17 == this.d);
                                    if (bi.f462a[i18][i19].f606a != null) {
                                        if (bi.f462a[i18][i19].f606a.f73c == 0 || bi.f462a[i18][i19].f606a.f73c == aq.f76e) {
                                            int iAbs = i18 - this.j;
                                            int iAbs2 = i19 - this.k;
                                            int i20 = 200 / this.d;
                                            if (iAbs != 0) {
                                                iAbs = (this.d - Math.abs(iAbs)) * i20 * (Math.abs(iAbs) / iAbs);
                                            }
                                            if (iAbs2 != 0) {
                                                iAbs2 = (this.d - Math.abs(iAbs2)) * i20 * (Math.abs(iAbs2) / iAbs2);
                                            }
                                            bi.f462a[i18][i19].f606a.a(iAbs, iAbs2);
                                            if ((bi.f344b || bi.m91c()) && bi.f462a[i18][i19].f606a.f73c != 0) {
                                                bi.f462a[i18][i19].f606a.a(iArr[i16][i17]);
                                            }
                                        } else if (bi.f344b || bi.m91c()) {
                                            bi.f462a[i18][i19].f606a.a(iArr[i16][i17]);
                                        }
                                    }
                                    if (bi.f462a[i18][i19].f607a != null) {
                                        for (int i21 = 0; i21 < bi.f462a[i18][i19].f607a.length; i21++) {
                                            if (bi.f462a[i18][i19].f607a[i21] != null && bi.f462a[i18][i19].f607a[i21].mo27b()) {
                                                c cVar2 = bi.f462a[i18][i19].f607a[i21];
                                                if (cVar2.f595c) {
                                                    int i22 = cVar2.f - this.f;
                                                    int i23 = cVar2.g - this.g;
                                                    int iA3 = ax.a(cVar2.f, cVar2.g, this.f, this.g);
                                                    int i24 = iA3;
                                                    if (iA3 == 0) {
                                                        i24 = 10;
                                                    }
                                                    int iA4 = (this.d - ax.a((int) this.j, (int) this.k, i18, i19)) * (100 / this.d);
                                                    cVar2.a((((iA4 * ((i22 * 100) / i24)) / 100) * 1000) / cVar2.f593a, (((iA4 * ((i23 * 100) / i24)) / 100) * 1000) / cVar2.f593a, 0);
                                                }
                                            }
                                        }
                                    }
                                    if (bi.f414h != null && bi.f414h.size() > 0) {
                                        for (int i25 = 0; i25 < bi.f414h.size(); i25++) {
                                            ba baVar = (ba) bi.f414h.elementAt(i25);
                                            if (baVar.f240a == 7 && a(baVar.f233a / 10, baVar.f234b / 10, this.f / 10, this.g / 10) < this.d * 30) {
                                                baVar.d = 40;
                                                baVar.a();
                                            }
                                        }
                                    }
                                    if ((this.f45c == 7 || this.f45c == 8) && bq.f547a != null && bq.f547a[i18][i19] && ax.a((int) this.j, (int) this.k, i18, i19) <= 1 && (bqVarArrB = bq.b((byte) i18, (byte) i19)) != null) {
                                        for (int i26 = 0; i26 < bqVarArrB.length; i26++) {
                                            if (bqVarArrB[i26].f522a == 13) {
                                                bqVarArrB[i26].b();
                                            }
                                        }
                                    }
                                }
                            }
                            i17++;
                        }
                        i16++;
                    }
                }
            }
            super.mo30a();
            if (this.f41a != null) {
                this.f41a.b();
            }
            if (this.f42b != null) {
                this.f42b.b();
            }
            if (this.f41a != null && !this.f41a.f611a && (this.f42b == null || !this.f42b.f611a)) {
                this.f37a = true;
                return;
            } else {
                if (this.f41a == null && this.f42b == null) {
                    this.f37a = true;
                    return;
                }
                return;
            }
        }
        if (!bi.f344b && !bi.m91c()) {
            this.f37a = true;
            return;
        }
        this.f49a--;
        if (this.f39b != null) {
            if (!this.f39b.h()) {
                this.f37a = true;
                return;
            } else {
                a(this.f39b.j, this.f39b.k);
                if (this.f39b.i()) {
                    return;
                }
            }
        }
        if (this.f49a < 0) {
            this.f37a = true;
            return;
        }
        if (az.f107a == null) {
            return;
        }
        int i27 = -(this.d - 1);
        while (true) {
            byte b4 = (byte) i27;
            if (b4 >= this.d) {
                return;
            }
            int i28 = -(this.d - 1);
            while (true) {
                byte b5 = (byte) i28;
                if (b5 < this.d) {
                    if (Math.abs((int) b4) + Math.abs((int) b5) <= this.d && ax.a((byte) (this.j + b4), (byte) (this.k + b5)) && az.f107a[this.j + b4][this.k + b5] != 0 && (azVarArrA = az.a((byte) (this.j + b4), (byte) (this.k + b5), 2, (az) null)) != null) {
                        byte b6 = 0;
                        while (true) {
                            byte b7 = b6;
                            if (b7 < azVarArrA.length) {
                                byte b8 = 0;
                                if (be.m75a()) {
                                    if (this.f38a != null) {
                                        b8 = this.f38a.b;
                                    }
                                } else if (this.f39b == azVarArrA[b7]) {
                                    if (this.f38a != null) {
                                        b8 = this.f38a.b;
                                    }
                                } else if (this.f39b != null) {
                                    b8 = this.f39b.b;
                                } else if (this.f38a != null) {
                                    b8 = this.f38a.b;
                                }
                                if (!azVarArrA[b7].f124c) {
                                    boolean z3 = true;
                                    boolean z4 = false;
                                    boolean z5 = false;
                                    if (this.f39b == azVarArrA[b7]) {
                                        z4 = true;
                                    } else {
                                        if (this.f38a != null && this.f38a.c == azVarArrA[b7].c) {
                                            z5 = true;
                                        }
                                        if (this.f38a == azVarArrA[b7]) {
                                            z3 = false;
                                        } else if (be.m75a()) {
                                            if (this.f39b != null) {
                                                if (azVarArrA[b7].c != this.f39b.c) {
                                                    z3 = false;
                                                }
                                            } else if (this.f38a != null && azVarArrA[b7].c == this.f38a.c) {
                                                z3 = false;
                                            }
                                        }
                                    }
                                    if (z3) {
                                        azVarArrA[b7].a(this.f46d, b8, this.f45c, z4, z5, true);
                                    }
                                }
                                b6 = (byte) (b7 + 1);
                            }
                        }
                    }
                    i28 = b5 + 1;
                }
            }
            i27 = b4 + 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:50:0x0121  */
    /* JADX WARN: Code duplicated, block: B:52:0x012c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0134  */
    /* JADX WARN: Code duplicated, block: B:58:0x014a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0156  */
    /* JADX WARN: Code duplicated, block: B:62:0x0166  */
    /* JADX WARN: Code duplicated, block: B:64:0x016e  */
    /* JADX WARN: Code duplicated, block: B:65:0x017e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0191  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01bd A[SYNTHETIC] */
    private void a(byte b2, byte b3, int i, boolean z, int i2, boolean z2) {
        byte bA;
        byte b4;
        byte b5;
        if (bi._a0()) {
            return;
        }
        if ((!bi.f344b && !bi.m91c()) || i == 0) {
            return;
        }
        byte b6 = 0;
        Vector vector = null;
        if (z) {
            b6 = 4;
            vector = new Vector();
        }
        byte b7 = -1;
        while (true) {
            byte b8 = b7;
            if (b8 >= b6) {
                return;
            }
            if (b8 != -1) {
                bA = b.a(b8, b2);
                b4 = b.b(b8, b3);
                if (!ax.a(bA, b4)) {
                }
                b7 = (byte) (b8 + 1);
            } else {
                bA = b2;
                b4 = b3;
            }
            az[] azVarArrA = az.a(bA, b4, 2, this.f39b != null ? this.f39b : this.f38a);
            if (azVarArrA != null) {
                for (az azVar : azVarArrA) {
                    if (azVar != null) {
                        if (z) {
                            switch (b8) {
                                case 0:
                                    if ((((ax) azVar).g / 10) % 30 <= 10) {
                                        if (vector.indexOf(azVar) == -1) {
                                            b5 = -1;
                                            if (azVar != null && this.f39b != null) {
                                                if (azVar.b == this.f39b.b) {
                                                    b5 = this.f38a.b;
                                                } else {
                                                    b5 = this.f39b.b;
                                                }
                                            }
                                            if (this.f47a != 0) {
                                                if (azVar.f159l) {
                                                    azVar.a(i, (int) b5, i2, false);
                                                } else {
                                                    azVar.a(i / 3, (int) b5, i2, false);
                                                }
                                                if (!azVar.f156k && azVar.f159l) {
                                                    azVar.m38a(this.f47a);
                                                }
                                            } else {
                                                azVar.a(i, b5, i2, z2);
                                            }
                                            if (z) {
                                                vector.addElement(azVar);
                                            }
                                        }
                                    }
                                    break;
                                case 1:
                                    if ((((ax) azVar).f / 10) % 30 >= 20) {
                                        if (vector.indexOf(azVar) == -1) {
                                            b5 = -1;
                                            if (azVar != null) {
                                                if (azVar.b == this.f39b.b) {
                                                    b5 = this.f38a.b;
                                                } else {
                                                    b5 = this.f39b.b;
                                                }
                                            }
                                            if (this.f47a != 0) {
                                                if (azVar.f159l) {
                                                    azVar.a(i / 3, (int) b5, i2, false);
                                                } else {
                                                    azVar.a(i, (int) b5, i2, false);
                                                }
                                                if (!azVar.f156k) {
                                                    azVar.m38a(this.f47a);
                                                }
                                            } else {
                                                azVar.a(i, b5, i2, z2);
                                            }
                                            if (z) {
                                                vector.addElement(azVar);
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    if ((((ax) azVar).g / 10) % 30 >= 20) {
                                        if (vector.indexOf(azVar) == -1) {
                                            b5 = -1;
                                            if (azVar != null) {
                                                if (azVar.b == this.f39b.b) {
                                                    b5 = this.f38a.b;
                                                } else {
                                                    b5 = this.f39b.b;
                                                }
                                            }
                                            if (this.f47a != 0) {
                                                if (azVar.f159l) {
                                                    azVar.a(i / 3, (int) b5, i2, false);
                                                } else {
                                                    azVar.a(i, (int) b5, i2, false);
                                                }
                                                if (!azVar.f156k) {
                                                    azVar.m38a(this.f47a);
                                                }
                                            } else {
                                                azVar.a(i, b5, i2, z2);
                                            }
                                            if (z) {
                                                vector.addElement(azVar);
                                            }
                                        }
                                    }
                                    break;
                                case 3:
                                    if ((((ax) azVar).f / 10) % 30 <= 10) {
                                        if (vector.indexOf(azVar) == -1) {
                                            b5 = -1;
                                            if (azVar != null) {
                                                if (azVar.b == this.f39b.b) {
                                                    b5 = this.f38a.b;
                                                } else {
                                                    b5 = this.f39b.b;
                                                }
                                            }
                                            if (this.f47a != 0) {
                                                if (azVar.f159l) {
                                                    azVar.a(i / 3, (int) b5, i2, false);
                                                } else {
                                                    azVar.a(i, (int) b5, i2, false);
                                                }
                                                if (!azVar.f156k) {
                                                    azVar.m38a(this.f47a);
                                                }
                                            } else {
                                                azVar.a(i, b5, i2, z2);
                                            }
                                            if (z) {
                                                vector.addElement(azVar);
                                            }
                                        }
                                    }
                                    break;
                                default:
                                    if (vector.indexOf(azVar) == -1) {
                                        b5 = -1;
                                        if (azVar != null) {
                                            if (azVar.b == this.f39b.b) {
                                                b5 = this.f38a.b;
                                            } else {
                                                b5 = this.f39b.b;
                                            }
                                        }
                                        if (this.f47a != 0) {
                                            if (azVar.f159l) {
                                                azVar.a(i / 3, (int) b5, i2, false);
                                            } else {
                                                azVar.a(i, (int) b5, i2, false);
                                            }
                                            if (!azVar.f156k) {
                                                azVar.m38a(this.f47a);
                                            }
                                        } else {
                                            azVar.a(i, b5, i2, z2);
                                        }
                                        if (z) {
                                            vector.addElement(azVar);
                                        }
                                    }
                                    break;
                            }
                        } else {
                            b5 = -1;
                            if (azVar != null) {
                                if (azVar.b == this.f39b.b) {
                                    b5 = this.f38a.b;
                                } else {
                                    b5 = this.f39b.b;
                                }
                            }
                            if (this.f47a != 0) {
                                if (azVar.f159l) {
                                    azVar.a(i / 3, (int) b5, i2, false);
                                } else {
                                    azVar.a(i, (int) b5, i2, false);
                                }
                                if (!azVar.f156k) {
                                    azVar.m38a(this.f47a);
                                }
                            } else {
                                azVar.a(i, b5, i2, z2);
                            }
                            if (z) {
                                vector.addElement(azVar);
                            }
                        }
                    }
                }
            }
            b7 = (byte) (b8 + 1);
        }
    }

    public final void a(int i, az azVar) {
        if (!bi.f344b && !bi.m91c()) {
            this.f37a = true;
            return;
        }
        this.f48c = true;
        this.f49a = i;
        this.f39b = azVar;
    }

    @Override // defpackage.ax
    public final void a(Graphics graphics) {
        if (this.f42b != null && this.f42b.f611a) {
            this.f42b.a(graphics, (this.f / 10) - bi.f449j, ((this.g / 10) + this.f44b) - bi.f450k);
        }
        if (this.f41a == null || !this.f41a.f611a) {
            return;
        }
        this.f41a.a(graphics, (this.f / 10) - bi.f449j, ((this.g / 10) - this.f43a) - bi.f450k);
    }
}
