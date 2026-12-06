package defpackage;

import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.microedition.media.control.VolumeControl;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:q.class */
public final class q implements PlayerListener {
    public static boolean a = true;
    public static boolean b = true;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Player f704a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Player f706b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bn f707a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f708a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f709a = -1;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int f710b = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bn[] f705a = new bn[30];

    public q() {
        a = a("audio/midi");
        b = a("audio/x-wav");
        boolean zEquals = System.getProperty("supports.mixing").equals("true");
        if (!zEquals) {
            b = false;
        }
        if (!b) {
            g();
        }
        new StringBuffer().append("sound: ").append(a).append(" ").append(b).append(" ").append(zEquals).toString();
    }

    public final void a(int i, int i2) {
        if (i2 != be.f262a || w.d || this.f705a == null || i < 0 || be.m79a() == 0 || !b || i >= this.f705a.length || this.f705a[i] == null) {
            return;
        }
        if (be.f305o || this.f705a[i].f485a != 0) {
            if (this.f704a == null) {
                this.f709a = -1;
            } else if (this.f704a.getState() == 400) {
                if (!be.f305o) {
                    return;
                }
                if (this.f709a != -1 && this.f705a[this.f709a].f486b >= this.f705a[i].f486b) {
                    return;
                }
            }
            this.f705a[i].a();
            if (i != this.f709a) {
                a(this.f704a);
                this.f704a = a(this.f705a[i]);
                if (this.f704a == null) {
                    return;
                }
            }
            a(this.f704a, i);
        }
    }

    private void a(Player player, int i) {
        if (player == null) {
            return;
        }
        try {
            if (player.getState() == 100) {
                player.prefetch();
                player.realize();
            }
            if (player.getState() != 0) {
                if (i != -1) {
                    this.f709a = i;
                }
                player.start();
            }
        } catch (Exception e) {
            if (i != -1) {
                this.f709a = -1;
            }
            a(player);
            new StringBuffer().append("play ex ").append(e).append("ps =").append(this.f704a.getState()).toString();
        }
    }

    private static boolean a(String str) {
        for (String str2 : Manager.getSupportedContentTypes((String) null)) {
            if (str2.indexOf(str) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final void a(String str, int i) {
        this.f708a = str;
        if (i != be.f262a || w.d || !a || be.m80b() == 0) {
            return;
        }
        a(this.f706b);
        this.f707a = null;
        try {
            this.f707a = new bn(this.f708a, "audio/midi");
            this.f707a.a();
            this.f706b = Manager.createPlayer(this.f707a);
            this.f706b.realize();
            b(this.f706b, be.m80b());
            try {
                if (this.f706b.getState() == 100) {
                    this.f706b.prefetch();
                    this.f706b.realize();
                }
                if (this.f706b.getState() != 0) {
                    this.f706b.setLoopCount(-1);
                    this.f706b.start();
                }
            } catch (Exception e) {
                a(this.f706b);
                new StringBuffer().append("musicplay ex ").append(e).append("ps =").append(this.f706b.getState()).toString();
            }
        } catch (Exception e2) {
            new StringBuffer().append("get m player ex ").append(e2).toString();
            a = false;
            be.f285i = false;
            be.R = 0;
            this.f706b = null;
            this.f707a = null;
        }
    }

    private Player a(bn bnVar) {
        try {
            Player playerCreatePlayer = Manager.createPlayer(bnVar);
            playerCreatePlayer.realize();
            b(playerCreatePlayer, be.m79a());
            try {
                playerCreatePlayer.realize();
                playerCreatePlayer.prefetch();
            } catch (Exception e) {
                new StringBuffer().append("pref ex ").append(e).toString();
            }
            return playerCreatePlayer;
        } catch (Exception e2) {
            b = false;
            g();
            new StringBuffer().append("get player ex ").append(e2).toString();
            return null;
        }
    }

    public final int a(String str, int i, int i2) {
        if (!b || this.f705a == null) {
            return -1;
        }
        this.f705a[this.f710b] = new bn(str, "audio/x-wav");
        this.f705a[this.f710b].f485a = i;
        this.f705a[this.f710b].f486b = i2;
        this.f710b++;
        return this.f710b - 1;
    }

    private static void a(Player player) {
        if (player == null) {
            return;
        }
        try {
            player.close();
        } catch (Exception e) {
            new StringBuffer().append("stop player ex ").append(e).toString();
        }
    }

    public final void a() {
        if (this.f706b != null) {
            b(this.f706b, be.m80b());
        }
    }

    public final void b() {
        if (this.f704a != null) {
            b(this.f704a, be.m79a());
        }
    }

    private static void b(Player player, int i) {
        if (player == null) {
            return;
        }
        try {
            VolumeControl control = player.getControl("VolumeControl");
            if (control != null) {
                control.setLevel(i);
            }
        } catch (Exception unused) {
        }
    }

    public final void c() {
        a(this.f704a);
        a(this.f706b);
        g();
        this.f706b = null;
        this.f707a = null;
    }

    private void g() {
        be.f286j = false;
        be.S = 0;
        if (this.f705a != null) {
            for (int i = 0; i < this.f705a.length; i++) {
                this.f705a[i] = null;
            }
            this.f705a = null;
        }
        System.gc();
    }

    public final void d() {
        a(this.f706b);
    }

    public final void e() {
        b(this.f706b, 0);
    }

    public final void f() {
        if (w.d || !a || be.m80b() == 0) {
            return;
        }
        if (this.f706b == null || this.f706b.getState() != 400) {
            a(this.f708a, be.f262a);
        } else {
            b(this.f706b, be.m80b());
        }
    }

    public final void playerUpdate(Player player, String str, Object obj) {
    }
}
