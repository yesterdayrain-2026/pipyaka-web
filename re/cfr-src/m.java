/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.HttpConnection
 */
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.microedition.io.HttpConnection;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class m
implements Runnable {
    private Thread a;
    private String b;
    public String a;
    public boolean a;
    private HttpConnection a;
    private InputStream a;
    private ByteArrayOutputStream a = null;

    public m(String string, long l2) {
        this.b = string;
        this.a = new Thread(this);
        this.a.start();
        Object var4_3 = null;
        long l3 = 0L;
        Object var7_5 = null;
        l3 = bi._n();
    }

    public final void run() {
        this.a = true;
    }

    public static String[] a(String string, char c2) {
        if (string != null) {
            int n2;
            int n3 = 1;
            for (n2 = 0; n2 < string.length(); ++n2) {
                if (string.charAt(n2) != c2) continue;
                ++n3;
            }
            String[] stringArray = new String[n3];
            for (n2 = 0; n2 < stringArray.length; ++n2) {
                stringArray[n2] = "";
            }
            n3 = 0;
            for (n2 = 0; n2 < string.length(); ++n2) {
                if (string.charAt(n2) == c2) {
                    if (n2 == 0) continue;
                    ++n3;
                    continue;
                }
                if (string.charAt(n2) == '\n') continue;
                int n4 = n3;
                stringArray[n4] = stringArray[n4] + "" + string.charAt(n2);
            }
            return stringArray;
        }
        return null;
    }
}

