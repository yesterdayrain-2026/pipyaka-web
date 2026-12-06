package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ay.class */
public final class ay {
    private byte a;
    private byte b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private long f92b;
    private byte c;
    private byte d;
    private byte e;
    private byte f;
    private byte g;
    private byte h;
    private byte i;
    private byte j;
    private byte k;
    private byte l;
    private byte m;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private boolean f93f;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private az f94b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f95a;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private boolean f96g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private boolean f97h;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f98b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public boolean f99c;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private boolean f100i;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public boolean f101d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f102a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public az f103a;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private boolean f104j;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static boolean f105e = false;

    public ay(byte b, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8, byte b9, byte b10, byte b11, byte b12, byte b13) {
        this.f104j = true;
        this.a = b;
        this.b = b2;
        this.c = b3;
        this.d = b4;
        if (!bi.m91c() && this.d == 0) {
            this.d = (byte) 3;
        }
        if (this.d == 1) {
            this.f93f = false;
        }
        this.e = b5;
        this.f = b6;
        this.g = b7;
        this.h = b8;
        if (!ax.a(this.g, this.h) && (this.c == 1 || this.c == 2 || this.c == 5 || this.c == 6)) {
            this.f95a = true;
        }
        this.i = b9;
        this.j = b10;
        if (ax.a(this.i, this.j)) {
            this.f96g = true;
        }
        this.k = b11;
        int[] iArrM78a = be.m78a((int) this.k);
        if (iArrM78a != null) {
            this.f93f = false;
            this.f97h = false;
            this.f98b = false;
            this.f99c = false;
            for (int i : iArrM78a) {
                switch (i) {
                    case 0:
                        this.f93f = true;
                        break;
                    case 1:
                        this.f97h = true;
                        break;
                    case 2:
                        this.f98b = true;
                        break;
                    case 3:
                        this.f99c = true;
                        break;
                }
            }
        }
        if (this.c == 10) {
            this.f104j = false;
            f105e = true;
        }
        this.l = b12;
        if (this.l == 0) {
            this.f100i = true;
        }
        this.m = b13;
        this.f102a = this.m * 25;
        this.f101d = false;
        this.f94b = null;
        bi.f416j.addElement(this);
    }

    public final void a() {
        if (!this.f93f || bi.f407a == null) {
            return;
        }
        if (this.c == 10) {
            a((az) null);
        }
        if (this.f94b != null) {
            if (this.f99c) {
                if (!b(this.f94b)) {
                    this.f94b = null;
                }
            } else if (!a(this.f94b.j, this.f94b.k)) {
                this.f94b = null;
            }
        }
        if (this.f94b == null) {
            int i = 0;
            while (true) {
                if (i < bi.f407a.size()) {
                    az azVar = (az) bi.f407a.elementAt(i);
                    if (azVar != null && m32a(azVar)) {
                        if (this.f99c) {
                            if (b(azVar)) {
                                this.f94b = azVar;
                                if (!this.f99c && !this.f98b) {
                                    a(this.f94b);
                                }
                            }
                        } else if (a(azVar.j, azVar.k)) {
                            this.f94b = azVar;
                            if (!this.f99c) {
                                a(this.f94b);
                            }
                        }
                    }
                    i++;
                }
            }
        }
        if (!a(bi.f341a.f331a, bi.f341a.f332b) || this.f94b == null) {
            return;
        }
        bi.f341a.f334a = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0069  */
    /* JADX WARN: Code duplicated, block: B:16:0x0077  */
    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:232:0x00ca A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final void a(az azVar) {
        o[] oVarArr;
        ay[] ayVarArr;
        int i;
        ay ayVar;
        if (this.f102a > 0) {
            this.f103a = azVar;
            this.f101d = true;
            return;
        }
        boolean z = false;
        boolean z2 = false;
        switch (this.c) {
            case 1:
                if (bi.f416j != null) {
                    for (i = 0; i < bi.f416j.size(); i++) {
                        ayVar = (ay) bi.f416j.elementAt(i);
                        if (ayVar == null && ayVar.a == this.g && ayVar.b == this.h) {
                            if (z) {
                                if (z2 && ayVar.f102a != 0) {
                                    ayVar.f102a = 0L;
                                }
                                ayVar.a(azVar);
                            } else {
                                ayVar.f93f = true;
                            }
                        }
                    }
                }
                break;
            case 2:
                z = true;
                if (bi.f416j != null) {
                    while (i < bi.f416j.size()) {
                        ayVar = (ay) bi.f416j.elementAt(i);
                        if (ayVar == null) {
                        }
                    }
                }
                break;
            case 3:
                bi.a(true);
                break;
            case 4:
                bi.a(false);
                break;
            case 5:
                bi.f341a.f330c = 0;
                bi.f341a.f331a = this.g;
                bi.f341a.f332b = this.h;
                bi.f341a.f333d = 0;
                byte b = this.g;
                byte b2 = this.h;
                ay[] ayVarArr2 = null;
                if (bi.f416j != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < 2) {
                            int i3 = 0;
                            for (int i4 = 0; i4 < bi.f416j.size(); i4++) {
                                ay ayVar2 = (ay) bi.f416j.elementAt(i4);
                                if (ayVar2 != null && !ayVar2.f95a && ayVar2.a(b, b2)) {
                                    if (i2 == 1) {
                                        ayVarArr2[i3] = ayVar2;
                                    }
                                    i3++;
                                }
                            }
                            if (i2 != 0) {
                                ayVarArr = ayVarArr2;
                            } else if (i3 > 0) {
                                ayVarArr2 = new ay[i3];
                                i2++;
                            } else {
                                ayVarArr = null;
                            }
                        } else {
                            ayVarArr = null;
                        }
                    }
                } else {
                    ayVarArr = null;
                }
                ay[] ayVarArr3 = ayVarArr;
                if (ayVarArr != null) {
                    for (int i5 = 0; i5 < ayVarArr3.length; i5++) {
                        if (ayVarArr3[i5] != null) {
                            if (ayVarArr3[i5].f98b || ayVarArr3[i5].f99c) {
                                if (ayVarArr3[i5].f93f || (!ayVarArr3[i5].f93f && this.f96g && ayVarArr3[i5].a == this.i && ayVarArr3[i5].b == this.j)) {
                                    if (ayVarArr3[i5].f98b) {
                                        bi.f341a.f330c = 1;
                                        break;
                                    } else if (ayVarArr3[i5].f99c) {
                                        bi.f341a.f330c = 2;
                                        break;
                                    }
                                }
                            } else if (this.f96g && ayVarArr3[i5].a == this.i && ayVarArr3[i5].b == this.j && ayVarArr3[i5].m > 0) {
                                bi.f341a.f330c = 3;
                                break;
                            }
                        }
                    }
                }
                break;
            case 6:
                bi.f341a.f330c = -1;
                break;
            case 7:
                if (azVar != null) {
                    int i6 = azVar.f179p / 2;
                    int i7 = i6;
                    if (i6 == 0) {
                        i7 = 1;
                    }
                    azVar.a(i7, -1, -1, true, false);
                }
                break;
            case 8:
                z2 = true;
                z = true;
                if (bi.f416j != null) {
                    while (i < bi.f416j.size()) {
                        ayVar = (ay) bi.f416j.elementAt(i);
                        if (ayVar == null) {
                        }
                    }
                }
                break;
            case 9:
                byte b3 = this.g;
                byte b4 = this.h;
                o[] oVarArr2 = null;
                if (bi.f416j != null) {
                    int i8 = 0;
                    while (true) {
                        if (i8 < 2) {
                            int i9 = 0;
                            for (int i10 = 0; i10 < bi.f417k.size(); i10++) {
                                o oVar = (o) bi.f417k.elementAt(i10);
                                if (oVar != null && oVar.f696a == b3 && oVar.b == b4) {
                                    if (i8 == 1) {
                                        oVarArr2[i9] = oVar;
                                    }
                                    i9++;
                                }
                            }
                            if (i8 != 0) {
                                oVarArr = oVarArr2;
                            } else if (i9 > 0) {
                                oVarArr2 = new o[i9];
                                i8++;
                            } else {
                                oVarArr = null;
                            }
                        } else {
                            oVarArr = null;
                        }
                    }
                } else {
                    oVarArr = null;
                }
                o[] oVarArr3 = oVarArr;
                if (oVarArr != null) {
                    for (int i11 = 0; i11 < oVarArr3.length; i11++) {
                        if (oVarArr3[i11] != null) {
                            oVarArr3[i11].a = true;
                        }
                    }
                }
                break;
            case 10:
                int i12 = 0;
                for (int i13 = 0; i13 < bi.f417k.size(); i13++) {
                    i12 += ((o) bi.f417k.elementAt(i13)).d;
                }
                if (i12 - az.f122c != 0) {
                    this.f92b = bi.f355a;
                } else if (bi.f355a - this.f92b >= 50) {
                    f105e = false;
                    this.f104j = true;
                    if (bi.f416j != null) {
                        for (int i14 = 0; i14 < bi.f416j.size(); i14++) {
                            ay ayVar3 = (ay) bi.f416j.elementAt(i14);
                            if (ayVar3 != null && ayVar3.a == this.g && ayVar3.b == this.h) {
                                ayVar3.f93f = true;
                            }
                        }
                    }
                }
                break;
            case 11:
                byte b5 = this.g;
                byte b6 = this.h;
                bp[] bpVarArr = null;
                for (int i15 = 0; i15 < 2; i15++) {
                    int i16 = 0;
                    for (int i17 = 0; i17 < bi.f418l.size(); i17++) {
                        bp bpVar = (bp) bi.f418l.elementAt(i17);
                        if (bpVar != null && !bpVar.f498a && bpVar.j == b5 && bpVar.k == b6) {
                            if (i15 == 1) {
                                bpVarArr[i16] = bpVar;
                            }
                            i16++;
                        }
                    }
                    if (i15 == 0) {
                        bpVarArr = new bp[i16];
                    }
                }
                bp[] bpVarArr2 = bpVarArr;
                if (bpVarArr2 != null) {
                    for (int i18 = 0; i18 < bpVarArr2.length; i18++) {
                        if (bpVarArr2[i18] != null) {
                            bpVarArr2[i18].f499b = false;
                        }
                    }
                }
                break;
        }
        if (this.f104j) {
            if (this.f96g && bi.f416j != null) {
                for (int i19 = 0; i19 < bi.f416j.size(); i19++) {
                    ay ayVar4 = (ay) bi.f416j.elementAt(i19);
                    if (ayVar4 != null && ayVar4.a == this.i && ayVar4.b == this.j) {
                        if (this.f97h) {
                            ayVar4.a(azVar);
                        } else {
                            ayVar4.f93f = true;
                        }
                    }
                }
            }
            if (!this.f100i) {
                this.l = (byte) (this.l - 1);
                if (this.l == 0) {
                    this.f95a = true;
                }
            }
            if (this.f95a) {
                return;
            }
            this.f101d = false;
            this.f102a = this.m * 25;
        }
    }

    private boolean b(az azVar) {
        if (azVar.g == 0) {
            return a(azVar.j, azVar.k + 1);
        }
        if (azVar.g == 2) {
            return a(azVar.j, azVar.k - 1);
        }
        if (azVar.g == 1) {
            return a(azVar.j - 1, azVar.k);
        }
        return azVar.g == 3 && a(azVar.j + 1, azVar.k);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final boolean m32a(az azVar) {
        if (azVar == null || azVar.f131e != 0) {
            return false;
        }
        switch (this.d) {
            case 0:
                return azVar == bi.f406a;
            case 1:
            default:
                return false;
            case 2:
                return azVar != null;
            case 3:
                return azVar.c >= 0;
            case 4:
                return azVar.c < 0;
            case 5:
                return azVar.c == 0;
            case 6:
                return azVar.c == 1;
        }
    }

    public final boolean a(int i, int i2) {
        return i >= this.a && i2 >= this.b && i < this.a + this.e && i2 < this.b + this.f;
    }
}
