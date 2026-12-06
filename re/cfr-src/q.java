/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.media.Manager
 *  javax.microedition.media.Player
 *  javax.microedition.media.PlayerListener
 *  javax.microedition.media.control.VolumeControl
 *  javax.microedition.media.protocol.DataSource
 */
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.microedition.media.control.VolumeControl;
import javax.microedition.media.protocol.DataSource;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class q
implements PlayerListener {
    public static boolean a = true;
    public static boolean b = true;
    private Player a;
    private bn[] a;
    private Player b;
    private bn a;
    private String a;
    private int a = new bn[30];
    private int b = 0;

    public q() {
        a = q.a("audio/midi");
        b = q.a("audio/x-wav");
        boolean bl2 = System.getProperty("supports.mixing").equals("true");
        if (!bl2) {
            b = false;
        }
        if (!b) {
            this.g();
        }
        String cfr_ignored_0 = "sound: " + a + " " + b + " " + bl2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(int n2, int n3) {
        if (n3 != be.a || w.d) {
            return;
        }
        if (this.a == null || n2 < 0 || be.a() == 0 || !b) {
            return;
        }
        if (n2 >= this.a.length) {
            return;
        }
        if (this.a[n2] == null) {
            return;
        }
        if (!be.o && this.a[n2].a == 0) {
            return;
        }
        if (this.a != null) {
            if (this.a.getState() == 400) {
                if (!be.o) return;
                if (this.a != -1 && this.a[this.a].b >= this.a[n2].b) {
                    return;
                }
            }
        } else {
            this.a = -1;
        }
        this.a[n2].a();
        if (n2 != this.a) {
            q.a(this.a);
            this.a = this.a(this.a[n2]);
            if (this.a == null) {
                return;
            }
        }
        this.a(this.a, n2);
    }

    private void a(Player player, int n2) {
        if (player == null) {
            return;
        }
        try {
            if (player.getState() == 100) {
                player.prefetch();
                player.realize();
            }
            if (player.getState() != 0) {
                if (n2 != -1) {
                    this.a = n2;
                }
                player.start();
            }
            return;
        }
        catch (Exception exception) {
            if (n2 != -1) {
                this.a = -1;
            }
            q.a(player);
            String cfr_ignored_0 = "play ex " + exception + "ps =" + this.a.getState();
            return;
        }
    }

    private static boolean a(String string) {
        String[] stringArray = Manager.getSupportedContentTypes(null);
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].indexOf(string) < 0) continue;
            return true;
        }
        return false;
    }

    public final void a(String string, int n2) {
        this.a = string;
        if (n2 != be.a || w.d) {
            return;
        }
        if (!a || be.b() == 0) {
            return;
        }
        q.a(this.b);
        this.a = null;
        try {
            this.a = new bn(this.a, "audio/midi");
            this.a.a();
            this.b = Manager.createPlayer((DataSource)this.a);
            this.b.realize();
            q.b(this.b, be.b());
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "get m player ex " + exception;
            a = false;
            be.i = false;
            be.R = 0;
            this.b = null;
            this.a = null;
            return;
        }
        try {
            if (this.b.getState() == 100) {
                this.b.prefetch();
                this.b.realize();
            }
            if (this.b.getState() != 0) {
                this.b.setLoopCount(-1);
                this.b.start();
            }
            return;
        }
        catch (Exception exception) {
            q.a(this.b);
            String cfr_ignored_1 = "musicplay ex " + exception + "ps =" + this.b.getState();
            return;
        }
    }

    private Player a(bn bn2) {
        try {
            bn2 = Manager.createPlayer((DataSource)bn2);
            bn2.realize();
            q.b((Player)bn2, be.a());
        }
        catch (Exception exception) {
            b = false;
            this.g();
            String cfr_ignored_0 = "get player ex " + exception;
            return null;
        }
        try {
            bn2.realize();
            bn2.prefetch();
        }
        catch (Exception exception) {
            String cfr_ignored_1 = "pref ex " + exception;
        }
        return bn2;
    }

    public final int a(String string, int n2, int n3) {
        if (!b || this.a == null) {
            return -1;
        }
        this.a[this.b] = new bn(string, "audio/x-wav");
        this.a[this.b].a = n2;
        this.a[this.b].b = n3;
        ++this.b;
        return this.b - 1;
    }

    private static void a(Player player) {
        if (player == null) {
            return;
        }
        try {
            player.close();
            return;
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "stop player ex " + exception;
            return;
        }
    }

    public final void a() {
        if (this.b != null) {
            q.b(this.b, be.b());
        }
    }

    public final void b() {
        if (this.a != null) {
            q.b(this.a, be.a());
        }
    }

    private static void b(Player player, int n2) {
        if (player == null) {
            return;
        }
        try {
            player = (VolumeControl)player.getControl("VolumeControl");
            if (player != null) {
                player.setLevel(n2);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void c() {
        q.a(this.a);
        q.a(this.b);
        this.g();
        this.b = null;
        this.a = null;
    }

    private void g() {
        be.j = false;
        be.S = 0;
        if (this.a != null) {
            for (int i2 = 0; i2 < this.a.length; ++i2) {
                this.a[i2] = null;
            }
            this.a = null;
        }
        System.gc();
    }

    public final void d() {
        q.a(this.b);
    }

    public final void e() {
        q.b(this.b, 0);
    }

    public final void f() {
        if (w.d) {
            return;
        }
        if (!a || be.b() == 0) {
            return;
        }
        if (this.b != null && this.b.getState() == 400) {
            q.b(this.b, be.b());
            return;
        }
        this.a(this.a, be.a);
    }

    public final void playerUpdate(Player player, String string, Object object) {
    }
}

