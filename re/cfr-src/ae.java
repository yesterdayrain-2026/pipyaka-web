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
public final class ae {
    public int a;
    public int b;
    private k a;
    public i a;
    private byte a;
    public int c;
    public boolean a;
    public int d;
    public int e;

    public ae(k k2, byte by, int n2, int n3, int n4) {
        this.a = k2;
        this.a = n2;
        this.b = n3;
        this.c = n4;
        this.a = by;
        this.a = false;
        this.d = this.a.c;
        this.e = this.a.d;
        if (bi.g != null) {
            bi.g.addElement(this);
        }
    }

    public ae(i i2, int n2, int n3, int n4, boolean bl2) {
        this.a = i2;
        this.a = n2;
        this.b = n3;
        this.c = n4;
        this.a = bl2;
        this.d = this.a.a;
        this.e = this.a.b;
        if (bi.g != null) {
            bi.g.addElement(this);
        }
    }

    public static byte a(byte by, byte by2) {
        byte by3 = 0;
        if (bi.g != null) {
            for (int i2 = 0; i2 < bi.g.size(); ++i2) {
                if (((ae)bi.g.elementAt((int)i2)).a / 30 != by || ((ae)bi.g.elementAt((int)i2)).b / 30 != by2) continue;
                by3 = (byte)(by3 + 1);
            }
        }
        return by3;
    }

    public final void a(Graphics graphics) {
        if (this.a != null) {
            this.a.a = this.a;
            this.a.a(this.a - bi.j - this.a.c / 2, this.b - bi.k - this.a.d / 2);
            this.a.a(graphics);
            return;
        }
        if (this.a != null) {
            this.a.a(graphics, this.a - bi.j, this.b - bi.k);
        }
    }
}

