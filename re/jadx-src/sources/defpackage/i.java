package defpackage;

import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:i.class */
public final class i {
    public k a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f610a;
    public int b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f611a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f612a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte[] f613a;
    private byte d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f614a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public byte f615b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f616b;
    private boolean c;
    private byte e;
    private byte f;
    private byte g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public short f617a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public byte f618c = -1;

    public i(k kVar) {
        this.a = kVar;
        this.f610a = this.a.c;
        this.b = this.a.d;
    }

    public final void a(byte[] bArr, byte b, byte b2, byte b3, byte b4, boolean z, boolean z2, byte b5) {
        if (this.f611a) {
            return;
        }
        this.f616b = z;
        this.c = z2;
        this.f617a = b5;
        if (bArr != null) {
            this.f613a = bArr;
            if (this.c) {
                this.f614a = (byte) (this.f613a.length - 1);
            } else {
                this.f614a = (byte) 0;
            }
            this.d = (byte) this.f613a.length;
            this.f615b = this.f613a[this.f614a];
        } else {
            this.f613a = null;
            this.e = b;
            this.f = b2;
            this.g = b3;
            this.d = b4;
            this.f615b = this.e;
            this.f614a = (byte) 0;
        }
        this.f612a = bi.f355a;
        this.f611a = true;
    }

    public final void a(byte[] bArr, boolean z, boolean z2, byte b) {
        a(bArr, (byte) 0, (byte) 0, (byte) 0, (byte) 0, z, z2, b);
    }

    public final void a(boolean z, boolean z2, byte b) {
        a(null, z2 ? (byte) (this.a.g - 1) : (byte) 0, (byte) -1, (byte) -1, (byte) this.a.g, z, z2, b);
    }

    public final void a(byte b, byte b2) {
        if (b == this.f615b) {
            return;
        }
        this.f611a = false;
        boolean z = b - this.f615b < 0;
        a(null, this.f615b, z ? b : (byte) -1, (byte) -1, !z ? (byte) (b + 1) : (byte) this.a.g, false, z, b2);
    }

    public final void a() {
        this.f611a = false;
        this.f613a = null;
        this.f618c = (byte) -1;
    }

    public final void a(Graphics graphics, int i, int i2) {
        this.a.a = this.f615b;
        this.a.a(i - (this.f610a / 2), i2 - (this.b / 2));
        this.a.a(graphics);
    }

    public final void b() {
        if (this.f617a != -1 && this.f611a && bi.f355a - this.f612a >= this.f617a) {
            this.f612a = bi.f355a;
            if (this.f613a != null) {
                if (this.f614a >= this.f613a.length || this.f614a < 0) {
                    if (this.f616b && this.f618c >= 0) {
                        this.f618c = (byte) (this.f618c - 1);
                        if (this.f618c == 0 || this.f618c == -1) {
                            this.f616b = false;
                        }
                    }
                    if (!this.f616b) {
                        a();
                        return;
                    } else if (this.f614a < 0) {
                        this.f614a = (byte) (this.f613a.length - 1);
                    } else {
                        this.f614a = (byte) 0;
                    }
                }
                this.f615b = this.f613a[this.f614a];
                if (this.c) {
                    this.f614a = (byte) (this.f614a - 1);
                    return;
                } else {
                    this.f614a = (byte) (this.f614a + 1);
                    return;
                }
            }
            if (this.c) {
                this.f615b = (byte) (this.f615b - 1);
            } else {
                this.f615b = (byte) (this.f615b + 1);
            }
            if (this.g != -1) {
                if (this.f615b > this.g) {
                    this.f615b = this.f;
                } else if (this.f615b < this.f) {
                    this.f615b = this.g;
                }
                this.f614a = (byte) (this.f614a + 1);
                if (this.f614a >= this.d) {
                    if (this.f616b && this.f618c >= 0) {
                        this.f618c = (byte) (this.f618c - 1);
                        if (this.f618c == 0 || this.f618c == -1) {
                            this.f616b = false;
                        }
                    }
                    if (this.f616b) {
                        this.f615b = this.e;
                        this.f614a = (byte) 0;
                        return;
                    } else {
                        this.f614a = (byte) 0;
                        a();
                        return;
                    }
                }
                return;
            }
            if (this.f615b < this.d) {
                if (this.f615b < (this.f != -1 ? this.f : (byte) 0)) {
                    if (this.f616b && this.f618c >= 0) {
                        this.f618c = (byte) (this.f618c - 1);
                        if (this.f618c == 0 || this.f618c == -1) {
                            this.f616b = false;
                        }
                    }
                    if (this.f616b) {
                        this.f615b = (byte) (this.d - 1);
                        return;
                    } else {
                        this.f615b = (byte) (this.f615b + 1);
                        a();
                        return;
                    }
                }
                return;
            }
            if (this.f616b && this.f618c >= 0) {
                this.f618c = (byte) (this.f618c - 1);
                if (this.f618c == 0 || this.f618c == -1) {
                    this.f616b = false;
                }
            }
            if (!this.f616b) {
                this.f615b = (byte) (this.f615b - 1);
                a();
            } else if (this.f != -1) {
                this.f615b = this.f;
            } else {
                this.f615b = this.e;
            }
        }
    }
}
