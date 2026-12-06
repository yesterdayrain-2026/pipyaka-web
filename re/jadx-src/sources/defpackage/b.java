package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:b.class */
public final class b {
    public static boolean a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private az f197a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f198a;
    private boolean e;
    private long b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f199b;
    private boolean f;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private byte f200f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f201a;
    private byte g;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private boolean f202g;
    private byte h;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private short f203a;
    private byte i;
    private byte j;
    private byte k;
    private byte m;
    private byte n;
    private byte o;
    private byte p;
    private byte q;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f204a;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private boolean f205h;
    public boolean c;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private boolean f206i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private boolean f207j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private boolean f208k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private boolean f209l;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private boolean f210m;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private az f211b;
    private byte y;
    private byte z;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private boolean f212n;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private long f213c;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private short f214b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static short[][] f216a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static short[][] f217b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ag f218a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static ag f219b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static byte f220b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static byte f221c;
    public static byte d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static byte f222e;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int f223b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private int f224c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private short[][] f225c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public boolean f226d = false;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private int f227d = -1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String[] f196a = {"Xxxnator", "Major", "DSS-b0t", "ProNoob", "HumanKiller", "SuppaBOT", "General", "Mr.Pip", "Baba-Jaga", "Botters", "Butthead", "Rookie", "XYZB0T", "Cpt.Death", "iddqd", "Ikillyou", "Catchme", "p10ner", "YellowButt", "YellowHead", "upyachka", "R.I.P.", "Brainless", "Bugman", "Mr.Head", "tmp", "c001b0t", "ONOTOLE", "Kruger", "headshot!"};
    private static byte l = 1;
    private static byte r = -1;
    private static byte s = 0;
    private static byte t = 1;
    private static byte u = 2;
    private static byte v = 4;
    private static byte w = 5;
    private static byte x = 6;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int[] f215a = new int[14];

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    private static boolean f228o = false;

    public b(az azVar, byte b) {
        String str;
        this.f197a = azVar;
        this.f201a = b;
        this.f197a.f108a = "";
        this.f197a.f109b = "";
        this.g = (byte) 8;
        if (!bi.m91c()) {
            String str2 = f196a[be.f312a.nextInt(f196a.length)];
            while (true) {
                str = str2;
                boolean z = true;
                for (int i = 0; i < bi.f407a.size(); i++) {
                    if (((az) bi.f407a.elementAt(i)).f108a.startsWith(str)) {
                        z = false;
                    }
                }
                if (z) {
                    break;
                } else {
                    str2 = f196a[be.f312a.nextInt(f196a.length)];
                }
            }
            this.f197a.f108a = str;
            StringBuffer stringBuffer = new StringBuffer();
            az azVar2 = this.f197a;
            StringBuffer stringBufferAppend = stringBuffer.append(azVar2.f108a);
            byte b2 = this.f201a;
            azVar2.f108a = stringBufferAppend.append((b2 <= 3 || b2 >= 7) ? b2 > 6 ? "^26~" : "^24~" : "^25~").toString();
            this.f197a.a(this.f197a.f108a);
            b(this.f197a);
        }
        if (b() || bi.m91c()) {
            this.f214b = (short) 25;
            if (this.f197a.d == 1) {
                b(this.f197a);
                this.f197a.f167m = 12;
            }
            if (this.f197a.d == 3) {
                this.f214b = (short) 50;
            }
            if (this.f197a.d == 4) {
                this.f214b = (short) 25;
            }
            if (this.f197a.d == 7) {
                b(this.f197a);
                this.f197a.f168n = 13;
            }
            if (this.f197a.d == 6) {
                this.f214b = (short) 100;
            }
            if (this.f197a.d == 9) {
                this.f214b = (short) 50;
            }
            this.f197a.f178o = this.f197a.m44d();
        }
        a();
        a = true;
    }

    public static byte a(byte b, byte b2) {
        byte b3 = b2;
        switch (b) {
            case 1:
                b3 = (byte) (b2 - 1);
                break;
            case 3:
                b3 = (byte) (b2 + 1);
                break;
        }
        return b3;
    }

    public static byte b(byte b, byte b2) {
        byte b3 = b2;
        switch (b) {
            case 0:
                b3 = (byte) (b2 + 1);
                break;
            case 2:
                b3 = (byte) (b2 - 1);
                break;
        }
        return b3;
    }

    public static byte c(byte b, byte b2) {
        byte b3 = b2;
        switch (b) {
            case 1:
                b3 = (byte) (b2 + 1);
                break;
            case 3:
                b3 = (byte) (b2 - 1);
                break;
        }
        return b3;
    }

    public static byte d(byte b, byte b2) {
        byte b3 = b2;
        switch (b) {
            case 0:
                b3 = (byte) (b2 - 1);
                break;
            case 2:
                b3 = (byte) (b2 + 1);
                break;
        }
        return b3;
    }

    private static byte a(byte b, byte b2, byte b3) {
        byte b4 = b2;
        switch (b) {
            case 1:
                b4 = (byte) (b2 - b3);
                break;
            case 3:
                b4 = (byte) (b2 + b3);
                break;
        }
        return b4;
    }

    private static byte b(byte b, byte b2, byte b3) {
        byte b4 = b2;
        switch (b) {
            case 0:
                b4 = (byte) (b2 + b3);
                break;
            case 2:
                b4 = (byte) (b2 - b3);
                break;
        }
        return b4;
    }

    public static byte a(byte b, byte b2, byte b3, byte b4) {
        if (b > b3) {
            return (byte) 1;
        }
        if (b3 > b) {
            return (byte) 3;
        }
        if (b2 > b4) {
            return (byte) 2;
        }
        return b4 > b2 ? (byte) 0 : (byte) -1;
    }

    public static byte a(byte b) {
        return (byte) (Math.abs((b - 1) + 4) % 4);
    }

    public static byte b(byte b) {
        return (byte) (Math.abs(b + 1) % 4);
    }

    public static byte c(byte b) {
        return (byte) (Math.abs(b + 2) % 4);
    }

    public static boolean a(int i, int i2) {
        return ax.a((byte) i, (byte) i2) && bi.f472a[i][i2] != 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m48a(byte b, byte b2) {
        return ax.a(b, b2) && br.f558a != null && br.f558a[b][b2] == 1;
    }

    private void f() {
        this.k = (byte) 0;
        this.m = (byte) -1;
        this.n = (byte) -1;
        this.o = (byte) -1;
        this.p = (byte) 0;
    }

    public final void a() {
        this.f204a = -1;
        this.f206i = true;
        this.c = true;
        this.f205h = true;
        this.f207j = bi.m91c() || b();
        this.f208k = true;
        if (b()) {
            if (this.f197a.d == 2) {
                this.c = false;
            }
            if (this.f197a.d == 4) {
                this.f207j = false;
                this.f205h = false;
            }
        } else if (!bi.m91c()) {
            k();
        }
        f();
        a(10);
        this.f199b = true;
        if (this.f208k && be.f263a == 2 && !bi.m91c()) {
            this.f197a.f162m = false;
            a(true);
        }
    }

    private void a(int i) {
        if (i <= 0) {
            return;
        }
        this.f198a = bi.f355a + ((long) i);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m49a(byte b) {
        int iA;
        if (b == -1) {
            return false;
        }
        if (this.q != w || (iA = ax.a((int) a(b, this.f197a.j), (int) b(b, this.f197a.k), (int) this.i, (int) this.j)) <= this.h) {
            return this.f197a.a(this.f197a.j, this.f197a.k, b);
        }
        if (this.h - iA <= 1) {
            return false;
        }
        k();
        return false;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private boolean m50b(byte b) {
        boolean z = false;
        if (b != this.f197a.g && this.f201a < 4) {
            z = true;
        }
        return a(b, z);
    }

    private boolean a(byte b, boolean z) {
        if (this.f197a.f173o) {
            return false;
        }
        if (this.f197a.g != b) {
            g();
            if (z) {
                this.b = 0L;
            }
        } else if (!this.f205h) {
            return false;
        }
        this.e = false;
        if (bi._n() - this.b < 300) {
            this.b = bi._n();
            this.e = true;
        }
        boolean zA = this.f197a.a(b, this.e);
        if (bi.f344b && zA) {
            bi.f341a.a(this.f197a.b, this.f197a.j, this.f197a.k, b, this.e);
        }
        return zA;
    }

    private void g() {
        if (this.f197a == null || this.f197a.f173o) {
            return;
        }
        this.b = bi._n();
        this.f197a.c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m51a(byte b) {
        if (this.f197a == null || this.f197a.f173o || this.f197a.g == b || this.f197a.f135f == 1) {
            return;
        }
        a(b, true);
        this.b = 0L;
    }

    public final boolean a(byte b, int i) {
        if (i == -1) {
            return false;
        }
        int iA = this.f197a.a((byte) i, false, this.f197a.j, this.f197a.k, (byte[]) null);
        if (iA == 0 && b != -1 && bq.a((byte) i) && m54a(this.f197a.j, this.f197a.k, b)) {
            this.k = l;
            this.m = this.f197a.j;
            this.n = this.f197a.k;
            this.o = b;
            this.p = (byte) 0;
            if (this.f201a < 4) {
                g();
                a(5 - this.f201a);
            }
        }
        return iA == 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final boolean m52a() {
        if (bi.f355a - this.f213c < 0 || this.f197a.f135f == 1) {
            return false;
        }
        if (this.f197a.d == 3) {
            bq.a((byte) -4, this.f197a.j, this.f197a.k, this.f197a, null, false);
            this.f197a.a(30, 8);
        }
        if (this.f197a.d == 4) {
            bq.a((byte) -5, this.f197a.j, this.f197a.k, this.f197a, null, false);
            this.f197a.f181l = (byte) 10;
            if (bi.av != null) {
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                switch (this.f197a.g) {
                    case 0:
                        i = 0;
                        i2 = 15;
                        i3 = 0;
                        i4 = 10;
                        break;
                    case 1:
                        i = -20;
                        i2 = 0;
                        i3 = -10;
                        i4 = 0;
                        break;
                    case 2:
                        i = 0;
                        i2 = -20;
                        i3 = 0;
                        i4 = -10;
                        break;
                    case 3:
                        i = 20;
                        i2 = 0;
                        i3 = 10;
                        i4 = 0;
                        break;
                }
                bs bsVar = new bs((byte) 1, bi.av, 0, (((ax) this.f197a).f / 10) + i, (((ax) this.f197a).g / 10) + i2, i3, i4);
                bsVar.f572c = 50;
                if (this.f197a.g == 1) {
                    bsVar.f574b = true;
                }
            }
        }
        if (this.f197a.d == 5) {
            aj.a((byte) 6, (byte) 3, (this.f197a.j * 30) + 15, (this.f197a.k * 30) - 15, 0, 40, this.f197a, this.f197a, -1);
            aj.a((byte) 6, (byte) 3, ((this.f197a.j + 1) * 30) + 15, (this.f197a.k * 30) + 15, 0, 40, this.f197a, this.f197a, -1);
            aj.a((byte) 6, (byte) 3, (this.f197a.j * 30) + 15, ((this.f197a.k + 1) * 30) + 15, 0, 40, this.f197a, this.f197a, -1);
            aj.a((byte) 6, (byte) 3, (this.f197a.j * 30) - 15, (this.f197a.k * 30) + 15, 0, 40, this.f197a, this.f197a, -1);
            aj.a((byte) 6, (byte) 3, (this.f197a.j * 30) + 15, (this.f197a.k * 30) + 15, 0, 60, this.f197a, this.f197a, -1);
            if (ax.b(this.f197a.j, this.f197a.k)) {
                be.f275a.a(be.o, 0);
            }
            if (bi.as != null && ae.a(this.f197a.j, this.f197a.k) == 0) {
                new ae(bi.as, (byte) be.f312a.nextInt(bi.as.g), this.f197a.k, this.f197a.j, be.ad);
            }
        }
        if (this.f197a.d == 6) {
            bq.a((byte) -6, this.f197a.j, this.f197a.k, this.f197a, null, false);
        }
        if (this.f197a.d == 8) {
            this.f197a.b(bi.f406a.j, bi.f406a.k);
        }
        if (this.f197a.d == 9) {
            this.f197a.a(this.f197a.j, this.f197a.k, this.z, this.y, true, true, false, (byte) 3, (byte) -1, (byte) 0, (byte) 0);
        }
        this.f213c = bi.f355a + ((long) this.f214b);
        return true;
    }

    public final boolean b() {
        return this.f197a.d == 2 || this.f197a.d == 3 || this.f197a.d == 6 || this.f197a.d == 5 || this.f197a.d == 8 || this.f197a.d == 9;
    }

    public final boolean c() {
        return this.f197a.d == 4;
    }

    public final boolean a(az azVar) {
        return a(azVar, this.f197a);
    }

    public static boolean a(az azVar, az azVar2) {
        if (azVar2 == null || !be.m75a()) {
            return true;
        }
        if (azVar.c != -1) {
            return azVar2.c != azVar.c;
        }
        if (azVar.f160a != null && azVar.d == 2 && azVar.f160a.c) {
            return true;
        }
        return azVar.d == 3 && azVar2.c != -1;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m53c(byte b) {
        if (b < 0) {
            return false;
        }
        int iM43a = this.f197a.m43a((int) b);
        boolean z = this.f197a.f164b[b] < iM43a;
        if (iM43a == -1) {
            z = true;
        }
        return this.f197a.f163a[b] != 0 && z;
    }

    private boolean a(byte b, byte b2, boolean z) {
        if (this.f197a.j != b && this.f197a.k != b2) {
            return false;
        }
        byte bA = (byte) ax.a((int) b, (int) b2, (int) this.f197a.j, (int) this.f197a.k);
        if (bA <= 1) {
            return true;
        }
        if (z && bA > this.g) {
            return false;
        }
        byte bA2 = a(this.f197a.j, this.f197a.k, b, b2);
        byte b3 = 1;
        while (true) {
            byte b4 = b3;
            if (b4 >= bA) {
                return true;
            }
            if (!a((int) a(bA2, this.f197a.j, b4), (int) b(bA2, this.f197a.k, b4))) {
                return false;
            }
            b3 = (byte) (b4 + 1);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m54a(byte b, byte b2, byte b3) {
        byte bA;
        if (b3 < 0 || b3 > 3 || !this.f205h || (bA = (byte) ax.a((int) b, (int) b2, (int) this.f197a.j, (int) this.f197a.k)) > 1) {
            return false;
        }
        if (bA != 0) {
            return true;
        }
        byte bA2 = a(c(b3), this.f197a.j);
        byte b4 = b(c(b3), this.f197a.k);
        if (this.f197a.a(this.f197a.j, this.f197a.k, c(b3))) {
            return this.f201a <= 2 || !m48a(bA2, b4);
        }
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private byte[] m55a(byte b, byte b2) {
        if (bi.f472a == null || !ax.a(b, b2)) {
            return null;
        }
        byte[] bArr = new byte[4];
        boolean z = true;
        byte b3 = 0;
        while (true) {
            byte b4 = b3;
            if (b4 >= 4) {
                break;
            }
            byte bA = a(b4, b);
            byte b5 = b(b4, b2);
            bArr[b4] = 0;
            if (ax.a(bA, b5)) {
                boolean z2 = false;
                if (this.f197a.a(b, b2, b4) && (this.f201a <= 1 || !m48a(bA, b5))) {
                    z2 = true;
                }
                if (this.q == w && ax.a((int) bA, (int) b5, (int) this.i, (int) this.j) > this.h) {
                    z2 = false;
                }
                bArr[b4] = z2 ? be.f314j : (byte) 0;
                if (bArr[b4] != 0) {
                    z = false;
                }
            }
            b3 = (byte) (b4 + 1);
        }
        if (z) {
            return null;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final void m56b() {
        if (this.q == v) {
            k();
        }
        if (b() && this.f197a.d == 2) {
            this.c = true;
            this.f204a = 500;
        }
    }

    /* JADX WARN: Code duplicated, block: B:289:0x0790  */
    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public final void m57c() {
        byte b;
        az azVar;
        az[] azVarArrA;
        if (bi.f355a - this.f198a < 0) {
            return;
        }
        if (this.f204a != -1) {
            this.f204a--;
            if (this.f204a <= 0) {
                this.f204a = -1;
                this.c = false;
            }
        }
        if (this.k != 0) {
            if (this.k == l) {
                if (this.p == 0) {
                    if (this.f201a < 4) {
                        a(c(this.o), true);
                    } else {
                        m50b(c(this.o));
                    }
                    if (this.f197a.j != this.m || this.f197a.k != this.n) {
                        this.p = (byte) 1;
                        g();
                        if (this.f201a > 0) {
                            a(10 / this.f201a);
                        } else {
                            a(10);
                        }
                    }
                } else if (this.p == 1) {
                    if (this.f201a < 4) {
                        a(this.o, true);
                    } else {
                        m50b(this.o);
                    }
                    if (this.f197a.j == this.m && this.f197a.k == this.n) {
                        g();
                    } else if ((this.f197a.j != this.m && this.f197a.k != this.n) || Math.abs(this.f197a.j - this.m) > 1 || Math.abs(this.f197a.k - this.n) > 1) {
                    }
                    f();
                }
            }
            this.f199b = false;
            return;
        }
        if (b()) {
            if (this.f197a.d == 2) {
                if (this.c) {
                    this.f197a.m37a(3);
                }
            } else if (this.f197a.d == 9) {
                for (int i = 0; i < bi.f407a.size(); i++) {
                    az azVar2 = (az) bi.f407a.elementAt(i);
                    if (azVar2 != null && azVar2.c != this.f197a.c && this.f197a.j == azVar2.j && this.f197a.k == azVar2.k) {
                        aj.a((byte) 0, (byte) 0, (this.f197a.j * 30) + 15, (this.f197a.k * 30) + 15, 0, 30, this.f197a, this.f197a, -1);
                        this.f197a.a((byte) -1, (byte) -1, false, false);
                        if (ax.b(this.f197a.j, this.f197a.k)) {
                            be.f275a.a(be.o, 0);
                        }
                    }
                }
            }
        }
        if (c() && this.q != v) {
            l();
        }
        if (this.c && bi.f355a % 2 == 0 && bi.f355a >= 0) {
            byte b2 = this.f197a.j;
            byte b3 = this.f197a.k;
            if (az.f107a == null || bi.f472a == null) {
                azVar = null;
            } else {
                boolean[] zArr = new boolean[4];
                byte b4 = 0;
                while (true) {
                    byte b5 = b4;
                    if (b5 >= 4) {
                        break;
                    }
                    byte b6 = 1;
                    while (true) {
                        byte b7 = b6;
                        if (b7 >= this.g) {
                            break;
                        }
                        byte bA = a(b5, b2, b7);
                        byte b8 = b(b5, b3, b7);
                        if (ax.a(bA, b8) && az.f107a[bA][b8] != 0 && az.f107a[bA][b8] != this.f197a.b) {
                            zArr[b5] = true;
                            break;
                        }
                        b6 = (byte) (b7 + 1);
                    }
                    b4 = (byte) (b5 + 1);
                }
                byte b9 = 1;
                loop3: while (true) {
                    byte b10 = b9;
                    if (b10 >= this.g) {
                        azVar = null;
                        break;
                    }
                    byte b11 = 0;
                    while (true) {
                        byte b12 = b11;
                        if (b12 < 4) {
                            if (zArr[b12]) {
                                byte bA2 = a(b12, b2, b10);
                                byte b13 = b(b12, b3, b10);
                                if (ax.a(bA2, b13) && (azVarArrA = az.a(bA2, b13, 3, this.f197a)) != null) {
                                    byte b14 = 0;
                                    while (true) {
                                        byte b15 = b14;
                                        if (b15 >= azVarArrA.length) {
                                            break;
                                        }
                                        if (a(azVarArrA[b15]) && (this.f197a.d != 2 || azVarArrA[b15].d != 4)) {
                                            azVar = azVarArrA[b15];
                                            break loop3;
                                        }
                                        b14 = (byte) (b15 + 1);
                                    }
                                }
                            }
                            b11 = (byte) (b12 + 1);
                        }
                    }
                    b9 = (byte) (b10 + 1);
                }
            }
            this.f211b = azVar;
            if (this.f211b != null) {
                this.y = (byte) ax.a((int) this.f211b.j, (int) this.f211b.k, (int) this.f197a.j, (int) this.f197a.k);
                this.z = a(this.f197a.j, this.f197a.k, this.f211b.j, this.f211b.k);
                if (this.f206i) {
                    this.f209l = true;
                } else {
                    this.f209l = false;
                }
            } else {
                this.y = (byte) 0;
                this.f209l = false;
            }
        }
        if (this.f209l && this.f210m) {
            if (this.f199b) {
                this.f210m = false;
            } else {
                this.f209l = false;
            }
        }
        if (this.f209l) {
            if (b()) {
                boolean z = false;
                byte b16 = 0;
                if (this.f211b == null || this.f197a.d == 8 || this.f197a.d == 6 || a(this.f211b.j, this.f211b.k, true)) {
                    if (this.q == v) {
                        k();
                    }
                    if (this.f197a.d == 3) {
                        z = true;
                        b16 = 5;
                    }
                    if (this.f197a.d == 5) {
                        z = true;
                        b16 = 1;
                    }
                    if (this.f197a.d == 6 || this.f197a.d == 8) {
                        z = true;
                        b16 = 7;
                    }
                    if (this.f197a.d == 9) {
                        z = true;
                        b16 = 3;
                    }
                    if (this.f197a.d != 8 && this.q != t && this.q != u) {
                        byte b17 = b16;
                        if (this.f207j) {
                            this.h = b17;
                            this.q = t;
                        }
                    }
                    if (this.f197a.g != this.z) {
                        m51a(this.z);
                    } else if (z && this.y <= b16) {
                        m52a();
                    }
                } else {
                    h();
                }
            } else if (c()) {
                if (this.f211b != null && !a(this.f211b.j, this.f211b.k, true)) {
                    this.f209l = false;
                } else if (this.f197a.g != this.z) {
                    m51a(this.z);
                } else {
                    m52a();
                }
            } else if (this.f211b != null) {
                if (!(this.f197a.j == this.f211b.j || this.f197a.k == this.f211b.k) || this.z == -1) {
                    h();
                } else if (!bi.m91c() || this.q != v) {
                    if (this.f211b != null) {
                        byte bAbs = (byte) (Math.abs(this.f211b.j - this.f197a.j) + Math.abs(this.f211b.k - this.f197a.k));
                        byte b18 = this.z;
                        boolean zM54a = m54a(this.f197a.j, this.f197a.k, b18);
                        boolean zA = a(this.f211b.j, this.f211b.k, false);
                        boolean z2 = this.f211b.f156k;
                        boolean z3 = false;
                        byte b19 = (byte) this.f197a.f167m;
                        if (m53c(b19)) {
                            if (zA) {
                                if (bq.a(b19)) {
                                    if (z2 && bAbs <= 3) {
                                        z3 = true;
                                        this.f212n = false;
                                    } else if (zM54a && bAbs >= 2) {
                                        z3 = true;
                                        this.f212n = true;
                                    }
                                } else if (bq.c(b19)) {
                                    if (bq.d(b19)) {
                                        if (bAbs > 3) {
                                            z3 = true;
                                        }
                                    } else if (bAbs >= 2) {
                                        z3 = true;
                                    }
                                }
                                if (bq.e(b19) && this.f201a > 3 && bAbs < 3 && this.f211b.f179p >= 25) {
                                    z3 = false;
                                }
                            } else if (bq.d(b19)) {
                                z3 = true;
                            }
                        }
                        if (!z3) {
                            b19 = (byte) this.f197a.f168n;
                            if (m53c(b19) && zA) {
                                if (bq.c(b19)) {
                                    z3 = true;
                                } else if (bq.b(b19)) {
                                    z3 = false;
                                    if (b18 == c(this.f197a.g) && bAbs <= 5 && ((bAbs <= 0 && be.f312a.nextInt(3) == 0) || be.f312a.nextInt(bAbs) == 0)) {
                                        z3 = true;
                                    }
                                }
                            }
                        }
                        if (z3) {
                            b = b19;
                        } else {
                            b = -1;
                        }
                    } else {
                        b = -1;
                    }
                    byte b20 = b;
                    if (b == -1) {
                        this.f210m = true;
                        h();
                    } else {
                        if (bq.a(b20)) {
                            g();
                        } else if (this.f197a.g != this.z) {
                            m51a(this.z);
                        }
                        a(this.f212n ? this.z : (byte) -1, (int) b20);
                    }
                } else if (a(this.f211b.j, this.f211b.k, true)) {
                    k();
                    this.f210m = false;
                }
            }
        }
        if (this.f197a.f168n != -1 && this.f199b && m53c((byte) this.f197a.f168n)) {
            if (be.f312a.nextInt(15) == 0) {
                byte[] bArrM55a = m55a(this.f197a.j, this.f197a.k);
                if (bArrM55a[a(this.f197a.g)] == 0 && bArrM55a[b(this.f197a.g)] == 0) {
                    i();
                }
            }
            if (be.f312a.nextInt(100) == 0) {
                i();
            }
        }
        if (be.f263a == 2 && !bi.m91c()) {
            if (bi.f354b.f563a == null && !bi.m93a((byte) 1) && a(f220b, f221c, true)) {
                if (this.f197a.j != f220b || this.f197a.k != f221c) {
                    m50b(a(this.f197a.j, this.f197a.k, f220b, f221c));
                    return;
                } else if (this.f197a.c == 0) {
                    a(false);
                }
            }
            if (bi.f353a.f563a == null && !bi.m93a((byte) 0) && a(d, f222e, true)) {
                if (this.f197a.j != d || this.f197a.k != f222e) {
                    m50b(a(this.f197a.j, this.f197a.k, f220b, f221c));
                    return;
                } else if (this.f197a.c == 1) {
                    a(false);
                }
            }
        }
        if (!this.f209l) {
            if (this.q == 0) {
                b(20);
            }
            if (this.q == v) {
                this.f203a = (short) (this.f203a - 1);
                if (this.f203a <= 0) {
                    m51a((byte) be.f312a.nextInt(4));
                    this.f203a = (short) ((1 + be.f312a.nextInt(5)) * 25);
                }
            }
            if (this.q == w) {
                b(15);
            }
        }
        if (this.q == t || this.q == u) {
            boolean z4 = true;
            boolean z5 = false;
            if (this.q == t && this.f211b != null && a(this.f211b.j, this.f211b.k, true)) {
                this.f200f = this.z;
                z5 = this.y > this.h;
                z4 = false;
            }
            if (z4) {
                k();
            }
            if (z5) {
                m50b(this.f200f);
            } else {
                g();
                m51a(this.f200f);
            }
        }
        if (this.q == x) {
            if (!this.f199b) {
                m50b(this.f200f);
            } else if (this.f225c == null) {
                k();
            } else {
                short s2 = this.f225c[this.f197a.j][this.f197a.k];
                byte b21 = -1;
                byte b22 = 0;
                while (true) {
                    byte b23 = b22;
                    if (b23 >= 4) {
                        break;
                    }
                    byte bA3 = a(b23, this.f197a.j);
                    byte b24 = b(b23, this.f197a.k);
                    if (ax.a(bA3, b24) && this.f225c[bA3][b24] != 0 && this.f225c[bA3][b24] < s2) {
                        s2 = this.f225c[bA3][b24];
                        b21 = b23;
                    }
                    b22 = (byte) (b23 + 1);
                }
                if (b21 != -1) {
                    this.f200f = b21;
                } else if (this.f197a.j == this.f223b && this.f197a.k == this.f224c) {
                    byte b25 = this.f197a.c;
                    if (this.f226d) {
                        if (bi.m93a(this.f197a.c == 0 ? (byte) 1 : (byte) 0)) {
                            a(false);
                        } else {
                            this.c = true;
                            this.f227d = 50;
                            m58b((byte) 10, (byte) this.f223b, (byte) this.f224c);
                        }
                    } else if (bi.m93a(b25)) {
                        a(true);
                    } else {
                        this.c = true;
                        this.f227d = 125;
                        m58b((byte) 20, (byte) this.f223b, (byte) this.f224c);
                    }
                    this.f = true;
                }
                m50b(this.f200f);
            }
        }
        if (be.f263a == 2 && this.f208k && !bi.m91c() && (this.f227d != -1 || this.q == 0)) {
            if (this.q == 0) {
                a(this.f226d);
                return;
            }
            if (this.f227d > 0) {
                this.f227d--;
            }
            if (this.f227d <= 0) {
                this.f227d = -1;
                byte b26 = this.f197a.c;
                if (this.f226d) {
                    if (d(this.f197a.c == 0 ? (byte) 1 : (byte) 0)) {
                        a(true);
                    } else {
                        this.f227d = 125;
                        j();
                        m58b((byte) 20, (byte) this.f223b, (byte) this.f224c);
                    }
                } else if (d(b26)) {
                    a(false);
                } else {
                    this.f227d = 50;
                    m58b((byte) 10, (byte) this.f223b, (byte) this.f224c);
                }
            }
        }
        this.f199b = this.f;
        this.f = false;
    }

    private void h() {
        this.f209l = false;
        this.f211b = null;
    }

    private void i() {
        byte b = (byte) this.f197a.f168n;
        if (bq.b(b) && m53c(b)) {
            a((byte) -1, (int) b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0166 A[EDGE_INSN: B:82:0x0166->B:83:0x0167 BREAK  A[LOOP:1: B:71:0x0130->B:81:0x015c]] */
    private void b(int i) {
        byte b;
        if (this.f199b || !m49a(this.f197a.g)) {
            boolean z = false;
            if (m49a(this.f197a.g)) {
                if (!this.f202g) {
                    this.f202g = be.f312a.nextInt(i) == 0;
                }
                if (this.f202g) {
                    z = true;
                }
            } else {
                z = true;
            }
            if (z) {
                byte[] bArrM55a = m55a(this.f197a.j, this.f197a.k);
                if (bArrM55a == null) {
                    b = -1;
                    break;
                }
                byte b2 = 4;
                if (bArrM55a[0] == 0) {
                    b2 = 3;
                }
                if (bArrM55a[1] == 0) {
                    b2 = (byte) (b2 - 1);
                }
                if (bArrM55a[2] == 0) {
                    b2 = (byte) (b2 - 1);
                }
                if (bArrM55a[3] == 0) {
                    b2 = (byte) (b2 - 1);
                }
                if (b2 != 2) {
                    if (b2 != 1) {
                        if (b2 == 0) {
                            b = -1;
                            break;
                        }
                        byte bNextInt = (byte) be.f312a.nextInt((byte) (b2 - 1));
                        byte b3 = 0;
                        byte b4 = 0;
                        while (true) {
                            byte b5 = b4;
                            if (b5 >= 4) {
                                b = -1;
                                break;
                            }
                            if (bArrM55a[b5] != 0 && b5 != c(this.f197a.g)) {
                                if (b3 == bNextInt) {
                                    b = b5;
                                    break;
                                }
                                b3 = (byte) (b3 + 1);
                            }
                            b4 = (byte) (b5 + 1);
                        }
                    } else {
                        byte b6 = 0;
                        while (true) {
                            byte b7 = b6;
                            if (b7 >= 4) {
                                b = -1;
                                break;
                            } else {
                                if (bArrM55a[b7] != 0) {
                                    b = b7;
                                    break;
                                }
                                b6 = (byte) (b7 + 1);
                            }
                        }
                    }
                } else {
                    byte bC = c(this.f197a.g);
                    if (bArrM55a[0] != 0 && bC != 0) {
                        b = 0;
                    } else if (bArrM55a[1] != 0 && 1 != bC) {
                        b = 1;
                    } else if (bArrM55a[2] == 0 || 2 == bC) {
                        b = (bArrM55a[3] == 0 || 3 == bC) ? (byte) -1 : (byte) 3;
                    } else {
                        b = 2;
                    }
                }
                this.f200f = b;
                if (this.f200f == -1) {
                    this.f200f = this.f197a.g;
                    g();
                    a(3);
                    return;
                } else if (this.f202g && this.f200f != this.f197a.g) {
                    this.f202g = false;
                }
            }
        }
        m50b(this.f200f);
    }

    private void j() {
        h();
        this.c = false;
        this.q = r;
    }

    private void k() {
        h();
        this.q = (byte) 0;
    }

    private void l() {
        this.f205h = false;
        this.q = v;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private void m58b(byte b, byte b2, byte b3) {
        this.q = w;
        this.h = b;
        this.i = b2;
        this.j = b3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    private void a(boolean z) {
        ag agVar;
        this.f226d = z;
        if (this.f197a.c == 1) {
            if (z) {
                agVar = f219b;
            } else {
                agVar = f218a;
            }
        } else if (z) {
            agVar = f218a;
        } else {
            agVar = f219b;
        }
        ag agVar2 = agVar;
        if (agVar == f218a) {
            this.f225c = f216a;
        } else if (agVar2 != f219b) {
            return;
        } else {
            this.f225c = f217b;
        }
        this.f223b = agVar2.a;
        this.f224c = agVar2.b;
        if (this.f226d) {
            this.c = be.f312a.nextInt(2) == 0;
        } else {
            this.c = false;
        }
        this.f227d = -1;
        this.q = x;
        this.f = true;
    }

    public static void d() {
        if (f216a == null) {
            f216a = new short[bi.f460c][bi.f461d];
        }
        if (f217b == null) {
            f217b = new short[bi.f460c][bi.f461d];
        }
        for (int i = 0; i < f216a.length; i++) {
            for (int i2 = 0; i2 < f216a[0].length; i2++) {
                f216a[i][i2] = 0;
                f217b[i][i2] = 0;
            }
        }
        if (bi.f409c != null) {
            for (int i3 = 0; i3 < bi.f409c.size(); i3++) {
                ag agVar = (ag) bi.f409c.elementAt(i3);
                if (agVar.c == 5) {
                    f218a = agVar;
                }
                if (agVar.c == 4) {
                    f219b = agVar;
                }
            }
        }
        if (f218a != null) {
            f228o = false;
            a(f216a, f218a.a, f218a.b);
            a(f216a, f218a.a, f218a.b);
            a(f216a, f218a.a, f218a.b);
            a(f216a, f218a.a, f218a.b);
        }
        if (f219b != null) {
            f228o = false;
            a(f217b, f219b.a, f219b.b);
            a(f217b, f219b.a, f219b.b);
            a(f217b, f219b.a, f219b.b);
            a(f217b, f219b.a, f219b.b);
        }
    }

    private static void a(short[][] sArr, int i, int i2) {
        f228o = !f228o;
        sArr[i][i2] = 1;
        byte b = bi.f460c;
        byte b2 = bi.f461d;
        if (f228o) {
            for (int i3 = b - 1; i3 >= 0; i3--) {
                for (int i4 = b2 - 1; i4 >= 0; i4--) {
                    if (sArr[i3][i4] > 0) {
                        short s2 = sArr[i3][i4];
                        if (i3 - 1 >= 0) {
                            int i5 = a(i3 - 1, i4) ? s2 + 1 : 0;
                            if (sArr[i3 - 1][i4] == 0 || i5 < sArr[i3 - 1][i4]) {
                                sArr[i3 - 1][i4] = (short) i5;
                            }
                        }
                        if (i4 - 1 >= 0) {
                            int i6 = a(i3, i4 - 1) ? s2 + 1 : 0;
                            if (sArr[i3][i4 - 1] == 0 || i6 < sArr[i3][i4 - 1]) {
                                sArr[i3][i4 - 1] = (short) i6;
                            }
                        }
                    }
                }
            }
            return;
        }
        byte b3 = 0;
        while (true) {
            byte b4 = b3;
            if (b4 >= b) {
                return;
            }
            byte b5 = 0;
            while (true) {
                byte b6 = b5;
                if (b6 < b2) {
                    if (sArr[b4][b6] > 0) {
                        short s3 = sArr[b4][b6];
                        if (b4 + 1 < b) {
                            int i7 = a(b4 + 1, b6) ? s3 + 1 : 0;
                            if (sArr[b4 + 1][b6] == 0 || i7 < sArr[b4 + 1][b6]) {
                                sArr[b4 + 1][b6] = (short) i7;
                            }
                        }
                        if (b6 + 1 < b2) {
                            int i8 = a((int) b4, b6 + 1) ? s3 + 1 : 0;
                            if (sArr[b4][b6 + 1] == 0 || i8 < sArr[b4][b6 + 1]) {
                                sArr[b4][b6 + 1] = (short) i8;
                            }
                        }
                    }
                    b5 = (byte) (b6 + 1);
                }
            }
            b3 = (byte) (b4 + 1);
        }
    }

    private static boolean d(byte b) {
        if (!bi.m93a(b)) {
            return false;
        }
        br brVar = b == 1 ? bi.f354b : bi.f353a;
        return brVar != null && brVar.f563a == null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final void m59a(byte b, byte b2, byte b3) {
        if (b == 0) {
            k();
        }
        if (b == 1) {
            j();
        }
        if (b == 2) {
            l();
        }
        if (b == 3) {
            m58b((byte) 3, b2, b3);
        }
    }

    private static void b(az azVar) {
        azVar.f167m = -1;
        azVar.f168n = -1;
        for (int i = 0; i < 14; i++) {
            azVar.f163a[i] = -1;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m60a(az azVar) {
        az azVar2;
        boolean z;
        if (azVar.f167m == -1) {
            azVar2 = azVar;
            z = true;
        } else {
            if (azVar.f168n == -1) {
                azVar2 = azVar;
            } else {
                azVar2 = azVar;
                if (be.f312a.nextInt(2) == 0) {
                    z = true;
                }
            }
            z = false;
        }
        a(azVar2, z);
    }

    public static void e() {
        for (int i = 1; i < 14; i++) {
            int[] iArr = f215a;
            int i2 = i;
            iArr[i2] = iArr[i2] + f215a[i - 1];
        }
    }

    private static void a(az azVar, boolean z) {
        int iNextInt;
        if (azVar == null) {
            return;
        }
        do {
            iNextInt = be.f312a.nextInt(14);
            if (iNextInt == 2 || iNextInt == 7 || iNextInt == 8) {
                if (be.f312a.nextInt(3) != 0) {
                }
            } else if (iNextInt == 9 || iNextInt == 10 || iNextInt == 11 || iNextInt == 13) {
                be.f312a.nextInt(6);
            }
        } while (bq.f[iNextInt] == 0);
        if (z) {
            azVar.f167m = iNextInt;
        } else {
            azVar.f168n = iNextInt;
        }
    }
}
