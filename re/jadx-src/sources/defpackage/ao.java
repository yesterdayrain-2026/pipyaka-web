package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ao.class */
final class ao extends Thread {
    private final bu a;

    ao(bu buVar) {
        this.a = buVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (this.a.f582a) {
            try {
                this.a.c();
            } catch (IOException e) {
                new StringBuffer().append("R Exception ").append(e).toString();
                if (be.f270a != null) {
                    new StringBuffer().append("READ: ").append(e).toString();
                }
                this.a.h();
            }
            try {
                yield();
                sleep(1L);
            } catch (Exception unused) {
            }
        }
    }
}
