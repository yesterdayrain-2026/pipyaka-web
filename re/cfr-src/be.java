/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Font
 *  javax.microedition.lcdui.Image
 *  javax.microedition.midlet.MIDlet
 */
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class be {
    public static boolean a = true;
    public static boolean b;
    public static String a;
    public static String b;
    public static String c;
    public static String d;
    public static long a;
    public static int a;
    public static byte a;
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static int b;
    public static final int[] a;
    public static w a;
    public static bi a;
    public static l a;
    public static a a;
    public static int c;
    public static int d;
    public static Font a;
    public static q a;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static int j;
    public static int k;
    public static int l;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    public static int q;
    public static int r;
    public static int s;
    public static int t;
    public static int u;
    public static int v;
    public static int w;
    public static int x;
    public static int y;
    public static int z;
    public static int A;
    private static int af;
    private static int ag;
    public static final byte[] a;
    public static final byte[] b;
    public static int B;
    public static int C;
    public static int D;
    public static int E;
    public static int F;
    public static int G;
    public static int H;
    public static int I;
    public static int J;
    public static int K;
    public static int L;
    public static int M;
    public static int N;
    public static int O;
    public static int P;
    public static int Q;
    public static boolean f;
    public static long b;
    public static String e;
    public static String f;
    public static boolean g;
    public static boolean h;
    public static int R;
    public static int S;
    public static boolean i;
    public static boolean j;
    public static boolean k;
    public static boolean l;
    public static String g;
    public static int T;
    public static int U;
    public static int V;
    public static byte b;
    public static byte c;
    public static long c;
    public static byte d;
    public static byte e;
    public static int[] b;
    public static int[] c;
    public static int[] d;
    public static boolean[] a;
    public static boolean[] b;
    public static int W;
    public static boolean m;
    public static byte f;
    public static byte g;
    public static byte h;
    public static boolean n;
    public static boolean o;
    public static int X;
    public static int[] e;
    public static int[] f;
    public static int[] g;
    public static int Y;
    public static int Z;
    public static boolean p;
    public static Vector a;
    public static Vector b;
    public static Random a;
    public static int aa;
    public static int ab;
    public static int ac;
    public static int ad;
    public static int ae;
    public static byte i;
    public static byte j;
    public static byte k;
    private static String h;

    public static void a() {
        int[] nArray = new int[]{-1, 0x66FFFFFF, -8323328};
        a = new a("/font/font.png", "/font/font.txt", "/font/font.cfg", nArray);
        new a("/font/font.png", "/font/font.txt", "/font/font.cfg", nArray).c = "`1~";
        be.a.b = "`2~";
        a.a = be.a("font/numbers_big.png", 14, 17);
        a.a();
    }

    public static void b() {
        y = (int)Runtime.getRuntime().totalMemory() / 1000;
        if (y - (z = (int)Runtime.getRuntime().freeMemory() / 1000) > A) {
            A = y - z;
        }
        if (af == 0) {
            af = Display.getDisplay((MIDlet)midlet.inst).numColors();
        }
        if (ag == 0) {
            ag = Display.getDisplay((MIDlet)midlet.inst).numAlphaLevels();
        }
    }

    public static void c() {
        b = true;
        C = -6;
        D = -7;
        E = -21;
        F = -22;
        G = 56;
        H = 52;
        I = 50;
        J = 54;
        K = 53;
        N = 48;
        O = 48;
        L = 42;
        M = 42;
        B = 49;
        Z = 16;
        k = true;
        V = 0;
        a = 0;
        c = false;
        T = 0;
        U = 0;
        h = true;
        g = 0;
        f = 1;
        n = false;
        h = 0;
        R = 40;
        S = 40;
        i = true;
        j = true;
        m = true;
        P = -1;
        Q = -1;
        f = false;
        b = 0L;
        e = "";
        String string = aw.a();
        o = false;
        g = false;
        g = aw.b();
        if ((g = be.a(g)).equals("")) {
            g = "Player";
        }
        g = g.substring(0, 1).toUpperCase() + g.substring(1, g.length()).toLowerCase();
        be.d();
        be.e();
    }

    public static void d() {
        int n2;
        d = 0;
        e = 0;
        c = 0L;
        b = new int[14];
        a = new boolean[14];
        for (n2 = 0; n2 < 14; ++n2) {
            be.b[n2] = 0;
            be.a[n2] = false;
        }
        be.b[0] = 100;
        be.a[0] = true;
        X = 250;
        c = new int[11];
        for (n2 = 0; n2 < 11; ++n2) {
            be.c[n2] = 0;
        }
        d = new int[5];
        b = new boolean[5];
        for (n2 = 0; n2 < 5; ++n2) {
            be.d[n2] = 0;
            be.b[n2] = false;
        }
        b = 0;
        c = (byte)-1;
        l.j();
    }

    public static void e() {
        int n2;
        l.a = new int[14];
        l.b = new int[5];
        l.c = new int[11];
        e = new int[14];
        for (n2 = 0; n2 < 14; ++n2) {
            l.a[n2] = bq.f[n2];
            be.e[n2] = bq.f[n2];
        }
        Y = 0;
        f = new int[11];
        for (n2 = 0; n2 < 11; ++n2) {
            be.f[n2] = 0;
            l.c[n2] = 0;
        }
        g = new int[5];
        for (n2 = 0; n2 < 5; ++n2) {
            l.b[n2] = bq.g[n2];
            be.g[n2] = bq.g[n2];
        }
    }

    public static boolean a() {
        if (bi.e == 0) {
            return true;
        }
        return a == 1 || a == 2;
    }

    public static byte[] a(int n2) {
        byte[] byArray = new byte[4];
        byte[] byArray2 = byArray;
        byArray[3] = (byte)n2;
        byArray2[2] = (byte)(n2 >> 8 & 0xFF);
        byArray2[1] = (byte)(n2 >> 16 & 0xFF);
        byArray2[0] = n2 >> 24;
        return byArray2;
    }

    public static int a(byte[] byArray) {
        return be.a(byArray[0], byArray[1], byArray[2], byArray[3]);
    }

    public static int a(byte by, byte by2, byte by3, byte by4) {
        int[] nArray = new int[4];
        int[] nArray2 = nArray;
        nArray[0] = by & 0xFF;
        nArray2[1] = by2 & 0xFF;
        nArray2[2] = by3 & 0xFF;
        nArray2[3] = by4 & 0xFF;
        int n2 = (nArray2[0] << 24) + (nArray2[1] << 16) + (nArray2[2] << 8) + nArray2[3];
        by = (byte)n2;
        return n2;
    }

    public static byte[] a(int[] nArray) {
        byte[] byArray = new byte[nArray.length << 2];
        int n2 = 0;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            byte[] byArray2 = be.a(nArray[i2]);
            for (int i3 = 0; i3 < 4; ++i3) {
                byArray[n2] = byArray2[i3];
                ++n2;
            }
        }
        return byArray;
    }

    public static int[] a(byte[] byArray) {
        int[] nArray = new int[byArray.length / 4];
        int n2 = 0;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            nArray[i2] = be.a(byArray[n2], byArray[n2 + 1], byArray[n2 + 2], byArray[n2 + 3]);
            n2 += 4;
        }
        return nArray;
    }

    private static int a(int n2) {
        if (n2 <= 0) {
            return -1;
        }
        int n3 = 0;
        while ((n2 >>= 1) != 0) {
            ++n3;
        }
        return n3;
    }

    private static int b(int n2) {
        if (n2 < 2) {
            return 0;
        }
        int n3 = n2;
        n2 = be.a(n2);
        return n3 - (2 << n2 - 1);
    }

    public static int[] a(int n2) {
        if (n2 <= 0) {
            return null;
        }
        int n3 = n2;
        int n4 = 0;
        do {
            ++n4;
        } while ((n3 = be.b(n3)) != 0);
        if (n4 != 0) {
            int[] nArray = new int[n4];
            n4 = 0;
            n3 = n2;
            do {
                nArray[n4++] = be.a(n3);
            } while ((n3 = be.b(n3)) != 0);
            return nArray;
        }
        return null;
    }

    public static boolean a(int n2, int n3, int n4, int n5, int n6, int n7) {
        return n2 >= 0 && n3 >= 0 && n2 <= n6 + 0 && n3 <= n7 + 0;
    }

    public static int a(int n2, int n3) {
        n2 = Math.abs(a.nextInt());
        return n2 % n3;
    }

    public static k a(String string, int n2, int n3) {
        Image image;
        try {
            image = Image.createImage((String)("/" + string));
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "ERROR: loading sprite: " + string;
            return null;
        }
        try {
            k k2 = new k(image, n2, n3);
            return k2;
        }
        catch (Exception exception) {
            String cfr_ignored_1 = "ERROR: loading sprite: " + string;
            return null;
        }
    }

    public static void f() {
        if (!q.b) {
            return;
        }
        o = a.a("/explosion.wav", 1, 200);
        k = a.a("/jump.wav", 1, 190);
        q = a.a("/heal.wav", 1, 180);
        f = a.a("/open.wav", 1, 170);
        w = a.a("/denied.wav", 1, 175);
        n = a.a("/egg.wav", 0, 160);
        x = a.a("/thunder.wav", 1, 155);
        s = a.a("/put.wav", 0, 150);
        t = a.a("/rake.wav", 1, 140);
        r = a.a("/infect.wav", 1, 130);
        l = a.a("/buy.wav", 0, 120);
        p = a.a("/get.wav", 0, 110);
        m = a.a("/boink.wav", 0, 100);
        i = a.a("/death1.wav", 0, 70);
        j = a.a("/death2.wav", 0, 70);
        g = a.a("/pain1.wav", 0, 50);
        h = a.a("/pain2.wav", 0, 50);
        v = a.a("/throw.wav", 0, 30);
        e = a.a("/move.wav", 0, 20);
        u = a.a("/step.wav", 0, 10);
    }

    public static int a() {
        if (j) {
            return S;
        }
        return 0;
    }

    public static int b() {
        if (i) {
            return R;
        }
        return 0;
    }

    public static void a(String string) {
        h = h + string + " ";
    }

    public static void g() {
        new ar().start();
    }

    public static String a(String string, int n2, a a2) {
        String string2;
        String string3;
        if (a2.a(string) <= n2) {
            return string;
        }
        int n3 = string.indexOf(a.a);
        if (n3 < 0) {
            string3 = string;
            string2 = "";
        } else {
            string3 = string.substring(0, n3);
            string2 = string.substring(n3, string.length());
        }
        n2 -= a2.a(string2);
        n2 -= a2.a("...");
        string = "";
        for (int i2 = 0; i2 < string3.length(); ++i2) {
            if (a2.a(string = string + string3.charAt(i2)) <= n2) continue;
            string = string.substring(0, string.length() - 1) + "...";
            break;
        }
        return string + string2;
    }

    public static void a(int n2) {
        if (be.b() != 0 && q.a) {
            if (n2 == 0) {
                a.a("/midi/music_game" + a.nextInt(5) + ".mid", 0);
                return;
            }
            a.a("/midi/music_game" + (n2 - 1) + ".mid", 0);
        }
    }

    public static String a(String string) {
        String string2 = "";
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            String string3 = c2 == '\u0430' || c2 == '\u0410' ? "a" : (c2 == '\u0431' || c2 == '\u0411' ? "b" : (c2 == '\u0432' || c2 == '\u0412' ? "v" : (c2 == '\u0433' || c2 == '\u0413' ? "g" : (c2 == '\u0434' || c2 == '\u0414' ? "d" : (c2 == '\u0435' || c2 == '\u0415' ? "e" : (c2 == '\u0451' || c2 == '\u0401' ? "e" : (c2 == '\u0436' || c2 == '\u0416' ? "zh" : (c2 == '\u0437' || c2 == '\u0417' ? "z" : (c2 == '\u0438' || c2 == '\u0418' ? "i" : (c2 == '\u0439' || c2 == '\u0419' ? "j" : (c2 == '\u043a' || c2 == '\u041a' ? "k" : (c2 == '\u043b' || c2 == '\u041b' ? "l" : (c2 == '\u043c' || c2 == '\u041c' ? "m" : (c2 == '\u043d' || c2 == '\u041d' ? "n" : (c2 == '\u043e' || c2 == '\u041e' ? "o" : (c2 == '\u043f' || c2 == '\u041f' ? "p" : (c2 == '\u0440' || c2 == '\u0420' ? "r" : (c2 == '\u0441' || c2 == '\u0421' ? "s" : (c2 == '\u0442' || c2 == '\u0422' ? "t" : (c2 == '\u0443' || c2 == '\u0423' ? "u" : (c2 == '\u0444' || c2 == '\u0424' ? "f" : (c2 == '\u0445' || c2 == '\u0425' ? "h" : (c2 == '\u0446' || c2 == '\u0426' ? "ts" : (c2 == '\u0447' || c2 == '\u0427' ? "ch" : (c2 == '\u0448' || c2 == '\u0428' ? "sh" : (c2 == '\u0449' || c2 == '\u0429' ? "sch" : (c2 == '\u044a' || c2 == '\u042a' ? "" : (c2 == '\u044b' || c2 == '\u042b' ? "y" : (c2 == '\u044c' || c2 == '\u042c' ? "'" : (c2 == '\u044d' || c2 == '\u042d' ? "e" : (c2 == '\u044e' || c2 == '\u042e' ? "ju" : (c2 == '\u044f' || c2 == '\u042f' ? "ja" : "" + c2))))))))))))))))))))))))))))))));
            string2 = string2 + string3;
        }
        return string2;
    }

    public static String a(int n2) {
        return "campaign/map" + n2 + ".map";
    }

    public static boolean a(int n2) {
        try {
            n2 = ((Object)((Object)midlet.inst)).getClass().getResourceAsStream("/maps/" + be.a(n2)).available() != 0 ? 1 : 0;
        }
        catch (Exception exception) {
            return false;
        }
        return n2 != 0;
    }

    public static void a(int n2, int n3) {
        if (!bi.c() && bi.b && (Y -= n3 * 10 * bq.c[n2] / bq.a[n2]) < 0) {
            Y = 0;
        }
    }

    public static void b(int n2, int n3) {
        if (!bi.c() && bi.b && (Y -= n3 * 10 * bq.d[n2] / bq.b[n2]) < 0) {
            Y = 0;
        }
    }

    public static void b(int n2) {
        if ((Y += n2 * 500) < 0) {
            Y = 0;
        }
    }

    static {
        a = "";
        a = 0;
        d = true;
        e = false;
        b = 0;
        a = new int[]{91, 109};
        a = null;
        y = 0;
        z = 0;
        A = 0;
        af = 0;
        ag = 0;
        a = new byte[]{0, -1, 0, 1};
        b = new byte[]{1, 0, -1, 0};
        W = 0;
        p = false;
        ab = 6;
        i = 0;
        j = (byte)2;
        k = (byte)3;
        h = "";
    }
}

