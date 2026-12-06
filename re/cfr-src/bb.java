/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class bb {
    public int a;
    public int b;
    private int f;
    public int c;
    private int g;
    private int h;
    public int d;
    public int e;

    public bb(int n2, int n3, int n4) {
        this.a = n2;
        this.b = n3;
        this.f = n4;
        this.h = 0;
        if (this.a == 0) {
            if (t.a == 1 && t.b) {
                t.b = false;
                t.a = 2;
                bb bb2 = new bb(4, this.b, t.d);
                t.a.addElement(bb2);
                this.b += bb2.c;
                t.b(this.b);
                this.h = 4;
            } else if (t.a == 3 && t.b) {
                t.b = false;
                t.a = 4;
                t.b(this.b);
                this.h = 4;
            } else if (t.a == 5 && t.b) {
                t.b = false;
                t.a = 6;
                t.b(this.b);
                this.h = 4;
            } else {
                while (this.h == t.e) {
                    this.h = be.a.nextInt(4);
                }
                t.e = this.h;
                if (t.a >= 2) {
                    if (t.a == 7) {
                        t.a = true;
                    }
                    t.b = true;
                }
            }
        } else if (this.a == 3) {
            this.e = be.a.nextInt(18);
            this.h = be.a.nextInt(2);
            this.d = be.a.nextInt(t.f) + 2;
        } else if (this.a != 4) {
            this.h = be.a.nextInt(3);
        }
        if (this.a == 0) {
            this.c = t.a[this.h].getWidth();
            this.g = t.a[this.h].getHeight();
            this.f -= this.g;
            return;
        }
        if (this.a == 1) {
            this.c = t.b[this.h].getWidth();
            this.g = t.b[this.h].getHeight();
            return;
        }
        if (this.a == 2) {
            this.c = t.c[this.h].getWidth();
            this.g = t.c[this.h].getHeight();
            return;
        }
        if (this.a == 3) {
            this.c = t.a[this.h].c;
            this.g = t.a[this.h].d;
            return;
        }
        if (this.a == 4) {
            this.c = t.a.getWidth();
            this.g = t.a.getHeight();
            this.f -= this.g;
            this.e = 0;
        }
    }

    public final void a(Graphics graphics) {
        int n2 = this.b + t.b;
        int n3 = this.f + t.c / 10;
        if (this.a == 0) {
            graphics.drawImage(t.a[this.h], n2, n3, 0);
            return;
        }
        if (this.a == 1) {
            graphics.drawImage(t.b[this.h], n2, n3, 0);
            return;
        }
        if (this.a == 2) {
            graphics.drawImage(t.c[this.h], n2, n3, 0);
            return;
        }
        if (this.a == 3) {
            t.a[this.h].a = this.e / 3;
            t.a[this.h].a(n2, n3);
            t.a[this.h].a(graphics);
            return;
        }
        if (this.a == 4) {
            graphics.drawImage(t.a, n2, n3, 0);
        }
    }
}

