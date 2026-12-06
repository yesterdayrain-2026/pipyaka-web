package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:k.class */
public class k {
    public int a = 0;
    public int b = 0;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int[] f619a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Image f620a;

    public final void a(Graphics graphics) {
        graphics.drawRegion(this.f620a, this.f619a[this.a], 0, this.c, this.d, this.b, this.e, this.f, 0);
    }

    public final void a(int i, int i2) {
        this.e = i;
        this.f = i2;
    }

    public k(Image image, int i, int i2) {
        this.f620a = image;
        this.c = i;
        this.d = i2;
        a();
    }

    private void a() {
        this.g = this.f620a.getWidth() / this.c;
        this.f619a = new int[this.g];
        for (int i = 0; i < this.g; i++) {
            this.f619a[i] = i * this.c;
        }
    }

    public k(Image image) {
        this.f620a = image;
        this.c = this.f620a.getWidth();
        this.d = this.f620a.getHeight();
        a();
    }

    public k(k kVar) {
        this.f620a = kVar.f620a;
        this.c = kVar.c;
        this.d = kVar.d;
        a();
    }
}
