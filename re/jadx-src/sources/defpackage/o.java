package defpackage;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:o.class */
public final class o {
    public boolean a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f696a;
    public byte b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private az[] f697a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f698a;
    private byte e;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f699b;
    private byte f;
    private byte g;
    private byte h;
    private byte i;
    private byte j;
    public byte c;
    private byte k;
    public byte d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public i f700a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f701a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f702b;

    public o(byte b, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8, boolean z, byte b9) {
        this.f697a = null;
        this.d = (byte) 0;
        this.f696a = b;
        this.b = b2;
        this.f = b3;
        this.g = b4;
        this.e = b4;
        this.h = b5;
        this.i = b6;
        this.j = b7;
        this.c = b8;
        if (this.c == 0) {
            this.f699b = true;
        } else if (this.c == 1) {
            this.c = (byte) -1;
        } else {
            this.c = (byte) (this.c - 2);
        }
        if (this.h > 0) {
            this.f697a = new az[this.h];
        }
        if (this.c != 0 && this.f != 2) {
            this.d = this.g;
        }
        this.a = !z;
        this.k = b9;
        this.f698a = 0L;
        bi.f417k.addElement(this);
    }

    public final void a() {
        if (this.a && this.f700a != null) {
            this.f700a.b();
        }
        if (!this.a || this.e == 0) {
            return;
        }
        if (this.f698a > 0) {
            this.f698a--;
        }
        if (bi.f355a % 10 != 0) {
            return;
        }
        boolean z = true;
        if (this.f697a != null) {
            z = false;
            byte b = 0;
            while (true) {
                byte b2 = b;
                if (b2 >= this.f697a.length) {
                    break;
                }
                if (this.f697a[b2] != null && this.f697a[b2].f121b) {
                    this.f697a[b2] = null;
                }
                if (this.f697a[b2] == null) {
                    z = true;
                    break;
                }
                b = (byte) (b2 + 1);
            }
        }
        if (this.f698a != 0) {
            z = false;
        }
        if (z) {
            az azVar = new az(this.f, this.c);
            azVar.f177p = true;
            azVar.f160a = new b(azVar, this.k);
            azVar.f160a.m59a(this.j, this.f696a, this.b);
            azVar.a(this.f696a, this.b, true);
            if (this.f700a != null) {
                if (this.g - this.e == 0) {
                    this.f700a.a(new byte[]{1, 2, 3, 4, 5}, false, false, (byte) 5);
                } else if (this.e == 1) {
                    this.f700a.a(new byte[]{5, 4, 3, 2, 1, 0}, false, false, (byte) 5);
                }
            }
            if (this.f697a == null) {
                break;
                break;
            }
            byte b3 = 0;
            while (true) {
                byte b4 = b3;
                if (b4 >= this.f697a.length) {
                    break;
                }
                if (this.f697a[b4] == null) {
                    this.f697a[b4] = azVar;
                    break;
                }
                b3 = (byte) (b4 + 1);
            }
            this.f698a = this.i * 25;
            this.e = (byte) (this.e - 1);
            if (azVar.f160a.c()) {
                this.e = (byte) 0;
            }
            if (this.e < 0) {
                this.e = (byte) 0;
            }
        }
    }
}
