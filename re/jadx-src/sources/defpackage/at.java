package defpackage;

import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:at.class */
public final class at {
    public static byte[][] a = {new byte[]{0, -13, 0, 1}, new byte[]{0, -19, 0, 1}, new byte[]{0, -9, 0, 1}, new byte[]{0, -10, 0, 1}, new byte[]{0, -12, 0, 1}, new byte[]{0, -2, 0, 1}, new byte[]{0, -10, 0, 1}, new byte[]{0, -2, 0, 1}, new byte[]{0, -2, 0, 1}, new byte[]{0, 0, 0, 1}, new byte[]{0, -2, 0, 1}, new byte[]{0, 0, 0, 0}, new byte[]{0, -6, 0, 1}, new byte[]{0, 0, 0, 0}, new byte[]{0, 0, 0, 0}, new byte[]{0, 0, 0, 0}, new byte[]{0, 0, 0, 0}, new byte[]{0, 0, 0, 0}};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte f80a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private k f81a;
    private byte b;
    private byte c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f82a;

    public at(byte b, k kVar, byte[] bArr) {
        this.f80a = b;
        this.f81a = kVar;
        switch (this.f80a) {
            case 0:
                this.b = bArr[0];
                this.c = bArr[1];
                this.f82a = bArr[2] == 1;
                break;
        }
    }

    public final void a(Graphics graphics, az azVar) {
        switch (this.f80a) {
            case 0:
                int i = (((ax) azVar).f / 10) - bi.f449j;
                int i2 = ((((ax) azVar).g / 10) - bi.f450k) - azVar.l;
                i iVar = azVar.f136a;
                byte b = iVar.f615b;
                byte b2 = this.b;
                byte b3 = this.c;
                if (!this.f82a) {
                    if (iVar.f613a == az.f113b[0]) {
                        b = az.f112a[0];
                        if (iVar.f615b - 12 == 2) {
                            b2 = (byte) (b2 - 1);
                        }
                        if (iVar.f615b - 12 == 3) {
                            b2 = (byte) (b2 - 1);
                        }
                    } else if (iVar.f613a == az.f114c[0]) {
                        b = az.f112a[1];
                        if (iVar.f615b - 17 == 2) {
                            b3 = (byte) (b3 - 1);
                        }
                        if (iVar.f615b - 17 == 3) {
                            b3 = (byte) (b3 - 1);
                        }
                        b2 = (byte) (b2 + 2);
                    } else if (iVar.f613a == az.f115d[0]) {
                        b = az.f112a[2];
                        if (iVar.f615b - 22 == 2) {
                            b2 = (byte) (b2 - 1);
                        }
                        if (iVar.f615b - 22 == 3) {
                            b2 = (byte) (b2 - 1);
                        }
                        b3 = (byte) (b3 + 2);
                    } else if (iVar.f613a == az.e[0]) {
                        b = az.f112a[3];
                        if (iVar.f615b - 27 == 0) {
                            b3 = (byte) (b3 - 1);
                        }
                        if (iVar.f615b - 27 == 1) {
                            b3 = (byte) (b3 - 1);
                        }
                        b2 = (byte) (b2 - 2);
                    }
                }
                this.f81a.a = b;
                this.f81a.a((i - (this.f81a.c / 2)) + b2, (i2 - (this.f81a.d / 2)) + b3);
                this.f81a.a(graphics);
                break;
            case 1:
                int i3 = (((ax) azVar).f / 10) - bi.f449j;
                int i4 = ((((ax) azVar).g / 10) - bi.f450k) - azVar.l;
                this.f81a.a = azVar.f136a.f615b;
                this.f81a.a(i3 - (this.f81a.c / 2), i4 - (this.f81a.d / 2));
                this.f81a.a(graphics);
                break;
        }
    }
}
