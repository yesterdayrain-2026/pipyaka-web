package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Vector;
import javax.bluetooth.LocalDevice;
import javax.bluetooth.UUID;
import javax.microedition.io.Connector;
import javax.microedition.io.StreamConnection;
import javax.microedition.io.StreamConnectionNotifier;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:ad.class */
public final class ad extends af {
    private int b;
    public static final UUID a = new UUID("F0E0D0C0B0A000908070605040302010", false);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final UUID[] f20a = {a};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private LocalDevice f21a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private StreamConnectionNotifier f22a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f23a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Vector f24b;
    private Vector c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private boolean f25c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private StringBuffer f26a;

    ad(ac acVar, j jVar) {
        super(acVar, jVar);
        this.f23a = false;
        this.f24b = new Vector();
        this.c = new Vector();
        try {
            this.f21a = LocalDevice.getLocalDevice();
            new StringBuffer().append("discoverable=").append(this.f21a.setDiscoverable(10390323)).toString();
            this.f26a = new StringBuffer("btspp://");
            this.f26a.append("localhost").append(':');
            this.f26a.append(a.toString());
            this.f26a.append(";name=Ujaki");
            this.f23a = true;
            this.a = 1;
            new ah(this).start();
        } catch (Exception e) {
            new StringBuffer().append("run ex ").append(e).toString();
            this.f33a.mo126a(2);
        }
    }

    public final void a() {
        try {
            String string = this.f26a.toString();
            this.f22a = string.startsWith("sms") ? new XConnection() : Connector.open(string);
        } catch (Exception e) {
            new StringBuffer().append("open notif ex ").append(e).toString();
            this.f33a.mo126a(2);
        }
    }

    public static String a(String str) {
        return str.substring(0, 20);
    }

    @Override // defpackage.af
    public final void b() {
        this.a = 3;
        this.f23a = false;
        d();
        this.b = 0;
        new au(this).start();
    }

    public final boolean a(bh bhVar) {
        new StringBuffer().append("C! url='").append(bhVar.a).append("'").toString();
        try {
            String str = bhVar.a;
            StreamConnection xConnection = str.startsWith("sms") ? new XConnection() : Connector.open(str);
            p pVar = new p(this.f32a, xConnection.openInputStream(), xConnection.openOutputStream());
            pVar.f579a = bhVar.f325a;
            pVar.a = bhVar.f324a;
            this.f24b.addElement(xConnection);
            this.f31a.addElement(pVar);
            return true;
        } catch (IOException e) {
            new StringBuffer().append("C ex ").append(e).toString();
            return false;
        } catch (Exception e2) {
            new StringBuffer().append("C ex ").append(e2).toString();
            this.b = true;
            this.f33a.mo126a(5);
            return false;
        }
    }

    @Override // defpackage.af
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final int mo6a() {
        return (this.a == 0 || this.a == 1) ? this.c.size() : this.f31a.size();
    }

    @Override // defpackage.af
    public final void a(byte[] bArr) {
        for (int i = 0; i < this.f31a.size(); i++) {
            ((p) this.f31a.elementAt(i)).a(bArr);
        }
    }

    @Override // defpackage.af
    public final void a(byte[] bArr, byte b) {
        for (int i = 0; i < this.f31a.size(); i++) {
            p pVar = (p) this.f31a.elementAt(i);
            if (b != pVar.f580b) {
                pVar.a(bArr);
            }
        }
    }

    @Override // defpackage.af
    public final void a(int i, byte[] bArr) {
        ((p) this.f31a.elementAt(i)).a(bArr);
    }

    @Override // defpackage.af
    public final void c() {
        this.b = true;
        this.f23a = false;
        d();
        j();
        while (this.f24b.size() != 0) {
            StreamConnection streamConnection = (StreamConnection) this.f24b.elementAt(0);
            this.f24b.removeElementAt(0);
            try {
                streamConnection.close();
            } catch (Exception unused) {
            }
        }
        this.c.removeAllElements();
        this.f33a = null;
        this.f32a = null;
    }

    public final void d() {
        if (this.f22a != null) {
            try {
                this.f22a.close();
            } catch (Exception unused) {
            }
            this.f22a = null;
        }
    }

    @Override // defpackage.af
    public final void a(String str, int i, byte[] bArr, byte b, boolean z, boolean z2) {
        this.a = 6;
        for (int i2 = 0; i2 < this.f31a.size(); i2++) {
            bu buVar = (bu) this.f31a.elementAt(i2);
            byte b2 = (byte) (i2 + 2);
            buVar.a(i);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(1);
                byteArrayOutputStream.write(b);
                byteArrayOutputStream.write((byte) (0 != 0 ? 1 : 0));
                byteArrayOutputStream.write((byte) (z2 ? 1 : 0));
                byteArrayOutputStream.write(b2);
                byteArrayOutputStream.write((byte) str.getBytes().length);
                byteArrayOutputStream.write(str.getBytes());
                byteArrayOutputStream.write(i);
                byteArrayOutputStream.write(bArr);
            } catch (Exception unused) {
            }
            buVar.f580b = b2;
            a(buVar, byteArrayOutputStream.toByteArray());
        }
    }

    @Override // defpackage.af
    public final void a(bu buVar, byte[] bArr) {
        buVar.a(bArr);
        buVar.f();
    }

    static StreamConnectionNotifier a(ad adVar) {
        return adVar.f22a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static Vector m7a(ad adVar) {
        return adVar.c;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static boolean m8a(ad adVar) {
        return adVar.f25c;
    }

    static boolean a(ad adVar, boolean z) {
        adVar.f25c = true;
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static int m9a(ad adVar) {
        int i = adVar.b;
        adVar.b = i + 1;
        return i;
    }

    static int b(ad adVar) {
        return adVar.b;
    }

    static int a(ad adVar, int i) {
        adVar.b = 0;
        return 0;
    }
}
