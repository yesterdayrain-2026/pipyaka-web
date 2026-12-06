package defpackage;

import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ax.class */
public class ax {
    private k a;
    public int f;
    public int g;
    protected byte h;
    protected byte i;
    public byte j;
    public byte k;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte f85a;
    private byte b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f86a;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public int f87h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public int f88i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public int f89j;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f90a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int f91b;

    public ax(byte b, byte b2, int i, int i2) {
        this.h = b;
        this.i = b2;
        this.f = i * 10;
        this.g = i2 * 10;
        this.j = (byte) (i / 30);
        this.k = (byte) (i2 / 30);
        this.f90a = -1;
        this.f91b = -1;
        if (this.h == -1 || this.i == -1) {
            return;
        }
        if (this.h == 0) {
            this.a = bi.f362d;
        }
        if (this.h == 1) {
            this.a = bi.f363e;
        }
        if (this.h == 2) {
            this.a = bi.f364f;
        }
        if (this.h == 3) {
            this.a = bi.bi;
        }
        if (this.h == 4) {
            this.a = bi.bj;
        }
        if (this.h == 5) {
            this.a = bi.bk;
        }
        if (this.a == null) {
            System.out.println(new StringBuffer().append("ogr=").append((int) this.h).toString());
        } else {
            this.f90a = this.a.c;
            this.f91b = this.a.d;
        }
    }

    public final int a() {
        return this.f / 10;
    }

    /* JADX INFO: renamed from: b */
    public final int mo35b() {
        return this.g / 10;
    }

    public static int a(int i, int i2, int i3, int i4) {
        return (int) Math.sqrt(((i3 - i) * (i3 - i)) + ((i4 - i2) * (i4 - i2)));
    }

    public static boolean a(byte b, byte b2) {
        return b >= 0 && b < bi.f460c && b2 >= 0 && b2 < bi.f461d;
    }

    public final boolean c() {
        return a(this.j, this.k);
    }

    public final boolean d() {
        return this.j > 0 && this.j < bi.f460c - 1 && this.k > 0 && this.k < bi.f461d - 1;
    }

    public static boolean b(byte b, byte b2) {
        return b >= bi.f463e && b <= bi.f463e + bi.f465g && b2 >= bi.f464f && b2 <= bi.f464f + bi.f466h;
    }

    public final boolean e() {
        byte b = this.j;
        byte b2 = this.k;
        return b >= bi.f467i && b <= bi.f467i + bi.f469k && b2 >= bi.f468j && b2 <= bi.f468j + bi.f470l;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m26a(int i, int i2, int i3, int i4) {
        int i5 = i - bi.f449j;
        int i6 = i2 - bi.f450k;
        if (be.a(i5, i6, 0, 0, be.f272c, be.f273d) || be.a(i5 - (i3 / 2), i6 - (i4 / 2), 0, 0, be.f272c, be.f273d) || be.a(i5 + (i3 / 2), i6 - (i4 / 2), 0, 0, be.f272c, be.f273d) || be.a(i5 + (i3 / 2), i6 + (i4 / 2), 0, 0, be.f272c, be.f273d) || be.a(i5 - (i3 / 2), i6 + (i4 / 2), 0, 0, be.f272c, be.f273d)) {
            return true;
        }
        if (i3 < be.f272c && i4 < be.f273d) {
            return false;
        }
        if (i6 - (i4 / 2) >= 0 && i6 - (i4 / 2) <= be.f273d && i5 - (i3 / 2) <= 0 && i5 + (i3 / 2) >= be.f272c) {
            return true;
        }
        if (i6 + (i4 / 2) >= 0 && i6 + (i4 / 2) <= be.f273d && i5 - (i3 / 2) <= 0 && i5 + (i3 / 2) >= be.f272c) {
            return true;
        }
        if (i5 - (i3 / 2) < 0 || i5 - (i3 / 2) > be.f272c || i6 - (i4 / 2) > 0 || i6 + (i4 / 2) < be.f273d) {
            return i5 + (i3 / 2) >= 0 && i5 + (i3 / 2) <= be.f272c && i6 - (i4 / 2) <= 0 && i6 + (i4 / 2) >= be.f273d;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean mo27b() {
        int i = this.f90a;
        Exception exc = i;
        if (i != -1) {
            int i2 = this.f91b;
            exc = i2;
            if (i2 == -1) {
            }
            return m26a(this.f / 10, this.g / 10, this.f90a, this.f91b);
        }
        try {
            exc = new Exception("ERROR: only object class can use this function. u can initialize w & h params in subclass constructor of object");
            throw exc;
        } catch (Exception e) {
            exc.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean mo28a() {
        return (this.f87h == 0 && this.f88i == 0) ? false : true;
    }

    public final boolean f() {
        boolean z = this.f86a;
        this.f86a = false;
        return z;
    }

    public final void a(int i, int i2) {
        this.f = i * 10;
        this.g = i2 * 10;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo29a(byte b, byte b2) {
        this.j = b;
        this.k = b2;
        a((b * 30) + 15, (b2 * 30) + 15);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo30a() {
        this.f += this.f87h;
        this.g += this.f88i;
        if (bi.f355a % 3 == 0) {
            this.f89j = (int) Math.sqrt((this.f87h * this.f87h) + (this.f88i * this.f88i));
        }
        this.j = (byte) ((this.f / 10) / 30);
        this.k = (byte) ((this.g / 10) / 30);
        if (this.f85a == this.j && this.b == this.k) {
            return;
        }
        this.f86a = true;
        this.f85a = this.j;
        this.b = this.k;
    }

    public void a(Graphics graphics) {
        int i = -bi.f449j;
        int i2 = -bi.f450k;
        if (this.a != null) {
            this.a.a = this.i;
            this.a.a(((this.f / 10) - (this.f90a / 2)) + i, ((this.g / 10) - (this.f91b / 2)) + i2);
            this.a.a(graphics);
        }
    }
}
