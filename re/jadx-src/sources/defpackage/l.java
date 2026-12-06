package defpackage;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.Vector;
import javax.bluetooth.LocalDevice;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:l.class */
public final class l implements j, Runnable {
    private int y;
    private int z;
    private int A;
    public static int[] a;
    public static int[] b;
    public static int[] c;
    private int B;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f621a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int f622a;
    private boolean f;
    private int D;
    private int F;
    private int G;
    private int K;
    private int M;
    private int N;
    public int d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static k f629a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static k f630b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static k f631c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static k f632d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static k f633e;
    private static k m;
    private static k n;
    private static k o;
    private static k p;
    private static k q;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static k f634f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static k f635g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static k f636h;
    private static k r;
    private static k s;
    public static k i;
    public static k j;
    public static k k;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Image f637a;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private static Image f638g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private static Image f639h;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static Image f640b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static Image f641c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static Image f642d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static Image f643e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static Image f644f;
    public static k l;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static int f645e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static int f646f;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public boolean f647c;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private boolean f648i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private boolean f649j;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static boolean f650d;
    private int O;
    private int P;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public int f651g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public int f652h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public int f653i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public int f654j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public int f655k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public int f656l;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    public int f657m;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public bo[] f658a;
    private int Q;
    private int R;
    private int S;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    public int f659n;
    private int T;
    private int U;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private boolean f661k;
    private int V;
    private int W;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Thread f662a;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    public int f663p;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    public int f664q;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    public int f665r;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private boolean f666l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bo f667a;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private boolean f668m;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private bo f669b;

    /* JADX INFO: renamed from: s, reason: collision with other field name */
    public int f670s;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bg f671a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public af f672a;
    private int X;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String[] f673a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public az f674a;
    private int Y;
    private int aa;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f678a;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    private boolean f679q;
    public static int t;
    public static int u;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    private boolean f680r;
    private int ab;
    private int ac;
    public int v;

    /* JADX INFO: renamed from: s, reason: collision with other field name */
    private boolean f681s;

    /* JADX INFO: renamed from: t, reason: collision with other field name */
    private boolean f682t;

    /* JADX INFO: renamed from: u, reason: collision with other field name */
    private boolean f683u;

    /* JADX INFO: renamed from: v, reason: collision with other field name */
    private boolean f684v;
    private int ad;
    private int ae;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Vector f685a;
    public int w;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String[] f686b;
    private static boolean e = true;
    private static int C = -1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final int[][] f624a = {new int[]{24, 4}, new int[]{28, 14}, new int[]{24, 24}, new int[]{14, 28}, new int[]{4, 24}, new int[]{0, 14}, new int[]{4, 4}};

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static String[] f687c = {"b", "d", "f", "g", "h", "k", "l", "m", "n", "p", "s", "t", "v", "z"};

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static String[] f688d = {"a", "e", "i", "o", "u"};

    /* JADX INFO: renamed from: w, reason: collision with other field name */
    private static boolean f689w = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static String f690b = "";
    private int x = -1;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f623b = 0;
    private boolean g = true;
    private int E = 3;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f625c = -1;
    private int H = 0;
    private int I = -1;
    private int J = -1;
    private int L = 0;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f626b = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ap f627a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private m f628a = null;
    private boolean h = false;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    public int f660o = -1;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private boolean f675n = false;
    private int Z = 0;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    private boolean f676o = false;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    private boolean f677p = false;
    private int af = 0;

    private void r() {
        try {
            f633e = be.a("menu/loading_game.png", 34, 34);
            m = be.a("menu/loading_wait.png", 34, 34);
            n = be.a("menu/loading_error.png", 34, 34);
            s = be.a("menu/pages.png", 10, 10);
            f631c = be.a("menu/signs.png", 18, 18);
            k = be.a("menu/menu_cursor.png", 14, 26);
            l = be.a("menu/skills_shevron.png", 11, 10);
            f638g = Image.createImage("/menu/transparent.png");
            f636h = be.a("char_arrows.png", 20, 20);
            r = be.a("menu/small_arrows.png", 5, 5);
            f639h = Image.createImage("/menu/line.png");
            f637a = Image.createImage("/menu/fragswin.png");
            try {
                Image imageCreateImage = Image.createImage("/menu/weapons.png");
                i = new k(imageCreateImage, 44, 44);
                int width = imageCreateImage.getWidth();
                int height = imageCreateImage.getHeight();
                int[] iArr = new int[width * height];
                imageCreateImage.getRGB(iArr, 0, width, 0, 0, width, height);
                for (int i2 = 0; i2 < width * height; i2++) {
                    int i3 = iArr[i2];
                    int i4 = ((-16777216) & i3) >> 24;
                    int i5 = ((((16711680 & i3) >> 16) + ((65280 & i3) >> 8)) + (255 & i3)) / 3;
                    int i6 = (i5 * i5) / 255;
                    if (i4 < 0) {
                        i4 += 256;
                    }
                    iArr[i2] = i6 + (i6 << 8) + (i6 << 16) + (i4 << 24);
                }
                j = new k(Image.createRGBImage(iArr, width, height, true), 44, 44);
            } catch (Exception unused) {
            }
            o = be.a("menu/status.png", 22, 22);
            p = be.a("menu/status_bt1.png", 34, 34);
            q = be.a("menu/status_bt2.png", 6, 6);
            f634f = be.a("menu/big_icons.png", 74, 74);
            f642d = Image.createImage("/menu/icon_tw.png");
            f635g = be.a("menu/phone.png", 22, 30);
            try {
                Image imageCreateImage2 = Image.createImage("/menu/icons.png");
                f629a = new k(imageCreateImage2, 34, 34);
                int width2 = imageCreateImage2.getWidth();
                int height2 = imageCreateImage2.getHeight();
                int[] iArr2 = new int[width2 * height2];
                imageCreateImage2.getRGB(iArr2, 0, width2, 0, 0, width2, height2);
                for (int i7 = 0; i7 < width2 * height2; i7++) {
                    int i8 = iArr2[i7];
                    int i9 = ((-16777216) & i8) >> 24;
                    int i10 = ((((16711680 & i8) >> 16) + ((65280 & i8) >> 8)) + (255 & i8)) / 3;
                    int i11 = (i10 * i10) / 255;
                    int i12 = (i11 * 6) / 5;
                    int i13 = i12;
                    if (i12 > 255) {
                        i13 = 255;
                    }
                    int i14 = (i11 << 1) / 3;
                    int i15 = (i13 << 1) / 3;
                    int i16 = (i11 << 1) / 3;
                    if (i9 < 0) {
                        i9 += 256;
                    }
                    iArr2[i7] = i16 + (i15 << 8) + (i14 << 16) + (((i9 * 7) / 10) << 24);
                }
                f630b = new k(Image.createRGBImage(iArr2, width2, height2, true), 34, 34);
            } catch (Exception unused2) {
            }
            f643e = Image.createImage("/menu/menu_icons.png");
            f641c = Image.createImage("/menu/inf.png");
            f644f = Image.createImage("/menu/menu_arrows.png");
            f645e = f637a.getWidth() / 3;
            f646f = f637a.getHeight() / 3;
            this.f651g = f643e.getWidth() / 10;
            this.f652h = f643e.getHeight();
            this.f653i = (this.f651g - 34) / 2;
            this.f654j = (this.f652h - 34) / 2;
            if (i != null) {
                this.f655k = (this.f651g - i.c) / 2;
                this.f656l = (this.f652h - i.d) / 2;
            }
            this.f663p = f644f.getWidth() / 4;
            this.f664q = f644f.getHeight();
        } catch (Exception unused3) {
        }
    }

    public final void b() throws IOException, ClassNotFoundException {
        this.O = be.f272c / 6;
        this.P = be.f273d / 6;
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(bi._m(getClass(), "/info.txt"));
            dataInputStream = dataInputStream2;
            byte[] bArr = new byte[dataInputStream2.available()];
            dataInputStream.read(bArr);
            String[] strArrA = m.a(new String(bArr, "UTF-8"), ";".charAt(0));
            be.f260b = strArrA[0];
            be.c = strArrA[3];
            be.f261a = Long.parseLong(strArrA[4]);
            be.d = strArrA[5];
        } catch (Exception e2) {
            new StringBuffer().append("load info err ").append(e2).toString();
        }
        if (bi._n() - (be.f280b > be.f261a ? be.f280b : be.f261a) > 444516352) {
            be.f279f = true;
        }
        try {
            dataInputStream.close();
        } catch (Exception unused) {
        }
        bt.a();
        x();
        y();
        be.f();
        be.b = false;
        this.f678a = new StringBuffer().append("Cracked by xxjalyy\n\nwap.91soyo.com\n\nPipyakas\n").append(be.f271a.c).append("version ").append(be.f259a).append("\n").append(be.f260b).append("\n\n").append(be.f271a.a).append("feedback@pipyaki.ru\npipyaki.ru\n\n(c) 2010\nDaSuppaStudios Ltd.").toString();
        r();
        bf.a(this);
        this.X = -1;
        g();
        this.f670s = 1;
        aw awVar = new aw("settings", true);
        try {
            be.f281e = awVar.m22a("rk");
        } catch (Exception unused2) {
            be.f281e = "";
        }
        if (be.f281e == null) {
            be.f281e = "";
        }
        String str = be.f282f;
        String string = "";
        String string2 = "";
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (i2 % 2 == 0) {
                string = new StringBuffer().append(string).append(9 - Integer.parseInt(str.substring(i2, i2 + 1))).toString();
            }
        }
        for (int i3 = 0; i3 < string.length(); i3++) {
            string2 = new StringBuffer().append(string2).append(9 - Integer.parseInt(string.substring((string.length() - 1) - i3, string.length() - i3))).toString();
        }
        String strM132a = m132a(string2);
        String string3 = "";
        for (int i4 = 0; i4 < be.f281e.length(); i4++) {
            if (be.f281e.charAt(i4) != ' ') {
                string3 = new StringBuffer().append(string3).append(be.f281e.charAt(i4)).toString();
            }
        }
        if (strM132a.equals(string3)) {
            this.g = false;
        } else {
            this.g = true;
        }
        try {
            awVar.b();
        } catch (Exception unused3) {
        }
        this.f658a = new bo[50];
        if (bt.f576a == -1) {
            this.f661k = true;
            c();
        } else if (bt.f576a == -2) {
            F();
        } else {
            be.Q = bt.f576a;
            this.f661k = true;
            c();
        }
        be.f265d = false;
    }

    private void s() {
        this.V = (this.Q - this.S) * 5;
        this.W = (this.R - this.f659n) * 5;
    }

    public final void c() throws ClassNotFoundException {
        try {
            Class<?> cls = ("javax.bluetooth.LocalDevice".equals("XMessage") || "javax.bluetooth.LocalDevice".equals("XConnection")) ? null : Class.forName("javax.bluetooth.LocalDevice");
            LocalDevice.getLocalDevice().getFriendlyName();
        } catch (Throwable unused) {
            f650d = true;
        }
        g(0);
        this.f665r = 0;
        this.f666l = false;
        this.f668m = false;
        this.f647c = false;
        this.w = -1;
        this.f658a[0] = new bo(0, this, -1, -1);
        int i2 = 3;
        this.f658a[1] = new bo(1, this, 1, 0);
        this.f658a[2] = new bo(2, this, 3, 0);
        if (be.f293d > 0) {
            this.f658a[3] = new bo(3, this, 17, 1);
            i2 = 3 + 1;
        }
        this.L = -1;
        if (this.g) {
            this.f658a[i2] = new bo(i2, this, 14, 0);
            this.L = i2;
            i2++;
        }
        int i3 = i2;
        this.f658a[i2] = new bo(i2, this, 9, 0);
        int i4 = i2 + 1;
        this.f658a[i4] = new bo(i4, this, 38, 0);
        int i5 = i4 + 1;
        this.f658a[i5] = new bo(i5, this, 10, i3);
        int i6 = i5 + 1;
        this.f658a[i6] = new bo(i6, this, 24, i3);
        int i7 = i6 + 1;
        this.f658a[i7] = new bo(i7, this, 11, i3);
        int i8 = i7 + 1;
        this.f658a[i8] = new bo(i8, this, 18, i3);
        int i9 = i8 + 1;
        this.f658a[i9] = new bo(i9, this, 26, 2);
        int i10 = i9 + 1;
        this.z = i10;
        this.f658a[i10] = new bo(i10, this, 5, 2);
        int i11 = i10 + 1;
        this.B = i11;
        this.f658a[i11] = new bo(i11, this, 64, 2);
        int i12 = i11 + 1;
        this.f658a[i12] = new bo(i12, this, 33, 2);
        int i13 = i12 + 1;
        this.f658a[i13] = new bo(i13, this, 35, i4);
        int i14 = i13 + 1;
        this.f658a[i14] = new bo(i14, this, 13, i4);
        int i15 = i14 + 1;
        this.f658a[i15] = new bo(i15, this, 29, i9);
        int i16 = i15 + 1;
        this.f658a[i16] = new bo(i16, this, 28, i9);
        int i17 = i16 + 1;
        this.f658a[i17] = new bo(i17, this, 56, i9);
        int i18 = i17 + 1;
        this.d = i18;
        this.f658a[i18] = new bo(i18, this, 15, i4);
        int i19 = i18 + 1;
        this.f658a[i19] = new bo(i19, this, 16, 0);
        int i20 = i19 + 1;
        if (q.b) {
            this.f658a[i20] = new bo(i20, this, 60, i3);
            i20++;
        }
        this.f658a[i20] = new bo(i20, this, 47, i3);
        int i21 = i20 + 1;
        this.f658a[i21] = new bo(i21, this, 43, i3);
        int i22 = i21 + 1;
        this.f658a[i22] = new bo(i22, this, 37, i3);
        int i23 = i22 + 1;
        this.f658a[i23] = new bo(i23, this, 25, i3);
        int i24 = i23 + 1;
        if (be.d.indexOf("NOF") == -1 && !be.c.equals("")) {
            this.f658a[i24] = new bo(i24, this, 55, i4);
            i24++;
        }
        this.y = i24;
        this.f658a[i24] = new bo(i24, this, 4, i9);
        this.f658a[i24 + 1] = new bo(i24 + 1, this, 58, 2);
        this.f658a[i24 + 2] = new bo(i24 + 2, this, 27, i17);
        this.f658a[i24 + 3] = new bo(i24 + 3, this, 57, i17);
        this.f658a[i24 + 4] = new bo(i24 + 4, this, 59, i17);
        this.f658a[i24 + 5] = new bo(i24 + 5, this, 30, i17);
        this.f657m = (i24 + 6) - 1;
        this.f660o = -1;
        this.T = 0;
        this.U = 0;
        for (int i25 = 0; i25 <= this.f657m; i25++) {
            b(i25, true);
        }
        if (this.f670s > 0) {
            b(this.f670s);
        }
        s();
    }

    private void b(int i2, boolean z) {
        if (this.f658a[i2].i >= 0 && z) {
            this.f658a[i2].k = this.f658a[this.f658a[i2].i].k + 1;
        }
        if (this.f658a[i2].k == 0 || this.f658a[i2].i < 0) {
            this.f658a[i2].f487a = 0;
            this.f658a[i2].b = 0;
            return;
        }
        if (this.f658a[i2].k % 2 == 1) {
            this.f658a[i2].f487a = this.f658a[this.f658a[i2].i].f487a;
            if (this.f658a[this.f658a[i2].i].l == 0) {
                this.f658a[this.f658a[i2].i].l = (this.f658a[this.f658a[i2].i].m101c() / 2) + 8;
            }
            this.f658a[i2].b = this.f658a[this.f658a[i2].i].b + this.f658a[this.f658a[i2].i].l + (this.f658a[i2].m101c() / 2);
            this.f658a[this.f658a[i2].i].j++;
            this.f658a[this.f658a[i2].i].l += this.f658a[i2].m101c() - 4;
            return;
        }
        this.f658a[i2].b = this.f658a[this.f658a[i2].i].b;
        if (this.f658a[this.f658a[i2].i].l == 0) {
            this.f658a[this.f658a[i2].i].l = (this.f658a[this.f658a[i2].i].a() / 2) + 8;
        }
        this.f658a[i2].f487a = this.f658a[this.f658a[i2].i].f487a + this.f658a[this.f658a[i2].i].l + (this.f658a[i2].a() / 2);
        this.f658a[this.f658a[i2].i].j++;
        this.f658a[this.f658a[i2].i].l += this.f658a[i2].a() - 4;
    }

    public final void a(Graphics graphics) {
        int i2;
        if (be.f265d) {
            be.f309p = true;
            w.a(graphics);
            return;
        }
        if (this.f665r == 34) {
            be.f269a.a(graphics);
            int i3 = this.R;
            int i4 = 1;
            while (i4 <= this.U) {
                int i5 = this.Q;
                int i6 = 1;
                while (i6 <= this.T) {
                    int i7 = i6 == 1 ? 0 : i6 == this.T ? f645e << 1 : f645e;
                    int i8 = i4 == 1 ? 0 : i4 == this.U ? f646f << 1 : f646f;
                    graphics.drawRegion(f637a, i7, i8, f645e, f646f, 0, i5, i3, 0);
                    if (i6 == this.T && i4 == this.U) {
                        bi.f400f = this.Q;
                        bi.f401g = this.R;
                        bi.f402h = i5 - f645e;
                        bi.f403i = (i3 - i8) - f646f;
                    }
                    i5 += f645e;
                    i6++;
                }
                i3 += f646f;
                i4++;
            }
            if (this.f660o != -1) {
                if (this.f658a[this.f660o].e > 0 || this.f658a[this.f660o].e == -1) {
                    i.a = 2;
                } else {
                    i.a = 3;
                }
                i.a((this.F + this.Q) - this.S, (this.G + this.R) - this.f659n);
                i.a(graphics);
            }
            for (int i9 = 1; i9 <= this.f657m; i9++) {
                if (i9 >= (this.D * 9) + 1 && i9 <= (this.D * 9) + 9 && this.f658a[i9].m104b()) {
                    this.f658a[i9].a(graphics, this.Q - this.S, this.R - this.f659n);
                }
            }
            int i10 = this.Q + (((((this.T * f645e) - (s.c * this.E)) - this.E) + 1) / 2);
            int i11 = ((this.R + (this.U * f646f)) - s.d) - 10;
            int i12 = i11;
            if (i11 + s.d + 1 > be.f273d) {
                i12 = (be.f273d - s.d) - 1;
            }
            int i13 = 0;
            while (i13 < this.E) {
                s.a = i13 == this.D ? 0 : 1;
                s.a(i10, i12);
                s.a(graphics);
                i10 += s.c + 1;
                i13++;
            }
            return;
        }
        graphics.setColor(0);
        graphics.fillRect(0, 0, be.f272c, be.f273d);
        if (this.f661k) {
            graphics.drawImage(f640b, (be.f272c - f640b.getWidth()) / 2, (be.f273d - f640b.getHeight()) / 2, 0);
        } else {
            graphics.drawImage(f640b, (this.V / 10) + ((be.f272c - f640b.getWidth()) / 2), (this.W / 10) + ((be.f273d - f640b.getHeight()) / 2), 0);
        }
        if (this.f665r == 33 || this.f665r == 53 || (this.f665r == 55 && this.f627a == null)) {
            bf.a.a(graphics, this.Q, this.R);
            bf.a(graphics);
            return;
        }
        if (this.f665r == 15) {
            this.aa = be.f271a.a(graphics, this.f678a, be.f272c / 2, this.Y, be.f272c - 4, 2);
            if (this.aa < 0) {
                this.Y = be.f273d - 1;
                return;
            }
            return;
        }
        if (this.f660o != -1) {
            if (be.f309p) {
                be.f309p = false;
            }
            for (int i14 = 1; i14 <= this.f657m; i14++) {
                if (this.f658a[i14].m104b()) {
                    this.f658a[i14].a(graphics, this.Q, this.R);
                }
            }
        }
        if (this.f666l) {
            this.f667a.a(graphics, 0, 0);
        }
        if (this.f668m) {
            this.f669b.a(graphics, 0, 0);
        }
        int i15 = -1;
        if ((this.f665r == 5 || this.f665r == 8) && this.f671a != null) {
            if (!this.f671a.f322a) {
                switch (this.f671a.a) {
                    case 1:
                        i15 = 0;
                        break;
                    case 3:
                    case 4:
                        i15 = 1;
                        break;
                    case 5:
                        i15 = 2;
                        break;
                }
            }
        } else if (this.f665r != 4 || this.f672a == null) {
            if (this.f665r == 13 && this.X == -1) {
                i15 = 4;
            } else if (this.f665r == 14 && this.X == -1 && this.f628a != null) {
                i15 = 4;
            } else if ((this.f665r == 52 || (this.f665r == 55 && this.f627a != null)) && this.X == -1) {
                i15 = 6;
            } else if (this.f665r == 70) {
                a(graphics, 1, "Old version! Please update (menu or wap.pipyaki.ru)", true);
            } else if (this.f665r == 71) {
                a(graphics, 1, "Server is old! Please update it (menu or wap.pipyaki.ru)", true);
            } else if (this.f665r == 32) {
                a(graphics, 0, bt.b(24), be.f284h);
            } else if (this.f665r == 25) {
                a(graphics, 0, bt.b(37), true);
            } else if (this.f665r == 63) {
                a(graphics, 4, bt.b(20), be.f284h);
            } else if (this.f665r == 46) {
                a(graphics, 3, bt.b(22), be.f284h);
            } else if (this.f665r == 45) {
                if (this.ad == 2) {
                    a(graphics, 1, bt.b(23), be.f284h);
                } else {
                    a(graphics, 3, bt.b(21), be.f284h);
                }
            } else if (this.f665r == 42 && this.w == 7) {
                i15 = 10;
            }
        } else if (!this.f672a.b) {
            int i16 = -1;
            this.J++;
            if (this.J > 4) {
                this.J = 0;
            }
            int i17 = this.J;
            switch (this.f672a.a) {
                case 0:
                case 1:
                    int iMo6a = this.f672a.mo6a();
                    i16 = iMo6a;
                    if (iMo6a > 7) {
                        i16 = 7;
                    }
                    break;
                case 3:
                case 4:
                    int iMo6a2 = this.f672a.mo6a();
                    i16 = iMo6a2;
                    if (iMo6a2 > 7) {
                        i16 = 7;
                    }
                    break;
            }
            if (i16 != -1) {
                int i18 = (be.f272c - p.c) - 12;
                p.a = i16;
                p.a(i18, 12);
                p.a(graphics);
                if (i16 != 7) {
                    q.a = i17;
                    q.a(i18 + f624a[i16][0], 12 + f624a[i16][1]);
                    q.a(graphics);
                }
            }
            if (be.f284h && this.f672a.a == 1) {
                if (bt.f575a) {
                    graphics.setColor(255, 255, 255);
                    a.m3a(graphics, new StringBuffer().append(bt.b(15)).append("\n").append(bt.b(16)).append(" ").append(this.f672a.mo6a()).toString(), 6, 22 + f632d.d, be.f272c - 12, 0);
                } else {
                    be.f271a.a(graphics, new StringBuffer().append(bt.b(15)).append("\n").append(bt.b(16)).append(" ").append(this.f672a.mo6a()).toString(), 6, 22 + f632d.d, be.f272c - 12, 0);
                }
            }
        }
        if (i15 != -1) {
            this.J++;
            if (this.J > 11) {
                this.J = 0;
            }
            if (i15 == 2) {
                m.a = this.J;
                m.a((be.f272c - m.c) - 12, 12);
                m.a(graphics);
            } else {
                f632d.a = this.J;
                f632d.a((be.f272c - f632d.c) - 12, 12);
                f632d.a(graphics);
            }
            if (i15 != 10) {
                o.a = i15;
                o.a(((be.f272c - f632d.c) - 12) + ((f632d.c - o.c) / 2), 12 + ((f632d.d - o.d) / 2));
                o.a(graphics);
            }
            if (be.f284h && this.f665r == 5 && this.f671a != null && !this.f671a.f322a && this.f671a.a == 1 && this.f671a.mo62a() == 0) {
                if (bt.f575a) {
                    graphics.setColor(255, 255, 255);
                    a.m3a(graphics, bt.b(17), be.f272c / 2, 22 + f632d.d, be.f272c - 12, 2);
                } else {
                    be.f271a.a(graphics, bt.b(17), be.f272c / 2, 22 + f632d.d, be.f272c - 12, 2);
                }
            }
        }
        if (this.X != -1) {
            if (this.X == 0 || this.X == 1 || this.X == 2 || this.X == 3 || this.X == 4 || this.X == 5) {
                i2 = 3;
            } else if (this.X == 6 || this.X == 7) {
                i2 = 5;
            } else if (this.X == 9) {
                i2 = 9;
            } else if (this.X == 12) {
                i2 = 7;
            } else {
                i2 = this.X == 10 ? 8 : 10;
            }
            this.J++;
            if (this.J > 11) {
                this.J = 0;
            }
            n.a = this.J;
            n.a((be.f272c - n.c) - 12, 12);
            n.a(graphics);
            o.a = i2;
            o.a(((be.f272c - f632d.c) - 12) + ((f632d.c - o.c) / 2), 12 + ((f632d.d - o.d) / 2));
            o.a(graphics);
        }
        if (m133a()) {
            r.a = 0;
            r.a(be.f272c - 6, 1);
            r.a(graphics);
            r.a = 1;
            r.a(be.f272c - 6, be.f273d - 6);
            r.a(graphics);
        }
        if (this.f660o > 0) {
            if (this.f665r != 42 || this.w != 0) {
                if (be.f284h) {
                    String strM110b = this.f658a[this.f660o].m110b();
                    if (strM110b.equals("") || strM110b.equals("_")) {
                        return;
                    }
                    if (bt.f575a) {
                    }
                    int height = be.f274a.getHeight();
                    a(graphics, 0, height + 8);
                    graphics.setColor(255, 255, 255);
                    graphics.drawString(strM110b, be.f272c / 2, (be.f273d - height) - 2, 17);
                    return;
                }
                return;
            }
            String string = new StringBuffer().append("^40~").append(m135a()).toString();
            boolean z = bt.f575a;
            int width = f639h.getWidth() / 3;
            int iB = bt.f575a ? a.b(string, width) : be.f271a.a(string, width);
            a(graphics, width, be.f271a.m1a() + 8);
            a.b(graphics, string, 4, (be.f273d - iB) - 2, 0);
            if (this.M > 0) {
                be.f271a.a(graphics, new StringBuffer().append(bq.a(0)).append(be.f271a.c).append("+").append(this.M).toString(), 4, ((be.f273d - be.f271a.m1a()) - 2) - this.N, -1, 0);
            }
            String string2 = "";
            if (this.f658a[this.f660o].m102a()) {
                if (this.f658a[this.f660o].h == 42) {
                    if (this.f660o < (14 + t) - 1) {
                        int i19 = (this.f660o - t) + 1;
                        string2 = be.f272c > 132 ? new StringBuffer().append(bq.a[i19]).append(bq.a(i19)).append(" = ").append(bq.c[i19]).append(bq.a(0)).toString() : new StringBuffer().append(bq.c[i19]).append(bq.a(0)).toString();
                    } else {
                        int i20 = ((this.f660o - t) - 14) + 1;
                        string2 = be.f272c > 132 ? new StringBuffer().append(bq.b[i20]).append(bq.b(i20)).append(" = ").append(bq.d[i20]).append(bq.a(0)).toString() : new StringBuffer().append(bq.d[i20]).append(bq.a(0)).toString();
                    }
                } else if (this.f658a[this.f660o].h == 36) {
                    string2 = new StringBuffer().append(100).append(bq.a(0)).toString();
                }
            }
            if (this.f658a[this.f660o].h == 39) {
                string2 = new StringBuffer().append("+").append(bq.a(0)).toString();
            }
            if (string2.equals("")) {
                return;
            }
            be.f271a.a(graphics, string2, be.f272c - 4, (be.f273d - be.f271a.m1a()) - 2, -1, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:167:0x0453  */
    public final void d() {
        int iM1a;
        if (be.f265d) {
            return;
        }
        if (this.f665r == 33 || this.f665r == 53 || (this.f665r == 55 && this.f627a == null)) {
            bf.a.m103a();
            bf.a();
        } else if (this.f665r == 15) {
            if (!this.f675n) {
                this.Y--;
                return;
            }
            if (this.aa < be.f273d) {
                iM1a = (be.f273d - this.aa) / 2;
            } else {
                if (!this.f677p || this.Z >= 0) {
                    if (!this.f676o || this.Z <= 0) {
                        this.Z = (this.Z << 1) / 3;
                        if (this.Z == 0) {
                            if (this.f677p) {
                                this.Z = -1;
                            } else if (this.f676o) {
                                this.Z = 1;
                            }
                        }
                    } else if (this.Z < 20) {
                        this.Z = ((this.Z * 3) / 2) + 1;
                    }
                } else if (this.Z > -20) {
                    this.Z = ((this.Z * 3) / 2) - 1;
                }
                this.Y += this.Z;
                if (this.Y + this.aa < be.f273d - be.f271a.m1a()) {
                    iM1a = (be.f273d - be.f271a.m1a()) - this.aa;
                } else if (this.Y > be.f271a.m1a()) {
                    iM1a = be.f271a.m1a();
                } else {
                    iM1a = this.Y;
                    this.f679q = true;
                }
            }
            if (this.f679q) {
                this.Y = iM1a;
                return;
            } else {
                this.Y = (iM1a + this.Y) / 2;
                return;
            }
        }
        int i2 = this.Q;
        int i3 = this.R;
        if (this.Q != this.S) {
            int i4 = (this.S - this.Q) / 4;
            int i5 = i4;
            if (i4 == 0) {
                i5 = this.Q > this.S ? -1 : 1;
            }
            this.Q += i5;
        }
        if (this.R != this.f659n) {
            int i6 = (this.f659n - this.R) / 4;
            int i7 = i6;
            if (i6 == 0) {
                i7 = this.R > this.f659n ? -1 : 1;
            }
            this.R += i7;
        }
        this.V += (this.Q - i2) * 5;
        this.W += (this.R - i3) * 5;
        if (this.f660o != -1) {
            for (int i8 = 1; i8 <= this.f657m; i8++) {
                if (this.f658a[i8].m104b()) {
                    this.f658a[i8].m103a();
                }
            }
        }
        if (this.f666l) {
            this.f667a.m103a();
        }
        if (this.f668m) {
            this.f669b.m103a();
        }
        if (m133a() && this.Q == this.S && this.R == this.f659n) {
            if (!this.f677p || this.Z >= 0) {
                if (!this.f676o || this.Z <= 0) {
                    this.Z = (this.Z << 1) / 3;
                    if (this.Z == 0) {
                        if (this.f677p) {
                            this.Z = -1;
                        } else if (this.f676o) {
                            this.Z = 1;
                        }
                    }
                } else if (this.Z < 20) {
                    this.Z = ((this.Z * 3) / 2) + 1;
                }
            } else if (this.Z > -20) {
                this.Z = ((this.Z * 3) / 2) - 1;
            }
            this.f659n += this.Z;
            if (this.f659n > 0) {
                this.f659n = 0;
            }
            if (this.f659n < be.f273d - m134c()) {
                this.f659n = be.f273d - m134c();
            }
            this.R = this.f659n;
            if (this.Z < 0) {
                if (this.f660o != 3 && (this.f658a[3].m107e() + this.R) - (this.f658a[3].b() / 2) < be.f273d) {
                    this.f660o = 3;
                }
            } else if (this.Z > 0 && this.f660o != 2) {
                this.Z = 0;
                this.f677p = false;
                this.f676o = false;
                this.f660o = 2;
            }
        }
        if (this.f665r == 13) {
            if (this.f628a != null && this.f628a.f692a) {
                String str = this.f628a.f691a;
                this.f628a = null;
                this.f666l = false;
                if (str == null) {
                    mo126a(7);
                } else {
                    be.f280b = bi._n();
                    if (str.equals("no")) {
                        be.f279f = false;
                        k();
                        this.f665r = 0;
                        mo126a(8);
                    } else {
                        be.f279f = true;
                        k();
                        a(str, true);
                    }
                }
            }
        } else if (this.f665r == 14) {
            if (this.f628a != null && this.f628a.f692a) {
                if (this.f628a.f691a == null) {
                    A();
                } else {
                    String str2 = this.f628a.f691a;
                    this.f628a = null;
                    this.ae = 0;
                    if (str2 != null) {
                        try {
                            String str3 = new String(str2.getBytes(), "UTF-8");
                            if (!b(str3) || !m130a(str3)) {
                                A();
                            }
                        } catch (Exception unused) {
                        }
                    } else {
                        A();
                    }
                }
            }
        } else if (this.f665r != 52 || this.f627a == null) {
            if (this.f665r != 55 || this.f627a == null) {
                if (this.f665r == 34 && this.f660o != -1) {
                    int iD = (this.f658a[this.f660o].d() - this.F) / 2;
                    int iM107e = (this.f658a[this.f660o].m107e() - this.G) / 2;
                    if (iD == 0) {
                        this.F = this.f658a[this.f660o].d();
                    } else {
                        this.F += iD;
                    }
                    if (iM107e == 0) {
                        this.G = this.f658a[this.f660o].m107e();
                    } else {
                        this.G += iM107e;
                    }
                }
            } else if (this.f627a.f51a != 0) {
                this.f665r = 0;
                b(this.f660o);
                if (this.f627a.f51a == 1) {
                    mo126a(12);
                }
                this.f627a = null;
            }
        } else if (this.f627a.f51a == 2) {
            if (this.f) {
                this.w = 7;
            } else {
                this.w = 3;
            }
            C();
        } else if (this.f627a.f51a == 1) {
            if (this.f) {
                this.f665r = 42;
            } else {
                this.f665r = 0;
            }
            this.f627a = null;
            mo126a(12);
        }
        if (this.f665r != 34 && this.H > 0) {
            this.H--;
            if (this.H <= 0) {
                this.H = 4;
                c(this.I, false);
            }
        }
        if (this.f665r != 42 || this.M <= 0) {
            return;
        }
        this.N++;
        if (this.N > 40) {
            this.M = 0;
        }
    }

    private void c(int i2, boolean z) {
        if (this.f660o == -1 || i2 == -1) {
            return;
        }
        this.X = -1;
        if (this.f658a[this.f660o].m105c()) {
            if (this.f658a[this.f660o].k % 2 == 1) {
                if (i2 == 1) {
                    this.f658a[this.f660o].a(-1, false);
                    return;
                } else if (i2 == 3) {
                    this.f658a[this.f660o].a(1, false);
                    return;
                }
            } else if (i2 == 2) {
                this.f658a[this.f660o].a(1, false);
                return;
            } else if (i2 == 0) {
                this.f658a[this.f660o].a(-1, false);
                return;
            }
        }
        if (this.f661k) {
            b(this.f660o);
        }
        if (this.f665r == 34) {
            be.f275a.a(be.f276e, 1);
            a((int) be.f277a[i2], (int) be.f278b[i2]);
            return;
        }
        if (i2 == 2) {
            a(-1, 1, z, this.f660o);
            return;
        }
        if (i2 == 0) {
            a(1, 1, z, this.f660o);
        } else if (i2 == 1) {
            a(-1, 0, z, this.f660o);
        } else if (i2 == 3) {
            a(1, 0, z, this.f660o);
        }
    }

    private void a(int i2, int i3) {
        int i4 = 1 + (this.D * 9);
        int i5 = ((this.f660o - i4) % 3) + i2;
        int i6 = ((this.f660o - i4) / 3) + i3;
        if (i5 >= 3) {
            i5 = 0;
        }
        if (i6 >= 3) {
            i6 = 0;
        }
        if (i5 < 0) {
            i5 = 2;
        }
        if (i6 < 0) {
            i6 = 2;
        }
        int i7 = (i6 * 3) + i5 + i4;
        if (i7 <= 0 || i7 > this.f657m) {
            return;
        }
        if (this.f658a[i7].m104b()) {
            b(i7);
        } else {
            this.f660o = i7;
            a(i2, i3);
        }
    }

    private void a(int i2, int i3, boolean z, int i4) {
        int iC;
        while (true) {
            this.f661k = false;
            if (this.f658a[i4].k % 2 == i3) {
                iC = i4;
                do {
                    iC += i2;
                    if (this.f658a[this.f658a[i4].i].k == 0) {
                        if (iC <= 0) {
                            if (!z) {
                                return;
                            } else {
                                iC = this.f657m;
                            }
                        } else if (iC > this.f657m) {
                            if (!z) {
                                return;
                            } else {
                                iC = 1;
                            }
                        }
                    } else if (iC <= 0 || iC > this.f657m) {
                        if (this.f658a[i4].i != 0) {
                            if (z || iC <= this.f657m) {
                                this.D();
                                iC = this.f658a[i4].i;
                                break;
                            }
                            return;
                        }
                        if (z) {
                            if (i2 <= 0) {
                                iC = this.d(this.f658a[i4].i);
                                break;
                            } else {
                                iC = this.c(this.f658a[i4].i);
                                break;
                            }
                        }
                        return;
                    }
                } while (this.f658a[iC].i != this.f658a[i4].i);
            } else {
                if (!z) {
                    return;
                }
                if (this.f658a[i4].j != 0) {
                    iC = i2 > 0 ? this.c(i4) : this.d(i4);
                } else if (i2 < 0) {
                    iC = this.f658a[i4].i <= 0 ? this.c(0) : this.f658a[i4].i;
                } else if (this.f658a[i4].i < 0) {
                    return;
                } else {
                    iC = this.d(this.f658a[i4].i);
                }
            }
            if (!this.f658a[iC].m109d() && this.f658a[iC].h != 54 && this.f658a[iC].m104b()) {
                be.f275a.a(be.f276e, 1);
                this.b(iC);
                return;
            } else {
                i4 = iC;
                z = z;
                i3 = i3;
                i2 = i2;
                this = this;
            }
        }
    }

    private void i(int i2) {
        if (bi._a1()) {
            return;
        }
        this.f658a[i2].a(this.f658a[i2].f487a);
        this.f658a[i2].b(this.f658a[i2].b);
        if (this.f658a[i2].k != 0) {
            if (this.f658a[i2].k % 2 == 1) {
                this.f658a[i2].b(this.f658a[this.f658a[i2].i].b + this.f658a[this.f658a[i2].i].m101c() + 8);
            } else {
                this.f658a[i2].a(this.f658a[this.f658a[i2].i].f487a + this.f658a[this.f658a[i2].i].a() + 8);
            }
        }
    }

    public final void b(int i2) {
        if (i2 == -1) {
            this.f660o = i2;
            return;
        }
        if (this.f665r == 34) {
            this.f660o = i2;
            return;
        }
        boolean z = false;
        if (this.f660o > 0 && this.f660o != i2) {
            for (int i3 = 1; i3 <= this.f657m; i3++) {
                if (this.f658a[i2].i != this.f660o && this.f658a[i3].i == this.f660o) {
                    int i4 = i3;
                    this.f658a[i4].m = 0;
                    this.f658a[i4].f490b = true;
                    this.f658a[i4].f487a = this.f658a[this.f658a[i4].i].f487a;
                    this.f658a[i4].b = this.f658a[this.f658a[i4].i].b;
                    if (this.f658a[i4].k != 0) {
                        if (this.f658a[i4].k % 2 == 1) {
                            this.f658a[i4].b = this.f658a[this.f658a[i4].i].b + this.f658a[this.f658a[i4].i].b() + 8;
                        } else {
                            this.f658a[i4].f487a = this.f658a[this.f658a[i4].i].f487a + this.f658a[this.f658a[i4].i].a() + 8;
                        }
                    }
                }
                this.f658a[i3].n = 0;
            }
            z = this.f658a[this.f660o].i == i2;
        }
        this.f660o = i2;
        this.S = (be.f272c / 2) - this.f658a[this.f660o].f487a;
        this.f659n = (be.f273d / 2) - this.f658a[this.f660o].b;
        if (!z) {
            this.f658a[this.f660o].j = 0;
            this.f658a[this.f660o].l = 0;
            for (int i5 = 1; i5 <= this.f657m; i5++) {
                if (this.f658a[i5].i == this.f660o) {
                    b(i5, false);
                    i(i5);
                }
            }
        }
        this.T = 0;
        this.U = 0;
        for (int i6 = 1; i6 <= this.f657m; i6++) {
            if (this.f658a[i6].m104b()) {
                if (this.f658a[i6].f487a + (this.f658a[i6].a() / 2) > this.T) {
                    this.T = this.f658a[i6].f487a + (this.f658a[i6].a() / 2);
                }
                if (this.f658a[i6].b + (this.f658a[i6].b() / 2) > this.U) {
                    this.U = this.f658a[i6].b + (this.f658a[i6].b() / 2);
                }
            }
        }
        if (this.f658a[i2].k % 2 == 1) {
            int iA = a(i2);
            if (iA != -1) {
                this.f658a[iA].n = 2;
            }
            int iM122b = m122b(i2);
            if (iM122b != -1) {
                this.f658a[iM122b].n = 4;
            }
            int iC = c(i2);
            if (iC != -1) {
                this.f658a[iC].n = 1;
            }
        } else {
            int iA2 = a(i2);
            if (iA2 != -1) {
                this.f658a[iA2].n = 3;
            }
            int iM122b2 = m122b(i2);
            if (iM122b2 != -1) {
                this.f658a[iM122b2].n = 1;
            }
            int iC2 = c(i2);
            if (iC2 != -1) {
                this.f658a[iC2].n = 4;
            }
        }
        if (this.f665r == 0 || this.f665r == 42) {
            if ((this.w == 2 && this.T > be.f272c) || this.w != 2) {
                if (this.T + this.S < be.f272c - this.O) {
                    this.S = (be.f272c - this.O) - this.T;
                }
                if ((this.f658a[1].f487a + this.S) - (this.f658a[1].a() / 2) > this.O) {
                    this.S = (this.O - this.f658a[1].f487a) + (this.f658a[1].a() / 2);
                }
            }
            if (this.U + this.f659n < be.f273d - this.P) {
                this.f659n = (be.f273d - this.P) - this.U;
            }
            if ((this.f658a[1].b + this.f659n) - (this.f658a[1].b() / 2) > this.P) {
                this.f659n = (this.P - this.f658a[1].b) + (this.f658a[1].b() / 2);
            }
        }
        if (this.f658a[this.f660o].h == 36) {
            this.S -= 30;
            if ((this.f658a[this.f660o].d() + this.S) - (this.f658a[this.f660o].a() / 2) < 10) {
                this.S = ((this.f658a[this.f660o].a() / 2) - this.f658a[this.f660o].d()) + 10;
            }
        } else {
            String strM108a = this.f658a[this.f660o].m108a();
            if (!strM108a.equals("") && this.f658a[this.f660o].k % 2 == 1) {
                this.S -= (be.f271a.a(strM108a) / 2) + 2;
                if (this.f658a[this.f660o].m105c()) {
                    this.S -= 12;
                }
                if ((this.f658a[this.f660o].d() + this.S) - (this.f658a[this.f660o].a() / 2) < 10) {
                    this.S = ((this.f658a[this.f660o].a() / 2) - this.f658a[this.f660o].d()) + 10;
                }
            }
        }
        if (this.f658a[this.f660o].m105c()) {
            this.f658a[this.f660o].m106b();
        }
    }

    private int a(int i2) {
        for (int i3 = i2 - 1; i3 > 0; i3--) {
            if (this.f658a[i2].i == this.f658a[i3].i) {
                return i3;
            }
        }
        return this.f658a[i2].i;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private int m122b(int i2) {
        for (int i3 = i2 + 1; i3 <= this.f657m; i3++) {
            if (this.f658a[i2].i == this.f658a[i3].i) {
                return i3;
            }
        }
        return -1;
    }

    private int c(int i2) {
        for (int i3 = 1; i3 <= this.f657m; i3++) {
            if (this.f658a[i3].i == i2 && this.f658a[i3].m104b() && !this.f658a[i3].m109d()) {
                return i3;
            }
        }
        return -1;
    }

    private int d(int i2) {
        for (int i3 = this.f657m; i3 > 0; i3--) {
            if (this.f658a[i3].i == i2 && this.f658a[i3].m104b() && !this.f658a[i3].m109d()) {
                return i3;
            }
        }
        return -1;
    }

    public final void e() throws ClassNotFoundException {
        this.f676o = false;
        this.f677p = false;
        this.Z = 0;
        if (this.f660o != -1) {
            a(this.f658a[this.f660o]);
        }
    }

    private void t() {
        be.f265d = true;
        f();
        z();
        midlet.inst.exit();
    }

    public final void a(int i2, boolean z, boolean z2) {
        if (be.f294e >= 3) {
            aw awVar = new aw("settings", true);
            try {
                be.f281e = awVar.m22a("rk");
            } catch (Exception unused) {
                be.f281e = "";
            }
            if (be.f281e == null) {
                be.f281e = "";
            }
            String str = be.f282f;
            String string = "";
            String string2 = "";
            for (int i3 = 0; i3 < str.length(); i3++) {
                if (i3 % 2 == 0) {
                    string = new StringBuffer().append(string).append(9 - Integer.parseInt(str.substring(i3, i3 + 1))).toString();
                }
            }
            for (int i4 = 0; i4 < string.length(); i4++) {
                string2 = new StringBuffer().append(string2).append(9 - Integer.parseInt(string.substring((string.length() - 1) - i4, string.length() - i4))).toString();
            }
            String strM132a = m132a(string2);
            String string3 = "";
            for (int i5 = 0; i5 < be.f281e.length(); i5++) {
                if (be.f281e.charAt(i5) != ' ') {
                    string3 = new StringBuffer().append(string3).append(be.f281e.charAt(i5)).toString();
                }
            }
            try {
                awVar.b();
            } catch (Exception unused2) {
            }
            if (!strM132a.equals(string3)) {
                o();
                return;
            }
        }
        be.f265d = true;
        be.f268a.repaint();
        this.ab = i2;
        this.f680r = false;
        new al(this).start();
    }

    private void a(bo boVar) throws ClassNotFoundException {
        int i2;
        if (boVar == null) {
            i2 = this.x;
        } else {
            if (!boVar.m102a()) {
                be.f275a.a(be.w, 1);
            }
            this.f649j = false;
            this.X = -1;
            if (boVar.h == 10) {
                if (boVar.e != 0) {
                    boVar.e = 0;
                    be.f285i = false;
                    boVar.f492c = true;
                    be.f275a.d();
                    return;
                }
                be.f285i = true;
                if (be.R == 0) {
                    boVar.a(1, true);
                } else {
                    boVar.a(be.R / 10, true);
                }
                n();
                return;
            }
            if (boVar.h == 24) {
                if (boVar.e == 0) {
                    be.f286j = true;
                    if (be.S == 0) {
                        boVar.a(1, true);
                    } else {
                        boVar.a(be.S / 10, true);
                    }
                } else {
                    boVar.e = 0;
                    be.f286j = false;
                    boVar.f492c = true;
                    if (be.f275a != null) {
                        be.f275a.b();
                    }
                }
                if (be.f275a == null || be.m79a() <= 0) {
                    return;
                }
                be.f275a.a(be.f, 1);
                return;
            }
            if (boVar.h != 17 && boVar.m105c()) {
                be.f275a.a(be.f, 1);
                boVar.a(1, true);
                return;
            } else {
                be.f275a.a(be.f, 1);
                if (this.f661k) {
                    this.f661k = false;
                }
                i2 = boVar.h;
            }
        }
        switch (i2) {
            case 0:
                if (this.f665r == 70 || this.f665r == 71) {
                    this.f666l = false;
                    this.f668m = false;
                    this.f665r = 0;
                    b(this.f670s);
                } else if (this.f665r == 25) {
                    be.f265d = true;
                    w.a.repaint();
                    new bm(this).start();
                    be.f265d = false;
                    be.f265d = true;
                    w.a.repaint();
                    new bk(this).start();
                    be.f265d = false;
                    this.f665r = 0;
                } else if (this.f665r == 32) {
                    this.f670s = 1;
                    k(-1);
                } else if (this.f665r == 45) {
                    if (be.f294e >= 3) {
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
                        String str = be.f282f;
                        String string = "";
                        String string2 = "";
                        for (int i3 = 0; i3 < str.length(); i3++) {
                            if (i3 % 2 == 0) {
                                string = new StringBuffer().append(string).append(9 - Integer.parseInt(str.substring(i3, i3 + 1))).toString();
                            }
                        }
                        for (int i4 = 0; i4 < string.length(); i4++) {
                            string2 = new StringBuffer().append(string2).append(9 - Integer.parseInt(string.substring((string.length() - 1) - i4, string.length() - i4))).toString();
                        }
                        String strM132a = m132a(string2);
                        String string3 = "";
                        for (int i5 = 0; i5 < be.f281e.length(); i5++) {
                            if (be.f281e.charAt(i5) != ' ') {
                                string3 = new StringBuffer().append(string3).append(be.f281e.charAt(i5)).toString();
                            }
                        }
                        try {
                            awVar.b();
                            break;
                        } catch (Exception unused2) {
                        }
                        if (strM132a.equals(string3)) {
                            k(be.f294e);
                        } else {
                            k(-3);
                        }
                    } else {
                        k(be.f294e);
                    }
                } else if (this.f665r == 46) {
                    k(-2);
                }
                break;
            case 1:
            case 17:
                byte b2 = be.f294e;
                x();
                be.f294e = b2;
                a((int) be.f294e, false, false);
                break;
            case 2:
                this.f665r = 0;
                this.f666l = false;
                this.f668m = false;
                b(this.f670s);
                break;
            case 4:
                if (boVar != null) {
                    this.A = boVar.g;
                    a(null, false, true, false, 4);
                } else {
                    this.f665r = 4;
                    j(22);
                    m123c(23);
                    this.f670s = this.y;
                    v();
                    be.f269a = new bi();
                    bi.f459a = new StringBuffer().append(this.f673a[be.U]).append(".map").toString();
                    bi.f344b = true;
                    bi.f343e = 1;
                    k();
                    this.f672a = new ad(be.f269a, this);
                    be.f269a.f346a = this.f672a;
                }
                break;
            case 5:
                if (boVar != null) {
                    this.A = boVar.g;
                    a(null, false, true, false, 5);
                } else {
                    this.f665r = 5;
                    j(19);
                    this.f670s = this.z;
                    v();
                    be.f269a = new bi();
                    bi.f344b = false;
                    bi.f343e = 1;
                    k();
                    this.f671a = new bd(be.f269a, this);
                    be.f269a.f345a = this.f671a;
                }
                break;
            case 13:
                this.f665r = 13;
                System.out.println(new StringBuffer().append("http://get.pipyakas.com/pipyaka/pipyaka.php?p=4&dn=").append(be.f260b).append("&vr=").append(be.f259a).append("&build=1").append("&manufacturer=").append(f.a()).append("&model=").append(f.b()).append("&level_completed=").append((int) be.f293d).append("&hasPointerEvents=").append(w.f736a).append("&cps=").append(bi.f327b).append("&fps=").append(bi.a).toString());
                this.f628a = new m(new StringBuffer().append("http://get.pipyakas.com/pipyaka/pipyaka.php?p=4&dn=").append(be.f260b).append("&vr=").append(be.f259a).append("&build=1").append("&manufacturer=").append(f.a()).append("&model=").append(f.b()).append("&level_completed=").append((int) be.f293d).append("&hasPointerEvents=").append(w.f736a).append("&cps=").append(bi.f327b).append("&fps=").append(bi.a).toString(), 120000L);
                break;
            case 14:
                f(false);
                break;
            case 15:
                this.Y = be.f273d - 1;
                this.f665r = 15;
                break;
            case 16:
                t();
                break;
            case 19:
                b(false, false);
                break;
            case 20:
                this.f668m = false;
                v();
                this.f671a.a();
                break;
            case 21:
                this.f668m = false;
                this.f649j = true;
                this.f625c = this.f660o;
                this.f671a.a(this.f660o - 1);
                break;
            case 22:
                a(false, false);
                break;
            case 23:
                this.f666l = false;
                this.f668m = false;
                this.f672a.b();
                break;
            case 25:
                this.f665r = 25;
                j(2);
                m123c(0);
                this.f670s = this.f660o;
                this.f660o = -1;
                break;
            case 31:
                u();
                break;
            case 32:
                if (this.f665r == 63) {
                    this.f665r = 0;
                    this.f666l = false;
                    this.f668m = false;
                    b(this.L);
                    s();
                } else {
                    this.f665r = 32;
                    j(2);
                    m123c(0);
                    this.f670s = this.f660o;
                    this.f660o = -1;
                }
                break;
            case 33:
            case 53:
            case 55:
                if (boVar.h == 53) {
                    boVar.f489a = "";
                }
                this.f665r = boVar.h;
                this.S = (be.f272c / 2) - this.f658a[this.f660o].f487a;
                this.f659n = (this.f658a[this.f660o].b() / 2) - this.f658a[this.f660o].b;
                if (be.f273d <= 132) {
                    this.f659n -= 20;
                }
                bf.a(boVar, boVar.h == 55);
                break;
            case 35:
                a(new StringBuffer().append("http://wap.pipyaki.ru/help.php?dn=").append(be.f260b).append("&vr=").append(be.f259a).append("&build=1").append("&manufacturer=").append(f.a()).append("&model=").append(f.b()).append("&level_completed=").append((int) be.f293d).append("&hasPointerEvents=").append(w.f736a).append("&cps=").append(bi.f327b).append("&fps=").append(bi.a).toString(), false);
                break;
            case 39:
                f(true);
                break;
            case 49:
                bt.a(boVar.g - 2);
                be.Q = bt.f576a;
                this.f661k = true;
                c();
                break;
            case 50:
                this.K = boVar.g;
                this.f686b = m.a((String) this.f685a.elementAt(boVar.g - 2), ";".charAt(0));
                if (this.f) {
                    this.w = 6;
                } else {
                    this.w = 2;
                }
                C();
                break;
            case 51:
                if (this.w == 2) {
                    if (this.f685a.size() == 1) {
                        c();
                    } else {
                        this.w = 1;
                        C();
                    }
                } else if (this.w == 1) {
                    if (this.f) {
                        p();
                    } else {
                        c();
                    }
                } else if (this.w == 6) {
                    p();
                } else {
                    if (this.w == 4) {
                        this.f670s = 1;
                    }
                    c();
                }
                break;
            case 52:
                this.f665r = 52;
                if (this.f) {
                    this.f627a = new ap(this.f686b[6], new StringBuffer().append(this.f686b[4]).append(" ").append(m131a(2)).toString());
                } else {
                    this.f627a = new ap(this.f686b[5], new StringBuffer().append(this.f686b[3]).append(" ").append(m131a(1)).toString());
                }
                break;
            case 64:
                if (boVar != null) {
                    this.A = boVar.g;
                }
                y();
                a(null, false, true, false, -1);
                break;
        }
    }

    private void u() throws ClassNotFoundException {
        if (bi._a0()) {
            return;
        }
        if (this.f665r == 34 && bi.f343e != 0) {
            be.f262a = 0;
            return;
        }
        if (this.f665r != 42) {
            be.f262a = 0;
            if (this.f647c && this.f665r != 34) {
                be.f275a.f();
            }
        } else {
            if (!bi.m91c() || f621a) {
                if (!this.f647c) {
                    if (this.x != -1) {
                        a((bo) null);
                        return;
                    }
                    c((az) null);
                    this.f670s = this.B;
                    c();
                    return;
                }
                be.f262a = 0;
                c(this.f674a);
                this.f674a.f179p += this.f674a.m44d() - this.f674a.f178o;
                this.f674a.f178o = this.f674a.m44d();
                if (bi.f344b) {
                    return;
                }
                bi.f341a.a(this.f674a.b, this.f674a);
                return;
            }
            be.f262a = 0;
            int i2 = be.f295b[0] + this.f623b;
            if (f621a) {
                be.f306e[0] = i2;
                aw awVar = new aw("btautosave", true);
                try {
                    awVar.a("wcount0", i2);
                    awVar.a();
                    awVar.b();
                } catch (Exception unused) {
                }
            } else {
                be.f295b[0] = i2;
                aw awVar2 = new aw("autosave", true);
                try {
                    awVar2.a("wcount0", i2);
                    awVar2.a();
                    awVar2.b();
                } catch (Exception unused2) {
                }
            }
            this.f674a.f179p += this.f674a.m44d() - this.f674a.f178o;
            this.f674a.f178o = this.f674a.m44d();
        }
        be.f269a.a(false, false);
    }

    private void v() {
        this.f660o = -1;
        this.f657m = 0;
        this.f658a[0] = new bo(0, this, -1, -1);
        s();
    }

    private void j(int i2) {
        this.f667a = new bo(-2, this, i2, -1);
        this.f667a.f487a = 2 + (this.f667a.a() / 2);
        this.f667a.b = (be.f273d - (this.f667a.b() / 2)) - 2;
        this.f667a.a(this.f667a.a() / 2);
        this.f667a.b(be.f273d + (this.f667a.b() / 2));
        this.f666l = true;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public final void m123c(int i2) {
        this.f669b = new bo(-2, this, i2, -1);
        this.f669b.f487a = (be.f272c - 2) - (this.f669b.a() / 2);
        this.f669b.b = (be.f273d - 2) - (this.f669b.b() / 2);
        this.f669b.a(be.f272c + (this.f669b.a() / 2));
        this.f669b.b(be.f273d + (this.f669b.b() / 2));
        this.f668m = true;
    }

    public final void a(boolean z) {
        if (z) {
            be.f275a.a("/midi/music_menu.mid", 1);
        }
        this.f648i = true;
        this.f662a = new Thread(this);
        this.f662a.start();
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j_n = 0;
        long j_n2 = 0;
        while (this.f648i) {
            if (bi._n() - j_n >= 40) {
                d();
                w.a.repaint();
                j_n = bi._n();
            }
            if (bi._n() - j_n2 >= 8000) {
                j_n2 = bi._n();
            }
            Thread.yield();
            if (this.f628a != null && !this.f628a.f692a) {
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                }
            }
        }
    }

    public final void f() {
        this.f648i = false;
        try {
            this.f662a = null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public final void m124d(int i2) throws ClassNotFoundException {
        D();
        if (be.f265d) {
            return;
        }
        if (this.f665r == 33 || this.f665r == 53 || (this.f665r == 55 && this.f627a == null)) {
            bf.a(i2);
            return;
        }
        if (i2 == 35 && this.f665r != 34) {
            try {
                f690b = f690b.substring(20, f690b.length());
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (this.f665r == 13 || this.f665r == 14) {
            if ((i2 == be.C || i2 == be.E) && this.f666l) {
                a(this.f667a);
                return;
            }
            return;
        }
        if (this.f665r == 52 || this.f665r == 55) {
            return;
        }
        if (this.f665r == 34) {
            be.f275a.a(be.f276e, 1);
            if (i2 != be.K) {
                if (i2 >= 49 && i2 <= 57) {
                    int i3 = (i2 - 49) + 1 + (this.D * 9);
                    if (i3 > this.f657m || !this.f658a[i3].m104b()) {
                        return;
                    }
                    b(i3);
                    return;
                }
                if (i2 == 35) {
                    this.D++;
                    if (this.D >= this.E) {
                        this.D = 0;
                    }
                    b((this.D * 9) + 1);
                    return;
                }
            }
        }
        if (i2 == be.B && this.f665r == 42 && this.w == 0) {
            if (!f621a || this.f647c) {
                u();
                return;
            }
            return;
        }
        int gameAction = w.a.getGameAction(i2);
        if (gameAction == 8 || i2 == be.K) {
            if (this.f665r == 34) {
                e(true);
                return;
            }
            if (this.f665r == 15) {
                be.f275a.a(be.f, 1);
                w();
                return;
            } else {
                if (this.f649j) {
                    return;
                }
                e();
                return;
            }
        }
        if (i2 == be.C || i2 == be.E) {
            if (this.f665r == 15) {
                w();
                return;
            }
            if (this.f666l) {
                a(this.f667a);
                return;
            }
            if (this.f668m) {
                return;
            }
            if (this.f647c || this.f665r == 42) {
                if (this.f665r != 42 || this.w == 0) {
                    if (this.f647c) {
                        u();
                        return;
                    } else {
                        this.f670s = this.A;
                        c();
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 == be.D || i2 == be.F) {
            if (this.f665r == 15) {
                w();
                return;
            }
            if (this.f668m) {
                a(this.f669b);
                return;
            }
            if (this.f666l) {
                return;
            }
            if ((!this.f647c && this.f665r != 42) || this.f665r == 46 || this.f665r == 45) {
                return;
            }
            if (this.f665r != 42 || this.w == 0) {
                if (this.f647c) {
                    u();
                    return;
                } else {
                    this.f670s = this.A;
                    c();
                    return;
                }
            }
            return;
        }
        if (i2 == be.L || i2 == be.M) {
            if (this.f665r == 34) {
                e(false);
                return;
            }
            return;
        }
        byte bM125a = m125a(gameAction, i2);
        if (this.f665r == 15 || m133a()) {
            if (bM125a == 0) {
                this.f676o = false;
                this.f677p = true;
                return;
            } else {
                if (bM125a == 2) {
                    this.f677p = false;
                    this.f676o = true;
                    return;
                }
                return;
            }
        }
        if (this.f649j) {
            return;
        }
        if (bM125a == 0 || bM125a == 2 || bM125a == 1 || bM125a == 3) {
            this.I = bM125a;
            this.H = 8;
        }
        c((int) bM125a, true);
    }

    public final void e(int i2) {
        D();
        byte bM125a = m125a(w.a.getGameAction(i2), i2);
        if (bM125a == 0) {
            this.f677p = false;
        } else if (bM125a == 2) {
            this.f676o = false;
        }
    }

    private void w() {
        this.f679q = false;
        if (!this.f675n) {
            this.f675n = true;
            this.Z = 0;
        } else {
            this.f675n = false;
            this.f665r = 0;
            b(this.f660o);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static byte m125a(int i2, int i3) {
        byte b2 = -1;
        if (i2 == 6 || i3 == 56) {
            b2 = 0;
        }
        if (i2 == 2 || i3 == 52) {
            b2 = 1;
        }
        if (i2 == 1 || i3 == 50) {
            b2 = 2;
        }
        if (i2 == 5 || i3 == 54) {
            b2 = 3;
        }
        return b2;
    }

    @Override // defpackage.j
    public final void a(String str) {
        if (this.f665r != 5) {
            return;
        }
        this.f657m++;
        this.f658a[this.f657m] = new bo(this.f657m, this, 21, 0, str);
        b(this.f657m, true);
        i(this.f657m);
        this.T = this.f658a[this.f657m].f487a + (this.f658a[this.f657m].a() / 2);
        this.U = this.f658a[this.f657m].b + (this.f658a[this.f657m].b() / 2);
        if (this.f660o == -1) {
            b(this.f657m);
        }
    }

    @Override // defpackage.j
    public final void a() {
        if (this.f665r != 5) {
            return;
        }
        m123c(20);
    }

    @Override // defpackage.j
    public final void a(int i2, boolean z) {
        be.f266b = 0;
        be.f265d = true;
        this.f625c = -1;
        if (z) {
            x();
        }
        this.ac = (byte) i2;
        be.f262a = 0;
        be.f268a.repaint();
        new ak(this).start();
    }

    @Override // defpackage.j
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final void mo126a(int i2) {
        this.X = i2;
        this.f649j = false;
        int i3 = this.f625c;
        this.f625c = -1;
        if (i2 == 0) {
            f650d = true;
            b(false, false);
            return;
        }
        if (i2 == 1) {
            this.f658a[i3].e = 1;
            m123c(20);
            return;
        }
        if (i2 == 2) {
            f650d = true;
            a(false, false);
            return;
        }
        if (i2 == 3) {
            a(false, false);
            return;
        }
        if (i2 == 4) {
            f650d = true;
            b(false, false);
            return;
        }
        if (i2 == 9) {
            this.f683u = true;
            this.X = -1;
            b(false, false);
            return;
        }
        if (i2 == 10) {
            this.f684v = true;
            this.X = -1;
            b(false, false);
        } else if (i2 == 5) {
            f650d = true;
            a(false, false);
        } else if (i2 == 8 || i2 == 7 || i2 == 11) {
            this.f666l = false;
            this.f665r = 0;
        }
    }

    private void k(int i2) throws ClassNotFoundException {
        be.f265d = true;
        this.v = i2;
        be.f268a.repaint();
        if (bi.f343e == 0) {
            new an(this).start();
        } else if (be.f269a.mo94a()) {
            new am(this).start();
        } else {
            b(true, this.v == -3);
        }
    }

    public final void b(boolean z) {
        a(true);
    }

    private void b(boolean z, boolean z2) throws ClassNotFoundException {
        this.f681s = z;
        this.f682t = z2;
        this.f625c = -1;
        this.f671a.f322a = true;
        E();
        c();
        new y(this).start();
    }

    public final void a(boolean z, boolean z2) throws ClassNotFoundException {
        this.f681s = z;
        this.f682t = z2;
        this.f672a.b = true;
        E();
        c();
        new z(this).start();
    }

    public final void g() {
        for (int i2 = 1; i2 <= this.f657m; i2++) {
            if (this.f658a[i2].h == 28) {
                this.f658a[i2].e = 0;
            }
        }
        this.f673a = m127a(be.V);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String[] m127a(int i2) {
        DataInputStream dataInputStream = null;
        boolean z = false;
        Vector vector = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(midlet.inst.getClass().getResourceAsStream("/maps/list"));
            dataInputStream = dataInputStream2;
            if (!as.a(dataInputStream2).equals("[XXXYAKAS]")) {
                throw new Exception();
            }
            vector = new Vector();
            while (true) {
                String strA = as.a(dataInputStream);
                if (strA == null) {
                    break;
                }
                if (z) {
                    if (strA.equals("end")) {
                        z = false;
                    } else if (!strA.equals("")) {
                        vector.addElement(strA);
                    }
                } else if (i2 == 0) {
                    if (strA.equals("[DM]") || strA.equals("[TM]") || strA.equals("[CTF]")) {
                        z = true;
                    }
                } else if (i2 == 1) {
                    if (strA.equals("[TM]") || strA.equals("[CTF]")) {
                        z = true;
                    }
                } else if (i2 == 2 && strA.equals("[CTF]")) {
                    z = true;
                }
            }
            if (dataInputStream != null) {
                try {
                    dataInputStream.close();
                } catch (Exception unused) {
                }
            }
            if (vector != null || vector.size() <= 0) {
                return new String[]{"no map"};
            }
            String[] strArr = new String[vector.size()];
            for (int i3 = 0; i3 < vector.size(); i3++) {
                strArr[i3] = (String) vector.elementAt(i3);
            }
            return strArr;
        } catch (Exception unused2) {
            if (0 != 0) {
                try {
                    dataInputStream.close();
                } catch (Exception unused3) {
                    new StringBuffer().append("ERROR: get maps list at type ").append(i2).toString();
                    if (dataInputStream != null) {
                        dataInputStream.close();
                    }
                    if (vector != null) {
                    }
                    return new String[]{"no map"};
                }
            }
            new StringBuffer().append("ERROR: get maps list at type ").append(i2).toString();
        }
    }

    public final void h() {
        this.f647c = true;
        be.f262a = 1;
        be.f269a.a();
        be.f275a.e();
        be.f265d = true;
        g(0);
        this.f665r = 0;
        this.f666l = false;
        this.f668m = false;
        this.f649j = false;
        this.X = -1;
        this.f670s = 1;
        this.f658a[0] = new bo(0, this, -1, -1);
        this.f658a[1] = new bo(1, this, 31, 0);
        this.f658a[2] = new bo(2, this, 9, 0);
        this.f658a[3] = new bo(3, this, 32, 0);
        this.f658a[4] = new bo(4, this, 10, 2);
        this.f658a[5] = new bo(5, this, 24, 2);
        this.f658a[6] = new bo(6, this, 11, 2);
        this.f658a[7] = new bo(7, this, 60, 2);
        this.f658a[8] = new bo(8, this, 37, 2);
        this.f657m = 7;
        this.f660o = -1;
        this.T = 0;
        this.U = 0;
        for (int i2 = 0; i2 <= this.f657m; i2++) {
            b(i2, true);
        }
        if (this.f670s > 0) {
            b(this.f670s);
        }
        s();
        be.f265d = false;
    }

    public final void c(boolean z) {
        bf.a = null;
        if (this.f665r == 33) {
            if (z) {
                be.f289g = this.f658a[this.f660o].f489a;
            } else {
                this.f658a[this.f660o].f489a = be.f289g;
            }
        } else if (this.f665r == 53) {
            String str = this.f658a[this.f660o].f489a;
            this.f658a[this.f660o].f489a = bt.b(30);
            if (z) {
                this.f665r = 0;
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
                String strM132a = m132a(string2);
                String string3 = "";
                for (int i4 = 0; i4 < str.length(); i4++) {
                    if (str.charAt(i4) != ' ') {
                        string3 = new StringBuffer().append(string3).append(str.charAt(i4)).toString();
                    }
                }
                if (strM132a.equals(string3)) {
                    be.f281e = str;
                    k();
                    this.g = false;
                    this.w = 4;
                } else {
                    this.g = true;
                    this.w = 5;
                }
                C();
                return;
            }
            this.f666l = true;
        } else if (this.f665r == 55) {
            String str3 = this.f658a[this.f660o].f489a;
            this.f658a[this.f660o].f489a = "";
            if (z) {
                this.f627a = new ap(new StringBuffer().append("+").append(str3).toString(), new StringBuffer().append(bt.b(38)).append(be.c).toString());
                return;
            }
        }
        this.f665r = 0;
        b(this.f660o);
    }

    public final void a(az azVar, boolean z, boolean z2, boolean z3, int i2) {
        f621a = z2;
        this.f647c = z3;
        this.x = i2;
        be.f262a = 1;
        if (!z && bi.f343e == 0 && this.f647c) {
            be.f269a.a();
        }
        be.f265d = true;
        if (f621a && azVar != null && !z) {
            c(azVar);
        }
        e = false;
        A();
        e = true;
        g(1);
        this.f665r = 42;
        this.f666l = false;
        this.f668m = false;
        this.f649j = false;
        this.X = -1;
        this.f670s = 1;
        this.M = 0;
        this.w = 0;
        if (!z) {
            this.f623b = 0;
        }
        this.f674a = azVar;
        this.f657m = 34;
        this.f658a[0] = new bo(0, this, -1, -1);
        this.f658a[0].k = 1;
        this.f658a[1] = new bo(1, this, 31, 0);
        this.f658a[2] = new bo(2, this, 39, 0);
        this.f658a[3] = new bo(3, this, 40, 0);
        this.f658a[4] = new bo(4, this, 41, 0);
        this.f658a[5] = new bo(5, this, 44, 0);
        this.f670s = 1;
        t = 6;
        for (int i3 = 1; i3 < 14; i3++) {
            this.f658a[(t + i3) - 1] = new bo((t + i3) - 1, this, 42, 3);
            if (this.f674a != null) {
                this.f658a[(t + i3) - 1].e = this.f674a.f163a[i3];
                this.f658a[(t + i3) - 1].f = this.f674a.f163a[i3];
                if (!be.a && this.f674a.f163a[i3] == 0 && !be.f298a[i3]) {
                    this.f658a[(t + i3) - 1].a = true;
                }
            } else {
                this.f658a[(t + i3) - 1].e = a[i3];
                this.f658a[(t + i3) - 1].f = a[i3];
            }
        }
        for (int i4 = 0; i4 < 5; i4++) {
            this.f658a[((t + 14) + i4) - 1] = new bo(((t + 14) + i4) - 1, this, 42, 4);
            if (this.f674a != null) {
                this.f658a[((t + 14) + i4) - 1].e = this.f674a.f169d[i4];
                this.f658a[((t + 14) + i4) - 1].f = this.f674a.f169d[i4];
                if (!be.a && this.f674a.f169d[i4] == 0 && !be.f299b[i4]) {
                    this.f658a[((t + 14) + i4) - 1].a = true;
                }
            } else {
                this.f658a[((t + 14) + i4) - 1].e = b[i4];
                this.f658a[((t + 14) + i4) - 1].f = b[i4];
            }
        }
        u = ((t + 14) + 5) - 1;
        for (int i5 = 0; i5 < 11; i5++) {
            this.f658a[u + i5] = new bo(u + i5, this, 36, 5);
            if (this.f674a != null) {
                this.f658a[u + i5].e = this.f674a.f166c[i5];
                this.f658a[u + i5].f = this.f674a.f166c[i5];
            } else {
                this.f658a[u + i5].e = c[i5];
                this.f658a[u + i5].f = c[i5];
            }
        }
        this.f660o = -1;
        this.T = 0;
        this.U = 0;
        for (int i6 = 0; i6 <= this.f657m; i6++) {
            b(i6, true);
        }
        if (this.f670s > 0) {
            b(this.f670s);
        }
        s();
        be.f265d = false;
    }

    public final void a(az azVar) {
        this.f674a = azVar;
        this.f647c = true;
        be.f262a = 1;
        if (bi.f343e == 0) {
            be.f269a.a();
        } else {
            c(azVar);
        }
        this.f665r = 34;
        this.f666l = false;
        this.f668m = false;
        this.f649j = false;
        this.X = -1;
        this.f670s = azVar.f167m + 1;
        if (this.f670s == 0) {
            this.f670s = 1;
        }
        this.f657m = 19;
        this.f658a[0] = new bo(0, this, -1, -1);
        this.D = 0;
        this.T = 8;
        this.U = 8;
        this.S = (be.f272c - (this.T * f645e)) / 2;
        this.f659n = (be.f273d - (this.U * f646f)) / 2;
        this.Q = this.S;
        this.R = this.f659n;
        int i2 = (((this.T * f645e) - (i.c * 3)) / 2) + 1;
        int i3 = (((this.U * f646f) - (i.d * 3)) / 2) + 1;
        for (int i4 = 1; i4 <= this.f657m; i4++) {
            int i5 = (i4 - 1) % 9;
            this.f658a[i4] = new bo(i4, this, 34, 0);
            int i6 = i5 % 3;
            this.f658a[i4].f487a = this.S + i2 + ((i.c - 2) * i6);
            this.f658a[i4].b = this.f659n + i3 + ((i.d - 2) * (i5 / 3));
            this.f658a[i4].a(this.f658a[i4].f487a);
            this.f658a[i4].b(this.f658a[i4].b);
            if (i4 <= 14) {
                this.f658a[i4].e = azVar.f163a[i4 - 1];
            } else {
                this.f658a[i4].e = azVar.f169d[(i4 - 1) - 14];
            }
        }
        b(this.f670s);
        this.F = this.f658a[this.f660o].d();
        this.G = this.f658a[this.f660o].m107e();
        be.f265d = false;
    }

    public final void f(int i2) {
        this.f647c = true;
        be.f262a = 1;
        this.ad = i2;
        be.f269a.a();
        be.f268a.repaint();
        if (this.ad == 1) {
            this.f665r = 46;
        } else {
            this.f665r = 45;
        }
        this.f668m = false;
        this.f649j = false;
        this.X = -1;
        m123c(0);
        g(0);
        this.f657m = 0;
        this.f660o = -1;
        this.T = 0;
        this.U = 0;
        s();
        be.f265d = false;
    }

    private void e(boolean z) throws ClassNotFoundException {
        if (this.f660o <= 0) {
            return;
        }
        if (this.f658a[this.f660o].e == 0) {
            be.f275a.a(be.w, 1);
            return;
        }
        be.f275a.a(be.f, 1);
        if (this.f660o <= 14) {
            if (z) {
                this.f674a.f167m = this.f660o - 1;
            } else {
                this.f674a.f168n = this.f660o - 1;
            }
        } else if (z) {
            this.f674a.b((byte) ((this.f660o - 1) - 14), false);
        } else {
            this.f674a.f168n = this.f660o - 1;
        }
        u();
    }

    public static void i() {
        be.c();
        aw awVar = new aw("settings", true);
        try {
            be.b = awVar.m21a("first");
            be.R = awVar.m19a("music volume");
            be.S = awVar.m19a("sfx volume");
            be.f287k = awVar.m21a("vibra");
            be.f288l = awVar.m21a("gfx level");
            be.f289g = awVar.m22a("nickname");
            be.T = awVar.m19a("bots");
            be.U = awVar.m19a("map id");
            int iM19a = awVar.m19a("mp mode");
            be.V = iM19a;
            be.f263a = (byte) iM19a;
            be.f264c = be.f304n;
            be.f285i = awVar.m21a("music on");
            be.f286j = awVar.m21a("sfx on");
            be.f300m = awVar.m21a("blood");
            be.P = awVar.m19a("country");
            be.Q = awVar.m19a("lang");
            be.f279f = awVar.m21a("need update");
            be.f280b = awVar.m20a("last update");
            String strM22a = awVar.m22a("version");
            be.f281e = awVar.m22a("rk");
            be.f282f = awVar.m22a("gk");
            be.f302g = awVar.a("team color");
            be.f301f = awVar.a("bots level");
            be.f304n = awVar.m21a("friendly fire");
            be.f303h = awVar.a("team balance");
            be.f305o = awVar.m21a("sound detail");
            be.f284h = awVar.m21a("tips");
            be.f283g = awVar.m21a("weather");
            if (!strM22a.equals(be.f259a)) {
                be.f279f = false;
            }
            awVar.b();
        } catch (Exception unused) {
            be.c();
            k();
        }
        if (be.f282f == null) {
            be.f282f = "";
        }
        if (be.f282f.equals("")) {
            be.c();
            k();
        }
    }

    public static void j() {
        f622a = be.f293d;
        while (!be.m84a(f622a)) {
            f622a--;
        }
    }

    private static void x() {
        be.d();
        aw awVar = new aw("autosave", true);
        try {
            be.f293d = awVar.a("levels completed");
            be.f294e = awVar.a("cur level");
            be.f292c = awVar.m20a("xp");
            j();
            byte bA = awVar.a("wtypes");
            for (int i2 = 0; i2 < bA; i2++) {
                be.f295b[i2] = awVar.m19a(new StringBuffer().append("wcount").append(i2).toString());
                be.f298a[i2] = awVar.m21a(new StringBuffer().append("wknown").append(i2).toString());
            }
            byte bA2 = awVar.a("sks");
            for (int i3 = 0; i3 < bA2; i3++) {
                be.f296c[i3] = awVar.m19a(new StringBuffer().append("sk").append(i3).toString());
            }
            byte bA3 = awVar.a("pitypes");
            for (int i4 = 0; i4 < bA3; i4++) {
                be.f297d[i4] = awVar.m19a(new StringBuffer().append("picount").append(i4).toString());
                be.f299b[i4] = awVar.m21a(new StringBuffer().append("piknown").append(i4).toString());
            }
            be.f290b = awVar.a("primr");
            be.f291c = awVar.a("secnd");
            be.X = awVar.a("lc");
            awVar.b();
        } catch (bj unused) {
            awVar.b();
        } catch (Exception unused2) {
            be.d();
            l();
        }
    }

    private static void y() {
        be.e();
        aw awVar = new aw("btautosave", true);
        try {
            byte bA = awVar.a("wtypes");
            for (int i2 = 0; i2 < bA; i2++) {
                be.f306e[i2] = awVar.m19a(new StringBuffer().append("wcount").append(i2).toString());
                a[i2] = be.f306e[i2];
            }
            byte bA2 = awVar.a("sks");
            for (int i3 = 0; i3 < bA2; i3++) {
                be.f307f[i3] = awVar.m19a(new StringBuffer().append("sk").append(i3).toString());
                c[i3] = be.f307f[i3];
            }
            byte bA3 = awVar.a("pitypes");
            for (int i4 = 0; i4 < bA3; i4++) {
                be.f308g[i4] = awVar.m19a(new StringBuffer().append("picount").append(i4).toString());
                b[i4] = be.f308g[i4];
            }
            be.Y = awVar.m19a("bm");
            awVar.b();
        } catch (bj unused) {
            awVar.b();
        } catch (Exception unused2) {
            be.e();
            m();
        }
    }

    public static void k() {
        new aa().start();
    }

    private static void z() {
        aw awVar = new aw("settings", false);
        awVar.a("first", be.b);
        awVar.a("music volume", be.R);
        awVar.a("sfx volume", be.S);
        awVar.a("vibra", be.f287k);
        awVar.a("gfx level", be.f288l);
        awVar.a("nickname", be.f289g);
        awVar.a("bots", be.T);
        awVar.a("map id", be.U);
        awVar.a("mp mode", be.V);
        awVar.a("music on", be.f285i);
        awVar.a("sfx on", be.f286j);
        awVar.a("blood", be.f300m);
        awVar.a("country", be.P);
        awVar.a("lang", be.Q);
        awVar.a("need update", be.f279f);
        awVar.a("last update", be.f280b);
        awVar.a("version", be.f259a);
        awVar.a("rk", be.f281e);
        awVar.a("gk", be.f282f);
        awVar.a("team color", be.f302g);
        awVar.a("bots level", be.f301f);
        awVar.a("friendly fire", be.f304n);
        awVar.a("team balance", be.f303h);
        awVar.a("sound detail", be.f305o);
        awVar.a("tips", be.f284h);
        awVar.a("weather", be.f283g);
        awVar.a();
        awVar.b();
    }

    public static void b(az azVar) {
        if (be.f262a != 0) {
            return;
        }
        for (int i2 = 0; i2 < 14; i2++) {
            be.f295b[i2] = azVar.f163a[i2];
        }
        for (int i3 = 0; i3 < 11; i3++) {
            be.f296c[i3] = azVar.f166c[i3];
        }
        for (int i4 = 0; i4 < 5; i4++) {
            be.f297d[i4] = azVar.f169d[i4];
        }
        be.f290b = (byte) azVar.f167m;
        be.f291c = (byte) azVar.f168n;
        l();
    }

    public static void c(az azVar) {
        for (int i2 = 0; i2 < 14; i2++) {
            if (azVar != null) {
                a[i2] = azVar.f163a[i2];
            }
            be.f306e[i2] = a[i2];
        }
        for (int i3 = 0; i3 < 11; i3++) {
            if (azVar != null) {
                c[i3] = azVar.f166c[i3];
            }
            be.f307f[i3] = c[i3];
        }
        for (int i4 = 0; i4 < 5; i4++) {
            if (azVar != null) {
                b[i4] = azVar.f169d[i4];
            }
            be.f308g[i4] = b[i4];
        }
        m();
    }

    public static void l() {
        new ab().start();
    }

    public static void m() {
        new v().start();
    }

    private void a(String str, boolean z) {
        try {
            if (midlet.inst.platformRequest(str) || z) {
                t();
            }
        } catch (Exception unused) {
            this.f665r = 0;
        }
    }

    private void A() {
        this.ae = 1;
        String strM128a = m128a();
        if (strM128a != null && b(strM128a) && m130a(strM128a)) {
            return;
        }
        B();
    }

    private void B() {
        this.ae = 2;
        String strM129b = m129b();
        if (!(strM129b != null && b(strM129b) && m130a(strM129b)) && e) {
            mo126a(11);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m128a() {
        try {
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore("registration", false);
            String str = new String(recordStoreOpenRecordStore.getRecord(1), "UTF-8");
            recordStoreOpenRecordStore.closeRecordStore();
            return str;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private String m129b() {
        try {
            DataInputStream dataInputStream = new DataInputStream(bi._m(getClass(), "/reg.txt"));
            byte[] bArr = new byte[dataInputStream.available()];
            dataInputStream.read(bArr);
            return new String(bArr, "UTF-8");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m130a(String str) {
        String[] strArrA = m.a(str, '\r');
        byte b2 = -1;
        this.f685a = new Vector();
        for (String str2 : strArrA) {
            try {
                if (!str2.equals("")) {
                    if (b2 == -1) {
                        if (str2.indexOf("[GameInfo]") != -1) {
                            b2 = 0;
                        } else if (str2.indexOf("[Countries]") != -1) {
                            b2 = 1;
                        }
                    } else if (str2.indexOf("[end]") != -1) {
                        b2 = -1;
                    } else if (b2 == 0) {
                        if (this.ae == 0) {
                            if (str2.indexOf("no") != -1) {
                                be.f279f = false;
                            } else if (str2.indexOf("yes") != -1) {
                                be.f279f = true;
                            }
                        }
                    } else if (b2 == 1) {
                        this.f685a.addElement(str2);
                    }
                }
            } catch (Exception unused) {
                return false;
            }
        }
        if (e) {
            be.f280b = bi._n();
            k();
        }
        if (this.f685a.size() == 0) {
            return false;
        }
        this.K = 0;
        int i2 = 0;
        while (i2 < this.f685a.size()) {
            String[] strArrA2 = m.a((String) this.f685a.elementAt(i2), ";".charAt(0));
            if (strArrA2 == null || (strArrA2.length < 10 && this.ae != 3)) {
                this.f685a.removeElementAt(i2);
                i2--;
            } else if (Integer.parseInt(strArrA2[1]) == be.P) {
                this.K = i2 + 2;
            }
            i2++;
        }
        if (e) {
            try {
                RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore("registration", true);
                byte[] bytes = str.getBytes("UTF-8");
                if (recordStoreOpenRecordStore.getNextRecordID() == 1) {
                    recordStoreOpenRecordStore.addRecord(bytes, 0, bytes.length);
                } else {
                    recordStoreOpenRecordStore.setRecord(1, bytes, 0, bytes.length);
                }
                recordStoreOpenRecordStore.closeRecordStore();
                this.h = true;
            } catch (Exception unused2) {
            }
            if (this.f685a.size() == 1) {
                this.f686b = m.a((String) this.f685a.elementAt(0), ";".charAt(0));
                if (this.f) {
                    this.w = 6;
                } else {
                    this.w = 2;
                }
            } else {
                this.w = 1;
            }
            C();
        }
        return true;
    }

    private void C() {
        be.f265d = true;
        if (this.f) {
            this.f665r = 42;
        } else {
            this.f665r = 0;
        }
        this.f627a = null;
        int i2 = 1;
        this.f658a[0] = new bo(0, this, -1, -1);
        if (this.w == 1) {
            this.f626b = true;
            this.f657m = this.f685a.size() + 2;
            for (int i3 = 0; i3 < this.f685a.size(); i3++) {
                this.f658a[i3 + 2] = new bo(i3 + 2, this, 50, 0, m.a((String) this.f685a.elementAt(i3), ";".charAt(0))[0]);
            }
            i2 = this.K > 0 ? this.K : 2;
            this.f658a[1] = new bo(1, this, 62, 0);
        } else if (this.w == 2) {
            this.f626b = bt.f575a || this.f686b[2].equals("1");
            String str = this.f686b[7].substring(this.f686b[7].length() - 1, this.f686b[7].length()).equals(".") ? "" : ".";
            this.f657m = 4;
            if (this.f626b) {
                this.f658a[1] = new bo(1, this, 54, 0, new StringBuffer().append(bt.b(25)).append(" \n").append(this.f686b[3]).append(" ").append(m131a(1)).append("\n ").append(bt.b(26)).append(" ").append(this.f686b[5]).append(". ").append(bt.b(27)).append(" ").append(this.f686b[7]).append(str).toString());
            } else {
                this.f658a[1] = new bo(1, this, 54, 0, new StringBuffer().append(bt.b(25)).append("\n ").append(be.f271a.b).append(this.f686b[3]).append(" ").append(m131a(1)).append("\n").append(be.f271a.a).append(" ").append(bt.b(26)).append(be.f271a.b).append(" ").append(this.f686b[5]).append(be.f271a.a).append(". ").append(bt.b(27)).append(" ").append(this.f686b[7]).append(str).toString());
            }
            this.f658a[2] = new bo(2, this, 52, 0, bt.b(29));
            this.f658a[3] = new bo(3, this, 53, 0, bt.b(30));
            i2 = 2;
        } else if (this.w == 3) {
            be.P = Integer.parseInt(this.f686b[1]);
            k();
            this.f657m = 3;
            this.f658a[1] = new bo(1, this, 54, 0, new StringBuffer().append(bt.b(28)).append("\n").append(bt.b(34)).toString());
            this.f658a[2] = new bo(2, this, 53, 0, bt.b(30));
            i2 = 2;
        } else if (this.w == 4) {
            this.f657m = 2;
            this.f658a[1] = new bo(1, this, 54, 0, bt.b(31));
            i2 = 1;
        } else if (this.w == 5) {
            this.f657m = 3;
            this.f658a[1] = new bo(1, this, 54, 0, bt.b(32));
            this.f658a[2] = new bo(2, this, 53, 0, bt.b(30));
            i2 = 2;
        } else if (this.w == 6) {
            this.f626b = bt.f575a || this.f686b[2].equals("1");
            String str2 = this.f686b[7].substring(this.f686b[7].length() - 1, this.f686b[7].length()).equals(".") ? "" : ".";
            this.f657m = 3;
            if (this.f626b) {
                this.f658a[1] = new bo(1, this, 54, 0, new StringBuffer().append(bt.b(35)).append(" ").append(m136b()).append(" ").append(bt.b(36)).append(bt.b(27)).append(" ").append(this.f686b[8]).append(str2).toString());
            } else {
                this.f658a[1] = new bo(1, this, 54, 0, new StringBuffer().append(bt.b(35)).append(" ").append(m136b()).append(" ").append(bt.b(36)).append(bt.b(27)).append(" ").append(this.f686b[8]).append(str2).toString());
            }
            this.f658a[2] = new bo(2, this, 52, 0, bt.b(29));
            i2 = 2;
        } else if (this.w == 7) {
            this.f657m = 2;
            this.f658a[1] = new bo(1, this, 54, 0, new StringBuffer().append(bt.b(28)).append("\n").append(bt.b(33)).toString());
            i2 = 1;
            this.f666l = false;
            new bl(this).start();
        }
        this.f657m--;
        if (this.w != 7) {
            j(51);
        }
        this.T = 0;
        this.U = 0;
        for (int i4 = 0; i4 <= this.f657m; i4++) {
            b(i4, true);
        }
        this.f660o = -1;
        be.f265d = false;
        b(i2);
        if (m133a()) {
            this.R = 0;
            this.f659n = 0;
        }
        s();
    }

    private static boolean b(String str) {
        new StringBuffer().append("str=").append(str).toString();
        try {
            if (str.equals("")) {
                return false;
            }
            String[] strArrA = m.a(str, '\r');
            String string = "";
            for (int i2 = 0; i2 < strArrA.length; i2++) {
                if (strArrA[i2].indexOf(";") != -1) {
                    string = new StringBuffer().append(string).append(strArrA[i2].substring(0, strArrA[i2].length() - 10)).toString();
                }
            }
            byte[] bytes = string.getBytes("UTF-8");
            long j2 = 0;
            for (int i3 = 0; i3 < bytes.length; i3++) {
                int i4 = bytes[i3] < 0 ? bytes[i3] + 256 : bytes[i3];
                j2 += (long) (i4 + (719 % i4) + i3);
            }
            long j3 = (479001599 % j2) % 987654321;
            new StringBuffer().append("k=").append(j3).toString();
            for (int i5 = 0; i5 < strArrA.length; i5++) {
                if (strArrA[i5].indexOf(";") != -1 && j3 == Long.parseLong(strArrA[i5].substring(strArrA[i5].length() - 10, strArrA[i5].length()))) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m131a(int i2) {
        String str = be.f260b;
        String string = str;
        if (str.length() > 5) {
            string = string.substring(0, 5);
        }
        while (string.length() < 5) {
            string = new StringBuffer().append("0").append(string).toString();
        }
        String str2 = be.f282f;
        String string2 = "";
        for (int i3 = 0; i3 < str2.length(); i3++) {
            if (i3 % 2 == 0) {
                string2 = new StringBuffer().append(string2).append(9 - Integer.parseInt(str2.substring(i3, i3 + 1))).toString();
            }
        }
        return new StringBuffer().append("ppy a").append(m132a(new StringBuffer().append(string).append("0").append(i2).toString())).append("r ").append(m132a(string2)).toString();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m132a(String str) {
        if (str == null || str.equals("")) {
            return "";
        }
        int length = f687c.length * f688d.length;
        Vector vector = new Vector();
        long j2 = Long.parseLong(str);
        while (j2 > 0) {
            long j3 = j2 % ((long) length);
            j2 /= (long) length;
            vector.addElement(new Integer((int) j3));
        }
        int[] iArr = new int[vector.size()];
        for (int i2 = 0; i2 < vector.size(); i2++) {
            iArr[i2] = ((Integer) vector.elementAt((vector.size() - i2) - 1)).intValue();
        }
        String string = "";
        for (int i3 = 0; i3 < iArr.length; i3++) {
            string = new StringBuffer().append(string).append(f687c[iArr[i3] / f688d.length]).append(f688d[iArr[i3] % f688d.length]).toString();
        }
        return string;
    }

    public static void g(int i2) {
        if (i2 == C) {
            return;
        }
        try {
            f640b = Image.createImage(new StringBuffer().append("/menu/menu_back").append(i2).append(".png").toString());
            C = i2;
        } catch (Exception unused) {
        }
    }

    private void D() {
        this.I = -1;
        this.H = 0;
    }

    public static void a(Graphics graphics, int i2, String str, boolean z) {
        int i3;
        if (str.equals("") || !z || be.f272c > 132 || be.f273d >= 160) {
            int i4 = ((be.f273d - f634f.d) / 2) - 20;
            f634f.a = i2;
            f634f.a((be.f272c - f634f.c) / 2, i4);
            f634f.a(graphics);
            i3 = i4 + f634f.d;
        } else {
            i3 = 20;
        }
        if (str.equals("") || !z) {
            return;
        }
        if (!bt.f575a) {
            be.f271a.a(graphics, str, be.f272c / 2, i3, be.f272c - 12, 2);
        } else {
            graphics.setColor(255, 255, 255);
            a.m3a(graphics, str, be.f272c / 2, i3, be.f272c - 12, 2);
        }
    }

    public final void n() {
        if (this.f647c) {
            return;
        }
        be.f275a.a("/midi/music_menu.mid", 1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m133a() {
        return this.w == 2 && this.f665r == 0 && this.U > be.f273d;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private int m134c() {
        return this.U + this.P;
    }

    private void E() {
        aw awVar = new aw("settings", true);
        try {
            be.f281e = awVar.m22a("rk");
        } catch (Exception unused) {
            be.f281e = "";
        }
        if (be.f281e == null) {
            be.f281e = "";
        }
        String str = be.f282f;
        String string = "";
        String string2 = "";
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (i2 % 2 == 0) {
                string = new StringBuffer().append(string).append(9 - Integer.parseInt(str.substring(i2, i2 + 1))).toString();
            }
        }
        for (int i3 = 0; i3 < string.length(); i3++) {
            string2 = new StringBuffer().append(string2).append(9 - Integer.parseInt(string.substring((string.length() - 1) - i3, string.length() - i3))).toString();
        }
        String strM132a = m132a(string2);
        String string3 = "";
        for (int i4 = 0; i4 < be.f281e.length(); i4++) {
            if (be.f281e.charAt(i4) != ' ') {
                string3 = new StringBuffer().append(string3).append(be.f281e.charAt(i4)).toString();
            }
        }
        if (strM132a.equals(string3)) {
            this.g = false;
        } else {
            this.g = true;
        }
        try {
            awVar.b();
        } catch (Exception unused2) {
        }
    }

    public final void d(boolean z) {
        be.f262a = 1;
        be.f269a.a();
        this.f649j = false;
        this.X = -1;
        if (z) {
            k(-3);
        } else {
            k(-1);
        }
    }

    public final void o() {
        this.f665r = 63;
        g(0);
        m123c(14);
        j(32);
        this.f670s = this.L;
        this.f660o = -1;
    }

    private static void a(Graphics graphics, int i2, int i3) {
        int width = f638g.getWidth();
        int height = f638g.getHeight();
        int i4 = 0;
        while (true) {
            int i5 = i4;
            if (i5 >= be.f272c) {
                graphics.drawImage(f639h, ((be.f272c - f639h.getWidth()) / 2) + i2, (be.f273d - i3) - f639h.getHeight(), 0);
                return;
            }
            int i6 = be.f273d - i3;
            while (true) {
                int i7 = i6;
                if (i7 < be.f273d) {
                    graphics.drawImage(f638g, i5, i7, 0);
                    i6 = i7 + height;
                }
            }
            i4 = i5 + width;
        }
    }

    private void F() throws ClassNotFoundException {
        if (bi._a1()) {
            return;
        }
        this.f658a[0] = new bo(0, this, -1, -1);
        this.f658a[1] = new bo(1, this, 61, 0);
        int i2 = 2;
        int i3 = 0;
        while (true) {
            try {
                this.f658a[i2] = new bo(i2, this, 49, 0, bt.f578a[i3]);
                i2++;
                i3 += 3;
            } catch (Exception e2) {
                new StringBuffer().append("no more langs ").append(e2).toString();
                this.f657m = i2 - 2;
                if (this.f657m == 2) {
                    bt.a(0);
                    be.Q = bt.f576a;
                    this.f661k = true;
                    c();
                    return;
                }
                if (this.f657m < 2) {
                    bt.b();
                    this.f661k = true;
                    c();
                    return;
                }
                this.f665r = 49;
                this.T = 0;
                this.U = 0;
                for (int i4 = 0; i4 <= this.f657m; i4++) {
                    b(i4, true);
                }
                b(2);
                s();
                return;
            }
        }
    }

    private void f(boolean z) {
        boolean z2;
        this.f665r = 14;
        this.f666l = false;
        this.f668m = false;
        this.f = z;
        if (this.f) {
            this.f670s = 2;
        } else {
            this.f670s = this.L;
        }
        if (be.d.indexOf("JAD") == -1) {
            if (this.h || be.d.indexOf("NOGPRS") != -1) {
                A();
                return;
            } else {
                this.f628a = new m(new StringBuffer().append("http://get.pipyakas.com/pipyaka/pipyaka.php?p=4&dn=").append(be.f260b).append("&vr=").append(be.f259a).append("&build=1").append("&manufacturer=").append(f.a()).append("&model=").append(f.b()).append("&level_completed=").append((int) be.f293d).append("&hasPointerEvents=").append(w.f736a).append("&cps=").append(bi.f327b).append("&fps=").append(bi.a).toString(), 120000L);
                return;
            }
        }
        this.ae = 3;
        String string = "";
        if (midlet.inst.getAppProperty("country1") != null) {
            int i2 = 0;
            while (midlet.inst.getAppProperty(new StringBuffer().append("country").append(i2 + 1).toString()) != null) {
                i2++;
            }
            z2 = i2 != 0;
            for (int i3 = 0; i3 < i2; i3++) {
                String appProperty = midlet.inst.getAppProperty(new StringBuffer().append("country").append(i3 + 1).toString());
                if (appProperty == null) {
                    z2 = false;
                    break;
                }
                int iIndexOf = appProperty.indexOf(";");
                string = new StringBuffer().append(iIndexOf == -1 ? new StringBuffer().append(string).append(appProperty.trim()).toString() : new StringBuffer().append(string).append(appProperty.substring(0, iIndexOf).trim()).toString()).append(";").append(i3).append(";1;").toString();
                String appProperty2 = midlet.inst.getAppProperty(new StringBuffer().append("country").append(i3 + 1).append("_text1").toString());
                if (appProperty2 == null) {
                    z2 = false;
                    break;
                }
                string = new StringBuffer().append(string).append(appProperty2.trim()).append(" ;").toString();
                String appProperty3 = midlet.inst.getAppProperty(new StringBuffer().append("country").append(i3 + 1).append("_text2").toString());
                if (appProperty3 == null) {
                    z2 = false;
                    break;
                }
                string = new StringBuffer().append(string).append(appProperty3.trim()).append(" ;").toString();
                String appProperty4 = midlet.inst.getAppProperty(new StringBuffer().append("country").append(i3 + 1).append("_number1").toString());
                if (appProperty4 == null) {
                    z2 = false;
                    break;
                }
                string = new StringBuffer().append(string).append(appProperty4.trim()).append(";").toString();
                String appProperty5 = midlet.inst.getAppProperty(new StringBuffer().append("country").append(i3 + 1).append("_number2").toString());
                if (appProperty5 == null) {
                    z2 = false;
                    break;
                }
                string = new StringBuffer().append(string).append(appProperty5.trim()).append(";").toString();
                String appProperty6 = midlet.inst.getAppProperty(new StringBuffer().append("country").append(i3 + 1).append("_cost1").toString());
                if (appProperty6 == null) {
                    z2 = false;
                    break;
                }
                string = new StringBuffer().append(string).append(appProperty6.trim()).append(";").toString();
                String appProperty7 = midlet.inst.getAppProperty(new StringBuffer().append("country").append(i3 + 1).append("_cost2").toString());
                if (appProperty7 == null) {
                    z2 = false;
                    break;
                }
                string = new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(string).append(appProperty7.trim()).append(";").toString()).append("225;").toString()).append('\r').toString();
            }
        } else {
            z2 = false;
        }
        if (!z2) {
            B();
        } else {
            if (m130a(new StringBuffer().append("[Countries]\r").append(string).append("[end]").append('\r').toString())) {
                return;
            }
            B();
        }
    }

    public final void p() {
        a(this.f674a, true, f621a, this.f647c, this.x);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final int m135a() {
        return (!f621a || this.f647c) ? this.f674a.f163a[0] : a[0];
    }

    public final void h(int i2) {
        if (!f621a || this.f647c) {
            int[] iArr = this.f674a.f163a;
            iArr[0] = iArr[0] + i2;
        } else {
            int[] iArr2 = a;
            iArr2[0] = iArr2[0] + i2;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final int m136b() {
        int i2;
        try {
            i2 = Integer.parseInt(this.f686b[9]);
        } catch (Exception unused) {
            i2 = be.X;
        }
        if (i2 == 0) {
            i2 = 250;
        }
        this.af = i2;
        try {
            if (f621a) {
                if (be.f306e[0] >= 700) {
                    i2 += (be.f306e[0] / 50) * 5;
                }
            } else if (be.f295b[0] >= 700) {
                i2 += (be.f295b[0] / 50) * 5;
            }
            return i2;
        } catch (Exception unused2) {
            return i2;
        }
    }

    static boolean a(l lVar) {
        return lVar.f680r;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static int m137a(l lVar) {
        return lVar.ab;
    }

    static int b(l lVar) {
        return lVar.ac;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m138a(l lVar) {
        lVar.E();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static boolean m139b(l lVar) {
        return lVar.f681s;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static bg m140a(l lVar) {
        return lVar.f671a;
    }

    static bg a(l lVar, bg bgVar) {
        lVar.f671a = null;
        return null;
    }

    static boolean c(l lVar) {
        return lVar.f682t;
    }

    static boolean d(l lVar) {
        return lVar.f683u;
    }

    static boolean a(l lVar, boolean z) {
        lVar.f666l = false;
        return false;
    }

    static boolean e(l lVar) {
        return lVar.f684v;
    }

    static boolean b(l lVar, boolean z) {
        lVar.f683u = false;
        return false;
    }

    static boolean c(l lVar, boolean z) {
        lVar.f684v = false;
        return false;
    }

    static void q() {
        z();
    }

    static int a(l lVar, int i2) {
        lVar.M = i2;
        return i2;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    static int m141c(l lVar) {
        return lVar.af;
    }

    static int b(l lVar, int i2) {
        lVar.N = 0;
        return 0;
    }
}
