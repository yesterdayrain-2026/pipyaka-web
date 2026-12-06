package defpackage;

import java.util.Random;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:midlet.class */
public class midlet extends MIDlet {
    public static midlet inst;
    public static boolean qPaused;
    public static boolean qAppStarted;
    public static int _D_D = 0;

    protected void startApp() {
        if (_D_D != 0) {
            _d_d();
        } else {
            new bi(this)._e();
            _D_D++;
        }
    }

    protected void pauseApp() {
    }

    protected void destroyApp(boolean z) {
        be.f265d = true;
        w.f735a.setCurrent((Displayable) null);
        be.f269a = null;
        if (be.f275a != null) {
            be.f275a.c();
        }
    }

    public void init() {
        String appProperty = getAppProperty("MIDlet-Version");
        be.f259a = appProperty;
        if (appProperty == null) {
            be.f259a = "";
        }
        be.b();
    }

    public void exit() {
        notifyDestroyed();
        destroyApp(true);
    }

    public void _c_c() {
    }

    public void _d_d() {
        if (qAppStarted) {
            return;
        }
        qAppStarted = true;
        inst = this;
        be.f312a = new Random();
        be.f274a = Font.getFont(0, 0, 8);
        be.f268a = new w();
        t.b();
        be.f262a = 2;
        be.f275a = new q();
        bq.c();
        l.i();
        t.a();
    }

    public void _a_a() {
        _c_c();
    }

    public void _b_b() {
        _d_d();
    }
}
