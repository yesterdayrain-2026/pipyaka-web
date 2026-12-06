/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;

final class ao
extends Thread {
    private final bu a;

    ao(bu bu2) {
        this.a = bu2;
    }

    public final void run() {
        while (this.a.a) {
            try {
                this.a.c();
            }
            catch (IOException iOException) {
                String cfr_ignored_0 = "R Exception " + iOException;
                if (be.a != null) {
                    String cfr_ignored_1 = "READ: " + iOException;
                }
                this.a.h();
            }
            try {
                ao.yield();
                ao.sleep(1L);
            }
            catch (Exception exception) {}
        }
    }
}

