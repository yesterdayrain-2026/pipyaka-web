/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.bluetooth.LocalDevice
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.rms.RecordStore
 */
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.Vector;
import javax.bluetooth.LocalDevice;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class l
implements j,
Runnable {
    private int x = -1;
    private int y;
    private int z;
    private int A;
    public static int[] a;
    public static int[] b;
    public static int[] c;
    private int B;
    public static boolean a;
    private static boolean e;
    public static int a;
    private boolean f;
    public int b;
    private static int C;
    private static final int[][] a;
    private boolean g;
    private int D;
    private int E = 3;
    private int F;
    private int G;
    public int c;
    private int H = 0;
    private int I = -1;
    private int J = -1;
    private int K;
    private int L = 0;
    private int M;
    private int N;
    public int d;
    public boolean b;
    public ap a;
    private m a;
    private boolean h;
    public static k a;
    public static k b;
    public static k c;
    public static k d;
    public static k e;
    private static k m;
    private static k n;
    private static k o;
    private static k p;
    private static k q;
    public static k f;
    public static k g;
    public static k h;
    private static k r;
    private static k s;
    public static k i;
    public static k j;
    public static k k;
    public static Image a;
    private static Image g;
    private static Image h;
    public static Image b;
    public static Image c;
    public static Image d;
    public static Image e;
    public static Image f;
    public static k l;
    public static int e;
    public static int f;
    public boolean c = -1;
    private boolean i;
    private boolean j;
    public static boolean d;
    private int O;
    private int P;
    public int g = true;
    public int h = false;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public bo[] a;
    private int Q;
    private int R;
    private int S;
    public int n;
    private int T;
    private int U;
    public int o;
    private boolean k;
    private int V;
    private int W;
    private Thread a;
    public int p;
    public int q;
    public int r;
    private boolean l;
    private bo a;
    private boolean m;
    private bo b;
    public int s;
    private bg a;
    public af a;
    private int X;
    public String[] a;
    public az a;
    private int Y;
    private boolean n = false;
    private int Z = 0;
    private boolean o = false;
    private boolean p = false;
    private int aa;
    private String a;
    private boolean q;
    public static int t;
    public static int u;
    private boolean r;
    private int ab;
    private int ac;
    public int v;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private int ad;
    private int ae;
    private Vector a = null;
    public int w;
    private String[] b = false;
    private static String[] c;
    private static String[] d;
    private static boolean w;
    private static String b;
    private int af = 0;

    private void r() {
        try {
            Image image;
            int n2;
            int n3;
            int n4;
            int n5;
            int[] nArray;
            int n6;
            int n7;
            e = be.a("menu/loading_game.png", 34, 34);
            m = be.a("menu/loading_wait.png", 34, 34);
            n = be.a("menu/loading_error.png", 34, 34);
            s = be.a("menu/pages.png", 10, 10);
            c = be.a("menu/signs.png", 18, 18);
            k = be.a("menu/menu_cursor.png", 14, 26);
            l = be.a("menu/skills_shevron.png", 11, 10);
            g = Image.createImage((String)"/menu/transparent.png");
            h = be.a("char_arrows.png", 20, 20);
            r = be.a("menu/small_arrows.png", 5, 5);
            h = Image.createImage((String)"/menu/line.png");
            a = Image.createImage((String)"/menu/fragswin.png");
            try {
                Image image2 = Image.createImage((String)"/menu/weapons.png");
                i = new k(image2, 44, 44);
                n7 = image2.getWidth();
                n6 = image2.getHeight();
                nArray = new int[n7 * n6];
                image2.getRGB(nArray, 0, n7, 0, 0, n7, n6);
                for (int i2 = 0; i2 < n7 * n6; ++i2) {
                    n5 = nArray[i2];
                    n4 = (0xFF000000 & n5) >> 24;
                    n3 = (0xFF0000 & n5) >> 16;
                    n2 = (0xFF00 & n5) >> 8;
                    n5 = 0xFF & n5;
                    n2 = (n3 + n2 + n5) / 3;
                    int n8 = n2 * n2 / 255;
                    n2 = n8;
                    n5 = n8;
                    n2 = n8;
                    n3 = n8;
                    if (n4 < 0) {
                        n4 += 256;
                    }
                    nArray[i2] = n5 + (n2 << 8) + (n3 << 16) + (n4 << 24);
                }
                image = Image.createRGBImage((int[])nArray, (int)n7, (int)n6, (boolean)true);
                j = new k(image, 44, 44);
            }
            catch (Exception exception) {}
            o = be.a("menu/status.png", 22, 22);
            p = be.a("menu/status_bt1.png", 34, 34);
            q = be.a("menu/status_bt2.png", 6, 6);
            f = be.a("menu/big_icons.png", 74, 74);
            d = Image.createImage((String)"/menu/icon_tw.png");
            g = be.a("menu/phone.png", 22, 30);
            try {
                image = Image.createImage((String)"/menu/icons.png");
                a = new k(image, 34, 34);
                n7 = image.getWidth();
                n6 = image.getHeight();
                nArray = new int[n7 * n6];
                image.getRGB(nArray, 0, n7, 0, 0, n7, n6);
                for (int i3 = 0; i3 < n7 * n6; ++i3) {
                    n5 = nArray[i3];
                    n4 = (0xFF000000 & n5) >> 24;
                    n3 = (0xFF0000 & n5) >> 16;
                    n2 = (0xFF00 & n5) >> 8;
                    n5 = 0xFF & n5;
                    n2 = (n3 + n2 + n5) / 3;
                    n5 = n2 = n2 * n2 / 255;
                    n3 = n2;
                    if ((n2 = n2 * 6 / 5) > 255) {
                        n2 = 255;
                    }
                    n3 = (n3 << 1) / 3;
                    n2 = (n2 << 1) / 3;
                    n5 = (n5 << 1) / 3;
                    if (n4 < 0) {
                        n4 += 256;
                    }
                    n4 = n4 * 7 / 10;
                    nArray[i3] = n5 + (n2 << 8) + (n3 << 16) + (n4 << 24);
                }
                Image image3 = Image.createRGBImage((int[])nArray, (int)n7, (int)n6, (boolean)true);
                b = new k(image3, 34, 34);
            }
            catch (Exception exception) {}
            e = Image.createImage((String)"/menu/menu_icons.png");
            c = Image.createImage((String)"/menu/inf.png");
            f = Image.createImage((String)"/menu/menu_arrows.png");
            e = a.getWidth() / 3;
            f = a.getHeight() / 3;
            this.g = e.getWidth() / 10;
            this.h = e.getHeight();
            this.i = (this.g - 34) / 2;
            this.j = (this.h - 34) / 2;
            if (i != null) {
                this.k = (this.g - l.i.c) / 2;
                this.l = (this.h - l.i.d) / 2;
            }
            this.p = f.getWidth() / 4;
            this.q = f.getHeight();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void b() {
        int n2;
        Object var16_9;
        Class<?> clazz;
        this.O = be.c / 6;
        this.P = be.d / 6;
        Object object = this;
        Object object2 = null;
        try {
            String string = "/info.txt";
            clazz = object.getClass();
            InputStream inputStream = null;
            var16_9 = null;
            inputStream = bi._m(clazz, string);
            object2 = new DataInputStream(inputStream);
            object = new byte[((FilterInputStream)object2).available()];
            ((DataInputStream)object2).read((byte[])object);
            object = m.a(new String((byte[])object, "UTF-8"), ";".charAt(0));
            be.b = object[0];
            be.c = object[3];
            be.a = Long.parseLong(object[4]);
            be.d = object[5];
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "load info err " + exception;
        }
        long l2 = be.b > be.a ? be.b : be.a;
        clazz = null;
        long l3 = 0L;
        var16_9 = null;
        l3 = bi._n();
        if (l3 - l2 > 444516352L) {
            be.f = true;
        }
        try {
            ((FilterInputStream)object2).close();
        }
        catch (Exception exception) {}
        bt.a();
        l.x();
        l.y();
        be.f();
        be.b = false;
        this.a = "Cracked by xxjalyy\n\nwap.91soyo.com\n\nPipyakas\n" + be.a.c + "version " + be.a + "\n" + be.b + "\n\n" + be.a.a + "feedback@pipyaki.ru\npipyaki.ru\n\n(c) 2010\nDaSuppaStudios Ltd.";
        this.r();
        bf.a(this);
        this.X = -1;
        this.g();
        this.s = 1;
        object = new aw("settings", true);
        try {
            be.e = ((aw)object).a("rk");
        }
        catch (Exception exception) {
            be.e = "";
        }
        if (be.e == null) {
            be.e = "";
        }
        object2 = be.f;
        String string = "";
        String string2 = "";
        for (n2 = 0; n2 < ((String)object2).length(); ++n2) {
            if (n2 % 2 != 0) continue;
            string = string + (9 - Integer.parseInt(((String)object2).substring(n2, n2 + 1)));
        }
        for (n2 = 0; n2 < string.length(); ++n2) {
            string2 = string2 + (9 - Integer.parseInt(string.substring(string.length() - 1 - n2, string.length() - n2)));
        }
        String string3 = l.a(string2);
        string = "";
        for (int i2 = 0; i2 < be.e.length(); ++i2) {
            if (be.e.charAt(i2) == ' ') continue;
            string = string + be.e.charAt(i2);
        }
        this.g = !string3.equals(string);
        try {
            ((aw)object).b();
        }
        catch (Exception exception) {}
        this.a = new bo[50];
        if (bt.a == -1) {
            this.k = true;
            this.c();
        } else if (bt.a == -2) {
            this.F();
        } else {
            int n3;
            be.Q = n3 = bt.a;
            this.k = true;
            this.c();
        }
        be.d = false;
    }

    private void s() {
        this.V = (this.Q - this.S) * 5;
        this.W = (this.R - this.n) * 5;
    }

    public final void c() {
        try {
            String string = "javax.bluetooth.LocalDevice";
            Object var6_2 = null;
            Class<?> clazz = null;
            clazz = string.equals("XMessage") || string.equals("XConnection") ? null : Class.forName(string);
            LocalDevice.getLocalDevice().getFriendlyName();
        }
        catch (Throwable throwable) {
            d = true;
        }
        l.g(0);
        this.r = 0;
        this.l = false;
        this.m = false;
        this.c = false;
        this.w = -1;
        this.a[0] = new bo(0, this, -1, -1);
        int n2 = 3;
        this.a[1] = new bo(1, this, 1, 0);
        this.a[2] = new bo(2, this, 3, 0);
        if (be.d > 0) {
            this.a[3] = new bo(3, this, 17, 1);
            ++n2;
        }
        this.L = -1;
        if (this.g) {
            this.a[n2] = new bo(n2, this, 14, 0);
            this.L = n2++;
        }
        int n3 = n2;
        this.a[n2] = new bo(n2, this, 9, 0);
        int n4 = ++n2;
        this.a[n2] = new bo(n2, this, 38, 0);
        this.a[++n2] = new bo(n2, this, 10, n3);
        this.a[++n2] = new bo(n2, this, 24, n3);
        this.a[++n2] = new bo(n2, this, 11, n3);
        this.a[++n2] = new bo(n2, this, 18, n3);
        int n5 = ++n2;
        this.a[n2] = new bo(n2, this, 26, 2);
        this.z = ++n2;
        this.a[n2] = new bo(n2, this, 5, 2);
        this.B = ++n2;
        this.a[n2] = new bo(n2, this, 64, 2);
        this.a[++n2] = new bo(n2, this, 33, 2);
        this.a[++n2] = new bo(n2, this, 35, n4);
        this.a[++n2] = new bo(n2, this, 13, n4);
        this.a[++n2] = new bo(n2, this, 29, n5);
        this.a[++n2] = new bo(n2, this, 28, n5);
        int n6 = ++n2;
        this.a[n2] = new bo(n2, this, 56, n5);
        this.d = ++n2;
        this.a[n2] = new bo(n2, this, 15, n4);
        this.a[++n2] = new bo(n2, this, 16, 0);
        ++n2;
        if (q.b) {
            this.a[n2] = new bo(n2, this, 60, n3);
            ++n2;
        }
        this.a[n2] = new bo(n2, this, 47, n3);
        this.a[++n2] = new bo(n2, this, 43, n3);
        this.a[++n2] = new bo(n2, this, 37, n3);
        this.a[++n2] = new bo(n2, this, 25, n3);
        ++n2;
        if (be.d.indexOf("NOF") == -1 && !be.c.equals("")) {
            this.a[n2] = new bo(n2, this, 55, n4);
            ++n2;
        }
        this.y = n2;
        this.a[n2] = new bo(n2, this, 4, n5);
        this.a[n2 + 1] = new bo(n2 + 1, this, 58, 2);
        this.a[n2 + 2] = new bo(n2 + 2, this, 27, n6);
        this.a[n2 + 3] = new bo(n2 + 3, this, 57, n6);
        this.a[n2 + 4] = new bo(n2 + 4, this, 59, n6);
        this.a[n2 + 5] = new bo(n2 + 5, this, 30, n6);
        this.m = (n2 += 6) - 1;
        this.o = -1;
        this.T = 0;
        this.U = 0;
        for (n2 = 0; n2 <= this.m; ++n2) {
            this.b(n2, true);
        }
        if (this.s > 0) {
            this.b(this.s);
        }
        this.s();
    }

    private void b(int n2, boolean bl2) {
        if (this.a[n2].i >= 0 && bl2) {
            this.a[n2].k = this.a[this.a[n2].i].k + 1;
        }
        if (this.a[n2].k == 0 || this.a[n2].i < 0) {
            this.a[n2].a = 0;
            this.a[n2].b = 0;
            return;
        }
        if (this.a[n2].k % 2 == 1) {
            this.a[n2].a = this.a[this.a[n2].i].a;
            if (this.a[this.a[n2].i].l == 0) {
                this.a[this.a[n2].i].l = this.a[this.a[n2].i].c() / 2 + 8;
            }
            this.a[n2].b = this.a[this.a[n2].i].b + this.a[this.a[n2].i].l + this.a[n2].c() / 2;
            ++this.a[this.a[n2].i].j;
            this.a[this.a[n2].i].l += this.a[n2].c() + -4;
            return;
        }
        this.a[n2].b = this.a[this.a[n2].i].b;
        if (this.a[this.a[n2].i].l == 0) {
            this.a[this.a[n2].i].l = this.a[this.a[n2].i].a() / 2 + 8;
        }
        this.a[n2].a = this.a[this.a[n2].i].a + this.a[this.a[n2].i].l + this.a[n2].a() / 2;
        ++this.a[this.a[n2].i].j;
        this.a[this.a[n2].i].l += this.a[n2].a() + -4;
    }

    public final void a(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        if (be.d) {
            be.p = true;
            w.a(graphics);
            return;
        }
        if (this.r == 34) {
            int n5;
            int n6;
            be.a.a(graphics);
            int n7 = this.R;
            for (int i2 = 1; i2 <= this.U; ++i2) {
                n6 = this.Q;
                for (n5 = 1; n5 <= this.T; ++n5) {
                    int n8 = n5 == 1 ? 0 : (n5 == this.T ? e << 1 : e);
                    int n9 = i2 == 1 ? 0 : (i2 == this.U ? f << 1 : f);
                    graphics.drawRegion(a, n8, n9, e, f, 0, n6, n7, 0);
                    if (n5 == this.T && i2 == this.U) {
                        bi.f = this.Q;
                        bi.g = this.R;
                        bi.h = n6 - e;
                        bi.i = n7 - n9 - f;
                    }
                    n6 += e;
                }
                n7 += f;
            }
            if (this.o != -1) {
                l.i.a = this.a[this.o].e > 0 || this.a[this.o].e == -1 ? 2 : 3;
                i.a(this.F + this.Q - this.S, this.G + this.R - this.n);
                i.a(graphics);
            }
            for (n5 = 1; n5 <= this.m; ++n5) {
                if (n5 < this.D * 9 + 1 || n5 > this.D * 9 + 9 || !this.a[n5].b()) continue;
                this.a[n5].a(graphics, this.Q - this.S, this.R - this.n);
            }
            n6 = this.Q + (this.T * e - l.s.c * this.E - this.E + 1) / 2;
            n7 = this.R + this.U * f - l.s.d - 10;
            if (n7 + l.s.d + 1 > be.d) {
                n7 = be.d - l.s.d - 1;
            }
            for (n5 = 0; n5 < this.E; ++n5) {
                l.s.a = n5 == this.D ? 0 : 1;
                s.a(n6, n7);
                s.a(graphics);
                n6 += l.s.c + 1;
            }
            return;
        }
        graphics.setColor(0);
        graphics.fillRect(0, 0, be.c, be.d);
        if (this.k) {
            graphics.drawImage(b, (be.c - b.getWidth()) / 2, (be.d - b.getHeight()) / 2, 0);
        } else {
            graphics.drawImage(b, this.V / 10 + (be.c - b.getWidth()) / 2, this.W / 10 + (be.d - b.getHeight()) / 2, 0);
        }
        if (this.r == 33 || this.r == 53 || this.r == 55 && this.a == null) {
            bf.a.a(graphics, this.Q, this.R);
            bf.a(graphics);
            return;
        }
        if (this.r == 15) {
            this.aa = be.a.a(graphics, this.a, be.c / 2, this.Y, be.c - 4, 2);
            if (this.aa < 0) {
                this.Y = be.d - 1;
            }
            return;
        }
        if (this.o != -1) {
            if (be.p) {
                be.p = false;
            }
            for (n4 = 1; n4 <= this.m; ++n4) {
                if (!this.a[n4].b()) continue;
                this.a[n4].a(graphics, this.Q, this.R);
            }
        }
        if (this.l) {
            this.a.a(graphics, 0, 0);
        }
        if (this.m) {
            this.b.a(graphics, 0, 0);
        }
        n4 = -1;
        if ((this.r == 5 || this.r == 8) && this.a != null) {
            if (!this.a.a) {
                switch (this.a.a) {
                    case 1: {
                        n4 = 0;
                        break;
                    }
                    case 3: 
                    case 4: {
                        n4 = 1;
                        break;
                    }
                    case 5: {
                        n4 = 2;
                    }
                    default: {
                        break;
                    }
                }
            }
        } else if (this.r == 4 && this.a != null) {
            af af2 = this.a;
            if (!af2.b) {
                int n10 = -1;
                ++this.J;
                if (this.J > 4) {
                    this.J = 0;
                }
                n3 = this.J;
                switch (this.a.a) {
                    case 0: 
                    case 1: {
                        n10 = this.a.a();
                        if (n10 <= 7) break;
                        n10 = 7;
                        break;
                    }
                    case 3: 
                    case 4: {
                        n10 = this.a.a();
                        if (n10 <= 7) break;
                        n10 = 7;
                    }
                }
                if (n10 != -1) {
                    n2 = be.c - l.p.c - 12;
                    l.p.a = n10;
                    p.a(n2, 12);
                    p.a(graphics);
                    if (n10 != 7) {
                        l.q.a = n3;
                        q.a(n2 + a[n10][0], 12 + a[n10][1]);
                        q.a(graphics);
                    }
                }
                if (be.h && this.a.a == 1) {
                    if (bt.a) {
                        graphics.setColor(255, 255, 255);
                        a.a(graphics, bt.b(15) + "\n" + bt.b(16) + " " + this.a.a(), 6, 22 + l.d.d, be.c - 12, 0);
                    } else {
                        be.a.a(graphics, bt.b(15) + "\n" + bt.b(16) + " " + this.a.a(), 6, 22 + l.d.d, be.c - 12, 0);
                    }
                }
            }
        } else if (this.r == 13 && this.X == -1) {
            n4 = 4;
        } else if (this.r == 14 && this.X == -1 && this.a != null) {
            n4 = 4;
        } else if ((this.r == 52 || this.r == 55 && this.a != null) && this.X == -1) {
            n4 = 6;
        } else if (this.r == 70) {
            l.a(graphics, 1, "Old version! Please update (menu or wap.pipyaki.ru)", true);
        } else if (this.r == 71) {
            l.a(graphics, 1, "Server is old! Please update it (menu or wap.pipyaki.ru)", true);
        } else if (this.r == 32) {
            l.a(graphics, 0, bt.b(24), be.h);
        } else if (this.r == 25) {
            l.a(graphics, 0, bt.b(37), true);
        } else if (this.r == 63) {
            l.a(graphics, 4, bt.b(20), be.h);
        } else if (this.r == 46) {
            l.a(graphics, 3, bt.b(22), be.h);
        } else if (this.r == 45) {
            if (this.ad == 2) {
                l.a(graphics, 1, bt.b(23), be.h);
            } else {
                l.a(graphics, 3, bt.b(21), be.h);
            }
        } else if (this.r == 42 && this.w == 7) {
            n4 = 10;
        }
        if (n4 != -1) {
            ++this.J;
            if (this.J > 11) {
                this.J = 0;
            }
            if (n4 == 2) {
                l.m.a = this.J;
                m.a(be.c - l.m.c - 12, 12);
                m.a(graphics);
            } else {
                l.d.a = this.J;
                d.a(be.c - l.d.c - 12, 12);
                d.a(graphics);
            }
            if (n4 != 10) {
                l.o.a = n4;
                o.a(be.c - l.d.c - 12 + (l.d.c - l.o.c) / 2, 12 + (l.d.d - l.o.d) / 2);
                o.a(graphics);
            }
            if (be.h && this.r == 5 && this.a != null && !this.a.a && this.a.a == 1 && this.a.a() == 0) {
                if (bt.a) {
                    graphics.setColor(255, 255, 255);
                    a.a(graphics, bt.b(17), be.c / 2, 22 + l.d.d, be.c - 12, 2);
                } else {
                    be.a.a(graphics, bt.b(17), be.c / 2, 22 + l.d.d, be.c - 12, 2);
                }
            }
        }
        if (this.X != -1) {
            n4 = this.X == 0 || this.X == 1 || this.X == 2 || this.X == 3 || this.X == 4 || this.X == 5 ? 3 : (this.X == 6 || this.X == 7 ? 5 : (this.X == 9 ? 9 : (this.X == 12 ? 7 : (this.X == 10 ? 8 : 10))));
            ++this.J;
            if (this.J > 11) {
                this.J = 0;
            }
            l.n.a = this.J;
            n.a(be.c - l.n.c - 12, 12);
            n.a(graphics);
            l.o.a = n4;
            o.a(be.c - l.d.c - 12 + (l.d.c - l.o.c) / 2, 12 + (l.d.d - l.o.d) / 2);
            o.a(graphics);
        }
        if (this.a()) {
            l.r.a = 0;
            r.a(be.c - 6, 1);
            r.a(graphics);
            l.r.a = 1;
            r.a(be.c - 6, be.d - 6);
            r.a(graphics);
        }
        if (this.o > 0) {
            String string;
            if (this.r == 42 && this.w == 0) {
                String string2 = "^40~" + this.a();
                n3 = h.getWidth() / 3;
                n2 = bt.a ? a.b(string2, n3) : be.a.a(string2, n3);
                l.a(graphics, n3, be.a.a() + 8);
                a.b(graphics, string2, 4, be.d - n2 - 2, 0);
                if (this.M > 0) {
                    string2 = bq.a(0) + be.a.c + "+" + this.M;
                    be.a.a(graphics, string2, 4, be.d - be.a.a() - 2 - this.N, -1, 0);
                }
                string2 = "";
                if (this.a[this.o].a()) {
                    if (this.a[this.o].h == 42) {
                        if (this.o < 14 + t - 1) {
                            n4 = this.o - t + 1;
                            string2 = be.c > 132 ? bq.a[n4] + bq.a(n4) + " = " + bq.c[n4] + bq.a(0) : bq.c[n4] + bq.a(0);
                        } else {
                            n4 = this.o - t - 14 + 1;
                            string2 = be.c > 132 ? bq.b[n4] + bq.b(n4) + " = " + bq.d[n4] + bq.a(0) : bq.d[n4] + bq.a(0);
                        }
                    } else if (this.a[this.o].h == 36) {
                        string2 = 100 + bq.a(0);
                    }
                }
                if (this.a[this.o].h == 39) {
                    string2 = "+" + bq.a(0);
                }
                if (!string2.equals("")) {
                    be.a.a(graphics, string2, be.c - 4, be.d - be.a.a() - 2, -1, 1);
                }
                return;
            }
            if (be.h && !(string = this.a[this.o].b()).equals("") && !string.equals("_")) {
                if (bt.a) {
                    // empty if block
                }
                n3 = be.a.getHeight();
                l.a(graphics, 0, n3 + 8);
                graphics.setColor(255, 255, 255);
                graphics.drawString(string, be.c / 2, be.d - n3 - 2, 17);
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void d() {
        block68: {
            int n2;
            int n3;
            block72: {
                block71: {
                    block70: {
                        int n4;
                        if (be.d) {
                            return;
                        }
                        if (this.r == 33 || this.r == 53 || this.r == 55 && this.a == null) {
                            bf.a.a();
                            bf.a();
                        } else if (this.r == 15) {
                            int n5;
                            if (!this.n) {
                                --this.Y;
                                return;
                            }
                            if (this.aa < be.d) {
                                n5 = (be.d - this.aa) / 2;
                            } else {
                                if (this.p && this.Z < 0) {
                                    if (this.Z > -20) {
                                        this.Z = this.Z * 3 / 2 - 1;
                                    }
                                } else if (this.o && this.Z > 0) {
                                    if (this.Z < 20) {
                                        this.Z = this.Z * 3 / 2 + 1;
                                    }
                                } else {
                                    this.Z = (this.Z << 1) / 3;
                                    if (this.Z == 0) {
                                        if (this.p) {
                                            this.Z = -1;
                                        } else if (this.o) {
                                            this.Z = 1;
                                        }
                                    }
                                }
                                this.Y += this.Z;
                                if (this.Y + this.aa < be.d - be.a.a()) {
                                    n5 = be.d - be.a.a() - this.aa;
                                } else if (this.Y > be.a.a()) {
                                    n5 = be.a.a();
                                } else {
                                    n5 = this.Y;
                                    this.q = true;
                                }
                            }
                            if (this.q) {
                                this.Y = n5;
                                return;
                            }
                            this.Y = (n5 + this.Y) / 2;
                            return;
                        }
                        n3 = this.Q;
                        n2 = this.R;
                        if (this.Q != this.S) {
                            n4 = (this.S - this.Q) / 4;
                            if (n4 == 0) {
                                n4 = this.Q > this.S ? -1 : 1;
                            }
                            this.Q += n4;
                        }
                        if (this.R != this.n) {
                            n4 = (this.n - this.R) / 4;
                            if (n4 == 0) {
                                n4 = this.R > this.n ? -1 : 1;
                            }
                            this.R += n4;
                        }
                        this.V += (this.Q - n3) * 5;
                        this.W += (this.R - n2) * 5;
                        if (this.o != -1) {
                            for (n4 = 1; n4 <= this.m; ++n4) {
                                if (!this.a[n4].b()) continue;
                                this.a[n4].a();
                            }
                        }
                        if (this.l) {
                            this.a.a();
                        }
                        if (this.m) {
                            this.b.a();
                        }
                        if (this.a() && this.Q == this.S && this.R == this.n) {
                            if (this.p && this.Z < 0) {
                                if (this.Z > -20) {
                                    this.Z = this.Z * 3 / 2 - 1;
                                }
                            } else if (this.o && this.Z > 0) {
                                if (this.Z < 20) {
                                    this.Z = this.Z * 3 / 2 + 1;
                                }
                            } else {
                                this.Z = (this.Z << 1) / 3;
                                if (this.Z == 0) {
                                    if (this.p) {
                                        this.Z = -1;
                                    } else if (this.o) {
                                        this.Z = 1;
                                    }
                                }
                            }
                            this.n += this.Z;
                            if (this.n > 0) {
                                this.n = 0;
                            }
                            if (this.n < be.d - this.c()) {
                                this.n = be.d - this.c();
                            }
                            this.R = this.n;
                            if (this.Z < 0) {
                                if (this.o != 3 && this.a[3].e() + this.R - this.a[3].b() / 2 < be.d) {
                                    this.o = 3;
                                }
                            } else if (this.Z > 0 && this.o != 2) {
                                this.Z = 0;
                                this.p = false;
                                this.o = false;
                                this.o = 2;
                            }
                        }
                        if (this.r != 13) break block70;
                        if (this.a != null && this.a.a) {
                            String string = this.a.a;
                            this.a = null;
                            this.l = false;
                            if (string == null) {
                                this.a(7);
                                break block68;
                            } else {
                                Object var4_8 = null;
                                long l2 = 0L;
                                Object var7_10 = null;
                                be.b = l2 = bi._n();
                                if (string.equals("no")) {
                                    be.f = false;
                                    l.k();
                                    this.r = 0;
                                    this.a(8);
                                    break block68;
                                } else {
                                    be.f = true;
                                    l.k();
                                    this.a(string, true);
                                }
                            }
                        }
                        break block68;
                    }
                    if (this.r != 14) break block71;
                    if (this.a != null && this.a.a) {
                        if (this.a.a == null) {
                            this.A();
                            break block68;
                        } else {
                            Object object;
                            block69: {
                                object = this.a.a;
                                this.a = null;
                                String string = object;
                                object = this;
                                this.ae = 0;
                                if (string != null) {
                                    try {
                                        string = new String(string.getBytes(), "UTF-8");
                                        if (!l.b(string) || !super.a(string)) break block69;
                                        break block68;
                                    }
                                    catch (Exception exception) {}
                                }
                            }
                            super.A();
                        }
                    }
                    break block68;
                }
                if (this.r != 52 || this.a == null) break block72;
                if (this.a.a == 2) {
                    this.w = !this.f ? 3 : 7;
                    this.C();
                    break block68;
                } else if (this.a.a == 1) {
                    this.r = this.f ? 42 : 0;
                    this.a = null;
                    this.a(12);
                }
                break block68;
            }
            if (this.r == 55 && this.a != null) {
                if (this.a.a != 0) {
                    this.r = 0;
                    this.b(this.o);
                    if (this.a.a == 1) {
                        this.a(12);
                    }
                    this.a = null;
                }
            } else if (this.r == 34 && this.o != -1) {
                n3 = (this.a[this.o].d() - this.F) / 2;
                n2 = (this.a[this.o].e() - this.G) / 2;
                this.F = n3 == 0 ? this.a[this.o].d() : (this.F += n3);
                this.G = n2 == 0 ? this.a[this.o].e() : (this.G += n2);
            }
        }
        if (this.r != 34 && this.H > 0) {
            --this.H;
            if (this.H <= 0) {
                this.H = 4;
                this.c(this.I, false);
            }
        }
        if (this.r != 42) return;
        if (this.M <= 0) return;
        ++this.N;
        if (this.N <= 40) return;
        this.M = 0;
    }

    private void c(int n2, boolean bl2) {
        if (this.o == -1 || n2 == -1) {
            return;
        }
        this.X = -1;
        if (this.a[this.o].c()) {
            if (this.a[this.o].k % 2 == 1) {
                if (n2 == 1) {
                    this.a[this.o].a(-1, false);
                    return;
                }
                if (n2 == 3) {
                    this.a[this.o].a(1, false);
                    return;
                }
            } else {
                if (n2 == 2) {
                    this.a[this.o].a(1, false);
                    return;
                }
                if (n2 == 0) {
                    this.a[this.o].a(-1, false);
                    return;
                }
            }
        }
        if (this.k) {
            this.b(this.o);
        }
        if (this.r == 34) {
            be.a.a(be.e, 1);
            this.a((int)be.a[n2], be.b[n2]);
            return;
        }
        if (n2 == 2) {
            this.a(-1, 1, bl2, this.o);
            return;
        }
        if (n2 == 0) {
            this.a(1, 1, bl2, this.o);
            return;
        }
        if (n2 == 1) {
            this.a(-1, 0, bl2, this.o);
            return;
        }
        if (n2 == 3) {
            this.a(1, 0, bl2, this.o);
        }
    }

    private void a(int n2, int n3) {
        int n4 = 1 + this.D * 9;
        int n5 = (this.o - n4) % 3 + n2;
        int n6 = (this.o - n4) / 3 + n3;
        if (n5 >= 3) {
            n5 = 0;
        }
        if (n6 >= 3) {
            n6 = 0;
        }
        if (n5 < 0) {
            n5 = 2;
        }
        if (n6 < 0) {
            n6 = 2;
        }
        if ((n4 = n6 * 3 + n5 + n4) <= 0 || n4 > this.m) {
            return;
        }
        if (!this.a[n4].b()) {
            this.o = n4;
            this.a(n2, n3);
            return;
        }
        this.b(n4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(int n2, int n3, boolean bl2, int n4) {
        int n5;
        while (true) {
            this.k = false;
            if (this.a[n4].k % 2 == n3) {
                n5 = n4;
                do {
                    n5 += n2;
                    if (this.a[this.a[n4].i].k == 0) {
                        if (n5 <= 0) {
                            if (!bl2) {
                                return;
                            }
                            n5 = this.m;
                            continue;
                        }
                        if (n5 <= this.m) continue;
                        if (!bl2) {
                            return;
                        }
                        n5 = 1;
                        continue;
                    }
                    if (n5 > 0 && n5 <= this.m) continue;
                    if (this.a[n4].i == 0) {
                        if (!bl2) {
                            return;
                        }
                        n5 = n2 > 0 ? this.c(this.a[n4].i) : this.d(this.a[n4].i);
                    } else {
                        if (!bl2 && n5 > this.m) {
                            return;
                        }
                        this.D();
                        n5 = this.a[n4].i;
                    }
                    break;
                } while (this.a[n5].i != this.a[n4].i);
            } else {
                if (!bl2) {
                    return;
                }
                if (this.a[n4].j == 0) {
                    if (n2 < 0) {
                        n5 = this.a[n4].i <= 0 ? this.c(0) : this.a[n4].i;
                    } else {
                        if (this.a[n4].i < 0) return;
                        n5 = this.d(this.a[n4].i);
                    }
                } else {
                    n5 = n2 > 0 ? this.c(n4) : this.d(n4);
                }
            }
            if (!this.a[n5].d() && this.a[n5].h != 54 && this.a[n5].b()) break;
            n4 = n5;
        }
        be.a.a(be.e, 1);
        this.b(n5);
    }

    private void i(int n2) {
        Object var2_2 = null;
        if (bi._a1()) {
            return;
        }
        this.a[n2].a(this.a[n2].a);
        this.a[n2].b(this.a[n2].b);
        if (this.a[n2].k != 0) {
            if (this.a[n2].k % 2 == 1) {
                this.a[n2].b(this.a[this.a[n2].i].b + this.a[this.a[n2].i].c() + 8);
                return;
            }
            this.a[n2].a(this.a[this.a[n2].i].a + this.a[this.a[n2].i].a() + 8);
        }
    }

    public final void b(int n2) {
        l l2;
        int n3;
        if (n2 == -1) {
            this.o = n2;
            return;
        }
        if (this.r == 34) {
            this.o = n2;
            return;
        }
        int n4 = 0;
        if (this.o > 0 && this.o != n2) {
            for (n4 = 1; n4 <= this.m; ++n4) {
                if (this.a[n2].i != this.o && this.a[n4].i == this.o) {
                    n3 = n4;
                    l2 = this;
                    this.a[n3].m = 0;
                    l2.a[n3].b = true;
                    l2.a[n3].a = l2.a[l2.a[n3].i].a;
                    l2.a[n3].b = l2.a[l2.a[n3].i].b;
                    if (l2.a[n3].k != 0) {
                        if (l2.a[n3].k % 2 == 1) {
                            l2.a[n3].b = l2.a[l2.a[n3].i].b + l2.a[l2.a[n3].i].b() + 8;
                        } else {
                            l2.a[n3].a = l2.a[l2.a[n3].i].a + l2.a[l2.a[n3].i].a() + 8;
                        }
                    }
                }
                this.a[n4].n = 0;
            }
            n4 = this.a[this.o].i == n2 ? 1 : 0;
        }
        this.o = n2;
        this.S = be.c / 2 - this.a[this.o].a;
        this.n = be.d / 2 - this.a[this.o].b;
        if (n4 == 0) {
            this.a[this.o].j = 0;
            this.a[this.o].l = 0;
            for (n4 = 1; n4 <= this.m; ++n4) {
                if (this.a[n4].i != this.o) continue;
                this.b(n4, false);
                this.i(n4);
            }
        }
        l2 = this;
        this.T = 0;
        l2.U = 0;
        for (n3 = 1; n3 <= l2.m; ++n3) {
            if (!l2.a[n3].b()) continue;
            if (l2.a[n3].a + l2.a[n3].a() / 2 > l2.T) {
                l2.T = l2.a[n3].a + l2.a[n3].a() / 2;
            }
            if (l2.a[n3].b + l2.a[n3].b() / 2 <= l2.U) continue;
            l2.U = l2.a[n3].b + l2.a[n3].b() / 2;
        }
        n3 = n2;
        l2 = this;
        if (l2.a[n3].k % 2 == 1) {
            n2 = l2.a(n3);
            if (n2 != -1) {
                l2.a[n2].n = 2;
            }
            if ((n2 = l2.b(n3)) != -1) {
                l2.a[n2].n = 4;
            }
            if ((n2 = l2.c(n3)) != -1) {
                l2.a[n2].n = 1;
            }
        } else {
            n2 = l2.a(n3);
            if (n2 != -1) {
                l2.a[n2].n = 3;
            }
            if ((n2 = l2.b(n3)) != -1) {
                l2.a[n2].n = 1;
            }
            if ((n2 = l2.c(n3)) != -1) {
                l2.a[n2].n = 4;
            }
        }
        if (this.r == 0 || this.r == 42) {
            if (this.w == 2 && this.T > be.c || this.w != 2) {
                if (this.T + this.S < be.c - this.O) {
                    this.S = be.c - this.O - this.T;
                }
                if (this.a[1].a + this.S - this.a[1].a() / 2 > this.O) {
                    this.S = this.O - this.a[1].a + this.a[1].a() / 2;
                }
            }
            if (this.U + this.n < be.d - this.P) {
                this.n = be.d - this.P - this.U;
            }
            if (this.a[1].b + this.n - this.a[1].b() / 2 > this.P) {
                this.n = this.P - this.a[1].b + this.a[1].b() / 2;
            }
        }
        if (this.a[this.o].h == 36) {
            this.S -= 30;
            if (this.a[this.o].d() + this.S - this.a[this.o].a() / 2 < 10) {
                this.S = this.a[this.o].a() / 2 - this.a[this.o].d() + 10;
            }
        } else {
            String string = this.a[this.o].a();
            if (!string.equals("") && this.a[this.o].k % 2 == 1) {
                this.S -= be.a.a(string) / 2 + 2;
                if (this.a[this.o].c()) {
                    this.S -= 12;
                }
                if (this.a[this.o].d() + this.S - this.a[this.o].a() / 2 < 10) {
                    this.S = this.a[this.o].a() / 2 - this.a[this.o].d() + 10;
                }
            }
        }
        if (this.a[this.o].c()) {
            this.a[this.o].b();
        }
    }

    private int a(int n2) {
        for (int i2 = n2 - 1; i2 > 0; --i2) {
            if (this.a[n2].i != this.a[i2].i) continue;
            return i2;
        }
        return this.a[n2].i;
    }

    private int b(int n2) {
        for (int i2 = n2 + 1; i2 <= this.m; ++i2) {
            if (this.a[n2].i != this.a[i2].i) continue;
            return i2;
        }
        return -1;
    }

    private int c(int n2) {
        for (int i2 = 1; i2 <= this.m; ++i2) {
            if (this.a[i2].i != n2 || !this.a[i2].b() || this.a[i2].d()) continue;
            return i2;
        }
        return -1;
    }

    private int d(int n2) {
        for (int i2 = this.m; i2 > 0; --i2) {
            if (this.a[i2].i != n2 || !this.a[i2].b() || this.a[i2].d()) continue;
            return i2;
        }
        return -1;
    }

    public final void e() {
        this.o = false;
        this.p = false;
        this.Z = 0;
        if (this.o != -1) {
            this.a(this.a[this.o]);
        }
    }

    private void t() {
        be.d = true;
        this.f();
        l.z();
        midlet.inst.exit();
    }

    public final void a(int n2, boolean bl2, boolean bl3) {
        if (be.e >= 3) {
            int n3;
            aw aw2 = new aw("settings", true);
            try {
                be.e = aw2.a("rk");
            }
            catch (Exception exception) {
                be.e = "";
            }
            if (be.e == null) {
                be.e = "";
            }
            String string = be.f;
            String string2 = "";
            String string3 = "";
            for (n3 = 0; n3 < string.length(); ++n3) {
                if (n3 % 2 != 0) continue;
                string2 = string2 + (9 - Integer.parseInt(string.substring(n3, n3 + 1)));
            }
            for (n3 = 0; n3 < string2.length(); ++n3) {
                string3 = string3 + (9 - Integer.parseInt(string2.substring(string2.length() - 1 - n3, string2.length() - n3)));
            }
            String string4 = l.a(string3);
            string2 = "";
            for (int i2 = 0; i2 < be.e.length(); ++i2) {
                if (be.e.charAt(i2) == ' ') continue;
                string2 = string2 + be.e.charAt(i2);
            }
            try {
                aw2.b();
            }
            catch (Exception exception) {}
            if (!string4.equals(string2)) {
                this.o();
                return;
            }
        }
        be.d = true;
        be.a.repaint();
        this.ab = n2;
        this.r = false;
        new al(this).start();
    }

    private void a(bo object) {
        int n2;
        if (object != null) {
            if (!((bo)object).a()) {
                be.a.a(be.w, 1);
                return;
            }
            this.j = false;
            this.X = -1;
            if (((bo)object).h == 10) {
                if (((bo)object).e == 0) {
                    be.i = true;
                    if (be.R == 0) {
                        ((bo)object).a(1, true);
                    } else {
                        ((bo)object).a(be.R / 10, true);
                    }
                    this.n();
                    return;
                }
                ((bo)object).e = 0;
                be.i = false;
                ((bo)object).c = true;
                be.a.d();
                return;
            }
            if (((bo)object).h == 24) {
                if (((bo)object).e == 0) {
                    be.j = true;
                    if (be.S == 0) {
                        ((bo)object).a(1, true);
                    } else {
                        ((bo)object).a(be.S / 10, true);
                    }
                } else {
                    ((bo)object).e = 0;
                    be.j = false;
                    ((bo)object).c = true;
                    if (be.a != null) {
                        be.a.b();
                    }
                }
                if (be.a != null && be.a() > 0) {
                    be.a.a(be.f, 1);
                }
                return;
            }
            if (((bo)object).h != 17 && ((bo)object).c()) {
                be.a.a(be.f, 1);
                ((bo)object).a(1, true);
                return;
            }
            be.a.a(be.f, 1);
            if (this.k) {
                this.k = false;
            }
            n2 = ((bo)object).h;
        } else {
            n2 = this.x;
        }
        switch (n2) {
            case 64: {
                if (object != null) {
                    this.A = ((bo)object).g;
                }
                l.y();
                this.a(null, false, true, false, -1);
                return;
            }
            case 25: {
                this.r = 25;
                this.j(2);
                this.c(0);
                this.s = this.o;
                this.o = -1;
                return;
            }
            case 0: {
                if (this.r == 70 || this.r == 71) {
                    this.l = false;
                    this.m = false;
                    this.r = 0;
                    this.b(this.s);
                    return;
                }
                if (this.r == 25) {
                    object = this;
                    be.d = true;
                    w.a.repaint();
                    new bm((l)object).start();
                    be.d = false;
                    object = this;
                    be.d = true;
                    w.a.repaint();
                    new bk((l)object).start();
                    be.d = false;
                    this.r = 0;
                    return;
                }
                if (this.r == 32) {
                    this.s = 1;
                    this.k(-1);
                    return;
                }
                if (this.r == 45) {
                    if (be.e >= 3) {
                        int n3;
                        object = new aw("settings", true);
                        try {
                            be.e = ((aw)object).a("rk");
                            ((aw)object).b();
                        }
                        catch (Exception exception) {
                            be.e = "";
                        }
                        if (be.e == null) {
                            be.e = "";
                        }
                        String string = be.f;
                        String string2 = "";
                        String string3 = "";
                        for (n3 = 0; n3 < string.length(); ++n3) {
                            if (n3 % 2 != 0) continue;
                            string2 = string2 + (9 - Integer.parseInt(string.substring(n3, n3 + 1)));
                        }
                        for (n3 = 0; n3 < string2.length(); ++n3) {
                            string3 = string3 + (9 - Integer.parseInt(string2.substring(string2.length() - 1 - n3, string2.length() - n3)));
                        }
                        String string4 = l.a(string3);
                        string2 = "";
                        for (int i2 = 0; i2 < be.e.length(); ++i2) {
                            if (be.e.charAt(i2) == ' ') continue;
                            string2 = string2 + be.e.charAt(i2);
                        }
                        try {
                            ((aw)object).b();
                        }
                        catch (Exception exception) {}
                        if (string4.equals(string2)) {
                            this.k(be.e);
                            break;
                        }
                        this.k(-3);
                        return;
                    }
                    this.k(be.e);
                    return;
                }
                if (this.r != 46) break;
                this.k(-2);
                return;
            }
            case 2: {
                this.r = 0;
                this.l = false;
                this.m = false;
                this.b(this.s);
                return;
            }
            case 1: 
            case 17: {
                byte by = be.e;
                l.x();
                be.e = by;
                this.a(be.e, false, false);
                return;
            }
            case 4: {
                if (object != null) {
                    this.A = ((bo)object).g;
                    this.a(null, false, true, false, 4);
                    return;
                }
                this.r = 4;
                this.j(22);
                this.c(23);
                this.s = this.y;
                this.v();
                be.a = new bi();
                bi.a = this.a[be.U] + ".map";
                bi.b = true;
                bi.e = 1;
                l.k();
                be.a.a = this.a = new ad(be.a, this);
                return;
            }
            case 5: {
                if (object != null) {
                    this.A = ((bo)object).g;
                    this.a(null, false, true, false, 5);
                    return;
                }
                this.r = 5;
                this.j(19);
                this.s = this.z;
                this.v();
                be.a = new bi();
                bi.b = false;
                bi.e = 1;
                l.k();
                be.a.a = this.a = new bd(be.a, this);
                return;
            }
            case 16: {
                this.t();
                return;
            }
            case 19: {
                this.b(false, false);
                return;
            }
            case 20: {
                this.m = false;
                this.v();
                this.a.a();
                return;
            }
            case 21: {
                this.m = false;
                this.j = true;
                this.c = this.o;
                this.a.a(this.o - 1);
                return;
            }
            case 22: {
                this.a(false, false);
                return;
            }
            case 23: {
                this.l = false;
                this.m = false;
                this.a.b();
                return;
            }
            case 31: {
                this.u();
                return;
            }
            case 32: {
                if (this.r == 63) {
                    this.r = 0;
                    this.l = false;
                    this.m = false;
                    this.b(this.L);
                    this.s();
                    return;
                }
                this.r = 32;
                this.j(2);
                this.c(0);
                this.s = this.o;
                this.o = -1;
                return;
            }
            case 33: 
            case 53: 
            case 55: {
                if (((bo)object).h == 53) {
                    ((bo)object).a = "";
                }
                this.r = ((bo)object).h;
                this.S = be.c / 2 - this.a[this.o].a;
                this.n = this.a[this.o].b() / 2 - this.a[this.o].b;
                if (be.d <= 132) {
                    this.n -= 20;
                }
                bf.a((bo)object, ((bo)object).h == 55);
                return;
            }
            case 35: {
                String string = "http://wap.pipyaki.ru/help.php?dn=" + be.b + "&vr=" + be.a + "&build=1" + "&manufacturer=" + f.a() + "&model=" + f.b() + "&level_completed=" + be.d + "&hasPointerEvents=" + w.a + "&cps=" + bi.b + "&fps=" + bi.a;
                this.a(string, false);
                return;
            }
            case 13: {
                this.r = 13;
                System.out.println("http://get.pipyakas.com/pipyaka/pipyaka.php?p=4&dn=" + be.b + "&vr=" + be.a + "&build=1" + "&manufacturer=" + f.a() + "&model=" + f.b() + "&level_completed=" + be.d + "&hasPointerEvents=" + w.a + "&cps=" + bi.b + "&fps=" + bi.a);
                this.a = new m("http://get.pipyakas.com/pipyaka/pipyaka.php?p=4&dn=" + be.b + "&vr=" + be.a + "&build=1" + "&manufacturer=" + f.a() + "&model=" + f.b() + "&level_completed=" + be.d + "&hasPointerEvents=" + w.a + "&cps=" + bi.b + "&fps=" + bi.a, 120000L);
                return;
            }
            case 15: {
                this.Y = be.d - 1;
                this.r = 15;
                return;
            }
            case 14: {
                this.f(false);
                return;
            }
            case 49: {
                int n4;
                bt.a(((bo)object).g - 2);
                be.Q = n4 = bt.a;
                this.k = true;
                this.c();
                return;
            }
            case 50: {
                this.K = ((bo)object).g;
                this.b = m.a((String)this.a.elementAt(((bo)object).g - 2), ";".charAt(0));
                this.w = this.f ? 6 : 2;
                this.C();
                return;
            }
            case 51: {
                if (this.w == 2) {
                    if (this.a.size() == 1) {
                        this.c();
                        return;
                    }
                    this.w = 1;
                    this.C();
                    return;
                }
                if (this.w == 1) {
                    if (this.f) {
                        this.p();
                        return;
                    }
                    this.c();
                    return;
                }
                if (this.w == 6) {
                    this.p();
                    return;
                }
                if (this.w == 4) {
                    this.s = 1;
                }
                this.c();
                return;
            }
            case 52: {
                this.r = 52;
                if (this.f) {
                    this.a = new ap(this.b[6], this.b[4] + " " + l.a(2));
                    return;
                }
                this.a = new ap(this.b[5], this.b[3] + " " + l.a(1));
                return;
            }
            case 39: {
                this.f(true);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void u() {
        block16: {
            block15: {
                Object var1_1 = null;
                if (bi._a0()) {
                    return;
                }
                if (this.r == 34 && bi.e != 0) {
                    be.a = 0;
                    return;
                }
                if (this.r != 42) break block15;
                if (bi.c() && !a) {
                    be.a = 0;
                    int n2 = be.b[0] + this.b;
                    if (a) {
                        be.e[0] = n2;
                        aw aw2 = new aw("btautosave", true);
                        try {
                            aw2.a("wcount0", n2);
                            aw2.a();
                            aw2.b();
                        }
                        catch (Exception exception) {}
                    } else {
                        be.b[0] = n2;
                        aw aw3 = new aw("autosave", true);
                        try {
                            aw3.a("wcount0", n2);
                            aw3.a();
                            aw3.b();
                        }
                        catch (Exception exception) {}
                    }
                    this.a.p += this.a.d() - this.a.o;
                    this.a.o = this.a.d();
                    break block16;
                } else if (this.c) {
                    be.a = 0;
                    l.c(this.a);
                    this.a.p += this.a.d() - this.a.o;
                    this.a.o = this.a.d();
                    if (bi.b) return;
                    bi.a.a(this.a.b, this.a);
                    return;
                } else {
                    if (this.x != -1) {
                        this.a((bo)null);
                        return;
                    }
                    l.c(null);
                    this.s = this.B;
                    this.c();
                    return;
                }
            }
            be.a = 0;
            if (this.c && this.r != 34) {
                be.a.f();
            }
        }
        be.a.a(false, false);
    }

    private void v() {
        this.o = -1;
        this.m = 0;
        this.a[0] = new bo(0, this, -1, -1);
        this.s();
    }

    private void j(int n2) {
        this.a = new bo(-2, this, n2, -1);
        this.a.a = 2 + this.a.a() / 2;
        this.a.b = be.d - this.a.b() / 2 - 2;
        this.a.a(this.a.a() / 2);
        this.a.b(be.d + this.a.b() / 2);
        this.l = true;
    }

    public final void c(int n2) {
        this.b = new bo(-2, this, n2, -1);
        this.b.a = be.c - 2 - this.b.a() / 2;
        this.b.b = be.d - 2 - this.b.b() / 2;
        this.b.a(be.c + this.b.a() / 2);
        this.b.b(be.d + this.b.b() / 2);
        this.m = true;
    }

    public final void a(boolean bl2) {
        if (bl2) {
            be.a.a("/midi/music_menu.mid", 1);
        }
        this.i = true;
        this.a = new Thread(this);
        this.a.start();
    }

    public final void run() {
        long l2 = 0L;
        long l3 = 0L;
        while (this.i) {
            Object var5_3 = null;
            long l4 = 0L;
            Object var8_5 = null;
            l4 = bi._n();
            if (l4 - l2 >= 40L) {
                this.d();
                w.a.repaint();
                var5_3 = null;
                l4 = 0L;
                var8_5 = null;
                l2 = l4 = bi._n();
            }
            var5_3 = null;
            l4 = 0L;
            var8_5 = null;
            l4 = bi._n();
            if (l4 - l3 >= 8000L) {
                var5_3 = null;
                l4 = 0L;
                var8_5 = null;
                l3 = l4 = bi._n();
            }
            Thread.yield();
            if (this.a == null || this.a.a) continue;
            try {
                Thread.sleep(100L);
            }
            catch (Exception exception) {}
        }
    }

    public final void f() {
        this.i = false;
        try {
            this.a = null;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void d(int n2) {
        this.D();
        if (be.d) {
            return;
        }
        if (this.r == 33 || this.r == 53 || this.r == 55 && this.a == null) {
            bf.a(n2);
            return;
        }
        if (n2 == 35 && this.r != 34) {
            try {
                b = b.substring(20, b.length());
                return;
            }
            catch (Exception exception) {
                return;
            }
        }
        if (this.r == 13 || this.r == 14) {
            if ((n2 == be.C || n2 == be.E) && this.l) {
                this.a(this.a);
            }
            return;
        }
        if (this.r == 52 || this.r == 55) {
            return;
        }
        if (this.r == 34) {
            be.a.a(be.e, 1);
            if (n2 != be.K) {
                if (n2 >= 49 && n2 <= 57) {
                    int n3 = n2 - 49 + 1 + this.D * 9;
                    if (n3 <= this.m && this.a[n3].b()) {
                        this.b(n3);
                    }
                    return;
                }
                if (n2 == 35) {
                    ++this.D;
                    if (this.D >= this.E) {
                        this.D = 0;
                    }
                    this.b(this.D * 9 + 1);
                    return;
                }
            }
        }
        if (n2 == be.B && this.r == 42 && this.w == 0) {
            if (!a || this.c) {
                this.u();
            }
            return;
        }
        int n4 = w.a.getGameAction(n2);
        if (n4 == 8 || n2 == be.K) {
            if (this.r == 34) {
                this.e(true);
                return;
            }
            if (this.r == 15) {
                be.a.a(be.f, 1);
                this.w();
                return;
            }
            if (!this.j) {
                this.e();
                return;
            }
        } else if (n2 == be.C || n2 == be.E) {
            if (this.r == 15) {
                this.w();
                return;
            }
            if (this.l) {
                this.a(this.a);
                return;
            }
            if (!(this.m || !this.c && this.r != 42 || this.r == 42 && this.w != 0)) {
                if (!this.c) {
                    this.s = this.A;
                    this.c();
                    return;
                }
                this.u();
                return;
            }
        } else if (n2 == be.D || n2 == be.F) {
            if (this.r == 15) {
                this.w();
                return;
            }
            if (this.m) {
                this.a(this.b);
                return;
            }
            if (!(this.l || !this.c && this.r != 42 || this.r == 46 || this.r == 45 || this.r == 42 && this.w != 0)) {
                if (!this.c) {
                    this.s = this.A;
                    this.c();
                    return;
                }
                this.u();
                return;
            }
        } else if (n2 == be.L || n2 == be.M) {
            if (this.r == 34) {
                this.e(false);
                return;
            }
        } else {
            n2 = l.a(n4, n2);
            if (this.r == 15 || this.a()) {
                if (n2 == 0) {
                    this.o = false;
                    this.p = true;
                    return;
                }
                if (n2 == 2) {
                    this.p = false;
                    this.o = true;
                    return;
                }
            } else if (!this.j) {
                if (n2 == 0 || n2 == 2 || n2 == 1 || n2 == 3) {
                    this.I = n2;
                    this.H = 8;
                }
                this.c(n2, true);
            }
        }
    }

    public final void e(int n2) {
        this.D();
        int n3 = w.a.getGameAction(n2);
        byte by = l.a(n3, n2);
        n2 = by;
        if (by == 0) {
            this.p = false;
            return;
        }
        if (n2 == 2) {
            this.o = false;
        }
    }

    private void w() {
        this.q = false;
        if (this.n) {
            this.n = false;
            this.r = 0;
            this.b(this.o);
            return;
        }
        this.n = true;
        this.Z = 0;
    }

    private static byte a(int n2, int n3) {
        byte by = -1;
        if (n2 == 6 || n3 == 56) {
            by = 0;
        }
        if (n2 == 2 || n3 == 52) {
            by = 1;
        }
        if (n2 == 1 || n3 == 50) {
            by = 2;
        }
        if (n2 == 5 || n3 == 54) {
            by = 3;
        }
        return by;
    }

    public final void a(String string) {
        if (this.r != 5) {
            return;
        }
        ++this.m;
        this.a[this.m] = new bo(this.m, this, 21, 0, string);
        this.b(this.m, true);
        this.i(this.m);
        this.T = this.a[this.m].a + this.a[this.m].a() / 2;
        this.U = this.a[this.m].b + this.a[this.m].b() / 2;
        if (this.o == -1) {
            this.b(this.m);
        }
    }

    public final void a() {
        if (this.r != 5) {
            return;
        }
        this.c(20);
    }

    public final void a(int n2, boolean bl2) {
        be.b = 0;
        be.d = true;
        this.c = -1;
        if (bl2) {
            l.x();
        }
        this.ac = (byte)n2;
        be.a = 0;
        be.a.repaint();
        new ak(this).start();
    }

    public final void a(int n2) {
        this.X = n2;
        this.j = false;
        int n3 = this.c;
        this.c = -1;
        if (n2 == 0) {
            d = true;
            this.b(false, false);
            return;
        }
        if (n2 == 1) {
            this.a[n3].e = 1;
            this.c(20);
            return;
        }
        if (n2 == 2) {
            d = true;
            this.a(false, false);
            return;
        }
        if (n2 == 3) {
            this.a(false, false);
            return;
        }
        if (n2 == 4) {
            d = true;
            this.b(false, false);
            return;
        }
        if (n2 == 9) {
            this.u = true;
            this.X = -1;
            this.b(false, false);
            return;
        }
        if (n2 == 10) {
            this.v = true;
            this.X = -1;
            this.b(false, false);
            return;
        }
        if (n2 == 5) {
            d = true;
            this.a(false, false);
            return;
        }
        if (n2 == 8 || n2 == 7 || n2 == 11) {
            this.l = false;
            this.r = 0;
        }
    }

    private void k(int n2) {
        be.d = true;
        this.v = n2;
        be.a.repaint();
        if (bi.e == 0) {
            new an(this).start();
            return;
        }
        if (be.a.a()) {
            new am(this).start();
            return;
        }
        this.b(true, this.v == -3);
    }

    public final void b(boolean bl2) {
        this.a(true);
    }

    private void b(boolean bl2, boolean bl3) {
        this.s = bl2;
        this.t = bl3;
        this.c = -1;
        this.a.a = true;
        this.E();
        this.c();
        new y(this).start();
    }

    public final void a(boolean bl2, boolean bl3) {
        this.s = bl2;
        this.t = bl3;
        this.a.b = true;
        this.E();
        this.c();
        new z(this).start();
    }

    public final void g() {
        for (int i2 = 1; i2 <= this.m; ++i2) {
            if (this.a[i2].h != 28) continue;
            this.a[i2].e = 0;
        }
        this.a = l.a(be.V);
    }

    private static String[] a(int n2) {
        FilterInputStream filterInputStream = null;
        boolean bl2 = false;
        Vector<String> vector = null;
        try {
            filterInputStream = new DataInputStream(((Object)((Object)midlet.inst)).getClass().getResourceAsStream("/maps/list"));
            String string = as.a((DataInputStream)filterInputStream);
            if (!string.equals("[XXXYAKAS]")) {
                throw new Exception();
            }
            vector = new Vector<String>();
            while ((string = as.a((DataInputStream)filterInputStream)) != null) {
                if (!bl2) {
                    if (n2 == 0) {
                        if (!string.equals("[DM]") && !string.equals("[TM]") && !string.equals("[CTF]")) continue;
                        bl2 = true;
                        continue;
                    }
                    if (n2 == 1) {
                        if (!string.equals("[TM]") && !string.equals("[CTF]")) continue;
                        bl2 = true;
                        continue;
                    }
                    if (n2 != 2 || !string.equals("[CTF]")) continue;
                    bl2 = true;
                    continue;
                }
                if (string.equals("end")) {
                    bl2 = false;
                    continue;
                }
                if (string.equals("")) continue;
                vector.addElement(string);
            }
        }
        catch (Exception exception) {
            try {
                if (filterInputStream != null) {
                    filterInputStream.close();
                }
            }
            catch (Exception exception2) {}
            String cfr_ignored_0 = "ERROR: get maps list at type " + n2;
        }
        try {
            if (filterInputStream != null) {
                filterInputStream.close();
            }
        }
        catch (Exception exception) {}
        if (vector != null && vector.size() > 0) {
            String[] stringArray = new String[vector.size()];
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                stringArray[i2] = (String)vector.elementAt(i2);
            }
            return stringArray;
        }
        return new String[]{"no map"};
    }

    public final void h() {
        this.c = true;
        be.a = 1;
        be.a.a();
        be.a.e();
        be.d = true;
        l.g(0);
        this.r = 0;
        this.l = false;
        this.m = false;
        this.j = false;
        this.X = -1;
        this.s = 1;
        this.a[0] = new bo(0, this, -1, -1);
        this.a[1] = new bo(1, this, 31, 0);
        this.a[2] = new bo(2, this, 9, 0);
        this.a[3] = new bo(3, this, 32, 0);
        this.a[4] = new bo(4, this, 10, 2);
        this.a[5] = new bo(5, this, 24, 2);
        this.a[6] = new bo(6, this, 11, 2);
        this.a[7] = new bo(7, this, 60, 2);
        this.a[8] = new bo(8, this, 37, 2);
        this.m = 7;
        this.o = -1;
        this.T = 0;
        this.U = 0;
        for (int i2 = 0; i2 <= this.m; ++i2) {
            this.b(i2, true);
        }
        if (this.s > 0) {
            this.b(this.s);
        }
        this.s();
        be.d = false;
    }

    public final void c(boolean bl2) {
        bf.a = null;
        if (this.r == 33) {
            if (bl2) {
                be.g = this.a[this.o].a;
            } else {
                this.a[this.o].a = be.g;
            }
        } else if (this.r == 53) {
            String string = this.a[this.o].a;
            this.a[this.o].a = bt.b(30);
            if (bl2) {
                int n2;
                this.r = 0;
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
                for (int i2 = 0; i2 < string.length(); ++i2) {
                    if (string.charAt(i2) == ' ') continue;
                    string3 = string3 + string.charAt(i2);
                }
                if (string5.equals(string3)) {
                    be.e = string;
                    l.k();
                    this.g = false;
                    this.w = 4;
                } else {
                    this.g = true;
                    this.w = 5;
                }
                this.C();
                return;
            }
            this.l = true;
        } else if (this.r == 55) {
            String string = this.a[this.o].a;
            this.a[this.o].a = "";
            if (bl2) {
                this.a = new ap("+" + string, bt.b(38) + be.c);
                return;
            }
        }
        this.r = 0;
        this.b(this.o);
    }

    public final void a(az az2, boolean bl2, boolean bl3, boolean bl4, int n2) {
        int n3;
        a = bl3;
        this.c = bl4;
        this.x = n2;
        be.a = 1;
        if (!bl2 && bi.e == 0 && this.c) {
            be.a.a();
        }
        be.d = true;
        if (a && az2 != null && !bl2) {
            l.c(az2);
        }
        e = false;
        this.A();
        e = true;
        l.g(1);
        this.r = 42;
        this.l = false;
        this.m = false;
        this.j = false;
        this.X = -1;
        this.s = 1;
        this.M = 0;
        this.w = 0;
        if (!bl2) {
            this.b = 0;
        }
        this.a = az2;
        this.m = 34;
        this.a[0] = new bo(0, this, -1, -1);
        this.a[0].k = 1;
        this.a[1] = new bo(1, this, 31, 0);
        this.a[2] = new bo(2, this, 39, 0);
        this.a[3] = new bo(3, this, 40, 0);
        this.a[4] = new bo(4, this, 41, 0);
        this.a[5] = new bo(5, this, 44, 0);
        this.s = 1;
        t = 6;
        for (n3 = 1; n3 < 14; ++n3) {
            this.a[l.t + n3 - 1] = new bo(t + n3 - 1, this, 42, 3);
            if (this.a != null) {
                this.a[l.t + n3 - 1].e = this.a.a[n3];
                this.a[l.t + n3 - 1].f = this.a.a[n3];
                if (be.a || this.a.a[n3] != 0 || be.a[n3]) continue;
                this.a[l.t + n3 - 1].a = true;
                continue;
            }
            this.a[l.t + n3 - 1].e = a[n3];
            this.a[l.t + n3 - 1].f = a[n3];
        }
        for (n3 = 0; n3 < 5; ++n3) {
            this.a[l.t + 14 + n3 - 1] = new bo(t + 14 + n3 - 1, this, 42, 4);
            if (this.a != null) {
                this.a[l.t + 14 + n3 - 1].e = this.a.d[n3];
                this.a[l.t + 14 + n3 - 1].f = this.a.d[n3];
                if (be.a || this.a.d[n3] != 0 || be.b[n3]) continue;
                this.a[l.t + 14 + n3 - 1].a = true;
                continue;
            }
            this.a[l.t + 14 + n3 - 1].e = b[n3];
            this.a[l.t + 14 + n3 - 1].f = b[n3];
        }
        u = t + 14 + 5 - 1;
        for (n3 = 0; n3 < 11; ++n3) {
            this.a[l.u + n3] = new bo(u + n3, this, 36, 5);
            if (this.a != null) {
                this.a[l.u + n3].e = this.a.c[n3];
                this.a[l.u + n3].f = this.a.c[n3];
                continue;
            }
            this.a[l.u + n3].e = c[n3];
            this.a[l.u + n3].f = c[n3];
        }
        this.o = -1;
        this.T = 0;
        this.U = 0;
        for (n3 = 0; n3 <= this.m; ++n3) {
            this.b(n3, true);
        }
        if (this.s > 0) {
            this.b(this.s);
        }
        this.s();
        be.d = false;
    }

    public final void a(az az2) {
        this.a = az2;
        this.c = true;
        be.a = 1;
        if (bi.e == 0) {
            be.a.a();
        } else {
            l.c(az2);
        }
        this.r = 34;
        this.l = false;
        this.m = false;
        this.j = false;
        this.X = -1;
        this.s = az2.m + 1;
        if (this.s == 0) {
            this.s = 1;
        }
        this.m = 19;
        this.a[0] = new bo(0, this, -1, -1);
        this.D = 0;
        this.T = 8;
        this.U = 8;
        this.S = (be.c - this.T * e) / 2;
        this.n = (be.d - this.U * f) / 2;
        this.Q = this.S;
        this.R = this.n;
        int n2 = (this.T * e - l.i.c * 3) / 2 + 1;
        int n3 = (this.U * f - l.i.d * 3) / 2 + 1;
        for (int i2 = 1; i2 <= this.m; ++i2) {
            int n4 = (i2 - 1) % 9;
            this.a[i2] = new bo(i2, this, 34, 0);
            int n5 = n4 % 3;
            this.a[i2].a = this.S + n2 + (l.i.c - 2) * n5;
            this.a[i2].b = this.n + n3 + (l.i.d - 2) * (n4 /= 3);
            this.a[i2].a(this.a[i2].a);
            this.a[i2].b(this.a[i2].b);
            this.a[i2].e = i2 <= 14 ? az2.a[i2 - 1] : az2.d[i2 - 1 - 14];
        }
        this.b(this.s);
        this.F = this.a[this.o].d();
        this.G = this.a[this.o].e();
        be.d = false;
    }

    public final void f(int n2) {
        this.c = true;
        be.a = 1;
        this.ad = n2;
        be.a.a();
        be.a.repaint();
        this.r = this.ad == 1 ? 46 : 45;
        this.m = false;
        this.j = false;
        this.X = -1;
        this.c(0);
        l.g(0);
        this.m = 0;
        this.o = -1;
        this.T = 0;
        this.U = 0;
        this.s();
        be.d = false;
    }

    private void e(boolean bl2) {
        if (this.o <= 0) {
            return;
        }
        if (this.a[this.o].e == 0) {
            be.a.a(be.w, 1);
            return;
        }
        be.a.a(be.f, 1);
        if (this.o <= 14) {
            if (bl2) {
                this.a.m = this.o - 1;
            } else {
                this.a.n = this.o - 1;
            }
        } else if (bl2) {
            byte by = (byte)(this.o - 1 - 14);
            this.a.b(by, false);
        } else {
            this.a.n = this.o - 1;
        }
        this.u();
    }

    public static void i() {
        be.c();
        aw aw2 = new aw("settings", true);
        try {
            be.b = aw2.a("first");
            be.R = aw2.a("music volume");
            be.S = aw2.a("sfx volume");
            be.k = aw2.a("vibra");
            be.l = aw2.a("gfx level");
            be.g = aw2.a("nickname");
            be.T = aw2.a("bots");
            be.U = aw2.a("map id");
            be.V = aw2.a("mp mode");
            be.a = (byte)be.V;
            be.c = be.n;
            be.i = aw2.a("music on");
            be.j = aw2.a("sfx on");
            be.m = aw2.a("blood");
            be.P = aw2.a("country");
            be.Q = aw2.a("lang");
            be.f = aw2.a("need update");
            be.b = aw2.a("last update");
            String string = aw2.a("version");
            be.e = aw2.a("rk");
            be.f = aw2.a("gk");
            be.g = aw2.a("team color");
            be.f = aw2.a("bots level");
            be.n = aw2.a("friendly fire");
            be.h = aw2.a("team balance");
            be.o = aw2.a("sound detail");
            be.h = aw2.a("tips");
            be.g = aw2.a("weather");
            if (!string.equals(be.a)) {
                be.f = false;
            }
            aw2.b();
        }
        catch (Exception exception) {
            be.c();
            l.k();
        }
        if (be.f == null) {
            be.f = "";
        }
        if (be.f.equals("")) {
            be.c();
            l.k();
        }
    }

    public static void j() {
        a = be.d;
        while (!be.a(a)) {
            --a;
        }
    }

    private static void x() {
        be.d();
        aw aw2 = new aw("autosave", true);
        try {
            int n2;
            be.d = aw2.a("levels completed");
            be.e = aw2.a("cur level");
            be.c = aw2.a("xp");
            l.j();
            int n3 = aw2.a("wtypes");
            for (n2 = 0; n2 < n3; ++n2) {
                be.b[n2] = aw2.a("wcount" + n2);
                be.a[n2] = aw2.a("wknown" + n2);
            }
            n3 = aw2.a("sks");
            for (n2 = 0; n2 < n3; ++n2) {
                be.c[n2] = aw2.a("sk" + n2);
            }
            n3 = aw2.a("pitypes");
            for (n2 = 0; n2 < n3; ++n2) {
                be.d[n2] = aw2.a("picount" + n2);
                be.b[n2] = aw2.a("piknown" + n2);
            }
            be.b = aw2.a("primr");
            be.c = aw2.a("secnd");
            be.X = aw2.a("lc");
            aw2.b();
            return;
        }
        catch (bj bj2) {
            aw2.b();
            return;
        }
        catch (Exception exception) {
            be.d();
            l.l();
            return;
        }
    }

    private static void y() {
        be.e();
        aw aw2 = new aw("btautosave", true);
        try {
            int n2;
            int n3 = aw2.a("wtypes");
            for (n2 = 0; n2 < n3; ++n2) {
                be.e[n2] = aw2.a("wcount" + n2);
                l.a[n2] = be.e[n2];
            }
            n3 = aw2.a("sks");
            for (n2 = 0; n2 < n3; ++n2) {
                be.f[n2] = aw2.a("sk" + n2);
                l.c[n2] = be.f[n2];
            }
            n3 = aw2.a("pitypes");
            for (n2 = 0; n2 < n3; ++n2) {
                be.g[n2] = aw2.a("picount" + n2);
                l.b[n2] = be.g[n2];
            }
            be.Y = aw2.a("bm");
            aw2.b();
            return;
        }
        catch (bj bj2) {
            aw2.b();
            return;
        }
        catch (Exception exception) {
            be.e();
            l.m();
            return;
        }
    }

    public static void k() {
        new aa().start();
    }

    private static void z() {
        aw aw2 = new aw("settings", false);
        aw2.a("first", be.b);
        aw2.a("music volume", be.R);
        aw2.a("sfx volume", be.S);
        aw2.a("vibra", be.k);
        aw2.a("gfx level", be.l);
        aw2.a("nickname", be.g);
        aw2.a("bots", be.T);
        aw2.a("map id", be.U);
        aw2.a("mp mode", be.V);
        aw2.a("music on", be.i);
        aw2.a("sfx on", be.j);
        aw2.a("blood", be.m);
        aw2.a("country", be.P);
        aw2.a("lang", be.Q);
        aw2.a("need update", be.f);
        aw2.a("last update", be.b);
        aw2.a("version", be.a);
        aw2.a("rk", be.e);
        aw2.a("gk", be.f);
        aw2.a("team color", be.g);
        aw2.a("bots level", be.f);
        aw2.a("friendly fire", be.n);
        aw2.a("team balance", be.h);
        aw2.a("sound detail", be.o);
        aw2.a("tips", be.h);
        aw2.a("weather", be.g);
        aw2.a();
        aw2.b();
    }

    public static void b(az az2) {
        int n2;
        if (be.a != 0) {
            return;
        }
        for (n2 = 0; n2 < 14; ++n2) {
            be.b[n2] = az2.a[n2];
        }
        for (n2 = 0; n2 < 11; ++n2) {
            be.c[n2] = az2.c[n2];
        }
        for (n2 = 0; n2 < 5; ++n2) {
            be.d[n2] = az2.d[n2];
        }
        be.b = (byte)az2.m;
        be.c = (byte)az2.n;
        l.l();
    }

    public static void c(az az2) {
        int n2;
        for (n2 = 0; n2 < 14; ++n2) {
            if (az2 != null) {
                l.a[n2] = az2.a[n2];
            }
            be.e[n2] = a[n2];
        }
        for (n2 = 0; n2 < 11; ++n2) {
            if (az2 != null) {
                l.c[n2] = az2.c[n2];
            }
            be.f[n2] = c[n2];
        }
        for (n2 = 0; n2 < 5; ++n2) {
            if (az2 != null) {
                l.b[n2] = az2.d[n2];
            }
            be.g[n2] = b[n2];
        }
        l.m();
    }

    public static void l() {
        new ab().start();
    }

    public static void m() {
        new v().start();
    }

    private void a(String string, boolean bl2) {
        boolean bl3;
        try {
            bl3 = midlet.inst.platformRequest(string);
        }
        catch (Exception exception) {
            this.r = 0;
            return;
        }
        if (bl3 || bl2) {
            this.t();
        }
    }

    private void A() {
        this.ae = 1;
        String string = l.a();
        if (string != null && l.b(string) && this.a(string)) {
            return;
        }
        this.B();
    }

    private void B() {
        this.ae = 2;
        String string = this.b();
        if (string != null && l.b(string) && this.a(string)) {
            return;
        }
        if (e) {
            this.a(11);
        }
    }

    private static String a() {
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)"registration", (boolean)false);
            String string = new String(recordStore.getRecord(1), "UTF-8");
            recordStore.closeRecordStore();
            return string;
        }
        catch (Exception exception) {
            return null;
        }
    }

    private String b() {
        try {
            String string = "/reg.txt";
            Class<?> clazz = this.getClass();
            InputStream inputStream = null;
            Object var6_4 = null;
            inputStream = bi._m(clazz, string);
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            byte[] byArray = new byte[dataInputStream.available()];
            dataInputStream.read(byArray);
            return new String(byArray, "UTF-8");
        }
        catch (Exception exception) {
            return null;
        }
    }

    private boolean a(String object) {
        block18: {
            Object object2 = m.a((String)object, '\r');
            int n2 = -1;
            this.a = new Vector();
            try {
                int n3;
                for (n3 = 0; n3 < ((String[])object2).length; ++n3) {
                    String string = object2[n3];
                    if (string.equals("")) continue;
                    if (n2 == -1) {
                        if (string.indexOf("[GameInfo]") != -1) {
                            n2 = 0;
                            continue;
                        }
                        if (string.indexOf("[Countries]") == -1) continue;
                        n2 = 1;
                        continue;
                    }
                    if (string.indexOf("[end]") != -1) {
                        n2 = -1;
                        continue;
                    }
                    if (n2 == 0) {
                        if (this.ae != 0) continue;
                        if (string.indexOf("no") != -1) {
                            be.f = false;
                            continue;
                        }
                        if (string.indexOf("yes") == -1) continue;
                        be.f = true;
                        continue;
                    }
                    if (n2 != 1) continue;
                    this.a.addElement(string);
                }
                if (e) {
                    Object var6_7 = null;
                    long l2 = 0L;
                    Object var9_9 = null;
                    be.b = l2 = bi._n();
                    l.k();
                }
                if (this.a.size() == 0) {
                    return false;
                }
                this.K = 0;
                for (n3 = 0; n3 < this.a.size(); ++n3) {
                    object2 = (String)this.a.elementAt(n3);
                    if ((object2 = m.a((String)object2, ";".charAt(0))) != null && (((Object)object2).length >= 10 || this.ae == 3)) {
                        if (Integer.parseInt(object2[1]) != be.P) continue;
                        this.K = n3 + 2;
                        continue;
                    }
                    this.a.removeElementAt(n3);
                    --n3;
                }
                if (!e) break block18;
                object2 = object;
                object = this;
                try {
                    RecordStore recordStore = RecordStore.openRecordStore((String)"registration", (boolean)true);
                    object2 = object2.getBytes("UTF-8");
                    if (recordStore.getNextRecordID() == 1) {
                        recordStore.addRecord((byte[])object2, 0, ((String[])object2).length);
                    } else {
                        recordStore.setRecord(1, (byte[])object2, 0, ((String[])object2).length);
                    }
                    recordStore.closeRecordStore();
                    ((l)object).h = true;
                }
                catch (Exception exception) {}
                if (this.a.size() == 1) {
                    this.b = m.a((String)this.a.elementAt(0), ";".charAt(0));
                    this.w = !this.f ? 2 : 6;
                } else {
                    this.w = 1;
                }
                this.C();
            }
            catch (Exception exception) {
                return false;
            }
        }
        return true;
    }

    private void C() {
        Object object;
        int n2;
        be.d = true;
        this.r = this.f ? 42 : 0;
        this.a = null;
        int n3 = 1;
        this.a[0] = new bo(0, this, -1, -1);
        if (this.w == 1) {
            this.b = true;
            this.m = this.a.size() + 2;
            for (n2 = 0; n2 < this.a.size(); ++n2) {
                n3 = ";".charAt(0);
                object = (String)this.a.elementAt(n2);
                String[] stringArray = m.a((String)object, (char)n3);
                this.a[n2 + 2] = new bo(n2 + 2, this, 50, 0, stringArray[0]);
            }
            n3 = this.K > 0 ? this.K : 2;
            this.a[1] = new bo(1, this, 62, 0);
        } else if (this.w == 2) {
            this.b = bt.a || this.b[2].equals("1");
            String string = ".";
            if (this.b[7].substring(this.b[7].length() - 1, this.b[7].length()).equals(".")) {
                string = "";
            }
            this.m = 4;
            this.a[1] = this.b ? new bo(1, this, 54, 0, bt.b(25) + " \n" + this.b[3] + " " + l.a(1) + "\n " + bt.b(26) + " " + this.b[5] + ". " + bt.b(27) + " " + this.b[7] + string) : new bo(1, this, 54, 0, bt.b(25) + "\n " + be.a.b + this.b[3] + " " + l.a(1) + "\n" + be.a.a + " " + bt.b(26) + be.a.b + " " + this.b[5] + be.a.a + ". " + bt.b(27) + " " + this.b[7] + string);
            this.a[2] = new bo(2, this, 52, 0, bt.b(29));
            this.a[3] = new bo(3, this, 53, 0, bt.b(30));
            n3 = 2;
        } else if (this.w == 3) {
            be.P = Integer.parseInt(this.b[1]);
            l.k();
            this.m = 3;
            this.a[1] = new bo(1, this, 54, 0, bt.b(28) + "\n" + bt.b(34));
            this.a[2] = new bo(2, this, 53, 0, bt.b(30));
            n3 = 2;
        } else if (this.w == 4) {
            this.m = 2;
            this.a[1] = new bo(1, this, 54, 0, bt.b(31));
            n3 = 1;
        } else if (this.w == 5) {
            this.m = 3;
            this.a[1] = new bo(1, this, 54, 0, bt.b(32));
            this.a[2] = new bo(2, this, 53, 0, bt.b(30));
            n3 = 2;
        } else if (this.w == 6) {
            this.b = bt.a || this.b[2].equals("1");
            String string = ".";
            if (this.b[7].substring(this.b[7].length() - 1, this.b[7].length()).equals(".")) {
                string = "";
            }
            this.m = 3;
            this.a[1] = this.b ? new bo(1, this, 54, 0, bt.b(35) + " " + this.b() + " " + bt.b(36) + bt.b(27) + " " + this.b[8] + string) : new bo(1, this, 54, 0, bt.b(35) + " " + this.b() + " " + bt.b(36) + bt.b(27) + " " + this.b[8] + string);
            this.a[2] = new bo(2, this, 52, 0, bt.b(29));
            n3 = 2;
        } else if (this.w == 7) {
            this.m = 2;
            this.a[1] = new bo(1, this, 54, 0, bt.b(28) + "\n" + bt.b(33));
            n3 = 1;
            this.l = false;
            object = this;
            new bl((l)object).start();
        }
        --this.m;
        if (this.w != 7) {
            this.j(51);
        }
        this.T = 0;
        this.U = 0;
        for (n2 = 0; n2 <= this.m; ++n2) {
            this.b(n2, true);
        }
        this.o = -1;
        be.d = false;
        this.b(n3);
        if (this.a()) {
            this.R = 0;
            this.n = 0;
        }
        this.s();
    }

    private static boolean b(String stringArray) {
        String cfr_ignored_0 = "str=" + (String)stringArray;
        try {
            int n2;
            if (stringArray.equals("")) {
                return false;
            }
            stringArray = m.a((String)stringArray, '\r');
            Object object = "";
            for (n2 = 0; n2 < stringArray.length; ++n2) {
                if (stringArray[n2].indexOf(";") == -1) continue;
                object = (String)object + stringArray[n2].substring(0, stringArray[n2].length() - 10);
            }
            object = ((String)object).getBytes("UTF-8");
            long l2 = 0L;
            for (n2 = 0; n2 < ((Object)object).length; ++n2) {
                reference var3_4 = object[n2] < 0 ? object[n2] + 256 : object[n2];
                l2 += (long)(var3_4 + 719 % var3_4 + n2);
            }
            l2 = 479001599L % l2;
            String cfr_ignored_1 = "k=" + (l2 %= 987654321L);
            for (n2 = 0; n2 < stringArray.length; ++n2) {
                if (stringArray[n2].indexOf(";") == -1 || l2 != Long.parseLong((String)(object = stringArray[n2].substring(stringArray[n2].length() - 10, stringArray[n2].length())))) continue;
                return true;
            }
        }
        catch (Exception exception) {}
        return false;
    }

    private static String a(int n2) {
        String string = be.b;
        if (string.length() > 5) {
            string = string.substring(0, 5);
        }
        while (string.length() < 5) {
            string = "0" + string;
        }
        String string2 = be.f;
        String string3 = "";
        for (int i2 = 0; i2 < string2.length(); ++i2) {
            if (i2 % 2 != 0) continue;
            string3 = string3 + (9 - Integer.parseInt(string2.substring(i2, i2 + 1)));
        }
        return "ppy a" + l.a(string + "0" + n2) + "r " + l.a(string3);
    }

    public static String a(String object) {
        if (object == null) {
            return "";
        }
        if (((String)object).equals("")) {
            return "";
        }
        int n2 = c.length * d.length;
        Vector<Integer> vector = new Vector<Integer>();
        for (long i2 = Long.parseLong((String)object); i2 > 0L; i2 /= (long)n2) {
            long l2 = i2 % (long)n2;
            vector.addElement(new Integer((int)l2));
        }
        object = new int[vector.size()];
        for (n2 = 0; n2 < vector.size(); ++n2) {
            object[n2] = (Integer)vector.elementAt(vector.size() - n2 - 1);
        }
        String string = "";
        for (int i3 = 0; i3 < ((Object)object).length; ++i3) {
            string = string + c[object[i3] / d.length] + d[object[i3] % d.length];
        }
        return string;
    }

    public static void g(int n2) {
        if (n2 == C) {
            return;
        }
        try {
            b = Image.createImage((String)("/menu/menu_back" + n2 + ".png"));
            C = n2;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void D() {
        this.I = -1;
        this.H = 0;
    }

    public static void a(Graphics graphics, int n2, String string, boolean bl2) {
        int n3;
        if (!string.equals("") && bl2 && be.c <= 132 && be.d < 160) {
            n3 = 20;
        } else {
            n3 = (be.d - l.f.d) / 2 - 20;
            l.f.a = n2;
            f.a((be.c - l.f.c) / 2, n3);
            f.a(graphics);
            n3 += l.f.d;
        }
        if (!string.equals("") && bl2) {
            if (bt.a) {
                graphics.setColor(255, 255, 255);
                a.a(graphics, string, be.c / 2, n3, be.c - 12, 2);
                return;
            }
            be.a.a(graphics, string, be.c / 2, n3, be.c - 12, 2);
        }
    }

    public final void n() {
        if (!this.c) {
            be.a.a("/midi/music_menu.mid", 1);
        }
    }

    private boolean a() {
        return this.w == 2 && this.r == 0 && this.U > be.d;
    }

    private int c() {
        return this.U + this.P;
    }

    private void E() {
        int n2;
        aw aw2 = new aw("settings", true);
        try {
            be.e = aw2.a("rk");
        }
        catch (Exception exception) {
            be.e = "";
        }
        if (be.e == null) {
            be.e = "";
        }
        String string = be.f;
        String string2 = "";
        String string3 = "";
        for (n2 = 0; n2 < string.length(); ++n2) {
            if (n2 % 2 != 0) continue;
            string2 = string2 + (9 - Integer.parseInt(string.substring(n2, n2 + 1)));
        }
        for (n2 = 0; n2 < string2.length(); ++n2) {
            string3 = string3 + (9 - Integer.parseInt(string2.substring(string2.length() - 1 - n2, string2.length() - n2)));
        }
        String string4 = l.a(string3);
        string2 = "";
        for (int i2 = 0; i2 < be.e.length(); ++i2) {
            if (be.e.charAt(i2) == ' ') continue;
            string2 = string2 + be.e.charAt(i2);
        }
        this.g = !string4.equals(string2);
        try {
            aw2.b();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void d(boolean bl2) {
        be.a = 1;
        be.a.a();
        this.j = false;
        this.X = -1;
        if (bl2) {
            this.k(-3);
            return;
        }
        this.k(-1);
    }

    public final void o() {
        this.r = 63;
        l.g(0);
        this.c(14);
        this.j(32);
        this.s = this.L;
        this.o = -1;
    }

    private static void a(Graphics graphics, int n2, int n3) {
        int n4 = g.getWidth();
        int n5 = g.getHeight();
        for (int i2 = 0; i2 < be.c; i2 += n4) {
            for (int i3 = be.d - n3; i3 < be.d; i3 += n5) {
                graphics.drawImage(g, i2, i3, 0);
            }
        }
        graphics.drawImage(h, (be.c - h.getWidth()) / 2 + n2, be.d - n3 - h.getHeight(), 0);
    }

    private void F() {
        Object var1_1 = null;
        if (bi._a1()) {
            return;
        }
        this.a[0] = new bo(0, this, -1, -1);
        this.a[1] = new bo(1, this, 61, 0);
        int n2 = 2;
        try {
            int n3 = 0;
            while (true) {
                this.a[n2] = new bo(n2, this, 49, 0, bt.a[n3]);
                ++n2;
                n3 += 3;
            }
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "no more langs " + exception;
            this.m = n2 - 2;
            if (this.m == 2) {
                bt.a(0);
                be.Q = n2 = bt.a;
                this.k = true;
                this.c();
                return;
            }
            if (this.m < 2) {
                bt.b();
                this.k = true;
                this.c();
                return;
            }
            this.r = 49;
            this.T = 0;
            this.U = 0;
            for (n2 = 0; n2 <= this.m; ++n2) {
                this.b(n2, true);
            }
            this.b(2);
            this.s();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void f(boolean bl2) {
        String string;
        boolean bl3;
        l l2;
        block15: {
            int n2;
            String string2;
            block14: {
                block12: {
                    block13: {
                        this.r = 14;
                        this.l = false;
                        this.m = false;
                        this.f = bl2;
                        this.s = !this.f ? this.L : 2;
                        if (be.d.indexOf("JAD") == -1) break block12;
                        l2 = this;
                        this.ae = 3;
                        bl3 = true;
                        string = "";
                        string2 = "country1";
                        if (midlet.inst.getAppProperty(string2) == null) break block13;
                        n2 = 0;
                        while (midlet.inst.getAppProperty(string2 = "country" + (n2 + 1)) != null) {
                            ++n2;
                        }
                        if (n2 == 0) {
                            bl3 = false;
                        }
                        break block14;
                    }
                    bl3 = false;
                    break block15;
                }
                if (!this.h && be.d.indexOf("NOGPRS") == -1) {
                    this.a = new m("http://get.pipyakas.com/pipyaka/pipyaka.php?p=4&dn=" + be.b + "&vr=" + be.a + "&build=1" + "&manufacturer=" + f.a() + "&model=" + f.b() + "&level_completed=" + be.d + "&hasPointerEvents=" + w.a + "&cps=" + bi.b + "&fps=" + bi.a, 120000L);
                    return;
                }
                this.A();
                return;
            }
            for (int i2 = 0; i2 < n2; ++i2) {
                string2 = "country" + (i2 + 1);
                if ((string2 = midlet.inst.getAppProperty(string2)) == null) {
                    bl3 = false;
                    break;
                }
                int n3 = string2.indexOf(";");
                string = n3 == -1 ? string + string2.trim() : string + string2.substring(0, n3).trim();
                string = string + ";" + i2 + ";1;";
                string2 = "country" + (i2 + 1) + "_text1";
                if ((string2 = midlet.inst.getAppProperty(string2)) == null) {
                    bl3 = false;
                    break;
                }
                string = string + string2.trim() + " ;";
                string2 = "country" + (i2 + 1) + "_text2";
                if ((string2 = midlet.inst.getAppProperty(string2)) == null) {
                    bl3 = false;
                    break;
                }
                string = string + string2.trim() + " ;";
                string2 = "country" + (i2 + 1) + "_number1";
                if ((string2 = midlet.inst.getAppProperty(string2)) == null) {
                    bl3 = false;
                    break;
                }
                string = string + string2.trim() + ";";
                string2 = "country" + (i2 + 1) + "_number2";
                if ((string2 = midlet.inst.getAppProperty(string2)) == null) {
                    bl3 = false;
                    break;
                }
                string = string + string2.trim() + ";";
                string2 = "country" + (i2 + 1) + "_cost1";
                if ((string2 = midlet.inst.getAppProperty(string2)) == null) {
                    bl3 = false;
                    break;
                }
                string = string + string2.trim() + ";";
                string2 = "country" + (i2 + 1) + "_cost2";
                if ((string2 = midlet.inst.getAppProperty(string2)) == null) {
                    bl3 = false;
                    break;
                }
                string = string + string2.trim() + ";";
                string = string + "225;";
                string = string + '\r';
            }
        }
        if (!bl3) {
            l2.B();
            return;
        }
        if (l2.a("[Countries]\r" + string + "[end]" + '\r')) return;
        l2.B();
    }

    public final void p() {
        this.a(this.a, true, a, this.c, this.x);
    }

    public final int a() {
        if (a && !this.c) {
            return a[0];
        }
        return this.a.a[0];
    }

    public final void h(int n2) {
        if (a && !this.c) {
            a[0] = a[0] + n2;
            return;
        }
        this.a.a[0] = this.a.a[0] + n2;
    }

    public final int b() {
        int n2;
        try {
            n2 = Integer.parseInt(this.b[9]);
        }
        catch (Exception exception) {
            n2 = be.X;
        }
        if (n2 == 0) {
            n2 = 250;
        }
        this.af = n2;
        try {
            if (a) {
                if (be.e[0] >= 700) {
                    n2 += be.e[0] / 50 * 5;
                }
            } else if (be.b[0] >= 700) {
                n2 += be.b[0] / 50 * 5;
            }
            return n2;
        }
        catch (Exception exception) {
            return n2;
        }
    }

    static boolean a(l l2) {
        return l2.r;
    }

    static int a(l l2) {
        return l2.ab;
    }

    static int b(l l2) {
        return l2.ac;
    }

    static void a(l l2) {
        l2.E();
    }

    static boolean b(l l2) {
        return l2.s;
    }

    static bg a(l l2) {
        return l2.a;
    }

    static bg a(l l2, bg bg2) {
        l2.a = null;
        return null;
    }

    static boolean c(l l2) {
        return l2.t;
    }

    static boolean d(l l2) {
        return l2.u;
    }

    static boolean a(l l2, boolean bl2) {
        l2.l = false;
        return false;
    }

    static boolean e(l l2) {
        return l2.v;
    }

    static boolean b(l l2, boolean bl2) {
        l2.u = false;
        return false;
    }

    static boolean c(l l2, boolean bl2) {
        l2.v = false;
        return false;
    }

    static void q() {
        l.z();
    }

    static int a(l l2, int n2) {
        l2.M = n2;
        return l2.M;
    }

    static int c(l l2) {
        return l2.af;
    }

    static int b(l l2, int n2) {
        l2.N = 0;
        return 0;
    }

    static {
        e = true;
        C = -1;
        a = new int[][]{{24, 4}, {28, 14}, {24, 24}, {14, 28}, {4, 24}, {0, 14}, {4, 4}};
        c = new String[]{"b", "d", "f", "g", "h", "k", "l", "m", "n", "p", "s", "t", "v", "z"};
        d = new String[]{"a", "e", "i", "o", "u"};
        w = false;
        b = "";
    }
}

