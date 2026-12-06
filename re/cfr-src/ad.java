/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.bluetooth.LocalDevice
 *  javax.bluetooth.UUID
 *  javax.microedition.io.Connector
 *  javax.microedition.io.StreamConnection
 *  javax.microedition.io.StreamConnectionNotifier
 */
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;
import javax.bluetooth.LocalDevice;
import javax.bluetooth.UUID;
import javax.microedition.io.Connector;
import javax.microedition.io.StreamConnection;
import javax.microedition.io.StreamConnectionNotifier;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ad
extends af {
    private int b;
    public static final UUID a = new UUID("F0E0D0C0B0A000908070605040302010", false);
    public static final UUID[] a = new UUID[]{a};
    private LocalDevice a;
    private StreamConnectionNotifier a;
    public boolean a;
    private Vector b = new Vector();
    private Vector c;
    private boolean c = new Vector();
    private StringBuffer a = false;

    ad(ac ac2, j j2) {
        super(ac2, j2);
        try {
            this.a = LocalDevice.getLocalDevice();
            boolean bl2 = this.a.setDiscoverable(10390323);
            String cfr_ignored_0 = "discoverable=" + bl2;
            this.a = new StringBuffer("btspp://");
            this.a.append("localhost").append(':');
            this.a.append(a.toString());
            this.a.append(";name=Ujaki");
        }
        catch (Exception exception) {
            String cfr_ignored_1 = "run ex " + exception;
            this.a.a(2);
            return;
        }
        this.a = true;
        this.a = (UUID)true;
        ah ah2 = new ah(this);
        ah2.start();
    }

    public final void a() {
        try {
            String string = this.a.toString();
            Object var2_2 = null;
            XConnection xConnection = null;
            XConnection xConnection2 = new XConnection();
            xConnection = string.startsWith("sms") ? xConnection2 : Connector.open((String)string);
            this.a = (StreamConnectionNotifier)xConnection;
            return;
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "open notif ex " + exception;
            this.a.a(2);
            return;
        }
    }

    public static String a(String string) {
        return string.substring(0, 20);
    }

    public final void b() {
        this.a = (UUID)3;
        this.a = false;
        this.d();
        this.b = 0;
        new au(this).start();
    }

    public final boolean a(bh bh2) {
        String cfr_ignored_0 = "C! url='" + bh2.a + "'";
        try {
            String string = bh2.a;
            Object var5_3 = null;
            XConnection xConnection = null;
            XConnection xConnection2 = new XConnection();
            xConnection = string.startsWith("sms") ? xConnection2 : Connector.open((String)string);
            StreamConnection streamConnection = (StreamConnection)xConnection;
            Object object = streamConnection.openInputStream();
            OutputStream outputStream = streamConnection.openOutputStream();
            object = new p((ac)this.a, (InputStream)object, outputStream);
            v0.a = (InputStream)bh2.a;
            ((p)object).a = (InputStream)bh2.a;
            this.b.addElement(streamConnection);
            this.a.addElement(object);
            return true;
        }
        catch (IOException iOException) {
            String cfr_ignored_1 = "C ex " + iOException;
        }
        catch (Exception exception) {
            String cfr_ignored_2 = "C ex " + exception;
            this.b = 1;
            this.a.a(5);
        }
        return false;
    }

    public final int a() {
        if (this.a == false || this.a == true) {
            return this.c.size();
        }
        return this.a.size();
    }

    public final void a(byte[] byArray) {
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            p p2 = (p)this.a.elementAt(i2);
            p2.a(byArray);
        }
    }

    public final void a(byte[] byArray, byte by) {
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            p p2 = (p)this.a.elementAt(i2);
            if (by == p2.b) continue;
            p2.a(byArray);
        }
    }

    public final void a(int n2, byte[] byArray) {
        p p2 = (p)this.a.elementAt(n2);
        p2.a(byArray);
    }

    public final void c() {
        this.b = 1;
        this.a = false;
        this.d();
        this.j();
        while (this.b.size() != 0) {
            StreamConnection streamConnection = (StreamConnection)this.b.elementAt(0);
            this.b.removeElementAt(0);
            try {
                streamConnection.close();
            }
            catch (Exception exception) {}
        }
        this.c.removeAllElements();
        this.a = null;
        this.a = null;
    }

    public final void d() {
        if (this.a != null) {
            try {
                this.a.close();
            }
            catch (Exception exception) {}
            this.a = null;
        }
    }

    public final void a(String string, int n2, byte[] byArray, byte by, boolean n3, boolean bl2) {
        this.a = (UUID)6;
        for (n3 = 0; n3 < this.a.size(); ++n3) {
            boolean bl3 = bl2;
            boolean bl4 = false;
            byte by2 = by;
            byte[] byArray2 = byArray;
            int n4 = n2;
            String string2 = string;
            byte by3 = (byte)(n3 + 2);
            bu bu2 = (bu)this.a.elementAt(n3);
            ad ad2 = this;
            bu2.a(n4);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(1);
                byteArrayOutputStream.write(by2);
                byteArrayOutputStream.write((byte)(bl4 ? 1 : 0));
                byteArrayOutputStream.write((byte)(bl3 ? 1 : 0));
                byteArrayOutputStream.write(by3);
                byteArrayOutputStream.write((byte)string2.getBytes().length);
                byteArrayOutputStream.write(string2.getBytes());
                byteArrayOutputStream.write(n4);
                byteArrayOutputStream.write(byArray2);
            }
            catch (Exception exception) {}
            bu2.b = by3;
            ((af)ad2).a(bu2, byteArrayOutputStream.toByteArray());
        }
    }

    public final void a(bu bu2, byte[] byArray) {
        bu2.a(byArray);
        bu2.f();
    }

    static StreamConnectionNotifier a(ad ad2) {
        return ad2.a;
    }

    static Vector a(ad ad2) {
        return ad2.c;
    }

    static boolean a(ad ad2) {
        return ad2.c;
    }

    static boolean a(ad ad2, boolean bl2) {
        ad2.c = true;
        return true;
    }

    static int a(ad ad2) {
        return ad2.b++;
    }

    static int b(ad ad2) {
        return ad2.b;
    }

    static int a(ad ad2, int n2) {
        ad2.b = 0;
        return 0;
    }
}

