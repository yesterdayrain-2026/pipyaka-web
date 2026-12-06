/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.bluetooth.LocalDevice
 *  javax.microedition.rms.RecordStore
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Vector;
import javax.bluetooth.LocalDevice;
import javax.microedition.rms.RecordStore;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class aw {
    private String a;
    private Vector a;

    public aw(String object, boolean bl2) {
        block9: {
            this.a = object;
            this.a = new Vector();
            if (bl2) {
                try {
                    RecordStore recordStore = RecordStore.openRecordStore((String)this.a, (boolean)false);
                    object = new ByteArrayInputStream(recordStore.getRecord(1));
                    recordStore.closeRecordStore();
                }
                catch (Exception exception) {
                    String cfr_ignored_0 = "r err: " + exception;
                    return;
                }
                try {
                    while (true) {
                        new r(this, this.a, (ByteArrayInputStream)object);
                    }
                }
                catch (Exception exception) {
                    String cfr_ignored_1 = "size=" + this.a.size();
                    if (this.a.size() <= 0) break block9;
                    object = this;
                    try {
                        if (super.d().equals(((aw)object).a(" "))) {
                            return;
                        }
                    }
                    catch (Exception exception2) {}
                    ((aw)object).a.removeAllElements();
                }
            }
        }
    }

    public final void a() {
        Object object;
        if (this.a.size() > 0) {
            object = this;
            Object var6_2 = null;
            long l2 = 0L;
            Object var9_4 = null;
            l2 = bi._n();
            ((aw)object).a("t", "" + l2);
            ((aw)object).a(" ", super.d());
        }
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)this.a, (boolean)true);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (int i2 = 0; i2 < this.a.size(); ++i2) {
                object = (r)this.a.elementAt(i2);
                ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                try {
                    byteArrayOutputStream2.write((byte)((r)object).a.length());
                    byteArrayOutputStream2.write(((r)object).a.getBytes());
                    byteArrayOutputStream2.write(((r)object).b);
                    if (((r)object).b == 0) {
                        byteArrayOutputStream2.write(((r)object).a);
                        continue;
                    }
                    if (((r)object).b != 1) continue;
                    byteArrayOutputStream2.write((byte)((r)object).b.length());
                    byteArrayOutputStream2.write(((r)object).b.getBytes());
                    continue;
                }
                catch (IOException iOException) {}
            }
            byteArrayOutputStream.flush();
            if (recordStore.getNextRecordID() == 1) {
                recordStore.addRecord(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
            } else {
                recordStore.setRecord(1, byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
            }
            recordStore.closeRecordStore();
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void b() {
        try {
            this.a.removeAllElements();
            this.a = null;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void a(String object, byte by) {
        Object var3_3 = null;
        if (bi._a0()) {
            return;
        }
        object = this.a((String)object, true);
        ((r)object).a(by);
    }

    public final void a(String string, long l2) {
        this.a(string, "" + l2);
    }

    public final void a(String object, String string) {
        r r2 = this.a((String)object, true);
        object = r2;
        object = r2;
        r2.b = 1;
        ((r)object).b = string;
    }

    public final void a(String object, boolean bl2) {
        object = this.a((String)object, true);
        if (bl2) {
            ((r)object).a((byte)1);
            return;
        }
        ((r)object).a((byte)0);
    }

    public final byte a(String object) {
        if ((object = this.a((String)object, false)) == null) {
            throw new bj();
        }
        return ((r)object).a;
    }

    public final int a(String string) {
        string = this.a(string);
        return Integer.parseInt(string);
    }

    public final long a(String string) {
        string = this.a(string);
        return Long.parseLong(string);
    }

    public final boolean a(String string) {
        byte by = this.a(string);
        return by == 1;
    }

    public final String a(String object) {
        if ((object = this.a((String)object, false)) == null) {
            throw new bj();
        }
        return ((r)object).b;
    }

    private r a(String string, boolean bl2) {
        r r2;
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            r2 = (r)this.a.elementAt(i2);
            if (!r2.a.equals(string)) continue;
            return r2;
        }
        if (bl2) {
            r2 = new r(this, string);
            this.a.addElement(r2);
            return r2;
        }
        return null;
    }

    public static String a() {
        String string;
        String string2 = null;
        try {
            string = System.getProperty("microedition.platform");
        }
        catch (Exception exception) {
            string = null;
        }
        if (string != null) {
            try {
                if (string.indexOf("Sony") >= 0) {
                    string2 = System.getProperty("com.sonyericsson.imei");
                } else if (string.indexOf("Samsung") >= 0) {
                    string2 = System.getProperty("com.samsung.imei");
                } else if (string.indexOf("Moto") >= 0) {
                    string2 = System.getProperty("com.motorola.IMEI");
                } else if (string.indexOf("Nokia") >= 0) {
                    string2 = System.getProperty("phone.imei");
                    if (string2 == null) {
                        string2 = System.getProperty("com.nokia.IMEI");
                    }
                    if (string2 == null) {
                        string2 = System.getProperty("com.nokia.mid.imei");
                    }
                } else if (string.indexOf("Siemens") >= 0) {
                    string2 = System.getProperty("com.siemens.imei");
                }
            }
            catch (Exception exception) {
                string2 = null;
            }
        }
        if (string2 == null) {
            string2 = "";
        }
        if (string2.equals("")) {
            try {
                string2 = System.getProperty("IMEI");
            }
            catch (Exception exception) {
                string2 = null;
            }
        }
        if (string2 == null) {
            string2 = "";
        }
        if (!string2.equals("")) {
            String string3 = "";
            for (int i2 = 0; i2 < string2.length(); ++i2) {
                char c2 = string2.charAt(i2);
                if (c2 < '0' || c2 > '9') continue;
                string3 = string3 + c2;
            }
            string2 = string3;
        }
        return string2;
    }

    public static String b() {
        try {
            String string = "javax.bluetooth.LocalDevice";
            Object var1_1 = null;
            Class<?> clazz = null;
            clazz = string.equals("XMessage") || string.equals("XConnection") ? null : Class.forName(string);
            String string2 = LocalDevice.getLocalDevice().getFriendlyName();
            if (string2 == null) {
                string2 = "";
            }
            return string2;
        }
        catch (Throwable throwable) {
            return "";
        }
    }

    private String c() {
        try {
            return this.a("t");
        }
        catch (Exception exception) {
            return " ";
        }
    }

    private String d() {
        Object object;
        int n2;
        Object object2 = aw.a() + this.c();
        Object object3 = "";
        for (n2 = 0; n2 < this.a.size(); ++n2) {
            object = (r)this.a.elementAt(n2);
            if (((r)object).a.equals(" ")) continue;
            object3 = (String)object3 + r.a((r)object);
        }
        object2 = ((String)object2).getBytes();
        object3 = ((String)object3).getBytes();
        object = new byte[((Object)object2).length];
        n2 = 0;
        for (int i2 = 0; i2 < ((Object)object3).length; ++i2) {
            object[n2] = (byte)(object2[n2] + object3[n2] + n2 - i2);
            if (++n2 != ((Object)object2).length) continue;
            n2 = 0;
        }
        return new String((byte[])object);
    }
}

