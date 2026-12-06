/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class n
extends u {
    private int i = 100;
    private int j = 100 * be.a(0, bi.c * 30 + be.c / 2 - 150);
    private int k = 100 * be.a(0, bi.d * 30 + be.d / 2 - 100);
    public static Vector a = null;
    private int l;
    private int m;
    private int n;
    private int o;

    public final int a() {
        return this.j;
    }

    public final void a(int n2) {
        this.j = n2;
    }

    public final int b() {
        return this.k;
    }

    public final void b(int n2) {
        this.k = n2;
    }

    public n(k k2) {
        super(k2);
        this.h = 0;
        if (a != null) {
            boolean bl2 = true;
            int n2 = 3000;
            block0: while (bl2 && n2 > 0) {
                bl2 = false;
                --n2;
                for (int i2 = 0; i2 < a.size(); ++i2) {
                    if (Math.abs(this.j - ((n)n.a.elementAt((int)i2)).j) / 100 >= this.c || Math.abs(this.k - ((n)n.a.elementAt((int)i2)).k) / 100 >= this.d) continue;
                    bl2 = true;
                    this.j = 100 * be.a(0, bi.c * 30 + be.c / 2 - 150);
                    this.k = 100 * be.a(0, bi.d * 30 + be.d / 2 - 100);
                    continue block0;
                }
            }
        }
        this.a();
    }

    public final void b(int n2, int n3) {
        this.j = n2;
        this.k = n3;
    }

    public final void a() {
        int n2 = this.i;
        int n3 = this.c;
        float f2 = (float)((double)this.j / 100.0);
        f2 = f2 - (float)bi.j - (float)(be.c / 2) + (float)(n3 / 2);
        float f3 = (float)((double)this.j / 100.0 + (double)((float)((double)(f2 * (float)n2 / (float)(be.c / 2)) - (double)(n2 * 45) / 100.0)));
        n2 = this.i;
        n3 = this.d;
        f2 = (float)((double)this.k / 100.0);
        f2 = f2 - (float)bi.k - (float)(be.d / 2) + (float)(n3 / 2);
        f2 = (float)((double)this.k / 100.0 + (double)((float)((double)(f2 * (float)n2 / (float)(be.d / 2)) - (double)(n2 * 70) / 100.0)));
        this.l = (int)(f3 - (float)bi.j);
        this.m = (int)(f2 - (float)bi.k);
        this.n = this.j / 100 - bi.j;
        this.o = this.k / 100 - bi.k;
    }

    public final void b(Graphics graphics) {
        this.a = (Vector)true;
        this.a(this.n, this.o);
        this.a(graphics);
        this.a = (Vector)false;
        this.a(this.l, this.m);
        this.a(graphics);
    }

    public final synchronized void b() {
        a.removeElement(this);
    }
}

