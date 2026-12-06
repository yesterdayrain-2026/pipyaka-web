/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class k {
    public int a;
    public int b = 0;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    private int[] a;
    private Image a = 0;

    public final void a(Graphics graphics) {
        graphics.drawRegion(this.a, this.a[this.a], 0, this.c, this.d, this.b, this.e, this.f, 0);
    }

    public final void a(int n2, int n3) {
        this.e = n2;
        this.f = n3;
    }

    public k(Image image, int n2, int n3) {
        this.a = image;
        this.c = n2;
        this.d = n3;
        this.a();
    }

    private void a() {
        this.g = this.a.getWidth() / this.c;
        this.a = new int[this.g];
        for (int i2 = 0; i2 < this.g; ++i2) {
            this.a[i2] = i2 * this.c;
        }
    }

    public k(Image image) {
        this.a = image;
        this.c = this.a.getWidth();
        this.d = this.a.getHeight();
        this.a();
    }

    public k(k k2) {
        this.a = k2.a;
        this.c = k2.c;
        this.d = k2.d;
        this.a();
    }
}

