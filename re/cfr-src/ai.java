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
public final class ai {
    public int a;
    public Vector a = 1;
    private int b;

    public ai() {
        this.b = be.a.a() + be.a.a;
    }

    public final void a(Graphics graphics) {
        int n2 = this.a;
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            av av2 = (av)this.a.elementAt(i2);
            be.a.a(graphics, av2.a, be.c / 2, n2, -1, 2);
            n2 += this.b;
        }
    }

    public final void a(String string) {
        if (this.a.size() == 3) {
            this.a.removeElementAt(0);
        }
        this.a -= this.b;
        this.a.insertElementAt(new av(this, string), 0);
    }
}

