package defpackage;

import javax.microedition.media.Control;
import javax.microedition.media.protocol.DataSource;
import javax.microedition.media.protocol.SourceStream;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bn.class */
public final class bn extends DataSource {
    private String a;
    private String b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bc[] f484a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f485a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f486b;

    public bn(String str, String str2) {
        super(str);
        this.b = str;
        this.a = str2;
        this.f484a = new bc[1];
        this.f484a[0] = new bc(this.b, this.a);
    }

    public final void connect() {
    }

    public final void disconnect() {
    }

    public final void start() {
    }

    public final void stop() {
    }

    public final Control getControl(String str) {
        return null;
    }

    public final Control[] getControls() {
        return null;
    }

    public final SourceStream[] getStreams() {
        return this.f484a;
    }

    public final String getContentType() {
        return this.a;
    }

    public final void a() {
        this.f484a[0].a = 0L;
    }
}
