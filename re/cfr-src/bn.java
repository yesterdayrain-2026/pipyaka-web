/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.media.Control
 *  javax.microedition.media.protocol.DataSource
 *  javax.microedition.media.protocol.SourceStream
 */
import javax.microedition.media.Control;
import javax.microedition.media.protocol.DataSource;
import javax.microedition.media.protocol.SourceStream;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bn
extends DataSource {
    private String a;
    private String b;
    private bc[] a;
    public int a;
    public int b;

    public bn(String string, String string2) {
        super(string);
        this.b = string;
        this.a = string2;
        this.a = new bc[1];
        this.a[0] = new bc(this.b, this.a);
    }

    public final void connect() {
    }

    public final void disconnect() {
    }

    public final void start() {
    }

    public final void stop() {
    }

    public final Control getControl(String string) {
        return null;
    }

    public final Control[] getControls() {
        return null;
    }

    public final SourceStream[] getStreams() {
        return this.a;
    }

    public final String getContentType() {
        return this.a;
    }

    public final void a() {
        this.a[0].a = 0L;
    }
}

