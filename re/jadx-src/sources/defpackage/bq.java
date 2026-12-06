package defpackage;

import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bq.class */
public final class bq {
    public static int[] a;
    public static int[] b;
    public static int[] c;
    public static int[] d;
    public static int[] f;
    public static int[] g;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private byte f500d;
    private int[] h;
    private int[] i;
    private int[] j;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f522a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f523a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public byte f524b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public byte f525c;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private byte f526m;
    private byte n;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private boolean f527g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private c f528a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private i f529a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public az f530a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private az f531c;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public az f532b;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private boolean f533h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private boolean f534i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private boolean f535j;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private int f536n;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f537b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public boolean f538c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public boolean f539d;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private byte[] f540d;
    private byte o;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private boolean f541k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private boolean f542l;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    private int f543o;
    private int p;
    private int q;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    private byte f544p;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    private byte f545q;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private boolean f546m;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean[][] f547a;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public boolean f548e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public boolean f549f;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private boolean f550n;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bp f552a;
    public static final int[] e = {1, 4, 3, 6, 5, 8, 7, 2, 9, 12, 0, 13, 11, 10};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static int f501a = 150;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static byte f502e = 50;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private static byte f503f = 5;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static int f504b = 200;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static int f505c = 75;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private static byte f506g = 5;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private static byte f507h = 3;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static int f508d = 150;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static int f509e = 37;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static byte[] f510a = {10, 13};

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static byte[] f511b = {12, 11, 10, 9, 8, 7, 6, 5, 4, 6, 6, 6, 5, 4};

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private static int f512f = 100;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private static int f513g = 300;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private static byte f514i = 1;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static byte[] f515c = {8, 8, 9, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 0, 0, 1, 1, 2, 7};

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private static int f516h = 50;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private static int f517i = 50;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private static byte f518j = 5;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private static int f519j = 250;
    private static int k = 1000;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private static byte f520k = 0;
    private static byte l = 100;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private static int f521l = 100;
    private static int m = 20;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static byte[] f551e = {0, 9, 10};

    private bq(byte b2, byte b3, byte b4, az azVar, byte[] bArr) {
        this.f522a = b2;
        this.f524b = b3;
        this.f526m = b3;
        this.f525c = b4;
        this.n = b4;
        int i = (b3 * 30) + 15;
        int i2 = (b4 * 30) + 15;
        if (f547a == null) {
            f547a = new boolean[bi.f460c][bi.f461d];
        }
        this.f530a = azVar;
        this.f531c = azVar;
        this.f540d = bArr;
        this.p = -1;
        this.f536n = -1;
        this.q = az.a(this.f530a, this.f522a);
        switch (this.f522a) {
            case -6:
                this.f528a = new c(bi.bb, (byte) 0, (byte) -1, (byte) -1, i, i2, 1, (byte) 1, (byte) 1, false, false, false);
                this.f528a.h = true;
                this.f534i = false;
                this.f535j = false;
                this.f528a.f604g = c.b;
                this.f545q = (byte) 6;
                this.q = 45;
                this.f544p = (byte) 3;
                this.f527g = true;
                this.p = -1;
                this.f536n = -1;
                if (this.f530a != null) {
                    a(this.f530a.a(), this.f530a);
                }
                break;
            case -5:
                this.f528a = new c(bi.ba, (byte) 0, (byte) -1, (byte) -1, i, i2, 500, (byte) 0, (byte) 100, false, true, false);
                this.f528a.f604g = c.c;
                this.f528a.h = true;
                this.f543o = 100;
                this.p = -1;
                this.f536n = -1;
                this.q = 30;
                this.f544p = (byte) 2;
                this.f545q = (byte) 4;
                this.h = new int[30];
                this.i = new int[30];
                this.j = new int[30];
                if (this.f530a != null) {
                    a(this.f530a.a(), this.f530a);
                }
                this.f550n = true;
                break;
            case -4:
                this.f528a = new c(bi.aS, (byte) 0, (byte) -1, (byte) -1, i, i2, 20, (byte) 0, (byte) 5, false, true, true);
                this.f543o = 150;
                this.q = 5;
                this.f544p = (byte) 0;
                if (this.f530a != null) {
                    a(this.f530a.a(), this.f530a);
                }
                this.f550n = true;
                this.f542l = true;
                break;
            case -3:
                this.f549f = true;
                this.f534i = true;
                break;
            case -1:
                this.f549f = true;
                this.f534i = true;
                this.f544p = (byte) -1;
                break;
            case 0:
                this.f528a = new c(bi.f368j, (byte) 2, (byte) -1, (byte) -1, i, i2, f501a, f502e, f503f, false, true, false);
                this.f528a.f604g = c.c;
                this.f543o = f504b;
                int i3 = f505c;
                this.p = i3;
                this.f536n = i3;
                this.f544p = f506g;
                this.f545q = (byte) 1;
                this.f548e = true;
                break;
            case 1:
                this.f528a = new c(bi.f377s, (byte) 2, (byte) -1, (byte) -1, i, i2, f501a, f502e, f503f, false, true, false);
                this.f528a.f604g = c.c;
                this.f543o = f504b;
                int i4 = f505c;
                this.p = i4;
                this.f536n = i4;
                this.f544p = f506g;
                this.f545q = (byte) 8;
                this.f548e = true;
                break;
            case 2:
                this.f528a = new c(bi.V, (byte) 0, (byte) -1, (byte) -1, i, i2, f513g, (byte) 0, f514i, false, true, false);
                this.f528a.f604g = c.c;
                this.f528a.f592a.f615b = (byte) be.f312a.nextInt(this.f528a.f592a.a.g);
                this.f543o = f512f;
                this.f544p = (byte) 1;
                this.f545q = (byte) 2;
                if (this.f530a != null) {
                    a(this.f530a.a(), this.f530a);
                }
                this.f550n = true;
                break;
            case 3:
                this.f528a = new c(bi.f373o, (byte) 2, (byte) -1, (byte) -1, i, i2, f501a, (byte) 0, f514i, false, true, false);
                this.f528a.f604g = c.c;
                this.f543o = f508d;
                this.p = -1;
                this.f536n = -1;
                this.f544p = (byte) 2;
                this.f545q = (byte) 1;
                if (this.f530a != null) {
                    a(this.f530a.a(), this.f530a);
                }
                this.f550n = true;
                break;
            case 4:
                this.f528a = new c(bi.f378t, (byte) 2, (byte) -1, (byte) -1, i, i2, f501a, (byte) 0, f514i, false, true, false);
                this.f528a.f604g = c.c;
                this.f543o = f508d;
                this.p = -1;
                this.f536n = -1;
                this.f544p = (byte) 2;
                this.f545q = (byte) 8;
                if (this.f530a != null) {
                    a(this.f530a.a(), this.f530a);
                }
                this.f550n = true;
                break;
            case 5:
                this.f528a = new c(bi.f369k, (byte) 2, (byte) -1, (byte) -1, i, i2, f501a, (byte) 100, (byte) 0, false, true, false);
                this.f528a.f604g = c.c;
                this.f528a.g = true;
                this.f543o = f516h;
                this.f544p = f506g;
                this.f545q = (byte) 1;
                if (this.f530a != null) {
                    a(this.f530a.a(), this.f530a);
                }
                this.f550n = true;
                break;
            case 6:
                this.f528a = new c(bi.f379u, (byte) 2, (byte) -1, (byte) -1, i, i2, f501a, (byte) 100, (byte) 0, false, true, false);
                this.f528a.f604g = c.c;
                this.f528a.g = true;
                this.f543o = f516h;
                this.f544p = f506g;
                this.f545q = (byte) 8;
                if (this.f530a != null) {
                    a(this.f530a.a(), this.f530a);
                }
                this.f550n = true;
                break;
            case 7:
                this.f528a = new c(bi.f374p, (byte) 0, (byte) -1, (byte) -1, i, i2, f501a, (byte) 0, l, false, false, false);
                this.f528a.f604g = c.c;
                if (this.f540d != null) {
                    this.f543o = this.f540d[0] * 6;
                } else {
                    this.f543o = 60;
                }
                this.p = -1;
                this.f536n = -1;
                this.f544p = f506g;
                this.f545q = (byte) 5;
                if (this.f530a != null) {
                    a(this.f530a.a(), this.f530a);
                }
                this.f528a.h = true;
                this.f550n = true;
                this.f527g = true;
                break;
            case 8:
                this.f528a = new c(bi.f380v, (byte) 0, (byte) -1, (byte) -1, i, i2, f501a, (byte) 0, l, false, false, false);
                this.f528a.f604g = c.c;
                if (this.f540d != null) {
                    this.f543o = this.f540d[0] * 6;
                } else {
                    this.f543o = 60;
                }
                this.p = -1;
                this.f536n = -1;
                this.f544p = f506g;
                this.f545q = (byte) 7;
                if (this.f530a != null) {
                    a(this.f530a.a(), this.f530a);
                }
                this.f528a.h = true;
                this.f550n = true;
                this.f527g = true;
                break;
            case 9:
                this.f528a = new c(bi.ah, (byte) 0, (byte) -1, (byte) -1, i, i2, f517i, (byte) 0, f518j, false, true, false);
                this.f528a.f604g = c.b;
                this.f528a.f592a.f615b = (byte) be.f312a.nextInt(this.f528a.f592a.a.g);
                this.f543o = 100;
                int i5 = f519j;
                this.p = i5;
                this.f536n = i5;
                this.f544p = (byte) 2;
                this.f545q = (byte) 3;
                if (this.f530a != null) {
                    a(this.f530a.a(), this.f530a);
                    this.f531c = null;
                }
                this.f550n = true;
                break;
            case 10:
                this.f529a = new i(bi.af);
                this.f529a.f615b = (byte) be.f312a.nextInt(this.f529a.a.g);
                this.q = 6;
                this.f544p = (byte) 0;
                if (azVar == null) {
                    this.f534i = true;
                }
                this.f535j = true;
                this.f549f = true;
                break;
            case 11:
                this.f529a = new i(bi.U);
                this.f545q = (byte) 0;
                int iM45a = az.m45a(this.f530a);
                this.p = iM45a;
                this.f536n = iM45a;
                this.f544p = (byte) 0;
                if (azVar == null) {
                    this.f534i = true;
                }
                this.f537b = false;
                this.f535j = true;
                this.f549f = true;
                break;
            case 12:
                this.f528a = new c(bi.ap, (byte) be.f312a.nextInt(bi.ap.g), (byte) -1, (byte) -1, i, i2, k, (byte) 0, l, false, true, false);
                this.f528a.f604g = c.c;
                this.f528a.h = true;
                this.f543o = f521l;
                int i6 = f505c;
                this.p = i6;
                this.f536n = i6;
                this.f544p = f506g;
                this.f545q = (byte) 4;
                this.f548e = true;
                break;
            case 13:
                this.f529a = new i(bi.ay);
                this.f545q = (byte) 6;
                this.f544p = (byte) 2;
                if (azVar == null) {
                    this.f534i = true;
                }
                this.f537b = false;
                this.f535j = true;
                this.f549f = true;
                break;
        }
        if (this.f528a != null && this.f550n && this.f522a == -5) {
            this.f546m = this.f528a.f596d;
            this.f528a.f596d = false;
        }
        if (this.f549f) {
            b(b3, b4, false);
        }
        if (bi.f411e != null) {
            bi.f411e.addElement(this);
        }
    }

    public static bq a(byte b2, byte b3, byte b4, az azVar, byte[] bArr, boolean z) {
        bq bqVar = new bq(b2, b3, b4, azVar, bArr);
        bqVar.f539d = z;
        return bqVar;
    }

    private static void b(byte b2, byte b3, boolean z) {
        if (f547a != null && ax.a(b2, b3) && f547a[b2][b3] == z) {
            f547a[b2][b3] = !z;
        }
    }

    public static boolean a(byte b2) {
        return b2 == 0 || b2 == 12 || b2 == 1;
    }

    public static boolean b(byte b2) {
        return b2 == 10 || b2 == 11 || b2 == -1 || b2 == -3 || b2 == 13;
    }

    public static boolean c(byte b2) {
        return b2 == 2 || b2 == 9 || b2 == 5 || b2 == 3 || b2 == 7 || b2 == 4 || b2 == 6 || b2 == 8 || b2 == -4 || b2 == -5;
    }

    public static boolean d(byte b2) {
        return b2 == 7 || b2 == 8;
    }

    public static boolean e(byte b2) {
        return b2 == 0 || b2 == 5 || b2 == 12 || b2 == 7 || b2 == 1 || b2 == 6 || b2 == 8;
    }

    public final boolean a() {
        if (this.f527g) {
            return this.f522a == 7 || this.f522a == 8;
        }
        return false;
    }

    public static bq[] a(byte b2, byte b3) {
        int i = 0;
        for (int i2 = 0; i2 < bi.f411e.size(); i2++) {
            bq bqVar = (bq) bi.f411e.elementAt(i2);
            if (bqVar != null && bqVar.f524b == b2 && bqVar.f525c == b3) {
                i++;
            }
        }
        bq[] bqVarArr = new bq[i];
        int i3 = 0;
        for (int i4 = 0; i4 < bi.f411e.size(); i4++) {
            bq bqVar2 = (bq) bi.f411e.elementAt(i4);
            if (bqVar2 != null && bqVar2.f524b == b2 && bqVar2.f525c == b3) {
                int i5 = i3;
                i3++;
                bqVarArr[i5] = bqVar2;
            }
        }
        return bqVarArr;
    }

    public static bq[] b(byte b2, byte b3) {
        bq[] bqVarArrA = a(b2, b3);
        if (bqVarArrA == null) {
            return null;
        }
        bq[] bqVarArr = null;
        byte b4 = 0;
        while (true) {
            byte b5 = b4;
            if (b5 >= 2) {
                return bqVarArr;
            }
            int i = 0;
            byte b6 = 0;
            while (true) {
                byte b7 = b6;
                if (b7 >= bqVarArrA.length) {
                    break;
                }
                if (bqVarArrA[b7].f549f && bqVarArrA[b7].f535j) {
                    if (b5 == 0) {
                        i++;
                    } else {
                        int i2 = i;
                        i++;
                        bqVarArr[i2] = bqVarArrA[b7];
                    }
                }
                b6 = (byte) (b7 + 1);
            }
            if (b5 == 0) {
                if (i == 0) {
                    return null;
                }
                bqVarArr = new bq[i];
            }
            b4 = (byte) (b5 + 1);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m112a(byte b2, byte b3) {
        bq[] bqVarArrA = a(b2, b3);
        if (bqVarArrA == null) {
            return false;
        }
        byte b4 = 0;
        while (true) {
            byte b5 = b4;
            if (b5 >= bqVarArrA.length) {
                return false;
            }
            if (bqVarArrA[b5].f548e && !bqVarArrA[b5].f537b) {
                return true;
            }
            b4 = (byte) (b5 + 1);
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m113b(byte b2, byte b3) {
        bq[] bqVarArrA = a(b2, b3);
        if (bqVarArrA == null) {
            return false;
        }
        byte b4 = 0;
        while (true) {
            byte b5 = b4;
            if (b5 >= bqVarArrA.length) {
                return false;
            }
            if (bqVarArrA[b5].f549f) {
                return true;
            }
            b4 = (byte) (b5 + 1);
        }
    }

    private void a(byte b2, az azVar) {
        if (this.f537b) {
            return;
        }
        if (a(this.f522a) && azVar != null && this.f530a != azVar) {
            boolean z = false;
            if (azVar.f160a != null && ((azVar.d == 3 && azVar.f160a.f201a == 1) || azVar.d == 9)) {
                this.f544p = (byte) 1;
                this.q /= 3;
                z = true;
            }
            if (z) {
                a(this.f524b, this.f525c, false, true);
                return;
            }
        }
        int iNextInt = 0;
        if (this.f522a == -4) {
            iNextInt = 20;
        }
        if (this.f522a == -5) {
            iNextInt = 30;
        }
        if (this.f522a == -6) {
            iNextInt = 60;
        }
        if (this.f522a == 0) {
            iNextInt = be.f312a.nextInt(5) * 10;
        }
        if (this.f522a == 3 || this.f522a == 4) {
            iNextInt = 30;
        }
        if (this.f522a == 2) {
            iNextInt = 30;
        }
        if (this.f522a == 5 || this.f522a == 6) {
            iNextInt = 40;
        }
        if (this.f522a == 9) {
            iNextInt = 30;
        }
        if (this.f522a == 12) {
            iNextInt = 30;
        }
        if (this.f522a == 7 || this.f522a == 8) {
            iNextInt = 60;
        }
        if (this.f522a == 1) {
            iNextInt = be.f312a.nextInt(5) * 10;
        }
        if (this.f528a.i) {
            iNextInt = 0;
        }
        int i = 0;
        int i2 = 0;
        switch (b2) {
            case 0:
                i2 = this.f543o;
                break;
            case 1:
                i = -this.f543o;
                break;
            case 2:
                i2 = -this.f543o;
                break;
            case 3:
                i = this.f543o;
                break;
        }
        if (this.f522a == -6) {
            i2 = 0;
            i = 0;
        }
        this.f528a.a(i, i2, iNextInt);
        this.f531c = azVar;
        if (this.f522a == 0 || this.f522a == 3 || this.f522a == 1 || this.f522a == 4) {
            boolean z2 = false;
            if (this.f528a.f88i > 1 || this.f528a.f87h < 0) {
                z2 = true;
            }
            this.f528a.f592a.a(null, (byte) 0, (byte) 2, (byte) -1, (byte) this.f528a.f592a.a.g, true, z2, (byte) 10);
        }
        if (this.f522a == 2 || this.f522a == 9 || this.f522a == 12) {
            this.f528a.f592a.a(true, false, (byte) 1);
        }
        this.f537b = true;
    }

    public final void a(byte b2, byte b3, boolean z) {
        a(b2, b3, z, false);
    }

    private void a(byte b2, byte b3, boolean z, boolean z2) {
        aj ajVarA;
        if (this.f549f && !z) {
            if (bi.f344b && this.f532b != null) {
                if (bi.f341a.b(this.f532b.b)) {
                    return;
                } else {
                    this.f532b.a(false, b2, b3, true, false);
                }
            }
            if (!bi.f344b && !bi.m91c()) {
                if (bi.f406a == this.f532b) {
                    this.f532b.a(false, b2, b3, true, false);
                    return;
                }
                return;
            }
        }
        if (this.f532b != null) {
            if (this.f522a == -1 || this.f522a == -2) {
                if (bi.f344b || bi.m91c()) {
                    this.f532b.a(0, 0, 0, false, false);
                    return;
                }
                return;
            }
            if (this.f522a == -3) {
                if ((bi.f344b || bi.m91c()) && !this.f532b.j) {
                    this.f532b.a(0, 0, 0, false, false);
                    return;
                }
                return;
            }
            if (this.f522a == 11) {
                if (!this.f535j || this.f532b.h) {
                    return;
                }
                if (this.f532b.d == 2) {
                    this.f536n = 0;
                }
                if (this.f532b.i) {
                    this.q = this.f532b.f179p;
                    this.f536n = 0;
                } else {
                    this.f527g = true;
                    this.f529a.f611a = false;
                    this.f529a.a(f510a, false, false, (byte) 0);
                }
                if (!bi.m91c() && !b.a(this.f532b, this.f530a)) {
                    this.q /= 2;
                }
                this.f536n--;
                if (this.f536n <= 0) {
                    b();
                }
                this.f535j = false;
                this.f537b = true;
                if (ax.b(b2, b3)) {
                    be.f275a.a(be.t, 0);
                }
            } else {
                if (this.f522a == 10) {
                    if (bi.f344b || bi.m91c()) {
                        if (this.f532b.d == 2) {
                            return;
                        }
                        byte b4 = 2;
                        byte b5 = -1;
                        if (this.f530a != null) {
                            b5 = this.f530a.b;
                        }
                        byte bA = bi.a(this.f524b, this.f525c);
                        if (!bi.m91c() && !be.f264c && !b.a(this.f532b, this.f530a)) {
                            b4 = 0;
                        }
                        this.f532b.a(this.f524b, this.f525c, this.f532b.g, (byte) this.q, false, false, false, bA, b5, (byte) 2, b4);
                    }
                    b();
                    return;
                }
                if (this.f522a == 13 && !bi.m91c() && !be.f264c && !b.a(this.f532b, this.f530a)) {
                    return;
                }
            }
        }
        if (this.f533h) {
            return;
        }
        this.f533h = true;
        if (this.f522a == 11) {
            this.f533h = false;
        }
        if ((this.f522a == 0 || this.f522a == 12 || this.f522a == 1) && this.f537b) {
            this.q /= 2;
            this.f544p = f507h;
        }
        int i = (b2 * 30) + 15;
        int i2 = (b3 * 30) + 15;
        int i3 = 0;
        if (this.f528a != null) {
            i = ((ax) this.f528a).f / 10;
            i2 = ((ax) this.f528a).g / 10;
            i3 = this.f528a.f601c;
            if (this.f522a == 2) {
                i3 -= 5;
            }
        }
        if (this.q != 0 && (ajVarA = aj.a(this.f545q, this.f544p, i, i2, i3, this.q, this.f530a, this.f531c, this.f522a)) != null) {
            ajVarA.f50b = z2;
            if (this.f522a == 2) {
                if (ax.b(b2, b3)) {
                    be.f275a.a(be.t, 0);
                }
                ajVarA.f47a = (byte) az.b(this.f530a, this.f522a);
                if (bi.m91c()) {
                    ajVarA.f47a = (byte) (ajVarA.f47a << 1);
                }
            }
            if (this.f522a == 9) {
                ajVarA.a(f519j, this.f531c);
            }
        }
        if (ax.a(b2, b3)) {
            if (this.f522a == 0 || this.f522a == 5 || this.f522a == 3 || this.f522a == 12 || this.f522a == 7 || this.f522a == -6 || this.f522a == 1 || this.f522a == 4 || this.f522a == 6 || this.f522a == 8) {
                if (ax.b(b2, b3)) {
                    be.f275a.a(be.o, 0);
                }
                if (this.f522a == 12 || this.f522a == 7 || this.f522a == -6 || this.f522a == -5 || this.f522a == 8) {
                    if (bi.as != null && ae.a(this.f528a.j, this.f528a.k) == 0 && !aq.m16a((int) this.f528a.j, (int) this.f528a.k)) {
                        new ae(bi.as, (byte) be.f312a.nextInt(bi.as.g), ((ax) this.f528a).f / 10, ((ax) this.f528a).g / 10, be.ad);
                    }
                } else if (bi.f372n != null && ae.a(this.f528a.j, this.f528a.k) == 0 && !aq.m16a((int) this.f528a.j, (int) this.f528a.k)) {
                    new ae(bi.f372n, (byte) be.f312a.nextInt(bi.f372n.g), ((ax) this.f528a).f / 10, ((ax) this.f528a).g / 10, be.ad);
                }
            }
            if (this.f522a == 9 && this.f531c == null) {
                this.f528a.f592a.a();
                this.f528a.a(0, 0, 0);
                if (bi.ax != null) {
                    new bp(null, ((ax) this.f528a).f / 10, ((ax) this.f528a).g / 10, 0, 0, 20, f519j, new bs((byte) 0, bi.ax, 15, 0, 0, 0, 0));
                }
                new ae(bi.ag, (byte) be.f312a.nextInt(bi.ag.g), ((ax) this.f528a).f / 10, ((ax) this.f528a).g / 10, this.p);
            }
        }
        if (this.f522a != 11) {
            b();
        } else if (this.f532b == bi.f406a) {
            bi.a(20, 10);
        }
    }

    private void a(az azVar) {
        if (azVar != null) {
            if (bi.f344b || bi.m91c()) {
                azVar.a(this.q, -1, (int) this.f522a, false);
            }
            if (this.f522a == -4 && bi.aU != null) {
                new ba(bi.aU, ((ax) this.f528a).f / 10, (((ax) this.f528a).g / 10) - 10, (byte) 2, false, 1);
            }
        }
        if (azVar == null && this.f522a == -4 && bi.aT != null) {
            new ae(bi.aT, (byte) be.f312a.nextInt(bi.aT.g), ((ax) this.f528a).f / 10, ((ax) this.f528a).g / 10, be.ac);
        }
        b();
    }

    private void a(byte b2, int i, int i2) {
        if (bi.f355a % 2 == 0) {
            this.f532b = az.a(i, i2, (az) null, -1, -1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x033c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0360  */
    /* JADX WARN: Code duplicated, block: B:109:0x0369  */
    /* JADX WARN: Code duplicated, block: B:111:0x036f  */
    /* JADX WARN: Code duplicated, block: B:113:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:115:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:116:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:118:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:120:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:122:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:53:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x0275  */
    /* JADX WARN: Code duplicated, block: B:84:0x0287  */
    /* JADX WARN: Code duplicated, block: B:87:0x0295  */
    /* JADX WARN: Code duplicated, block: B:92:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:94:0x02f2  */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final void m114a() {
        az[] azVarArrA;
        if (a(this.f522a)) {
            this.f528a.mo30a();
            int i = ((ax) this.f528a).f / 10;
            int i2 = ((ax) this.f528a).g / 10;
            this.f524b = this.f528a.j;
            this.f525c = this.f528a.k;
            if (!this.f534i) {
                if (this.f538c && this.f530a != null && this.f530a.l <= 5 && this.f530a.k <= 0) {
                    this.f538c = false;
                    a(this.f530a.a(), this.f530a);
                }
                if (this.f530a != null && ax.a(((ax) this.f530a).f / 10, ((ax) this.f530a).g / 10, i, i2) >= m && (this.f530a.j != this.f528a.j || this.f530a.k != this.f528a.k)) {
                    this.f534i = true;
                }
            }
            if (this.f534i) {
                a((byte) -1, i, i2);
                if (this.f535j || this.f532b == null || !(this.f522a == 0 || this.f522a == 12 || this.f522a == 1)) {
                    if (this.f535j && this.f532b != null && ax.a(((ax) this.f532b).f / 10, ((ax) this.f532b).g / 10, i, i2) < m) {
                        a(this.f532b.j, this.f532b.k, false);
                    }
                    d();
                    if (this.f536n != -1) {
                        this.f536n--;
                        if (this.f536n <= 0) {
                            a(this.f524b, this.f525c, false);
                        }
                    }
                } else {
                    if (this.f537b) {
                        if (ax.a(((ax) this.f532b).f / 10, ((ax) this.f532b).g / 10, i, i2) > m) {
                            this.f535j = true;
                        }
                    } else if (ax.a(((ax) this.f532b).f / 10, ((ax) this.f532b).g / 10, i, i2) < m) {
                        a(this.f532b.a(), this.f532b);
                    }
                    if (this.f535j) {
                        a(this.f532b.j, this.f532b.k, false);
                    }
                    d();
                    if (this.f536n != -1) {
                        this.f536n--;
                        if (this.f536n <= 0) {
                            a(this.f524b, this.f525c, false);
                        }
                    }
                }
            }
        } else if (b(this.f522a)) {
            if (this.f529a != null) {
                this.f529a.b();
            }
            if (this.f534i) {
                if (!this.f534i) {
                    azVarArrA = az.a(this.f524b, this.f525c, 2, (az) null);
                    if (azVarArrA != null) {
                        this.f532b = azVarArrA[0];
                    }
                    if (this.f532b != null) {
                        if (this.f522a != -1 && ax.a(((ax) this.f532b).f / 10, ((ax) this.f532b).g / 10, (this.f524b * 30) + 15, (this.f525c * 30) + 15) < m) {
                            a(this.f524b, this.f525c, false);
                        } else if (this.f532b.j != this.f524b && this.f532b.k == this.f525c) {
                            a(this.f524b, this.f525c, false);
                        }
                    }
                    if (this.f522a == 11 && this.f537b && az.a(this.f524b, this.f525c, 2, (az) null) == null) {
                        if (this.f529a.f615b >= 10) {
                            this.f527g = false;
                            this.f529a.f611a = false;
                            this.f529a.a(f511b, false, false, (byte) 0);
                        }
                        this.f537b = false;
                        this.f535j = true;
                    }
                    if (this.f522a == 11) {
                        if (bi.f406a != null) {
                            this.f527g = false;
                            if (ax.a(((ax) bi.f406a).f / 10, ((ax) bi.f406a).g / 10, (this.f524b * 30) + 15, (this.f525c * 30) + 15) < f509e) {
                                if (this.f529a.f615b == 0) {
                                    this.f529a.a((byte) 4, (byte) 1);
                                }
                            } else if (this.f529a.f615b != 0) {
                                this.f529a.a((byte) 0, (byte) 1);
                            }
                        } else if (this.f529a.f615b != 0) {
                            this.f529a.a((byte) 0, (byte) 1);
                        }
                    }
                } else if (this.f522a == 11) {
                    if (bi.f406a != null) {
                        this.f527g = false;
                        if (ax.a(((ax) bi.f406a).f / 10, ((ax) bi.f406a).g / 10, (this.f524b * 30) + 15, (this.f525c * 30) + 15) < f509e) {
                            if (this.f529a.f615b == 0) {
                                this.f529a.a((byte) 4, (byte) 1);
                            }
                        } else if (this.f529a.f615b != 0) {
                            this.f529a.a((byte) 0, (byte) 1);
                        }
                    } else if (this.f529a.f615b != 0) {
                        this.f529a.a((byte) 0, (byte) 1);
                    }
                }
            } else if (!this.f538c || this.f530a == null || this.f530a.l > 5 || this.f530a.k > 0) {
                if (this.f530a != null && (this.f530a.j != this.f524b || this.f530a.k != this.f525c)) {
                    this.f534i = true;
                }
                if (!this.f534i) {
                    azVarArrA = az.a(this.f524b, this.f525c, 2, (az) null);
                    if (azVarArrA != null) {
                        this.f532b = azVarArrA[0];
                    }
                    if (this.f532b != null) {
                        if (this.f522a != -1) {
                            if (this.f532b.j != this.f524b) {
                            }
                        } else if (this.f532b.j != this.f524b) {
                        }
                    }
                    if (this.f522a == 11) {
                        if (this.f529a.f615b >= 10) {
                            this.f527g = false;
                            this.f529a.f611a = false;
                            this.f529a.a(f511b, false, false, (byte) 0);
                        }
                        this.f537b = false;
                        this.f535j = true;
                    }
                    if (this.f522a == 11) {
                        if (bi.f406a != null) {
                            this.f527g = false;
                            if (ax.a(((ax) bi.f406a).f / 10, ((ax) bi.f406a).g / 10, (this.f524b * 30) + 15, (this.f525c * 30) + 15) < f509e) {
                                if (this.f529a.f615b == 0) {
                                    this.f529a.a((byte) 4, (byte) 1);
                                }
                            } else if (this.f529a.f615b != 0) {
                                this.f529a.a((byte) 0, (byte) 1);
                            }
                        } else if (this.f529a.f615b != 0) {
                            this.f529a.a((byte) 0, (byte) 1);
                        }
                    }
                } else if (this.f522a == 11) {
                    if (bi.f406a != null) {
                        this.f527g = false;
                        if (ax.a(((ax) bi.f406a).f / 10, ((ax) bi.f406a).g / 10, (this.f524b * 30) + 15, (this.f525c * 30) + 15) < f509e) {
                            if (this.f529a.f615b == 0) {
                                this.f529a.a((byte) 4, (byte) 1);
                            }
                        } else if (this.f529a.f615b != 0) {
                            this.f529a.a((byte) 0, (byte) 1);
                        }
                    } else if (this.f529a.f615b != 0) {
                        this.f529a.a((byte) 0, (byte) 1);
                    }
                }
            } else {
                this.f538c = false;
                this.f532b = this.f530a;
                a(this.f524b, this.f525c, false);
            }
        } else if (c(this.f522a)) {
            this.f528a.mo30a();
            int i3 = ((ax) this.f528a).f / 10;
            int i4 = ((ax) this.f528a).g / 10;
            this.f524b = this.f528a.j;
            this.f525c = this.f528a.k;
            this.f527g = this.f528a.f591b;
            if (this.f522a == -5 && (this.f524b != this.f526m || this.f525c != this.n)) {
                this.f528a.f596d = this.f546m;
            }
            if (this.f522a == -5 && bi.aw != null) {
                for (int i5 = 0; i5 < this.f500d; i5++) {
                    int[] iArr = this.j;
                    int i6 = i5;
                    iArr[i6] = iArr[i6] + 1;
                }
                if (this.f500d < 30) {
                    this.j[this.f500d] = 1;
                    this.h[this.f500d] = i3 - (bi.aw.c / 2);
                    this.i[this.f500d] = (i4 - this.f528a.f601c) - (bi.aw.d / 2);
                    this.f500d = (byte) (this.f500d + 1);
                }
            }
            if (!this.f535j) {
                if (this.f530a == null) {
                    this.f535j = true;
                } else if (ax.a(((ax) this.f530a).f / 10, ((ax) this.f530a).g / 10, i3, i4) >= m && (this.f530a.j != this.f524b || this.f530a.k != this.f525c)) {
                    this.f535j = true;
                }
            }
            if (this.f535j && this.f522a != 7 && this.f522a != 8) {
                a((byte) -1, i3, i4);
                if (this.f532b != null && ax.a(((ax) this.f532b).f / 10, ((ax) this.f532b).g / 10, ((ax) this.f528a).f / 10, ((ax) this.f528a).g / 10) < m) {
                    if (this.f522a == 9 && this.f532b != this.f530a) {
                        this.f531c = this.f532b;
                    }
                    if (this.f542l) {
                        a(this.f532b);
                    } else {
                        a(this.f532b.j, this.f532b.k, false);
                    }
                }
            }
            if (this.f522a != 5 && this.f522a != 6 && ((this.f535j || this.f522a != -5) && this.f537b && (this.f528a.e != 0 || this.f528a.f598e))) {
                if (this.f542l) {
                    a((az) null);
                } else {
                    a(this.f524b, this.f525c, false);
                }
                this.f528a.e = (byte) 0;
                this.f528a.f598e = false;
            }
            if (this.f522a == 3 || this.f522a == 4) {
                d();
            }
            if ((this.f522a == 5 || this.f522a == 6) && this.f537b) {
                if (this.f528a.e != 0 || this.f528a.f598e) {
                    this.q += 30;
                }
                if (this.f528a.e != 0) {
                    if (this.f528a.e == 1) {
                        this.f528a.f += this.f528a.f87h / 3;
                    }
                    if (this.f528a.e == 2) {
                        this.f528a.g += this.f528a.f88i / 3;
                    }
                    boolean z = false;
                    if (this.f540d == null || this.o >= this.f540d.length) {
                        z = true;
                    } else {
                        this.f537b = false;
                        a(this.f540d[this.o], this.f530a);
                        this.o = (byte) (this.o + 1);
                        this.f541k = true;
                    }
                    if (!this.f535j) {
                        z = true;
                    }
                    if (z) {
                        a(this.f524b, this.f525c, false);
                    } else if (ax.b(this.f524b, this.f525c)) {
                        be.f275a.a(be.m, 0);
                    }
                    this.f528a.e = (byte) 0;
                }
                if (this.f541k) {
                    if (Math.abs(this.f528a.f88i) > Math.abs(this.f528a.f87h)) {
                        if (this.f528a.f / 10 > (this.f528a.j * 30) + 15) {
                            this.f528a.f -= 5;
                        } else if (this.f528a.f / 10 < (this.f528a.j * 30) + 15) {
                            this.f528a.f += 5;
                        }
                    } else if (this.f528a.g / 10 > (this.f528a.k * 30) + 15) {
                        this.f528a.g -= 5;
                    } else if (this.f528a.g / 10 < (this.f528a.k * 30) + 15) {
                        this.f528a.g += 5;
                    }
                }
                if (this.f528a.f598e) {
                    this.f528a.f603e = 35;
                    this.f528a.f598e = false;
                    if (!this.f528a.f592a.f611a) {
                        boolean z2 = false;
                        if (this.f528a.f88i > 1 || this.f528a.f87h < 0) {
                            z2 = true;
                        }
                        this.f528a.f592a.a(f515c, true, z2, (byte) 0);
                    }
                }
            }
            if (this.f522a == 9 && this.f537b) {
                if (this.f533h && this.f536n > 0) {
                    this.f536n--;
                    if (this.f536n <= 0) {
                        this.f536n = -1;
                        b();
                    }
                }
                if (this.f528a.e != 0) {
                    if (this.f528a.e == 1) {
                        this.f528a.f += this.f528a.f87h / 3;
                    }
                    if (this.f528a.e == 2) {
                        this.f528a.g += this.f528a.f88i / 3;
                    }
                    this.f528a.a(0, 0, 0);
                    this.f528a.e = (byte) 0;
                }
                if (this.f528a.f598e) {
                    a(this.f524b, this.f525c, false);
                    this.f528a.f598e = false;
                }
            }
        } else {
            if (this.f528a != null) {
                this.f528a.mo30a();
            }
            if (this.f522a == -6 && this.f528a != null && this.f537b) {
                if (this.f535j) {
                    if (this.f528a.f601c <= 0) {
                        if (this.f552a != null) {
                            this.f552a.f498a = true;
                            this.f552a = null;
                        }
                        a(this.f528a.j, this.f528a.k, false);
                    }
                } else if (this.f534i) {
                    this.f528a.f603e += 10;
                    this.f528a.a(0, 0, this.f528a.f603e);
                    if (!this.f528a.mo27b()) {
                        this.f528a.a = false;
                        if (this.f552a != null) {
                            this.f552a.f498a = true;
                        }
                        if (bi.aw != null) {
                            this.f552a = new bp(this.f528a, 0, 0, 0, -30, 2, -1, new bs((byte) 0, bi.aw, 5, 0, 0, 0, -10));
                        }
                        this.f535j = true;
                        this.f528a.f592a.f615b = (byte) 1;
                        this.f528a.a(bi.f406a.j, bi.f406a.k);
                        this.f528a.a(be.f273d + 30);
                        this.f528a.a(0, 0, -20);
                    }
                } else if (this.f528a.f603e <= 10) {
                    this.f534i = true;
                    this.f528a.a = true;
                    if (bi.av != null) {
                        this.f552a = new bp(this.f528a, 0, 0, 0, 10, 3, -1, new bs((byte) 0, bi.av, 0, 0, 0, 0, 30));
                    }
                }
            }
        }
        if (ax.a(this.f524b, this.f525c)) {
            return;
        }
        b();
    }

    private void d() {
        if ((this.f522a == 0 || this.f522a == 3 || this.f522a == 1 || this.f522a == 4) && this.f537b) {
            if (this.f528a.f592a.f615b > 1) {
                if (this.f528a.i) {
                    if (this.f528a.f598e) {
                        this.f528a.f598e = false;
                        i iVar = this.f528a.f592a;
                        iVar.f617a = (short) (iVar.f617a + 2);
                    }
                } else if (this.f528a.f89j > 0) {
                    this.f528a.f592a.f617a = (byte) (4 / ((this.f528a.f89j / 100) + 1));
                } else {
                    this.f528a.f592a.f617a = (short) -1;
                }
            }
            if (this.f528a.e != 0) {
                this.f528a.f = (byte) 2;
                if (this.f528a.f87h != 0) {
                    this.f528a.f87h = (Math.abs(this.f528a.f87h) / this.f528a.f87h) * 10;
                }
                if (this.f528a.f88i != 0) {
                    this.f528a.f88i = (Math.abs(this.f528a.f88i) / this.f528a.f88i) * 10;
                }
                this.f528a.i = true;
                if (Math.abs(this.f528a.f603e) < 20) {
                    this.f528a.f603e = 30;
                }
                this.f528a.f592a.f617a = (short) 1;
                this.f535j = true;
                this.f528a.e = (byte) 0;
            }
        }
        if (this.f522a == 12 && this.f537b && this.f528a.f592a.f611a) {
            if (this.f528a.f598e || this.f528a.e != 0) {
                this.f528a.f592a.f617a = (short) 1;
                this.f528a.f592a.a();
                if (bi.av != null) {
                    new bs((byte) 1, bi.av, 3, (((ax) this.f528a).f / 10) - 2, ((((ax) this.f528a).g / 10) - this.f528a.f601c) + 10, -3, 0);
                    new bs((byte) 1, bi.av, 3, (((ax) this.f528a).f / 10) + 2, ((((ax) this.f528a).g / 10) - this.f528a.f601c) + 13, 5, 2);
                }
            }
        }
    }

    public final void a(Graphics graphics) {
        if (this.f528a != null) {
            if (this.f522a == -5) {
                for (int i = this.f500d - 1; i >= 0; i--) {
                    if (bi.aw != null && this.j[i] < 5 && this.j[i] > 1) {
                        bi.aw.a = f551e[this.j[i] - 2];
                        bi.aw.a(this.h[i] - bi.f449j, this.i[i] - bi.f450k);
                        bi.aw.a(graphics);
                    }
                }
            }
            this.f528a.a(graphics);
            if (this.f522a == 12) {
                bi.at.a((((((ax) this.f528a).f / 10) + 1) - bi.f449j) - (bi.at.c / 2), ((((((ax) this.f528a).g / 10) - 15) - bi.f450k) - (bi.at.d / 2)) - this.f528a.f601c);
                if (bi.I != null) {
                    bi.I.a((((((ax) this.f528a).f / 10) + 1) - bi.f449j) - (bi.I.c / 2), ((((((ax) this.f528a).g / 10) - 15) - bi.f450k) - (bi.I.d / 2)) - this.f528a.f601c);
                    bi.I.a(graphics);
                }
                bi.at.a(graphics);
            }
        }
        if (this.f529a != null) {
            int i2 = 0;
            int i3 = 0;
            if (this.f522a == 11) {
                i2 = 10;
                i3 = 5;
            }
            this.f529a.a(graphics, (((this.f524b * 30) + 15) - bi.f449j) + i2, (((this.f525c * 30) + 15) - bi.f450k) + i3);
        }
    }

    public final void b() {
        ag agVarA;
        if (this.f530a != null && this.f530a.f164b != null && this.f522a >= 0 && this.f522a < this.f530a.f164b.length && this.f530a.f164b[this.f522a] != -1) {
            int[] iArr = this.f530a.f164b;
            byte b2 = this.f522a;
            iArr[b2] = iArr[b2] - 1;
        }
        if (this.f549f) {
            b(this.f524b, this.f525c, true);
            if ((bi.f344b || bi.m91c()) && this.f539d && (agVarA = ag.a(this.f524b, this.f525c)) != null && agVarA.c == 1) {
                int i = 0;
                if (this.f522a == 11) {
                    i = 60;
                }
                if (this.f522a == 10) {
                    i = 30;
                }
                int i2 = (i * 25) / 3;
                agVarA.f = this.f522a;
                agVarA.f34a = true;
                agVarA.f35a = (i * 25) + (i2 != 0 ? be.f312a.nextInt(i2) : 0);
            }
        }
        this.f523a = true;
    }

    public static String a(int i) {
        if (i == 0) {
            return "^10~";
        }
        if (i == 11) {
            return "^11~";
        }
        if (i == 2) {
            return "^12~";
        }
        if (i == 5) {
            return "^13~";
        }
        if (i == 10) {
            return "^14~";
        }
        if (i == 9) {
            return "^15~";
        }
        if (i == 3) {
            return "^21~";
        }
        if (i == 12) {
            return "^32~";
        }
        if (i == 7) {
            return "^34~";
        }
        if (i == 1) {
            return "^36~";
        }
        if (i == 6) {
            return "^37~";
        }
        if (i == 4) {
            return "^38~";
        }
        if (i == 8) {
            return "^30~";
        }
        return i == 13 ? "^35~" : "^9~";
    }

    public static String b(int i) {
        if (i == 2) {
            return "^28~";
        }
        if (i == 1) {
            return "^29~";
        }
        if (i == 0) {
            return "^22~";
        }
        if (i == 4) {
            return "^23~";
        }
        return i == 3 ? "^31~" : "";
    }

    public static void c() {
        a = new int[14];
        c = new int[14];
        b = new int[5];
        d = new int[5];
        a[0] = 1;
        a[11] = 5;
        a[2] = 5;
        a[5] = 5;
        a[10] = 5;
        a[9] = 5;
        a[3] = 5;
        a[12] = 5;
        a[7] = 5;
        a[13] = 5;
        a[1] = 5;
        a[6] = 5;
        a[4] = 5;
        a[8] = 5;
        c[0] = 1;
        c[11] = 40;
        c[2] = 25;
        c[5] = 35;
        c[10] = 25;
        c[9] = 50;
        c[3] = 20;
        c[12] = 10;
        c[7] = 40;
        c[13] = 30;
        c[1] = 15;
        c[6] = 50;
        c[4] = 30;
        c[8] = 60;
        b[2] = 1;
        b[1] = 1;
        b[0] = 1;
        b[4] = 1;
        b[3] = 1;
        d[2] = 40;
        d[1] = 30;
        d[0] = 15;
        d[4] = 15;
        d[3] = 25;
        f = new int[14];
        g = new int[5];
        f[0] = 200;
        f[11] = 3;
        f[2] = 20;
        f[5] = 15;
        f[10] = 3;
        f[9] = 2;
        f[3] = 20;
        f[12] = 0;
        f[7] = 10;
        f[13] = 2;
        f[1] = 0;
        f[6] = 0;
        f[4] = 0;
        f[8] = 0;
        g[2] = 0;
        g[1] = 1;
        g[0] = 5;
        g[4] = 0;
        g[3] = 0;
    }
}
