/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ax {
    private k a;
    public int f;
    public int g;
    protected byte h;
    protected byte i;
    public byte j;
    public byte k;
    private byte a;
    private byte b;
    private boolean a;
    public int h;
    public int i;
    public int j;
    private int a;
    private int b;

    public ax(byte by, byte by2, int n2, int n3) {
        this.h = by;
        this.i = by2;
        this.f = n2 * 10;
        this.g = n3 * 10;
        this.j = (byte)(n2 / 30);
        this.k = (byte)(n3 / 30);
        this.a = -1;
        this.b = -1;
        if (this.h != -1 && this.i != -1) {
            if (this.h == 0) {
                this.a = bi.d;
            }
            if (this.h == 1) {
                this.a = bi.e;
            }
            if (this.h == 2) {
                this.a = bi.f;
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
            if (this.a != null) {
                this.a = this.a.c;
                this.b = this.a.d;
                return;
            }
            System.out.println("ogr=" + this.h);
        }
    }

    public final int a() {
        return this.f / 10;
    }

    public final int b() {
        return this.g / 10;
    }

    public static int a(int n2, int n3, int n4, int n5) {
        return (int)Math.sqrt((n4 - n2) * (n4 - n2) + (n5 - n3) * (n5 - n3));
    }

    public static boolean a(byte by, byte by2) {
        return by >= 0 && by < bi.c && by2 >= 0 && by2 < bi.d;
    }

    public final boolean c() {
        return ax.a(this.j, this.k);
    }

    public final boolean d() {
        return this.j > 0 && this.j < bi.c - 1 && this.k > 0 && this.k < bi.d - 1;
    }

    public static boolean b(byte by, byte by2) {
        return by >= bi.e && by <= bi.e + bi.g && by2 >= bi.f && by2 <= bi.f + bi.h;
    }

    public final boolean e() {
        byte by = this.k;
        byte by2 = this.j;
        return by2 >= bi.i && by2 <= bi.i + bi.k && by >= bi.j && by <= bi.j + bi.l;
    }

    public static boolean a(int n2, int n3, int n4, int n5) {
        if (be.a(n2 -= bi.j, n3 -= bi.k, 0, 0, be.c, be.d)) {
            return true;
        }
        if (be.a(n2 - n4 / 2, n3 - n5 / 2, 0, 0, be.c, be.d)) {
            return true;
        }
        if (be.a(n2 + n4 / 2, n3 - n5 / 2, 0, 0, be.c, be.d)) {
            return true;
        }
        if (be.a(n2 + n4 / 2, n3 + n5 / 2, 0, 0, be.c, be.d)) {
            return true;
        }
        if (be.a(n2 - n4 / 2, n3 + n5 / 2, 0, 0, be.c, be.d)) {
            return true;
        }
        if (n4 >= be.c || n5 >= be.d) {
            if (n3 - n5 / 2 >= 0 && n3 - n5 / 2 <= be.d && n2 - n4 / 2 <= 0 && n2 + n4 / 2 >= be.c) {
                return true;
            }
            if (n3 + n5 / 2 >= 0 && n3 + n5 / 2 <= be.d && n2 - n4 / 2 <= 0 && n2 + n4 / 2 >= be.c) {
                return true;
            }
            if (n2 - n4 / 2 >= 0 && n2 - n4 / 2 <= be.c && n3 - n5 / 2 <= 0 && n3 + n5 / 2 >= be.d) {
                return true;
            }
            if (n2 + n4 / 2 >= 0 && n2 + n4 / 2 <= be.c && n3 - n5 / 2 <= 0 && n3 + n5 / 2 >= be.d) {
                return true;
            }
        }
        return false;
    }

    public boolean b() {
        Object object;
        if (this.a == -1 || this.b == -1) {
            try {
                throw new Exception("ERROR: only object class can use this function. u can initialize w & h params in subclass constructor of object");
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
        ax ax2 = this;
        object = ax2;
        object = this;
        return ax.a(ax2.f / 10, ((ax)object).g / 10, this.a, this.b);
    }

    public boolean a() {
        return this.h != 0 || this.i != 0;
    }

    public final boolean f() {
        boolean bl2 = this.a;
        this.a = false;
        return bl2;
    }

    public final void a(int n2, int n3) {
        this.f = n2 * 10;
        this.g = n3 * 10;
    }

    public void a(byte by, byte by2) {
        this.j = by;
        this.k = by2;
        this.a(by * 30 + 15, by2 * 30 + 15);
    }

    public void a() {
        this.f += this.h;
        this.g += this.i;
        if (bi.a % 3L == 0L) {
            this.j = (int)Math.sqrt(this.h * this.h + this.i * this.i);
        }
        this.j = (byte)(this.f / 10 / 30);
        this.k = (byte)(this.g / 10 / 30);
        if (this.a != this.j || this.b != this.k) {
            this.a = true;
            this.a = this.j;
            this.b = this.k;
        }
    }

    public void a(Graphics graphics) {
        int n2 = -bi.j;
        int n3 = -bi.k;
        if (this.a != null) {
            this.a.a = this.i;
            ax ax2 = this;
            ax ax3 = ax2;
            ax3 = this;
            this.a.a(ax2.f / 10 - this.a / 2 + n2, ax3.g / 10 - this.b / 2 + n3);
            this.a.a(graphics);
        }
    }
}

