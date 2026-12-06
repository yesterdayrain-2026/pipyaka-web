/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Font
 *  javax.microedition.midlet.MIDlet
 */
import java.util.Random;
import javax.microedition.lcdui.Font;
import javax.microedition.midlet.MIDlet;

public class midlet
extends MIDlet {
    public static midlet inst;
    public static boolean qPaused;
    public static boolean qAppStarted;
    public static int _D_D;

    protected void startApp() {
        if (_D_D == 0) {
            bi bi2 = new bi(this);
            bi2._e();
            ++_D_D;
        } else {
            this._d_d();
        }
    }

    protected void pauseApp() {
    }

    protected void destroyApp(boolean bl2) {
        be.d = true;
        w.a.setCurrent(null);
        be.a = null;
        if (be.a != null) {
            be.a.c();
        }
    }

    public void init() {
        be.a = this.getAppProperty("MIDlet-Version");
        if (be.a == null) {
            be.a = "";
        }
        be.b();
    }

    public void exit() {
        this.notifyDestroyed();
        this.destroyApp(true);
    }

    public void _c_c() {
    }

    public void _d_d() {
        if (!qAppStarted) {
            qAppStarted = true;
            inst = this;
            be.a = new Random();
            be.a = Font.getFont((int)0, (int)0, (int)8);
            be.a = new w();
            t.b();
            be.a = 2;
            be.a = new q();
            bq.c();
            l.i();
            t.a();
        }
    }

    public void _a_a() {
        this._c_c();
    }

    public void _b_b() {
        this._d_d();
    }

    static {
        _D_D = 0;
    }
}

