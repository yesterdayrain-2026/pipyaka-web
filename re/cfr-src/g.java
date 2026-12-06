/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.bluetooth.DiscoveryListener
 */
import javax.bluetooth.DiscoveryListener;

final class g
extends Thread {
    private final bd a;

    g(bd bd2) {
        this.a = bd2;
    }

    public final void run() {
        if (bd.b(this.a)) {
            try {
                g.sleep(5000L);
            }
            catch (Exception exception) {}
        }
        if (bd.c(this.a)) {
            return;
        }
        bd.a(this.a, true);
        try {
            bd.a(this.a, bd.a(this.a).searchServices(null, ad.a, bd.a(this.a), (DiscoveryListener)bd.a(this.a)));
            bd.b(this.a, true);
            return;
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "ss ex " + exception;
            bd.b(this.a);
            return;
        }
    }
}

