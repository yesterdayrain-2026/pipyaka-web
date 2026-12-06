/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.midlet.MIDlet
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bi
extends Canvas
implements ac,
Runnable {
    private long b;
    private long c;
    private static final byte[][] b;
    private long d;
    private long e;
    public static int a;
    private int l;
    private int m;
    public static int b;
    private int n;
    private int o;
    private boolean c;
    private boolean d;
    public int c;
    public byte a;
    public byte b;
    public int d;
    public boolean a;
    private int[] c;
    private int p;
    private String b;
    private long f;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private static boolean i;
    private int q;
    private int r;
    private long g;
    private long h;
    public static bi a;
    private int s;
    private Thread a;
    public static int e;
    public static boolean b;
    public bg a;
    public af a;
    private byte[] a;
    private ai a;
    private boolean j;
    private int t;
    private int u;
    private int v;
    private int w;
    private static int x;
    private static int[] d;
    private static int[] e;
    private static int y;
    private static int z;
    private static int A;
    private static int B;
    private int C;
    private int D;
    private boolean k;
    private int E;
    private byte n;
    private int F;
    private int G;
    private int[] f;
    public static br a;
    public static br b;
    public static long a;
    private static byte o;
    private static int H;
    private static long i;
    private static boolean l;
    private static k bl;
    private static k bm;
    public static k a;
    public static k b;
    public static k c;
    public static k d;
    public static k e;
    public static k f;
    public static k g;
    public static k h;
    public static k i;
    private static k bn;
    private static k bo;
    public static k j;
    public static k k;
    public static k l;
    public static k m;
    public static k n;
    public static k o;
    public static k p;
    public static k q;
    public static k r;
    public static k s;
    public static k t;
    public static k u;
    public static k v;
    public static k w;
    public static k x;
    public static k y;
    public static k z;
    public static k A;
    public static k B;
    public static k C;
    public static k D;
    public static k E;
    public static k F;
    public static k G;
    public static k H;
    public static k I;
    public static k J;
    public static k K;
    public static k L;
    public static k M;
    private static k bp;
    private static k bq;
    private static k br;
    private static k bs;
    private static k bt;
    public static k N;
    public static k O;
    public static k P;
    public static k Q;
    public static k R;
    public static k S;
    public static k T;
    public static k U;
    public static k V;
    public static k W;
    public static k X;
    public static k Y;
    public static k Z;
    public static k aa;
    public static k ab;
    public static k ac;
    private static k bu;
    private static k bv;
    private static k bw;
    public static k ad;
    public static k ae;
    public static k af;
    public static k ag;
    public static k ah;
    public static k ai;
    public static k aj;
    public static k ak;
    private static k bx;
    public static Image a;
    public static k al;
    public static k am;
    public static k an;
    public static k ao;
    public static k ap;
    public static k aq;
    public static k ar;
    public static k as;
    public static k at;
    public static k au;
    public static k av;
    public static k aw;
    public static k ax;
    private static k by;
    private static k[] a;
    public static k ay;
    private static k[] b;
    public static k az;
    public static k aA;
    public static k aB;
    public static k aC;
    public static k aD;
    public static k aE;
    public static k aF;
    public static k aG;
    public static k aH;
    public static k aI;
    public static k aJ;
    public static k aK;
    public static k aL;
    public static k aM;
    public static k aN;
    public static k aO;
    public static k aP;
    public static k aQ;
    public static k aR;
    public static k aS;
    public static k aT;
    public static k aU;
    public static k aV;
    public static k aW;
    public static k aX;
    public static k aY;
    public static k aZ;
    public static k ba;
    private static k bz;
    public static k bb;
    public static k bc;
    public static k bd;
    public static k be;
    public static k bf;
    public static k bg;
    private static k bA;
    private static int[] g;
    private static int[] h;
    public static int[] a;
    public static int[] b;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    private static k bB;
    private static k bC;
    public static k bh;
    public static k bi;
    public static k bj;
    public static k bk;
    private static k bD;
    private static Image b;
    private static Image c;
    public static az a;
    public static Vector a;
    public static Vector b;
    public static Vector c;
    public static Vector d;
    public static Vector e;
    public static Vector f;
    public static Vector g;
    public static Vector h;
    public static Vector i;
    public static Vector j;
    public static Vector k;
    public static Vector l;
    private static s a;
    public static at a;
    public static at b;
    public static at c;
    public static at d;
    public static at e;
    public static at f;
    public static at g;
    public static at h;
    public static at i;
    private byte p;
    private byte q;
    private byte r;
    private byte s;
    private byte t;
    private byte u;
    private byte v;
    private boolean m;
    private String c;
    private long j;
    private static byte w;
    private static byte x;
    private static byte y;
    private byte z;
    private byte A;
    private byte B;
    private static byte C;
    private static ax a;
    private static int I;
    private static int J;
    public static int j;
    public static int k;
    private static int K;
    private static int L;
    private static int M;
    private static int N;
    private static int O;
    private static int P;
    private static int Q;
    private static int R;
    public static String a;
    public static byte c;
    public static byte d;
    public static f[][] a;
    public static byte e;
    public static byte f;
    public static byte g;
    public static byte h;
    public static byte i;
    public static byte j;
    public static byte k;
    public static byte l;
    private static byte D;
    public static byte[][] a;
    private static int S;
    private String d;
    private long k;
    public byte m;
    private boolean n;
    private int T;
    private int U;
    private int V;
    private int W;
    private byte E;
    private String e;
    private static String[] _BB;
    private static byte[] data;
    private int _CC = 0;
    private int _a;
    private long _b;
    private static long _c;
    private static MIDlet _d;
    private Image _e;
    private byte _f = (byte)2;
    private final byte[] _g = new byte[256];
    private int _h;
    private int _i;
    private int _j;
    private int _k;
    private int _l;
    private int _m;
    private int _n;
    private long _o;
    private int _p;
    private byte[] _q;
    private int[] _r;
    private static int _s;
    private static int _DD0;
    private static long _DD1;
    private static int _DD2;
    private static long _DD3;
    private static int _DD4;
    private static long _DD5;
    private static int _DD6;
    private static long _DD7;
    private static int _DD8;
    private static long _DD9;
    private static int _DD10;
    private static long _DD11;
    private static int _DD12;
    private static long _DD13;
    private static int _DD14;
    private static long _DD15;
    private static int _DD16;
    private static long _DD17;
    private static int _DD18;
    private static long _DD19;

    public bi() {
        this.b = 0L;
        this.c = 0L;
        this.d = false;
        this.c = -1;
        this.c = new int[4];
        this.f = 0L;
        this.q = 0;
        this.r = 0;
        this.h = -1L;
        this.t = be.a.nextInt(200) + 100;
        this.u = 0;
        this.v = 0;
        this.w = -1;
        this.f = new int[]{0, 0};
        this.c = "";
        this.z = (byte)20;
        this.A = (byte)90;
        this.B = (byte)15;
        this.d = "";
        this.e = "-";
        a = this;
        bi bi2 = this;
        this.d = 0L;
        bi2.e = 0L;
        a = 0;
        bi2.l = 0;
        bi2.m = 0;
        b = 0;
        bi2.n = 0;
        bi2.o = 25;
        bi2.c = false;
    }

    public final boolean b() {
        return be.d || this.e || this.f || this.g;
    }

    public final void a(boolean bl2, boolean bl3) {
        String cfr_ignored_0 = "gp start " + bl2 + "," + bl3;
        String cfr_ignored_1 = "" + this.e + "," + this.f + "," + this.g;
        this.d();
        if (bl2) {
            this.s = 0;
            this.a = new Thread(this);
            this.a.start();
            return;
        }
        this.e = false;
        if (!this.b()) {
            if (b) {
                this.a.g();
                return;
            }
            if (!bi.c()) {
                this.a.e();
            }
        }
    }

    public final void a() {
        if (!bi.c() && a != null) {
            l.c(a);
        }
        System.gc();
        if (a != null) {
            a.c();
        }
        if (!this.b()) {
            if (b) {
                this.a.f();
            } else if (!bi.c()) {
                this.a.d();
            }
        }
        this.e = true;
        this.d();
    }

    private static void e(int n2) {
        try {
            Thread.yield();
            Thread.sleep(50L);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void b() {
        int n2;
        this.s = 1;
        this.a = null;
        this.a = null;
        a = null;
        this.a = null;
        bD = null;
        b = null;
        c = null;
        bl = null;
        bm = null;
        bg = null;
        aH = null;
        aG = null;
        aI = null;
        b = null;
        aE = null;
        aD = null;
        aB = null;
        a = null;
        bk = null;
        bj = null;
        bi = null;
        f = null;
        e = null;
        d = null;
        bf = null;
        aX = null;
        aV = null;
        bh = null;
        aM = null;
        g = null;
        aL = null;
        aK = null;
        be = null;
        bd = null;
        aZ = null;
        aY = null;
        aP = null;
        aO = null;
        aW = null;
        i = null;
        h = null;
        aF = null;
        aJ = null;
        bo = null;
        bn = null;
        z = null;
        y = null;
        x = null;
        w = null;
        v = null;
        u = null;
        t = null;
        s = null;
        r = null;
        q = null;
        p = null;
        o = null;
        n = null;
        m = null;
        l = null;
        k = null;
        j = null;
        D = null;
        C = null;
        B = null;
        A = null;
        I = null;
        H = null;
        G = null;
        F = null;
        E = null;
        K = null;
        aN = null;
        J = null;
        M = null;
        L = null;
        bs = null;
        br = null;
        bq = null;
        bp = null;
        bt = null;
        T = null;
        S = null;
        R = null;
        Q = null;
        P = null;
        O = null;
        N = null;
        aC = null;
        c = null;
        U = null;
        W = null;
        V = null;
        Z = null;
        Y = null;
        X = null;
        bB = null;
        bC = null;
        bz = null;
        aa = null;
        bw = null;
        bv = null;
        bu = null;
        ac = null;
        ab = null;
        aQ = null;
        ad = null;
        az = null;
        aA = null;
        af = null;
        ae = null;
        ah = null;
        ag = null;
        ai = null;
        bx = null;
        ak = null;
        a = null;
        aj = null;
        aU = null;
        aT = null;
        aS = null;
        aR = null;
        ao = null;
        an = null;
        am = null;
        al = null;
        as = null;
        ar = null;
        aq = null;
        ap = null;
        au = null;
        at = null;
        ax = null;
        aw = null;
        av = null;
        bc = null;
        bb = null;
        ba = null;
        ay = null;
        try {
            for (n2 = 0; n2 < 3; ++n2) {
                bi.a[n2] = null;
            }
        }
        catch (Exception exception) {}
        a = null;
        by = null;
        try {
            for (n2 = 0; n2 < 3; ++n2) {
                bi.b[n2] = null;
            }
        }
        catch (Exception exception) {}
        b = null;
        if (a != null) {
            s.a();
            a = null;
        }
        a = null;
        a = null;
        b = null;
        c = null;
        d = null;
        e = null;
        f = null;
        g = null;
        h = null;
        i = null;
        j = null;
        k = null;
        l = null;
        h = null;
        i = null;
        g = null;
        f = null;
        e = null;
        d = null;
        c = null;
        b = null;
        a = null;
        b = null;
        a = null;
        this.c = null;
        a = null;
        a = null;
        a = null;
        br.a = null;
        az.a = null;
        bq.a = null;
        b.b = null;
        b.a = null;
        be.a = null;
        az.c = 0;
        if (a != null) {
            bi.a.d = 0;
        }
        w.a = 0L;
        w.b = true;
        w.a = 3;
        w.b = 0;
        w.c = -1;
    }

    private static void a(int n2, int n3, ax ax2) {
        if (ax2 != null) {
            a = ax2;
            ax ax3 = ax2;
            M = ax3.f / 10;
            ax3 = ax2;
            N = ax3.g / 10;
            if (a instanceof az) {
                switch (((az)bi.a).g) {
                    case 0: {
                        N += be.d / 4;
                        break;
                    }
                    case 1: {
                        M -= be.c / 4;
                        break;
                    }
                    case 2: {
                        N -= be.d / 4;
                        break;
                    }
                    case 3: {
                        M += be.c / 4;
                    }
                }
                if (C == 0) {
                    long l2 = a % 2L - 0L;
                    int cfr_ignored_1 = l2 == 0L ? 0 : (l2 < 0L ? -1 : 1);
                    K = M;
                    L = N;
                    K -= be.c / 2;
                    L -= be.d / 2;
                } else {
                    K = M;
                    L = N;
                }
            } else {
                K = M;
                L = N;
            }
        } else {
            K = n2 - be.c / 2;
            L = n3 - be.d / 2;
        }
        if (K < 0) {
            K = 0;
        }
        if (K + be.c > c * 30) {
            K = c * 30 - be.c;
        }
        if (L < 0) {
            L = 0;
        }
        if (L + be.d > d * 30) {
            L = d * 30 - be.d;
        }
    }

    public final void c() {
        a = new Vector();
        new Vector();
        b = new Vector();
        c = new Vector();
        d = new Vector();
        e = new Vector();
        f = new Vector();
        g = new Vector();
        h = new Vector();
        i = new Vector();
        j = new Vector();
        k = new Vector();
        l = new Vector();
        a = new f[c][d];
        a = new byte[c][d];
        for (int i2 = 0; i2 < c; ++i2) {
            for (int i3 = 0; i3 < d; ++i3) {
                bi.a[i2][i3] = new f(this);
                bi.a[i2][i3] = 0;
            }
        }
    }

    public final boolean a(c c2, boolean n2) {
        if (a != null) {
            if (n2 == 0 && !c2.b()) {
                return false;
            }
            if (this.V != 0 && be.Z != 0 && c2.b != -1) {
                n2 = 0;
                if (c2.b == be.ac) {
                    n2 = c2.b;
                }
                if (c2.b == be.ad) {
                    n2 = c2.b;
                }
                if (c2.b == be.ae) {
                    n2 = c2.b;
                }
                if (n2 != 0) {
                    int n3 = this.V * 100 / be.Z;
                    n2 -= n2 * n3 / 100;
                    if (n3 > 120) {
                        if (n2 < 3) {
                            n2 = 3;
                        }
                    } else if (n2 < 15) {
                        n2 = 15;
                    }
                    c2.b = n2;
                }
            }
            c c3 = c2;
            n2 = (byte)(((ax)c3).f / 10 / 30);
            c3 = c2;
            byte by = (byte)(((ax)c3).g / 10 / 30);
            if (ax.a((byte)n2, by)) {
                f f2;
                if (bi.a[n2][by].a == null) {
                    f2 = a[n2][by];
                    a[n2][by].a = new c[be.ab];
                } else {
                    f2 = a[n2][by];
                    if (f2.a != null) {
                        byte by2;
                        byte by3 = (byte)f2.a.length;
                        byte by4 = 1;
                        for (by2 = 0; by2 < by3; by2 = (byte)(by2 + 1)) {
                            if (f2.a[by2] == null) continue;
                            by4 = 0;
                            break;
                        }
                        if (by4 == 0) {
                            for (by4 = 0; by4 < by3; by4 = (byte)(by4 + 1)) {
                                if (f2.a[by4] != null) continue;
                                for (by2 = by4; by2 < by3 - 1; by2 = (byte)(by2 + 1)) {
                                    f2.a[by2] = f2.a[by2 + 1];
                                }
                                f2.a[by3 - 1] = null;
                            }
                        }
                    }
                }
                for (int n4 = 0; n4 < bi.a[n2][by].a.length; n4 = (int)((byte)(n4 + 1))) {
                    if (bi.a[n2][by].a[n4] != null) continue;
                    bi.a[n2][by].a[n4] = c2;
                    return true;
                }
            }
        }
        return false;
    }

    public static void a(ax ax2, boolean bl2) {
        if (ax2 != null) {
            boolean bl3 = true;
            if (ax2 instanceof az && ((az)ax2).g()) {
                bl3 = false;
            }
            if (bl3) {
                C = 0;
                a = ax2;
                return;
            }
        }
        C = x;
        if (bl2) {
            C = y;
        }
        I = j + be.c / 2;
        J = k + be.d / 2;
        a = null;
    }

    public static void a(int n2, int n3) {
        if (n3 < 5) {
            n3 = 5;
        }
        int n4 = n2;
        if (n2 < 0) {
            n4 = Math.abs(n2);
        }
        if (n4 == 0) {
            return;
        }
        O = be.a.nextInt(n4) - be.a.nextInt(n4);
        P = be.a.nextInt(n4) - be.a.nextInt(n4);
        Q = n4;
        R = n3;
    }

    public final void d() {
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.m = false;
    }

    private void a(Graphics graphics, byte by, byte by2, byte by3) {
        if (bp == null) {
            return;
        }
        int n2 = 0;
        int n3 = 0;
        switch (by3) {
            case 0: {
                n3 = this.B - 30;
                break;
            }
            case 1: {
                n2 = -this.B + 30;
                break;
            }
            case 2: {
                n3 = -this.B + 30;
                break;
            }
            case 3: {
                n2 = this.B - 30;
            }
        }
        bi.bp.a = by3;
        bp.a(by * 30 - j + n2, by2 * 30 - k + n3);
        bp.a(graphics);
    }

    private static void a(Graphics graphics, aq object) {
        if (((aq)object).b > 0) {
            int n2 = 0;
            int n3 = 12;
            int n4 = 0;
            if (be.l) {
                n3 -= 3;
            } else {
                if (((aq)object).a == 0) {
                    n3 += 5;
                }
                if (((aq)object).b - 1 == 7 || ((aq)object).b - 1 == 8) {
                    if (((aq)object).b - 1 == 7) {
                        --n2;
                    }
                    n3 -= 12;
                    if (((aq)object).a != 0) {
                        n3 -= 5;
                    }
                }
                if (((aq)object).b - 1 == 0) {
                    n3 += 5;
                }
                if (bn != null && ((aq)object).b - 1 < 7) {
                    n4 = 4;
                    if (ax.a(((aq)object).a(), ((aq)object).b(), bi.bn.c, bi.bn.d)) {
                        bn.a(((aq)object).a() - bi.bn.c / 2 - j, ((aq)object).b() - bi.bn.d / 2 - k);
                        bn.a(graphics);
                    }
                }
            }
            if (ax.a(((aq)object).a() + n2, ((aq)object).b() - ((aq)object).a.d + n3, bi.bo.c, bi.bo.d)) {
                int n5 = ((aq)object).b - 1;
                n3 = ((aq)object).b() - ((aq)object).a.d + n3;
                n2 = ((aq)object).a() + n2;
                object = bo;
                int n6 = be.c / 2 - (n2 - j);
                int n7 = be.d / 2 - (n3 - k);
                n6 = n6 * n4 * 3 / (be.c / 2);
                n7 = n7 * n4 * 3 / (be.d / 2);
                ((k)object).a = n5;
                ((k)object).a(n2 - n6 - ((k)object).c / 2 - j, n3 - n7 - ((k)object).d / 2 - k);
                ((k)object).a(graphics);
            }
        }
    }

    private void h() {
        int n2;
        if (a == null) {
            return;
        }
        int n3 = a.size();
        if (be.a()) {
            ++n3;
        }
        A = be.c / l.e;
        int n4 = 0;
        for (n2 = 0; n2 < a.size(); ++n2) {
            int n5;
            Object object = (az)a.elementAt(n2);
            if (object == null || (object = ((az)object).b) == null || ((String)object).equals("") || (n5 = be.a.a((String)object)) <= n4) continue;
            n4 = n5;
        }
        n2 = n4 / l.e + 1;
        if (be.a()) {
            ++n2;
        }
        if (n2 * l.e < n4) {
            ++n2;
        }
        if (A > n2 + 3) {
            A = n2 + 3;
        }
        y = (be.c - l.e * A) / 2;
        B = be.d / l.f;
        if (B > n3 + 1) {
            B = n3 + 1;
        }
        if ((z = (be.d - l.f * B) / 2) == 0) {
            --B;
            z += l.f / 2;
        }
        this.D = B < n3 + 1 ? (n3 - B + 1) * l.f : 0;
        this.C = 0;
    }

    private void i() {
        if (!this.j) {
            return;
        }
        this.j = true;
        this.n = (byte)-1;
        if (this.G == 0) {
            this.G = 1;
        }
    }

    private void j() {
        this.C = 0;
        this.k = false;
        this.E = 40;
        this.n = 1;
        this.G = this.F;
    }

    private void b(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        int n5 = z;
        for (int i2 = 1; i2 <= B; ++i2) {
            n4 = y;
            for (n3 = 1; n3 <= A; ++n3) {
                n2 = n3 == 1 ? 0 : (n3 == A ? l.e << 1 : l.e);
                int n6 = i2 == 1 ? 0 : (i2 == B ? l.f << 1 : l.f);
                graphics.drawRegion(l.a, n2, n6, l.e, l.f, 0, n4, n5 + this.G, 0);
                n4 += l.e;
            }
            n5 += l.f;
        }
        n4 = y + 12;
        n2 = (l.f - be.a.a()) / 2;
        graphics.setClip(0, this.G + z + l.f / 2, be.c, l.f * (B - 1));
        for (n3 = 0; n3 < a.size(); ++n3) {
            az az2 = (az)a.elementAt(n3);
            if (az2 == null) continue;
            n5 = this.G + z + l.f * az2.b + n2 - this.C - l.f / 2;
            if (be.a()) {
                n5 += l.f;
            }
            String string = az2.a() + az2.b;
            if (bi.a() == 2) {
                if (a != null && bi.a.a == az2) {
                    string = string + "^16~";
                }
                if (b != null && bi.b.a == az2) {
                    string = string + "^18~";
                }
            }
            be.a.a(graphics, string, n4 - 5, n5, -1, 0);
            be.a.a(graphics, "" + az2.a, be.c - n4, n5, -1, 1);
        }
        if (be.a()) {
            n5 = this.G + z + l.f + n2 - this.C - l.f / 2;
            graphics.setColor(0xFFFFFF);
            graphics.drawLine(n4, n5 + l.f - 4, be.c - n4, n5 + l.f - 4);
            be.a.a(graphics, "^7~" + this.f[0], n4 - 5, n5, -1, 0);
            be.a.a(graphics, "^2~" + this.f[1], be.c - n4, n5, -1, 1);
        }
        graphics.setClip(0, 0, be.c, be.d);
    }

    private void a(byte by, byte by2, byte by3, boolean bl2) {
        if (by != -1) {
            az az2 = az.a(by);
            if (az2 != null) {
                if (bl2) {
                    az2.a += 5;
                } else {
                    ++az2.a;
                    if (be.a == 1) {
                        byte by4 = az2.c;
                        this.f[by4] = this.f[by4] + 1;
                    }
                    az az3 = az.a(by2);
                    this.a.a(az2.a() + az2.a + " (" + az2.a + ")" + bq.a((int)by3) + az3.a() + az3.a);
                }
                if (az2.b == 1) {
                    return;
                }
                by3 = 1;
                while (by3 != 0) {
                    by3 = 0;
                    for (by2 = 0; by2 < a.size(); by2 = (byte)(by2 + 1)) {
                        az az4 = (az)a.elementAt(by2);
                        if (az4 == null || az2.a <= az4.a || az2.b <= az4.b) continue;
                        by3 = (byte)az4.b;
                        az4.b = az2.b;
                        az2.b = by3;
                        by3 = 1;
                    }
                }
            }
            return;
        }
        az az5 = az.a(by2);
        if (az5 != null) {
            this.a.a(az5.a() + az5.a + "^9~");
        }
    }

    public static boolean c() {
        return e == 0;
    }

    public static byte a() {
        if (bi.c()) {
            return 1;
        }
        return be.a;
    }

    public static void e() {
        if (a != null) {
            for (byte by = 0; by < c; by = (byte)(by + 1)) {
                for (byte by2 = 0; by2 < d; by2 = (byte)(by2 + 1)) {
                    bi.a[by][by2] = bi.a[by][by2].a != null || by == 0 || by2 == 0 || by == c - 1 || by2 == d - 1 ? (byte)0 : (bi.a[by][by2].b > 0 && bi.a[by][by2].b <= 16 ? be.k : be.j);
                }
            }
        }
    }

    public static void a(byte by) {
        if (c != null) {
            for (int i2 = 0; i2 < c.size(); ++i2) {
                ag ag2 = (ag)c.elementAt(i2);
                if ((by != 0 || ag2.c != 4) && (by != 1 || ag2.c != 5)) continue;
                if (by == 0) {
                    a.a(ag2.a, ag2.b);
                    continue;
                }
                b.a(ag2.a, ag2.b);
            }
        }
    }

    public static boolean a(byte by) {
        if (c != null) {
            for (int i2 = 0; i2 < c.size(); ++i2) {
                ag ag2 = (ag)c.elementAt(i2);
                if ((by != 0 || ag2.c != 4) && (by != 1 || ag2.c != 5) || !(by == 0 ? bi.a.j == ag2.a && bi.a.k == ag2.b : bi.b.j == ag2.a && bi.b.k == ag2.b)) continue;
                return true;
            }
        }
        return false;
    }

    public static byte a(az az2) {
        if (a != null && b != null) {
            if (bi.a.a == az2) {
                return 0;
            }
            if (bi.b.a == az2) {
                return 1;
            }
        }
        return -1;
    }

    public final void a(byte by, byte by2, byte by3, byte by4, byte by5, byte by6) {
        br br2 = by == 0 ? a : b;
        Object object = az.a(by3);
        String cfr_ignored_0 = "" + by + "," + by2 + "," + by3 + "," + by4 + "," + by5 + "," + by6;
        if (br2 != null) {
            if (by2 == 0) {
                br2.b();
            }
            if (by2 == 1) {
                br2.a = null;
                br2.a(by4, by5);
            }
            if (object != null && by2 == 2) {
                br2.a = object;
            }
            if (object != null && by6 != 0) {
                if (by6 == 1) {
                    if (by == 0) {
                        this.a.a(((az)object).a() + ((az)object).a + " (" + ((az)object).a + ")" + "^16~");
                    } else {
                        this.a.a(((az)object).a() + ((az)object).a + " (" + ((az)object).a + ")" + "^18~");
                    }
                } else if (by6 == 2) {
                    byte by7 = ((az)object).c;
                    this.f[by7] = this.f[by7] + 1;
                    this.a(((az)object).b, (byte)0, (byte)0, true);
                    this.a.a(((az)object).a() + ((az)object).a + " (" + ((az)object).a + ")" + "^20~");
                    if (c != null) {
                        for (int i2 = 0; i2 < c.size(); ++i2) {
                            object = (ag)c.elementAt(i2);
                            if ((br2.b != 0 || ((ag)object).c != 5) && (br2.b != 1 || ((ag)object).c != 4)) continue;
                            new ba(Y, ((ag)object).a * 30 + 15, ((ag)object).b * 30 + 15, 11, true, 0);
                            break;
                        }
                    }
                } else if (by6 == 3) {
                    if (((az)object).c == 0) {
                        this.a.a(((az)object).a() + ((az)object).a + " (" + ((az)object).a + ")" + "^17~");
                    } else {
                        this.a.a(((az)object).a() + ((az)object).a + " (" + ((az)object).a + ")" + "^19~");
                    }
                }
            }
        }
        if (b) {
            byte by8 = by6;
            by6 = by5;
            by5 = by4;
            by4 = by3;
            by3 = by2;
            by2 = by;
            bi bi2 = this;
            byte[] byArray = new byte[7];
            object = byArray;
            byArray[0] = 20;
            object[1] = by2;
            object[2] = by3;
            object[3] = by4;
            object[4] = by5;
            object[5] = by6;
            object[6] = by8;
            bi2.b((byte[])object);
        }
    }

    public static byte a(byte by, byte by2) {
        if (a != null && ax.a(by, by2)) {
            if (bi.a[by][by2].b == 0) {
                return 0;
            }
            if (bi.a[by][by2].b > 0 && bi.a[by][by2].b <= 16) {
                return 3;
            }
        }
        return 0;
    }

    public static byte[] a(byte by, byte by2, byte by3, byte by4) {
        byte by5 = by;
        byte by6 = by2;
        switch (by3) {
            case 0: {
                by6 = (byte)(by2 + by4);
                break;
            }
            case 1: {
                by5 = (byte)(by - by4);
                break;
            }
            case 2: {
                by6 = (byte)(by2 - by4);
                break;
            }
            case 3: {
                by5 = (byte)(by + by4);
            }
        }
        return new byte[]{by5, by6};
    }

    public final void a(byte[] byArray) {
        this.a.a(byArray);
    }

    public final void a(long l2) {
        this.k = l2;
    }

    public final boolean a() {
        return b;
    }

    public final boolean b(byte by) {
        bi bi2 = this;
        if (b && by > 1) {
            return by <= this.a.a() + 1;
        }
        return false;
    }

    public final boolean c(byte by) {
        bi bi2 = this;
        if (b) {
            if (by == 1) {
                return true;
            }
            if (this.b(by)) {
                return true;
            }
        }
        return false;
    }

    public final void a(int n2) {
        if (be.d) {
            String cfr_ignored_0 = "serv=" + n2;
        }
        if (n2 == 2) {
            bi.a(null, false);
            this.j = true;
            this.j();
            this.g = true;
            if (a != null) {
                l.c(a);
                return;
            }
        } else if (n2 == 0) {
            this.f = true;
            if (a != null) {
                l.c(a);
                return;
            }
        } else if (n2 == 1) {
            this.f = false;
        }
    }

    public final void a(String string) {
        this.e = this.e + string;
    }

    public final void a(byte by, String object) {
        int n2;
        bi.e();
        be.b += 3;
        this.a = new ai();
        ++be.b;
        String cfr_ignored_0 = "starting level " + be.W;
        this.b((String)object);
        if (b && be.a == 2) {
            b.d();
        }
        bi.m();
        ++be.b;
        if (b) {
            int n3 = this.a.a() + 1;
            n2 = be.T;
            this.a.a((String)object, n3 += n2, az.a(n3), be.a, false, be.c);
            object = az.a((byte)1);
            ((az)object).a(be.g);
            int n4 = 0;
            for (n2 = n3 - n2; n2 < n3; ++n2) {
                az az2 = (az)a.elementAt(n2);
                if (be.f == 0) {
                    n4 = 1 + be.a.nextInt(10);
                } else if (be.f == 1) {
                    n4 = 1 + be.a.nextInt(3);
                } else if (be.f == 2) {
                    n4 = 1 + be.a.nextInt(3) + 3;
                } else if (be.f == 3) {
                    n4 = 1 + be.a.nextInt(4) + 6;
                }
                az2.a = new b(az2, (byte)n4);
                this.a((int)az2.b, az2.a);
            }
            this.a(1, be.g);
        } else if (bi.c()) {
            new az(0, 0);
        } else {
            az.a(this.a);
            this.a.b(this.a.length / 3);
        }
        be.b += 5;
        C = 0;
        a = az.a(by);
        if (bi.c()) {
            a.a(be.b, be.c, be.d);
        } else {
            a.a(be.e, be.f, be.g);
        }
        bi.b(true);
        bi.b(false);
        if (!bi.c()) {
            this.a(by, a);
        }
        bi.a(a, false);
        if (a == null) {
            j = I = c * 30 / 2 - be.c / 2;
            k = J = d * 30 / 2 - be.d / 2;
            if (bi.c()) {
                for (n2 = 0; n2 < k.size(); ++n2) {
                    o o2 = (o)k.elementAt(n2);
                    if (o2 == null || !o2.b) continue;
                    j = I = o2.a * 30 + 15;
                    k = J = o2.b * 30 + 15;
                    break;
                }
            }
        } else {
            ax ax2 = a;
            j = I = ax2.f / 10 - be.c / 2;
            ax2 = a;
            k = J = ax2.g / 10 - be.d / 2;
        }
        be.b += 2;
        this.h();
        ++be.b;
        this.G = this.F = be.d - z;
        this.n = 1;
        this.j = true;
        if (this.a != null) {
            String cfr_ignored_1 = "loading done " + this.a.isAlive();
        }
        if (bi.d()) {
            if (a == null) {
                a = new s(null);
                a.a(50);
            } else {
                s.a();
                a = new s(null);
                a.a(50);
            }
            x = (c - 2) * (d - 2) / 100;
            for (int i2 = 0; i2 < x; ++i2) {
                n2 = be.a(0, 3);
                n n5 = new n(b[n2]);
                n.a.addElement(n5);
            }
            a.run();
        }
        be.d = false;
        String cfr_ignored_2 = "loaded = " + be.b;
        be.b = 0;
    }

    private static boolean d() {
        return be.g && e == 0 && !be.l;
    }

    public static void a(boolean bl2) {
        be.d = true;
        int n2 = 0;
        if (bl2) {
            if ((be.e = (byte)(be.e + 1)) > be.d) {
                be.d = be.e;
                l.j();
            }
            if (!be.a(be.e)) {
                be.e = (byte)(be.e - 1);
                n2 = 1;
            }
            l.b(a);
        } else {
            n2 = 2;
        }
        be.a.f(n2);
    }

    public final int a(byte[] byArray) {
        if (byArray == null) {
            return 0;
        }
        if (byArray.length < 2) {
            return 0;
        }
        if (byArray[0] == 3 || byArray[0] == 4 || byArray[0] == 5 || byArray[0] == 15 || byArray[0] == 2 || byArray[0] == 8) {
            return byArray[1];
        }
        return 0;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive exception aggregation
     */
    public final boolean a(byte[] object, boolean bl2) {
        block116: {
            try {
                if (be.d && object[0] != 1) {
                    return false;
                }
                ++this.T;
                this.E = object[0];
                if (object[0] == 1) {
                    if (this.a.a == 6) {
                        return true;
                    }
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[])object);
                    byteArrayInputStream.read();
                    be.a = (byte)byteArrayInputStream.read();
                    byteArrayInputStream.read();
                    be.c = (byte)byteArrayInputStream.read() == 1;
                    byte by = (byte)byteArrayInputStream.read();
                    this.a.c(by);
                    int n2 = byteArrayInputStream.read();
                    byte[] byArray = new byte[n2];
                    byteArrayInputStream.read(byArray);
                    a = new String(byArray);
                    n2 = byteArrayInputStream.read();
                    byArray = new byte[n2 * 3];
                    byteArrayInputStream.read(byArray);
                    this.a = byArray;
                    this.a((int)by, be.g);
                    be.a.a((int)by, true);
                    this.a.a = 6;
                    return true;
                }
                if (object[0] == 13) {
                    az az2;
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[])object);
                    byteArrayInputStream.read();
                    byte by = (byte)byteArrayInputStream.read();
                    int n3 = byteArrayInputStream.read();
                    byte[] byArray = new byte[n3];
                    byteArrayInputStream.read(byArray);
                    String string = new String(byArray);
                    if (b) {
                        az2 = az.a(by);
                        if (az2 != null) {
                            az2.a(string);
                        }
                        int n4 = 0;
                        for (int i2 = 0; i2 < a.size(); ++i2) {
                            void var1_5;
                            az2 = (az)a.elementAt(i2);
                            if (az2 == null) continue;
                            if (n4 == 0) {
                                String string2 = string;
                            } else {
                                String string3 = string + "_" + n4;
                            }
                            if (!var1_5.equals(az2.a)) continue;
                            ++n4;
                        }
                        if (n4 > 0) {
                            string = string + "_" + n4;
                        }
                    }
                    if ((az2 = az.a(by)) != null) {
                        az2.a(string);
                        if (b) {
                            this.a((int)by, string);
                        }
                        this.h();
                        return true;
                    }
                    return false;
                }
                if (object[0] == 9) {
                    az az3 = az.a(object[1]);
                    if (az3 == null) {
                        return false;
                    }
                    byte by = object[2];
                    byte by2 = object[3];
                    byte by3 = object[4];
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[])object);
                    byte[] byArray = new byte[5];
                    byteArrayInputStream.read(byArray);
                    byArray = new byte[by * 4];
                    byteArrayInputStream.read(byArray);
                    az3.a = be.a(byArray);
                    byArray = new byte[by3 * 4];
                    byteArrayInputStream.read(byArray);
                    az3.c = be.a(byArray);
                    byArray = new byte[by2 * 4];
                    byteArrayInputStream.read(byArray);
                    az3.d = be.a(byArray);
                    az3.p += az3.d() - az3.o;
                    az3.o = az3.d();
                    if (b) {
                        this.a.a((byte[])object, object[1]);
                    }
                    return true;
                }
                if (object[0] == 2) {
                    az az4 = az.a(object[1]);
                    if (az4 != null) {
                        az4.a(object[2], object[3], true);
                        if (object[1] == bi.a.b) {
                            bi.a(a, false);
                        }
                        az4.a = true;
                    }
                    break block116;
                }
                if (object[0] == 10) {
                    az az5 = az.a(object[1]);
                    if (az5 != null) {
                        az5.n = false;
                    }
                    return true;
                }
                if (object[0] == 4) {
                    az az6 = az.a(object[1]);
                    if (az6 != null) {
                        if (az6.n) {
                            return true;
                        }
                        if (!az6.a) {
                            return true;
                        }
                        if (object[4] == az6.j && object[5] == az6.k) {
                            if (!az6.a(object[2], object[3] == 1)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                        if (b) {
                            this.a.a((byte[])object, object[1]);
                        }
                    }
                    return true;
                }
                if (object[0] == 3) {
                    if (a != null && bi.a.b == object[1]) {
                        return true;
                    }
                    az az7 = az.a(object[1]);
                    if (az7 != null) {
                        if (az7.n) {
                            return true;
                        }
                        if (!az7.a) {
                            return true;
                        }
                        boolean bl3 = bi.a(az7.g, az7.j ? 1 : 0, az7.k, object[2], object[3]);
                        if (!(az7.j == object[2] && az7.k == object[3] || bl3)) {
                            return false;
                        }
                        az7.d();
                        az7.a(object[2], object[3]);
                        if (b) {
                            this.a.a((byte[])object, object[1]);
                        }
                    }
                    return true;
                }
                if (object[0] == 5) {
                    if (a != null && bi.a.b == object[1]) {
                        return true;
                    }
                    az az8 = az.a(object[1]);
                    if (az8 != null) {
                        if (az8.n) {
                            return true;
                        }
                        if (!az8.a) {
                            return true;
                        }
                        boolean bl4 = az8.j == object[2] && az8.k == object[3];
                        if (!bl4) {
                            bl4 = bi.a(az8.g, az8.j ? 1 : 0, az8.k, object[2], object[3]);
                        }
                        if (!bl4) {
                            return false;
                        }
                        byte[] byArray = null;
                        if (object[5] != 0) {
                            byArray = new byte[object[5]];
                            for (byte by = 0; by < object[5]; by = (byte)(by + 1)) {
                                byArray[by] = object[by + 6];
                            }
                        }
                        az8.a(object[4], true, object[2], object[3], byArray);
                        if (b) {
                            this.a.a((byte[])object, object[1]);
                        }
                    }
                    return true;
                }
                if (object[0] == 6) {
                    az az9 = az.a(object[1]);
                    if (az9 != null) {
                        az9.a(be.a(object[2], object[3], object[4], object[5]), -1, -1, object[6] == 1, object[7] == 1);
                    }
                    return true;
                }
                if (object[0] == 7) {
                    az az10 = az.a(object[1]);
                    if (az10 != null) {
                        az10.a(be.a(object[2], object[3], object[4], object[5]), be.a(object[6], object[7], object[8], object[9]));
                        this.a(object[10], object[1], object[11], false);
                        az10.a((byte)-1, (byte)-1, object[12] == 1, object[13] == 1);
                        az10.a = false;
                    }
                    return true;
                }
                if (object[0] == 8) {
                    az az11 = az.a(object[1]);
                    if (az11 != null) {
                        if (!az11.a) {
                            return true;
                        }
                        az11.a(object[2], object[3], object[4], object[5], object[6] == 1, object[7] == 1, object[8] == 1, object[9], object[10], object[11], object[12]);
                    }
                    return true;
                }
                if (object[0] == 101) {
                    az az12 = az.a(object[1]);
                    if (az12 != null) {
                        az12.b();
                    }
                    break block116;
                }
                if (object[0] == 11) {
                    az az13 = az.a(object[1]);
                    if (az13 != null) {
                        az13.a(true, object[2], object[3], object[4] == 1, object[5] == 1);
                    }
                    return true;
                }
                if (object[0] == 12) {
                    if (ax.a(object[1], object[2]) && bi.a[object[1]][object[2]].a != null) {
                        bi.a[object[1]][object[2]].a.b(be.a(object[3], object[4], object[5], object[6]));
                    }
                    return true;
                }
                if (object[0] == 14) {
                    if (object[1] == 0) {
                        this.b(object[2]);
                    } else {
                        String cfr_ignored_0 = "Req" + object[1] + " to " + object[2];
                        this.a(object[1], object[2], (byte)0);
                    }
                    return true;
                }
                if (object[0] == 15) {
                    String cfr_ignored_1 = "R" + object[1];
                    if (object[1] == 0) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[])object);
                        byte[] byArray = new byte[1];
                        byte[] byArray2 = new byte[4];
                        byte[] byArray3 = new byte[5];
                        try {
                            int n5;
                            int n6;
                            Object object2;
                            int n7;
                            byteArrayInputStream.read();
                            byteArrayInputStream.read();
                            byteArrayInputStream.read(byArray2);
                            int n8 = be.a(byArray2);
                            if (i != null) {
                                i.removeAllElements();
                            }
                            i = new Vector();
                            for (n7 = 0; n7 < n8; ++n7) {
                                byteArrayInputStream.read(byArray2);
                                object2 = new br(byArray2[0], byArray2[1], byArray2[2], byArray2[3] == 1);
                                i.addElement(object2);
                            }
                            byteArrayInputStream.read(byArray2);
                            n8 = be.a(byArray2);
                            if (e != null) {
                                e.removeAllElements();
                            }
                            e = new Vector();
                            for (n7 = 0; n7 < n8; ++n7) {
                                byteArrayInputStream.read(byArray3);
                                if (byArray3[3] == -1) {
                                    bq.a(byArray3[0], byArray3[1], byArray3[2], null, null, byArray3[4] == 1);
                                    continue;
                                }
                                bq.a(byArray3[0], byArray3[1], byArray3[2], az.a(byArray3[3]), null, byArray3[4] == 1);
                            }
                            if (a == null) {
                                return false;
                            }
                            for (n6 = 0; n6 < a.length; ++n6) {
                                for (n5 = 0; n5 < a[0].length; ++n5) {
                                    if (bi.a[n6][n5].a == null) continue;
                                    bi.a[n6][n5].a.a = !bi.a[n6][n5].a.d && bi.a[n6][n5].a.c == 0;
                                }
                            }
                            byteArrayInputStream.read(byArray2);
                            n8 = be.a(byArray2);
                            for (n7 = 0; n7 < n8; ++n7) {
                                byteArrayInputStream.read(byArray);
                                n6 = byArray[0];
                                byteArrayInputStream.read(byArray);
                                n5 = byArray[0];
                                byteArrayInputStream.read(byArray);
                                if (byArray[0] == 0) {
                                    byteArrayInputStream.read(byArray);
                                    boolean bl5 = byArray[0] == 1;
                                    byteArrayInputStream.read(byArray);
                                    object2 = new byte[byArray[0]];
                                    byteArrayInputStream.read((byte[])object2);
                                    if (bi.a[n6][n5].a == null) continue;
                                    bi.a[n6][n5].a.i = bl5;
                                    bi.a[n6][n5].a.a = Long.parseLong(new String((byte[])object2));
                                    bi.a[n6][n5].a.a = true;
                                    continue;
                                }
                                byteArrayInputStream.read(byArray2);
                                if (bi.a[n6][n5].a == null) continue;
                                bi.a[n6][n5].a.b(be.a(byArray2));
                                bi.a[n6][n5].a.a = true;
                            }
                            for (n6 = 0; n6 < a.length; ++n6) {
                                for (n5 = 0; n5 < a[0].length; ++n5) {
                                    if (bi.a[n6][n5].a == null || bi.a[n6][n5].a.a) continue;
                                    bi.a[n6][n5].a.b();
                                }
                            }
                            byteArrayInputStream.read(byArray2);
                            this.f[0] = be.a(byArray2);
                            byteArrayInputStream.read(byArray2);
                            this.f[1] = be.a(byArray2);
                            byteArrayInputStream.read(byArray);
                            n8 = byArray[0];
                            for (n7 = 0; n7 < n8; ++n7) {
                                byteArrayInputStream.read(byArray);
                                az az14 = az.a(byArray[0]);
                                byteArrayInputStream.read(byArray2);
                                if (az14 != null) {
                                    az14.a = be.a(byArray2);
                                }
                                byteArrayInputStream.read(byArray);
                                if (az14 != null) {
                                    az14.b = byArray[0];
                                }
                                byteArrayInputStream.read(byArray2);
                                if (az14 != null) {
                                    az14.a(be.a(byArray2), -1, -1, false, true);
                                }
                                byteArrayInputStream.read(byArray);
                                if (byArray[0] != 0) {
                                    object2 = new byte[byArray[0]];
                                    byteArrayInputStream.read((byte[])object2);
                                    if (az14 != null) {
                                        az14.a(new String((byte[])object2));
                                    }
                                }
                                byteArrayInputStream.read(byArray);
                                if (az14 != null) {
                                    az14.a(byArray[0], 0, 0, byArray[0] == 2, false, false);
                                }
                                byteArrayInputStream.read(byArray);
                                if (az14 != null) {
                                    az14.b((byte)(byArray[0] - 1), false);
                                }
                                byteArrayInputStream.read(byArray);
                                if (az14 != null) {
                                    az14.d((byte)(byArray[0] - 1), false);
                                }
                                byteArrayInputStream.read(byArray);
                                if (az14 != null) {
                                    az14.c((byte)(byArray[0] - 1), false);
                                }
                                byteArrayInputStream.read(byArray);
                                if (az14 != null) {
                                    az14.o = byArray[0] == 1;
                                }
                                byteArrayInputStream.read(byArray);
                                if (byArray[0] == -1) {
                                    if (az14 == null) continue;
                                    az14.b();
                                    continue;
                                }
                                if (az14 != null) {
                                    az14.e = byArray[0];
                                }
                                byteArrayInputStream.read(byArray2);
                                if (az14 != null) {
                                    az14.d();
                                }
                                if (az14 != null) {
                                    az14.a(byArray2[0], byArray2[1]);
                                }
                                if (az14 != null) {
                                    az14.a(byArray2[2], true);
                                }
                                if (byArray2[3] != 1 || az14 == null) continue;
                                az14.a(az14.g, false);
                            }
                            for (n7 = 0; n7 < 2; ++n7) {
                                byteArrayInputStream.read(byArray);
                                if (byArray[0] == -3) break;
                                if (byArray[0] == -1) {
                                    byteArrayInputStream.read(byArray);
                                    n6 = byArray[0];
                                    byteArrayInputStream.read(byArray);
                                    n5 = byArray[0];
                                    this.a((byte)n7, (byte)1, (byte)-1, (byte)n6, (byte)n5, (byte)-1);
                                    continue;
                                }
                                this.a((byte)n7, (byte)2, byArray[0], (byte)0, (byte)0, (byte)-1);
                            }
                            this.h();
                        }
                        catch (Exception exception) {
                            String cfr_ignored_2 = "rec sync " + exception;
                        }
                        this.a((int)bi.a.b, be.g);
                        this.a(bi.a.b, a);
                    } else {
                        az az15 = az.a(object[1]);
                        if (az15 != null) {
                            az15.d();
                            az15.a(object[2], object[3]);
                            az15.a(object[4], true);
                            if (object[5] == 1) {
                                az15.a(az15.g, false);
                            }
                        }
                        if (object[6] == 1 && !b) {
                            this.b((byte[])object);
                        }
                    }
                    return true;
                }
                if (object[0] == 16) {
                    az az16 = az.a(object[1]);
                    if (az16 != null) {
                        az16.a(object[2], be.a(object[3], object[4], object[5], object[6]), false);
                        if (b) {
                            this.a.a((byte[])object, object[1]);
                        }
                        return true;
                    }
                    return false;
                }
                if (object[0] == 17) {
                    az az17 = az.a(object[1]);
                    if (az17 != null) {
                        byte[] byArray = null;
                        if (object[3] != 0) {
                            byArray = new byte[object[3]];
                            for (byte by = 0; by < object[3]; by = (byte)(by + 1)) {
                                byArray[by] = object[by + 4];
                            }
                        }
                        az17.a(object[2], byArray);
                    }
                    return true;
                }
                if (object[0] == 18) {
                    new br(object[1], object[2], object[3], false);
                    return true;
                }
                if (object[0] == 19) {
                    bq.a(object[1], object[2], object[3], null, null, false);
                    return true;
                }
                if (object[0] == 20) {
                    this.a(object[1], object[2], object[3], object[4], object[5], object[6]);
                    return true;
                }
                if (object[0] == 21) {
                    az az18 = az.a(object[1]);
                    if (az18 != null) {
                        az18.b(object[2], true);
                    }
                    return true;
                }
                if (object[0] == 22) {
                    az az19 = az.a(object[1]);
                    if (az19 != null) {
                        az19.b(object[2], be.a(object[3], object[4], object[5], object[6]), false);
                        if (b) {
                            this.a.a((byte[])object, object[1]);
                        }
                        return true;
                    }
                    return false;
                }
            }
            catch (Exception exception) {}
        }
        return true;
    }

    private static boolean a(int n2, int n3, int n4, int n5, int n6) {
        switch (n2) {
            case 0: {
                if (n4 <= n6) break;
                return true;
            }
            case 1: {
                if (n3 >= n5) break;
                return true;
            }
            case 2: {
                if (n4 >= n6) break;
                return true;
            }
            case 3: {
                if (n3 <= n5) break;
                return true;
            }
        }
        return false;
    }

    private void b(byte[] byArray) {
        if (b) {
            this.a(byArray);
            return;
        }
        this.a.a(byArray);
    }

    public final void a(byte by, az az2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byArray = new byte[]{9, by, 14, 5, 11};
        try {
            byteArrayOutputStream.write(byArray);
            byteArrayOutputStream.write(be.a(az2.a));
            byteArrayOutputStream.write(be.a(az2.c));
            byteArrayOutputStream.write(be.a(az2.d));
        }
        catch (Exception exception) {}
        this.b(byteArrayOutputStream.toByteArray());
    }

    public final void b(byte by) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Object object;
            int n2;
            byteArrayOutputStream.write(15);
            byteArrayOutputStream.write(0);
            if (i == null) {
                byteArrayOutputStream.write(be.a(0));
            } else {
                byteArrayOutputStream.write(be.a(i.size()));
                for (n2 = 0; n2 < i.size(); ++n2) {
                    object = (br)i.elementAt(n2);
                    byteArrayOutputStream.write(((br)object).a);
                    byteArrayOutputStream.write(((br)object).j);
                    byteArrayOutputStream.write(((br)object).k);
                    byteArrayOutputStream.write((byte)(((br)object).c ? 1 : 0));
                }
            }
            if (e == null) {
                byteArrayOutputStream.write(be.a(0));
            } else {
                byteArrayOutputStream.write(be.a(e.size()));
                for (n2 = 0; n2 < e.size(); ++n2) {
                    object = (bq)e.elementAt(n2);
                    byteArrayOutputStream.write(((bq)object).a);
                    byteArrayOutputStream.write(((bq)object).b);
                    byteArrayOutputStream.write(((bq)object).c);
                    if (((bq)object).a == null) {
                        byteArrayOutputStream.write(-1);
                    } else {
                        byteArrayOutputStream.write(((bq)object).a.b);
                    }
                    byteArrayOutputStream.write((byte)(((bq)object).d ? 1 : 0));
                }
            }
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            int n3 = 0;
            if (a != null) {
                for (n2 = 0; n2 < a.length; ++n2) {
                    for (int i2 = 0; i2 < a[0].length; ++i2) {
                        if (bi.a[n2][i2].a == null) continue;
                        if (bi.a[n2][i2].a.d) {
                            ++n3;
                            byteArrayOutputStream2.write((byte)n2);
                            byteArrayOutputStream2.write((byte)i2);
                            byteArrayOutputStream2.write(0);
                            byteArrayOutputStream2.write((byte)(bi.a[n2][i2].a.i ? 1 : 0));
                            String string = "" + bi.a[n2][i2].a.a;
                            byteArrayOutputStream2.write((byte)string.length());
                            byteArrayOutputStream2.write(string.getBytes());
                            continue;
                        }
                        if (bi.a[n2][i2].a.c == 0) continue;
                        ++n3;
                        byteArrayOutputStream2.write((byte)n2);
                        byteArrayOutputStream2.write((byte)i2);
                        byteArrayOutputStream2.write(1);
                        byteArrayOutputStream2.write(be.a(bi.a[n2][i2].a.c));
                    }
                }
            }
            byteArrayOutputStream.write(be.a(n3));
            if (n3 > 0) {
                byteArrayOutputStream.write(byteArrayOutputStream2.toByteArray());
            }
            byteArrayOutputStream.write(be.a(this.f[0]));
            byteArrayOutputStream.write(be.a(this.f[1]));
            byteArrayOutputStream2 = new ByteArrayOutputStream();
            n3 = 0;
            if (a != null) {
                for (n2 = 0; n2 < a.size(); ++n2) {
                    az az2 = (az)a.elementAt(n2);
                    if (az2 == null) continue;
                    ++n3;
                    byteArrayOutputStream2.write(az2.b);
                    byteArrayOutputStream2.write(be.a(az2.a));
                    byteArrayOutputStream2.write((byte)az2.b);
                    byteArrayOutputStream2.write(be.a(az2.p));
                    byteArrayOutputStream2.write((byte)az2.a.length());
                    byteArrayOutputStream2.write(az2.a.getBytes());
                    byteArrayOutputStream2.write(az2.c ? (az2.a == c ? 2 : 1) : 0);
                    byteArrayOutputStream2.write(az2.d ? 1 : 0);
                    byteArrayOutputStream2.write(az2.e ? 1 : 0);
                    byteArrayOutputStream2.write(az2.f ? 1 : 0);
                    byteArrayOutputStream2.write(az2.o ? 1 : 0);
                    byteArrayOutputStream2.write(az2.e);
                    if (az2.e == -1) continue;
                    byteArrayOutputStream2.write(az2.j ? 1 : 0);
                    byteArrayOutputStream2.write(az2.k);
                    byteArrayOutputStream2.write(az2.g);
                    byteArrayOutputStream2.write(az2.a() ? 1 : 0);
                }
            }
            byteArrayOutputStream.write((byte)n3);
            if (n3 > 0) {
                byteArrayOutputStream.write(byteArrayOutputStream2.toByteArray());
            }
            if (a != null && b != null) {
                if (bi.a.a != null) {
                    byteArrayOutputStream.write(bi.a.a.b);
                } else {
                    byteArrayOutputStream.write(-1);
                    byteArrayOutputStream.write(bi.a.j);
                    byteArrayOutputStream.write(bi.a.k);
                }
                if (bi.b.a != null) {
                    byteArrayOutputStream.write(bi.b.a.b);
                } else {
                    byteArrayOutputStream.write(-1);
                    byteArrayOutputStream.write(bi.b.j);
                    byteArrayOutputStream.write(bi.b.k);
                }
            } else {
                byteArrayOutputStream.write(-3);
            }
            if (by <= 0) {
                this.b(byteArrayOutputStream.toByteArray());
                return;
            }
            this.a.a(by - 2, byteArrayOutputStream.toByteArray());
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "sync ex " + exception;
        }
    }

    public final void a(byte by, byte by2, byte by3) {
        byte[] byArray = new byte[7];
        byte[] byArray2 = byArray;
        byArray[0] = 15;
        byArray2[1] = by;
        az az2 = az.a(by);
        byArray2[2] = (byte)(az2.j ? 1 : 0);
        byArray2[3] = az2.k;
        byArray2[4] = az2.g;
        byArray2[5] = az2.a() ? (byte)1 : 0;
        byArray2[6] = by3;
        this.a.a(by2 - 2, byArray2);
    }

    private void a(int n2, String string) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(13);
            byteArrayOutputStream.write((byte)n2);
            byteArrayOutputStream.write((byte)string.getBytes().length);
            byteArrayOutputStream.write(string.getBytes());
        }
        catch (Exception exception) {}
        this.b(byteArrayOutputStream.toByteArray());
    }

    public final void a(byte by, byte by2, byte by3, byte by4, boolean bl2) {
        byte[] byArray = new byte[6];
        byte[] byArray2 = byArray;
        byArray[0] = 4;
        byArray2[1] = by;
        byArray2[2] = by4;
        byArray2[3] = (byte)(bl2 ? 1 : 0);
        byArray2[4] = by2;
        byArray2[5] = by3;
        this.b(byArray2);
    }

    public final void b(byte by, byte by2, byte by3) {
        byte[] byArray = new byte[4];
        byte[] byArray2 = byArray;
        byArray[0] = 3;
        byArray2[1] = by;
        byArray2[2] = by2;
        byArray2[3] = by3;
        this.b(byArray2);
    }

    public final void a(byte by, byte by2, byte by3, byte by4, byte[] byArray) {
        byte by5 = byArray != null ? (byte)byArray.length : (byte)0;
        byte[] byArray2 = new byte[by5 + 6];
        byte[] byArray3 = byArray2;
        byArray2[0] = 5;
        byArray3[1] = by;
        byArray3[2] = by2;
        byArray3[3] = by3;
        byArray3[4] = by4;
        byArray3[5] = by5;
        if (byArray != null) {
            for (by = 0; by < by5; by = (byte)(by + 1)) {
                byArray3[by + 6] = byArray[by];
            }
        }
        this.b(byArray3);
    }

    public final void a(byte by, int n2, boolean bl2, boolean bl3) {
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = 6;
        byArray2[1] = by;
        byte[] byArray3 = be.a(n2);
        byArray2[2] = byArray3[0];
        byArray2[3] = byArray3[1];
        byArray2[4] = byArray3[2];
        byArray2[5] = byArray3[3];
        byArray2[6] = bl2 ? (byte)1 : 0;
        byArray2[7] = bl3 ? (byte)1 : 0;
        this.b(byArray2);
    }

    public final void a(byte by, int n2, int n3, byte by2, byte by3, boolean bl2, boolean bl3) {
        Object object = az.a(by);
        if (object != null) {
            ((az)object).n = true;
        }
        if (by == by2) {
            by2 = (byte)-1;
        }
        this.a(by2, by, by3, false);
        byte[] byArray = new byte[14];
        object = byArray;
        byArray[0] = 7;
        object[1] = by;
        byte[] byArray2 = be.a(n2);
        object[2] = byArray2[0];
        object[3] = byArray2[1];
        object[4] = byArray2[2];
        object[5] = byArray2[3];
        byArray2 = be.a(n3);
        object[6] = byArray2[0];
        object[7] = byArray2[1];
        object[8] = byArray2[2];
        object[9] = byArray2[3];
        object[10] = by2;
        object[11] = by3;
        object[12] = (byte)(bl2 ? 1 : 0);
        object[13] = (byte)(bl3 ? 1 : 0);
        this.b((byte[])object);
    }

    public final void a(byte by, byte by2, byte by3, byte by4, byte by5, boolean bl2, boolean bl3, boolean bl4, byte by6, byte by7, byte by8, byte by9) {
        byte[] byArray = new byte[13];
        byte[] byArray2 = byArray;
        byArray[0] = 8;
        byArray2[1] = by;
        byArray2[2] = by2;
        byArray2[3] = by3;
        byArray2[4] = by4;
        byArray2[5] = by5;
        byArray2[6] = bl2 ? (byte)1 : 0;
        byArray2[7] = bl3 ? (byte)1 : 0;
        byArray2[8] = bl4 ? (byte)1 : 0;
        byArray2[9] = by6;
        byArray2[10] = by7;
        byArray2[11] = by8;
        byArray2[12] = by9;
        this.b(byArray2);
    }

    public final void f() {
        if (a != null) {
            byte[] byArray = new byte[2];
            byte[] byArray2 = byArray;
            byArray[0] = 10;
            byArray2[1] = bi.a.b;
            this.b(byArray2);
        }
    }

    public final void a(byte by, byte by2, byte by3, boolean bl2, boolean bl3) {
        byte[] byArray = new byte[6];
        byte[] byArray2 = byArray;
        byArray[0] = 11;
        byArray2[1] = by;
        byArray2[2] = by2;
        byArray2[3] = by3;
        byArray2[4] = bl2 ? (byte)1 : 0;
        byArray2[5] = bl3 ? (byte)1 : 0;
        this.b(byArray2);
    }

    public final void a(byte by, byte by2, int n2) {
        byte[] byArray = new byte[7];
        byte[] byArray2 = byArray;
        byArray[0] = 12;
        byArray2[1] = by;
        byArray2[2] = by2;
        byte[] byArray3 = be.a(n2);
        byArray2[3] = byArray3[0];
        byArray2[4] = byArray3[1];
        byArray2[5] = byArray3[2];
        byArray2[6] = byArray3[3];
        this.b(byArray2);
    }

    public final void b(byte by, byte by2, int n2) {
        byte[] byArray = new byte[7];
        byte[] byArray2 = byArray;
        byArray[0] = 16;
        byArray2[1] = by;
        byArray2[2] = by2;
        byte[] byArray3 = be.a(n2);
        byArray2[3] = byArray3[0];
        byArray2[4] = byArray3[1];
        byArray2[5] = byArray3[2];
        byArray2[6] = byArray3[3];
        if (b) {
            this.a.a(by - 2, byArray2);
            return;
        }
        this.a.a(byArray2);
    }

    public final void a(byte by, byte by2, byte[] byArray) {
        byte[] byArray2 = new byte[4 + (byArray == null ? 0 : byArray.length)];
        byte[] byArray3 = byArray2;
        byArray2[0] = 17;
        byArray3[1] = by;
        byArray3[2] = by2;
        byte by3 = byArray3[3] = byArray == null ? (byte)0 : (byte)byArray.length;
        if (byArray3[3] != 0 && byArray != null) {
            for (by = 0; by < byArray.length; by = (byte)(by + 1)) {
                byArray3[by + 4] = byArray[by];
            }
        }
        this.b(byArray3);
    }

    public final void c(byte by, byte by2, byte by3) {
        byte[] byArray = new byte[4];
        byte[] byArray2 = byArray;
        byArray[0] = 18;
        byArray2[1] = by;
        byArray2[2] = by2;
        byArray2[3] = by3;
        this.b(byArray2);
    }

    public final void a(byte by, byte by2) {
        byte[] byArray = new byte[3];
        byte[] byArray2 = byArray;
        byArray[0] = 21;
        byArray2[1] = by;
        byArray2[2] = by2;
        this.b(byArray2);
    }

    public final void c(byte by, byte by2, int n2) {
        byte[] byArray = new byte[7];
        byte[] byArray2 = byArray;
        byArray[0] = 22;
        byArray2[1] = by;
        byArray2[2] = by2;
        byte[] byArray3 = be.a(n2);
        byArray2[3] = byArray3[0];
        byArray2[4] = byArray3[1];
        byArray2[5] = byArray3[2];
        byArray2[6] = byArray3[3];
        if (b) {
            this.a.a(by - 2, byArray2);
            return;
        }
        this.a.a(byArray2);
    }

    private void b(String string) {
        int n2;
        aw aw2 = new aw("settings", true);
        try {
            be.e = aw2.a("rk");
            aw2.b();
        }
        catch (Exception exception) {
            be.e = "";
        }
        if (be.e == null) {
            be.e = "";
        }
        String string2 = be.f;
        String string3 = "";
        String string4 = "";
        for (n2 = 0; n2 < string2.length(); ++n2) {
            if (n2 % 2 != 0) continue;
            string3 = string3 + (9 - Integer.parseInt(string2.substring(n2, n2 + 1)));
        }
        for (n2 = 0; n2 < string3.length(); ++n2) {
            string4 = string4 + (9 - Integer.parseInt(string3.substring(string3.length() - 1 - n2, string3.length() - n2)));
        }
        String string5 = l.a(string4);
        string3 = "";
        for (int i2 = 0; i2 < be.e.length(); ++i2) {
            if (be.e.charAt(i2) == ' ') continue;
            string3 = string3 + be.e.charAt(i2);
        }
        if (string5.equals(string3)) {
            this.h = false;
        } else if (!bi.c()) {
            this.h = true;
            this.g = 120000L;
        }
        try {
            aw2.b();
        }
        catch (Exception exception) {}
        try {
            String string6;
            String string7 = string6 = be.m && !be.l ? "_bm" : "";
            if (be.l) {
                be.Z = 0;
                be.aa = 0;
                be.ac = 25;
                be.ad = 50;
                be.ae = 75;
                be.ab = 0;
            } else {
                be.Z = 16;
                be.aa = 4;
                be.ac = 100;
                be.ad = 200;
                be.ae = 300;
                be.ab = 6;
            }
            ++be.b;
            System.gc();
            bi.e(50);
            ++be.b;
            bm = be.a("trails.png", 30, 30);
            a = be.a("walls.png", 45, 55);
            b = be.a("tree_stubs.png", 50, 60);
            ++be.b;
            if (!be.l) {
                d = be.a("stones_20.png", 20, 20);
                ++be.b;
                e = be.a("stones_30.png", 30, 30);
                ++be.b;
            }
            f = be.a("bushes_big.png", 55, 55);
            ++be.b;
            g = be.a("chars/pipyaka.png", 30, 30);
            ++be.b;
            h = be.a("chars/death/pipyaka_explosion.png", 60, 60);
            ++be.b;
            if (!be.l) {
                J = be.a("chars/death/pipyaka_skulls" + string6 + ".png", 40, 34);
                ++be.b;
                K = be.a("chars/death/pipyaka_tortilla" + string6 + ".png", 36, 36);
                ++be.b;
                i = be.a("chars/death/pipyaka_parts" + string6 + ".png", 23, 23);
                ++be.b;
            }
            ab = be.a("items/berserker.png", 35, 35);
            ++be.b;
            aa = be.a("items/kaska.png", 36, 36);
            ++be.b;
            ac = be.a("items/invisible.png", 35, 35);
            ++be.b;
            bu = be.a("chars/skins/sock_helm.png", 36, 36);
            ++be.b;
            ae = be.a("items/banana.png", 22, 18);
            ++be.b;
            ag = be.a("items/sock.png", 28, 18);
            ++be.b;
            ai = be.a("items/carrot.png", 22, 29);
            if (!be.l) {
                bv = be.a("fx/pipyaka_hurt1" + string6 + ".png", 30, 30);
                ++be.b;
                bw = be.a("fx/pipyaka_hurt2" + string6 + ".png", 30, 30);
                ++be.b;
                if (be.m) {
                    al = be.a("chars/death/pipyaka_parts1_bm.png", 23, 23);
                    am = be.a("fx/bm_splashes.png", 25, 25);
                    an = be.a("fx/bm_fountain.png", 24, 44);
                    ao = be.a("fx/bm_foots.png", 16, 16);
                }
            }
            ad = be.a("fx/pipyaka_eyes_rolling.png", 18, 11);
            ++be.b;
            System.gc();
            bi.e(50);
            ++be.b;
            j = be.a("weapons/melon.png", 20, 20);
            ++be.b;
            o = be.a("weapons/melon_thr.png", 20, 20);
            ++be.b;
            p = be.a("weapons/ananas.png", 40, 40);
            ++be.b;
            k = be.a("weapons/rabber_melon.png", 30, 30);
            ++be.b;
            l = be.a("weapons/melon_explosion.png", 60, 60);
            ++be.b;
            r = be.a("weapons/ananas_exploding.png", 60, 60);
            ++be.b;
            ay = be.a("weapons/mine.png", 16, 14);
            s = be.a("weapons/melon_hard.png", 20, 20);
            t = be.a("weapons/melon_thr_hard.png", 20, 20);
            u = be.a("weapons/rabber_melon_hard.png", 30, 30);
            v = be.a("weapons/ananas_hard.png", 40, 40);
            w = be.a("weapons/ananas_exploding_hard.png", 60, 60);
            y = be.a("weapons/melon_explosion_hard.png", 60, 60);
            if (be.aa != 0) {
                m = be.a("weapons/melon_parts.png", 20, 20);
                z = be.a("weapons/melon_parts_hard.png", 20, 20);
            }
            ++be.b;
            if (be.aa != 0) {
                q = be.a("weapons/ananas_parts.png", 26, 26);
                x = be.a("weapons/ananas_parts_hard.png", 26, 26);
            }
            ++be.b;
            if (!be.l) {
                n = be.a("weapons/melon_crater.png", 35, 35);
                ++be.b;
                c = be.a("walls_craters.png", 35, 35);
                ++be.b;
                if (be.m) {
                    aj = be.a("fx/bm_blood_pool.png", 60, 60);
                }
                as = be.a("weapons/bomb_crater.png", 40, 40);
            }
            L = be.a("fx/egg.png", 60, 49);
            ++be.b;
            if (be.aa != 0) {
                M = be.a("fx/egg_parts.png", 30, 30);
            }
            ++be.b;
            if (!be.l) {
                bp = be.a("fx/map_overlay.png", 30, 30);
                ++be.b;
                if (be.d >= 176 && be.c >= 176 && (be.d - 176) % 4 == 0 && (be.c - 176) % 4 == 0) {
                    bq = be.a("fx/overlay_corn.png", 88, 88);
                    br = be.a("fx/overlay_vert.png", 4, 88);
                    bs = be.a("fx/overlay_horiz.png", 88, 4);
                }
            }
            bt = be.a("fx/team_pods.png", 36, 24);
            ++be.b;
            N = be.a("fx/hp_pod_l.png", 7, 9);
            O = be.a("fx/hp_pod_m.png", 6, 9);
            P = be.a("fx/hp_pod_r.png", 7, 9);
            ++be.b;
            Q = be.a("fx/hp_scores.png", 5, 6);
            S = be.a("fx/hp_scores_extra.png", 5, 6);
            ++be.b;
            ap = be.a("weapons/bomb.png", 30, 30);
            if (be.aa != 0) {
                aq = be.a("weapons/bomb_parts.png", 22, 22);
            }
            ar = be.a("weapons/bomb_explosion.png", 60, 60);
            at = be.a("fx/spark.png", 22, 22);
            if (!be.l) {
                av = be.a("fx/cloud_white_small.png", 24, 24);
                aw = be.a("fx/cloud_black_medium.png", 30, 30);
            }
            System.gc();
            bi.e(50);
            ++be.b;
            if (!be.l) {
                E = be.a("fx/flash_red.png", 120, 100);
                ++be.b;
                F = be.a("fx/flash_blue.png", 120, 100);
                ++be.b;
                G = be.a("fx/flash_yellow_small.png", 60, 50);
                ++be.b;
                H = be.a("fx/flash_yellow.png", 120, 100);
                I = be.a("fx/flash_yellow_very_small.png", 25, 21);
            }
            au = be.a("fx/explosion_fire.png", 60, 60);
            if (!be.l) {
                A = be.a("fx/shadows/shadow_small.png", 20, 15);
                ++be.b;
                B = be.a("fx/shadows/shadow_medium.png", 34, 18);
                C = be.a("fx/shadows/shadow_medium2.png", 47, 25);
                ++be.b;
                D = be.a("fx/shadows/shadow_big.png", 68, 36);
                ++be.b;
                bn = be.a("tree_shadow.png", 150, 105);
                ++be.b;
            }
            R = be.a("fx/hp_flow.png", 8, 9);
            T = be.a("fx/hp_flow_extra.png", 8, 9);
            ++be.b;
            U = be.a("weapons/rake.png", 42, 48);
            ++be.b;
            V = be.a("weapons/brick.png", 20, 17);
            ++be.b;
            W = be.a("weapons/brick_explosion.png", 45, 45);
            ++be.b;
            X = be.a("fx/stars_blue.png", 15, 15);
            ++be.b;
            Z = be.a("fx/stars_red.png", 15, 15);
            Y = be.a("fx/stars_white.png", 15, 15);
            ++be.b;
            af = be.a("weapons/banana_skin.png", 30, 30);
            ++be.b;
            ah = be.a("weapons/sock.png", 20, 20);
            ++be.b;
            ax = be.a("fx/cloud_green_medium.png", 30, 30);
            ++be.b;
            if (bi.a() == 2) {
                ak = be.a("fx/ctf_flag.png", 17, 20);
                a = Image.createImage((String)"/fx/ctf_flag_thread.png");
                bx = be.a("fx/ctf_flag_base.png", 40, 40);
            }
            bo = be.a("tree_crowns.png", 105, 92);
            be.b += 3;
            if (bi.d()) {
                int n3;
                a = new k[3];
                for (n3 = 0; n3 < 3; ++n3) {
                    bi.a[n3] = be.a("fx/rain" + n3 + ".png", 50, 80);
                }
                by = be.a("fx/rain_drop.png", 16, 16);
                b = new k[3];
                for (n3 = 0; n3 < 3; ++n3) {
                    bi.b[n3] = be.a("fx/cloud" + n3 + ".png", d[n3] / 2, e[n3]);
                }
            }
            System.gc();
            bi.e(50);
            ++be.b;
            az = be.a("trampoline.png", 40, 35);
            aA = be.a("items/bag.png", 30, 30);
            ++be.b;
        }
        catch (Exception exception) {}
        as.a("/maps/" + string, e == 0 && be.d > be.e);
        be.b += 5;
        bl = be.a("ground_grass.png", 30, 30);
        ++be.b;
        bi.a(0, 0, null);
        C = 0;
        ++be.b;
        bi.e();
        ++be.b;
        ++be.b;
        b.a = false;
        ++be.b;
        a = new at(0, ab, at.a[0]);
        b = new at(0, ac, at.a[1]);
        f = new at(0, aa, at.a[12]);
        c = new at(0, bu, at.a[8]);
        if (bv != null) {
            d = new at(0, bv, at.a[9]);
        }
        if (bw != null) {
            e = new at(0, bw, at.a[10]);
        }
        g = new at(1, bz, at.a[15]);
        h = new at(1, bC, at.a[16]);
        i = new at(1, bB, at.a[17]);
        ++be.b;
        if (bi.a() == 2) {
            int n4 = 0;
            if (c != null) {
                for (int i3 = 0; i3 < c.size(); ++i3) {
                    ag ag2 = (ag)c.elementAt(i3);
                    if (ag2.c != 4 && ag2.c != 5) continue;
                    n4 = (byte)(n4 + 1);
                }
            }
            if (n4 == 2) {
                a = new br(6, -1, -1, false);
                new br(6, -1, -1, false).b = 0;
                a.b();
                b = new br(6, -1, -1, false);
                new br(6, -1, -1, false).b = 1;
                b.b();
            } else {
                be.a = 1;
            }
        }
        be.a = null;
        be.b();
        ++be.b;
        System.gc();
        bi.e(50);
        ++be.b;
    }

    public final void run() {
        if (_s < 1) {
            while (_c < this._b) {
                if (!this.isShown()) continue;
                long l2 = System.currentTimeMillis();
                this._h();
                this.repaint();
                this.serviceRepaints();
                int n2 = (int)(System.currentTimeMillis() - l2);
                if (n2 < this._a) {
                    try {
                        Thread.sleep(this._a - n2);
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    _c += (long)this._a;
                    continue;
                }
                _c += (long)this._a;
            }
            this._f();
            try {
                this._i();
            }
            catch (Exception exception) {
                // empty catch block
            }
            return;
        }
        this.c = false;
        long l3 = System.currentTimeMillis();
        long l4 = 0L;
        long l5 = l3;
        while (this.s == 0) {
            long l6 = System.currentTimeMillis();
            if (be.a != 0 || this.b()) {
                long l7;
                this.k();
                if (this.e % 2L == 0L) {
                    w.a.repaint();
                    w.a.serviceRepaints();
                }
                if ((l7 = 41L - (System.currentTimeMillis() - l6)) > 0L) {
                    try {
                        Thread.sleep(l7);
                    }
                    catch (Exception exception) {}
                }
                Thread.yield();
                continue;
            }
            if (l4 > 0L && l6 - l4 > 100L) {
                l4 = 0L;
                this.c = false;
                w.a.e = false;
            }
            if (!this.c && !w.a.e) {
                long l8;
                if (l6 >= l5 + (long)this.o) {
                    this.k();
                    ++this.n;
                    l5 = System.currentTimeMillis();
                }
                if ((l8 = l6 - l3) > 0L && l8 < 1000L) {
                    this.a((long)(this.n * 1000) / l8, false);
                } else if (l8 >= 1000L) {
                    a = a == 0 ? this.l : (a + this.l) / 2;
                    this.l = 0;
                    b = b == 0 ? this.n : (b + this.n) / 2;
                    this.n = 0;
                    this.a((long)b, true);
                    l3 = l6;
                }
                boolean bl2 = true;
                if (this.m > 0 && b[this.m - 1][(int)(this.d % 12L)] == 0) {
                    bl2 = false;
                }
                ++this.d;
                if (bl2) {
                    l4 = System.currentTimeMillis();
                    this.c = true;
                    w.a.repaint();
                    w.a.serviceRepaints();
                }
            }
            Thread.yield();
        }
    }

    /*
     * Could not resolve type clashes
     */
    private void k() {
        block196: {
            int n2;
            Object object;
            byte by;
            Object var12_4;
            long l2;
            Object var9_2;
            bi bi2;
            block197: {
                block195: {
                    block194: {
                        block189: {
                            block190: {
                                long l3;
                                block193: {
                                    block192: {
                                        block191: {
                                            ++this.e;
                                            ++a;
                                            if (!bi.c()) {
                                                if (b) {
                                                    this.a.i();
                                                } else {
                                                    this.a.g();
                                                }
                                            }
                                            bi2 = this;
                                            var9_2 = null;
                                            l2 = 0L;
                                            var12_4 = null;
                                            i = l2 = bi._n();
                                            if (be.a == 1 && !be.d) {
                                                be.a.d();
                                            }
                                            if (bi2.j && !be.d) {
                                                if (bi2.E > 0) {
                                                    --bi2.E;
                                                    if (bi2.E == 0) {
                                                        bi2.k = !bi2.k;
                                                    }
                                                } else if (bi2.k) {
                                                    if (bi2.C < bi2.D) {
                                                        ++bi2.C;
                                                    }
                                                    if (bi2.C >= bi2.D) {
                                                        bi2.E = 40;
                                                    }
                                                } else {
                                                    if (bi2.C > 0) {
                                                        --bi2.C;
                                                    }
                                                    if (bi2.C <= 0) {
                                                        bi2.E = 40;
                                                    }
                                                }
                                                if (bi2.n == -1) {
                                                    if (bi2.G == 0) {
                                                        bi2.G = 1;
                                                    }
                                                    if (bi2.G < bi2.F) {
                                                        bi2.G <<= 1;
                                                        if (bi2.G > bi2.F) {
                                                            bi2.G = bi2.F;
                                                            bi2.n = 0;
                                                            bi2.j = false;
                                                        }
                                                    }
                                                } else if (bi2.n == 1) {
                                                    if (bi2.G > 0) {
                                                        bi2.G /= 2;
                                                    } else {
                                                        bi2.n = 0;
                                                    }
                                                }
                                            }
                                            if (bi2.b()) break block189;
                                            if (bi.c()) break block190;
                                            var9_2 = null;
                                            l2 = 0L;
                                            var12_4 = null;
                                            l3 = l2 = bi._n();
                                            if (bi2.b == 0L) break block191;
                                            if (l3 - bi2.b <= 24999L) break block192;
                                            if (a != null) {
                                                l.c(a);
                                            }
                                        }
                                        bi2.b = l3;
                                    }
                                    if (!b) break block190;
                                    if (bi2.c == 0L) break block193;
                                    if (l3 - bi2.c <= 4999L) break block190;
                                    if (be.Y >= 140) {
                                        az[] azArray;
                                        byte by2;
                                        int n3 = 0;
                                        by = -1;
                                        do {
                                            if (++n3 > 10) {
                                                by2 = -1;
                                                break;
                                            }
                                            by2 = (byte)(2 + be.a.nextInt(c - 2));
                                            by = (byte)(2 + be.a.nextInt(d - 2));
                                        } while (a != null && bi.a[by2][by].a != null || br.a(by2, by) != null || (azArray = az.a(by2, by, 1, null)) != null);
                                        if (by2 != -1) {
                                            be.Y -= 140;
                                            new br(11, by2, by, false);
                                            bi2.c((byte)11, by2, by);
                                        }
                                    }
                                }
                                bi2.c = l3;
                            }
                            if (bi2.h) {
                                if (bi2.h == -1L) {
                                    var9_2 = null;
                                    l2 = 0L;
                                    var12_4 = null;
                                    bi2.h = l2 = bi._n();
                                }
                                var9_2 = null;
                                l2 = 0L;
                                var12_4 = null;
                                l2 = bi._n();
                                bi2.g -= l2 - bi2.h;
                                var9_2 = null;
                                l2 = 0L;
                                var12_4 = null;
                                bi2.h = l2 = bi._n();
                                if (bi2.g <= 0L) {
                                    bi2.g = 0L;
                                    if (b) {
                                        bi2.a.e();
                                        bi2.a.c();
                                    } else {
                                        bi2.a.c();
                                    }
                                    bi2.a(2);
                                }
                            }
                            if (bi2.a != null) {
                                ai ai2 = bi2.a;
                                if (ai2.a <= 0) {
                                    ++ai2.a;
                                }
                                for (int i2 = 0; i2 < ai2.a.size(); ++i2) {
                                    av av2;
                                    av av3 = av2 = (av)ai2.a.elementAt(i2);
                                    ++av2.a;
                                    if (av3.a < 60) continue;
                                    ai2.a.removeElementAt(i2);
                                    --i2;
                                }
                            }
                            if (bi2.p > 0) {
                                --bi2.p;
                            }
                            ++bi2.d;
                            if (bi2.d > 11) {
                                bi2.d = 0;
                            }
                            break block194;
                        }
                        var9_2 = null;
                        l2 = 0L;
                        var12_4 = null;
                        bi2.b = l2 = bi._n();
                        var9_2 = null;
                        l2 = 0L;
                        var12_4 = null;
                        bi2.c = l2 = bi._n();
                    }
                    if (C != 0) break block195;
                    if (bi2.b()) break block196;
                    if (a != null && a.h() && !bi.a.o) {
                        byte by3 = -1;
                        if (bi2.p != 0) {
                            by3 = 0;
                            if (bi2.p == 1) {
                                bi2.p = 0;
                            }
                        }
                        if (bi2.r != 0) {
                            by3 = 2;
                            if (bi2.r == 1) {
                                bi2.r = 0;
                            }
                        }
                        if (bi2.s != 0) {
                            by3 = 3;
                            if (bi2.s == 1) {
                                bi2.s = 0;
                            }
                        }
                        if (bi2.q != 0) {
                            by3 = 1;
                            if (bi2.q == 1) {
                                bi2.q = 0;
                            }
                        }
                        if (by3 != -1) {
                            boolean bl2 = false;
                            var9_2 = null;
                            l2 = 0L;
                            var12_4 = null;
                            l2 = bi._n();
                            if (l2 - bi2.j < 300L) {
                                var9_2 = null;
                                l2 = 0L;
                                var12_4 = null;
                                bi2.j = l2 = bi._n();
                                bl2 = true;
                            }
                            if (a.a(by3, bl2) && !bi.c()) {
                                bi2.a(bi.a.b, (byte)(bi.a.j ? 1 : 0), (byte)bi.a.k, by3, bl2);
                            }
                        }
                        if (bi2.t != 0) {
                            if (bi.a.a == null) {
                                if (bi.a.m != -1) {
                                    int n4 = a.a((byte)bi.a.m, false, (byte)(bi.a.j ? 1 : 0), (byte)bi.a.k, null);
                                    if (n4 == 2) {
                                        if (a - bi2.f >= 75L) {
                                            az az2 = a;
                                            az2 = a;
                                            new ba(null, (int)(((ax)a).f / 10), (int)(((ax)az2).g / 10 - 25), (byte)8, (boolean)true, (int)0).a = "^27~";
                                            bi2.f = a;
                                        }
                                    } else if (n4 == 0 && bi.a.a[bi.a.m] != -1) {
                                        bi2.c(bq.a(bi.a.m) + be.a.c + bi.a.a[bi.a.m]);
                                    }
                                }
                                bi.b(true);
                            } else if (bi.a.a.b() || bi.a.a.c()) {
                                bi.a.a.a();
                            } else {
                                bi.a.a.a((byte)-1, bi.a.m);
                            }
                            bi2.t = 0;
                        } else if (bi2.u != 0 && bi.a.n != -1) {
                            if (bi.a.n < 14) {
                                int n5 = a.a((byte)bi.a.n, false, (byte)(bi.a.j ? 1 : 0), (byte)bi.a.k, null);
                                if (n5 == 2) {
                                    if (a - bi2.f >= 75L) {
                                        az az3 = a;
                                        az3 = a;
                                        new ba(null, (int)(((ax)a).f / 10), (int)(((ax)az3).g / 10 - 25), (byte)8, (boolean)true, (int)0).a = "^27~";
                                        bi2.f = a;
                                    }
                                } else if (n5 == 0 && bi.a.a[bi.a.n] != -1) {
                                    bi2.c(bq.a(bi.a.n) + be.a.c + bi.a.a[bi.a.n]);
                                }
                            } else {
                                a.b((byte)(bi.a.n - 14), false);
                            }
                            bi.b(false);
                            bi2.u = 0;
                        }
                        if (bi2.v != 0) {
                            a.a(false, (byte)-1, (byte)-1, false, false);
                            bi2.v = 0;
                        }
                    } else {
                        bi2.d();
                    }
                    break block197;
                }
                if (C == x) {
                    if (bi2.p != 0) {
                        J += bi2.z;
                        if (bi2.p == 1) {
                            bi2.p = 0;
                        }
                    }
                    if (bi2.q != 0) {
                        I -= bi2.z;
                        if (bi2.q == 1) {
                            bi2.q = 0;
                        }
                    }
                    if (bi2.r != 0) {
                        J -= bi2.z;
                        if (bi2.r == 1) {
                            bi2.r = 0;
                        }
                    }
                    if (bi2.s != 0) {
                        I += bi2.z;
                        if (bi2.s == 1) {
                            bi2.s = 0;
                        }
                    }
                    if (I < be.c / 2 + bi2.B) {
                        I = be.c / 2 + bi2.B;
                    } else if (I > c * 30 - be.c / 2 - bi2.B) {
                        I = c * 30 - be.c / 2 - bi2.B;
                    }
                    if (J < be.d / 2 + bi2.B) {
                        J = be.d / 2 + bi2.B;
                    } else if (J > d * 30 - be.d / 2 - bi2.B) {
                        J = d * 30 - be.d / 2 - bi2.B;
                    }
                }
            }
            bi.a(I, J, a);
            int n6 = 60;
            if (C == x) {
                n6 = bi2.A;
            }
            if ((object = K - j) > n6) {
                object = n6;
            }
            if ((n2 = L - k) > n6) {
                n2 = n6;
            }
            j += object / 5;
            k += n2 / 5;
            if (R >= 0) {
                if (--R > 0) {
                    if (R < 3) {
                        Q /= 2;
                    }
                    if (Q > 0) {
                        O = be.a.nextInt(Q) - be.a.nextInt(Q);
                        P = be.a.nextInt(Q) - be.a.nextInt(Q);
                    } else {
                        R = 0;
                    }
                }
                if (R == 0) {
                    R = -1;
                    O = 0;
                    P = 0;
                }
                j += O;
                k += P;
            }
            if (j < bi2.B) {
                j = bi2.B;
            }
            if (j + be.c > c * 30 - bi2.B) {
                j = c * 30 - be.c - bi2.B;
            }
            if (k < bi2.B) {
                k = bi2.B;
            }
            if (k + be.d > d * 30 - bi2.B) {
                k = d * 30 - be.d - bi2.B;
            }
            e = (byte)Math.abs(j / 30);
            f = (byte)Math.abs(k / 30);
            g = (byte)(be.c / 30 + 2);
            h = (byte)(be.d / 30 + 2);
            if (e < 0) {
                e = 0;
            }
            if (f < 0) {
                f = 0;
            }
            if (e + g > c) {
                g = (byte)(c - e);
            }
            if (f + h > d) {
                h = (byte)(d - f);
            }
            i = (byte)(e - D);
            j = (byte)(f - D);
            k = (byte)(g + (D << 1));
            l = (byte)(h + (D << 1));
            if (i < 0) {
                k = (byte)(k + i);
                i = 0;
            }
            if (j < 0) {
                l = (byte)(l + j);
                j = 0;
            }
            if (i + k > c) {
                k = (byte)(c - i);
            }
            if (j + l > d) {
                l = (byte)(d - j);
            }
            if (!bi2.b()) {
                byte by4;
                int n7;
                int n8;
                if (a != null) {
                    for (n2 = 0; n2 < a.size(); ++n2) {
                        if (((az)bi.a.elementAt((int)n2)).b) {
                            a.removeElementAt(n2);
                            --n2;
                            continue;
                        }
                        ((az)a.elementAt(n2)).a();
                    }
                }
                if ((bi.c() || b) && j != null && a % 2L == 0L) {
                    bi2.a = false;
                    for (n2 = 0; n2 < j.size(); ++n2) {
                        ay ay2 = (ay)j.elementAt(n2);
                        if (ay2.a) {
                            j.removeElementAt(n2);
                            --n2;
                            continue;
                        }
                        if (ay2.d) {
                            ay2.a -= 2L;
                            if (ay2.a > 0L) continue;
                            ay2.a(ay2.a);
                            continue;
                        }
                        ay2.a();
                    }
                }
                if (l != null) {
                    for (n2 = 0; n2 < l.size(); ++n2) {
                        if (((bp)bi.l.elementAt((int)n2)).a) {
                            l.removeElementAt(n2);
                            --n2;
                            continue;
                        }
                        ((bp)l.elementAt(n2)).a();
                    }
                }
                if (h != null) {
                    for (n2 = 0; n2 < h.size(); ++n2) {
                        if (((ba)bi.h.elementAt((int)n2)).a) {
                            h.removeElementAt(n2);
                            --n2;
                            continue;
                        }
                        ((ba)h.elementAt(n2)).b();
                    }
                }
                if (e != null) {
                    for (n2 = 0; n2 < e.size(); ++n2) {
                        if (((bq)bi.e.elementAt((int)n2)).a) {
                            e.removeElementAt(n2);
                            --n2;
                            continue;
                        }
                        ((bq)e.elementAt(n2)).a();
                    }
                }
                if (d != null) {
                    for (n8 = 0; n8 < d.size(); ++n8) {
                        if (((aj)bi.d.elementAt((int)n8)).a) {
                            d.removeElementAt(n8);
                            --n8;
                            continue;
                        }
                        ((aj)d.elementAt(n8)).a();
                    }
                }
                if (at != null) {
                    k k2 = at;
                    ++k2.a;
                    if (k2.a >= k2.g) {
                        k2.a = 0;
                    }
                }
                if (f != null) {
                    for (n8 = 0; n8 < f.size(); ++n8) {
                        if (((bs)bi.f.elementAt((int)n8)).a) {
                            --bs.a;
                            f.removeElementAt(n8);
                            --n8;
                            continue;
                        }
                        ((bs)f.elementAt(n8)).a();
                    }
                }
                if (a != null) {
                    a.run();
                }
                for (n7 = 0; n7 < d; ++n7) {
                    for (int i3 = 0; i3 < c; ++i3) {
                        if (bi.a[i3][n7].a == null) continue;
                        bi.a[i3][n7].a.a();
                    }
                }
                if (g != null) {
                    for (n8 = 0; n8 < g.size(); ++n8) {
                        int n9;
                        ae ae2 = (ae)g.elementAt(n8);
                        if (ae2.c > 0) {
                            --ae2.c;
                        }
                        if (ae2.a != null) {
                            ae2.a.b();
                        }
                        if (((ae)bi.g.elementAt((int)n8)).c != 0 || ax.b((byte)(n9 = ((ae)bi.g.elementAt((int)n8)).a / 30), (byte)(n7 = ((ae)bi.g.elementAt((int)n8)).b / 30))) continue;
                        g.removeElementAt(n8);
                        --n8;
                    }
                }
                if (i != null) {
                    for (int i4 = 0; i4 < i.size(); ++i4) {
                        if (((br)bi.i.elementAt((int)i4)).a) {
                            i.removeElementAt(i4);
                            --i4;
                            continue;
                        }
                        ((br)i.elementAt(i4)).a();
                    }
                    if (bi.a() == 2 && a != null && b != null) {
                        if (++S >= 19) {
                            S = 0;
                        }
                        a.a();
                        b.a();
                        if (!a.d()) {
                            a.a((byte)0, (byte)0, (byte)-1, (byte)0, (byte)0, (byte)0);
                        }
                        if (!b.d()) {
                            a.a((byte)1, (byte)0, (byte)-1, (byte)0, (byte)0, (byte)0);
                        }
                    }
                }
                bi2.U = 0;
                bi2.V = 0;
                for (n7 = 0; n7 < d; ++n7) {
                    for (int i5 = 0; i5 < c; ++i5) {
                        if (bi.a[i5][n7].a == null) continue;
                        by4 = true;
                        for (n8 = 0; n8 < bi.a[i5][n7].a.length; ++n8) {
                            if (bi.a[i5][n7].a[n8] == null) continue;
                            by4 = false;
                            by = 0;
                            ++bi2.U;
                            if (bi.a[i5][n7].a[n8].a != null) {
                                ++bi2.V;
                            }
                            bi.a[i5][n7].a[n8].a();
                            if (bi.a[i5][n7].a[n8].b == 0 && !bi.a[i5][n7].a[n8].b()) {
                                by = 1;
                            }
                            if (!bi.a[i5][n7].a[n8].c()) {
                                by = 1;
                            }
                            if (by != 0) {
                                bi.a[i5][n7].a[n8] = null;
                                --bi2.U;
                                continue;
                            }
                            if (!bi.a[i5][n7].a[n8].j || bi.a[i5][n7].a[n8].a()) continue;
                            bi.a[i5][n7].a[n8].j = false;
                            if (bi.a[i5][n7].a[n8].j == i5 && bi.a[i5][n7].a[n8].k == n7) continue;
                            bi2.a(bi.a[i5][n7].a[n8], true);
                            bi.a[i5][n7].a[n8] = null;
                        }
                        if (by4 == false) continue;
                        bi.a[i5][n7].a = null;
                    }
                }
                if (bi2.V - be.Z > 0) {
                    by4 = false;
                    for (n7 = 0; n7 < d; ++n7) {
                        for (int i6 = 0; i6 < c; ++i6) {
                            if (bi.a[i6][n7].a != null) {
                                for (n8 = 0; n8 < bi.a[i6][n7].a.length; ++n8) {
                                    if (bi.a[i6][n7].a[n8] != null && bi.a[i6][n7].a[n8].b == 0) {
                                        if (bi2.V - be.Z > 0) {
                                            bi.a[i6][n7].a[n8] = null;
                                            --bi2.V;
                                        } else {
                                            by4 = true;
                                        }
                                    }
                                    if (by4 != false) break;
                                }
                            }
                            if (by4 != false) break;
                        }
                        if (by4 != false) break;
                    }
                }
                if (b || bi.c()) {
                    if (b) {
                        n7 = 0;
                        if (b.a && a % 375L == 0L) {
                            n7 = 1;
                        }
                        for (n8 = 0; n8 < a.size(); ++n8) {
                            Object object2 = (az)a.elementAt(n8);
                            if (n7 != 0 && ((az)object2).a != null && ((az)object2).a != null) {
                                b.a((az)object2);
                            }
                            if (!((az)object2).g() || ((az)object2).a == -1L || a - ((az)object2).a < 200L) continue;
                            byte[] byArray = az.a((az)a.elementAt(n8));
                            object2 = byArray;
                            if (byArray == null) continue;
                            if (a != null && ((az)bi.a.elementAt((int)n8)).b == bi.a.b) {
                                bi.a(a, false);
                            }
                            if (!b) continue;
                            by4 = object2[1];
                            object = object2[0];
                            n6 = ((az)bi.a.elementAt((int)n8)).b;
                            object2 = bi2;
                            byte[] byArray2 = new byte[4];
                            byte[] byArray3 = byArray2;
                            byArray2[0] = 2;
                            byArray3[1] = n6;
                            byArray3[2] = object;
                            byArray3[3] = by4;
                            super.b(byArray3);
                        }
                    }
                    if (bi.c()) {
                        if (k != null) {
                            for (int i7 = 0; i7 < k.size(); ++i7) {
                                ((o)k.elementAt(i7)).a();
                            }
                        }
                        if (a != null && a.g() && bi.a.a != -1L && a - bi.a.a >= 50L) {
                            if (bi2.d) {
                                bi.a(false);
                            } else {
                                byte[] byArray = az.a(a);
                                if (byArray != null) {
                                    bi.a(a, false);
                                }
                                bi2.d = true;
                            }
                        }
                    }
                    if (!bi.c()) {
                        if (be.a == 2) {
                            b.b = bi.b.j;
                            b.c = bi.b.k;
                            b.d = bi.a.j;
                            b.e = bi.a.k;
                        }
                        for (n8 = 0; n8 < c.size(); ++n8) {
                            ag ag2 = (ag)c.elementAt(n8);
                            if (!ag2.a) continue;
                            --ag2.a;
                            if (ag2.a > 0L) continue;
                            if (ag2.c == 3) {
                                new br(ag2.f, ag2.a, ag2.b, true);
                                if (b) {
                                    bi2.c(ag2.f, ag2.a, ag2.b);
                                }
                            }
                            if (ag2.c == 1) {
                                bq.a(ag2.f, ag2.a, ag2.b, null, null, true);
                                if (b) {
                                    boolean bl3 = false;
                                    by = 0;
                                    by4 = ag2.b;
                                    object = ag2.a;
                                    n6 = ag2.f;
                                    bi bi3 = bi2;
                                    byte[] byArray = new byte[6];
                                    byte[] byArray4 = byArray;
                                    byArray[0] = 19;
                                    byArray4[1] = n6;
                                    byArray4[2] = object;
                                    byArray4[3] = by4;
                                    byArray4[4] = 0;
                                    byArray4[5] = 0;
                                    bi3.b(byArray4);
                                }
                            }
                            ag2.a = false;
                        }
                    }
                }
                var9_2 = null;
                l2 = 0L;
                var12_4 = null;
                l2 = bi._n();
                i = l2 - i;
            }
        }
        if (!bi.c()) {
            if (b) {
                this.a.h();
                return;
            }
            this.a.f();
        }
    }

    public final void g() {
        ++this.l;
        this.c = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(long l2, boolean bl2) {
        if (l2 > 24L) {
            if (this.m > 0) {
                if (!bl2) return;
                --this.m;
                return;
            }
            ++this.o;
            return;
        }
        if (l2 >= 24L) return;
        if (this.o < 2) {
            this.o = 0;
            if (this.m >= 8 || !bl2) return;
            ++this.m;
            return;
        }
        --this.o;
    }

    private void c(String string) {
        if (this.p == 0) {
            this.p = 80;
        } else if (this.p <= 20) {
            this.p = 80 - this.p;
        } else if (this.p < 60) {
            this.p = 60;
        }
        this.b = string;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(Graphics graphics) {
        try {
            int n2;
            int n3;
            int n4;
            int n5;
            if (be.d) {
                w.a(graphics);
                return;
            }
            if (this.e && be.a == 1 && be.a.r != 34) {
                return;
            }
            for (n5 = f; n5 < f + h; ++n5) {
                for (n4 = e; n4 < e + g; ++n4) {
                    int n6 = bi.a[n4][n5].a;
                    if (n6 > 0) {
                        bi.bl.a = --n6;
                        bl.a(n4 * 30 - j, n5 * 30 - k);
                        bl.a(graphics);
                    }
                    if ((n6 = bi.a[n4][n5].b) <= 0) continue;
                    bi.bm.a = --n6;
                    bm.a(n4 * 30 - j, n5 * 30 - k);
                    bm.a(graphics);
                }
            }
            if (this.c != -1 && ax.a((n4 = this.a * 30) + 15, (n5 = this.b * 30) + 15, 30, 30)) {
                if (bi.a[this.a][this.b].a != null && bi.a[this.a][this.b].a.d) {
                    n4 -= 10;
                }
                graphics.drawImage(b, n4 - j + (30 - b.getWidth()) / 2, n5 - k + (30 - b.getHeight()) / 2 + 6, 0);
            }
            if (g != null) {
                for (n3 = 0; n3 < g.size(); ++n3) {
                    ae ae2 = (ae)g.elementAt(n3);
                    n4 = ae2.a / 30;
                    n5 = ae2.b / 30;
                    if (!ax.b((byte)n4, (byte)n5)) continue;
                    ae2.a(graphics);
                }
            }
            if (a != null) {
                for (n3 = 0; n3 < a.size(); ++n3) {
                    az az2 = (az)a.elementAt(n3);
                    if (az2.e && (!az2.e || a != az2) || az2.e != 0 || !ax.b((byte)(az2.j ? 1 : 0), (byte)az2.k) || az2.c < 0 || (az2.f == 3 || az2.l >= 20) && az2.g) continue;
                    bi.bt.a = bi.c() ? 9 + az2.c : az2.c();
                    bt.a(az2.a() - bi.bt.c / 2 - j, az2.b() - bi.bt.d / 3 + 2 - k);
                    bt.a(graphics);
                }
            }
            if (bi.a() == 2 && c != null) {
                for (n3 = 0; n3 < c.size(); ++n3) {
                    ag ag2 = (ag)c.elementAt(n3);
                    if (ag2.c != 4 && ag2.c != 5) continue;
                    if (bx != null && ax.a(ag2.a * 30 + 15, ag2.b * 30 + 15, bi.bx.c, bi.bx.d)) {
                        if (ag2.c == 4) {
                            bi.bx.a = 0;
                            bx.a(ag2.a * 30 + 15 - bi.bx.c / 2 - j, ag2.b * 30 + 15 - bi.bx.d / 2 - k);
                            bx.a(graphics);
                        } else {
                            bi.bx.a = 1;
                            bx.a(ag2.a * 30 + 15 - bi.bx.c / 2 - j, ag2.b * 30 + 15 - bi.bx.d / 2 - k);
                            bx.a(graphics);
                        }
                    }
                    if (E == null || !ax.a(ag2.a * 30 + 15, ag2.b * 30 + 15, bi.E.c, bi.E.d)) continue;
                    if (ag2.c == 4) {
                        if (F == null) continue;
                        F.a(ag2.a * 30 + 15 - bi.F.c / 2 - j, ag2.b * 30 + 15 - bi.F.d / 2 - k);
                        if (bi.a((byte)0)) {
                            bi.F.a = 0;
                            F.a(graphics);
                            bi.F.a = S / 5 == 3 ? 1 : S / 5;
                        } else {
                            bi.F.a = 1;
                        }
                        F.a(graphics);
                        continue;
                    }
                    if (E == null) continue;
                    E.a(ag2.a * 30 + 15 - bi.E.c / 2 - j, ag2.b * 30 + 15 - bi.E.d / 2 - k);
                    if (bi.a((byte)1)) {
                        bi.E.a = 0;
                        E.a(graphics);
                        bi.E.a = S / 5 == 3 ? 1 : S / 5;
                    } else {
                        bi.E.a = 1;
                    }
                    E.a(graphics);
                }
            }
            this.W = 0;
            for (n5 = (int)f; n5 < f + h; ++n5) {
                for (n4 = (int)e; n4 < e + g; ++n4) {
                    if (bi.a[n4][n5].a == null) continue;
                    for (n3 = 0; n3 < bi.a[n4][n5].a.length; ++n3) {
                        if (bi.a[n4][n5].a[n3] == null || bi.a[n4][n5].a[n3].b) continue;
                        bi.a[n4][n5].a[n3].a(graphics);
                        ++this.W;
                    }
                }
            }
            for (n5 = (int)f; n5 < f + h; ++n5) {
                for (n4 = (int)e; n4 < e + g; ++n4) {
                    if (i == null) continue;
                    for (n3 = 0; n3 < i.size(); ++n3) {
                        br br2 = (br)i.elementAt(n3);
                        if (br2.j != n4 || br2.k != n5) continue;
                        br2.b(graphics);
                    }
                }
            }
            if (bi.a() == 2 && B != null && a != null && b != null) {
                if (a.e()) {
                    bi.B.a = 2;
                    B.a(bi.a.a - bi.B.c / 2 - j, bi.a.b - bi.B.d / 2 + 8 - k);
                    B.a(graphics);
                }
                if (b.e()) {
                    bi.B.a = 2;
                    B.a(bi.b.a - bi.B.c / 2 - j, bi.b.b - bi.B.d / 2 + 8 - k);
                    B.a(graphics);
                }
            }
            for (n5 = (int)j; n5 < j + l; ++n5) {
                for (n4 = (int)i; n4 < i + k; ++n4) {
                    if (n4 != 1 && n4 != c - 2 && n5 != 1 && n5 != d - 2) continue;
                    n3 = 0;
                    if (n5 == 1) {
                        n3 = 0;
                    } else if (n4 == c - 2) {
                        n3 = 1;
                    } else if (n5 == d - 2) {
                        n3 = 2;
                    } else if (n4 == 1) {
                        n3 = 3;
                    }
                    if (!ax.b((byte)n4, (byte)n5)) continue;
                    this.a(graphics, (byte)n4, (byte)n5, (byte)n3);
                    if (n4 == 1 && n5 == 1) {
                        this.a(graphics, (byte)n4, (byte)n5, (byte)3);
                        continue;
                    }
                    if (n4 == 1 && n5 == d - 2) {
                        this.a(graphics, (byte)n4, (byte)n5, (byte)3);
                        continue;
                    }
                    if (n4 == c - 2 && n5 == 1) {
                        this.a(graphics, (byte)n4, (byte)n5, (byte)1);
                        continue;
                    }
                    if (n4 != c - 2 || n5 != d - 2) continue;
                    this.a(graphics, (byte)n4, (byte)n5, (byte)2);
                }
                for (n4 = (int)i; n4 < i + k; ++n4) {
                    if (bi.a[n4][n5].a == null || !bi.a[n4][n5].a.g || !bi.a[n4][n5].a.a()) continue;
                    bi.a[n4][n5].a.a(graphics);
                }
                for (n4 = (int)i; n4 < i + k; ++n4) {
                    if (i == null) continue;
                    for (n3 = 0; n3 < i.size(); ++n3) {
                        br br3 = (br)i.elementAt(n3);
                        if (br3.b || br3.j != n4 || br3.k != n5) continue;
                        br3.a(graphics);
                    }
                }
                for (n4 = (int)i; n4 < i + k; ++n4) {
                    if (bi.a[n4][n5].a != null) {
                        for (n3 = 0; n3 < bi.a[n4][n5].a.length; ++n3) {
                            ax ax2;
                            if (bi.a[n4][n5].a[n3] == -1 || bi.a[n4][n5].a[n3] >= b.size() || (ax2 = (ax)b.elementAt(bi.a[n4][n5].a[n3])) == null || !ax2.b()) continue;
                            ax2.a(graphics);
                        }
                    }
                    if (ax.b((byte)n4, (byte)n5)) {
                        if (e != null) {
                            for (n3 = 0; n3 < e.size(); ++n3) {
                                bq bq2 = (bq)e.elementAt(n3);
                                if (bq2.a() || bq2.b != n4 || bq2.c != n5) continue;
                                bq2.a(graphics);
                            }
                        }
                        if (a != null) {
                            for (n3 = 0; n3 < a.size(); ++n3) {
                                ax ax3 = (ax)a.elementAt(n3);
                                if (ax3.j != n4 || ax3.k != n5 || !(ax3 instanceof az) || ((az)ax3).i()) continue;
                                ((az)ax3).a(graphics);
                            }
                        }
                        if (k != null) {
                            for (int i2 = 0; i2 < k.size(); ++i2) {
                                o o2 = (o)k.elementAt(i2);
                                if (o2.a == null || o2.a != n4 || o2.b != n5) continue;
                                o2.a.a(graphics, o2.a * 30 + o2.a.a.d / 2 - j, o2.b * 30 + o2.a.a.d / 2 - k);
                            }
                        }
                        if (i != null) {
                            for (n3 = 0; n3 < i.size(); ++n3) {
                                br br4 = (br)i.elementAt(n3);
                                if (!br4.b || br4.j != n4 || br4.k != n5) continue;
                                br4.a(graphics);
                            }
                        }
                        if (bi.a[n4][n5].a != null) {
                            for (n3 = 0; n3 < bi.a[n4][n5].a.length; ++n3) {
                                if (bi.a[n4][n5].a[n3] == null || !bi.a[n4][n5].a[n3].b) continue;
                                bi.a[n4][n5].a[n3].a(graphics);
                                ++this.W;
                            }
                        }
                        if (d != null) {
                            for (n3 = 0; n3 < d.size(); ++n3) {
                                aj aj2 = (aj)d.elementAt(n3);
                                if (aj2 == null || aj2.j != n4 || aj2.k != n5) continue;
                                aj2.a(graphics);
                            }
                        }
                        if (bi.a() == 2 && a != null && b != null) {
                            if (bi.a.j == n4 && bi.a.k == n5 && a.e()) {
                                a.a(graphics);
                            }
                            if (bi.b.j == n4 && bi.b.k == n5 && b.e()) {
                                b.a(graphics);
                            }
                        }
                        if (f != null) {
                            for (n3 = 0; n3 < f.size(); ++n3) {
                                bs bs2 = (bs)f.elementAt(n3);
                                if (bs2.b || bs2.j != n4 || bs2.k != n5) continue;
                                bs2.a(graphics);
                            }
                        }
                    }
                    if (bi.a[n4][n5].a != null && !bi.a[n4][n5].a.b && !bi.a[n4][n5].a.g && bi.a[n4][n5].a.a()) {
                        bi.a[n4][n5].a.a(graphics);
                    }
                    if (bi.a[n4][n5].b == null) continue;
                    for (n3 = 0; n3 < bi.a[n4][n5].b.length; ++n3) {
                        ax ax4;
                        if (bi.a[n4][n5].b[n3] == -1 || bi.a[n4][n5].b[n3] >= b.size() || (ax4 = (ax)b.elementAt(bi.a[n4][n5].b[n3])) == null || !ax4.b()) continue;
                        ax4.a(graphics);
                    }
                }
                for (n4 = (int)i; n4 < i + k; ++n4) {
                    if (bi.a[n4][n5].a == null || !bi.a[n4][n5].a.b || !bi.a[n4][n5].a.a()) continue;
                    bi.a[n4][n5].a.a(graphics);
                }
            }
            if (h != null) {
                for (n3 = 0; n3 < h.size(); ++n3) {
                    ba ba2 = (ba)h.elementAt(n3);
                    if (ba2.b || ba2.c) continue;
                    int n7 = 20;
                    n2 = 20;
                    if (ba2.a != null) {
                        n7 = ba2.a.a;
                        n2 = ba2.a.b;
                    }
                    if (!ax.a(ba2.a / 10, ba2.b / 10 - ba2.c / 5, n7, n2)) continue;
                    ba2.a(graphics);
                }
            }
            for (n5 = (int)j; n5 < j + l; ++n5) {
                for (n4 = (int)i; n4 < i + k; ++n4) {
                    int n8;
                    if (bi.a[n4][n5].a != null && bi.a[n4][n5].a.c && ax.a(n3 = bi.a[n4][n5].a.a + 45, n8 = bi.a[n4][n5].a.b + 45, bi.aF.c, bi.aF.d)) {
                        aq.a(graphics, bi.a[n4][n5].a);
                    }
                    if (bi.a[n4][n5].a != null && bi.a[n4][n5].a.e) {
                        bi.a(graphics, bi.a[n4][n5].a);
                    }
                    if (a != null) {
                        for (n3 = 0; n3 < a.size(); ++n3) {
                            az az3 = (az)a.elementAt(n3);
                            if (az3.j != n4 || az3.k != n5) continue;
                            az3.b(graphics);
                            if (!az3.i()) continue;
                            az3.a(graphics);
                        }
                    }
                    if (e != null) {
                        for (n3 = 0; n3 < e.size(); ++n3) {
                            bq bq3 = (bq)e.elementAt(n3);
                            if (!bq3.a() || bq3.b != n4 || bq3.c != n5) continue;
                            bq3.a(graphics);
                        }
                    }
                    if (f == null) continue;
                    for (n3 = 0; n3 < f.size(); ++n3) {
                        bs bs3 = (bs)f.elementAt(n3);
                        if (!bs3.b || bs3.j != n4 || bs3.k != n5) continue;
                        bs3.a(graphics);
                    }
                }
            }
            if (h != null) {
                for (n3 = 0; n3 < h.size(); ++n3) {
                    ba ba3 = (ba)h.elementAt(n3);
                    if (ba3.b || !ba3.c) continue;
                    int n9 = 20;
                    n2 = 20;
                    if (ba3.a != null) {
                        n9 = ba3.a.a;
                        n2 = ba3.a.b;
                    }
                    if (!ax.a(ba3.a / 10, ba3.b / 10 - ba3.c / 5, n9, n2)) continue;
                    ba3.a(graphics);
                }
            }
            if (bi.d()) {
                if (this.v != 0) {
                    if (!this.b()) {
                        ++this.u;
                    }
                    if (this.u > 7) {
                        this.u = 0;
                    }
                    int n10 = this.u / 2;
                    int n11 = this.v == 1 || this.v == 5 ? 0 : (this.v == 3 ? 2 : 1);
                    for (n4 = -j % bi.a[n11].c; n4 < be.c; n4 += bi.a[n11].c) {
                        for (n5 = -k % bi.a[n11].d; n5 < be.d; n5 += bi.a[n11].d) {
                            bi.a[n11].a = n10++;
                            a[n11].a(n4, n5);
                            a[n11].a(graphics);
                            if (n10 <= 3) continue;
                            n10 = 0;
                        }
                    }
                    if (!this.b() && be.a.nextInt(3 - n11) == 0) {
                        bi.l();
                        if (this.v == 3) {
                            bi.l();
                        }
                    }
                }
                if (!this.b()) {
                    --this.t;
                    if (this.t < 0) {
                        this.t = this.v == 5 ? be.a.nextInt(600) + 300 : (this.v == 2 ? be.a.nextInt(350) + 150 : (this.v == 1 || this.v == 3 ? 30 : 20));
                        ++this.v;
                        if (this.v > 5) {
                            this.v = 0;
                        }
                    }
                    if (this.v == 3 && this.w == -1 && this.t > 10 && be.a.nextInt(50) == 0) {
                        this.w = be.a.nextInt(this.t - 5) + 5;
                    }
                }
            }
            if (a != null) {
                s.a(graphics);
            }
            if (bi.d() && this.w != -1 && this.v == 3 && (this.t == this.w || this.t == this.w - 2)) {
                graphics.setColor(255, 255, 255);
                graphics.fillRect(0, 0, be.c, be.d);
                if (this.t == this.w - 2) {
                    this.w = -1;
                    be.a.a(be.x, 0);
                }
            }
            if (a != null) {
                if (bi.a.a == 1 || bi.a.a == 4) {
                    bi.a(graphics, 3);
                    bi.a.a = (byte)(bi.a.a - 1);
                } else if (bi.a.a == 2 || bi.a.a == 3) {
                    bi.a(graphics, 2);
                    bi.a.a = (byte)(bi.a.a - 1);
                } else {
                    bi.c(graphics);
                }
            }
            if (this.c != -1) {
                n4 = this.a * 30;
                n5 = this.b * 30;
                if (ax.a(n4 + 15, n5 + 15, 30, 30)) {
                    n4 -= j;
                    n5 += -k + (30 - b.getHeight()) / 2 + (this.d <= 5 ? this.d - 10 : -this.d - 1);
                    if (bi.a[this.a][this.b].a != null && bi.a[this.a][this.b].a.d) {
                        n4 -= 10;
                    }
                    l.h.a = 0;
                    l.h.b = 0;
                    l.h.a(n4 + (30 - l.h.c) / 2, n5);
                    l.h.a(graphics);
                    if (this.c == 1 || this.c == 2) {
                        if (this.a) {
                            bi.bD.a = this.c - 1;
                            bD.a(n4 + (30 - bi.bD.c) / 2, n5 - bi.bD.d);
                            bD.a(graphics);
                        }
                    } else if (this.c == 3 && this.a == bi.a.j && this.b == bi.a.k) {
                        bi.bD.a = 2;
                        bD.a(n4 + (30 - bi.bD.c) / 2, n5 - bi.bD.d);
                        bD.a(graphics);
                    }
                } else {
                    int n12 = (int)(a % 8L);
                    if (n12 > 4) {
                        n12 = 8 - n12;
                    }
                    int n13 = n12 + -3;
                    n5 += -k + 15;
                    n3 = 0;
                    if ((n4 += -j + 15) < 0) {
                        n2 = l.h.c - 7;
                        if (n5 < 0) {
                            l.h.a = 10;
                            l.h.b = 0;
                            l.h.a(n13, n13);
                            n3 = l.h.d - 15;
                            n2 -= 3;
                        } else if (n5 > be.d) {
                            l.h.a = 10;
                            l.h.b = 6;
                            l.h.a(n13, be.d - l.h.d - n13);
                            n3 = -c.getHeight() + 8;
                            n2 -= 8;
                        } else {
                            l.h.a = 0;
                            l.h.b = 5;
                            l.h.a(n13, n5 - l.h.d / 2);
                            n3 = (l.h.d - c.getHeight()) / 2;
                        }
                    } else if (n4 > be.c) {
                        n2 = -c.getWidth() + 7;
                        if (n5 < 0) {
                            l.h.a = 10;
                            l.h.b = 5;
                            l.h.a(be.c - l.h.c - n13, n13);
                            n3 = l.h.d - 10;
                            n2 += 8;
                        } else if (n5 > be.d) {
                            l.h.a = 10;
                            l.h.b = 3;
                            l.h.a(be.c - l.h.c - n13, be.d - l.h.d - n13);
                            n3 = -c.getHeight() + 11;
                            n2 += 4;
                        } else {
                            l.h.a = 0;
                            l.h.b = 6;
                            l.h.a(be.c - l.h.c - n13, n5 - l.h.d / 2);
                            n3 = (l.h.d - c.getHeight()) / 2;
                        }
                    } else {
                        n2 = (l.h.c - c.getWidth()) / 2;
                        if (n5 < 0) {
                            l.h.a = 0;
                            l.h.b = 3;
                            l.h.a(n4 - l.h.c / 2, n13);
                            n3 = l.h.d - 7;
                        } else if (n5 > be.d) {
                            l.h.a = 0;
                            l.h.b = 0;
                            l.h.a(n4 - l.h.c / 2, be.d - l.h.d - n13);
                            n3 = -c.getHeight() + 7;
                        }
                    }
                    l.h.a(graphics);
                    graphics.drawImage(c, n2 + l.h.e, n3 + l.h.f, 0);
                }
            }
            if (a != null) {
                for (n3 = 0; n3 < 4; ++n3) {
                    this.c[n3] = -3;
                }
                for (n3 = 0; n3 < a.size(); ++n3) {
                    az az4 = (az)a.elementAt(n3);
                    if (az4 == a || !az4.q || az4.e != 0 || az4.j <= 0) continue;
                    n4 = az4.a() - j;
                    n5 = az4.b() - k;
                    int n14 = az4.c == -1 ? (b.a(az4, a) ? 2 : 9) : az4.c();
                    if (n4 < 0) {
                        if (n5 < 0) {
                            l.h.a = n14 + 9 + 1;
                            l.h.b = 0;
                            l.h.a(this.c[0], this.c[0]);
                            this.c[0] = this.c[0] + 3;
                        } else if (n5 > be.d) {
                            l.h.a = n14 + 9 + 1;
                            l.h.b = 6;
                            l.h.a(this.c[1], be.d - l.h.d - this.c[1]);
                            this.c[1] = this.c[1] + 3;
                        } else {
                            l.h.a = n14;
                            l.h.b = 5;
                            l.h.a(-3, n5 - l.h.d / 2);
                        }
                    } else if (n4 > be.c) {
                        if (n5 < 0) {
                            l.h.a = n14 + 9 + 1;
                            l.h.b = 5;
                            l.h.a(be.c - l.h.c - this.c[2], this.c[2]);
                            this.c[2] = this.c[2] + 3;
                        } else if (n5 > be.d) {
                            l.h.a = n14 + 9 + 1;
                            l.h.b = 3;
                            l.h.a(be.c - l.h.c - this.c[3], be.d - l.h.d - this.c[3]);
                            this.c[3] = this.c[3] + 3;
                        } else {
                            l.h.a = n14;
                            l.h.b = 6;
                            l.h.a(be.c - l.h.c - -3, n5 - l.h.d / 2);
                        }
                    } else if (n5 < 0) {
                        l.h.a = n14;
                        l.h.b = 3;
                        l.h.a(n4 - l.h.c / 2, -3);
                    } else {
                        if (n5 <= be.d) continue;
                        l.h.a = n14;
                        l.h.b = 0;
                        l.h.a(n4 - l.h.c / 2, be.d - l.h.d - -3);
                    }
                    l.h.a(graphics);
                }
            }
            if (bi.a() == 2) {
                l.h.b = 0;
                for (n3 = 0; n3 < 2; ++n3) {
                    br br5 = n3 == 0 ? a : b;
                    if (br5 == null) continue;
                    l.h.a = n3 + 20;
                    n4 = br5.a() - j;
                    n5 = br5.b() - k;
                    if (n4 < 0) {
                        if (n5 < 0) {
                            l.h.a(this.c[0], this.c[0]);
                            this.c[0] = this.c[0] + 3;
                        } else if (n5 > be.d) {
                            l.h.a(this.c[1], be.d - l.h.d - this.c[1]);
                            this.c[1] = this.c[1] + 3;
                        } else {
                            l.h.a(0, n5 - l.h.d / 2);
                        }
                    } else if (n4 > be.c) {
                        if (n5 < 0) {
                            l.h.a(be.c - l.h.c - this.c[2], this.c[2]);
                            this.c[2] = this.c[2] + 3;
                        } else if (n5 > be.d) {
                            l.h.a(be.c - l.h.c - this.c[3], be.d - l.h.d - this.c[3]);
                            this.c[3] = this.c[3] + 3;
                        } else {
                            l.h.a(be.c - l.h.c, n5 - l.h.d / 2);
                        }
                    } else if (n5 < 0) {
                        l.h.a(n4 - l.h.c / 2, 0);
                    } else {
                        if (n5 <= be.d) continue;
                        l.h.a(n4 - l.h.c / 2, be.d - l.h.d);
                    }
                    l.h.a(graphics);
                }
            }
            if (this.n) {
                for (n4 = (int)e; n4 < e + g; ++n4) {
                    for (n5 = (int)f; n5 < f + h; ++n5) {
                        graphics.setColor(0xAAAAAA);
                        graphics.drawLine((n4 + 1) * 30 - j, n5 * 30 - k, (n4 + 1) * 30 - j, (n5 + 1) * 30 - k);
                        graphics.drawLine(n4 * 30 - j, (n5 + 1) * 30 - k, (n4 + 1) * 30 - j, (n5 + 1) * 30 - k);
                        if (b.a == null) continue;
                        graphics.setColor(0xFFAAAA);
                        graphics.drawString(b.a[n4][n5] != 0 ? "" + b.a[n4][n5] : "", n4 * 30 + 5 - j, n5 * 30 + 5 - k, 0);
                        graphics.setColor(0xAAAAFF);
                        graphics.drawString(b.b[n4][n5] != 0 ? "" + b.b[n4][n5] : "", n4 * 30 + 15 - j, n5 * 30 + 15 - k, 0);
                    }
                }
            }
            if (this.a != null) {
                this.a.a(graphics);
            }
            if (this.p > 0) {
                int n15 = this.p > 60 ? 80 - this.p : (this.p <= 20 ? this.p : 20);
                be.a.a(graphics, this.b, be.c - 1, be.d - n15, -1, 1);
            }
            if (this.h) {
                long l2 = this.g / 60000L;
                String string = l2 < 10L ? "0" : "";
                string = string + l2 + ":";
                long l3 = this.g % 60000L / 1000L;
                if (l3 < 10L) {
                    string = string + "0";
                }
                string = string + l3;
                if (l2 == 0L && l3 <= 15L && l3 > 1L) {
                    if (this.q == 0) {
                        this.q = 1;
                        this.r = 10;
                    } else if (this.q < 0) {
                        ++this.q;
                    }
                } else {
                    i = true;
                }
                if (l2 == 0L && l3 == 0L) {
                    Object var19_55 = null;
                    long l4 = 0L;
                    Object var22_57 = null;
                    l4 = bi._n();
                    boolean bl2 = i = l4 % 1000L > 500L;
                }
                if (i) {
                    if (this.q > 0) {
                        this.q += this.r;
                        --this.r;
                        if (this.q < 0) {
                            this.q = -a << 1;
                            this.r = 0;
                        }
                    }
                    be.a.a(graphics, string, be.c / 2, be.d - be.a.a() - 1 - (this.q >= 0 ? this.q : 0) / 10, -1, 2);
                }
            }
            if (!bi.c() && this.j) {
                this.b(graphics);
            }
            if (bi.c() && ay.e) {
                int n16 = 0;
                for (n2 = 0; n2 < k.size(); ++n2) {
                    o o3 = (o)k.elementAt(n2);
                    n16 += o3.d;
                }
                String string = bq.a(-1) + "" + (n16 - az.c);
                be.a.a(graphics, string, be.c - string.length() * be.a.b, 12, -1, 2);
            }
            if (a.a((byte)-1, (byte)-1, false, false)) {
                w.c = !w.c ? 4 : 0;
                w.a = a + 50L;
                w.b = false;
                w.b = 0;
                w.a = 2;
            }
            if (w.a && w.a != 0L && a <= w.a) {
                w.b = true;
                if (a >= w.a - (long)w.a) {
                    w.b = 5;
                    --w.a;
                }
                for (int i3 = 3; i3 >= 0; --i3) {
                    int n17 = !w.c && 3 - i3 == 0 ? w.b + 4 : w.b + 3 - i3;
                    if (bi.c() && 3 - i3 == 1 || w.c != -1 && w.c != n17 - w.b) continue;
                    bi.bA.a = n17;
                    bA.a(g[n17], h[n17]);
                    bA.a(graphics);
                }
            }
            if (bi.a() == 2 && !this.j) {
                String string = bi.a((byte)0) ? "^17~" : "^16~";
                string = string + be.a.c + "~ " + this.f[0];
                be.a.a(graphics, string, 1, 30, -1, 0);
                string = bi.a((byte)1) ? "^19~" : "^18~";
                string = string + be.a.c + "~ " + this.f[1];
                be.a.a(graphics, string, 1, 50, -1, 0);
            }
            if (!bi.c() && !this.j) {
                String string = "^9~" + be.a.c + "~ " + bi.a.a;
                int n18 = be.a.a("^9~~ " + bi.a.a) + 1;
                int n19 = n18 = n18 > be.a.a("^39~~ " + bi.a.d) + 1 ? n18 : be.a.a("^9~~ " + bi.a.d) + 1;
                if (be.a()) {
                    n18 = n18 > be.a.a("^20~~ " + this.f[bi.a.c]) + 1 ? n18 : be.a.a("^20~~ " + this.f[bi.a.c]) + 1;
                }
                be.a.a(graphics, string, be.c - n18, 30, -1, 0);
                string = "^39~" + be.a.c + "~ " + bi.a.d;
                be.a.a(graphics, string, be.c - n18, 50, n18, 0);
                if (bi.a() != 2 && be.a()) {
                    string = "^20~" + be.a.c + "~ " + this.f[bi.a.c];
                    be.a.a(graphics, string, be.c - n18, 70, n18, 0);
                }
            }
            if (this.m != 0) {
                if (this.m == 1) {
                    graphics.drawString("OcM: " + (be.y - be.z) + "/" + be.y + "kb (" + be.A + "kb)", 3, be.d - (be.a.getHeight() << 1) - 2, 0);
                    graphics.drawString("FPS: " + a + "/" + b + "(" + this.m + ")", 3, be.d - be.a.getHeight() - 2, 0);
                } else if (this.m == 2) {
                    graphics.drawString("Ping: " + this.k + " RcvFnc: " + this.T + "(" + this.E + ")", 3, be.d - be.a.getHeight() - 2, 0);
                    graphics.drawString("Thds: " + Thread.activeCount(), 3, be.d - (be.a.getHeight() << 1) - 2, 0);
                    graphics.drawString("Queue: " + (b ? this.a.b() : this.a.b()), 3, be.d - be.a.getHeight() * 3 - 2, 0);
                } else if (this.m == 3) {
                    int n20 = 1;
                    if (a != null) {
                        n20 = 2;
                        graphics.drawString("X: " + (int)(bi.a.j ? 1 : 0) + " Y: " + bi.a.k, 3, be.d - be.a.getHeight() * 1 - 2, 0);
                    }
                    int n21 = n20;
                    n20 = (byte)(n20 + 1);
                    graphics.drawString("Phys: " + this.U + " (" + this.V + ") [" + this.W + "]", 3, be.d - be.a.getHeight() * n21 - 2, 0);
                    int n22 = n20;
                    n20 = (byte)(n20 + 1);
                    graphics.drawString("Clds: " + bs.a, 3, be.d - be.a.getHeight() * n22 - 2, 0);
                    graphics.drawString("Dbg: " + this.d, 3, be.d - be.a.getHeight() * n20 - 2, 0);
                }
            }
            if (this.g) return;
            if (!this.f) {
                int n23;
                if (a == null || bi.a.p > 0) return;
                l.a(graphics, 1, "", false);
                if (bi.c() || bi.a.a == -1L || a - bi.a.a > 200L) return;
                if (be.c <= 132 && be.d < 160) {
                    n23 = 20;
                } else {
                    n23 = (be.d - l.f.d) / 2 - 20;
                    n23 += l.f.d;
                }
                boolean bl3 = false;
                for (int i4 = (int)(3L - (a - bi.a.a) / 50L); i4 >= 0; --i4) {
                    if ((long)i4 == 3L - (a - bi.a.a) / 50L) {
                        if ((a - bi.a.a) / 13L % 2L == 0L) {
                            bl3 = !bl3;
                        }
                    } else {
                        bl3 = false;
                    }
                    if (bl3) continue;
                    graphics.drawImage(l.d, (be.c - l.d.getWidth() * 6 >> 1) + l.d.getWidth() * (i4 + 1), n23 + (l.d.getHeight() >> 2), 0);
                }
                return;
            }
            l.a(graphics, 2, "", false);
            return;
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "ex paint " + exception;
        }
    }

    private static void c(Graphics graphics) {
        int n2;
        if (bq != null) {
            bi.bq.a = 1;
            bq.a(0, 0);
            bq.a(graphics);
            bi.bq.a = 2;
            bq.a(be.c - 88, 0);
            bq.a(graphics);
            bi.bq.a = 3;
            bq.a(be.c - 88, be.d - 88);
            bq.a(graphics);
            bi.bq.a = 0;
            bq.a(0, be.d - 88);
            bq.a(graphics);
        }
        if (bs != null && be.d - 176 >= 4) {
            for (n2 = 0; n2 < (be.d - 176) / 4; ++n2) {
                bi.bs.a = 1;
                bs.a(0, 88 + (n2 << 2));
                bs.a(graphics);
                bi.bs.a = 0;
                bs.a(be.c - 88, 88 + (n2 << 2));
                bs.a(graphics);
            }
        }
        if (br != null && be.c - 176 >= 4) {
            for (n2 = 0; n2 < (be.c - 176) / 4; ++n2) {
                bi.br.a = 1;
                br.a(88 + (n2 << 2), 0);
                br.a(graphics);
                bi.br.a = 0;
                br.a(88 + (n2 << 2), be.d - 88);
                br.a(graphics);
            }
        }
    }

    private static void a(Graphics graphics, int n2) {
        if (bp != null) {
            int n3;
            bi.bp.a = (n2 << 2) + 3;
            for (n3 = 0; n3 < be.d; n3 += bi.bp.d) {
                bp.a(0, n3);
                bp.a(graphics);
            }
            bi.bp.a = (n2 << 2) + 1;
            for (n3 = 0; n3 < be.d; n3 += bi.bp.d) {
                bp.a(be.c - bi.bp.c, n3);
                bp.a(graphics);
            }
            bi.bp.a = n2 << 2;
            for (n3 = 0; n3 < be.c; n3 += bi.bp.c) {
                bp.a(n3, 0);
                bp.a(graphics);
            }
            bi.bp.a = (n2 << 2) + 2;
            for (n3 = 0; n3 < be.c; n3 += bi.bp.c) {
                bp.a(n3, be.d - bi.bp.d);
                bp.a(graphics);
            }
        }
    }

    private static void l() {
        int n2 = be.a.nextInt(be.c) + j;
        int n3 = be.a.nextInt(be.d) + k;
        ba ba2 = new ba(by, n2, n3, 12, true, 1);
        ba2.a.a(new byte[]{0, 1, 2, 3, 4}, false, false, (byte)1);
    }

    public final void b(int n2) {
        if (be.d) {
            this.d();
            return;
        }
        if (n2 == be.C || n2 == be.E) {
            w.a.a();
            if (this.g) {
                be.a.d(this.h && this.g <= 0L);
                return;
            }
            be.a.h();
            return;
        }
        if (n2 == be.D || n2 == be.F) {
            w.a.a();
            if (this.g) {
                be.a.d(this.h && this.g <= 0L);
                return;
            }
            if (!this.m) {
                this.m = true;
                return;
            }
        }
        if (this.m) {
            if ((n2 == be.D || n2 == be.F) && this.m) {
                this.c(n2);
                return;
            }
            if (n2 == 49) {
                this.c = this.c + "1";
            } else if (n2 == 50) {
                this.c = this.c + "2";
            } else if (n2 == 51) {
                this.c = this.c + "3";
            } else if (n2 == 52) {
                this.c = this.c + "4";
            } else if (n2 == 53) {
                this.c = this.c + "5";
            } else if (n2 == 54) {
                this.c = this.c + "6";
            } else if (n2 == 55) {
                this.c = this.c + "7";
            } else if (n2 == 56) {
                this.c = this.c + "8";
            } else if (n2 == 57) {
                this.c = this.c + "9";
            } else if (n2 == 48) {
                this.c = this.c + "0";
            } else if (n2 == 42) {
                this.c = this.c + "*";
            } else if (n2 == 35) {
                this.c = this.c + "#";
            }
            if (this.c.length() > 30) {
                this.m = false;
                this.c = "";
            }
            return;
        }
        int n3 = w.a.getGameAction(n2);
        if (this.g && (n3 == 8 || n2 == be.K)) {
            be.a.d(this.h && this.g <= 0L);
            return;
        }
        if (!this.b()) {
            if (n2 == 57 && !bi.c() && this.n == 0) {
                boolean bl2 = this.j = !this.j;
                if (this.j) {
                    this.j();
                } else {
                    this.j = true;
                    this.i();
                }
            }
            if (n2 == 35 && a != null) {
                this.i();
                be.a.a(a);
                return;
            }
            if (n3 == 8 || n2 == be.K) {
                if (this.j && !bi.c()) {
                    this.i();
                } else {
                    this.t = (byte)2;
                }
            }
            if (n2 == be.L || n2 == be.M) {
                if (this.j && !bi.c()) {
                    this.i();
                } else {
                    this.u = (byte)2;
                }
            }
            if (n2 == be.N || n2 == be.O) {
                this.v = (byte)2;
            }
        }
        if (n3 == 6 || n2 == be.G) {
            this.p = (byte)2;
        }
        if (n3 == 2 || n2 == be.H) {
            this.q = (byte)2;
        }
        if (n3 == 1 || n2 == be.I) {
            this.r = (byte)2;
        }
        if (n3 == 5 || n2 == be.J) {
            this.s = (byte)2;
        }
    }

    public final void c(int n2) {
        if (be.d) {
            this.d();
            return;
        }
        if (n2 == be.D || n2 == be.F) {
            this.m = false;
            bi bi2 = this;
            if (bi2.c != null) {
                try {
                    int n3;
                    if (bi2.c.length() <= 0) {
                        bi2.c = "";
                        return;
                    }
                    if (bi2.c.equals("#*")) {
                        bi2.m = bi2.m != 0 ? (byte)0 : 1;
                        bi2.c = "";
                    }
                    if (bi2.m != 0) {
                        if (bi2.c.equals("*")) {
                            bi2.m = (byte)(bi2.m + 1);
                            if (bi2.m > 3) {
                                bi2.m = 1;
                            }
                            bi2.c = "";
                        }
                        if (bi2.c.equals("#")) {
                            bi2.n = !bi2.n;
                            bi2.c = "";
                        }
                        if (bi2.c.startsWith("321456987")) {
                            if (bi2.c.equals("321456987")) {
                                l = false;
                            } else {
                                l = true;
                                n3 = Integer.parseInt(bi2.c.substring(9, bi2.c.length()), 10);
                                if (n3 < 5) {
                                    l = false;
                                }
                                if (n3 > 20) {
                                    l = false;
                                }
                                if (l) {
                                    o = (byte)(n3 / 4);
                                    H = 1000 / (o << 2);
                                }
                            }
                            if (!l) {
                                o = (byte)6;
                                H = 1000 / (o << 2);
                            }
                            bi2.c = "";
                        }
                        if ((b || bi.c()) && bi2.c.startsWith("2580789")) {
                            if (bi2.c.equals("2580789")) {
                                a = (az)a.elementAt(0);
                                bi.a(a, false);
                            } else {
                                n3 = Integer.parseInt(bi2.c.substring(7, bi2.c.length()), 10);
                                az az2 = az.a((byte)n3);
                                if (az2 != null && az2.a != null) {
                                    a = az2;
                                    bi.a(a, false);
                                }
                            }
                            bi2.c = "";
                        }
                    }
                    if (bi.c()) {
                        if (bi2.c.equals("2580456")) {
                            if (a != null) {
                                bi.a.p = -1;
                            }
                            bi2.c = "";
                        }
                        if (bi2.c.equals("32147*0#98")) {
                            if (a != null) {
                                if (bi.a.a != null) {
                                    n3 = 0;
                                    while (n3 < bi.a.a.length) {
                                        int n4 = n3++;
                                        bi.a.a[n4] = bi.a.a[n4] + 50;
                                    }
                                }
                                if (bi.a.d != null) {
                                    n3 = 0;
                                    while (n3 < bi.a.d.length) {
                                        int n5 = n3++;
                                        bi.a.d[n5] = bi.a.d[n5] + 50;
                                    }
                                }
                            }
                            bi2.c = "";
                        }
                        if (bi2.c.startsWith("147*0#")) {
                            n3 = Integer.parseInt(bi2.c.substring(6, bi2.c.length()), 10);
                            be.e = (byte)(n3 - 1);
                            bi.a(true);
                            bi2.c = "";
                        }
                    }
                }
                catch (Exception exception) {}
                bi2.c = "";
            }
            return;
        }
        int n6 = w.a.getGameAction(n2);
        int n7 = n2;
        int n8 = n6;
        bi bi3 = this;
        int n9 = -1;
        if (n8 == 6 || n7 == be.G) {
            n9 = 0;
            bi3.p = 1;
        }
        if (n8 == 2 || n7 == be.H) {
            n9 = 1;
            bi3.q = 1;
        }
        if (n8 == 1 || n7 == be.I) {
            n9 = 2;
            bi3.r = 1;
        }
        if (n8 == 5 || n7 == be.J) {
            n9 = 3;
            bi3.s = 1;
        }
        int n10 = n9;
        if (!this.b()) {
            if (a != null && a.h() && n10 != -1) {
                Object var7_11 = null;
                long l2 = 0L;
                Object var10_13 = null;
                this.j = l2 = bi._n();
                a.c();
            }
            if ((n6 == 8 || n2 == be.K) && this.t != 0) {
                this.t = 1;
            }
            if ((n2 == be.L || n2 == be.M) && this.u != 0) {
                this.u = 1;
            }
        }
    }

    private static boolean e() {
        Object object;
        Object var11_4;
        InputStream inputStream;
        Class<?> clazz;
        String string;
        FilterInputStream filterInputStream = null;
        try {
            string = "/config.cfg";
            clazz = ((Object)((Object)midlet.inst)).getClass();
            inputStream = null;
            var11_4 = null;
            inputStream = bi._m(clazz, string);
            filterInputStream = new DataInputStream(inputStream);
            object = as.a((DataInputStream)filterInputStream);
            if (!((String)object).equals("[XXXYAKAS]")) {
                throw new Exception();
            }
            as.a((DataInputStream)filterInputStream);
            be.b = new Vector();
            be.b.addElement(new Vector());
            be.b.addElement(new Vector());
            int n2 = -1;
            String string2 = "";
            int n3 = 0;
            boolean n4 = false;
            while ((object = as.a((DataInputStream)filterInputStream)) != null) {
                if (((String)object).equals("")) continue;
                if (((String)object).equals("[GROUND]")) {
                    n2 = 0;
                    continue;
                }
                if (((String)object).equals("[TRAILS]")) {
                    n2 = 1;
                    continue;
                }
                if (((String)object).equals("[WALLS]")) {
                    n2 = 2;
                    continue;
                }
                if (((String)object).equals("[OBJECTS]")) {
                    n2 = 3;
                    continue;
                }
                if (((String)object).equals("[SPECIAL]")) {
                    n2 = 4;
                    continue;
                }
                if (n2 == 0 || n2 == 1) continue;
                if (n2 == 2) {
                    Object object2;
                    Object object3;
                    if (((String)object).equals("")) {
                        object3 = null;
                    } else {
                        String[] stringArray;
                        int n5 = ((String)object).indexOf("=");
                        if (n5 != -1) {
                            String[] stringArray2 = new String[2];
                            stringArray = stringArray2;
                            stringArray[1] = null;
                            stringArray2[0] = null;
                            stringArray[0] = ((String)object).substring(0, n5).trim();
                            stringArray[1] = ((String)object).substring(n5 + 1, ((String)object).length()).trim();
                            object3 = stringArray;
                        } else {
                            String[] stringArray3 = new String[2];
                            stringArray = stringArray3;
                            stringArray3[0] = object;
                            stringArray[1] = "";
                            object3 = object = stringArray;
                        }
                    }
                    if (object3 == null || object[0].equals("file")) continue;
                    if (object[0].equals("type")) {
                        string2 = object[1];
                        continue;
                    }
                    if (object[0].equals("frames")) {
                        Integer.parseInt(object[1], 10);
                        continue;
                    }
                    if (object[0].equals("delta")) {
                        int[] nArray = as.a(object[1]);
                        object = nArray;
                        n3 = nArray[0];
                        object2 = object[1];
                        continue;
                    }
                    if (object[0].equals("size")) {
                        as.a((String)object[1]);
                        continue;
                    }
                    if (!((String)object[0]).equals("end")) continue;
                    ((Vector)be.b.elementAt(0)).addElement(new int[]{n3, (int)object2, 0});
                    ((Vector)be.b.elementAt(1)).addElement(new String(string2));
                    string2 = "";
                    object2 = 0;
                    n3 = 0;
                    continue;
                }
                if (n2 != 3) continue;
            }
            filterInputStream.close();
        }
        catch (Exception exception) {
            try {
                if (filterInputStream != null) {
                    filterInputStream.close();
                }
            }
            catch (Exception exception2) {}
            return false;
        }
        if (be.a == null) {
            try {
                string = "/objects.cfg";
                clazz = ((Object)((Object)midlet.inst)).getClass();
                inputStream = null;
                var11_4 = null;
                inputStream = bi._m(clazz, string);
                filterInputStream = new DataInputStream(inputStream);
                object = as.a((DataInputStream)filterInputStream);
                if (((String)object).equals("[XXXYAKAS]")) {
                    be.a = new Vector();
                    while (object != null && (object = as.a((DataInputStream)filterInputStream)) != null) {
                        if (((String)object).equals("")) continue;
                        if (((String)object).startsWith("[group#")) {
                            be.a.addElement(object);
                            continue;
                        }
                        int[] nArray = as.a((String)object);
                        be.a.addElement(nArray);
                    }
                } else {
                    return false;
                }
                filterInputStream.close();
            }
            catch (Exception exception) {
                try {
                    filterInputStream.close();
                }
                catch (Exception exception3) {}
                return false;
            }
        }
        return true;
    }

    public static int a(int n2, int n3) {
        if (n2 == -1 || n3 == -1 || be.a == null) {
            return -1;
        }
        int n4 = 0;
        boolean bl2 = false;
        for (int i2 = 0; i2 < be.a.size(); ++i2) {
            if (!bl2) {
                String string;
                int n5;
                if (!(be.a.elementAt(i2) instanceof String) || (n5 = Integer.parseInt((string = (String)be.a.elementAt(i2)).substring(7, string.length() - 1), 10)) != n2) continue;
                bl2 = true;
                n4 = 0;
                continue;
            }
            if (n4 == n3) {
                return i2;
            }
            ++n4;
        }
        return -1;
    }

    public static ax a(int n2, int n3, int n4) {
        try {
            ax ax2;
            int n5;
            if (bi.a[n2][n3].a != null) {
                for (n5 = 0; n5 < bi.a[n2][n3].a.length; ++n5) {
                    if (bi.a[n2][n3].a[n5] == -1) continue;
                    ax2 = (ax)b.elementAt(bi.a[n2][n3].a[n5]);
                    if (ax2.h != n4) continue;
                    return ax2;
                }
            }
            if (bi.a[n2][n3].b != null) {
                for (n5 = 0; n5 < bi.a[n2][n3].b.length; ++n5) {
                    if (bi.a[n2][n3].b[n5] == -1) continue;
                    ax2 = (ax)b.elementAt(bi.a[n2][n3].b[n5]);
                    if (ax2.h != n4) continue;
                    return ax2;
                }
            }
        }
        catch (Exception exception) {}
        return null;
    }

    private static void b(boolean bl2) {
        int n2 = -1;
        int n3 = bl2 ? bi.a.m : bi.a.n;
        if (n3 == -1) {
            return;
        }
        if (n3 < 14) {
            if (bi.a.a[n3] != 0) {
                return;
            }
        } else {
            if (bi.a.d[n3 - 14] == 0) {
                bi.a.n = -1;
            }
            return;
        }
        for (n3 = 0; n3 < bq.e.length; ++n3) {
            if (bi.a.a[bq.e[n3]] == 0 || bq.e[n3] == bi.a.m || bq.e[n3] == bi.a.n) continue;
            n2 = bq.e[n3];
            break;
        }
        if (bl2) {
            bi.a.m = n2;
            return;
        }
        bi.a.n = n2;
    }

    private static void m() {
        if (b == null) {
            return;
        }
        for (int i2 = 0; i2 < b.size(); ++i2) {
            ax ax2 = (ax)b.elementAt(i2);
            if (ax2 == null || ax2.h < 3 || ax2.h > 5 || ax2.i >= 2) continue;
            br br2 = br.a(ax2.j, ax2.k);
            if (br2 != null) {
                if (ax2.h == 3) {
                    if (br2.a == 4) {
                        continue;
                    }
                } else if (ax2.h != 4 ? ax2.h == 5 && br2.a == 10 : br2.a == 7) continue;
            }
            ax2.i = (byte)(ax2.i + 2);
        }
    }

    public final void a(int n2, boolean bl2) {
        az az2 = az.a((byte)n2);
        if (az2 != null) {
            if (bl2) {
                az2.a = -1L;
                return;
            }
            az2.a = 0L;
        }
    }

    public static void b(int n2, int n3) {
        if (a == null || a == null) {
            return;
        }
        if (a.size() <= 1) {
            return;
        }
        az az2 = az.a((byte)n3);
        if (az2 == a) {
            be.c += (long)n2;
        }
    }

    public static void d(int n2) {
        try {
            if (n2 == 0) {
                if (aB != null) {
                    return;
                }
                aB = be.a("wood_walls.png", 55, 55);
                if (!be.l) {
                    aC = be.a("wood_walls_craters.png", 35, 35);
                }
            } else if (n2 == 1) {
                if (aD != null) {
                    return;
                }
                aD = be.a("gates.png", 110, 80);
            } else if (n2 == 2) {
                if (aE != null) {
                    return;
                }
                aE = be.a("house_bottom.png", 150, 150);
                aF = be.a("house_top.png", 150, 150);
                aG = be.a("bombaka_house_bottom.png", 150, 150);
                aH = be.a("bombaka_house_top.png", 150, 150);
            } else if (n2 == 3) {
                if (aI != null) {
                    return;
                }
                aI = be.a("well.png", 81, 65);
                aJ = be.a("well_bail.png", 30, 34);
            } else if (n2 == 4) {
                if (bg != null) {
                    return;
                }
                bg = be.a("box.png", 60, 60);
            } else if (n2 == 6) {
                if (aM != null) {
                    return;
                }
                String string = be.m && !be.l ? "_bm" : "";
                aM = be.a("chars/bombaka.png", 30, 30);
                aK = be.a("chars/bombaka_spawn.png", 40, 40);
                aO = be.a("chars/death/bombaka_flow.png", 30, 30);
                if (!be.l) {
                    aN = be.a("chars/death/bombaka_skulls" + string + ".png", 30, 30);
                    aP = be.a("chars/death/bombaka_parts" + string + ".png", 22, 22);
                    aL = be.a("chars/bombaka_spawn_crater.png", 40, 40);
                    aQ = be.a("fx/bombaka_eyes_rolling.png", 18, 7);
                }
            } else if (n2 == 7) {
                if (aX != null) {
                    return;
                }
                aX = be.a("chars/cannon.png", 54, 54);
                aY = be.a("chars/death/cannon.png", 54, 54);
                if (!be.l) {
                    aZ = be.a("chars/death/cannon_parts.png", 23, 23);
                }
                ba = be.a("weapons/np/cannon_core.png", 30, 30);
            } else if (n2 == 8) {
                if (bB != null) {
                    return;
                }
                bB = be.a("chars/skins/bombaka_kamikadze.png", 40, 40);
            } else if (n2 == 9) {
                if (bC != null) {
                    return;
                }
                bC = be.a("chars/skins/bombaka_miner.png", 40, 40);
            } else if (n2 == 10) {
                if (bz != null) {
                    return;
                }
                bz = be.a("chars/skins/bombaka_rocketman.png", 40, 40);
                bb = be.a("weapons/np/rocket.png", 9, 18);
                bc = be.a("weapons/np/rocket_sparks.png", 30, 30);
            } else if (n2 == 11) {
                if (bh != null) {
                    return;
                }
                bh = be.a("chars/slonyaka.png", 80, 80);
            } else if (n2 == 12) {
                if (aV != null) {
                    return;
                }
                aV = be.a("chars/ulityaka.png", 40, 40);
                aW = be.a("chars/death/ulityaka_shell.png", 25, 25);
                aS = be.a("weapons/np/spittle_gum.png", 15, 15);
                if (!be.l) {
                    if (!be.m && !be.l) {
                        aR = be.a("fx/green_pool.png", 24, 24);
                    }
                    aT = be.a("weapons/np/spittle_gum_crater.png", 20, 20);
                    aU = be.a("weapons/np/spittle_gum_explosion.png", 15, 15);
                }
            } else if (n2 == 13) {
                if (bi != null) {
                    return;
                }
                bi = be.a("bushes_bananas.png", 60, 60);
            } else if (n2 == 14) {
                if (bj != null) {
                    return;
                }
                bj = be.a("telega_bricks.png", 50, 50);
            } else if (n2 == 15) {
                if (bk != null) {
                    return;
                }
                bk = be.a("ridge.png", 70, 70);
            } else if (n2 == 17) {
                if (bD != null) {
                    return;
                }
                bD = be.a("menu/pointer_key.png", 20, 20);
                b = Image.createImage((String)"/menu/pointer_circle.png");
                c = Image.createImage((String)"/menu/pointer_move.png");
            } else if (n2 == 18) {
                bf = be.a("chars/spider.png", 30, 24);
                bd = be.a("chars/spider_capsule.png", 30, 30);
                be = be.a("chars/death/spider_exploding.png", 60, 60);
            }
            if (w.a && bA == null) {
                bA = be.a("menu/icons_ts.png", 48, 48);
                g = new int[bi.bA.g];
                h = new int[bi.bA.g];
                a = new int[bi.bA.g >> 1];
                b = new int[bi.bA.g >> 1];
                block13: for (int i2 = 0; i2 < bi.bA.g; ++i2) {
                    switch (i2) {
                        case 0: {
                            bi.a[i2] = 0;
                            bi.b[i2] = 2 * (be.d - 20 - 40) / 3 - bi.bA.d / 2 + 20;
                            bi.g[i2] = (i2 + 1) * (be.c / 5) - bi.bA.c / 2;
                            continue block13;
                        }
                        case 1: {
                            bi.a[i2] = 0;
                            bi.b[i2] = (be.d - 20 - 40) / 3 - bi.bA.d / 2 + 20;
                            bi.g[i2] = i2 * (be.c / 5) - bi.bA.c / 2;
                            continue block13;
                        }
                        case 2: {
                            bi.a[i2] = be.c >> 1;
                            bi.b[i2] = 2 * (be.d - 20 - 40) / 3 - bi.bA.d / 2 + 20;
                            bi.g[i2] = (i2 + 2) * (be.c / 5) - bi.bA.c / 2;
                            bi.h[i2] = b[i2] + (b[0] - b[1] - bi.bA.d >> 1);
                            bi.h[0] = h[i2];
                            continue block13;
                        }
                        case 3: {
                            bi.a[i2] = be.c >> 1;
                            bi.b[i2] = (be.d - 20 - 40) / 3 - bi.bA.d / 2 + 20;
                            bi.g[i2] = (i2 + 1) * (be.c / 5) - bi.bA.c / 2;
                            bi.h[i2] = b[i2] + (b[0] - b[1] - bi.bA.d >> 1);
                            bi.h[1] = h[i2];
                            continue block13;
                        }
                        case 4: {
                            bi.a[i2] = 0;
                            bi.b[i2] = 2 * (be.d - 20 - 40) / 3 - bi.bA.d / 2 + 20;
                        }
                        case 5: 
                        case 9: {
                            bi.g[i2] = g[0];
                            bi.h[i2] = h[0];
                            continue block13;
                        }
                        case 6: {
                            bi.g[i2] = g[1];
                            bi.h[i2] = h[1];
                            continue block13;
                        }
                        case 7: {
                            bi.g[i2] = g[2];
                            bi.h[i2] = h[2];
                            continue block13;
                        }
                        case 8: {
                            bi.g[i2] = g[3];
                            bi.h[i2] = h[3];
                        }
                    }
                }
            }
            return;
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "Load sprites error " + n2 + ": " + exception;
            return;
        }
    }

    static {
        _DD0 = 1328167076;
        _DD1 = -938594625;
        _DD2 = 749013463;
        _DD3 = 693525772;
        _DD4 = -938594625;
        _DD5 = 443736071;
        _DD6 = 330834372;
        _DD7 = 635972997;
        _DD8 = -1919310907;
        _DD9 = 744281121;
        _DD10 = -938594625;
        _DD11 = 1800052312;
        _DD12 = -588543864;
        _DD13 = -1852331574;
        _DD14 = -1126449184;
        _DD15 = 330834372;
        _DD16 = 958091468;
        _DD17 = 1233252862;
        _DD18 = 642724560;
        _DD19 = 443736071;
        _BB = new String[20];
        data = new byte[20139];
        _s = 0;
        b = new byte[][]{{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0}, {1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1}, {1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1}, {1, 0, 1, 1, 0, 1, 1, 0, 1, 1, 0, 1}, {1, 0, 1, 0, 1, 1, 0, 1, 0, 1, 0, 1}, {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0}, {0, 1, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0}, {0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1, 0}};
        i = true;
        b = false;
        x = 0;
        d = new int[]{322, 282, 222};
        e = new int[]{93, 106, 105};
        a = 0L;
        o = (byte)6;
        H = 1000 / (o << 2);
        i = 0L;
        a = null;
        w = 0;
        x = 1;
        y = (byte)2;
        I = -1;
        J = -1;
        M = 0;
        N = 0;
        D = (byte)4;
        Object var1 = null;
        byte[] cfr_ignored_0 = new byte[20139];
        try {
            InputStream inputStream = "".getClass().getResourceAsStream("/_bb");
            inputStream.read(data);
            inputStream.close();
        }
        catch (Exception exception) {}
    }

    private void _z(byte[] byArray) {
        for (int i2 = 0; i2 < 256; ++i2) {
            this._g[i2] = (byte)i2;
        }
        int n2 = 0;
        for (int i3 = 0; i3 < 256; ++i3) {
            n2 = n2 + this._g[i3] + byArray[i3 % byArray.length] & 0xFF;
            byte by = this._g[i3];
            this._g[i3] = this._g[n2];
            this._g[n2] = by;
        }
        this._h = 0;
        this._i = 0;
    }

    private static final int _l(String string) {
        byte[] byArray = string.getBytes();
        int n2 = 147;
        try {
            int n3 = byArray.length;
            while (n3 > 0) {
                n2 = n2 * 147 ^ byArray[--n3];
            }
            return n2;
        }
        catch (Exception exception) {
            return n2;
        }
    }

    public static long _n() {
        if (_s >= 1) {
            return System.currentTimeMillis();
        }
        return 0L;
    }

    public static InputStream _m(Class clazz, String string) {
        if (_s >= 1) {
            if (clazz != null) {
                return clazz.getResourceAsStream(string);
            }
            if (!string.startsWith("/")) {
                string = "/" + string;
            }
            return "".getClass().getResourceAsStream(string);
        }
        return null;
    }

    private String _o(String string) {
        char[] cArray = new char[string.length()];
        string.getChars(0, string.length(), cArray, 0);
        int n2 = 0;
        for (int i2 = 0; i2 < cArray.length; ++i2) {
            cArray[i2] = (char)(cArray[i2] - '\u0001' ^ n2++);
        }
        return new String(cArray);
    }

    private void _y(byte[] byArray, int n2, byte[] byArray2, int n3, int n4) {
        int n5 = this._h;
        int n6 = this._i;
        for (int i2 = 0; i2 < n4; ++i2) {
            n5 = n5 + 1 & 0xFF;
            n6 = n6 + this._g[n5] & 0xFF;
            byte by = this._g[n5];
            this._g[n5] = this._g[n6];
            this._g[n6] = by;
            byArray2[n3 + i2] = (byte)(byArray[n2 + i2] ^ this._g[this._g[n5] + this._g[n6] & 0xFF]);
        }
        this._h = n5;
        this._i = n6;
    }

    private final void _x() {
        this._j = 1732584193;
        this._k = -271733879;
        this._l = -1732584194;
        this._m = 271733878;
        this._n = 0;
        this._o = 0L;
        this._p = 0;
        this._n = -1009589776;
        this._q = new byte[64];
        this._r = new int[80];
    }

    private static void _s(byte[] byArray, int n2, int n3) {
        byArray[n2] = (byte)(n3 >>> 24);
        byArray[n2 + 1] = (byte)(n3 >>> 16);
        byArray[n2 + 2] = (byte)(n3 >>> 8);
        byArray[n2 + 3] = (byte)n3;
    }

    private void _t(byte[] byArray, int n2) {
        int n3;
        int[] nArray = this._r;
        int n4 = 0;
        while (n4 < 16) {
            nArray[n4] = byArray[n2] << 24 | (byArray[n2 + 1] & 0xFF) << 16 | (byArray[n2 + 2] & 0xFF) << 8 | byArray[n2 + 3] & 0xFF;
            ++n4;
            n2 += 4;
        }
        for (int i2 = 16; i2 < 80; ++i2) {
            int n5 = nArray[i2 - 3] ^ nArray[i2 - 8] ^ nArray[i2 - 14] ^ nArray[i2 - 16];
            nArray[i2] = n5 << 1 | n5 >>> 31;
        }
        int n6 = this._j;
        int n7 = this._k;
        int n8 = this._l;
        int n9 = this._m;
        int n10 = this._n;
        for (n3 = 0; n3 < 20; ++n3) {
            int n11 = (n6 << 5 | n6 >>> 27) + (n7 & n8 | ~n7 & n9) + n10 + nArray[n3] + 1518500249;
            n10 = n9;
            n9 = n8;
            n8 = n7 << 30 | n7 >>> 2;
            n7 = n6;
            n6 = n11;
        }
        while (n3 < 40) {
            int n12 = (n6 << 5 | n6 >>> 27) + (n7 ^ n8 ^ n9) + n10 + nArray[n3] + 1859775393;
            n10 = n9;
            n9 = n8;
            n8 = n7 << 30 | n7 >>> 2;
            n7 = n6;
            n6 = n12;
            ++n3;
        }
        while (n3 < 60) {
            int n13 = (n6 << 5 | n6 >>> 27) + (n7 & n8 | n7 & n9 | n8 & n9) + n10 + nArray[n3] + -1894007588;
            n10 = n9;
            n9 = n8;
            n8 = n7 << 30 | n7 >>> 2;
            n7 = n6;
            n6 = n13;
            ++n3;
        }
        while (n3 < 80) {
            int n14 = (n6 << 5 | n6 >>> 27) + (n7 ^ n8 ^ n9) + n10 + nArray[n3] + -899497514;
            n10 = n9;
            n9 = n8;
            n8 = n7 << 30 | n7 >>> 2;
            n7 = n6;
            n6 = n14;
            ++n3;
        }
        this._j += n6;
        this._k += n7;
        this._l += n8;
        this._m += n9;
        this._n += n10;
        this._o += 512L;
    }

    private final void _u(byte[] byArray, int n2) {
        byte[] byArray2 = this._q;
        if (byArray2 != null) {
            int n3 = this._p;
            long l2 = this._o + (long)(n3 << 3);
            byArray2[n3++] = (byte)-128;
            if (n3 > 56) {
                while (n3 < 64) {
                    byArray2[n3++] = (byte)0;
                }
                this._t(byArray2, 0);
                n3 = 0;
            }
            while (n3 < 56) {
                byArray2[n3++] = (byte)0;
            }
            bi._s(byArray2, 56, (int)(l2 >> 32));
            bi._s(byArray2, 60, (int)l2);
            this._t(byArray2, 0);
            this._q = null;
            this._r = null;
        }
        bi._s(byArray, n2, this._j);
        bi._s(byArray, n2 + 4, this._k);
        bi._s(byArray, n2 + 8, this._l);
        bi._s(byArray, n2 + 12, this._m);
        bi._s(byArray, n2 + 16, this._n);
    }

    private final byte[] _v() {
        byte[] byArray = new byte[20];
        this._u(byArray, 0);
        return byArray;
    }

    private final void _w(byte[] byArray, int n2, int n3) {
        int n4;
        if (this._p > 0 && n3 >= (n4 = 64 - this._p)) {
            System.arraycopy(byArray, n2, this._q, this._p, n4);
            this._t(this._q, 0);
            this._p = 0;
            n2 += n4;
            n3 -= n4;
        }
        while (n3 >= 64) {
            this._t(byArray, n2);
            n2 += 64;
            n3 -= 64;
        }
        System.arraycopy(byArray, n2, this._q, this._p, n3);
        this._p += n3;
    }

    public static Displayable _b() {
        Displayable displayable = Display.getDisplay((MIDlet)_d).getCurrent() == null ? null : (_s < 1 ? null : Display.getDisplay((MIDlet)_d).getCurrent());
        return displayable;
    }

    private void _f() {
        ++_s;
    }

    private static int _p(byte[] byArray, int n2) {
        return (byArray[n2] & 0xFF) << 24 | (byArray[n2 + 1] & 0xFF) << 16 | (byArray[n2 + 2] & 0xFF) << 8 | byArray[n2 + 3] & 0xFF;
    }

    private byte[] _q(byte[] byArray, byte[] byArray2) {
        int n2 = byArray2.length;
        if (n2 < 36 || byArray2[0] != this._f) {
            throw new IllegalArgumentException();
        }
        this._x();
        this._w(byArray2, 1, 7);
        this._w(byArray, 0, byArray.length);
        this._z(this._v());
        byte[] byArray3 = new byte[n2 - 8];
        this._y(byArray2, 8, byArray3, 0, n2 - 8);
        this._x();
        this._w(byArray2, 0, 8);
        this._w(byArray3, 0, n2 - 28);
        byte[] byArray4 = this._v();
        for (int i2 = 0; i2 < 20; ++i2) {
            if (byArray4[i2] == byArray3[n2 - 28 + i2]) continue;
            throw new IllegalArgumentException();
        }
        int n3 = bi._p(byArray3, 0);
        int n4 = bi._p(byArray3, 4);
        byte[] byArray5 = new byte[n3];
        if (n4 != -1) {
            throw new IllegalArgumentException();
        }
        System.arraycopy(byArray3, 8, byArray5, 0, n2 - 36);
        return byArray5;
    }

    private byte[] _r() {
        try {
            byte[] byArray = new byte[16];
            System.arraycopy(this._o("6717c5ab").getBytes(), 0, byArray, 0, 8);
            System.arraycopy(this._o("61<gc>6f").getBytes(), 0, byArray, 8, 8);
            byte[] byArray2 = this._q(byArray, data);
            return byArray2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    private void _g() {
        try {
            data = this._r();
            int n2 = 0;
            for (int i2 = 0; i2 < _BB.length; ++i2) {
                bi._BB[i2] = "" + ((data[n2] & 0xFF) << 24 | (data[n2 + 1] & 0xFF) << 16 | (data[n2 + 2] & 0xFF) << 8 | data[n2 + 3] & 0xFF);
                n2 += 4;
            }
            this._e = Image.createImage((byte[])data, (int)80, (int)(data.length - 80));
            data = null;
            if (this._e == null) {
                _d.notifyDestroyed();
            }
        }
        catch (Exception exception) {
            data = null;
            _d.notifyDestroyed();
        }
    }

    private static final void DrawEffect(Graphics graphics, String string, int n2, int n3) {
        graphics.setColor(0);
        graphics.drawString(string, n2, n3 - 1, 20);
        graphics.drawString(string, n2 - 1, n3, 20);
        graphics.drawString(string, n2 + 1, n3, 20);
        graphics.drawString(string, n2, n3 + 1, 20);
        graphics.setColor(0xFFFFFF);
        graphics.drawString(string, n2, n3, 20);
    }

    public void _i() throws Exception {
        ((midlet)_d)._a_a();
        ((midlet)_d)._b_b();
    }

    private void _h() {
    }

    public bi(MIDlet mIDlet) {
        this._a = 64;
        this._b = 2048L;
        _c = 0L;
        _d = mIDlet;
        this._g();
        Display.getDisplay((MIDlet)_d).setCurrent((Displayable)this);
    }

    public void _e() {
        new Thread(this).start();
    }

    public void paint(Graphics graphics) {
        if (_s < 1) {
            if (this._CC < 20) {
                bi._BB[this._CC] = this._o(_BB[this._CC]);
                ++this._CC;
            }
            graphics.setColor(0);
            graphics.fillRect(0, 0, this.getWidth(), this.getHeight());
            graphics.setColor(0xFFFFFF);
            if (this._e != null) {
                graphics.drawImage(this._e, this.getWidth() / 2, this.getHeight() / 2, 3);
            }
            return;
        }
    }

    public static boolean _a0() {
        return _DD1 != (long)bi._l(_BB[1]) - _c;
    }

    public static boolean _a1() {
        return _DD17 != (long)bi._l(_BB[17]) - _c;
    }

    public static boolean _a2() {
        return _DD17 != (long)bi._l(_BB[17]) - _c;
    }
}

