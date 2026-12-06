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
public final class bs
extends ax {
    public static int a = 0;
    private static byte[] a = new byte[]{4, 5, 6, 7};
    private static byte[] b = new byte[]{0, 1, 2, 3, 4};
    public byte a;
    private byte b;
    private byte c;
    public i a;
    private int d;
    public int b;
    public int c;
    private int e;
    public boolean a;
    public boolean b;

    public bs(byte by, k k2, int n2, int n3, int n4, int n5, int n6) {
        super((byte)-1, (byte)-1, n3, n4);
        this.a = by;
        this.h = n5;
        this.i = n6;
        this.e = 0;
        this.d = -1;
        switch (this.a) {
            case 0: {
                this.a = new i(k2);
                this.a.a((byte)4, (byte)2);
                this.b = 0;
                this.b = n2 + be.a.nextInt(25);
                this.e = 10;
                this.c = (byte)3;
                break;
            }
            case 1: {
                this.a = new i(k2);
                this.a.a(b, true, false, (byte)1);
                this.b = 0;
                this.d = this.b = n2;
                this.e = 1;
                this.c = (byte)2;
            }
        }
        if (bi.f != null) {
            bi.f.addElement(this);
            ++a;
        }
    }

    public final void a() {
        super.a();
        this.a.b();
        boolean bl2 = false;
        if (this.d != -1) {
            --this.d;
            if (this.d < 0) {
                this.d = 0;
            }
        }
        if (this.a == 0) {
            if (this.b == 0 && !this.a.a) {
                this.a.a(a, true, false, this.c);
                this.b = 1;
                this.d = this.b;
            }
            if (this.b == 1 && this.d == 0) {
                this.a.a();
                this.a.a((byte)(this.a.a.g - 1), this.c);
                this.b = (byte)2;
            }
            if (this.b == 2 && !this.a.a) {
                bl2 = true;
            }
        } else if (this.a == 1) {
            if (this.b == 0 && this.d == 0) {
                this.a.a();
                this.a.a((byte)(this.a.a.g - 1), this.c);
                this.b = 1;
            }
            if (this.b == 1 && !this.a.a) {
                bl2 = true;
            }
        }
        this.c += this.e;
        if (bl2) {
            bs bs2 = this;
            this.a = true;
        }
    }

    public final void a(Graphics object) {
        Graphics graphics = object;
        bs bs2 = this;
        object = bs2;
        object = this;
        this.a.a(graphics, bs2.f / 10 - bi.j, object.g / 10 - this.c / 10 - bi.k);
    }
}

