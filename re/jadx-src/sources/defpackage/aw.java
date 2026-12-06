package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Vector;
import javax.bluetooth.LocalDevice;
import javax.microedition.rms.RecordStore;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:aw.class */
public final class aw {
    private String a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Vector f84a = new Vector();

    public aw(String str, boolean z) {
        this.a = str;
        if (!z) {
            return;
        }
        try {
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(this.a, false);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(recordStoreOpenRecordStore.getRecord(1));
            recordStoreOpenRecordStore.closeRecordStore();
            while (true) {
                try {
                    new r(this, this.f84a, byteArrayInputStream);
                } catch (Exception unused) {
                    new StringBuffer().append("size=").append(this.f84a.size()).toString();
                    if (this.f84a.size() > 0) {
                        try {
                            if (d().equals(m22a(" "))) {
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                        this.f84a.removeAllElements();
                        return;
                    }
                    return;
                }
            }
        } catch (Exception e) {
            new StringBuffer().append("r err: ").append(e).toString();
        }
    }

    public final void a() {
        if (this.f84a.size() > 0) {
            a("t", new StringBuffer().append("").append(bi._n()).toString());
            a(" ", d());
        }
        try {
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(this.a, true);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (int i = 0; i < this.f84a.size(); i++) {
                r rVar = (r) this.f84a.elementAt(i);
                try {
                    byteArrayOutputStream.write((byte) rVar.a.length());
                    byteArrayOutputStream.write(rVar.a.getBytes());
                    byteArrayOutputStream.write(rVar.f712b);
                    if (rVar.f712b == 0) {
                        byteArrayOutputStream.write(rVar.f711a);
                    } else if (rVar.f712b == 1) {
                        byteArrayOutputStream.write((byte) rVar.b.length());
                        byteArrayOutputStream.write(rVar.b.getBytes());
                    }
                } catch (IOException unused) {
                }
            }
            byteArrayOutputStream.flush();
            if (recordStoreOpenRecordStore.getNextRecordID() == 1) {
                recordStoreOpenRecordStore.addRecord(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
            } else {
                recordStoreOpenRecordStore.setRecord(1, byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
            }
            recordStoreOpenRecordStore.closeRecordStore();
            byteArrayOutputStream.close();
        } catch (Exception unused2) {
        }
    }

    public final void b() {
        try {
            this.f84a.removeAllElements();
            this.f84a = null;
        } catch (Exception unused) {
        }
    }

    public final void a(String str, byte b) {
        if (bi._a0()) {
            return;
        }
        m23a(str, true).a(b);
    }

    public final void a(String str, long j) {
        a(str, new StringBuffer().append("").append(j).toString());
    }

    public final void a(String str, String str2) {
        r rVarM23a = m23a(str, true);
        rVarM23a.f712b = (byte) 1;
        rVarM23a.b = str2;
    }

    public final void a(String str, boolean z) {
        r rVarM23a = m23a(str, true);
        if (z) {
            rVarM23a.a((byte) 1);
        } else {
            rVarM23a.a((byte) 0);
        }
    }

    public final byte a(String str) {
        r rVarM23a = m23a(str, false);
        if (rVarM23a == null) {
            throw new bj();
        }
        return rVarM23a.f711a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final int m19a(String str) {
        return Integer.parseInt(m22a(str));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final long m20a(String str) {
        return Long.parseLong(m22a(str));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final boolean m21a(String str) {
        return a(str) == 1;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final String m22a(String str) {
        r rVarM23a = m23a(str, false);
        if (rVarM23a == null) {
            throw new bj();
        }
        return rVarM23a.b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private r m23a(String str, boolean z) {
        for (int i = 0; i < this.f84a.size(); i++) {
            r rVar = (r) this.f84a.elementAt(i);
            if (rVar.a.equals(str)) {
                return rVar;
            }
        }
        if (!z) {
            return null;
        }
        r rVar2 = new r(this, str);
        this.f84a.addElement(rVar2);
        return rVar2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m24a() {
        String property;
        String property2 = null;
        try {
            property = System.getProperty("microedition.platform");
        } catch (Exception unused) {
            property = null;
        }
        if (property != null) {
            try {
                if (property.indexOf("Sony") >= 0) {
                    property2 = System.getProperty("com.sonyericsson.imei");
                } else if (property.indexOf("Samsung") >= 0) {
                    property2 = System.getProperty("com.samsung.imei");
                } else if (property.indexOf("Moto") >= 0) {
                    property2 = System.getProperty("com.motorola.IMEI");
                } else if (property.indexOf("Nokia") >= 0) {
                    String property3 = System.getProperty("phone.imei");
                    property2 = property3;
                    if (property3 == null) {
                        property2 = System.getProperty("com.nokia.IMEI");
                    }
                    if (property2 == null) {
                        property2 = System.getProperty("com.nokia.mid.imei");
                    }
                } else if (property.indexOf("Siemens") >= 0) {
                    property2 = System.getProperty("com.siemens.imei");
                }
            } catch (Exception unused2) {
                property2 = null;
            }
        }
        if (property2 == null) {
            property2 = "";
        }
        if (property2.equals("")) {
            try {
                property2 = System.getProperty("IMEI");
            } catch (Exception unused3) {
                property2 = null;
            }
        }
        if (property2 == null) {
            property2 = "";
        }
        if (!property2.equals("")) {
            String string = "";
            for (int i = 0; i < property2.length(); i++) {
                char cCharAt = property2.charAt(i);
                if (cCharAt >= '0' && cCharAt <= '9') {
                    string = new StringBuffer().append(string).append(cCharAt).toString();
                }
            }
            property2 = string;
        }
        return property2;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static String m25b() {
        try {
            Class<?> cls = ("javax.bluetooth.LocalDevice".equals("XMessage") || "javax.bluetooth.LocalDevice".equals("XConnection")) ? null : Class.forName("javax.bluetooth.LocalDevice");
            String friendlyName = LocalDevice.getLocalDevice().getFriendlyName();
            String str = friendlyName;
            if (friendlyName == null) {
                str = "";
            }
            return str;
        } catch (Throwable unused) {
            return "";
        }
    }

    private String c() {
        try {
            return m22a("t");
        } catch (Exception unused) {
            return " ";
        }
    }

    private String d() {
        String string = new StringBuffer().append(m24a()).append(c()).toString();
        String string2 = "";
        for (int i = 0; i < this.f84a.size(); i++) {
            r rVar = (r) this.f84a.elementAt(i);
            if (!rVar.a.equals(" ")) {
                string2 = new StringBuffer().append(string2).append(r.a(rVar)).toString();
            }
        }
        byte[] bytes = string.getBytes();
        byte[] bytes2 = string2.getBytes();
        byte[] bArr = new byte[bytes.length];
        int i2 = 0;
        for (int i3 = 0; i3 < bytes2.length; i3++) {
            bArr[i2] = (byte) (((bytes[i2] + bytes2[i2]) + i2) - i3);
            i2++;
            if (i2 == bytes.length) {
                i2 = 0;
            }
        }
        return new String(bArr);
    }
}
