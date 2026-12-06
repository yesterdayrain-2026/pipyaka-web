package defpackage;

import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bb.class */
public final class bb {
    public int a;
    public int b;
    private int f;
    public int c;
    private int g;
    private int h;
    public int d;
    public int e;

    public bb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.f = i3;
        this.h = 0;
        if (this.a == 0) {
            if (t.f718a == 1 && t.f734b) {
                t.f734b = false;
                t.f718a = 2;
                bb bbVar = new bb(4, this.b, t.f721d);
                t.f722a.addElement(bbVar);
                this.b += bbVar.c;
                t.b(this.b);
                this.h = 4;
            } else if (t.f718a == 3 && t.f734b) {
                t.f734b = false;
                t.f718a = 4;
                t.b(this.b);
                this.h = 4;
            } else if (t.f718a == 5 && t.f734b) {
                t.f734b = false;
                t.f718a = 6;
                t.b(this.b);
                this.h = 4;
            } else {
                while (this.h == t.f730e) {
                    this.h = be.f312a.nextInt(4);
                }
                t.f730e = this.h;
                if (t.f718a >= 2) {
                    if (t.f718a == 7) {
                        t.a = true;
                    }
                    t.f734b = true;
                }
            }
        } else if (this.a == 3) {
            this.e = be.f312a.nextInt(18);
            this.h = be.f312a.nextInt(2);
            this.d = be.f312a.nextInt(t.f731f) + 2;
        } else if (this.a != 4) {
            this.h = be.f312a.nextInt(3);
        }
        if (this.a == 0) {
            this.c = t.f723a[this.h].getWidth();
            this.g = t.f723a[this.h].getHeight();
            this.f -= this.g;
            return;
        }
        if (this.a == 1) {
            this.c = t.f724b[this.h].getWidth();
            this.g = t.f724b[this.h].getHeight();
            return;
        }
        if (this.a == 2) {
            this.c = t.f725c[this.h].getWidth();
            this.g = t.f725c[this.h].getHeight();
        } else if (this.a == 3) {
            this.c = t.f727a[this.h].c;
            this.g = t.f727a[this.h].d;
        } else if (this.a == 4) {
            this.c = t.f728a.getWidth();
            this.g = t.f728a.getHeight();
            this.f -= this.g;
            this.e = 0;
        }
    }

    public final void a(Graphics graphics) {
        int i = this.b + t.f719b;
        int i2 = this.f + (t.f720c / 10);
        if (this.a == 0) {
            graphics.drawImage(t.f723a[this.h], i, i2, 0);
            return;
        }
        if (this.a == 1) {
            graphics.drawImage(t.f724b[this.h], i, i2, 0);
            return;
        }
        if (this.a == 2) {
            graphics.drawImage(t.f725c[this.h], i, i2, 0);
            return;
        }
        if (this.a != 3) {
            if (this.a == 4) {
                graphics.drawImage(t.f728a, i, i2, 0);
            }
        } else {
            t.f727a[this.h].a = this.e / 3;
            t.f727a[this.h].a(i, i2);
            t.f727a[this.h].a(graphics);
        }
    }
}
