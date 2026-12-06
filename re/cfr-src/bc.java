/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.media.Control
 *  javax.microedition.media.protocol.ContentDescriptor
 *  javax.microedition.media.protocol.SourceStream
 */
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.microedition.media.Control;
import javax.microedition.media.protocol.ContentDescriptor;
import javax.microedition.media.protocol.SourceStream;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bc
implements SourceStream {
    public long a;
    private long b = 0L;
    private ContentDescriptor a;
    private byte[] a = null;

    public bc(String string, String object) {
        try {
            int n2;
            this.a = new ContentDescriptor((String)object);
            String string2 = string;
            Class<?> clazz = this.getClass();
            InputStream inputStream = null;
            Object var8_8 = null;
            inputStream = bi._m(clazz, string2);
            object = inputStream;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] byArray = new byte[128];
            if (object == null) {
                String cfr_ignored_0 = "!!! not found: " + string;
            }
            while ((n2 = ((InputStream)object).read(byArray)) > 0) {
                byteArrayOutputStream.write(byArray, 0, n2);
            }
            this.a = byteArrayOutputStream.toByteArray();
            this.b = this.a.length;
            this.a = 0L;
            String cfr_ignored_1 = "stream created. size = " + this.b;
            return;
        }
        catch (Exception exception) {
            String cfr_ignored_2 = "MS in const " + exception;
            return;
        }
    }

    public final ContentDescriptor getContentDescriptor() {
        return this.a;
    }

    public final long getContentLength() {
        return this.b;
    }

    public final int read(byte[] byArray, int n2, int n3) {
        if (byArray == null) {
            throw new NullPointerException();
        }
        if (n2 < 0 || n3 < 0 || n2 + n3 > byArray.length) {
            throw new IndexOutOfBoundsException();
        }
        if (n3 == 0) {
            return 0;
        }
        if (this.a + (long)n3 > this.b) {
            n3 = (int)(this.b - this.a);
        }
        if (n3 <= 0) {
            return -1;
        }
        System.arraycopy(this.a, (int)this.a, byArray, n2, n3);
        this.a += (long)n3;
        return n3;
    }

    public final Control getControl(String string) {
        return null;
    }

    public final Control[] getControls() {
        return null;
    }

    public final int getTransferSize() {
        return -1;
    }

    public final long seek(long l2) {
        if (l2 >= this.b) {
            l2 = this.b - 1L;
        }
        if (l2 < 0L) {
            l2 = 0L;
        }
        this.a = l2;
        return this.a;
    }

    public final long tell() {
        return this.a;
    }

    public final int getSeekType() {
        return 2;
    }
}

