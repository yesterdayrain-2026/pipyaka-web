package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.bluetooth.DeviceClass;
import javax.bluetooth.DiscoveryAgent;
import javax.bluetooth.DiscoveryListener;
import javax.bluetooth.LocalDevice;
import javax.bluetooth.RemoteDevice;
import javax.bluetooth.ServiceRecord;
import javax.microedition.io.StreamConnection;
import javax.microedition.io.StreamConnectionNotifier;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:bd.class */
public final class bd extends bg implements Runnable, DiscoveryListener {
    private boolean b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int f246b;
    private LocalDevice a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private DiscoveryAgent f247a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private StreamConnection f249a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private RemoteDevice f250a;
    private boolean c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private int f254c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ac f255a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private j f256a;
    private boolean d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f258a;
    private boolean e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private StreamConnectionNotifier f248a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Vector f251a = new Vector();

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Vector f252b = new Vector();

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private Vector f253c = new Vector();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bd f257a = this;

    bd(ac acVar, j jVar) {
        this.f256a = jVar;
        this.f255a = acVar;
        new Thread(this).start();
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a = LocalDevice.getLocalDevice();
            this.f247a = this.a.getDiscoveryAgent();
            this.a = 1;
            RemoteDevice[] remoteDeviceArrRetrieveDevices = this.f247a.retrieveDevices(0);
            if (remoteDeviceArrRetrieveDevices == null) {
                h();
                return;
            }
            if (remoteDeviceArrRetrieveDevices.length == 0) {
                h();
                return;
            }
            for (RemoteDevice remoteDevice : remoteDeviceArrRetrieveDevices) {
                a(remoteDevice);
            }
            this.a = 2;
            this.f256a.a();
        } catch (Exception unused) {
            this.f256a.mo126a(0);
            this.c = true;
        }
    }

    private void h() {
        this.f255a.a("i");
        this.a = 1;
        this.f251a.removeAllElements();
        this.f252b.removeAllElements();
        try {
            this.f247a.startInquiry(10390323, this);
            this.f255a.a("I");
        } catch (Exception unused) {
            i();
        }
    }

    private void i() {
        this.f256a.mo126a(0);
        this.c = true;
    }

    public final void deviceDiscovered(RemoteDevice remoteDevice, DeviceClass deviceClass) {
        if (this.a != 1 || this.c) {
            return;
        }
        a(remoteDevice);
    }

    private void a(RemoteDevice remoteDevice) {
        if (!this.c && this.f251a.indexOf(remoteDevice) == -1) {
            this.f251a.addElement(remoteDevice);
            String friendlyName = null;
            try {
                friendlyName = remoteDevice.getFriendlyName(false);
            } catch (IOException unused) {
            }
            if (friendlyName == null) {
                friendlyName = "";
            }
            String strM82a = friendlyName.equals("") ? "Unknown device" : be.m82a(friendlyName);
            this.f252b.addElement(strM82a);
            this.f256a.a(strM82a);
        }
    }

    public final void inquiryCompleted(int i) {
        if (!this.c && this.a == 3 && this.f250a != null) {
            j();
            return;
        }
        if (this.a != 1 || this.c) {
            return;
        }
        switch (i) {
            case 0:
                this.f255a.a("q");
                break;
            case 5:
                this.f255a.a("t");
                break;
            case 7:
                this.f255a.a("e");
                i();
                return;
            default:
                this.f255a.a("E");
                i();
                return;
        }
        this.a = 2;
        this.f256a.a();
    }

    @Override // defpackage.bg
    public final void a() {
        this.f255a.a("r");
        if (this.a == 2) {
            h();
        }
    }

    @Override // defpackage.bg
    public final void b() {
        if (this.c) {
            return;
        }
        this.a = 2;
        try {
            this.f247a.cancelInquiry(this.f257a);
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.bg
    public final void a(int i) {
        if (this.a == 2 || this.a == 1) {
            this.b = false;
            this.f246b = 0;
            this.d = false;
            if (i < this.f252b.size()) {
                this.f250a = (RemoteDevice) this.f251a.elementAt(i);
                if (this.a == 1) {
                    try {
                        this.a = 3;
                        this.f247a.cancelInquiry(this);
                        new e(this).start();
                        return;
                    } catch (Exception unused) {
                    }
                }
                j();
            }
        }
    }

    private void j() {
        if (this.e) {
            return;
        }
        this.b = true;
        this.a = 3;
        this.f253c.removeAllElements();
        new g(this).start();
    }

    public final void servicesDiscovered(int i, ServiceRecord[] serviceRecordArr) {
        if (this.a != 3 || this.c) {
            return;
        }
        for (ServiceRecord serviceRecord : serviceRecordArr) {
            this.f253c.addElement(serviceRecord);
        }
    }

    public final void serviceSearchCompleted(int i, int i2) {
        this.e = false;
        if (this.a != 3 || this.c) {
            return;
        }
        if (this.f253c.size() > 0) {
            new d(this).start();
        } else {
            new StringBuffer().append("ssc no services ").append(i2).toString();
            k();
        }
    }

    private void k() {
        if (this.c) {
            return;
        }
        this.f246b++;
        if (this.f246b <= 3) {
            this.f255a.a("R!");
            j();
        } else {
            this.a = 2;
            this.f256a.mo126a(1);
        }
    }

    private void l() {
        try {
            this.f248a.close();
        } catch (Exception unused) {
        }
        this.f248a = null;
    }

    @Override // defpackage.bg
    public final void c() {
        this.c = true;
        this.a = 7;
        try {
            this.f247a.cancelInquiry(this);
        } catch (Exception unused) {
        }
        try {
            this.f247a.cancelServiceSearch(this.f254c);
        } catch (Exception unused2) {
        }
        try {
            this.f251a.removeAllElements();
        } catch (Exception unused3) {
        }
        try {
            this.f252b.removeAllElements();
        } catch (Exception unused4) {
        }
        try {
            this.f253c.removeAllElements();
        } catch (Exception unused5) {
        }
        l();
        try {
            this.f323a.a();
        } catch (Exception unused6) {
        }
        this.f323a = null;
        try {
            this.f249a.close();
        } catch (Exception unused7) {
        }
        this.f249a = null;
        this.f250a = null;
        this.f257a = null;
        this.f255a = null;
        this.f256a = null;
    }

    @Override // defpackage.bg
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final int mo62a() {
        return this.f252b.size();
    }

    @Override // defpackage.bg
    public final void d() {
        this.f323a.j();
    }

    @Override // defpackage.bg
    public final void e() {
        if (bi._a0()) {
            return;
        }
        this.f323a.k();
    }

    static boolean a(bd bdVar) {
        return bdVar.b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m63a(bd bdVar) {
        bdVar.j();
    }

    static boolean b(bd bdVar) {
        return bdVar.d;
    }

    static boolean c(bd bdVar) {
        return bdVar.c;
    }

    static boolean a(bd bdVar, boolean z) {
        bdVar.d = true;
        return true;
    }

    static int a(bd bdVar, int i) {
        bdVar.f254c = i;
        return i;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static RemoteDevice m64a(bd bdVar) {
        return bdVar.f250a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static bd m65a(bd bdVar) {
        return bdVar.f257a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static DiscoveryAgent m66a(bd bdVar) {
        return bdVar.f247a;
    }

    static boolean b(bd bdVar, boolean z) {
        bdVar.e = true;
        return true;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static void m67b(bd bdVar) {
        bdVar.k();
    }

    static StreamConnectionNotifier a(bd bdVar, StreamConnectionNotifier streamConnectionNotifier) {
        bdVar.f248a = streamConnectionNotifier;
        return streamConnectionNotifier;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static StreamConnectionNotifier m68a(bd bdVar) {
        return bdVar.f248a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static LocalDevice m69a(bd bdVar) {
        return bdVar.a;
    }

    static boolean c(bd bdVar, boolean z) {
        bdVar.c = true;
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static j m70a(bd bdVar) {
        return bdVar.f256a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static Vector m71a(bd bdVar) {
        return bdVar.f253c;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    static void m72c(bd bdVar) {
        bdVar.l();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static ac m73a(bd bdVar) {
        return bdVar.f255a;
    }

    static StreamConnection a(bd bdVar, StreamConnection streamConnection) {
        bdVar.f249a = streamConnection;
        return streamConnection;
    }
}
