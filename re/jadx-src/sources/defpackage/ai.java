package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ai.class */
public final class ai {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Vector f36a = new Vector();
    public int a = 1;
    private int b = be.f271a.m1a() + be.f271a.f15a;

    public final void a(Graphics graphics) {
        int i = this.a;
        for (int i2 = 0; i2 < this.f36a.size(); i2++) {
            be.f271a.a(graphics, ((av) this.f36a.elementAt(i2)).a, be.f272c / 2, i, -1, 2);
            i += this.b;
        }
    }

    public final void a(String str) {
        if (this.f36a.size() == 3) {
            this.f36a.removeElementAt(0);
        }
        this.a -= this.b;
        this.f36a.insertElementAt(new av(this, str), 0);
    }
}
