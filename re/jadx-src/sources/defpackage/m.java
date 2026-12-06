package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.microedition.io.HttpConnection;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:m.class */
public final class m implements Runnable {
    private String b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f691a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f692a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HttpConnection f693a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private InputStream f694a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ByteArrayOutputStream f695a = null;
    private Thread a = new Thread(this);

    public m(String str, long j) {
        this.b = str;
        this.a.start();
        bi._n();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f692a = true;
    }

    public static String[] a(String str, char c) {
        if (str == null) {
            return null;
        }
        int i = 1;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == c) {
                i++;
            }
        }
        String[] strArr = new String[i];
        for (int i3 = 0; i3 < strArr.length; i3++) {
            strArr[i3] = "";
        }
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            if (str.charAt(i5) == c) {
                if (i5 != 0) {
                    i4++;
                }
            } else if (str.charAt(i5) != '\n') {
                int i6 = i4;
                strArr[i6] = new StringBuffer().append(strArr[i6]).append("").append(str.charAt(i5)).toString();
            }
        }
        return strArr;
    }
}
