package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:n.class */
public final class n extends u {
    private int i;
    private int j;
    private int k;
    public static Vector a = null;
    private int l;
    private int m;
    private int n;
    private int o;

    @Override // defpackage.u
    public final int a() {
        return this.j;
    }

    @Override // defpackage.u
    public final void a(int i) {
        this.j = i;
    }

    @Override // defpackage.u
    public final int b() {
        return this.k;
    }

    @Override // defpackage.u
    public final void b(int i) {
        this.k = i;
    }

    public n(k kVar) {
        super(kVar);
        this.i = 100;
        this.j = 0;
        this.k = 0;
        this.j = 100 * be.a(0, ((bi.f460c * 30) + (be.f272c / 2)) - 150);
        this.k = 100 * be.a(0, ((bi.f461d * 30) + (be.f273d / 2)) - 100);
        this.h = 0;
        if (a != null) {
            boolean z = true;
            int i = 3000;
            while (z && i > 0) {
                z = false;
                i--;
                for (int i2 = 0; i2 < a.size(); i2++) {
                    if (Math.abs(this.j - ((n) a.elementAt(i2)).j) / 100 < this.c && Math.abs(this.k - ((n) a.elementAt(i2)).k) / 100 < this.d) {
                        z = true;
                        this.j = 100 * be.a(0, ((bi.f460c * 30) + (be.f272c / 2)) - 150);
                        this.k = 100 * be.a(0, ((bi.f461d * 30) + (be.f273d / 2)) - 100);
                        break;
                    }
                }
            }
        }
        mo144a();
    }

    @Override // defpackage.u
    public final void b(int i, int i2) {
        this.j = i;
        this.k = i2;
    }

    @Override // defpackage.u
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final void mo144a() {
        double d = ((double) this.j) / 100.0d;
        float f = (float) (((double) this.j) / 100.0d);
        int i = this.c;
        int i2 = this.i;
        float f2 = (float) (d + ((double) ((float) (((double) (((((f - bi.f449j) - (be.f272c / 2)) + (i / 2)) * i2) / (be.f272c / 2))) - (((double) (i2 * 45)) / 100.0d)))));
        double d2 = ((double) this.k) / 100.0d;
        float f3 = (float) (((double) this.k) / 100.0d);
        int i3 = this.d;
        int i4 = this.i;
        float f4 = (float) (d2 + ((double) ((float) (((double) (((((f3 - bi.f450k) - (be.f273d / 2)) + (i3 / 2)) * i4) / (be.f273d / 2))) - (((double) (i4 * 70)) / 100.0d)))));
        this.l = (int) (f2 - bi.f449j);
        this.m = (int) (f4 - bi.f450k);
        this.n = (this.j / 100) - bi.f449j;
        this.o = (this.k / 100) - bi.f450k;
    }

    public final void b(Graphics graphics) {
        this.a = 1;
        a(this.n, this.o);
        a(graphics);
        this.a = 0;
        a(this.l, this.m);
        a(graphics);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final synchronized void m145b() {
        a.removeElement(this);
    }
}
