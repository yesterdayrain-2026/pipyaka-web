/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.bluetooth.DeviceClass
 *  javax.bluetooth.DiscoveryAgent
 *  javax.bluetooth.DiscoveryListener
 *  javax.bluetooth.LocalDevice
 *  javax.bluetooth.RemoteDevice
 *  javax.bluetooth.ServiceRecord
 *  javax.microedition.io.StreamConnection
 *  javax.microedition.io.StreamConnectionNotifier
 */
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

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class bd
extends bg
implements Runnable,
DiscoveryListener {
    private boolean b;
    private int b;
    private LocalDevice a;
    private DiscoveryAgent a;
    private StreamConnectionNotifier a;
    private StreamConnection a;
    private RemoteDevice a;
    private boolean c;
    private Vector a;
    private Vector b;
    private Vector c;
    private int c;
    private ac a;
    private j a;
    private boolean d;
    private bd a;
    public String a = new Vector();
    private boolean e;

    bd(ac object, j j2) {
        this.b = new Vector();
        this.c = new Vector();
        this.a = j2;
        this.a = object;
        this.a = this;
        object = new Thread(this);
        ((Thread)object).start();
    }

    public final void run() {
        try {
            this.a = LocalDevice.getLocalDevice();
            this.a = this.a.getDiscoveryAgent();
        }
        catch (Exception exception) {
            this.a.a(0);
            this.c = true;
            return;
        }
        bd bd2 = this;
        this.a = (LocalDevice)true;
        RemoteDevice[] remoteDeviceArray = bd2.a.retrieveDevices(0);
        if (remoteDeviceArray == null) {
            bd2.h();
            return;
        }
        if (remoteDeviceArray.length == 0) {
            bd2.h();
            return;
        }
        for (int i2 = 0; i2 < remoteDeviceArray.length; ++i2) {
            bd2.a(remoteDeviceArray[i2]);
        }
        bd2.a = (LocalDevice)2;
        bd2.a.a();
    }

    private void h() {
        this.a.a("i");
        this.a = (LocalDevice)true;
        this.a.removeAllElements();
        this.b.removeAllElements();
        try {
            this.a.startInquiry(10390323, (DiscoveryListener)this);
            this.a.a("I");
            return;
        }
        catch (Exception exception) {
            this.i();
            return;
        }
    }

    private void i() {
        this.a.a(0);
        this.c = true;
    }

    public final void deviceDiscovered(RemoteDevice remoteDevice, DeviceClass deviceClass) {
        if (this.a != true || this.c) {
            return;
        }
        this.a(remoteDevice);
    }

    private void a(RemoteDevice remoteDevice) {
        if (this.c) {
            return;
        }
        if (this.a.indexOf(remoteDevice) == -1) {
            this.a.addElement(remoteDevice);
            String string = null;
            try {
                string = remoteDevice.getFriendlyName(false);
            }
            catch (IOException iOException) {}
            if (string == null) {
                string = "";
            }
            string = string.equals("") ? "Unknown device" : be.a(string);
            this.b.addElement(string);
            this.a.a(string);
        }
    }

    public final void inquiryCompleted(int n2) {
        if (!this.c && this.a == 3 && this.a != null) {
            this.j();
            return;
        }
        if (this.a != true || this.c) {
            return;
        }
        switch (n2) {
            case 7: {
                this.a.a("e");
                this.i();
                return;
            }
            case 5: {
                this.a.a("t");
                break;
            }
            case 0: {
                this.a.a("q");
                break;
            }
            default: {
                this.a.a("E");
                this.i();
                return;
            }
        }
        this.a = (LocalDevice)2;
        this.a.a();
    }

    public final void a() {
        this.a.a("r");
        if (this.a == 2) {
            this.h();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        this.a = (LocalDevice)2;
        try {
            this.a.cancelInquiry((DiscoveryListener)this.a);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void a(int n2) {
        if (this.a != 2 && this.a != true) {
            return;
        }
        this.b = false;
        this.b = 0;
        this.d = false;
        if (n2 < this.b.size()) {
            this.a = (RemoteDevice)this.a.elementAt(n2);
            if (this.a == true) {
                try {
                    this.a = (LocalDevice)3;
                    this.a.cancelInquiry((DiscoveryListener)this);
                    new e(this).start();
                    return;
                }
                catch (Exception exception) {}
            }
            this.j();
        }
    }

    private void j() {
        if (this.e) {
            return;
        }
        this.b = true;
        this.a = (LocalDevice)3;
        this.c.removeAllElements();
        new g(this).start();
    }

    public final void servicesDiscovered(int n2, ServiceRecord[] serviceRecordArray) {
        if (this.a != 3 || this.c) {
            return;
        }
        for (n2 = 0; n2 < serviceRecordArray.length; ++n2) {
            this.c.addElement(serviceRecordArray[n2]);
        }
    }

    public final void serviceSearchCompleted(int n2, int n3) {
        this.e = false;
        if (this.a != 3 || this.c) {
            return;
        }
        if (this.c.size() > 0) {
            bd bd2 = this;
            new d(bd2).start();
            return;
        }
        String cfr_ignored_0 = "ssc no services " + n3;
        this.k();
    }

    private void k() {
        if (!this.c) {
            ++this.b;
            if (this.b <= 3) {
                this.a.a("R!");
                this.j();
                return;
            }
            this.a = (LocalDevice)2;
            this.a.a(1);
        }
    }

    private void l() {
        try {
            this.a.close();
        }
        catch (Exception exception) {}
        this.a = null;
    }

    public final void c() {
        this.c = true;
        this.a = (LocalDevice)7;
        try {
            this.a.cancelInquiry((DiscoveryListener)this);
        }
        catch (Exception exception) {}
        try {
            this.a.cancelServiceSearch(this.c);
        }
        catch (Exception exception) {}
        try {
            this.a.removeAllElements();
        }
        catch (Exception exception) {}
        try {
            this.b.removeAllElements();
        }
        catch (Exception exception) {}
        try {
            this.c.removeAllElements();
        }
        catch (Exception exception) {}
        this.l();
        bd bd2 = this;
        try {
            bd2.a.a();
        }
        catch (Exception exception) {}
        bd2.a = null;
        try {
            bd2.a.close();
        }
        catch (Exception exception) {}
        bd2.a = null;
        this.a = null;
        this.a = null;
        this.a = null;
        this.a = null;
    }

    public final int a() {
        return this.b.size();
    }

    public final void d() {
        this.a.j();
    }

    public final void e() {
        Object var1_1 = null;
        if (bi._a0()) {
            return;
        }
        this.a.k();
    }

    static boolean a(bd bd2) {
        return bd2.b;
    }

    static void a(bd bd2) {
        bd2.j();
    }

    static boolean b(bd bd2) {
        return bd2.d;
    }

    static boolean c(bd bd2) {
        return bd2.c;
    }

    static boolean a(bd bd2, boolean bl2) {
        bd2.d = true;
        return true;
    }

    static int a(bd bd2, int n2) {
        bd2.c = n2;
        return bd2.c;
    }

    static RemoteDevice a(bd bd2) {
        return bd2.a;
    }

    static bd a(bd bd2) {
        return bd2.a;
    }

    static DiscoveryAgent a(bd bd2) {
        return bd2.a;
    }

    static boolean b(bd bd2, boolean bl2) {
        bd2.e = true;
        return true;
    }

    static void b(bd bd2) {
        bd2.k();
    }

    static StreamConnectionNotifier a(bd bd2, StreamConnectionNotifier streamConnectionNotifier) {
        bd2.a = streamConnectionNotifier;
        return bd2.a;
    }

    static StreamConnectionNotifier a(bd bd2) {
        return bd2.a;
    }

    static LocalDevice a(bd bd2) {
        return bd2.a;
    }

    static boolean c(bd bd2, boolean bl2) {
        bd2.c = true;
        return true;
    }

    static j a(bd bd2) {
        return bd2.a;
    }

    static Vector a(bd bd2) {
        return bd2.c;
    }

    static void c(bd bd2) {
        bd2.l();
    }

    static ac a(bd bd2) {
        return bd2.a;
    }

    static StreamConnection a(bd bd2, StreamConnection streamConnection) {
        bd2.a = streamConnection;
        return bd2.a;
    }
}

