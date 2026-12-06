package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bi.class */
public final class bi extends Canvas implements ac, Runnable {
    private long b;
    private long c;
    private long d;
    private long e;
    public static int a;
    private int l;
    private int m;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static int f327b;
    private int n;
    private int o;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private boolean f328c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private boolean f329d;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f330c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f331a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public byte f332b;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public int f333d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f334a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private int[] f335c;
    private int p;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String f336b;
    private long f;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private boolean f337e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private boolean f338f;
    private boolean g;
    private boolean h;
    private int q;
    private int r;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private long f339g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private long f340h;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static bi f341a;
    private int s;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Thread f342a;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static int f343e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public bg f345a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public af f346a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f347a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ai f348a;
    private boolean j;
    private int t;
    private int u;
    private int v;
    private int w;
    private static int y;
    private static int z;
    private static int A;
    private static int B;
    private int C;
    private int D;
    private boolean k;
    private int E;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private byte f351n;
    private int F;
    private int G;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private int[] f352f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static br f353a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static br f354b;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private static boolean f358l;
    private static k bl;
    private static k bm;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static k f359a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static k f360b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static k f361c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static k f362d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static k f363e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static k f364f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static k f365g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static k f366h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public static k f367i;
    private static k bn;
    private static k bo;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public static k f368j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public static k f369k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public static k f370l;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    public static k f371m;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    public static k f372n;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    public static k f373o;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    public static k f374p;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    public static k f375q;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    public static k f376r;

    /* JADX INFO: renamed from: s, reason: collision with other field name */
    public static k f377s;

    /* JADX INFO: renamed from: t, reason: collision with other field name */
    public static k f378t;

    /* JADX INFO: renamed from: u, reason: collision with other field name */
    public static k f379u;

    /* JADX INFO: renamed from: v, reason: collision with other field name */
    public static k f380v;

    /* JADX INFO: renamed from: w, reason: collision with other field name */
    public static k f381w;

    /* JADX INFO: renamed from: x, reason: collision with other field name */
    public static k f382x;

    /* JADX INFO: renamed from: y, reason: collision with other field name */
    public static k f383y;

    /* JADX INFO: renamed from: z, reason: collision with other field name */
    public static k f384z;

    /* JADX INFO: renamed from: A, reason: collision with other field name */
    public static k f385A;

    /* JADX INFO: renamed from: B, reason: collision with other field name */
    public static k f386B;

    /* JADX INFO: renamed from: C, reason: collision with other field name */
    public static k f387C;

    /* JADX INFO: renamed from: D, reason: collision with other field name */
    public static k f388D;

    /* JADX INFO: renamed from: E, reason: collision with other field name */
    public static k f389E;

    /* JADX INFO: renamed from: F, reason: collision with other field name */
    public static k f390F;

    /* JADX INFO: renamed from: G, reason: collision with other field name */
    public static k f391G;

    /* JADX INFO: renamed from: H, reason: collision with other field name */
    public static k f392H;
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

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Image f393a;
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

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static k[] f394a;
    public static k ay;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static k[] f395b;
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

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private static int[] f396g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private static int[] f397h;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int[] f398a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static int[] f399b;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static int f400f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static int f401g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static int f402h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public static int f403i;
    private static k bB;
    private static k bC;
    public static k bh;
    public static k bi;
    public static k bj;
    public static k bk;
    private static k bD;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static Image f404b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static Image f405c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static az f406a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Vector f407a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static Vector f408b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static Vector f409c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static Vector f410d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static Vector f411e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static Vector f412f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static Vector f413g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static Vector f414h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public static Vector f415i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public static Vector f416j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public static Vector f417k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public static Vector f418l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static at f420a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static at f421b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static at f422c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static at f423d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static at f424e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static at f425f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static at f426g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static at f427h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public static at f428i;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    private byte f429p;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    private byte f430q;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    private byte f431r;

    /* JADX INFO: renamed from: s, reason: collision with other field name */
    private byte f432s;

    /* JADX INFO: renamed from: t, reason: collision with other field name */
    private byte f433t;

    /* JADX INFO: renamed from: u, reason: collision with other field name */
    private byte f434u;

    /* JADX INFO: renamed from: v, reason: collision with other field name */
    private byte f435v;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private boolean f436m;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private String f437c;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private long f438j;

    /* JADX INFO: renamed from: z, reason: collision with other field name */
    private byte f442z;

    /* JADX INFO: renamed from: A, reason: collision with other field name */
    private byte f443A;

    /* JADX INFO: renamed from: B, reason: collision with other field name */
    private byte f444B;

    /* JADX INFO: renamed from: C, reason: collision with other field name */
    private static byte f445C;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ax f446a;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public static int f449j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public static int f450k;

    /* JADX INFO: renamed from: K, reason: collision with other field name */
    private static int f451K;

    /* JADX INFO: renamed from: L, reason: collision with other field name */
    private static int f452L;

    /* JADX INFO: renamed from: O, reason: collision with other field name */
    private static int f455O;

    /* JADX INFO: renamed from: P, reason: collision with other field name */
    private static int f456P;

    /* JADX INFO: renamed from: Q, reason: collision with other field name */
    private static int f457Q;

    /* JADX INFO: renamed from: R, reason: collision with other field name */
    private static int f458R;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static String f459a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static byte f460c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static byte f461d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static f[][] f462a;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static byte f463e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static byte f464f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static byte f465g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static byte f466h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public static byte f467i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public static byte f468j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public static byte f469k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public static byte f470l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static byte[][] f472a;

    /* JADX INFO: renamed from: S, reason: collision with other field name */
    private static int f473S;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private String f474d;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private long f475k;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    public byte f476m;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private boolean f477n;

    /* JADX INFO: renamed from: T, reason: collision with other field name */
    private int f478T;

    /* JADX INFO: renamed from: U, reason: collision with other field name */
    private int f479U;

    /* JADX INFO: renamed from: V, reason: collision with other field name */
    private int f480V;

    /* JADX INFO: renamed from: W, reason: collision with other field name */
    private int f481W;

    /* JADX INFO: renamed from: E, reason: collision with other field name */
    private byte f482E;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private String f483e;
    private int _CC;
    private int _a;
    private long _b;
    private static long _c;
    private static MIDlet _d;
    private Image _e;
    private byte _f;
    private final byte[] _g;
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
    private static int _DD0 = 1328167076;
    private static long _DD1 = -938594625;
    private static int _DD2 = 749013463;
    private static long _DD3 = 693525772;
    private static int _DD4 = -938594625;
    private static long _DD5 = 443736071;
    private static int _DD6 = 330834372;
    private static long _DD7 = 635972997;
    private static int _DD8 = -1919310907;
    private static long _DD9 = 744281121;
    private static int _DD10 = -938594625;
    private static long _DD11 = 1800052312;
    private static int _DD12 = -588543864;
    private static long _DD13 = -1852331574;
    private static int _DD14 = -1126449184;
    private static long _DD15 = 330834372;
    private static int _DD16 = 958091468;
    private static long _DD17 = 1233252862;
    private static int _DD18 = 642724560;
    private static long _DD19 = 443736071;
    private static String[] _BB = new String[20];
    private static byte[] data = new byte[20139];
    private static int _s = 0;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static final byte[][] f326b = {new byte[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0}, new byte[]{1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1}, new byte[]{1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1}, new byte[]{1, 0, 1, 1, 0, 1, 1, 0, 1, 1, 0, 1}, new byte[]{1, 0, 1, 0, 1, 1, 0, 1, 0, 1, 0, 1}, new byte[]{1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0}, new byte[]{0, 1, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0}, new byte[]{0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1, 0}};
    private static boolean i = true;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static boolean f344b = false;
    private static int x = 0;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static int[] f349d = {322, 282, 222};

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static int[] f350e = {93, 106, 105};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static long f355a = 0;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    private static byte f356o = 6;
    private static int H = 1000 / (f356o << 2);

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private static long f357i = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static s f419a = null;

    /* JADX INFO: renamed from: w, reason: collision with other field name */
    private static byte f439w = 0;

    /* JADX INFO: renamed from: x, reason: collision with other field name */
    private static byte f440x = 1;

    /* JADX INFO: renamed from: y, reason: collision with other field name */
    private static byte f441y = 2;

    /* JADX INFO: renamed from: I, reason: collision with other field name */
    private static int f447I = -1;

    /* JADX INFO: renamed from: J, reason: collision with other field name */
    private static int f448J = -1;

    /* JADX INFO: renamed from: M, reason: collision with other field name */
    private static int f453M = 0;

    /* JADX INFO: renamed from: N, reason: collision with other field name */
    private static int f454N = 0;

    /* JADX INFO: renamed from: D, reason: collision with other field name */
    private static byte f471D = 4;

    public bi() {
        this._CC = 0;
        this._f = (byte) 2;
        this._g = new byte[256];
        this.b = 0L;
        this.c = 0L;
        this.f329d = false;
        this.f330c = -1;
        this.f335c = new int[4];
        this.f = 0L;
        this.q = 0;
        this.r = 0;
        this.f340h = -1L;
        this.t = be.f312a.nextInt(200) + 100;
        this.u = 0;
        this.v = 0;
        this.w = -1;
        this.f352f = new int[]{0, 0};
        this.f437c = "";
        this.f442z = (byte) 20;
        this.f443A = (byte) 90;
        this.f444B = (byte) 15;
        this.f474d = "";
        this.f483e = "-";
        f341a = this;
        this.d = 0L;
        this.e = 0L;
        a = 0;
        this.l = 0;
        this.m = 0;
        f327b = 0;
        this.n = 0;
        this.o = 25;
        this.f328c = false;
    }

    @Override // defpackage.ac
    public final boolean b() {
        return be.f265d || this.f337e || this.f338f || this.g;
    }

    public final void a(boolean z2, boolean z3) {
        new StringBuffer().append("gp start ").append(z2).append(",").append(z3).toString();
        new StringBuffer().append("").append(this.f337e).append(",").append(this.f338f).append(",").append(this.g).toString();
        d();
        if (z2) {
            this.s = 0;
            this.f342a = new Thread(this);
            this.f342a.start();
            return;
        }
        this.f337e = false;
        if (b()) {
            return;
        }
        if (f344b) {
            this.f346a.g();
        } else {
            if (m91c()) {
                return;
            }
            this.f345a.e();
        }
    }

    public final void a() {
        if (!m91c() && f406a != null) {
            l.c(f406a);
        }
        System.gc();
        if (f406a != null) {
            f406a.c();
        }
        if (!b()) {
            if (f344b) {
                this.f346a.f();
            } else if (!m91c()) {
                this.f345a.d();
            }
        }
        this.f337e = true;
        d();
    }

    private static void e(int i2) {
        try {
            Thread.yield();
            Thread.sleep(50L);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final void m90b() {
        this.s = 1;
        this.f342a = null;
        this.f348a = null;
        f341a = null;
        this.f347a = null;
        bD = null;
        f404b = null;
        f405c = null;
        bl = null;
        bm = null;
        bg = null;
        aH = null;
        aG = null;
        aI = null;
        f360b = null;
        aE = null;
        aD = null;
        aB = null;
        f359a = null;
        bk = null;
        bj = null;
        bi = null;
        f364f = null;
        f363e = null;
        f362d = null;
        bf = null;
        aX = null;
        aV = null;
        bh = null;
        aM = null;
        f365g = null;
        aL = null;
        aK = null;
        be = null;
        bd = null;
        aZ = null;
        aY = null;
        aP = null;
        aO = null;
        aW = null;
        f367i = null;
        f366h = null;
        aF = null;
        aJ = null;
        bo = null;
        bn = null;
        f384z = null;
        f383y = null;
        f382x = null;
        f381w = null;
        f380v = null;
        f379u = null;
        f378t = null;
        f377s = null;
        f376r = null;
        f375q = null;
        f374p = null;
        f373o = null;
        f372n = null;
        f371m = null;
        f370l = null;
        f369k = null;
        f368j = null;
        f388D = null;
        f387C = null;
        f386B = null;
        f385A = null;
        I = null;
        f392H = null;
        f391G = null;
        f390F = null;
        f389E = null;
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
        f361c = null;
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
        f393a = null;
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
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                f394a[i2] = null;
            } catch (Exception unused) {
            }
        }
        f394a = null;
        by = null;
        for (int i3 = 0; i3 < 3; i3++) {
            try {
                f395b[i3] = null;
            } catch (Exception unused2) {
            }
        }
        f395b = null;
        if (f419a != null) {
            s.a();
            f419a = null;
        }
        f406a = null;
        f407a = null;
        f408b = null;
        f409c = null;
        f410d = null;
        f411e = null;
        f412f = null;
        f413g = null;
        f414h = null;
        f415i = null;
        f416j = null;
        f417k = null;
        f418l = null;
        f427h = null;
        f428i = null;
        f426g = null;
        f425f = null;
        f424e = null;
        f423d = null;
        f422c = null;
        f421b = null;
        f420a = null;
        f354b = null;
        f353a = null;
        this.f437c = null;
        f459a = null;
        f462a = null;
        f472a = null;
        br.f558a = null;
        az.f107a = null;
        bq.f547a = null;
        b.f217b = null;
        b.f216a = null;
        be.f310a = null;
        az.f122c = 0;
        if (f406a != null) {
            f406a.f123d = 0;
        }
        w.f737a = 0L;
        w.b = true;
        w.f738a = 3;
        w.f739b = 0;
        w.c = -1;
    }

    private static void a(int i2, int i3, ax axVar) {
        if (axVar != null) {
            f446a = axVar;
            f453M = axVar.f / 10;
            f454N = axVar.g / 10;
            if (f446a instanceof az) {
                switch (((az) f446a).g) {
                    case 0:
                        f454N += be.f273d / 4;
                        break;
                    case 1:
                        f453M -= be.f272c / 4;
                        break;
                    case 2:
                        f454N -= be.f273d / 4;
                        break;
                    case 3:
                        f453M += be.f272c / 4;
                        break;
                }
                if (f445C == 0) {
                    int i4 = ((f355a % 2) > 0L ? 1 : ((f355a % 2) == 0L ? 0 : -1));
                    f451K = f453M;
                    f452L = f454N;
                    f451K -= be.f272c / 2;
                    f452L -= be.f273d / 2;
                } else {
                    f451K = f453M;
                    f452L = f454N;
                }
            } else {
                f451K = f453M;
                f452L = f454N;
            }
        } else {
            f451K = i2 - (be.f272c / 2);
            f452L = i3 - (be.f273d / 2);
        }
        if (f451K < 0) {
            f451K = 0;
        }
        if (f451K + be.f272c > f460c * 30) {
            f451K = (f460c * 30) - be.f272c;
        }
        if (f452L < 0) {
            f452L = 0;
        }
        if (f452L + be.f273d > f461d * 30) {
            f452L = (f461d * 30) - be.f273d;
        }
    }

    public final void c() {
        f407a = new Vector();
        new Vector();
        f408b = new Vector();
        f409c = new Vector();
        f410d = new Vector();
        f411e = new Vector();
        f412f = new Vector();
        f413g = new Vector();
        f414h = new Vector();
        f415i = new Vector();
        f416j = new Vector();
        f417k = new Vector();
        f418l = new Vector();
        f462a = new f[f460c][f461d];
        f472a = new byte[f460c][f461d];
        for (int i2 = 0; i2 < f460c; i2++) {
            for (int i3 = 0; i3 < f461d; i3++) {
                f462a[i2][i3] = new f(this);
                f472a[i2][i3] = 0;
            }
        }
    }

    public final boolean a(c cVar, boolean z2) {
        if (f462a == null) {
            return false;
        }
        if (!z2 && !cVar.mo27b()) {
            return false;
        }
        if (this.f480V != 0 && be.Z != 0 && cVar.f599b != -1) {
            int i2 = 0;
            if (cVar.f599b == be.ac) {
                i2 = cVar.f599b;
            }
            if (cVar.f599b == be.ad) {
                i2 = cVar.f599b;
            }
            if (cVar.f599b == be.ae) {
                i2 = cVar.f599b;
            }
            if (i2 != 0) {
                int i3 = (this.f480V * 100) / be.Z;
                int i4 = i2 - ((i2 * i3) / 100);
                if (i3 > 120) {
                    if (i4 < 3) {
                        i4 = 3;
                    }
                } else if (i4 < 15) {
                    i4 = 15;
                }
                cVar.f599b = i4;
            }
        }
        byte b = (byte) ((((ax) cVar).f / 10) / 30);
        byte b2 = (byte) ((((ax) cVar).g / 10) / 30);
        if (!ax.a(b, b2)) {
            return false;
        }
        if (f462a[b][b2].f607a != null) {
            f fVar = f462a[b][b2];
            if (fVar.f607a != null) {
                byte length = (byte) fVar.f607a.length;
                boolean z3 = true;
                byte b3 = 0;
                while (true) {
                    byte b4 = b3;
                    if (b4 >= length) {
                        break;
                    }
                    if (fVar.f607a[b4] != null) {
                        z3 = false;
                        break;
                    }
                    b3 = (byte) (b4 + 1);
                }
                if (!z3) {
                    byte b5 = 0;
                    while (true) {
                        byte b6 = b5;
                        if (b6 >= length) {
                            break;
                        }
                        if (fVar.f607a[b6] == null) {
                            byte b7 = b6;
                            while (true) {
                                byte b8 = b7;
                                if (b8 >= length - 1) {
                                    break;
                                }
                                fVar.f607a[b8] = fVar.f607a[b8 + 1];
                                b7 = (byte) (b8 + 1);
                            }
                            fVar.f607a[length - 1] = null;
                        }
                        b5 = (byte) (b6 + 1);
                    }
                }
            }
        } else {
            f462a[b][b2].f607a = new c[be.ab];
        }
        byte b9 = 0;
        while (true) {
            byte b10 = b9;
            if (b10 >= f462a[b][b2].f607a.length) {
                return false;
            }
            if (f462a[b][b2].f607a[b10] == null) {
                f462a[b][b2].f607a[b10] = cVar;
                return true;
            }
            b9 = (byte) (b10 + 1);
        }
    }

    public static void a(ax axVar, boolean z2) {
        if (axVar != null) {
            boolean z3 = true;
            if ((axVar instanceof az) && ((az) axVar).g()) {
                z3 = false;
            }
            if (z3) {
                f445C = (byte) 0;
                f446a = axVar;
                return;
            }
        }
        f445C = f440x;
        if (z2) {
            f445C = f441y;
        }
        f447I = f449j + (be.f272c / 2);
        f448J = f450k + (be.f273d / 2);
        f446a = null;
    }

    public static void a(int i2, int i3) {
        if (i3 < 5) {
            i3 = 5;
        }
        int iAbs = i2;
        if (i2 < 0) {
            iAbs = Math.abs(i2);
        }
        if (iAbs == 0) {
            return;
        }
        f455O = be.f312a.nextInt(iAbs) - be.f312a.nextInt(iAbs);
        f456P = be.f312a.nextInt(iAbs) - be.f312a.nextInt(iAbs);
        f457Q = iAbs;
        f458R = i3;
    }

    public final void d() {
        this.f429p = (byte) 0;
        this.f430q = (byte) 0;
        this.f431r = (byte) 0;
        this.f432s = (byte) 0;
        this.f433t = (byte) 0;
        this.f436m = false;
    }

    private void a(Graphics graphics, byte b, byte b2, byte b3) {
        if (bp == null) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        switch (b3) {
            case 0:
                i3 = this.f444B - 30;
                break;
            case 1:
                i2 = (-this.f444B) + 30;
                break;
            case 2:
                i3 = (-this.f444B) + 30;
                break;
            case 3:
                i2 = this.f444B - 30;
                break;
        }
        bp.a = b3;
        bp.a(((b * 30) - f449j) + i2, ((b2 * 30) - f450k) + i3);
        bp.a(graphics);
    }

    private static void a(Graphics graphics, aq aqVar) {
        if (aqVar.f61b > 0) {
            int i2 = 0;
            int i3 = 12;
            int i4 = 0;
            if (be.f288l) {
                i3 = 12 - 3;
            } else {
                if (aqVar.f52a == 0) {
                    i3 = 12 + 5;
                }
                if (aqVar.f61b - 1 == 7 || aqVar.f61b - 1 == 8) {
                    if (aqVar.f61b - 1 == 7) {
                        i2 = 0 - 1;
                    }
                    i3 -= 12;
                    if (aqVar.f52a != 0) {
                        i3 -= 5;
                    }
                }
                if (aqVar.f61b - 1 == 0) {
                    i3 += 5;
                }
                if (bn != null && aqVar.f61b - 1 < 7) {
                    i4 = 4;
                    if (ax.m26a(aqVar.m13a(), aqVar.b(), bn.c, bn.d)) {
                        bn.a((aqVar.m13a() - (bn.c / 2)) - f449j, (aqVar.b() - (bn.d / 2)) - f450k);
                        bn.a(graphics);
                    }
                }
            }
            if (ax.m26a(aqVar.m13a() + i2, (aqVar.b() - aqVar.f53a.d) + i3, bo.c, bo.d)) {
                int i5 = aqVar.f61b - 1;
                k kVar = bo;
                int iM13a = aqVar.m13a() + i2;
                int iB = (aqVar.b() - aqVar.f53a.d) + i3;
                int i6 = i4;
                int i7 = (be.f272c / 2) - (iM13a - f449j);
                int i8 = (be.f273d / 2) - (iB - f450k);
                int i9 = ((i7 * i6) * 3) / (be.f272c / 2);
                int i10 = ((i8 * i6) * 3) / (be.f273d / 2);
                kVar.a = i5;
                kVar.a(((iM13a - i9) - (kVar.c / 2)) - f449j, ((iB - i10) - (kVar.d / 2)) - f450k);
                kVar.a(graphics);
            }
        }
    }

    private void h() {
        String str;
        int iA;
        if (f407a == null) {
            return;
        }
        int size = f407a.size();
        if (be.m75a()) {
            size++;
        }
        A = be.f272c / l.f645e;
        int i2 = 0;
        for (int i3 = 0; i3 < f407a.size(); i3++) {
            az azVar = (az) f407a.elementAt(i3);
            if (azVar != null && (str = azVar.f109b) != null && !str.equals("") && (iA = be.f271a.a(str)) > i2) {
                i2 = iA;
            }
        }
        int i4 = (i2 / l.f645e) + 1;
        if (be.m75a()) {
            i4++;
        }
        if (i4 * l.f645e < i2) {
            i4++;
        }
        if (A > i4 + 3) {
            A = i4 + 3;
        }
        y = (be.f272c - (l.f645e * A)) / 2;
        int i5 = be.f273d / l.f646f;
        B = i5;
        if (i5 > size + 1) {
            B = size + 1;
        }
        int i6 = (be.f273d - (l.f646f * B)) / 2;
        z = i6;
        if (i6 == 0) {
            B--;
            z += l.f646f / 2;
        }
        if (B < size + 1) {
            this.D = ((size - B) + 1) * l.f646f;
        } else {
            this.D = 0;
        }
        this.C = 0;
    }

    private void i() {
        if (this.j) {
            this.j = true;
            this.f351n = (byte) -1;
            if (this.G == 0) {
                this.G = 1;
            }
        }
    }

    private void j() {
        this.C = 0;
        this.k = false;
        this.E = 40;
        this.f351n = (byte) 1;
        this.G = this.F;
    }

    private void b(Graphics graphics) {
        int i2 = z;
        int i3 = 1;
        while (i3 <= B) {
            int i4 = y;
            int i5 = 1;
            while (i5 <= A) {
                graphics.drawRegion(l.f637a, i5 == 1 ? 0 : i5 == A ? l.f645e << 1 : l.f645e, i3 == 1 ? 0 : i3 == B ? l.f646f << 1 : l.f646f, l.f645e, l.f646f, 0, i4, i2 + this.G, 0);
                i4 += l.f645e;
                i5++;
            }
            i2 += l.f646f;
            i3++;
        }
        int i6 = y + 12;
        int iM1a = (l.f646f - be.f271a.m1a()) / 2;
        graphics.setClip(0, this.G + z + (l.f646f / 2), be.f272c, l.f646f * (B - 1));
        for (int i7 = 0; i7 < f407a.size(); i7++) {
            az azVar = (az) f407a.elementAt(i7);
            if (azVar != null) {
                int i8 = ((((this.G + z) + (l.f646f * azVar.f111b)) + iM1a) - this.C) - (l.f646f / 2);
                if (be.m75a()) {
                    i8 += l.f646f;
                }
                String string = new StringBuffer().append(azVar.m42a()).append(azVar.f109b).toString();
                if (m92a() == 2) {
                    if (f353a != null && f353a.f563a == azVar) {
                        string = new StringBuffer().append(string).append("^16~").toString();
                    }
                    if (f354b != null && f354b.f563a == azVar) {
                        string = new StringBuffer().append(string).append("^18~").toString();
                    }
                }
                be.f271a.a(graphics, string, i6 - 5, i8, -1, 0);
                be.f271a.a(graphics, new StringBuffer().append("").append(azVar.f110a).toString(), be.f272c - i6, i8, -1, 1);
            }
        }
        if (be.m75a()) {
            int i9 = ((((this.G + z) + l.f646f) + iM1a) - this.C) - (l.f646f / 2);
            graphics.setColor(16777215);
            graphics.drawLine(i6, (i9 + l.f646f) - 4, be.f272c - i6, (i9 + l.f646f) - 4);
            be.f271a.a(graphics, new StringBuffer().append("^7~").append(this.f352f[0]).toString(), i6 - 5, i9, -1, 0);
            be.f271a.a(graphics, new StringBuffer().append("^2~").append(this.f352f[1]).toString(), be.f272c - i6, i9, -1, 1);
        }
        graphics.setClip(0, 0, be.f272c, be.f273d);
    }

    private void a(byte b, byte b2, byte b3, boolean z2) {
        if (b == -1) {
            az azVarA = az.a(b2);
            if (azVarA != null) {
                this.f348a.a(new StringBuffer().append(azVarA.m42a()).append(azVarA.f108a).append("^9~").toString());
                return;
            }
            return;
        }
        az azVarA2 = az.a(b);
        if (azVarA2 != null) {
            if (z2) {
                azVarA2.f110a += 5;
            } else {
                azVarA2.f110a++;
                if (be.f263a == 1) {
                    int[] iArr = this.f352f;
                    byte b4 = azVarA2.c;
                    iArr[b4] = iArr[b4] + 1;
                }
                az azVarA3 = az.a(b2);
                this.f348a.a(new StringBuffer().append(azVarA2.m42a()).append(azVarA2.f108a).append(" (").append(azVarA2.f110a).append(")").append(bq.a((int) b3)).append(azVarA3.m42a()).append(azVarA3.f108a).toString());
            }
            if (azVarA2.f111b == 1) {
                return;
            }
            boolean z3 = true;
            while (z3) {
                z3 = false;
                for (int i2 = 0; i2 < f407a.size(); i2++) {
                    az azVar = (az) f407a.elementAt(i2);
                    if (azVar != null && azVarA2.f110a > azVar.f110a && azVarA2.f111b > azVar.f111b) {
                        int i3 = azVar.f111b;
                        azVar.f111b = azVarA2.f111b;
                        azVarA2.f111b = i3;
                        z3 = true;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static boolean m91c() {
        return f343e == 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static byte m92a() {
        if (m91c()) {
            return (byte) 1;
        }
        return be.f263a;
    }

    public static void e() {
        if (f472a == null) {
            return;
        }
        byte b = 0;
        while (true) {
            byte b2 = b;
            if (b2 >= f460c) {
                return;
            }
            byte b3 = 0;
            while (true) {
                byte b4 = b3;
                if (b4 < f461d) {
                    if (f462a[b2][b4].f606a != null || b2 == 0 || b4 == 0 || b2 == f460c - 1 || b4 == f461d - 1) {
                        f472a[b2][b4] = 0;
                    } else if (f462a[b2][b4].b <= 0 || f462a[b2][b4].b > 16) {
                        f472a[b2][b4] = be.f314j;
                    } else {
                        f472a[b2][b4] = be.f315k;
                    }
                    b3 = (byte) (b4 + 1);
                }
            }
            b = (byte) (b2 + 1);
        }
    }

    public static void a(byte b) {
        if (f409c != null) {
            for (int i2 = 0; i2 < f409c.size(); i2++) {
                ag agVar = (ag) f409c.elementAt(i2);
                if ((b == 0 && agVar.c == 4) || (b == 1 && agVar.c == 5)) {
                    if (b == 0) {
                        f353a.a(agVar.a, agVar.b);
                    } else {
                        f354b.a(agVar.a, agVar.b);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m93a(byte b) {
        if (f409c == null) {
            return false;
        }
        for (int i2 = 0; i2 < f409c.size(); i2++) {
            ag agVar = (ag) f409c.elementAt(i2);
            if ((b == 0 && agVar.c == 4) || (b == 1 && agVar.c == 5)) {
                if (b == 0) {
                    if (f353a.j == agVar.a && f353a.k == agVar.b) {
                        return true;
                    }
                } else if (f354b.j == agVar.a && f354b.k == agVar.b) {
                    return true;
                }
            }
        }
        return false;
    }

    public static byte a(az azVar) {
        if (f353a == null || f354b == null) {
            return (byte) -1;
        }
        if (f353a.f563a == azVar) {
            return (byte) 0;
        }
        return f354b.f563a == azVar ? (byte) 1 : (byte) -1;
    }

    public final void a(byte b, byte b2, byte b3, byte b4, byte b5, byte b6) {
        br brVar = b == 0 ? f353a : f354b;
        az azVarA = az.a(b3);
        new StringBuffer().append("").append((int) b).append(",").append((int) b2).append(",").append((int) b3).append(",").append((int) b4).append(",").append((int) b5).append(",").append((int) b6).toString();
        if (brVar != null) {
            if (b2 == 0) {
                brVar.b();
            }
            if (b2 == 1) {
                brVar.f563a = null;
                brVar.a(b4, b5);
            }
            if (azVarA != null && b2 == 2) {
                brVar.f563a = azVarA;
            }
            if (azVarA != null && b6 != 0) {
                if (b6 == 1) {
                    if (b == 0) {
                        this.f348a.a(new StringBuffer().append(azVarA.m42a()).append(azVarA.f108a).append(" (").append(azVarA.f110a).append(")").append("^16~").toString());
                    } else {
                        this.f348a.a(new StringBuffer().append(azVarA.m42a()).append(azVarA.f108a).append(" (").append(azVarA.f110a).append(")").append("^18~").toString());
                    }
                } else if (b6 == 2) {
                    int[] iArr = this.f352f;
                    byte b7 = azVarA.c;
                    iArr[b7] = iArr[b7] + 1;
                    a(azVarA.b, (byte) 0, (byte) 0, true);
                    this.f348a.a(new StringBuffer().append(azVarA.m42a()).append(azVarA.f108a).append(" (").append(azVarA.f110a).append(")").append("^20~").toString());
                    if (f409c != null) {
                        for (int i2 = 0; i2 < f409c.size(); i2++) {
                            ag agVar = (ag) f409c.elementAt(i2);
                            if ((brVar.f562b == 0 && agVar.c == 5) || (brVar.f562b == 1 && agVar.c == 4)) {
                                new ba(Y, (agVar.a * 30) + 15, (agVar.b * 30) + 15, (byte) 11, true, 0);
                                break;
                            }
                        }
                    }
                } else if (b6 == 3) {
                    if (azVarA.c == 0) {
                        this.f348a.a(new StringBuffer().append(azVarA.m42a()).append(azVarA.f108a).append(" (").append(azVarA.f110a).append(")").append("^17~").toString());
                    } else {
                        this.f348a.a(new StringBuffer().append(azVarA.m42a()).append(azVarA.f108a).append(" (").append(azVarA.f110a).append(")").append("^19~").toString());
                    }
                }
            }
        }
        if (f344b) {
            b(new byte[]{20, b, b2, b3, b4, b5, b6});
        }
    }

    public static byte a(byte b, byte b2) {
        return (f462a == null || !ax.a(b, b2) || f462a[b][b2].b == 0 || f462a[b][b2].b <= 0 || f462a[b][b2].b > 16) ? (byte) 0 : (byte) 3;
    }

    public static byte[] a(byte b, byte b2, byte b3, byte b4) {
        byte b5 = b;
        byte b6 = b2;
        switch (b3) {
            case 0:
                b6 = (byte) (b2 + b4);
                break;
            case 1:
                b5 = (byte) (b - b4);
                break;
            case 2:
                b6 = (byte) (b2 - b4);
                break;
            case 3:
                b5 = (byte) (b + b4);
                break;
        }
        return new byte[]{b5, b6};
    }

    @Override // defpackage.ac
    public final void a(byte[] bArr) {
        this.f346a.a(bArr);
    }

    @Override // defpackage.ac
    public final void a(long j) {
        this.f475k = j;
    }

    @Override // defpackage.ac
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final boolean mo94a() {
        return f344b;
    }

    public final boolean b(byte b) {
        return f344b && b > 1 && b <= this.f346a.mo6a() + 1;
    }

    public final boolean c(byte b) {
        if (f344b) {
            return b == 1 || b(b);
        }
        return false;
    }

    @Override // defpackage.ac
    public final void a(int i2) {
        if (be.f265d) {
            new StringBuffer().append("serv=").append(i2).toString();
        }
        if (i2 == 2) {
            a((ax) null, false);
            this.j = true;
            j();
            this.g = true;
            if (f406a != null) {
                l.c(f406a);
                return;
            }
            return;
        }
        if (i2 != 0) {
            if (i2 == 1) {
                this.f338f = false;
            }
        } else {
            this.f338f = true;
            if (f406a != null) {
                l.c(f406a);
            }
        }
    }

    @Override // defpackage.ac
    public final void a(String str) {
        this.f483e = new StringBuffer().append(this.f483e).append(str).toString();
    }

    public final void a(byte b, String str) {
        m98e();
        be.f266b += 3;
        this.f348a = new ai();
        be.f266b++;
        new StringBuffer().append("starting level ").append(be.W).toString();
        b(str);
        if (f344b && be.f263a == 2) {
            b.d();
        }
        m();
        be.f266b++;
        if (f344b) {
            int iMo6a = this.f346a.mo6a() + 1;
            int i2 = be.T;
            int i3 = iMo6a + i2;
            this.f346a.a(str, i3, az.a(i3), be.f263a, false, be.f264c);
            az.a((byte) 1).a(be.f289g);
            int iNextInt = 0;
            for (int i4 = i3 - i2; i4 < i3; i4++) {
                az azVar = (az) f407a.elementAt(i4);
                if (be.f301f == 0) {
                    iNextInt = 1 + be.f312a.nextInt(10);
                } else if (be.f301f == 1) {
                    iNextInt = 1 + be.f312a.nextInt(3);
                } else if (be.f301f == 2) {
                    iNextInt = 1 + be.f312a.nextInt(3) + 3;
                } else if (be.f301f == 3) {
                    iNextInt = 1 + be.f312a.nextInt(4) + 6;
                }
                azVar.f160a = new b(azVar, (byte) iNextInt);
                a((int) azVar.b, azVar.f108a);
            }
            a(1, be.f289g);
        } else if (m91c()) {
            new az((byte) 0, (byte) 0);
        } else {
            az.a(this.f347a);
            this.f345a.b(this.f347a.length / 3);
        }
        be.f266b += 5;
        f445C = (byte) 0;
        f406a = az.a(b);
        if (m91c()) {
            f406a.a(be.f295b, be.f296c, be.f297d);
        } else {
            f406a.a(be.f306e, be.f307f, be.f308g);
        }
        b(true);
        b(false);
        if (!m91c()) {
            a(b, f406a);
        }
        a((ax) f406a, false);
        if (f446a == null) {
            int i5 = ((f460c * 30) / 2) - (be.f272c / 2);
            f447I = i5;
            f449j = i5;
            int i6 = ((f461d * 30) / 2) - (be.f273d / 2);
            f448J = i6;
            f450k = i6;
            if (m91c()) {
                for (int i7 = 0; i7 < f417k.size(); i7++) {
                    o oVar = (o) f417k.elementAt(i7);
                    if (oVar != null && oVar.f699b) {
                        int i8 = (oVar.f696a * 30) + 15;
                        f447I = i8;
                        f449j = i8;
                        int i9 = (oVar.b * 30) + 15;
                        f448J = i9;
                        f450k = i9;
                        break;
                    }
                }
            }
        } else {
            int i10 = (f446a.f / 10) - (be.f272c / 2);
            f447I = i10;
            f449j = i10;
            int i11 = (f446a.g / 10) - (be.f273d / 2);
            f448J = i11;
            f450k = i11;
        }
        be.f266b += 2;
        h();
        be.f266b++;
        this.F = be.f273d - z;
        this.G = this.F;
        this.f351n = (byte) 1;
        this.j = true;
        if (this.f342a != null) {
            new StringBuffer().append("loading done ").append(this.f342a.isAlive()).toString();
        }
        if (m95d()) {
            if (f419a == null) {
                s sVar = new s(null);
                f419a = sVar;
                sVar.a(50);
            } else {
                s.a();
                s sVar2 = new s(null);
                f419a = sVar2;
                sVar2.a(50);
            }
            x = ((f460c - 2) * (f461d - 2)) / 100;
            for (int i12 = 0; i12 < x; i12++) {
                n.a.addElement(new n(f395b[be.a(0, 3)]));
            }
            f419a.run();
        }
        be.f265d = false;
        new StringBuffer().append("loaded = ").append(be.f266b).toString();
        be.f266b = 0;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private static boolean m95d() {
        return be.f283g && f343e == 0 && !be.f288l;
    }

    public static void a(boolean z2) {
        be.f265d = true;
        int i2 = 0;
        if (z2) {
            byte b = (byte) (be.f294e + 1);
            be.f294e = b;
            if (b > be.f293d) {
                be.f293d = be.f294e;
                l.j();
            }
            if (!be.m84a((int) be.f294e)) {
                be.f294e = (byte) (be.f294e - 1);
                i2 = 1;
            }
            l.b(f406a);
        } else {
            i2 = 2;
        }
        be.f270a.f(i2);
    }

    @Override // defpackage.ac
    /* JADX INFO: renamed from: a */
    public final int mo4a(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        if (bArr[0] == 3 || bArr[0] == 4 || bArr[0] == 5 || bArr[0] == 15 || bArr[0] == 2 || bArr[0] == 8) {
            return bArr[1];
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ac
    public final boolean a(byte[] bArr, boolean z2) {
        az azVarA;
        az azVarA2;
        try {
            if (be.f265d && bArr[0] != 1) {
                return false;
            }
            this.f478T++;
            this.f482E = bArr[0] ? (byte) 1 : (byte) 0;
            if (bArr[0] == 1) {
                if (this.f345a.a == 6) {
                    return true;
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                byteArrayInputStream.read();
                be.f263a = (byte) byteArrayInputStream.read();
                byteArrayInputStream.read();
                be.f264c = ((byte) byteArrayInputStream.read()) == 1;
                byte b = (byte) byteArrayInputStream.read();
                this.f345a.c(b);
                byte[] bArr2 = new byte[byteArrayInputStream.read()];
                byteArrayInputStream.read(bArr2);
                f459a = new String(bArr2);
                byte[] bArr3 = new byte[byteArrayInputStream.read() * 3];
                byteArrayInputStream.read(bArr3);
                this.f347a = bArr3;
                a((int) b, be.f289g);
                be.f270a.a((int) b, true);
                this.f345a.a = 6;
                return true;
            }
            if (bArr[0] == 13) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
                byteArrayInputStream2.read();
                byte b2 = (byte) byteArrayInputStream2.read();
                byte[] bArr4 = new byte[byteArrayInputStream2.read()];
                byteArrayInputStream2.read(bArr4);
                String str = new String(bArr4);
                if (f344b) {
                    az azVarA3 = az.a(b2);
                    if (azVarA3 != null) {
                        azVarA3.a(str);
                    }
                    int i2 = 0;
                    for (int i3 = 0; i3 < f407a.size(); i3++) {
                        az azVar = (az) f407a.elementAt(i3);
                        if (azVar != null) {
                            if ((i2 == 0 ? str : new StringBuffer().append(str).append("_").append(i2).toString()).equals(azVar.f108a)) {
                                i2++;
                            }
                        }
                    }
                    if (i2 > 0) {
                        str = new StringBuffer().append(str).append("_").append(i2).toString();
                    }
                }
                az azVarA4 = az.a(b2);
                if (azVarA4 == null) {
                    return false;
                }
                azVarA4.a(str);
                if (f344b) {
                    a((int) b2, str);
                }
                h();
                return true;
            }
            if (bArr[0] == 9) {
                az azVarA5 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                if (azVarA5 == null) {
                    return false;
                }
                boolean z3 = bArr[2];
                boolean z4 = bArr[3];
                boolean z5 = bArr[4];
                ByteArrayInputStream byteArrayInputStream3 = new ByteArrayInputStream(bArr);
                byteArrayInputStream3.read(new byte[5]);
                byte[] bArr5 = new byte[(z3 ? 1 : 0) * 4];
                byteArrayInputStream3.read(bArr5);
                azVarA5.f163a = be.m76a(bArr5);
                byte[] bArr6 = new byte[(z5 ? 1 : 0) * 4];
                byteArrayInputStream3.read(bArr6);
                azVarA5.f166c = be.m76a(bArr6);
                byte[] bArr7 = new byte[(z4 ? 1 : 0) * 4];
                byteArrayInputStream3.read(bArr7);
                azVarA5.f169d = be.m76a(bArr7);
                azVarA5.f179p += azVarA5.m44d() - azVarA5.f178o;
                azVarA5.f178o = azVarA5.m44d();
                if (!f344b) {
                    return true;
                }
                this.f346a.a(bArr, bArr[1] ? (byte) 1 : (byte) 0);
                return true;
            }
            if (bArr[0] == 2) {
                az azVarA6 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                if (azVarA6 != null) {
                    azVarA6.a(bArr[2] ? (byte) 1 : (byte) 0, bArr[3] ? (byte) 1 : (byte) 0, true);
                    if (bArr[1] == f406a.b) {
                        a((ax) f406a, false);
                    }
                    azVarA6.f120a = true;
                }
                return true;
            }
            if (bArr[0] == 10) {
                az azVarA7 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                if (azVarA7 == null) {
                    return true;
                }
                azVarA7.f172n = false;
                return true;
            }
            if (bArr[0] == 4) {
                az azVarA8 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                if (azVarA8 == null || azVarA8.f172n || !azVarA8.f120a) {
                    return true;
                }
                if (bArr[4] != azVarA8.j || bArr[5] != azVarA8.k) {
                    return false;
                }
                if (!azVarA8.a(bArr[2] ? (byte) 1 : (byte) 0, bArr[3] == 1)) {
                    return false;
                }
                if (!f344b) {
                    return true;
                }
                this.f346a.a(bArr, bArr[1] ? (byte) 1 : (byte) 0);
                return true;
            }
            if (bArr[0] == 3) {
                if ((f406a != null && f406a.b == bArr[1]) || (azVarA2 = az.a(bArr[1] ? (byte) 1 : (byte) 0)) == null || azVarA2.f172n || !azVarA2.f120a) {
                    return true;
                }
                boolean zA = a(azVarA2.g, azVarA2.j, azVarA2.k, bArr[2] ? 1 : 0, bArr[3] ? 1 : 0);
                if ((azVarA2.j != bArr[2] || azVarA2.k != bArr[3]) && !zA) {
                    return false;
                }
                azVarA2.d();
                azVarA2.mo29a(bArr[2] ? (byte) 1 : (byte) 0, bArr[3] ? (byte) 1 : (byte) 0);
                if (!f344b) {
                    return true;
                }
                this.f346a.a(bArr, bArr[1] ? (byte) 1 : (byte) 0);
                return true;
            }
            if (bArr[0] == 5) {
                if ((f406a != null && f406a.b == bArr[1]) || (azVarA = az.a(bArr[1] ? (byte) 1 : (byte) 0)) == null || azVarA.f172n || !azVarA.f120a) {
                    return true;
                }
                boolean z6 = azVarA.j == bArr[2] && azVarA.k == bArr[3];
                boolean zA2 = z6;
                if (!z6) {
                    zA2 = a(azVarA.g, azVarA.j, azVarA.k, bArr[2] ? 1 : 0, bArr[3] ? 1 : 0);
                }
                if (!zA2) {
                    return false;
                }
                byte[] bArr8 = null;
                if (bArr[5] != 0) {
                    bArr8 = new byte[bArr[5]];
                    for (byte b3 = 0; b3 < bArr[5]; b3 = (byte) (b3 + 1)) {
                        bArr8[b3] = bArr[b3 + 6] ? 1 : 0;
                    }
                }
                azVarA.a(bArr[4] ? (byte) 1 : (byte) 0, true, bArr[2] ? (byte) 1 : (byte) 0, bArr[3] ? (byte) 1 : (byte) 0, bArr8);
                if (!f344b) {
                    return true;
                }
                this.f346a.a(bArr, bArr[1] ? (byte) 1 : (byte) 0);
                return true;
            }
            if (bArr[0] == 6) {
                az azVarA9 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                if (azVarA9 == null) {
                    return true;
                }
                azVarA9.a(be.a(bArr[2] ? (byte) 1 : (byte) 0, bArr[3] ? (byte) 1 : (byte) 0, bArr[4] ? (byte) 1 : (byte) 0, bArr[5] ? (byte) 1 : (byte) 0), -1, -1, bArr[6] == 1, bArr[7] == 1);
                return true;
            }
            if (bArr[0] == 7) {
                az azVarA10 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                if (azVarA10 == null) {
                    return true;
                }
                azVarA10.a(be.a(bArr[2] ? (byte) 1 : (byte) 0, bArr[3] ? (byte) 1 : (byte) 0, bArr[4] ? (byte) 1 : (byte) 0, bArr[5] ? (byte) 1 : (byte) 0), be.a(bArr[6] ? (byte) 1 : (byte) 0, bArr[7] ? (byte) 1 : (byte) 0, bArr[8] ? (byte) 1 : (byte) 0, bArr[9] ? (byte) 1 : (byte) 0));
                a(bArr[10] ? (byte) 1 : (byte) 0, bArr[1] ? (byte) 1 : (byte) 0, bArr[11] ? (byte) 1 : (byte) 0, false);
                azVarA10.a((byte) -1, (byte) -1, bArr[12] == 1, bArr[13] == 1);
                azVarA10.f120a = false;
                return true;
            }
            if (bArr[0] == 8) {
                az azVarA11 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                if (azVarA11 == null || !azVarA11.f120a) {
                    return true;
                }
                azVarA11.a(bArr[2] ? (byte) 1 : (byte) 0, bArr[3] ? (byte) 1 : (byte) 0, bArr[4] ? (byte) 1 : (byte) 0, bArr[5] ? (byte) 1 : (byte) 0, bArr[6] == 1, bArr[7] == 1, bArr[8] == 1, bArr[9] ? (byte) 1 : (byte) 0, bArr[10] ? (byte) 1 : (byte) 0, bArr[11] ? (byte) 1 : (byte) 0, bArr[12] ? (byte) 1 : (byte) 0);
                return true;
            }
            if (bArr[0] == 101) {
                az azVarA12 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                if (azVarA12 != null) {
                    azVarA12.b();
                }
                return true;
            }
            if (bArr[0] == 11) {
                az azVarA13 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                if (azVarA13 == null) {
                    return true;
                }
                azVarA13.a(true, bArr[2] ? (byte) 1 : (byte) 0, bArr[3] ? (byte) 1 : (byte) 0, bArr[4] == 1, bArr[5] == 1);
                return true;
            }
            if (bArr[0] == 12) {
                if (!ax.a(bArr[1] ? (byte) 1 : (byte) 0, bArr[2] ? (byte) 1 : (byte) 0) || f462a[bArr[1] ? 1 : 0][bArr[2] ? 1 : 0].f606a == null) {
                    return true;
                }
                f462a[bArr[1] ? 1 : 0][bArr[2] ? 1 : 0].f606a.b(be.a(bArr[3] ? (byte) 1 : (byte) 0, bArr[4] ? (byte) 1 : (byte) 0, bArr[5] ? (byte) 1 : (byte) 0, bArr[6] ? (byte) 1 : (byte) 0));
                return true;
            }
            if (bArr[0] == 14) {
                if (bArr[1] == 0) {
                    m96b(bArr[2] ? (byte) 1 : (byte) 0);
                    return true;
                }
                new StringBuffer().append("Req").append(bArr[1] ? 1 : 0).append(" to ").append(bArr[2] ? 1 : 0).toString();
                a(bArr[1] ? (byte) 1 : (byte) 0, bArr[2] ? (byte) 1 : (byte) 0, (byte) 0);
                return true;
            }
            if (bArr[0] != 15) {
                if (bArr[0] == 16) {
                    az azVarA14 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                    if (azVarA14 == null) {
                        return false;
                    }
                    azVarA14.a(bArr[2] ? (byte) 1 : (byte) 0, be.a(bArr[3] ? (byte) 1 : (byte) 0, bArr[4] ? (byte) 1 : (byte) 0, bArr[5] ? (byte) 1 : (byte) 0, bArr[6] ? (byte) 1 : (byte) 0), false);
                    if (!f344b) {
                        return true;
                    }
                    this.f346a.a(bArr, bArr[1] ? (byte) 1 : (byte) 0);
                    return true;
                }
                if (bArr[0] == 17) {
                    az azVarA15 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                    if (azVarA15 == null) {
                        return true;
                    }
                    byte[] bArr9 = null;
                    if (bArr[3] != 0) {
                        bArr9 = new byte[bArr[3]];
                        for (byte b4 = 0; b4 < bArr[3]; b4 = (byte) (b4 + 1)) {
                            bArr9[b4] = bArr[b4 + 4] ? 1 : 0;
                        }
                    }
                    azVarA15.a(bArr[2] ? (byte) 1 : (byte) 0, bArr9);
                    return true;
                }
                if (bArr[0] == 18) {
                    new br(bArr[1] ? (byte) 1 : (byte) 0, bArr[2] ? (byte) 1 : (byte) 0, bArr[3] ? (byte) 1 : (byte) 0, false);
                    return true;
                }
                if (bArr[0] == 19) {
                    bq.a(bArr[1] ? (byte) 1 : (byte) 0, bArr[2] ? (byte) 1 : (byte) 0, bArr[3] ? (byte) 1 : (byte) 0, null, null, false);
                    return true;
                }
                if (bArr[0] == 20) {
                    a(bArr[1] ? (byte) 1 : (byte) 0, bArr[2] ? (byte) 1 : (byte) 0, bArr[3] ? (byte) 1 : (byte) 0, bArr[4] ? (byte) 1 : (byte) 0, bArr[5] ? (byte) 1 : (byte) 0, bArr[6] ? (byte) 1 : (byte) 0);
                    return true;
                }
                if (bArr[0] == 21) {
                    az azVarA16 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                    if (azVarA16 == null) {
                        return true;
                    }
                    azVarA16.b(bArr[2] ? (byte) 1 : (byte) 0, true);
                    return true;
                }
                if (bArr[0] != 22) {
                    return true;
                }
                az azVarA17 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                if (azVarA17 == null) {
                    return false;
                }
                azVarA17.b(bArr[2] ? (byte) 1 : (byte) 0, be.a(bArr[3] ? (byte) 1 : (byte) 0, bArr[4] ? (byte) 1 : (byte) 0, bArr[5] ? (byte) 1 : (byte) 0, bArr[6] ? (byte) 1 : (byte) 0), false);
                if (!f344b) {
                    return true;
                }
                this.f346a.a(bArr, bArr[1] ? (byte) 1 : (byte) 0);
                return true;
            }
            new StringBuffer().append("R").append(bArr[1] ? 1 : 0).toString();
            if (bArr[1] != 0) {
                az azVarA18 = az.a(bArr[1] ? (byte) 1 : (byte) 0);
                if (azVarA18 != null) {
                    azVarA18.d();
                    azVarA18.mo29a(bArr[2] ? (byte) 1 : (byte) 0, bArr[3] ? (byte) 1 : (byte) 0);
                    azVarA18.m34a(bArr[4] ? (byte) 1 : (byte) 0, true);
                    if (bArr[5] == 1) {
                        azVarA18.a(azVarA18.g, false);
                    }
                }
                if (bArr[6] != 1 || f344b) {
                    return true;
                }
                b(bArr);
                return true;
            }
            ByteArrayInputStream byteArrayInputStream4 = new ByteArrayInputStream(bArr);
            byte[] bArr10 = new byte[1];
            byte[] bArr11 = new byte[4];
            byte[] bArr12 = new byte[5];
            try {
                byteArrayInputStream4.read();
                byteArrayInputStream4.read();
                byteArrayInputStream4.read(bArr11);
                int iA = be.a(bArr11);
                if (f415i != null) {
                    f415i.removeAllElements();
                }
                f415i = new Vector();
                for (int i4 = 0; i4 < iA; i4++) {
                    byteArrayInputStream4.read(bArr11);
                    f415i.addElement(new br(bArr11[0], bArr11[1], bArr11[2], bArr11[3] == 1));
                }
                byteArrayInputStream4.read(bArr11);
                int iA2 = be.a(bArr11);
                if (f411e != null) {
                    f411e.removeAllElements();
                }
                f411e = new Vector();
                for (int i5 = 0; i5 < iA2; i5++) {
                    byteArrayInputStream4.read(bArr12);
                    if (bArr12[3] == -1) {
                        bq.a(bArr12[0], bArr12[1], bArr12[2], null, null, bArr12[4] == 1);
                    } else {
                        bq.a(bArr12[0], bArr12[1], bArr12[2], az.a(bArr12[3]), null, bArr12[4] == 1);
                    }
                }
                if (f462a == null) {
                    return false;
                }
                for (int i6 = 0; i6 < f462a.length; i6++) {
                    for (int i7 = 0; i7 < f462a[0].length; i7++) {
                        if (f462a[i6][i7].f606a != null) {
                            f462a[i6][i7].f606a.a = !f462a[i6][i7].f606a.f65d && f462a[i6][i7].f606a.f73c == 0;
                        }
                    }
                }
                byteArrayInputStream4.read(bArr11);
                int iA3 = be.a(bArr11);
                for (int i8 = 0; i8 < iA3; i8++) {
                    byteArrayInputStream4.read(bArr10);
                    boolean z7 = bArr10[0];
                    byteArrayInputStream4.read(bArr10);
                    boolean z8 = bArr10[0];
                    byteArrayInputStream4.read(bArr10);
                    if (bArr10[0] == 0) {
                        byteArrayInputStream4.read(bArr10);
                        boolean z9 = bArr10[0] == 1;
                        byteArrayInputStream4.read(bArr10);
                        byte[] bArr13 = new byte[bArr10[0]];
                        byteArrayInputStream4.read(bArr13);
                        if (f462a[z7 ? 1 : 0][z8 ? 1 : 0].f606a != null) {
                            f462a[z7 ? 1 : 0][z8 ? 1 : 0].f606a.f78i = z9;
                            f462a[z7 ? 1 : 0][z8 ? 1 : 0].f606a.f77a = Long.parseLong(new String(bArr13));
                            f462a[z7 ? 1 : 0][z8 ? 1 : 0].f606a.a = true;
                        }
                    } else {
                        byteArrayInputStream4.read(bArr11);
                        if (f462a[z7 ? 1 : 0][z8 ? 1 : 0].f606a != null) {
                            f462a[z7 ? 1 : 0][z8 ? 1 : 0].f606a.b(be.a(bArr11));
                            f462a[z7 ? 1 : 0][z8 ? 1 : 0].f606a.a = true;
                        }
                    }
                }
                for (int i9 = 0; i9 < f462a.length; i9++) {
                    for (int i10 = 0; i10 < f462a[0].length; i10++) {
                        if (f462a[i9][i10].f606a != null && !f462a[i9][i10].f606a.a) {
                            f462a[i9][i10].f606a.m15b();
                        }
                    }
                }
                byteArrayInputStream4.read(bArr11);
                this.f352f[0] = be.a(bArr11);
                byteArrayInputStream4.read(bArr11);
                this.f352f[1] = be.a(bArr11);
                byteArrayInputStream4.read(bArr10);
                byte b5 = bArr10[0];
                for (int i11 = 0; i11 < b5; i11++) {
                    byteArrayInputStream4.read(bArr10);
                    az azVarA19 = az.a(bArr10[0] ? (byte) 1 : (byte) 0);
                    byteArrayInputStream4.read(bArr11);
                    if (azVarA19 != null) {
                        azVarA19.f110a = be.a(bArr11);
                    }
                    byteArrayInputStream4.read(bArr10);
                    if (azVarA19 != null) {
                        azVarA19.f111b = bArr10[0] ? 1 : 0;
                    }
                    byteArrayInputStream4.read(bArr11);
                    if (azVarA19 != null) {
                        azVarA19.a(be.a(bArr11), -1, -1, false, true);
                    }
                    byteArrayInputStream4.read(bArr10);
                    if (bArr10[0] != 0) {
                        byte[] bArr14 = new byte[bArr10[0]];
                        byteArrayInputStream4.read(bArr14);
                        if (azVarA19 != null) {
                            azVarA19.a(new String(bArr14));
                        }
                    }
                    byteArrayInputStream4.read(bArr10);
                    if (azVarA19 != null) {
                        azVarA19.a(bArr10[0] ? 1 : 0, 0, 0, bArr10[0] == 2, false, false);
                    }
                    byteArrayInputStream4.read(bArr10);
                    if (azVarA19 != null) {
                        azVarA19.m40b((byte) ((bArr10[0] ? 1 : 0) - 1), false);
                    }
                    byteArrayInputStream4.read(bArr10);
                    if (azVarA19 != null) {
                        azVarA19.d((byte) ((bArr10[0] ? 1 : 0) - 1), false);
                    }
                    byteArrayInputStream4.read(bArr10);
                    if (azVarA19 != null) {
                        azVarA19.c((byte) ((bArr10[0] ? 1 : 0) - 1), false);
                    }
                    byteArrayInputStream4.read(bArr10);
                    if (azVarA19 != null) {
                        azVarA19.f173o = bArr10[0] == 1;
                    }
                    byteArrayInputStream4.read(bArr10);
                    if (bArr10[0] != -1) {
                        if (azVarA19 != null) {
                            azVarA19.f131e = bArr10[0] ? (byte) 1 : (byte) 0;
                        }
                        byteArrayInputStream4.read(bArr11);
                        if (azVarA19 != null) {
                            azVarA19.d();
                        }
                        if (azVarA19 != null) {
                            azVarA19.mo29a(bArr11[0], bArr11[1]);
                        }
                        if (azVarA19 != null) {
                            azVarA19.m34a(bArr11[2], true);
                        }
                        if (bArr11[3] == 1 && azVarA19 != null) {
                            azVarA19.a(azVarA19.g, false);
                        }
                    } else if (azVarA19 != null) {
                        azVarA19.b();
                    }
                }
                for (int i12 = 0; i12 < 2; i12++) {
                    byteArrayInputStream4.read(bArr10);
                    if (bArr10[0] == -3) {
                        break;
                    }
                    if (bArr10[0] == -1) {
                        byteArrayInputStream4.read(bArr10);
                        boolean z10 = bArr10[0];
                        byteArrayInputStream4.read(bArr10);
                        a((byte) i12, (byte) 1, (byte) -1, z10 ? (byte) 1 : (byte) 0, bArr10[0] ? (byte) 1 : (byte) 0, (byte) -1);
                    } else {
                        a((byte) i12, (byte) 2, bArr10[0] ? (byte) 1 : (byte) 0, (byte) 0, (byte) 0, (byte) -1);
                    }
                }
                h();
            } catch (Exception e) {
                new StringBuffer().append("rec sync ").append(e).toString();
            }
            a((int) f406a.b, be.f289g);
            a(f406a.b, f406a);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    private static boolean a(int i2, int i3, int i4, int i5, int i6) {
        switch (i2) {
            case 0:
                return i4 > i6;
            case 1:
                return i3 < i5;
            case 2:
                return i4 < i6;
            case 3:
                return i3 > i5;
            default:
                return false;
        }
    }

    private void b(byte[] bArr) {
        if (f344b) {
            a(bArr);
        } else {
            this.f345a.a(bArr);
        }
    }

    public final void a(byte b, az azVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{9, b, 14, 5, 11});
            byteArrayOutputStream.write(be.a(azVar.f163a));
            byteArrayOutputStream.write(be.a(azVar.f166c));
            byteArrayOutputStream.write(be.a(azVar.f169d));
        } catch (Exception unused) {
        }
        b(byteArrayOutputStream.toByteArray());
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final void m96b(byte b) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(15);
            byteArrayOutputStream.write(0);
            if (f415i == null) {
                byteArrayOutputStream.write(be.a(0));
            } else {
                byteArrayOutputStream.write(be.a(f415i.size()));
                for (int i2 = 0; i2 < f415i.size(); i2++) {
                    br brVar = (br) f415i.elementAt(i2);
                    byteArrayOutputStream.write(brVar.f555a);
                    byteArrayOutputStream.write(brVar.j);
                    byteArrayOutputStream.write(brVar.k);
                    byteArrayOutputStream.write((byte) (brVar.f557c ? 1 : 0));
                }
            }
            if (f411e == null) {
                byteArrayOutputStream.write(be.a(0));
            } else {
                byteArrayOutputStream.write(be.a(f411e.size()));
                for (int i3 = 0; i3 < f411e.size(); i3++) {
                    bq bqVar = (bq) f411e.elementAt(i3);
                    byteArrayOutputStream.write(bqVar.f522a);
                    byteArrayOutputStream.write(bqVar.f524b);
                    byteArrayOutputStream.write(bqVar.f525c);
                    if (bqVar.f530a == null) {
                        byteArrayOutputStream.write(-1);
                    } else {
                        byteArrayOutputStream.write(bqVar.f530a.b);
                    }
                    byteArrayOutputStream.write((byte) (bqVar.f539d ? 1 : 0));
                }
            }
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            int i4 = 0;
            if (f462a != null) {
                for (int i5 = 0; i5 < f462a.length; i5++) {
                    for (int i6 = 0; i6 < f462a[0].length; i6++) {
                        if (f462a[i5][i6].f606a != null) {
                            if (f462a[i5][i6].f606a.f65d) {
                                i4++;
                                byteArrayOutputStream2.write((byte) i5);
                                byteArrayOutputStream2.write((byte) i6);
                                byteArrayOutputStream2.write(0);
                                byteArrayOutputStream2.write((byte) (f462a[i5][i6].f606a.f78i ? 1 : 0));
                                String string = new StringBuffer().append("").append(f462a[i5][i6].f606a.f77a).toString();
                                byteArrayOutputStream2.write((byte) string.length());
                                byteArrayOutputStream2.write(string.getBytes());
                            } else if (f462a[i5][i6].f606a.f73c != 0) {
                                i4++;
                                byteArrayOutputStream2.write((byte) i5);
                                byteArrayOutputStream2.write((byte) i6);
                                byteArrayOutputStream2.write(1);
                                byteArrayOutputStream2.write(be.a(f462a[i5][i6].f606a.f72c));
                            }
                        }
                    }
                }
            }
            byteArrayOutputStream.write(be.a(i4));
            if (i4 > 0) {
                byteArrayOutputStream.write(byteArrayOutputStream2.toByteArray());
            }
            byteArrayOutputStream.write(be.a(this.f352f[0]));
            byteArrayOutputStream.write(be.a(this.f352f[1]));
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            if (f407a != null) {
                for (int i8 = 0; i8 < f407a.size(); i8++) {
                    az azVar = (az) f407a.elementAt(i8);
                    if (azVar != null) {
                        i7++;
                        byteArrayOutputStream3.write(azVar.b);
                        byteArrayOutputStream3.write(be.a(azVar.f110a));
                        byteArrayOutputStream3.write((byte) azVar.f111b);
                        byteArrayOutputStream3.write(be.a(azVar.f179p));
                        byteArrayOutputStream3.write((byte) azVar.f108a.length());
                        byteArrayOutputStream3.write(azVar.f108a.getBytes());
                        byteArrayOutputStream3.write(azVar.f124c ? azVar.f141a == f422c ? 2 : 1 : 0);
                        byteArrayOutputStream3.write(azVar.f128d ? 1 : 0);
                        byteArrayOutputStream3.write(azVar.f130e ? 1 : 0);
                        byteArrayOutputStream3.write(azVar.f ? 1 : 0);
                        byteArrayOutputStream3.write(azVar.f173o ? 1 : 0);
                        byteArrayOutputStream3.write(azVar.f131e);
                        if (azVar.f131e != -1) {
                            byteArrayOutputStream3.write(azVar.j);
                            byteArrayOutputStream3.write(azVar.k);
                            byteArrayOutputStream3.write(azVar.g);
                            byteArrayOutputStream3.write(azVar.a() ? 1 : 0);
                        }
                    }
                }
            }
            byteArrayOutputStream.write((byte) i7);
            if (i7 > 0) {
                byteArrayOutputStream.write(byteArrayOutputStream3.toByteArray());
            }
            if (f353a == null || f354b == null) {
                byteArrayOutputStream.write(-3);
            } else {
                if (f353a.f563a != null) {
                    byteArrayOutputStream.write(f353a.f563a.b);
                } else {
                    byteArrayOutputStream.write(-1);
                    byteArrayOutputStream.write(f353a.j);
                    byteArrayOutputStream.write(f353a.k);
                }
                if (f354b.f563a != null) {
                    byteArrayOutputStream.write(f354b.f563a.b);
                } else {
                    byteArrayOutputStream.write(-1);
                    byteArrayOutputStream.write(f354b.j);
                    byteArrayOutputStream.write(f354b.k);
                }
            }
            if (b > 0) {
                this.f346a.a(b - 2, byteArrayOutputStream.toByteArray());
            } else {
                b(byteArrayOutputStream.toByteArray());
            }
        } catch (Exception e) {
            new StringBuffer().append("sync ex ").append(e).toString();
        }
    }

    public final void a(byte b, byte b2, byte b3) {
        byte[] bArr = new byte[7];
        bArr[0] = 15;
        bArr[1] = b;
        az azVarA = az.a(b);
        bArr[2] = azVarA.j;
        bArr[3] = azVarA.k;
        bArr[4] = azVarA.g;
        if (azVarA.a()) {
            bArr[5] = 1;
        } else {
            bArr[5] = 0;
        }
        bArr[6] = b3;
        this.f346a.a(b2 - 2, bArr);
    }

    private void a(int i2, String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(13);
            byteArrayOutputStream.write((byte) i2);
            byteArrayOutputStream.write((byte) str.getBytes().length);
            byteArrayOutputStream.write(str.getBytes());
        } catch (Exception unused) {
        }
        b(byteArrayOutputStream.toByteArray());
    }

    public final void a(byte b, byte b2, byte b3, byte b4, boolean z2) {
        byte[] bArr = new byte[6];
        bArr[0] = 4;
        bArr[1] = b;
        bArr[2] = b4;
        bArr[3] = (byte) (z2 ? 1 : 0);
        bArr[4] = b2;
        bArr[5] = b3;
        b(bArr);
    }

    public final void b(byte b, byte b2, byte b3) {
        b(new byte[]{3, b, b2, b3});
    }

    public final void a(byte b, byte b2, byte b3, byte b4, byte[] bArr) {
        byte length = bArr != null ? (byte) bArr.length : (byte) 0;
        byte[] bArr2 = new byte[length + 6];
        bArr2[0] = 5;
        bArr2[1] = b;
        bArr2[2] = b2;
        bArr2[3] = b3;
        bArr2[4] = b4;
        bArr2[5] = length;
        if (bArr != null) {
            byte b5 = 0;
            while (true) {
                byte b6 = b5;
                if (b6 >= length) {
                    break;
                }
                bArr2[b6 + 6] = bArr[b6];
                b5 = (byte) (b6 + 1);
            }
        }
        b(bArr2);
    }

    public final void a(byte b, int i2, boolean z2, boolean z3) {
        byte[] bArr = new byte[8];
        bArr[0] = 6;
        bArr[1] = b;
        byte[] bArrA = be.a(i2);
        bArr[2] = bArrA[0];
        bArr[3] = bArrA[1];
        bArr[4] = bArrA[2];
        bArr[5] = bArrA[3];
        bArr[6] = z2 ? (byte) 1 : (byte) 0;
        bArr[7] = z3 ? (byte) 1 : (byte) 0;
        b(bArr);
    }

    public final void a(byte b, int i2, int i3, byte b2, byte b3, boolean z2, boolean z3) {
        az azVarA = az.a(b);
        if (azVarA != null) {
            azVarA.f172n = true;
        }
        if (b == b2) {
            b2 = -1;
        }
        a(b2, b, b3, false);
        byte[] bArr = new byte[14];
        bArr[0] = 7;
        bArr[1] = b;
        byte[] bArrA = be.a(i2);
        bArr[2] = bArrA[0];
        bArr[3] = bArrA[1];
        bArr[4] = bArrA[2];
        bArr[5] = bArrA[3];
        byte[] bArrA2 = be.a(i3);
        bArr[6] = bArrA2[0];
        bArr[7] = bArrA2[1];
        bArr[8] = bArrA2[2];
        bArr[9] = bArrA2[3];
        bArr[10] = b2;
        bArr[11] = b3;
        bArr[12] = (byte) (z2 ? 1 : 0);
        bArr[13] = (byte) (z3 ? 1 : 0);
        b(bArr);
    }

    public final void a(byte b, byte b2, byte b3, byte b4, byte b5, boolean z2, boolean z3, boolean z4, byte b6, byte b7, byte b8, byte b9) {
        byte[] bArr = new byte[13];
        bArr[0] = 8;
        bArr[1] = b;
        bArr[2] = b2;
        bArr[3] = b3;
        bArr[4] = b4;
        bArr[5] = b5;
        bArr[6] = z2 ? (byte) 1 : (byte) 0;
        bArr[7] = z3 ? (byte) 1 : (byte) 0;
        bArr[8] = z4 ? (byte) 1 : (byte) 0;
        bArr[9] = b6;
        bArr[10] = b7;
        bArr[11] = b8;
        bArr[12] = b9;
        b(bArr);
    }

    public final void f() {
        if (f406a != null) {
            b(new byte[]{10, f406a.b});
        }
    }

    public final void a(byte b, byte b2, byte b3, boolean z2, boolean z3) {
        byte[] bArr = new byte[6];
        bArr[0] = 11;
        bArr[1] = b;
        bArr[2] = b2;
        bArr[3] = b3;
        bArr[4] = z2 ? (byte) 1 : (byte) 0;
        bArr[5] = z3 ? (byte) 1 : (byte) 0;
        b(bArr);
    }

    public final void a(byte b, byte b2, int i2) {
        byte[] bArrA = be.a(i2);
        b(new byte[]{12, b, b2, bArrA[0], bArrA[1], bArrA[2], bArrA[3]});
    }

    public final void b(byte b, byte b2, int i2) {
        byte[] bArrA = be.a(i2);
        byte[] bArr = {16, b, b2, bArrA[0], bArrA[1], bArrA[2], bArrA[3]};
        if (f344b) {
            this.f346a.a(b - 2, bArr);
        } else {
            this.f345a.a(bArr);
        }
    }

    public final void a(byte b, byte b2, byte[] bArr) {
        byte[] bArr2 = new byte[4 + (bArr == null ? 0 : bArr.length)];
        bArr2[0] = 17;
        bArr2[1] = b;
        bArr2[2] = b2;
        bArr2[3] = bArr == null ? (byte) 0 : (byte) bArr.length;
        if (bArr2[3] != 0 && bArr != null) {
            byte b3 = 0;
            while (true) {
                byte b4 = b3;
                if (b4 >= bArr.length) {
                    break;
                }
                bArr2[b4 + 4] = bArr[b4];
                b3 = (byte) (b4 + 1);
            }
        }
        b(bArr2);
    }

    public final void c(byte b, byte b2, byte b3) {
        b(new byte[]{18, b, b2, b3});
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final void m97a(byte b, byte b2) {
        b(new byte[]{21, b, b2});
    }

    public final void c(byte b, byte b2, int i2) {
        byte[] bArrA = be.a(i2);
        byte[] bArr = {22, b, b2, bArrA[0], bArrA[1], bArrA[2], bArrA[3]};
        if (f344b) {
            this.f346a.a(b - 2, bArr);
        } else {
            this.f345a.a(bArr);
        }
    }

    private void b(String str) {
        aw awVar = new aw("settings", true);
        try {
            be.f281e = awVar.m22a("rk");
            awVar.b();
        } catch (Exception unused) {
            be.f281e = "";
        }
        if (be.f281e == null) {
            be.f281e = "";
        }
        String str2 = be.f282f;
        String string = "";
        String string2 = "";
        for (int i2 = 0; i2 < str2.length(); i2++) {
            if (i2 % 2 == 0) {
                string = new StringBuffer().append(string).append(9 - Integer.parseInt(str2.substring(i2, i2 + 1))).toString();
            }
        }
        for (int i3 = 0; i3 < string.length(); i3++) {
            string2 = new StringBuffer().append(string2).append(9 - Integer.parseInt(string.substring((string.length() - 1) - i3, string.length() - i3))).toString();
        }
        String strM132a = l.m132a(string2);
        String string3 = "";
        for (int i4 = 0; i4 < be.f281e.length(); i4++) {
            if (be.f281e.charAt(i4) != ' ') {
                string3 = new StringBuffer().append(string3).append(be.f281e.charAt(i4)).toString();
            }
        }
        if (strM132a.equals(string3)) {
            this.h = false;
        } else if (!m91c()) {
            this.h = true;
            this.f339g = 120000L;
        }
        try {
            awVar.b();
        } catch (Exception unused2) {
        }
        try {
            String str3 = (!be.f300m || be.f288l) ? "" : "_bm";
            if (be.f288l) {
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
            be.f266b++;
            System.gc();
            e(50);
            be.f266b++;
            bm = be.a("trails.png", 30, 30);
            f359a = be.a("walls.png", 45, 55);
            f360b = be.a("tree_stubs.png", 50, 60);
            be.f266b++;
            if (!be.f288l) {
                f362d = be.a("stones_20.png", 20, 20);
                be.f266b++;
                f363e = be.a("stones_30.png", 30, 30);
                be.f266b++;
            }
            f364f = be.a("bushes_big.png", 55, 55);
            be.f266b++;
            f365g = be.a("chars/pipyaka.png", 30, 30);
            be.f266b++;
            f366h = be.a("chars/death/pipyaka_explosion.png", 60, 60);
            be.f266b++;
            if (!be.f288l) {
                J = be.a(new StringBuffer().append("chars/death/pipyaka_skulls").append(str3).append(".png").toString(), 40, 34);
                be.f266b++;
                K = be.a(new StringBuffer().append("chars/death/pipyaka_tortilla").append(str3).append(".png").toString(), 36, 36);
                be.f266b++;
                f367i = be.a(new StringBuffer().append("chars/death/pipyaka_parts").append(str3).append(".png").toString(), 23, 23);
                be.f266b++;
            }
            ab = be.a("items/berserker.png", 35, 35);
            be.f266b++;
            aa = be.a("items/kaska.png", 36, 36);
            be.f266b++;
            ac = be.a("items/invisible.png", 35, 35);
            be.f266b++;
            bu = be.a("chars/skins/sock_helm.png", 36, 36);
            be.f266b++;
            ae = be.a("items/banana.png", 22, 18);
            be.f266b++;
            ag = be.a("items/sock.png", 28, 18);
            be.f266b++;
            ai = be.a("items/carrot.png", 22, 29);
            if (!be.f288l) {
                bv = be.a(new StringBuffer().append("fx/pipyaka_hurt1").append(str3).append(".png").toString(), 30, 30);
                be.f266b++;
                bw = be.a(new StringBuffer().append("fx/pipyaka_hurt2").append(str3).append(".png").toString(), 30, 30);
                be.f266b++;
                if (be.f300m) {
                    al = be.a("chars/death/pipyaka_parts1_bm.png", 23, 23);
                    am = be.a("fx/bm_splashes.png", 25, 25);
                    an = be.a("fx/bm_fountain.png", 24, 44);
                    ao = be.a("fx/bm_foots.png", 16, 16);
                }
            }
            ad = be.a("fx/pipyaka_eyes_rolling.png", 18, 11);
            be.f266b++;
            System.gc();
            e(50);
            be.f266b++;
            f368j = be.a("weapons/melon.png", 20, 20);
            be.f266b++;
            f373o = be.a("weapons/melon_thr.png", 20, 20);
            be.f266b++;
            f374p = be.a("weapons/ananas.png", 40, 40);
            be.f266b++;
            f369k = be.a("weapons/rabber_melon.png", 30, 30);
            be.f266b++;
            f370l = be.a("weapons/melon_explosion.png", 60, 60);
            be.f266b++;
            f376r = be.a("weapons/ananas_exploding.png", 60, 60);
            be.f266b++;
            ay = be.a("weapons/mine.png", 16, 14);
            f377s = be.a("weapons/melon_hard.png", 20, 20);
            f378t = be.a("weapons/melon_thr_hard.png", 20, 20);
            f379u = be.a("weapons/rabber_melon_hard.png", 30, 30);
            f380v = be.a("weapons/ananas_hard.png", 40, 40);
            f381w = be.a("weapons/ananas_exploding_hard.png", 60, 60);
            f383y = be.a("weapons/melon_explosion_hard.png", 60, 60);
            if (be.aa != 0) {
                f371m = be.a("weapons/melon_parts.png", 20, 20);
                f384z = be.a("weapons/melon_parts_hard.png", 20, 20);
            }
            be.f266b++;
            if (be.aa != 0) {
                f375q = be.a("weapons/ananas_parts.png", 26, 26);
                f382x = be.a("weapons/ananas_parts_hard.png", 26, 26);
            }
            be.f266b++;
            if (!be.f288l) {
                f372n = be.a("weapons/melon_crater.png", 35, 35);
                be.f266b++;
                f361c = be.a("walls_craters.png", 35, 35);
                be.f266b++;
                if (be.f300m) {
                    aj = be.a("fx/bm_blood_pool.png", 60, 60);
                }
                as = be.a("weapons/bomb_crater.png", 40, 40);
            }
            L = be.a("fx/egg.png", 60, 49);
            be.f266b++;
            if (be.aa != 0) {
                M = be.a("fx/egg_parts.png", 30, 30);
            }
            be.f266b++;
            if (!be.f288l) {
                bp = be.a("fx/map_overlay.png", 30, 30);
                be.f266b++;
                if (be.f273d >= 176 && be.f272c >= 176 && (be.f273d - 176) % 4 == 0 && (be.f272c - 176) % 4 == 0) {
                    bq = be.a("fx/overlay_corn.png", 88, 88);
                    br = be.a("fx/overlay_vert.png", 4, 88);
                    bs = be.a("fx/overlay_horiz.png", 88, 4);
                }
            }
            bt = be.a("fx/team_pods.png", 36, 24);
            be.f266b++;
            N = be.a("fx/hp_pod_l.png", 7, 9);
            O = be.a("fx/hp_pod_m.png", 6, 9);
            P = be.a("fx/hp_pod_r.png", 7, 9);
            be.f266b++;
            Q = be.a("fx/hp_scores.png", 5, 6);
            S = be.a("fx/hp_scores_extra.png", 5, 6);
            be.f266b++;
            ap = be.a("weapons/bomb.png", 30, 30);
            if (be.aa != 0) {
                aq = be.a("weapons/bomb_parts.png", 22, 22);
            }
            ar = be.a("weapons/bomb_explosion.png", 60, 60);
            at = be.a("fx/spark.png", 22, 22);
            if (!be.f288l) {
                av = be.a("fx/cloud_white_small.png", 24, 24);
                aw = be.a("fx/cloud_black_medium.png", 30, 30);
            }
            System.gc();
            e(50);
            be.f266b++;
            if (!be.f288l) {
                f389E = be.a("fx/flash_red.png", 120, 100);
                be.f266b++;
                f390F = be.a("fx/flash_blue.png", 120, 100);
                be.f266b++;
                f391G = be.a("fx/flash_yellow_small.png", 60, 50);
                be.f266b++;
                f392H = be.a("fx/flash_yellow.png", 120, 100);
                I = be.a("fx/flash_yellow_very_small.png", 25, 21);
            }
            au = be.a("fx/explosion_fire.png", 60, 60);
            if (!be.f288l) {
                f385A = be.a("fx/shadows/shadow_small.png", 20, 15);
                be.f266b++;
                f386B = be.a("fx/shadows/shadow_medium.png", 34, 18);
                f387C = be.a("fx/shadows/shadow_medium2.png", 47, 25);
                be.f266b++;
                f388D = be.a("fx/shadows/shadow_big.png", 68, 36);
                be.f266b++;
                bn = be.a("tree_shadow.png", 150, 105);
                be.f266b++;
            }
            R = be.a("fx/hp_flow.png", 8, 9);
            T = be.a("fx/hp_flow_extra.png", 8, 9);
            be.f266b++;
            U = be.a("weapons/rake.png", 42, 48);
            be.f266b++;
            V = be.a("weapons/brick.png", 20, 17);
            be.f266b++;
            W = be.a("weapons/brick_explosion.png", 45, 45);
            be.f266b++;
            X = be.a("fx/stars_blue.png", 15, 15);
            be.f266b++;
            Z = be.a("fx/stars_red.png", 15, 15);
            Y = be.a("fx/stars_white.png", 15, 15);
            be.f266b++;
            af = be.a("weapons/banana_skin.png", 30, 30);
            be.f266b++;
            ah = be.a("weapons/sock.png", 20, 20);
            be.f266b++;
            ax = be.a("fx/cloud_green_medium.png", 30, 30);
            be.f266b++;
            if (m92a() == 2) {
                ak = be.a("fx/ctf_flag.png", 17, 20);
                f393a = Image.createImage("/fx/ctf_flag_thread.png");
                bx = be.a("fx/ctf_flag_base.png", 40, 40);
            }
            bo = be.a("tree_crowns.png", 105, 92);
            be.f266b += 3;
            if (m95d()) {
                f394a = new k[3];
                for (int i5 = 0; i5 < 3; i5++) {
                    f394a[i5] = be.a(new StringBuffer().append("fx/rain").append(i5).append(".png").toString(), 50, 80);
                }
                by = be.a("fx/rain_drop.png", 16, 16);
                f395b = new k[3];
                for (int i6 = 0; i6 < 3; i6++) {
                    f395b[i6] = be.a(new StringBuffer().append("fx/cloud").append(i6).append(".png").toString(), f349d[i6] / 2, f350e[i6]);
                }
            }
            System.gc();
            e(50);
            be.f266b++;
            az = be.a("trampoline.png", 40, 35);
            aA = be.a("items/bag.png", 30, 30);
            be.f266b++;
        } catch (Exception unused3) {
        }
        as.a(new StringBuffer().append("/maps/").append(str).toString(), f343e == 0 && be.f293d > be.f294e);
        be.f266b += 5;
        bl = be.a("ground_grass.png", 30, 30);
        be.f266b++;
        a(0, 0, (ax) null);
        f445C = (byte) 0;
        be.f266b++;
        e();
        int i7 = be.f266b + 1;
        be.f266b = i7;
        be.f266b = i7 + 1;
        b.a = false;
        be.f266b++;
        f420a = new at((byte) 0, ab, at.a[0]);
        f421b = new at((byte) 0, ac, at.a[1]);
        f425f = new at((byte) 0, aa, at.a[12]);
        f422c = new at((byte) 0, bu, at.a[8]);
        if (bv != null) {
            f423d = new at((byte) 0, bv, at.a[9]);
        }
        if (bw != null) {
            f424e = new at((byte) 0, bw, at.a[10]);
        }
        f426g = new at((byte) 1, bz, at.a[15]);
        f427h = new at((byte) 1, bC, at.a[16]);
        f428i = new at((byte) 1, bB, at.a[17]);
        be.f266b++;
        if (m92a() == 2) {
            byte b = 0;
            if (f409c != null) {
                for (int i8 = 0; i8 < f409c.size(); i8++) {
                    ag agVar = (ag) f409c.elementAt(i8);
                    if (agVar.c == 4 || agVar.c == 5) {
                        b = (byte) (b + 1);
                    }
                }
            }
            if (b == 2) {
                br brVar = new br((byte) 6, (byte) -1, (byte) -1, false);
                f353a = brVar;
                brVar.f562b = (byte) 0;
                f353a.b();
                br brVar2 = new br((byte) 6, (byte) -1, (byte) -1, false);
                f354b = brVar2;
                brVar2.f562b = (byte) 1;
                f354b.b();
            } else {
                be.f263a = (byte) 1;
            }
        }
        be.f310a = null;
        be.b();
        be.f266b++;
        System.gc();
        e(50);
        be.f266b++;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (_s < 1) {
            while (_c < this._b) {
                if (isShown()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    _h();
                    repaint();
                    serviceRepaints();
                    int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                    if (iCurrentTimeMillis < this._a) {
                        try {
                            Thread.sleep(this._a - iCurrentTimeMillis);
                        } catch (Exception e) {
                        }
                        _c += (long) this._a;
                    } else {
                        _c += (long) this._a;
                    }
                }
            }
            _f();
            try {
                _i();
                return;
            } catch (Exception e2) {
                return;
            }
        }
        this.f328c = false;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long jCurrentTimeMillis3 = 0;
        long jCurrentTimeMillis4 = jCurrentTimeMillis2;
        while (this.s == 0) {
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            if (be.f262a != 0 || b()) {
                k();
                if (this.e % 2 == 0) {
                    w.a.repaint();
                    w.a.serviceRepaints();
                }
                long jCurrentTimeMillis6 = 41 - (System.currentTimeMillis() - jCurrentTimeMillis5);
                if (jCurrentTimeMillis6 > 0) {
                    try {
                        Thread.sleep(jCurrentTimeMillis6);
                    } catch (Exception unused) {
                    }
                }
                Thread.yield();
            } else {
                if (jCurrentTimeMillis3 > 0 && jCurrentTimeMillis5 - jCurrentTimeMillis3 > 100) {
                    jCurrentTimeMillis3 = 0;
                    this.f328c = false;
                    w.a.e = false;
                }
                if (!this.f328c && !w.a.e) {
                    if (jCurrentTimeMillis5 >= jCurrentTimeMillis4 + ((long) this.o)) {
                        k();
                        this.n++;
                        jCurrentTimeMillis4 = System.currentTimeMillis();
                    }
                    long j = jCurrentTimeMillis5 - jCurrentTimeMillis2;
                    if (j > 0 && j < 1000) {
                        a(((long) (this.n * 1000)) / j, false);
                    } else if (j >= 1000) {
                        if (a == 0) {
                            a = this.l;
                        } else {
                            a = (a + this.l) / 2;
                        }
                        this.l = 0;
                        if (f327b == 0) {
                            f327b = this.n;
                        } else {
                            f327b = (f327b + this.n) / 2;
                        }
                        this.n = 0;
                        a(f327b, true);
                        jCurrentTimeMillis2 = jCurrentTimeMillis5;
                    }
                    boolean z2 = true;
                    if (this.m > 0 && f326b[this.m - 1][(int) (this.d % 12)] == 0) {
                        z2 = false;
                    }
                    this.d++;
                    if (z2) {
                        jCurrentTimeMillis3 = System.currentTimeMillis();
                        this.f328c = true;
                        w.a.repaint();
                        w.a.serviceRepaints();
                    }
                }
                Thread.yield();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:612:0x12a4  */
    /* JADX WARN: Code duplicated, block: B:614:0x12aa  */
    /* JADX WARN: Code duplicated, block: B:616:0x12b2  */
    /* JADX WARN: Code duplicated, block: B:694:? A[RETURN, SYNTHETIC] */
    private void k() {
        byte[] bArrA;
        byte bNextInt;
        this.e++;
        f355a++;
        if (!m91c()) {
            if (f344b) {
                this.f346a.i();
            } else {
                this.f345a.g();
            }
        }
        f357i = _n();
        if (be.f262a == 1 && !be.f265d) {
            be.f270a.d();
        }
        if (this.j && !be.f265d) {
            if (this.E > 0) {
                this.E--;
                if (this.E == 0) {
                    this.k = !this.k;
                }
            } else if (this.k) {
                if (this.C < this.D) {
                    this.C++;
                }
                if (this.C >= this.D) {
                    this.E = 40;
                }
            } else {
                if (this.C > 0) {
                    this.C--;
                }
                if (this.C <= 0) {
                    this.E = 40;
                }
            }
            if (this.f351n == -1) {
                if (this.G == 0) {
                    this.G = 1;
                }
                if (this.G < this.F) {
                    this.G <<= 1;
                    if (this.G > this.F) {
                        this.G = this.F;
                        this.f351n = (byte) 0;
                        this.j = false;
                    }
                }
            } else if (this.f351n == 1) {
                if (this.G > 0) {
                    this.G /= 2;
                } else {
                    this.f351n = (byte) 0;
                }
            }
        }
        if (b()) {
            this.b = _n();
            this.c = _n();
        } else {
            if (!m91c()) {
                long j_n = _n();
                if (this.b == 0) {
                    this.b = j_n;
                } else if (j_n - this.b > 24999) {
                    if (f406a != null) {
                        l.c(f406a);
                    }
                    this.b = j_n;
                }
                if (f344b) {
                    if (this.c == 0) {
                        this.c = j_n;
                    } else if (j_n - this.c > 4999) {
                        if (be.Y >= 140) {
                            int i2 = 0;
                            byte bNextInt2 = -1;
                            while (true) {
                                i2++;
                                if (i2 > 10) {
                                    bNextInt = -1;
                                    break;
                                }
                                bNextInt = (byte) (2 + be.f312a.nextInt(f460c - 2));
                                bNextInt2 = (byte) (2 + be.f312a.nextInt(f461d - 2));
                                if (f462a == null || f462a[bNextInt][bNextInt2].f606a == null) {
                                    if (br.a(bNextInt, bNextInt2) == null && az.a(bNextInt, bNextInt2, 1, (az) null) == null) {
                                        break;
                                    }
                                }
                            }
                            if (bNextInt != -1) {
                                be.Y -= 140;
                                new br((byte) 11, bNextInt, bNextInt2, false);
                                c((byte) 11, bNextInt, bNextInt2);
                            }
                        }
                        this.c = j_n;
                    }
                }
            }
            if (this.h) {
                if (this.f340h == -1) {
                    this.f340h = _n();
                }
                this.f339g -= _n() - this.f340h;
                this.f340h = _n();
                if (this.f339g <= 0) {
                    this.f339g = 0L;
                    if (f344b) {
                        this.f346a.e();
                        this.f346a.c();
                    } else {
                        this.f345a.c();
                    }
                    a(2);
                }
            }
            if (this.f348a != null) {
                ai aiVar = this.f348a;
                if (aiVar.a <= 0) {
                    aiVar.a++;
                }
                int i3 = 0;
                while (i3 < aiVar.f36a.size()) {
                    av avVar = (av) aiVar.f36a.elementAt(i3);
                    avVar.f83a++;
                    if (!(avVar.f83a < 60)) {
                        aiVar.f36a.removeElementAt(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            if (this.p > 0) {
                this.p--;
            }
            this.f333d++;
            if (this.f333d > 11) {
                this.f333d = 0;
            }
        }
        if (f445C == 0) {
            if (!b()) {
                if (f406a == null || !f406a.h() || f406a.f173o) {
                    d();
                } else {
                    byte b = -1;
                    if (this.f429p != 0) {
                        b = 0;
                        if (this.f429p == 1) {
                            this.f429p = (byte) 0;
                        }
                    }
                    if (this.f431r != 0) {
                        b = 2;
                        if (this.f431r == 1) {
                            this.f431r = (byte) 0;
                        }
                    }
                    if (this.f432s != 0) {
                        b = 3;
                        if (this.f432s == 1) {
                            this.f432s = (byte) 0;
                        }
                    }
                    if (this.f430q != 0) {
                        b = 1;
                        if (this.f430q == 1) {
                            this.f430q = (byte) 0;
                        }
                    }
                    if (b != -1) {
                        boolean z2 = false;
                        if (_n() - this.f438j < 300) {
                            this.f438j = _n();
                            z2 = true;
                        }
                        if (f406a.a(b, z2) && !m91c()) {
                            a(f406a.b, f406a.j, f406a.k, b, z2);
                        }
                    }
                    if (this.f433t != 0) {
                        if (f406a.f160a == null) {
                            if (f406a.f167m != -1) {
                                int iA = f406a.a((byte) f406a.f167m, false, f406a.j, f406a.k, (byte[]) null);
                                if (iA == 2) {
                                    if (f355a - this.f >= 75) {
                                        new ba(null, ((ax) f406a).f / 10, (((ax) f406a).g / 10) - 25, (byte) 8, true, 0).f232a = "^27~";
                                        this.f = f355a;
                                    }
                                } else if (iA == 0 && f406a.f163a[f406a.f167m] != -1) {
                                    c(new StringBuffer().append(bq.a(f406a.f167m)).append(be.f271a.c).append(f406a.f163a[f406a.f167m]).toString());
                                }
                            }
                            b(true);
                        } else if (f406a.f160a.b() || f406a.f160a.c()) {
                            f406a.f160a.m52a();
                        } else {
                            f406a.f160a.a((byte) -1, f406a.f167m);
                        }
                        this.f433t = (byte) 0;
                    } else if (this.f434u != 0 && f406a.f168n != -1) {
                        if (f406a.f168n < 14) {
                            int iA2 = f406a.a((byte) f406a.f168n, false, f406a.j, f406a.k, (byte[]) null);
                            if (iA2 == 2) {
                                if (f355a - this.f >= 75) {
                                    new ba(null, ((ax) f406a).f / 10, (((ax) f406a).g / 10) - 25, (byte) 8, true, 0).f232a = "^27~";
                                    this.f = f355a;
                                }
                            } else if (iA2 == 0 && f406a.f163a[f406a.f168n] != -1) {
                                c(new StringBuffer().append(bq.a(f406a.f168n)).append(be.f271a.c).append(f406a.f163a[f406a.f168n]).toString());
                            }
                        } else {
                            f406a.b((byte) (f406a.f168n - 14), false);
                        }
                        b(false);
                        this.f434u = (byte) 0;
                    }
                    if (this.f435v != 0) {
                        f406a.a(false, (byte) -1, (byte) -1, false, false);
                        this.f435v = (byte) 0;
                    }
                }
            }
            if (m91c()) {
            }
            if (f344b) {
                this.f346a.h();
            } else {
                this.f345a.f();
            }
        }
        if (f445C == f440x) {
            if (this.f429p != 0) {
                f448J += this.f442z;
                if (this.f429p == 1) {
                    this.f429p = (byte) 0;
                }
            }
            if (this.f430q != 0) {
                f447I -= this.f442z;
                if (this.f430q == 1) {
                    this.f430q = (byte) 0;
                }
            }
            if (this.f431r != 0) {
                f448J -= this.f442z;
                if (this.f431r == 1) {
                    this.f431r = (byte) 0;
                }
            }
            if (this.f432s != 0) {
                f447I += this.f442z;
                if (this.f432s == 1) {
                    this.f432s = (byte) 0;
                }
            }
            if (f447I < (be.f272c / 2) + this.f444B) {
                f447I = (be.f272c / 2) + this.f444B;
            } else if (f447I > ((f460c * 30) - (be.f272c / 2)) - this.f444B) {
                f447I = ((f460c * 30) - (be.f272c / 2)) - this.f444B;
            }
            if (f448J < (be.f273d / 2) + this.f444B) {
                f448J = (be.f273d / 2) + this.f444B;
            } else if (f448J > ((f461d * 30) - (be.f273d / 2)) - this.f444B) {
                f448J = ((f461d * 30) - (be.f273d / 2)) - this.f444B;
            }
        }
        a(f447I, f448J, f446a);
        byte b2 = f445C == f440x ? this.f443A : (byte) 60;
        int i4 = f451K - f449j;
        int i5 = i4;
        if (i4 > b2) {
            i5 = b2;
        }
        int i6 = f452L - f450k;
        int i7 = i6;
        if (i6 > b2) {
            i7 = b2;
        }
        f449j += i5 / 5;
        f450k += i7 / 5;
        if (f458R >= 0) {
            int i8 = f458R - 1;
            f458R = i8;
            if (i8 > 0) {
                if (f458R < 3) {
                    f457Q /= 2;
                }
                if (f457Q > 0) {
                    f455O = be.f312a.nextInt(f457Q) - be.f312a.nextInt(f457Q);
                    f456P = be.f312a.nextInt(f457Q) - be.f312a.nextInt(f457Q);
                } else {
                    f458R = 0;
                }
            }
            if (f458R == 0) {
                f458R = -1;
                f455O = 0;
                f456P = 0;
            }
            f449j += f455O;
            f450k += f456P;
        }
        if (f449j < this.f444B) {
            f449j = this.f444B;
        }
        if (f449j + be.f272c > (f460c * 30) - this.f444B) {
            f449j = ((f460c * 30) - be.f272c) - this.f444B;
        }
        if (f450k < this.f444B) {
            f450k = this.f444B;
        }
        if (f450k + be.f273d > (f461d * 30) - this.f444B) {
            f450k = ((f461d * 30) - be.f273d) - this.f444B;
        }
        f463e = (byte) Math.abs(f449j / 30);
        f464f = (byte) Math.abs(f450k / 30);
        f465g = (byte) ((be.f272c / 30) + 2);
        f466h = (byte) ((be.f273d / 30) + 2);
        if (f463e < 0) {
            f463e = (byte) 0;
        }
        if (f464f < 0) {
            f464f = (byte) 0;
        }
        if (f463e + f465g > f460c) {
            f465g = (byte) (f460c - f463e);
        }
        if (f464f + f466h > f461d) {
            f466h = (byte) (f461d - f464f);
        }
        f467i = (byte) (f463e - f471D);
        f468j = (byte) (f464f - f471D);
        f469k = (byte) (f465g + (f471D << 1));
        f470l = (byte) (f466h + (f471D << 1));
        if (f467i < 0) {
            f469k = (byte) (f469k + f467i);
            f467i = (byte) 0;
        }
        if (f468j < 0) {
            f470l = (byte) (f470l + f468j);
            f468j = (byte) 0;
        }
        if (f467i + f469k > f460c) {
            f469k = (byte) (f460c - f467i);
        }
        if (f468j + f470l > f461d) {
            f470l = (byte) (f461d - f468j);
        }
        if (!b()) {
            if (f407a != null) {
                int i9 = 0;
                while (i9 < f407a.size()) {
                    if (((az) f407a.elementAt(i9)).f121b) {
                        f407a.removeElementAt(i9);
                        i9--;
                    } else {
                        ((az) f407a.elementAt(i9)).mo30a();
                    }
                    i9++;
                }
            }
            if ((m91c() || f344b) && f416j != null && f355a % 2 == 0) {
                this.f334a = false;
                int i10 = 0;
                while (i10 < f416j.size()) {
                    ay ayVar = (ay) f416j.elementAt(i10);
                    if (ayVar.f95a) {
                        f416j.removeElementAt(i10);
                        i10--;
                    } else if (ayVar.f101d) {
                        ayVar.f102a -= 2;
                        if (ayVar.f102a <= 0) {
                            ayVar.a(ayVar.f103a);
                        }
                    } else {
                        ayVar.a();
                    }
                    i10++;
                }
            }
            if (f418l != null) {
                int i11 = 0;
                while (i11 < f418l.size()) {
                    if (((bp) f418l.elementAt(i11)).f498a) {
                        f418l.removeElementAt(i11);
                        i11--;
                    } else {
                        ((bp) f418l.elementAt(i11)).mo30a();
                    }
                    i11++;
                }
            }
            if (f414h != null) {
                int i12 = 0;
                while (i12 < f414h.size()) {
                    if (((ba) f414h.elementAt(i12)).f230a) {
                        f414h.removeElementAt(i12);
                        i12--;
                    } else {
                        ((ba) f414h.elementAt(i12)).b();
                    }
                    i12++;
                }
            }
            if (f411e != null) {
                int i13 = 0;
                while (i13 < f411e.size()) {
                    if (((bq) f411e.elementAt(i13)).f523a) {
                        f411e.removeElementAt(i13);
                        i13--;
                    } else {
                        ((bq) f411e.elementAt(i13)).m114a();
                    }
                    i13++;
                }
            }
            if (f410d != null) {
                int i14 = 0;
                while (i14 < f410d.size()) {
                    if (((aj) f410d.elementAt(i14)).f37a) {
                        f410d.removeElementAt(i14);
                        i14--;
                    } else {
                        ((aj) f410d.elementAt(i14)).mo30a();
                    }
                    i14++;
                }
            }
            if (at != null) {
                k kVar = at;
                kVar.a++;
                if (kVar.a >= kVar.g) {
                    kVar.a = 0;
                }
            }
            if (f412f != null) {
                int i15 = 0;
                while (i15 < f412f.size()) {
                    if (((bs) f412f.elementAt(i15)).f573a) {
                        bs.a--;
                        f412f.removeElementAt(i15);
                        i15--;
                    } else {
                        ((bs) f412f.elementAt(i15)).mo30a();
                    }
                    i15++;
                }
            }
            if (f419a != null) {
                f419a.run();
            }
            for (int i16 = 0; i16 < f461d; i16++) {
                for (int i17 = 0; i17 < f460c; i17++) {
                    if (f462a[i17][i16].f606a != null) {
                        f462a[i17][i16].f606a.a();
                    }
                }
            }
            if (f413g != null) {
                int i18 = 0;
                while (i18 < f413g.size()) {
                    ae aeVar = (ae) f413g.elementAt(i18);
                    if (aeVar.c > 0) {
                        aeVar.c--;
                    }
                    if (aeVar.f28a != null) {
                        aeVar.f28a.b();
                    }
                    if (((ae) f413g.elementAt(i18)).c == 0 && !ax.b((byte) (((ae) f413g.elementAt(i18)).a / 30), (byte) (((ae) f413g.elementAt(i18)).b / 30))) {
                        f413g.removeElementAt(i18);
                        i18--;
                    }
                    i18++;
                }
            }
            if (f415i != null) {
                int i19 = 0;
                while (i19 < f415i.size()) {
                    if (((br) f415i.elementAt(i19)).f553a) {
                        f415i.removeElementAt(i19);
                        i19--;
                    } else {
                        ((br) f415i.elementAt(i19)).mo30a();
                    }
                    i19++;
                }
                if (m92a() == 2 && f353a != null && f354b != null) {
                    int i20 = f473S + 1;
                    f473S = i20;
                    if (i20 >= 19) {
                        f473S = 0;
                    }
                    f353a.mo30a();
                    f354b.mo30a();
                    if (!f353a.d()) {
                        f341a.a((byte) 0, (byte) 0, (byte) -1, (byte) 0, (byte) 0, (byte) 0);
                    }
                    if (!f354b.d()) {
                        f341a.a((byte) 1, (byte) 0, (byte) -1, (byte) 0, (byte) 0, (byte) 0);
                    }
                }
            }
            this.f479U = 0;
            this.f480V = 0;
            for (int i21 = 0; i21 < f461d; i21++) {
                for (int i22 = 0; i22 < f460c; i22++) {
                    if (f462a[i22][i21].f607a != null) {
                        boolean z3 = true;
                        for (int i23 = 0; i23 < f462a[i22][i21].f607a.length; i23++) {
                            if (f462a[i22][i21].f607a[i23] != null) {
                                z3 = false;
                                boolean z4 = false;
                                this.f479U++;
                                if (f462a[i22][i21].f607a[i23].f592a != null) {
                                    this.f480V++;
                                }
                                f462a[i22][i21].f607a[i23].mo30a();
                                if (f462a[i22][i21].f607a[i23].f599b == 0 && !f462a[i22][i21].f607a[i23].mo27b()) {
                                    z4 = true;
                                }
                                if (!f462a[i22][i21].f607a[i23].c()) {
                                    z4 = true;
                                }
                                if (z4) {
                                    f462a[i22][i21].f607a[i23] = null;
                                    this.f479U--;
                                } else if (f462a[i22][i21].f607a[i23].j && !f462a[i22][i21].f607a[i23].mo28a()) {
                                    f462a[i22][i21].f607a[i23].j = false;
                                    if (f462a[i22][i21].f607a[i23].j != i22 || f462a[i22][i21].f607a[i23].k != i21) {
                                        a(f462a[i22][i21].f607a[i23], true);
                                        f462a[i22][i21].f607a[i23] = null;
                                    }
                                }
                            }
                        }
                        if (z3) {
                            f462a[i22][i21].f607a = null;
                        }
                    }
                }
            }
            if (this.f480V - be.Z > 0) {
                boolean z5 = false;
                for (int i24 = 0; i24 < f461d; i24++) {
                    for (int i25 = 0; i25 < f460c; i25++) {
                        if (f462a[i25][i24].f607a != null) {
                            for (int i26 = 0; i26 < f462a[i25][i24].f607a.length; i26++) {
                                if (f462a[i25][i24].f607a[i26] != null && f462a[i25][i24].f607a[i26].f599b == 0) {
                                    if (this.f480V - be.Z > 0) {
                                        f462a[i25][i24].f607a[i26] = null;
                                        this.f480V--;
                                    } else {
                                        z5 = true;
                                    }
                                }
                                if (z5) {
                                    break;
                                }
                            }
                        }
                        if (z5) {
                            break;
                        }
                    }
                    if (z5) {
                        break;
                    }
                }
            }
            if (f344b || m91c()) {
                if (f344b) {
                    boolean z6 = false;
                    if (b.a && f355a % 375 == 0) {
                        z6 = true;
                    }
                    for (int i27 = 0; i27 < f407a.size(); i27++) {
                        az azVar = (az) f407a.elementAt(i27);
                        if (z6 && azVar.f160a != null && azVar.f163a != null) {
                            b.m60a(azVar);
                        }
                        if (azVar.g() && azVar.f174a != -1 && f355a - azVar.f174a >= 200 && (bArrA = az.a((az) f407a.elementAt(i27))) != null) {
                            if (f406a != null && ((az) f407a.elementAt(i27)).b == f406a.b) {
                                a((ax) f406a, false);
                            }
                            if (f344b) {
                                b(new byte[]{2, ((az) f407a.elementAt(i27)).b, bArrA[0], bArrA[1]});
                            }
                        }
                    }
                }
                if (m91c()) {
                    if (f417k != null) {
                        for (int i28 = 0; i28 < f417k.size(); i28++) {
                            ((o) f417k.elementAt(i28)).a();
                        }
                    }
                    if (f406a != null && f406a.g() && f406a.f174a != -1 && f355a - f406a.f174a >= 50) {
                        if (this.f329d) {
                            a(false);
                        } else {
                            if (az.a(f406a) != null) {
                                a((ax) f406a, false);
                            }
                            this.f329d = true;
                        }
                    }
                }
                if (!m91c()) {
                    if (be.f263a == 2) {
                        b.f220b = f354b.j;
                        b.f221c = f354b.k;
                        b.d = f353a.j;
                        b.f222e = f353a.k;
                    }
                    for (int i29 = 0; i29 < f409c.size(); i29++) {
                        ag agVar = (ag) f409c.elementAt(i29);
                        if (agVar.f34a) {
                            agVar.f35a--;
                            if (agVar.f35a <= 0) {
                                if (agVar.c == 3) {
                                    new br(agVar.f, agVar.a, agVar.b, true);
                                    if (f344b) {
                                        c(agVar.f, agVar.a, agVar.b);
                                    }
                                }
                                if (agVar.c == 1) {
                                    bq.a(agVar.f, agVar.a, agVar.b, null, null, true);
                                    if (f344b) {
                                        b(new byte[]{19, agVar.f, agVar.a, agVar.b, 0, 0});
                                    }
                                }
                                agVar.f34a = false;
                            }
                        }
                    }
                }
            }
            f357i = _n() - f357i;
        }
        if (m91c()) {
            if (f344b) {
                this.f346a.h();
            } else {
                this.f345a.f();
            }
        }
    }

    public final void g() {
        this.l++;
        this.f328c = false;
    }

    private void a(long j, boolean z2) {
        if (j > 24) {
            if (this.m <= 0) {
                this.o++;
                return;
            } else {
                if (z2) {
                    this.m--;
                    return;
                }
                return;
            }
        }
        if (j < 24) {
            if (this.o >= 2) {
                this.o--;
                return;
            }
            this.o = 0;
            if (this.m >= 8 || !z2) {
                return;
            }
            this.m++;
        }
    }

    private void c(String str) {
        if (this.p == 0) {
            this.p = 80;
        } else if (this.p <= 20) {
            this.p = 80 - this.p;
        } else if (this.p < 60) {
            this.p = 60;
        }
        this.f336b = str;
    }

    /* JADX WARN: Code duplicated, block: B:589:0x108f A[Catch: Exception -> 0x22a5, TryCatch #0 {Exception -> 0x22a5, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x000b, B:8:0x0012, B:10:0x0019, B:13:0x0025, B:14:0x0029, B:16:0x0034, B:17:0x0038, B:19:0x0043, B:21:0x0053, B:22:0x007b, B:24:0x008b, B:25:0x00b3, B:26:0x00b9, B:27:0x00bf, B:29:0x00c7, B:31:0x00e9, B:33:0x00fc, B:35:0x0112, B:36:0x0115, B:37:0x0142, B:40:0x014b, B:42:0x0156, B:44:0x017e, B:45:0x0184, B:46:0x018a, B:49:0x0193, B:51:0x019e, B:53:0x01b2, B:55:0x01ba, B:74:0x024c, B:57:0x01c2, B:59:0x01ca, B:61:0x01da, B:63:0x01e2, B:65:0x01eb, B:69:0x01fd, B:71:0x0206, B:73:0x0216, B:72:0x0211, B:67:0x01f5, B:75:0x0252, B:77:0x0259, B:80:0x0262, B:82:0x026d, B:84:0x0282, B:122:0x047b, B:86:0x028b, B:88:0x0291, B:90:0x02b9, B:92:0x02c2, B:93:0x0309, B:94:0x034d, B:96:0x0353, B:98:0x037b, B:100:0x0384, B:102:0x038a, B:104:0x03c7, B:108:0x03ea, B:110:0x03f7, B:107:0x03e5, B:109:0x03f0, B:111:0x0401, B:113:0x0407, B:115:0x0444, B:119:0x0467, B:121:0x0474, B:118:0x0462, B:120:0x046d, B:123:0x0481, B:124:0x048a, B:126:0x0495, B:127:0x0499, B:129:0x04a4, B:132:0x04b4, B:134:0x04c4, B:136:0x04d4, B:138:0x04e7, B:139:0x0502, B:140:0x0508, B:141:0x050e, B:142:0x0514, B:143:0x0518, B:145:0x0523, B:146:0x0527, B:148:0x0532, B:151:0x053b, B:153:0x0546, B:155:0x055b, B:157:0x0564, B:158:0x056a, B:159:0x0570, B:160:0x0576, B:161:0x057c, B:163:0x0583, B:165:0x0589, B:167:0x058f, B:169:0x0595, B:171:0x059e, B:172:0x05db, B:174:0x05e4, B:175:0x0621, B:176:0x0625, B:178:0x0630, B:179:0x0634, B:183:0x0644, B:187:0x0652, B:223:0x070e, B:201:0x068f, B:203:0x0699, B:207:0x06af, B:210:0x06c1, B:212:0x06ca, B:213:0x06d7, B:217:0x06e5, B:218:0x06f2, B:220:0x06fb, B:222:0x0704, B:192:0x0669, B:195:0x0678, B:224:0x0714, B:225:0x0718, B:227:0x0723, B:229:0x0730, B:231:0x0740, B:233:0x0750, B:234:0x075e, B:235:0x0764, B:236:0x0768, B:238:0x0773, B:241:0x077c, B:243:0x0787, B:245:0x079b, B:247:0x07a4, B:249:0x07ad, B:250:0x07b3, B:251:0x07b9, B:252:0x07bf, B:253:0x07c3, B:255:0x07ce, B:258:0x07de, B:260:0x07ee, B:262:0x07ff, B:264:0x0815, B:266:0x0831, B:268:0x0839, B:269:0x083f, B:270:0x0845, B:272:0x084f, B:275:0x0858, B:277:0x0863, B:279:0x0877, B:281:0x0880, B:283:0x0889, B:284:0x088f, B:285:0x0895, B:288:0x089e, B:290:0x08a9, B:292:0x08be, B:294:0x08c7, B:296:0x08cf, B:298:0x08da, B:299:0x08e3, B:300:0x08e9, B:303:0x08f2, B:305:0x08fd, B:307:0x0911, B:309:0x091a, B:311:0x0923, B:312:0x0960, B:313:0x0966, B:316:0x096f, B:318:0x097a, B:320:0x098e, B:322:0x0997, B:324:0x09a0, B:325:0x09a6, B:326:0x09ac, B:329:0x09bc, B:331:0x09cc, B:333:0x09dc, B:335:0x09ef, B:336:0x0a0a, B:337:0x0a10, B:340:0x0a19, B:342:0x0a24, B:344:0x0a35, B:346:0x0a3e, B:348:0x0a47, B:349:0x0a4d, B:350:0x0a53, B:352:0x0a5a, B:354:0x0a60, B:356:0x0a66, B:358:0x0a70, B:360:0x0a7a, B:362:0x0a83, B:363:0x0a8a, B:365:0x0a94, B:367:0x0a9e, B:369:0x0aa7, B:370:0x0aae, B:373:0x0ab7, B:375:0x0ac2, B:377:0x0ad6, B:379:0x0adf, B:381:0x0ae8, B:382:0x0aee, B:383:0x0af4, B:385:0x0b01, B:387:0x0b11, B:389:0x0b21, B:391:0x0b31, B:392:0x0b3f, B:395:0x0b4f, B:397:0x0b5f, B:399:0x0b70, B:401:0x0b86, B:403:0x0ba2, B:405:0x0baa, B:406:0x0bb0, B:407:0x0bb6, B:408:0x0bbc, B:409:0x0bc0, B:411:0x0bcb, B:413:0x0bd8, B:415:0x0be8, B:417:0x0bf8, B:418:0x0c06, B:419:0x0c0c, B:420:0x0c12, B:423:0x0c1b, B:425:0x0c26, B:427:0x0c3a, B:429:0x0c42, B:431:0x0c52, B:432:0x0c66, B:434:0x0c88, B:435:0x0c8e, B:436:0x0c94, B:437:0x0c98, B:439:0x0ca3, B:440:0x0ca7, B:442:0x0cb2, B:444:0x0cbf, B:446:0x0ccf, B:448:0x0d09, B:449:0x0d17, B:451:0x0d24, B:453:0x0d34, B:454:0x0d42, B:457:0x0d4b, B:459:0x0d56, B:461:0x0d6b, B:463:0x0d74, B:465:0x0d82, B:466:0x0d88, B:467:0x0d8e, B:470:0x0d97, B:472:0x0da2, B:474:0x0db6, B:476:0x0dbf, B:478:0x0dc8, B:479:0x0dce, B:480:0x0dd4, B:483:0x0ddd, B:485:0x0de8, B:487:0x0dfc, B:489:0x0e05, B:491:0x0e0e, B:492:0x0e14, B:493:0x0e1a, B:494:0x0e20, B:495:0x0e26, B:498:0x0e2f, B:500:0x0e3a, B:502:0x0e4e, B:504:0x0e56, B:506:0x0e66, B:507:0x0e7a, B:509:0x0e9c, B:510:0x0ea2, B:511:0x0ea8, B:513:0x0eae, B:515:0x0eb5, B:517:0x0ebc, B:518:0x0ec6, B:520:0x0ecf, B:521:0x0ed4, B:523:0x0ee4, B:526:0x0ef2, B:530:0x0f03, B:531:0x0f12, B:533:0x0f19, B:534:0x0f28, B:536:0x0f2f, B:539:0x0f5b, B:540:0x0f6a, B:541:0x0f79, B:543:0x0f80, B:545:0x0f8d, B:547:0x0f98, B:548:0x0f9b, B:550:0x0fa2, B:552:0x0fb3, B:554:0x0fbb, B:564:0x100a, B:566:0x101c, B:555:0x0fcf, B:557:0x0fd7, B:558:0x0feb, B:560:0x0ff3, B:563:0x1004, B:562:0x0ffb, B:567:0x1021, B:569:0x1029, B:571:0x1031, B:573:0x103a, B:575:0x1045, B:576:0x1057, B:578:0x105d, B:579:0x1061, B:581:0x1067, B:583:0x106f, B:585:0x1077, B:587:0x1082, B:589:0x108f, B:591:0x10b5, B:592:0x10c4, B:594:0x10ca, B:596:0x10d4, B:599:0x10f3, B:601:0x10fd, B:604:0x111c, B:603:0x1107, B:598:0x10de, B:605:0x1120, B:607:0x1128, B:609:0x114a, B:611:0x1169, B:613:0x117a, B:615:0x1190, B:617:0x11a6, B:618:0x11a9, B:620:0x11da, B:625:0x121a, B:627:0x1222, B:629:0x122f, B:631:0x123c, B:622:0x11e2, B:624:0x11e9, B:612:0x1173, B:632:0x1268, B:634:0x1277, B:635:0x127e, B:637:0x12a0, B:639:0x12af, B:659:0x14a0, B:640:0x12d9, B:642:0x12e0, B:643:0x1317, B:644:0x134b, B:646:0x1352, B:648:0x1362, B:649:0x1397, B:651:0x139e, B:652:0x13df, B:653:0x141f, B:655:0x1434, B:656:0x1462, B:658:0x1469, B:660:0x14c1, B:665:0x14d0, B:667:0x14e2, B:669:0x14ed, B:671:0x1501, B:673:0x1509, B:675:0x1511, B:677:0x1519, B:679:0x1536, B:688:0x155d, B:708:0x171e, B:689:0x1590, B:691:0x1597, B:692:0x15d6, B:693:0x15fa, B:697:0x1605, B:698:0x1643, B:700:0x164a, B:701:0x1693, B:704:0x16c7, B:705:0x16eb, B:707:0x16f2, B:683:0x154e, B:709:0x1725, B:710:0x172b, B:712:0x1732, B:717:0x1747, B:721:0x1759, B:725:0x1780, B:745:0x18ab, B:726:0x179f, B:728:0x17a6, B:729:0x17d0, B:730:0x17e4, B:734:0x17ef, B:735:0x1819, B:737:0x1820, B:738:0x1855, B:741:0x1876, B:742:0x188a, B:744:0x1891, B:746:0x18b2, B:718:0x174f, B:747:0x18b8, B:749:0x18bf, B:750:0x18c3, B:752:0x18ce, B:753:0x18d2, B:755:0x18dd, B:757:0x193d, B:759:0x194e, B:761:0x196c, B:763:0x1995, B:765:0x19b3, B:766:0x19cd, B:767:0x19d3, B:768:0x19d9, B:770:0x19e0, B:771:0x19e8, B:773:0x19ef, B:775:0x19f8, B:780:0x1a1a, B:776:0x1a04, B:778:0x1a0d, B:781:0x1a33, B:783:0x1a3a, B:787:0x1a57, B:789:0x1a88, B:790:0x1a9e, B:796:0x1acb, B:798:0x1ad2, B:807:0x1b06, B:811:0x1b29, B:812:0x1b2c, B:814:0x1b32, B:816:0x1b39, B:818:0x1b57, B:819:0x1b66, B:821:0x1b84, B:823:0x1b8c, B:799:0x1ae0, B:801:0x1ae7, B:802:0x1af4, B:824:0x1b96, B:826:0x1b9c, B:828:0x1ba3, B:829:0x1ba8, B:831:0x1bae, B:834:0x1bba, B:836:0x1bc5, B:837:0x1be2, B:838:0x1c21, B:840:0x1c2e, B:844:0x1c39, B:845:0x1c52, B:847:0x1c58, B:849:0x1c60, B:851:0x1c6a, B:853:0x1c7d, B:857:0x1c91, B:859:0x1c97, B:861:0x1c9e, B:863:0x1cb2, B:865:0x1cb8, B:872:0x1cf4, B:867:0x1cc0, B:869:0x1cc7, B:871:0x1cd3, B:862:0x1ca8, B:873:0x1cfa, B:875:0x1d01, B:877:0x1d08, B:881:0x1d1a, B:885:0x1d63, B:886:0x1d9a, B:888:0x1da0, B:890:0x1da7, B:894:0x1e3a, B:896:0x1e42, B:899:0x1e71, B:901:0x1e98, B:903:0x1ef0, B:905:0x1ef6, B:893:0x1e1a, B:906:0x1f38, B:908:0x1f3f, B:910:0x1f47, B:911:0x1fd5, B:913:0x1fdd, B:915:0x205e, B:917:0x206f, B:916:0x2068, B:918:0x208b, B:920:0x2093, B:922:0x209c, B:923:0x20d9, B:924:0x2184, B:926:0x218b, B:928:0x2192, B:929:0x219d, B:931:0x21a3, B:933:0x21ac, B:935:0x21ba, B:937:0x21c7, B:939:0x21d8, B:941:0x21e1, B:945:0x220c, B:948:0x2229, B:950:0x2242, B:960:0x2270, B:961:0x229e, B:944:0x21f1), top: B:966:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:591:0x10b5 A[Catch: Exception -> 0x22a5, TryCatch #0 {Exception -> 0x22a5, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x000b, B:8:0x0012, B:10:0x0019, B:13:0x0025, B:14:0x0029, B:16:0x0034, B:17:0x0038, B:19:0x0043, B:21:0x0053, B:22:0x007b, B:24:0x008b, B:25:0x00b3, B:26:0x00b9, B:27:0x00bf, B:29:0x00c7, B:31:0x00e9, B:33:0x00fc, B:35:0x0112, B:36:0x0115, B:37:0x0142, B:40:0x014b, B:42:0x0156, B:44:0x017e, B:45:0x0184, B:46:0x018a, B:49:0x0193, B:51:0x019e, B:53:0x01b2, B:55:0x01ba, B:74:0x024c, B:57:0x01c2, B:59:0x01ca, B:61:0x01da, B:63:0x01e2, B:65:0x01eb, B:69:0x01fd, B:71:0x0206, B:73:0x0216, B:72:0x0211, B:67:0x01f5, B:75:0x0252, B:77:0x0259, B:80:0x0262, B:82:0x026d, B:84:0x0282, B:122:0x047b, B:86:0x028b, B:88:0x0291, B:90:0x02b9, B:92:0x02c2, B:93:0x0309, B:94:0x034d, B:96:0x0353, B:98:0x037b, B:100:0x0384, B:102:0x038a, B:104:0x03c7, B:108:0x03ea, B:110:0x03f7, B:107:0x03e5, B:109:0x03f0, B:111:0x0401, B:113:0x0407, B:115:0x0444, B:119:0x0467, B:121:0x0474, B:118:0x0462, B:120:0x046d, B:123:0x0481, B:124:0x048a, B:126:0x0495, B:127:0x0499, B:129:0x04a4, B:132:0x04b4, B:134:0x04c4, B:136:0x04d4, B:138:0x04e7, B:139:0x0502, B:140:0x0508, B:141:0x050e, B:142:0x0514, B:143:0x0518, B:145:0x0523, B:146:0x0527, B:148:0x0532, B:151:0x053b, B:153:0x0546, B:155:0x055b, B:157:0x0564, B:158:0x056a, B:159:0x0570, B:160:0x0576, B:161:0x057c, B:163:0x0583, B:165:0x0589, B:167:0x058f, B:169:0x0595, B:171:0x059e, B:172:0x05db, B:174:0x05e4, B:175:0x0621, B:176:0x0625, B:178:0x0630, B:179:0x0634, B:183:0x0644, B:187:0x0652, B:223:0x070e, B:201:0x068f, B:203:0x0699, B:207:0x06af, B:210:0x06c1, B:212:0x06ca, B:213:0x06d7, B:217:0x06e5, B:218:0x06f2, B:220:0x06fb, B:222:0x0704, B:192:0x0669, B:195:0x0678, B:224:0x0714, B:225:0x0718, B:227:0x0723, B:229:0x0730, B:231:0x0740, B:233:0x0750, B:234:0x075e, B:235:0x0764, B:236:0x0768, B:238:0x0773, B:241:0x077c, B:243:0x0787, B:245:0x079b, B:247:0x07a4, B:249:0x07ad, B:250:0x07b3, B:251:0x07b9, B:252:0x07bf, B:253:0x07c3, B:255:0x07ce, B:258:0x07de, B:260:0x07ee, B:262:0x07ff, B:264:0x0815, B:266:0x0831, B:268:0x0839, B:269:0x083f, B:270:0x0845, B:272:0x084f, B:275:0x0858, B:277:0x0863, B:279:0x0877, B:281:0x0880, B:283:0x0889, B:284:0x088f, B:285:0x0895, B:288:0x089e, B:290:0x08a9, B:292:0x08be, B:294:0x08c7, B:296:0x08cf, B:298:0x08da, B:299:0x08e3, B:300:0x08e9, B:303:0x08f2, B:305:0x08fd, B:307:0x0911, B:309:0x091a, B:311:0x0923, B:312:0x0960, B:313:0x0966, B:316:0x096f, B:318:0x097a, B:320:0x098e, B:322:0x0997, B:324:0x09a0, B:325:0x09a6, B:326:0x09ac, B:329:0x09bc, B:331:0x09cc, B:333:0x09dc, B:335:0x09ef, B:336:0x0a0a, B:337:0x0a10, B:340:0x0a19, B:342:0x0a24, B:344:0x0a35, B:346:0x0a3e, B:348:0x0a47, B:349:0x0a4d, B:350:0x0a53, B:352:0x0a5a, B:354:0x0a60, B:356:0x0a66, B:358:0x0a70, B:360:0x0a7a, B:362:0x0a83, B:363:0x0a8a, B:365:0x0a94, B:367:0x0a9e, B:369:0x0aa7, B:370:0x0aae, B:373:0x0ab7, B:375:0x0ac2, B:377:0x0ad6, B:379:0x0adf, B:381:0x0ae8, B:382:0x0aee, B:383:0x0af4, B:385:0x0b01, B:387:0x0b11, B:389:0x0b21, B:391:0x0b31, B:392:0x0b3f, B:395:0x0b4f, B:397:0x0b5f, B:399:0x0b70, B:401:0x0b86, B:403:0x0ba2, B:405:0x0baa, B:406:0x0bb0, B:407:0x0bb6, B:408:0x0bbc, B:409:0x0bc0, B:411:0x0bcb, B:413:0x0bd8, B:415:0x0be8, B:417:0x0bf8, B:418:0x0c06, B:419:0x0c0c, B:420:0x0c12, B:423:0x0c1b, B:425:0x0c26, B:427:0x0c3a, B:429:0x0c42, B:431:0x0c52, B:432:0x0c66, B:434:0x0c88, B:435:0x0c8e, B:436:0x0c94, B:437:0x0c98, B:439:0x0ca3, B:440:0x0ca7, B:442:0x0cb2, B:444:0x0cbf, B:446:0x0ccf, B:448:0x0d09, B:449:0x0d17, B:451:0x0d24, B:453:0x0d34, B:454:0x0d42, B:457:0x0d4b, B:459:0x0d56, B:461:0x0d6b, B:463:0x0d74, B:465:0x0d82, B:466:0x0d88, B:467:0x0d8e, B:470:0x0d97, B:472:0x0da2, B:474:0x0db6, B:476:0x0dbf, B:478:0x0dc8, B:479:0x0dce, B:480:0x0dd4, B:483:0x0ddd, B:485:0x0de8, B:487:0x0dfc, B:489:0x0e05, B:491:0x0e0e, B:492:0x0e14, B:493:0x0e1a, B:494:0x0e20, B:495:0x0e26, B:498:0x0e2f, B:500:0x0e3a, B:502:0x0e4e, B:504:0x0e56, B:506:0x0e66, B:507:0x0e7a, B:509:0x0e9c, B:510:0x0ea2, B:511:0x0ea8, B:513:0x0eae, B:515:0x0eb5, B:517:0x0ebc, B:518:0x0ec6, B:520:0x0ecf, B:521:0x0ed4, B:523:0x0ee4, B:526:0x0ef2, B:530:0x0f03, B:531:0x0f12, B:533:0x0f19, B:534:0x0f28, B:536:0x0f2f, B:539:0x0f5b, B:540:0x0f6a, B:541:0x0f79, B:543:0x0f80, B:545:0x0f8d, B:547:0x0f98, B:548:0x0f9b, B:550:0x0fa2, B:552:0x0fb3, B:554:0x0fbb, B:564:0x100a, B:566:0x101c, B:555:0x0fcf, B:557:0x0fd7, B:558:0x0feb, B:560:0x0ff3, B:563:0x1004, B:562:0x0ffb, B:567:0x1021, B:569:0x1029, B:571:0x1031, B:573:0x103a, B:575:0x1045, B:576:0x1057, B:578:0x105d, B:579:0x1061, B:581:0x1067, B:583:0x106f, B:585:0x1077, B:587:0x1082, B:589:0x108f, B:591:0x10b5, B:592:0x10c4, B:594:0x10ca, B:596:0x10d4, B:599:0x10f3, B:601:0x10fd, B:604:0x111c, B:603:0x1107, B:598:0x10de, B:605:0x1120, B:607:0x1128, B:609:0x114a, B:611:0x1169, B:613:0x117a, B:615:0x1190, B:617:0x11a6, B:618:0x11a9, B:620:0x11da, B:625:0x121a, B:627:0x1222, B:629:0x122f, B:631:0x123c, B:622:0x11e2, B:624:0x11e9, B:612:0x1173, B:632:0x1268, B:634:0x1277, B:635:0x127e, B:637:0x12a0, B:639:0x12af, B:659:0x14a0, B:640:0x12d9, B:642:0x12e0, B:643:0x1317, B:644:0x134b, B:646:0x1352, B:648:0x1362, B:649:0x1397, B:651:0x139e, B:652:0x13df, B:653:0x141f, B:655:0x1434, B:656:0x1462, B:658:0x1469, B:660:0x14c1, B:665:0x14d0, B:667:0x14e2, B:669:0x14ed, B:671:0x1501, B:673:0x1509, B:675:0x1511, B:677:0x1519, B:679:0x1536, B:688:0x155d, B:708:0x171e, B:689:0x1590, B:691:0x1597, B:692:0x15d6, B:693:0x15fa, B:697:0x1605, B:698:0x1643, B:700:0x164a, B:701:0x1693, B:704:0x16c7, B:705:0x16eb, B:707:0x16f2, B:683:0x154e, B:709:0x1725, B:710:0x172b, B:712:0x1732, B:717:0x1747, B:721:0x1759, B:725:0x1780, B:745:0x18ab, B:726:0x179f, B:728:0x17a6, B:729:0x17d0, B:730:0x17e4, B:734:0x17ef, B:735:0x1819, B:737:0x1820, B:738:0x1855, B:741:0x1876, B:742:0x188a, B:744:0x1891, B:746:0x18b2, B:718:0x174f, B:747:0x18b8, B:749:0x18bf, B:750:0x18c3, B:752:0x18ce, B:753:0x18d2, B:755:0x18dd, B:757:0x193d, B:759:0x194e, B:761:0x196c, B:763:0x1995, B:765:0x19b3, B:766:0x19cd, B:767:0x19d3, B:768:0x19d9, B:770:0x19e0, B:771:0x19e8, B:773:0x19ef, B:775:0x19f8, B:780:0x1a1a, B:776:0x1a04, B:778:0x1a0d, B:781:0x1a33, B:783:0x1a3a, B:787:0x1a57, B:789:0x1a88, B:790:0x1a9e, B:796:0x1acb, B:798:0x1ad2, B:807:0x1b06, B:811:0x1b29, B:812:0x1b2c, B:814:0x1b32, B:816:0x1b39, B:818:0x1b57, B:819:0x1b66, B:821:0x1b84, B:823:0x1b8c, B:799:0x1ae0, B:801:0x1ae7, B:802:0x1af4, B:824:0x1b96, B:826:0x1b9c, B:828:0x1ba3, B:829:0x1ba8, B:831:0x1bae, B:834:0x1bba, B:836:0x1bc5, B:837:0x1be2, B:838:0x1c21, B:840:0x1c2e, B:844:0x1c39, B:845:0x1c52, B:847:0x1c58, B:849:0x1c60, B:851:0x1c6a, B:853:0x1c7d, B:857:0x1c91, B:859:0x1c97, B:861:0x1c9e, B:863:0x1cb2, B:865:0x1cb8, B:872:0x1cf4, B:867:0x1cc0, B:869:0x1cc7, B:871:0x1cd3, B:862:0x1ca8, B:873:0x1cfa, B:875:0x1d01, B:877:0x1d08, B:881:0x1d1a, B:885:0x1d63, B:886:0x1d9a, B:888:0x1da0, B:890:0x1da7, B:894:0x1e3a, B:896:0x1e42, B:899:0x1e71, B:901:0x1e98, B:903:0x1ef0, B:905:0x1ef6, B:893:0x1e1a, B:906:0x1f38, B:908:0x1f3f, B:910:0x1f47, B:911:0x1fd5, B:913:0x1fdd, B:915:0x205e, B:917:0x206f, B:916:0x2068, B:918:0x208b, B:920:0x2093, B:922:0x209c, B:923:0x20d9, B:924:0x2184, B:926:0x218b, B:928:0x2192, B:929:0x219d, B:931:0x21a3, B:933:0x21ac, B:935:0x21ba, B:937:0x21c7, B:939:0x21d8, B:941:0x21e1, B:945:0x220c, B:948:0x2229, B:950:0x2242, B:960:0x2270, B:961:0x229e, B:944:0x21f1), top: B:966:0x0000 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v243, types: [java.lang.StringBuffer] */
    /* JADX WARN: Type inference failed for: r0v253, types: [java.lang.StringBuffer] */
    /* JADX WARN: Type inference failed for: r0v957, types: [i] */
    /* JADX WARN: Type inference failed for: r11v0, types: [bi] */
    /* JADX WARN: Type inference failed for: r1v208, types: [long] */
    /* JADX WARN: Type inference failed for: r1v217, types: [long] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v119 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v120 */
    /* JADX WARN: Type inference failed for: r3v124 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v135 */
    /* JADX WARN: Type inference failed for: r3v139 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v140 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v150 */
    /* JADX WARN: Type inference failed for: r3v153 */
    /* JADX WARN: Type inference failed for: r3v154 */
    /* JADX WARN: Type inference failed for: r3v155 */
    /* JADX WARN: Type inference failed for: r3v159 */
    /* JADX WARN: Type inference failed for: r3v160 */
    /* JADX WARN: Type inference failed for: r3v171 */
    /* JADX WARN: Type inference failed for: r3v175 */
    /* JADX WARN: Type inference failed for: r3v176 */
    /* JADX WARN: Type inference failed for: r3v186 */
    /* JADX WARN: Type inference failed for: r3v189 */
    /* JADX WARN: Type inference failed for: r3v219 */
    /* JADX WARN: Type inference failed for: r3v233 */
    /* JADX WARN: Type inference failed for: r3v234 */
    /* JADX WARN: Type inference failed for: r3v235 */
    /* JADX WARN: Type inference failed for: r3v237, types: [int] */
    /* JADX WARN: Type inference failed for: r3v238 */
    /* JADX WARN: Type inference failed for: r3v239 */
    /* JADX WARN: Type inference failed for: r3v242 */
    /* JADX WARN: Type inference failed for: r3v243 */
    /* JADX WARN: Type inference failed for: r3v245 */
    /* JADX WARN: Type inference failed for: r3v246 */
    /* JADX WARN: Type inference failed for: r3v247 */
    /* JADX WARN: Type inference failed for: r3v248 */
    /* JADX WARN: Type inference failed for: r3v249 */
    /* JADX WARN: Type inference failed for: r3v250 */
    /* JADX WARN: Type inference failed for: r3v251 */
    /* JADX WARN: Type inference failed for: r3v263, types: [int] */
    /* JADX WARN: Type inference failed for: r3v265, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v267, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v269, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v271, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v273, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v274 */
    /* JADX WARN: Type inference failed for: r3v347 */
    /* JADX WARN: Type inference failed for: r3v348 */
    /* JADX WARN: Type inference failed for: r3v349 */
    /* JADX WARN: Type inference failed for: r3v373 */
    /* JADX WARN: Type inference failed for: r3v374 */
    /* JADX WARN: Type inference failed for: r3v375 */
    /* JADX WARN: Type inference failed for: r3v376 */
    /* JADX WARN: Type inference failed for: r3v377 */
    /* JADX WARN: Type inference failed for: r3v378 */
    /* JADX WARN: Type inference failed for: r3v379 */
    /* JADX WARN: Type inference failed for: r3v380 */
    /* JADX WARN: Type inference failed for: r3v381 */
    /* JADX WARN: Type inference failed for: r3v382 */
    /* JADX WARN: Type inference failed for: r3v383 */
    /* JADX WARN: Type inference failed for: r3v384 */
    /* JADX WARN: Type inference failed for: r3v385 */
    /* JADX WARN: Type inference failed for: r3v386 */
    /* JADX WARN: Type inference failed for: r3v387 */
    /* JADX WARN: Type inference failed for: r3v388 */
    /* JADX WARN: Type inference failed for: r3v389 */
    /* JADX WARN: Type inference failed for: r3v390 */
    /* JADX WARN: Type inference failed for: r3v391 */
    /* JADX WARN: Type inference failed for: r3v392 */
    /* JADX WARN: Type inference failed for: r3v393 */
    /* JADX WARN: Type inference failed for: r3v394 */
    /* JADX WARN: Type inference failed for: r3v395 */
    /* JADX WARN: Type inference failed for: r3v396 */
    /* JADX WARN: Type inference failed for: r3v397 */
    /* JADX WARN: Type inference failed for: r3v398 */
    /* JADX WARN: Type inference failed for: r3v399 */
    /* JADX WARN: Type inference failed for: r3v400 */
    /* JADX WARN: Type inference failed for: r3v401 */
    /* JADX WARN: Type inference failed for: r3v402 */
    /* JADX WARN: Type inference failed for: r3v403 */
    /* JADX WARN: Type inference failed for: r3v404 */
    /* JADX WARN: Type inference failed for: r3v405 */
    /* JADX WARN: Type inference failed for: r3v406 */
    /* JADX WARN: Type inference failed for: r3v407 */
    /* JADX WARN: Type inference failed for: r3v408 */
    /* JADX WARN: Type inference failed for: r3v409 */
    /* JADX WARN: Type inference failed for: r3v410 */
    /* JADX WARN: Type inference failed for: r3v411 */
    /* JADX WARN: Type inference failed for: r3v412 */
    /* JADX WARN: Type inference failed for: r3v413 */
    /* JADX WARN: Type inference failed for: r3v414 */
    /* JADX WARN: Type inference failed for: r3v415 */
    /* JADX WARN: Type inference failed for: r3v416 */
    /* JADX WARN: Type inference failed for: r3v417 */
    /* JADX WARN: Type inference failed for: r3v418 */
    /* JADX WARN: Type inference failed for: r3v419 */
    /* JADX WARN: Type inference failed for: r3v420 */
    /* JADX WARN: Type inference failed for: r3v421 */
    /* JADX WARN: Type inference failed for: r3v422 */
    /* JADX WARN: Type inference failed for: r3v423 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(Graphics graphics) {
        int width;
        int i2;
        ax axVar;
        ax axVar2;
        int i3;
        try {
            if (be.f265d) {
                w.a(graphics);
                return;
            }
            if (this.f337e && be.f262a == 1 && be.f270a.f665r != 34) {
                return;
            }
            for (int i4 = f464f; i4 < f464f + f466h; i4++) {
                int i5 = f463e;
                i3 = i3;
                while (i5 < f463e + f465g) {
                    int i6 = f462a[i5][i4].a;
                    int i7 = i3;
                    if (i6 > 0) {
                        bl.a = i6 - 1;
                        k kVar = bl;
                        int i8 = (i5 * 30) - f449j;
                        int i9 = f450k;
                        kVar.a(i8, (i4 * 30) - i9);
                        bl.a(graphics);
                        i7 = i9;
                    }
                    int i10 = f462a[i5][i4].b;
                    if (i10 > 0) {
                        bm.a = i10 - 1;
                        k kVar2 = bm;
                        int i11 = (i5 * 30) - f449j;
                        i7 = f450k;
                        kVar2.a(i11, (i4 * 30) - i7);
                        bm.a(graphics);
                    }
                    i5++;
                    i3 = i7;
                }
            }
            int i12 = i3;
            if (this.f330c != -1) {
                int i13 = this.f331a * 30;
                int i14 = this.f332b * 30;
                i12 = 30;
                if (ax.m26a(i13 + 15, i14 + 15, 30, 30)) {
                    if (f462a[this.f331a][this.f332b].f606a != null && f462a[this.f331a][this.f332b].f606a.f65d) {
                        i13 -= 10;
                    }
                    Image image = f404b;
                    int width2 = (i13 - f449j) + ((30 - f404b.getWidth()) / 2);
                    int height = (i14 - f450k) + ((30 - f404b.getHeight()) / 2) + 6;
                    graphics.drawImage(image, width2, height, 0);
                    i12 = height;
                }
            }
            if (f413g != null) {
                for (int i15 = 0; i15 < f413g.size(); i15++) {
                    ae aeVar = (ae) f413g.elementAt(i15);
                    if (ax.b((byte) (aeVar.a / 30), (byte) (aeVar.b / 30))) {
                        aeVar.a(graphics);
                    }
                }
            }
            if (f407a != null) {
                int i16 = 0;
                i12 = i12;
                while (i16 < f407a.size()) {
                    az azVar = (az) f407a.elementAt(i16);
                    if ((!azVar.f130e || (azVar.f130e && f406a == azVar)) && azVar.f131e == 0 && ax.b(azVar.j, azVar.k) && azVar.c >= 0 && ((azVar.f135f != 3 && azVar.l < 20) || !azVar.f148g)) {
                        bt.a = m91c() ? 9 + azVar.c : azVar.m41c();
                        k kVar3 = bt;
                        int iA = (azVar.a() - (bt.c / 2)) - f449j;
                        int iB = (azVar.b() - (bt.d / 3)) + 2;
                        i12 = f450k;
                        kVar3.a(iA, iB - i12);
                        bt.a(graphics);
                    }
                    i16++;
                    i12 = i12;
                }
            }
            if (m92a() == 2 && f409c != null) {
                int i17 = 0;
                i12 = i12;
                while (i17 < f409c.size()) {
                    ag agVar = (ag) f409c.elementAt(i17);
                    if (agVar.c == 4 || agVar.c == 5) {
                        i12 = i12;
                        if (bx != null) {
                            int i18 = (agVar.a * 30) + 15;
                            int i19 = (agVar.b * 30) + 15;
                            int i20 = bx.c;
                            int i21 = bx.d;
                            boolean zM26a = ax.m26a(i18, i19, i20, i21);
                            i12 = i21;
                            if (zM26a) {
                                if (agVar.c == 4) {
                                    bx.a = 0;
                                    k kVar4 = bx;
                                    int i22 = (((agVar.a * 30) + 15) - (bx.c / 2)) - f449j;
                                    int i23 = ((agVar.b * 30) + 15) - (bx.d / 2);
                                    int i24 = f450k;
                                    kVar4.a(i22, i23 - i24);
                                    bx.a(graphics);
                                    i12 = i24;
                                } else {
                                    bx.a = 1;
                                    k kVar5 = bx;
                                    int i25 = (((agVar.a * 30) + 15) - (bx.c / 2)) - f449j;
                                    int i26 = ((agVar.b * 30) + 15) - (bx.d / 2);
                                    int i27 = f450k;
                                    kVar5.a(i25, i26 - i27);
                                    bx.a(graphics);
                                    i12 = i27;
                                }
                            }
                        }
                        if (f389E != null) {
                            int i28 = (agVar.a * 30) + 15;
                            int i29 = (agVar.b * 30) + 15;
                            int i30 = f389E.c;
                            i12 = f389E.d;
                            if (ax.m26a(i28, i29, i30, i12)) {
                                if (agVar.c == 4) {
                                    if (f390F != null) {
                                        k kVar6 = f390F;
                                        int i31 = (((agVar.a * 30) + 15) - (f390F.c / 2)) - f449j;
                                        int i32 = ((agVar.b * 30) + 15) - (f390F.d / 2);
                                        i12 = f450k;
                                        kVar6.a(i31, i32 - i12);
                                        if (m93a((byte) 0)) {
                                            f390F.a = 0;
                                            f390F.a(graphics);
                                            f390F.a = f473S / 5 == 3 ? 1 : f473S / 5;
                                        } else {
                                            f390F.a = 1;
                                        }
                                        f390F.a(graphics);
                                    }
                                } else if (f389E != null) {
                                    k kVar7 = f389E;
                                    int i33 = (((agVar.a * 30) + 15) - (f389E.c / 2)) - f449j;
                                    int i34 = ((agVar.b * 30) + 15) - (f389E.d / 2);
                                    i12 = f450k;
                                    kVar7.a(i33, i34 - i12);
                                    if (m93a((byte) 1)) {
                                        f389E.a = 0;
                                        f389E.a(graphics);
                                        f389E.a = f473S / 5 == 3 ? 1 : f473S / 5;
                                    } else {
                                        f389E.a = 1;
                                    }
                                    f389E.a(graphics);
                                }
                            }
                        }
                    }
                    i17++;
                    i12 = i12;
                }
            }
            this.f481W = 0;
            for (int i35 = f464f; i35 < f464f + f466h; i35++) {
                for (int i36 = f463e; i36 < f463e + f465g; i36++) {
                    if (f462a[i36][i35].f607a != null) {
                        for (int i37 = 0; i37 < f462a[i36][i35].f607a.length; i37++) {
                            if (f462a[i36][i35].f607a[i37] != null && !f462a[i36][i35].f607a[i37].f591b) {
                                f462a[i36][i35].f607a[i37].a(graphics);
                                this.f481W++;
                            }
                        }
                    }
                }
            }
            for (int i38 = f464f; i38 < f464f + f466h; i38++) {
                for (int i39 = f463e; i39 < f463e + f465g; i39++) {
                    if (f415i != null) {
                        for (int i40 = 0; i40 < f415i.size(); i40++) {
                            br brVar = (br) f415i.elementAt(i40);
                            if (brVar.j == i39 && brVar.k == i38) {
                                brVar.b(graphics);
                            }
                        }
                    }
                }
            }
            int i41 = i12;
            if (m92a() == 2) {
                i41 = i12;
                if (f386B != null) {
                    i41 = i12;
                    if (f353a != null) {
                        i41 = i12;
                        if (f354b != null) {
                            int i42 = i12;
                            if (f353a.e()) {
                                f386B.a = 2;
                                k kVar8 = f386B;
                                int i43 = (f353a.f559a - (f386B.c / 2)) - f449j;
                                int i44 = (f353a.f560b - (f386B.d / 2)) + 8;
                                int i45 = f450k;
                                kVar8.a(i43, i44 - i45);
                                f386B.a(graphics);
                                i42 = i45;
                            }
                            i41 = i42;
                            if (f354b.e()) {
                                f386B.a = 2;
                                k kVar9 = f386B;
                                int i46 = (f354b.f559a - (f386B.c / 2)) - f449j;
                                int i47 = (f354b.f560b - (f386B.d / 2)) + 8;
                                int i48 = f450k;
                                kVar9.a(i46, i47 - i48);
                                f386B.a(graphics);
                                i41 = i48;
                            }
                        }
                    }
                }
            }
            int i49 = f468j;
            ?? r3 = i41;
            while (i49 < f468j + f470l) {
                int i50 = f467i;
                ?? r4 = r3;
                while (i50 < f467i + f469k) {
                    if (i50 == 1 || i50 == f460c - 2 || i49 == 1 || i49 == f461d - 2) {
                        int i51 = 0;
                        if (i49 == 1) {
                            i51 = 0;
                        } else if (i50 == f460c - 2) {
                            i51 = 1;
                        } else if (i49 == f461d - 2) {
                            i51 = 2;
                        } else if (i50 == 1) {
                            i51 = 3;
                        }
                        if (ax.b((byte) i50, (byte) i49)) {
                            r4 = (byte) i49;
                            a(graphics, (byte) i50, r4, (byte) i51);
                            if (i50 == 1 && i49 == 1) {
                                r4 = (byte) i49;
                                a(graphics, (byte) i50, r4, (byte) 3);
                            } else if (i50 == 1 && i49 == f461d - 2) {
                                r4 = (byte) i49;
                                a(graphics, (byte) i50, r4, (byte) 3);
                            } else if (i50 == f460c - 2 && i49 == 1) {
                                r4 = (byte) i49;
                                a(graphics, (byte) i50, r4, (byte) 1);
                            } else if (i50 == f460c - 2 && i49 == f461d - 2) {
                                r4 = (byte) i49;
                                a(graphics, (byte) i50, r4, (byte) 2);
                            }
                        }
                    }
                    i50++;
                    r4 = r4;
                }
                for (int i52 = f467i; i52 < f467i + f469k; i52++) {
                    if (f462a[i52][i49].f606a != null && f462a[i52][i49].f606a.f68g && f462a[i52][i49].f606a.m14a()) {
                        f462a[i52][i49].f606a.a(graphics);
                    }
                }
                for (int i53 = f467i; i53 < f467i + f469k; i53++) {
                    if (f415i != null) {
                        for (int i54 = 0; i54 < f415i.size(); i54++) {
                            br brVar2 = (br) f415i.elementAt(i54);
                            if (!brVar2.b && brVar2.j == i53 && brVar2.k == i49) {
                                brVar2.a(graphics);
                            }
                        }
                    }
                }
                int i55 = f467i;
                ?? r5 = r4;
                while (i55 < f467i + f469k) {
                    if (f462a[i55][i49].f608a != null) {
                        for (int i56 = 0; i56 < f462a[i55][i49].f608a.length; i56++) {
                            if (f462a[i55][i49].f608a[i56] != -1 && f462a[i55][i49].f608a[i56] < f408b.size() && (axVar2 = (ax) f408b.elementAt(f462a[i55][i49].f608a[i56])) != null && axVar2.mo27b()) {
                                axVar2.a(graphics);
                            }
                        }
                    }
                    if (ax.b((byte) i55, (byte) i49)) {
                        if (f411e != null) {
                            for (int i57 = 0; i57 < f411e.size(); i57++) {
                                bq bqVar = (bq) f411e.elementAt(i57);
                                if (!bqVar.a() && bqVar.f524b == i55 && bqVar.f525c == i49) {
                                    bqVar.a(graphics);
                                }
                            }
                        }
                        if (f407a != null) {
                            for (int i58 = 0; i58 < f407a.size(); i58++) {
                                ax axVar3 = (ax) f407a.elementAt(i58);
                                if (axVar3.j == i55 && axVar3.k == i49 && (axVar3 instanceof az) && !((az) axVar3).i()) {
                                    ((az) axVar3).a(graphics);
                                }
                            }
                        }
                        if (f417k != null) {
                            int i59 = 0;
                            r5 = r5;
                            while (i59 < f417k.size()) {
                                o oVar = (o) f417k.elementAt(i59);
                                if (oVar.f700a != null && oVar.f701a == i55 && oVar.f702b == i49) {
                                    ?? r0 = oVar.f700a;
                                    int i60 = ((oVar.f701a * 30) + (oVar.f700a.a.d / 2)) - f449j;
                                    r5 = ((oVar.f702b * 30) + (oVar.f700a.a.d / 2)) - f450k;
                                    r0.a(graphics, i60, r5);
                                }
                                i59++;
                                r5 = r5;
                            }
                        }
                        if (f415i != null) {
                            for (int i61 = 0; i61 < f415i.size(); i61++) {
                                br brVar3 = (br) f415i.elementAt(i61);
                                if (brVar3.b && brVar3.j == i55 && brVar3.k == i49) {
                                    brVar3.a(graphics);
                                }
                            }
                        }
                        if (f462a[i55][i49].f607a != null) {
                            for (int i62 = 0; i62 < f462a[i55][i49].f607a.length; i62++) {
                                if (f462a[i55][i49].f607a[i62] != null && f462a[i55][i49].f607a[i62].f591b) {
                                    f462a[i55][i49].f607a[i62].a(graphics);
                                    this.f481W++;
                                }
                            }
                        }
                        if (f410d != null) {
                            for (int i63 = 0; i63 < f410d.size(); i63++) {
                                aj ajVar = (aj) f410d.elementAt(i63);
                                if (ajVar != null && ajVar.j == i55 && ajVar.k == i49) {
                                    ajVar.a(graphics);
                                }
                            }
                        }
                        if (m92a() == 2 && f353a != null && f354b != null) {
                            if (f353a.j == i55 && f353a.k == i49 && f353a.e()) {
                                f353a.a(graphics);
                            }
                            if (f354b.j == i55 && f354b.k == i49 && f354b.e()) {
                                f354b.a(graphics);
                            }
                        }
                        if (f412f != null) {
                            for (int i64 = 0; i64 < f412f.size(); i64++) {
                                bs bsVar = (bs) f412f.elementAt(i64);
                                if (!bsVar.f574b && bsVar.j == i55 && bsVar.k == i49) {
                                    bsVar.a(graphics);
                                }
                            }
                        }
                    }
                    if (f462a[i55][i49].f606a != null && !f462a[i55][i49].f606a.f64b && !f462a[i55][i49].f606a.f68g && f462a[i55][i49].f606a.m14a()) {
                        f462a[i55][i49].f606a.a(graphics);
                    }
                    if (f462a[i55][i49].f609b != null) {
                        for (int i65 = 0; i65 < f462a[i55][i49].f609b.length; i65++) {
                            if (f462a[i55][i49].f609b[i65] != -1 && f462a[i55][i49].f609b[i65] < f408b.size() && (axVar = (ax) f408b.elementAt(f462a[i55][i49].f609b[i65])) != null && axVar.mo27b()) {
                                axVar.a(graphics);
                            }
                        }
                    }
                    i55++;
                    r5 = r5;
                }
                for (int i66 = f467i; i66 < f467i + f469k; i66++) {
                    if (f462a[i66][i49].f606a != null && f462a[i66][i49].f606a.f64b && f462a[i66][i49].f606a.m14a()) {
                        f462a[i66][i49].f606a.a(graphics);
                    }
                }
                i49++;
                r3 = r5;
            }
            if (f414h != null) {
                int i67 = 0;
                r3 = r3;
                while (i67 < f414h.size()) {
                    ba baVar = (ba) f414h.elementAt(i67);
                    if (!baVar.b && !baVar.f241c) {
                        int i68 = 20;
                        int i69 = 20;
                        if (baVar.f231a != null) {
                            i68 = baVar.f231a.f610a;
                            i69 = baVar.f231a.b;
                        }
                        r3 = i69;
                        if (ax.m26a(baVar.f233a / 10, (baVar.f234b / 10) - (baVar.c / 5), i68, r3 == true ? 1 : 0)) {
                            baVar.a(graphics);
                        }
                    }
                    i67++;
                    r3 = r3;
                }
            }
            int i70 = f468j;
            ?? r6 = r3;
            while (i70 < f468j + f470l) {
                int i71 = f467i;
                ?? r7 = r6;
                while (i71 < f467i + f469k) {
                    ?? r8 = r7;
                    if (f462a[i71][i70].f606a != null) {
                        r8 = r7;
                        if (f462a[i71][i70].f606a.c) {
                            int i72 = f462a[i71][i70].f606a.f54a + 45;
                            int i73 = f462a[i71][i70].f606a.b + 45;
                            int i74 = aF.c;
                            int i75 = aF.d;
                            boolean zM26a2 = ax.m26a(i72, i73, i74, i75);
                            r8 = i75;
                            if (zM26a2) {
                                aq.a(graphics, f462a[i71][i70].f606a);
                                r8 = i75;
                            }
                        }
                    }
                    if (f462a[i71][i70].f606a != null && f462a[i71][i70].f606a.f66e) {
                        a(graphics, f462a[i71][i70].f606a);
                    }
                    if (f407a != null) {
                        for (int i76 = 0; i76 < f407a.size(); i76++) {
                            az azVar2 = (az) f407a.elementAt(i76);
                            if (azVar2.j == i71 && azVar2.k == i70) {
                                azVar2.b(graphics);
                                if (azVar2.i()) {
                                    azVar2.a(graphics);
                                }
                            }
                        }
                    }
                    if (f411e != null) {
                        for (int i77 = 0; i77 < f411e.size(); i77++) {
                            bq bqVar2 = (bq) f411e.elementAt(i77);
                            if (bqVar2.a() && bqVar2.f524b == i71 && bqVar2.f525c == i70) {
                                bqVar2.a(graphics);
                            }
                        }
                    }
                    if (f412f != null) {
                        for (int i78 = 0; i78 < f412f.size(); i78++) {
                            bs bsVar2 = (bs) f412f.elementAt(i78);
                            if (bsVar2.f574b && bsVar2.j == i71 && bsVar2.k == i70) {
                                bsVar2.a(graphics);
                            }
                        }
                    }
                    i71++;
                    r7 = r8;
                }
                i70++;
                r6 = r7;
            }
            if (f414h != null) {
                int i79 = 0;
                r6 = r6;
                while (i79 < f414h.size()) {
                    ba baVar2 = (ba) f414h.elementAt(i79);
                    if (!baVar2.b && baVar2.f241c) {
                        int i80 = 20;
                        int i81 = 20;
                        if (baVar2.f231a != null) {
                            i80 = baVar2.f231a.f610a;
                            i81 = baVar2.f231a.b;
                        }
                        r6 = i81;
                        if (ax.m26a(baVar2.f233a / 10, (baVar2.f234b / 10) - (baVar2.c / 5), i80, (int) r6)) {
                            baVar2.a(graphics);
                        }
                    }
                    i79++;
                    r6 = r6;
                }
            }
            ?? r9 = r6;
            if (m95d()) {
                if (this.v != 0) {
                    if (!b()) {
                        this.u++;
                    }
                    if (this.u > 7) {
                        this.u = 0;
                    }
                    int i82 = this.u / 2;
                    int i83 = (this.v == 1 || this.v == 5) ? 0 : this.v == 3 ? 2 : 1;
                    for (int i84 = (-f449j) % f394a[i83].c; i84 < be.f272c; i84 += f394a[i83].c) {
                        for (int i85 = (-f450k) % f394a[i83].d; i85 < be.f273d; i85 += f394a[i83].d) {
                            f394a[i83].a = i82;
                            f394a[i83].a(i84, i85);
                            f394a[i83].a(graphics);
                            i82++;
                            if (i82 > 3) {
                                i82 = 0;
                            }
                        }
                    }
                    if (!b() && be.f312a.nextInt(3 - i83) == 0) {
                        l();
                        if (this.v == 3) {
                            l();
                        }
                    }
                }
                r9 = r6;
                if (!b()) {
                    this.t--;
                    if (this.t < 0) {
                        if (this.v == 5) {
                            this.t = be.f312a.nextInt(600) + 300;
                        } else if (this.v == 2) {
                            this.t = be.f312a.nextInt(350) + 150;
                        } else if (this.v == 1 || this.v == 3) {
                            this.t = 30;
                        } else {
                            this.t = 20;
                        }
                        this.v++;
                        if (this.v > 5) {
                            this.v = 0;
                        }
                    }
                    r9 = r6;
                    if (this.v == 3) {
                        r9 = r6;
                        if (this.w == -1) {
                            r9 = r6;
                            if (this.t > 10) {
                                r9 = r6;
                                if (be.f312a.nextInt(50) == 0) {
                                    r9 = 5;
                                    this.w = be.f312a.nextInt(this.t - 5) + 5;
                                }
                            }
                        }
                    }
                }
            }
            if (f419a != null) {
                s.a(graphics);
            }
            ?? r10 = r9;
            if (m95d()) {
                r10 = r9;
                if (this.w != -1) {
                    r10 = r9;
                    if (this.v == 3) {
                        if (this.t != this.w) {
                            r10 = r9;
                            if (this.t == this.w - 2) {
                                graphics.setColor(255, 255, 255);
                                i2 = be.f272c;
                                graphics.fillRect(0, 0, i2, be.f273d);
                                r10 = i2;
                                if (this.t == this.w - 2) {
                                    this.w = -1;
                                    be.f275a.a(be.x, 0);
                                    r10 = i2;
                                }
                            }
                        } else {
                            graphics.setColor(255, 255, 255);
                            i2 = be.f272c;
                            graphics.fillRect(0, 0, i2, be.f273d);
                            r10 = i2;
                            if (this.t == this.w - 2) {
                                this.w = -1;
                                be.f275a.a(be.x, 0);
                                r10 = i2;
                            }
                        }
                    }
                }
            }
            if (f406a != null) {
                if (f406a.a == 1 || f406a.a == 4) {
                    a(graphics, 3);
                    az azVar3 = f406a;
                    azVar3.a = (byte) (azVar3.a - 1);
                } else if (f406a.a == 2 || f406a.a == 3) {
                    a(graphics, 2);
                    az azVar4 = f406a;
                    azVar4.a = (byte) (azVar4.a - 1);
                } else {
                    c(graphics);
                }
            }
            ?? r11 = r10;
            if (this.f330c != -1) {
                int i86 = this.f331a * 30;
                int i87 = this.f332b * 30;
                if (ax.m26a(i86 + 15, i87 + 15, 30, 30)) {
                    int i88 = i86 - f449j;
                    int height2 = i87 + (-f450k) + ((30 - f404b.getHeight()) / 2) + (this.f333d <= 5 ? this.f333d - 10 : (-this.f333d) - 1);
                    if (f462a[this.f331a][this.f332b].f606a != null && f462a[this.f331a][this.f332b].f606a.f65d) {
                        i88 -= 10;
                    }
                    l.f636h.a = 0;
                    l.f636h.b = 0;
                    r11 = 2;
                    r11 = 2;
                    r11 = 2;
                    r11 = 2;
                    l.f636h.a(i88 + ((30 - l.f636h.c) / 2), height2);
                    l.f636h.a(graphics);
                    if (this.f330c == 1 || this.f330c == 2) {
                        if (this.f334a) {
                            bD.a = this.f330c - 1;
                            k kVar10 = bD;
                            int i89 = i88 + ((30 - bD.c) / 2);
                            int i90 = bD.d;
                            kVar10.a(i89, height2 - i90);
                            bD.a(graphics);
                            r11 = i90;
                        }
                    } else if (this.f330c == 3 && this.f331a == f406a.j && this.f332b == f406a.k) {
                        bD.a = 2;
                        k kVar11 = bD;
                        int i91 = i88 + ((30 - bD.c) / 2);
                        int i92 = bD.d;
                        kVar11.a(i91, height2 - i92);
                        bD.a(graphics);
                        r11 = i92;
                    }
                } else {
                    int i93 = (int) (f355a % 8);
                    int i94 = i93;
                    if (i93 > 4) {
                        i94 = 8 - i94;
                    }
                    int i95 = i94 - 3;
                    int i96 = i86 + (-f449j) + 15;
                    int i97 = i87 + (-f450k) + 15;
                    int height3 = 0;
                    if (i96 < 0) {
                        width = l.f636h.c - 7;
                        if (i97 < 0) {
                            l.f636h.a = 10;
                            l.f636h.b = 0;
                            l.f636h.a(i95, i95);
                            height3 = l.f636h.d - 15;
                            width -= 3;
                        } else if (i97 > be.f273d) {
                            l.f636h.a = 10;
                            l.f636h.b = 6;
                            l.f636h.a(i95, (be.f273d - l.f636h.d) - i95);
                            height3 = (-f405c.getHeight()) + 8;
                            width -= 8;
                        } else {
                            l.f636h.a = 0;
                            l.f636h.b = 5;
                            l.f636h.a(i95, i97 - (l.f636h.d / 2));
                            height3 = (l.f636h.d - f405c.getHeight()) / 2;
                        }
                    } else if (i96 > be.f272c) {
                        width = (-f405c.getWidth()) + 7;
                        if (i97 < 0) {
                            l.f636h.a = 10;
                            l.f636h.b = 5;
                            l.f636h.a((be.f272c - l.f636h.c) - i95, i95);
                            height3 = l.f636h.d - 10;
                            width += 8;
                        } else if (i97 > be.f273d) {
                            l.f636h.a = 10;
                            l.f636h.b = 3;
                            l.f636h.a((be.f272c - l.f636h.c) - i95, (be.f273d - l.f636h.d) - i95);
                            height3 = (-f405c.getHeight()) + 11;
                            width += 4;
                        } else {
                            l.f636h.a = 0;
                            l.f636h.b = 6;
                            l.f636h.a((be.f272c - l.f636h.c) - i95, i97 - (l.f636h.d / 2));
                            height3 = (l.f636h.d - f405c.getHeight()) / 2;
                        }
                    } else {
                        width = (l.f636h.c - f405c.getWidth()) / 2;
                        if (i97 < 0) {
                            l.f636h.a = 0;
                            l.f636h.b = 3;
                            l.f636h.a(i96 - (l.f636h.c / 2), i95);
                            height3 = l.f636h.d - 7;
                        } else if (i97 > be.f273d) {
                            l.f636h.a = 0;
                            l.f636h.b = 0;
                            l.f636h.a(i96 - (l.f636h.c / 2), (be.f273d - l.f636h.d) - i95);
                            height3 = (-f405c.getHeight()) + 7;
                        }
                    }
                    l.f636h.a(graphics);
                    Image image2 = f405c;
                    int i98 = width + l.f636h.e;
                    int i99 = height3 + l.f636h.f;
                    graphics.drawImage(image2, i98, i99, 0);
                    r11 = i99;
                }
            }
            if (f407a != null) {
                for (int i100 = 0; i100 < 4; i100++) {
                    this.f335c[i100] = -3;
                }
                int i101 = 0;
                r11 = r11;
                while (i101 < f407a.size()) {
                    az azVar5 = (az) f407a.elementAt(i101);
                    if (azVar5 != f406a && azVar5.f195q && azVar5.f131e == 0 && azVar5.j > 0) {
                        int iA2 = azVar5.a() - f449j;
                        int iB2 = azVar5.b() - f450k;
                        int iM41c = azVar5.c == -1 ? b.a(azVar5, f406a) ? 2 : 9 : azVar5.m41c();
                        if (iA2 < 0) {
                            if (iB2 < 0) {
                                l.f636h.a = iM41c + 9 + 1;
                                l.f636h.b = 0;
                                l.f636h.a(this.f335c[0], this.f335c[0]);
                                int[] iArr = this.f335c;
                                r11 = 3;
                                iArr[0] = iArr[0] + 3;
                            } else if (iB2 > be.f273d) {
                                l.f636h.a = iM41c + 9 + 1;
                                l.f636h.b = 6;
                                l.f636h.a(this.f335c[1], (be.f273d - l.f636h.d) - this.f335c[1]);
                                int[] iArr2 = this.f335c;
                                r11 = 3;
                                iArr2[1] = iArr2[1] + 3;
                            } else {
                                l.f636h.a = iM41c;
                                l.f636h.b = 5;
                                k kVar12 = l.f636h;
                                int i102 = l.f636h.d / 2;
                                kVar12.a(-3, iB2 - i102);
                                r11 = i102;
                            }
                        } else if (iA2 > be.f272c) {
                            if (iB2 < 0) {
                                l.f636h.a = iM41c + 9 + 1;
                                l.f636h.b = 5;
                                l.f636h.a((be.f272c - l.f636h.c) - this.f335c[2], this.f335c[2]);
                                int[] iArr3 = this.f335c;
                                r11 = 3;
                                iArr3[2] = iArr3[2] + 3;
                            } else if (iB2 > be.f273d) {
                                l.f636h.a = iM41c + 9 + 1;
                                l.f636h.b = 3;
                                l.f636h.a((be.f272c - l.f636h.c) - this.f335c[3], (be.f273d - l.f636h.d) - this.f335c[3]);
                                int[] iArr4 = this.f335c;
                                r11 = 3;
                                iArr4[3] = iArr4[3] + 3;
                            } else {
                                l.f636h.a = iM41c;
                                l.f636h.b = 6;
                                k kVar13 = l.f636h;
                                int i103 = (be.f272c - l.f636h.c) - (-3);
                                int i104 = l.f636h.d / 2;
                                kVar13.a(i103, iB2 - i104);
                                r11 = i104;
                            }
                        } else if (iB2 < 0) {
                            l.f636h.a = iM41c;
                            l.f636h.b = 3;
                            r11 = 2;
                            l.f636h.a(iA2 - (l.f636h.c / 2), -3);
                        } else if (iB2 > be.f273d) {
                            l.f636h.a = iM41c;
                            l.f636h.b = 0;
                            r11 = -3;
                            l.f636h.a(iA2 - (l.f636h.c / 2), (be.f273d - l.f636h.d) - (-3));
                        }
                        l.f636h.a(graphics);
                    }
                    i101++;
                    r11 = r11;
                }
            }
            if (m92a() == 2) {
                l.f636h.b = 0;
                int i105 = 0;
                r11 = r11;
                while (i105 < 2) {
                    br brVar4 = i105 == 0 ? f353a : f354b;
                    if (brVar4 != null) {
                        l.f636h.a = i105 + 20;
                        int iA3 = brVar4.a() - f449j;
                        int iMo35b = brVar4.mo35b() - f450k;
                        if (iA3 < 0) {
                            if (iMo35b < 0) {
                                l.f636h.a(this.f335c[0], this.f335c[0]);
                                int[] iArr5 = this.f335c;
                                r11 = 3;
                                iArr5[0] = iArr5[0] + 3;
                            } else if (iMo35b > be.f273d) {
                                l.f636h.a(this.f335c[1], (be.f273d - l.f636h.d) - this.f335c[1]);
                                int[] iArr6 = this.f335c;
                                r11 = 3;
                                iArr6[1] = iArr6[1] + 3;
                            } else {
                                k kVar14 = l.f636h;
                                int i106 = l.f636h.d / 2;
                                kVar14.a(0, iMo35b - i106);
                                r11 = i106;
                            }
                        } else if (iA3 > be.f272c) {
                            if (iMo35b < 0) {
                                l.f636h.a((be.f272c - l.f636h.c) - this.f335c[2], this.f335c[2]);
                                int[] iArr7 = this.f335c;
                                r11 = 3;
                                iArr7[2] = iArr7[2] + 3;
                            } else if (iMo35b > be.f273d) {
                                l.f636h.a((be.f272c - l.f636h.c) - this.f335c[3], (be.f273d - l.f636h.d) - this.f335c[3]);
                                int[] iArr8 = this.f335c;
                                r11 = 3;
                                iArr8[3] = iArr8[3] + 3;
                            } else {
                                k kVar15 = l.f636h;
                                int i107 = be.f272c - l.f636h.c;
                                int i108 = l.f636h.d / 2;
                                kVar15.a(i107, iMo35b - i108);
                                r11 = i108;
                            }
                        } else if (iMo35b < 0) {
                            r11 = 2;
                            l.f636h.a(iA3 - (l.f636h.c / 2), 0);
                        } else if (iMo35b > be.f273d) {
                            k kVar16 = l.f636h;
                            int i109 = iA3 - (l.f636h.c / 2);
                            int i110 = be.f273d;
                            int i111 = l.f636h.d;
                            kVar16.a(i109, i110 - i111);
                            r11 = i111;
                        }
                        l.f636h.a(graphics);
                    }
                    i105++;
                    r11 = r11;
                }
            }
            if (this.f477n) {
                int i112 = f463e;
                r11 = r11;
                while (i112 < f463e + f465g) {
                    int i113 = f464f;
                    ?? r12 = r11;
                    while (i113 < f464f + f466h) {
                        graphics.setColor(11184810);
                        graphics.drawLine(((i112 + 1) * 30) - f449j, (i113 * 30) - f450k, ((i112 + 1) * 30) - f449j, ((i113 + 1) * 30) - f450k);
                        int i114 = (i112 * 30) - f449j;
                        int i115 = ((i113 + 1) * 30) - f450k;
                        int i116 = ((i112 + 1) * 30) - f449j;
                        graphics.drawLine(i114, i115, i116, ((i113 + 1) * 30) - f450k);
                        if (b.f216a != null) {
                            graphics.setColor(16755370);
                            graphics.drawString(b.f216a[i112][i113] != 0 ? new StringBuffer().append("").append((int) b.f216a[i112][i113]).toString() : "", ((i112 * 30) + 5) - f449j, ((i113 * 30) + 5) - f450k, 0);
                            graphics.setColor(11184895);
                            String string = b.f217b[i112][i113] != 0 ? new StringBuffer().append("").append((int) b.f217b[i112][i113]).toString() : "";
                            int i117 = ((i112 * 30) + 15) - f449j;
                            i116 = ((i113 * 30) + 15) - f450k;
                            graphics.drawString(string, i117, i116, 0);
                        }
                        i113++;
                        r12 = i116;
                    }
                    i112++;
                    r11 = r12;
                }
            }
            if (this.f348a != null) {
                this.f348a.a(graphics);
            }
            ?? r13 = r11;
            if (this.p > 0) {
                int i118 = this.p > 60 ? 80 - this.p : this.p <= 20 ? this.p : 20;
                a aVar = be.f271a;
                String str = this.f336b;
                int i119 = be.f272c - 1;
                aVar.a(graphics, str, i119, be.f273d - i118, -1, 1);
                r13 = i119;
            }
            if (this.h) {
                ?? r1 = r13;
                String string2 = new StringBuffer().append(this.f339g / 60000 < 10 ? "0" : "").append(r1).append(":").toString();
                ?? r2 = r13;
                if ((this.f339g % 60000) / 1000 < 10) {
                    string2 = new StringBuffer().append(string2).append("0").toString();
                }
                String string3 = new StringBuffer().append(string2).append(r2).toString();
                if (r1 != 0 || r2 > 15 || r2 <= 1) {
                    i = true;
                } else if (this.q == 0) {
                    this.q = 1;
                    this.r = 10;
                } else if (this.q < 0) {
                    this.q++;
                }
                if (r1 == 0 && r2 == 0) {
                    i = _n() % 1000 > 500;
                }
                if (i) {
                    if (this.q > 0) {
                        this.q += this.r;
                        this.r--;
                        if (this.q < 0) {
                            this.q = (-a) << 1;
                            this.r = 0;
                        }
                    }
                    be.f271a.a(graphics, string3, be.f272c / 2, ((be.f273d - be.f271a.m1a()) - 1) - ((this.q >= 0 ? this.q : 0) / 10), -1, 2);
                }
            }
            if (!m91c() && this.j) {
                b(graphics);
            }
            if (m91c() && ay.f105e) {
                int i120 = 0;
                for (int i121 = 0; i121 < f417k.size(); i121++) {
                    i120 += ((o) f417k.elementAt(i121)).d;
                }
                String string4 = new StringBuffer().append(bq.a(-1)).append("").append(i120 - az.f122c).toString();
                be.f271a.a(graphics, string4, be.f272c - (string4.length() * be.f271a.f16b), 12, -1, 2);
            }
            if (f406a.m36a((byte) -1, (byte) -1, false, false)) {
                w.c = !w.f740c ? 4 : 0;
                w.f737a = f355a + 50;
                w.b = false;
                w.f739b = 0;
                w.f738a = 2;
            }
            if (w.f736a && w.f737a != 0 && f355a <= w.f737a) {
                w.b = true;
                if (f355a >= w.f737a - ((long) w.f738a)) {
                    w.f739b = 5;
                    w.f738a--;
                }
                for (int i122 = 3; i122 >= 0; i122--) {
                    int i123 = (w.f740c || 3 - i122 != 0) ? (w.f739b + 3) - i122 : w.f739b + 4;
                    if ((!m91c() || 3 - i122 != 1) && (w.c == -1 || w.c == i123 - w.f739b)) {
                        bA.a = i123;
                        bA.a(f396g[i123], f397h[i123]);
                        bA.a(graphics);
                    }
                }
            }
            if (m92a() == 2 && !this.j) {
                be.f271a.a(graphics, new StringBuffer().append(m93a((byte) 0) ? "^17~" : "^16~").append(be.f271a.c).append("~ ").append(this.f352f[0]).toString(), 1, 30, -1, 0);
                be.f271a.a(graphics, new StringBuffer().append(m93a((byte) 1) ? "^19~" : "^18~").append(be.f271a.c).append("~ ").append(this.f352f[1]).toString(), 1, 50, -1, 0);
            }
            if (!m91c() && !this.j) {
                String string5 = new StringBuffer().append("^9~").append(be.f271a.c).append("~ ").append(f406a.f110a).toString();
                int iA4 = be.f271a.a(new StringBuffer().append("^9~~ ").append(f406a.f110a).toString()) + 1;
                int iA5 = iA4 > be.f271a.a(new StringBuffer().append("^39~~ ").append(f406a.f123d).toString()) + 1 ? iA4 : be.f271a.a(new StringBuffer().append("^9~~ ").append(f406a.f123d).toString()) + 1;
                if (be.m75a()) {
                    iA5 = iA5 > be.f271a.a(new StringBuffer().append("^20~~ ").append(this.f352f[f406a.c]).toString()) + 1 ? iA5 : be.f271a.a(new StringBuffer().append("^20~~ ").append(this.f352f[f406a.c]).toString()) + 1;
                }
                be.f271a.a(graphics, string5, be.f272c - iA5, 30, -1, 0);
                be.f271a.a(graphics, new StringBuffer().append("^39~").append(be.f271a.c).append("~ ").append(f406a.f123d).toString(), be.f272c - iA5, 50, iA5, 0);
                if (m92a() != 2 && be.m75a()) {
                    be.f271a.a(graphics, new StringBuffer().append("^20~").append(be.f271a.c).append("~ ").append(this.f352f[f406a.c]).toString(), be.f272c - iA5, 70, iA5, 0);
                }
            }
            if (this.f476m != 0) {
                if (this.f476m == 1) {
                    graphics.drawString(new StringBuffer().append("OcM: ").append(be.y - be.z).append("/").append(be.y).append("kb (").append(be.A).append("kb)").toString(), 3, (be.f273d - (be.f274a.getHeight() << 1)) - 2, 0);
                    graphics.drawString(new StringBuffer().append("FPS: ").append(a).append("/").append(f327b).append("(").append(this.m).append(")").toString(), 3, (be.f273d - be.f274a.getHeight()) - 2, 0);
                } else if (this.f476m == 2) {
                    graphics.drawString(new StringBuffer().append("Ping: ").append(this.f475k).append(" RcvFnc: ").append(this.f478T).append("(").append((int) this.f482E).append(")").toString(), 3, (be.f273d - be.f274a.getHeight()) - 2, 0);
                    graphics.drawString(new StringBuffer().append("Thds: ").append(Thread.activeCount()).toString(), 3, (be.f273d - (be.f274a.getHeight() << 1)) - 2, 0);
                    graphics.drawString(new StringBuffer().append("Queue: ").append(f344b ? this.f346a.m10b() : this.f345a.m88b()).toString(), 3, (be.f273d - (be.f274a.getHeight() * 3)) - 2, 0);
                } else if (this.f476m == 3) {
                    int i124 = 1;
                    if (f406a != null) {
                        i124 = 2;
                        graphics.drawString(new StringBuffer().append("X: ").append((int) f406a.j).append(" Y: ").append((int) f406a.k).toString(), 3, (be.f273d - (be.f274a.getHeight() * 1)) - 2, 0);
                    }
                    byte b = (byte) (i124 + 1);
                    graphics.drawString(new StringBuffer().append("Phys: ").append(this.f479U).append(" (").append(this.f480V).append(") [").append(this.f481W).append("]").toString(), 3, (be.f273d - (be.f274a.getHeight() * i124)) - 2, 0);
                    graphics.drawString(new StringBuffer().append("Clds: ").append(bs.a).toString(), 3, (be.f273d - (be.f274a.getHeight() * b)) - 2, 0);
                    graphics.drawString(new StringBuffer().append("Dbg: ").append(this.f474d).toString(), 3, (be.f273d - (be.f274a.getHeight() * ((byte) (b + 1)))) - 2, 0);
                }
            }
            if (this.g) {
                return;
            }
            if (this.f338f) {
                l.a(graphics, 2, "", false);
                return;
            }
            if (f406a == null || f406a.f179p > 0) {
                return;
            }
            l.a(graphics, 1, "", false);
            if (m91c() || f406a.f174a == -1 || f355a - f406a.f174a > 200) {
                return;
            }
            int i125 = (be.f272c > 132 || be.f273d >= 160) ? (((be.f273d - l.f634f.d) / 2) - 20) + l.f634f.d : 20;
            boolean z2 = false;
            for (int i126 = (int) (3 - ((f355a - f406a.f174a) / 50)); i126 >= 0; i126--) {
                if (i126 != 3 - ((f355a - f406a.f174a) / 50)) {
                    z2 = false;
                } else if (((f355a - f406a.f174a) / 13) % 2 == 0) {
                    z2 = !z2;
                }
                if (!z2) {
                    graphics.drawImage(l.f642d, ((be.f272c - (l.f642d.getWidth() * 6)) >> 1) + (l.f642d.getWidth() * (i126 + 1)), i125 + (l.f642d.getHeight() >> 2), 0);
                }
            }
        } catch (Exception e) {
            new StringBuffer().append("ex paint ").append(e).toString();
        }
    }

    private static void c(Graphics graphics) {
        if (bq != null) {
            bq.a = 1;
            bq.a(0, 0);
            bq.a(graphics);
            bq.a = 2;
            bq.a(be.f272c - 88, 0);
            bq.a(graphics);
            bq.a = 3;
            bq.a(be.f272c - 88, be.f273d - 88);
            bq.a(graphics);
            bq.a = 0;
            bq.a(0, be.f273d - 88);
            bq.a(graphics);
        }
        if (bs != null && be.f273d - 176 >= 4) {
            for (int i2 = 0; i2 < (be.f273d - 176) / 4; i2++) {
                bs.a = 1;
                bs.a(0, 88 + (i2 << 2));
                bs.a(graphics);
                bs.a = 0;
                bs.a(be.f272c - 88, 88 + (i2 << 2));
                bs.a(graphics);
            }
        }
        if (br == null || be.f272c - 176 < 4) {
            return;
        }
        for (int i3 = 0; i3 < (be.f272c - 176) / 4; i3++) {
            br.a = 1;
            br.a(88 + (i3 << 2), 0);
            br.a(graphics);
            br.a = 0;
            br.a(88 + (i3 << 2), be.f273d - 88);
            br.a(graphics);
        }
    }

    private static void a(Graphics graphics, int i2) {
        if (bp == null) {
            return;
        }
        bp.a = (i2 << 2) + 3;
        int i3 = 0;
        while (true) {
            int i4 = i3;
            if (i4 >= be.f273d) {
                break;
            }
            bp.a(0, i4);
            bp.a(graphics);
            i3 = i4 + bp.d;
        }
        bp.a = (i2 << 2) + 1;
        int i5 = 0;
        while (true) {
            int i6 = i5;
            if (i6 >= be.f273d) {
                break;
            }
            bp.a(be.f272c - bp.c, i6);
            bp.a(graphics);
            i5 = i6 + bp.d;
        }
        bp.a = i2 << 2;
        int i7 = 0;
        while (true) {
            int i8 = i7;
            if (i8 >= be.f272c) {
                break;
            }
            bp.a(i8, 0);
            bp.a(graphics);
            i7 = i8 + bp.c;
        }
        bp.a = (i2 << 2) + 2;
        int i9 = 0;
        while (true) {
            int i10 = i9;
            if (i10 >= be.f272c) {
                return;
            }
            bp.a(i10, be.f273d - bp.d);
            bp.a(graphics);
            i9 = i10 + bp.c;
        }
    }

    private static void l() {
        new ba(by, be.f312a.nextInt(be.f272c) + f449j, be.f312a.nextInt(be.f273d) + f450k, (byte) 12, true, 1).f231a.a(new byte[]{0, 1, 2, 3, 4}, false, false, (byte) 1);
    }

    public final void b(int i2) {
        if (be.f265d) {
            d();
            return;
        }
        if (i2 == be.C || i2 == be.E) {
            w.a.a();
            if (this.g) {
                be.f270a.d(this.h && this.f339g <= 0);
                return;
            } else {
                be.f270a.h();
                return;
            }
        }
        if (i2 == be.D || i2 == be.F) {
            w.a.a();
            if (this.g) {
                be.f270a.d(this.h && this.f339g <= 0);
                return;
            } else if (!this.f436m) {
                this.f436m = true;
                return;
            }
        }
        if (this.f436m) {
            if ((i2 == be.D || i2 == be.F) && this.f436m) {
                c(i2);
                return;
            }
            if (i2 == 49) {
                this.f437c = new StringBuffer().append(this.f437c).append("1").toString();
            } else if (i2 == 50) {
                this.f437c = new StringBuffer().append(this.f437c).append("2").toString();
            } else if (i2 == 51) {
                this.f437c = new StringBuffer().append(this.f437c).append("3").toString();
            } else if (i2 == 52) {
                this.f437c = new StringBuffer().append(this.f437c).append("4").toString();
            } else if (i2 == 53) {
                this.f437c = new StringBuffer().append(this.f437c).append("5").toString();
            } else if (i2 == 54) {
                this.f437c = new StringBuffer().append(this.f437c).append("6").toString();
            } else if (i2 == 55) {
                this.f437c = new StringBuffer().append(this.f437c).append("7").toString();
            } else if (i2 == 56) {
                this.f437c = new StringBuffer().append(this.f437c).append("8").toString();
            } else if (i2 == 57) {
                this.f437c = new StringBuffer().append(this.f437c).append("9").toString();
            } else if (i2 == 48) {
                this.f437c = new StringBuffer().append(this.f437c).append("0").toString();
            } else if (i2 == 42) {
                this.f437c = new StringBuffer().append(this.f437c).append("*").toString();
            } else if (i2 == 35) {
                this.f437c = new StringBuffer().append(this.f437c).append("#").toString();
            }
            if (this.f437c.length() > 30) {
                this.f436m = false;
                this.f437c = "";
                return;
            }
            return;
        }
        int gameAction = w.a.getGameAction(i2);
        if (this.g && (gameAction == 8 || i2 == be.K)) {
            be.f270a.d(this.h && this.f339g <= 0);
            return;
        }
        if (!b()) {
            if (i2 == 57 && !m91c() && this.f351n == 0) {
                this.j = !this.j;
                if (this.j) {
                    j();
                } else {
                    this.j = true;
                    i();
                }
            }
            if (i2 == 35 && f406a != null) {
                i();
                be.f270a.a(f406a);
                return;
            }
            if (gameAction == 8 || i2 == be.K) {
                if (!this.j || m91c()) {
                    this.f433t = (byte) 2;
                } else {
                    i();
                }
            }
            if (i2 == be.L || i2 == be.M) {
                if (!this.j || m91c()) {
                    this.f434u = (byte) 2;
                } else {
                    i();
                }
            }
            if (i2 == be.N || i2 == be.O) {
                this.f435v = (byte) 2;
            }
        }
        if (gameAction == 6 || i2 == be.G) {
            this.f429p = (byte) 2;
        }
        if (gameAction == 2 || i2 == be.H) {
            this.f430q = (byte) 2;
        }
        if (gameAction == 1 || i2 == be.I) {
            this.f431r = (byte) 2;
        }
        if (gameAction == 5 || i2 == be.J) {
            this.f432s = (byte) 2;
        }
    }

    public final void c(int i2) {
        if (be.f265d) {
            d();
            return;
        }
        if (i2 != be.D && i2 != be.F) {
            int gameAction = w.a.getGameAction(i2);
            byte b = -1;
            if (gameAction == 6 || i2 == be.G) {
                b = 0;
                this.f429p = (byte) 1;
            }
            if (gameAction == 2 || i2 == be.H) {
                b = 1;
                this.f430q = (byte) 1;
            }
            if (gameAction == 1 || i2 == be.I) {
                b = 2;
                this.f431r = (byte) 1;
            }
            if (gameAction == 5 || i2 == be.J) {
                b = 3;
                this.f432s = (byte) 1;
            }
            byte b2 = b;
            if (b()) {
                return;
            }
            if (f406a != null && f406a.h() && b2 != -1) {
                this.f438j = _n();
                f406a.c();
            }
            if ((gameAction == 8 || i2 == be.K) && this.f433t != 0) {
                this.f433t = (byte) 1;
            }
            if ((i2 == be.L || i2 == be.M) && this.f434u != 0) {
                this.f434u = (byte) 1;
                return;
            }
            return;
        }
        this.f436m = false;
        if (this.f437c == null) {
            return;
        }
        try {
            if (this.f437c.length() <= 0) {
                this.f437c = "";
                return;
            }
            if (this.f437c.equals("#*")) {
                this.f476m = this.f476m != 0 ? (byte) 0 : (byte) 1;
                this.f437c = "";
            }
            if (this.f476m != 0) {
                if (this.f437c.equals("*")) {
                    this.f476m = (byte) (this.f476m + 1);
                    if (this.f476m > 3) {
                        this.f476m = (byte) 1;
                    }
                    this.f437c = "";
                }
                if (this.f437c.equals("#")) {
                    this.f477n = !this.f477n;
                    this.f437c = "";
                }
                if (this.f437c.startsWith("321456987")) {
                    if (this.f437c.equals("321456987")) {
                        f358l = false;
                    } else {
                        f358l = true;
                        int i3 = Integer.parseInt(this.f437c.substring(9, this.f437c.length()), 10);
                        if (i3 < 5) {
                            f358l = false;
                        }
                        if (i3 > 20) {
                            f358l = false;
                        }
                        if (f358l) {
                            f356o = (byte) (i3 / 4);
                            H = 1000 / (f356o << 2);
                        }
                    }
                    if (!f358l) {
                        f356o = (byte) 6;
                        H = 1000 / (f356o << 2);
                    }
                    this.f437c = "";
                }
                if ((f344b || m91c()) && this.f437c.startsWith("2580789")) {
                    if (this.f437c.equals("2580789")) {
                        az azVar = (az) f407a.elementAt(0);
                        f406a = azVar;
                        a((ax) azVar, false);
                    } else {
                        az azVarA = az.a((byte) Integer.parseInt(this.f437c.substring(7, this.f437c.length()), 10));
                        if (azVarA != null && azVarA.f160a != null) {
                            f406a = azVarA;
                            a((ax) azVarA, false);
                        }
                    }
                    this.f437c = "";
                }
            }
            if (m91c()) {
                if (this.f437c.equals("2580456")) {
                    if (f406a != null) {
                        f406a.f179p = -1;
                    }
                    this.f437c = "";
                }
                if (this.f437c.equals("32147*0#98")) {
                    if (f406a != null) {
                        if (f406a.f163a != null) {
                            for (int i4 = 0; i4 < f406a.f163a.length; i4++) {
                                int[] iArr = f406a.f163a;
                                int i5 = i4;
                                iArr[i5] = iArr[i5] + 50;
                            }
                        }
                        if (f406a.f169d != null) {
                            for (int i6 = 0; i6 < f406a.f169d.length; i6++) {
                                int[] iArr2 = f406a.f169d;
                                int i7 = i6;
                                iArr2[i7] = iArr2[i7] + 50;
                            }
                        }
                    }
                    this.f437c = "";
                }
                if (this.f437c.startsWith("147*0#")) {
                    be.f294e = (byte) (Integer.parseInt(this.f437c.substring(6, this.f437c.length()), 10) - 1);
                    a(true);
                    this.f437c = "";
                }
            }
            this.f437c = "";
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private static boolean m98e() {
        String[] strArr;
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(_m(midlet.inst.getClass(), "/config.cfg"));
            DataInputStream dataInputStream3 = dataInputStream2;
            if (!as.a(dataInputStream2).equals("[XXXYAKAS]")) {
                throw new Exception();
            }
            as.a(dataInputStream3);
            Vector vector = new Vector();
            be.f311b = vector;
            vector.addElement(new Vector());
            be.f311b.addElement(new Vector());
            byte b = -1;
            String str = "";
            int i2 = 0;
            int i3 = 0;
            while (true) {
                String strA = as.a(dataInputStream3);
                if (strA == null) {
                    break;
                }
                if (!strA.equals("")) {
                    if (strA.equals("[GROUND]")) {
                        b = 0;
                    } else if (strA.equals("[TRAILS]")) {
                        b = 1;
                    } else if (strA.equals("[WALLS]")) {
                        b = 2;
                    } else if (strA.equals("[OBJECTS]")) {
                        b = 3;
                    } else if (strA.equals("[SPECIAL]")) {
                        b = 4;
                    } else if (b != 0 && b != 1) {
                        if (b == 2) {
                            if (strA.equals("")) {
                                strArr = null;
                            } else {
                                int iIndexOf = strA.indexOf("=");
                                if (iIndexOf != -1) {
                                    String[] strArr2 = {null, null};
                                    strArr2[0] = strA.substring(0, iIndexOf).trim();
                                    strArr2[1] = strA.substring(iIndexOf + 1, strA.length()).trim();
                                    strArr = strArr2;
                                } else {
                                    strArr = new String[]{strA, ""};
                                }
                            }
                            String[] strArr3 = strArr;
                            if (strArr != null && !strArr3[0].equals("file")) {
                                if (strArr3[0].equals("type")) {
                                    str = strArr3[1];
                                } else if (strArr3[0].equals("frames")) {
                                    Integer.parseInt(strArr3[1], 10);
                                } else if (strArr3[0].equals("delta")) {
                                    int[] iArrA = as.a(strArr3[1]);
                                    i2 = iArrA[0];
                                    i3 = iArrA[1];
                                } else if (strArr3[0].equals("size")) {
                                    as.a(strArr3[1]);
                                } else if (strArr3[0].equals("end")) {
                                    ((Vector) be.f311b.elementAt(0)).addElement(new int[]{i2, i3, 0});
                                    ((Vector) be.f311b.elementAt(1)).addElement(new String(str));
                                    str = "";
                                    i3 = 0;
                                    i2 = 0;
                                }
                            }
                        } else if (b == 3) {
                        }
                    }
                }
            }
            dataInputStream3.close();
            if (be.f310a != null) {
                return true;
            }
            try {
                DataInputStream dataInputStream4 = new DataInputStream(_m(midlet.inst.getClass(), "/objects.cfg"));
                dataInputStream3 = dataInputStream4;
                String strA2 = as.a(dataInputStream4);
                String str2 = strA2;
                if (!strA2.equals("[XXXYAKAS]")) {
                    return false;
                }
                be.f310a = new Vector();
                while (str2 != null) {
                    String strA3 = as.a(dataInputStream3);
                    str2 = strA3;
                    if (strA3 == null) {
                        break;
                    }
                    if (!str2.equals("")) {
                        if (str2.startsWith("[group#")) {
                            be.f310a.addElement(str2);
                        } else {
                            be.f310a.addElement(as.a(str2));
                        }
                    }
                }
                dataInputStream3.close();
                return true;
            } catch (Exception unused) {
                try {
                    dataInputStream3.close();
                    return false;
                } catch (Exception unused2) {
                    return false;
                }
            }
        } catch (Exception unused3) {
            if (0 != 0) {
                try {
                    dataInputStream.close();
                } catch (Exception unused4) {
                    return false;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static int m99a(int i2, int i3) {
        if (i2 == -1 || i3 == -1 || be.f310a == null) {
            return -1;
        }
        int i4 = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < be.f310a.size(); i5++) {
            if (z2) {
                if (i4 == i3) {
                    return i5;
                }
                i4++;
            } else if (be.f310a.elementAt(i5) instanceof String) {
                String str = (String) be.f310a.elementAt(i5);
                if (Integer.parseInt(str.substring(7, str.length() - 1), 10) == i2) {
                    z2 = true;
                    i4 = 0;
                }
            }
        }
        return -1;
    }

    public static ax a(int i2, int i3, int i4) {
        try {
            if (f462a[i2][i3].f608a != null) {
                for (int i5 = 0; i5 < f462a[i2][i3].f608a.length; i5++) {
                    if (f462a[i2][i3].f608a[i5] != -1) {
                        ax axVar = (ax) f408b.elementAt(f462a[i2][i3].f608a[i5]);
                        if (axVar.h == i4) {
                            return axVar;
                        }
                    }
                }
            }
            if (f462a[i2][i3].f609b == null) {
                return null;
            }
            for (int i6 = 0; i6 < f462a[i2][i3].f609b.length; i6++) {
                if (f462a[i2][i3].f609b[i6] != -1) {
                    ax axVar2 = (ax) f408b.elementAt(f462a[i2][i3].f609b[i6]);
                    if (axVar2.h == i4) {
                        return axVar2;
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private static void b(boolean z2) {
        int i2 = -1;
        int i3 = z2 ? f406a.f167m : f406a.f168n;
        if (i3 == -1) {
            return;
        }
        if (i3 >= 14) {
            if (f406a.f169d[i3 - 14] == 0) {
                f406a.f168n = -1;
            }
        } else {
            if (f406a.f163a[i3] != 0) {
                return;
            }
            for (int i4 = 0; i4 < bq.e.length; i4++) {
                if (f406a.f163a[bq.e[i4]] != 0 && bq.e[i4] != f406a.f167m && bq.e[i4] != f406a.f168n) {
                    i2 = bq.e[i4];
                    break;
                }
            }
            if (z2) {
                f406a.f167m = i2;
            } else {
                f406a.f168n = i2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    private static void m() {
        if (f408b == null) {
            return;
        }
        for (int i2 = 0; i2 < f408b.size(); i2++) {
            ax axVar = (ax) f408b.elementAt(i2);
            if (axVar != null && axVar.h >= 3 && axVar.h <= 5 && axVar.i < 2) {
                br brVarA = br.a(axVar.j, axVar.k);
                if (brVarA == null) {
                    axVar.i = (byte) (axVar.i + 2);
                } else if (axVar.h == 3) {
                    if (brVarA.f555a != 4) {
                        axVar.i = (byte) (axVar.i + 2);
                    }
                } else if (axVar.h == 4) {
                    if (brVarA.f555a != 7) {
                        axVar.i = (byte) (axVar.i + 2);
                    }
                } else if (axVar.h != 5 || brVarA.f555a != 10) {
                    axVar.i = (byte) (axVar.i + 2);
                }
            }
        }
    }

    @Override // defpackage.ac
    public final void a(int i2, boolean z2) {
        az azVarA = az.a((byte) i2);
        if (azVarA != null) {
            if (z2) {
                azVarA.f174a = -1L;
            } else {
                azVarA.f174a = 0L;
            }
        }
    }

    public static void b(int i2, int i3) {
        if (f407a == null || f406a == null || f407a.size() <= 1 || az.a((byte) i3) != f406a) {
            return;
        }
        be.f292c += (long) i2;
    }

    public static void d(int i2) {
        try {
            if (i2 == 0) {
                if (aB != null) {
                    return;
                }
                aB = be.a("wood_walls.png", 55, 55);
                if (!be.f288l) {
                    aC = be.a("wood_walls_craters.png", 35, 35);
                }
            } else if (i2 == 1) {
                if (aD != null) {
                    return;
                } else {
                    aD = be.a("gates.png", 110, 80);
                }
            } else if (i2 == 2) {
                if (aE != null) {
                    return;
                }
                aE = be.a("house_bottom.png", 150, 150);
                aF = be.a("house_top.png", 150, 150);
                aG = be.a("bombaka_house_bottom.png", 150, 150);
                aH = be.a("bombaka_house_top.png", 150, 150);
            } else if (i2 == 3) {
                if (aI != null) {
                    return;
                }
                aI = be.a("well.png", 81, 65);
                aJ = be.a("well_bail.png", 30, 34);
            } else if (i2 == 4) {
                if (bg != null) {
                    return;
                } else {
                    bg = be.a("box.png", 60, 60);
                }
            } else if (i2 == 6) {
                if (aM != null) {
                    return;
                }
                String str = (!be.f300m || be.f288l) ? "" : "_bm";
                aM = be.a("chars/bombaka.png", 30, 30);
                aK = be.a("chars/bombaka_spawn.png", 40, 40);
                aO = be.a("chars/death/bombaka_flow.png", 30, 30);
                if (!be.f288l) {
                    aN = be.a(new StringBuffer().append("chars/death/bombaka_skulls").append(str).append(".png").toString(), 30, 30);
                    aP = be.a(new StringBuffer().append("chars/death/bombaka_parts").append(str).append(".png").toString(), 22, 22);
                    aL = be.a("chars/bombaka_spawn_crater.png", 40, 40);
                    aQ = be.a("fx/bombaka_eyes_rolling.png", 18, 7);
                }
            } else if (i2 == 7) {
                if (aX != null) {
                    return;
                }
                aX = be.a("chars/cannon.png", 54, 54);
                aY = be.a("chars/death/cannon.png", 54, 54);
                if (!be.f288l) {
                    aZ = be.a("chars/death/cannon_parts.png", 23, 23);
                }
                ba = be.a("weapons/np/cannon_core.png", 30, 30);
            } else if (i2 == 8) {
                if (bB != null) {
                    return;
                } else {
                    bB = be.a("chars/skins/bombaka_kamikadze.png", 40, 40);
                }
            } else if (i2 == 9) {
                if (bC != null) {
                    return;
                } else {
                    bC = be.a("chars/skins/bombaka_miner.png", 40, 40);
                }
            } else if (i2 == 10) {
                if (bz != null) {
                    return;
                }
                bz = be.a("chars/skins/bombaka_rocketman.png", 40, 40);
                bb = be.a("weapons/np/rocket.png", 9, 18);
                bc = be.a("weapons/np/rocket_sparks.png", 30, 30);
            } else if (i2 == 11) {
                if (bh != null) {
                    return;
                } else {
                    bh = be.a("chars/slonyaka.png", 80, 80);
                }
            } else if (i2 == 12) {
                if (aV != null) {
                    return;
                }
                aV = be.a("chars/ulityaka.png", 40, 40);
                aW = be.a("chars/death/ulityaka_shell.png", 25, 25);
                aS = be.a("weapons/np/spittle_gum.png", 15, 15);
                if (!be.f288l) {
                    if (!be.f300m && !be.f288l) {
                        aR = be.a("fx/green_pool.png", 24, 24);
                    }
                    aT = be.a("weapons/np/spittle_gum_crater.png", 20, 20);
                    aU = be.a("weapons/np/spittle_gum_explosion.png", 15, 15);
                }
            } else if (i2 == 13) {
                if (bi != null) {
                    return;
                } else {
                    bi = be.a("bushes_bananas.png", 60, 60);
                }
            } else if (i2 == 14) {
                if (bj != null) {
                    return;
                } else {
                    bj = be.a("telega_bricks.png", 50, 50);
                }
            } else if (i2 == 15) {
                if (bk != null) {
                    return;
                } else {
                    bk = be.a("ridge.png", 70, 70);
                }
            } else if (i2 == 17) {
                if (bD != null) {
                    return;
                }
                bD = be.a("menu/pointer_key.png", 20, 20);
                f404b = Image.createImage("/menu/pointer_circle.png");
                f405c = Image.createImage("/menu/pointer_move.png");
            } else if (i2 == 18) {
                bf = be.a("chars/spider.png", 30, 24);
                bd = be.a("chars/spider_capsule.png", 30, 30);
                be = be.a("chars/death/spider_exploding.png", 60, 60);
            }
            if (w.f736a && bA == null) {
                k kVarA = be.a("menu/icons_ts.png", 48, 48);
                bA = kVarA;
                f396g = new int[kVarA.g];
                f397h = new int[bA.g];
                f398a = new int[bA.g >> 1];
                f399b = new int[bA.g >> 1];
                for (int i3 = 0; i3 < bA.g; i3++) {
                    switch (i3) {
                        case 0:
                            f398a[i3] = 0;
                            f399b[i3] = (((2 * ((be.f273d - 20) - 40)) / 3) - (bA.d / 2)) + 20;
                            f396g[i3] = ((i3 + 1) * (be.f272c / 5)) - (bA.c / 2);
                            continue;
                            break;
                        case 1:
                            f398a[i3] = 0;
                            f399b[i3] = ((((be.f273d - 20) - 40) / 3) - (bA.d / 2)) + 20;
                            f396g[i3] = (i3 * (be.f272c / 5)) - (bA.c / 2);
                            continue;
                            break;
                        case 2:
                            f398a[i3] = be.f272c >> 1;
                            f399b[i3] = (((2 * ((be.f273d - 20) - 40)) / 3) - (bA.d / 2)) + 20;
                            f396g[i3] = ((i3 + 2) * (be.f272c / 5)) - (bA.c / 2);
                            f397h[i3] = f399b[i3] + (((f399b[0] - f399b[1]) - bA.d) >> 1);
                            f397h[0] = f397h[i3];
                            continue;
                            break;
                        case 3:
                            f398a[i3] = be.f272c >> 1;
                            f399b[i3] = ((((be.f273d - 20) - 40) / 3) - (bA.d / 2)) + 20;
                            f396g[i3] = ((i3 + 1) * (be.f272c / 5)) - (bA.c / 2);
                            f397h[i3] = f399b[i3] + (((f399b[0] - f399b[1]) - bA.d) >> 1);
                            f397h[1] = f397h[i3];
                            continue;
                            break;
                        case 4:
                            f398a[i3] = 0;
                            f399b[i3] = (((2 * ((be.f273d - 20) - 40)) / 3) - (bA.d / 2)) + 20;
                            break;
                        case 5:
                        case 9:
                            break;
                        case 6:
                            f396g[i3] = f396g[1];
                            f397h[i3] = f397h[1];
                            continue;
                            break;
                        case 7:
                            f396g[i3] = f396g[2];
                            f397h[i3] = f397h[2];
                            continue;
                            break;
                        case 8:
                            f396g[i3] = f396g[3];
                            f397h[i3] = f397h[3];
                            continue;
                            break;
                        default:
                            continue;
                            break;
                    }
                    f396g[i3] = f396g[0];
                    f397h[i3] = f397h[0];
                }
            }
        } catch (Exception e) {
            new StringBuffer().append("Load sprites error ").append(i2).append(": ").append(e).toString();
        }
    }

    static {
        byte[] bArr = new byte[20139];
        try {
            InputStream resourceAsStream = "".getClass().getResourceAsStream("/_bb");
            resourceAsStream.read(data);
            resourceAsStream.close();
        } catch (Exception e) {
        }
    }

    private void _z(byte[] bArr) {
        for (int i2 = 0; i2 < 256; i2++) {
            this._g[i2] = (byte) i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            i3 = (i3 + this._g[i4] + bArr[i4 % bArr.length]) & 255;
            byte b = this._g[i4];
            this._g[i4] = this._g[i3];
            this._g[i3] = b;
        }
        this._h = 0;
        this._i = 0;
    }

    private static final int _l(String str) {
        byte[] bytes = str.getBytes();
        int i2 = 147;
        try {
            int length = bytes.length;
            while (length > 0) {
                length--;
                i2 = (i2 * 147) ^ bytes[length];
            }
            return i2;
        } catch (Exception e) {
            return i2;
        }
    }

    public static long _n() {
        if (_s >= 1) {
            return System.currentTimeMillis();
        }
        return 0L;
    }

    public static InputStream _m(Class cls, String str) {
        if (_s < 1) {
            return null;
        }
        if (cls != null) {
            return cls.getResourceAsStream(str);
        }
        if (!str.startsWith("/")) {
            str = new StringBuffer().append("/").append(str).toString();
        }
        return "".getClass().getResourceAsStream(str);
    }

    private String _o(String str) {
        char[] cArr = new char[str.length()];
        str.getChars(0, str.length(), cArr, 0);
        int i2 = (char) 0;
        for (int i3 = 0; i3 < cArr.length; i3++) {
            int i4 = i2;
            i2++;
            cArr[i3] = (char) ((cArr[i3] - 1) ^ i4);
        }
        return new String(cArr);
    }

    private void _y(byte[] bArr, int i2, byte[] bArr2, int i3, int i4) {
        int i5 = this._h;
        int i6 = this._i;
        for (int i7 = 0; i7 < i4; i7++) {
            i5 = (i5 + 1) & 255;
            i6 = (i6 + this._g[i5]) & 255;
            byte b = this._g[i5];
            this._g[i5] = this._g[i6];
            this._g[i6] = b;
            bArr2[i3 + i7] = (byte) (bArr[i2 + i7] ^ this._g[(this._g[i5] + this._g[i6]) & 255]);
        }
        this._h = i5;
        this._i = i6;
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

    private static void _s(byte[] bArr, int i2, int i3) {
        bArr[i2] = (byte) (i3 >>> 24);
        bArr[i2 + 1] = (byte) (i3 >>> 16);
        bArr[i2 + 2] = (byte) (i3 >>> 8);
        bArr[i2 + 3] = (byte) i3;
    }

    private void _t(byte[] bArr, int i2) {
        int[] iArr = this._r;
        int i3 = 0;
        while (i3 < 16) {
            iArr[i3] = (bArr[i2] << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255);
            i3++;
            i2 += 4;
        }
        for (int i4 = 16; i4 < 80; i4++) {
            int i5 = ((iArr[i4 - 3] ^ iArr[i4 - 8]) ^ iArr[i4 - 14]) ^ iArr[i4 - 16];
            iArr[i4] = (i5 << 1) | (i5 >>> 31);
        }
        int i6 = this._j;
        int i7 = this._k;
        int i8 = this._l;
        int i9 = this._m;
        int i10 = this._n;
        int i11 = 0;
        while (i11 < 20) {
            int i12 = ((i6 << 5) | (i6 >>> 27)) + ((i7 & i8) | ((i7 ^ (-1)) & i9)) + i10 + iArr[i11] + 1518500249;
            i10 = i9;
            i9 = i8;
            i8 = (i7 << 30) | (i7 >>> 2);
            i7 = i6;
            i6 = i12;
            i11++;
        }
        while (i11 < 40) {
            int i13 = ((i6 << 5) | (i6 >>> 27)) + ((i7 ^ i8) ^ i9) + i10 + iArr[i11] + 1859775393;
            i10 = i9;
            i9 = i8;
            i8 = (i7 << 30) | (i7 >>> 2);
            i7 = i6;
            i6 = i13;
            i11++;
        }
        while (i11 < 60) {
            int i14 = (((((i6 << 5) | (i6 >>> 27)) + (((i7 & i8) | (i7 & i9)) | (i8 & i9))) + i10) + iArr[i11]) - 1894007588;
            i10 = i9;
            i9 = i8;
            i8 = (i7 << 30) | (i7 >>> 2);
            i7 = i6;
            i6 = i14;
            i11++;
        }
        while (i11 < 80) {
            int i15 = (((((i6 << 5) | (i6 >>> 27)) + ((i7 ^ i8) ^ i9)) + i10) + iArr[i11]) - 899497514;
            i10 = i9;
            i9 = i8;
            i8 = (i7 << 30) | (i7 >>> 2);
            i7 = i6;
            i6 = i15;
            i11++;
        }
        this._j += i6;
        this._k += i7;
        this._l += i8;
        this._m += i9;
        this._n += i10;
        this._o += 512;
    }

    private final void _u(byte[] bArr, int i2) {
        byte[] bArr2 = this._q;
        if (bArr2 != null) {
            int i3 = this._p;
            long j = this._o + ((long) (i3 << 3));
            int i4 = i3 + 1;
            bArr2[i3] = (byte) (-128);
            if (i4 > 56) {
                while (i4 < 64) {
                    int i5 = i4;
                    i4++;
                    bArr2[i5] = (byte) 0;
                }
                _t(bArr2, 0);
                i4 = 0;
            }
            while (i4 < 56) {
                int i6 = i4;
                i4++;
                bArr2[i6] = (byte) 0;
            }
            _s(bArr2, 56, (int) (j >> 32));
            _s(bArr2, 60, (int) j);
            _t(bArr2, 0);
            this._q = null;
            this._r = null;
        }
        _s(bArr, i2, this._j);
        _s(bArr, i2 + 4, this._k);
        _s(bArr, i2 + 8, this._l);
        _s(bArr, i2 + 12, this._m);
        _s(bArr, i2 + 16, this._n);
    }

    private final byte[] _v() {
        byte[] bArr = new byte[20];
        _u(bArr, 0);
        return bArr;
    }

    private final void _w(byte[] bArr, int i2, int i3) {
        int i4;
        if (this._p > 0 && i3 >= (i4 = 64 - this._p)) {
            System.arraycopy(bArr, i2, this._q, this._p, i4);
            _t(this._q, 0);
            this._p = 0;
            i2 += i4;
            i3 -= i4;
        }
        while (i3 >= 64) {
            _t(bArr, i2);
            i2 += 64;
            i3 -= 64;
        }
        System.arraycopy(bArr, i2, this._q, this._p, i3);
        this._p += i3;
    }

    public static Displayable _b() {
        Displayable current = (Display.getDisplay(_d).getCurrent() != null && _s >= 1) ? Display.getDisplay(_d).getCurrent() : null;
        return current;
    }

    private void _f() {
        _s++;
    }

    private static int _p(byte[] bArr, int i2) {
        return ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255);
    }

    private byte[] _q(byte[] bArr, byte[] bArr2) {
        int length = bArr2.length;
        if (length < 36 || bArr2[0] != this._f) {
            throw new IllegalArgumentException();
        }
        _x();
        _w(bArr2, 1, 7);
        _w(bArr, 0, bArr.length);
        _z(_v());
        byte[] bArr3 = new byte[length - 8];
        _y(bArr2, 8, bArr3, 0, length - 8);
        _x();
        _w(bArr2, 0, 8);
        _w(bArr3, 0, length - 28);
        byte[] bArr_v = _v();
        for (int i2 = 0; i2 < 20; i2++) {
            if (bArr_v[i2] != bArr3[(length - 28) + i2]) {
                throw new IllegalArgumentException();
            }
        }
        int i_p = _p(bArr3, 0);
        int i_p2 = _p(bArr3, 4);
        byte[] bArr4 = new byte[i_p];
        if (i_p2 != -1) {
            throw new IllegalArgumentException();
        }
        System.arraycopy(bArr3, 8, bArr4, 0, length - 36);
        return bArr4;
    }

    private byte[] _r() {
        try {
            byte[] bArr = new byte[16];
            System.arraycopy(_o("6717c5ab").getBytes(), 0, bArr, 0, 8);
            System.arraycopy(_o("61<gc>6f").getBytes(), 0, bArr, 8, 8);
            return _q(bArr, data);
        } catch (Exception e) {
            return null;
        }
    }

    private void _g() {
        try {
            data = _r();
            int i2 = 0;
            for (int i3 = 0; i3 < _BB.length; i3++) {
                _BB[i3] = new StringBuffer().append("").append(((data[i2] & 255) << 24) | ((data[i2 + 1] & 255) << 16) | ((data[i2 + 2] & 255) << 8) | (data[i2 + 3] & 255)).toString();
                i2 += 4;
            }
            this._e = Image.createImage(data, 80, data.length - 80);
            data = null;
            if (this._e == null) {
                _d.notifyDestroyed();
            }
        } catch (Exception e) {
            data = null;
            _d.notifyDestroyed();
        }
    }

    private static final void DrawEffect(Graphics graphics, String str, int i2, int i3) {
        graphics.setColor(0);
        graphics.drawString(str, i2, i3 - 1, 20);
        graphics.drawString(str, i2 - 1, i3, 20);
        graphics.drawString(str, i2 + 1, i3, 20);
        graphics.drawString(str, i2, i3 + 1, 20);
        graphics.setColor(16777215);
        graphics.drawString(str, i2, i3, 20);
    }

    public void _i() throws Exception {
        ((midlet) _d)._a_a();
        ((midlet) _d)._b_b();
    }

    private void _h() {
    }

    public bi(MIDlet mIDlet) {
        this._CC = 0;
        this._f = (byte) 2;
        this._g = new byte[256];
        this._a = 64;
        this._b = 2048L;
        _c = 0L;
        _d = mIDlet;
        _g();
        Display.getDisplay(_d).setCurrent(this);
    }

    public void _e() {
        new Thread(this).start();
    }

    public void paint(Graphics graphics) {
        if (_s < 1) {
            if (this._CC < 20) {
                _BB[this._CC] = _o(_BB[this._CC]);
                this._CC++;
            }
            graphics.setColor(0);
            graphics.fillRect(0, 0, getWidth(), getHeight());
            graphics.setColor(16777215);
            if (this._e != null) {
                graphics.drawImage(this._e, getWidth() / 2, getHeight() / 2, 3);
            }
        }
    }

    public static boolean _a0() {
        return _DD1 != ((long) _l(_BB[1])) - _c;
    }

    public static boolean _a1() {
        return _DD17 != ((long) _l(_BB[17])) - _c;
    }

    public static boolean _a2() {
        return _DD17 != ((long) _l(_BB[17])) - _c;
    }
}
