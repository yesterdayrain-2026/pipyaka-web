/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.bluetooth.UUID
 */
import javax.bluetooth.UUID;

final class au
extends Thread {
    private final ad a;

    au(ad ad2) {
        this.a = ad2;
    }

    public final void run() {
        while (ad.a(this.a).size() > 0) {
            if (ad.a(this.a)) {
                try {
                    au.sleep(5000L);
                }
                catch (Exception exception) {}
            }
            if (this.a.b != 0) {
                return;
            }
            ad.a(this.a, true);
            bh bh2 = (bh)ad.a(this.a).elementAt(0);
            ad.a(this.a).removeElementAt(0);
            if (!this.a.a(bh2)) {
                if (this.a.b != 0) {
                    return;
                }
                ad.a(this.a);
                if (ad.b(this.a) <= 3) {
                    ad.a(this.a).insertElementAt(bh2, ad.a(this.a).size());
                } else {
                    ad.a(this.a, 0);
                }
            } else {
                ad.a(this.a, 0);
            }
            Thread.yield();
        }
        this.a.a = (UUID)4;
        this.a.a.a(1, true);
    }
}

