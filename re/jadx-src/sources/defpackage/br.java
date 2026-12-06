package defpackage;

import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:br.class */
public final class br extends ax {
    private static int[] a = {0, 0, 60, 90, 90, 60, 0, 60, 60, 60, 90, 60, 60, 60, 60, 60, 0};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f553a;
    public boolean b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public i f554a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f555a;
    private boolean d;
    private byte c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private byte f556d;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public boolean f557c;
    private boolean e;
    private boolean f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static byte[][] f558a;
    private boolean g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f559a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f560b;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private int f561e;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public byte f562b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public az f563a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int[] f564b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f565c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public int f566d;

    public br(byte b, byte b2, byte b3, boolean z) {
        super((byte) -1, (byte) -1, (b2 * 30) + 15, (b3 * 30) + 15);
        this.g = true;
        this.f565c = 0;
        this.f566d = 0;
        this.f555a = b;
        boolean z2 = false;
        this.f557c = z;
        switch (this.f555a) {
            case 1:
                this.f554a = new i(bi.az);
                this.c = (byte) -7;
                this.f556d = (byte) -2;
                break;
            case 2:
                this.f554a = new i(bi.ab);
                int iNextInt = be.f312a.nextInt(4);
                this.f554a.f615b = iNextInt < 2 ? (byte) iNextInt : (byte) ((this.f554a.a.g - 1) - (iNextInt - 2));
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 3:
                this.f554a = new i(bi.ac);
                int iNextInt2 = be.f312a.nextInt(4);
                this.f554a.f615b = iNextInt2 < 2 ? (byte) iNextInt2 : (byte) ((this.f554a.a.g - 1) - (iNextInt2 - 2));
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 4:
                this.f554a = new i(bi.ae);
                this.f554a.f615b = (byte) be.f312a.nextInt(this.f554a.a.g);
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 5:
                this.f554a = new i(bi.ag);
                this.f554a.f615b = (byte) be.f312a.nextInt(this.f554a.a.g);
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 6:
                this.f554a = new i(bi.ak);
                z2 = true;
                this.f564b = new int[10];
                break;
            case 7:
                this.f554a = new i(bi.V);
                this.f554a.f615b = (byte) be.f312a.nextInt(this.f554a.a.g);
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 8:
                this.f554a = new i(bi.f369k);
                this.f554a.f615b = (byte) be.f312a.nextInt(3);
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 9:
                this.f554a = new i(bi.f373o);
                this.f554a.f615b = (byte) be.f312a.nextInt(3);
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 10:
                this.f554a = new i(bi.ai);
                this.f554a.f615b = (byte) be.f312a.nextInt(this.f554a.a.g);
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 11:
                this.f554a = new i(bi.f368j);
                this.f554a.f615b = (byte) (2 + be.f312a.nextInt(3));
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 12:
                this.f554a = new i(bi.aa);
                int iNextInt3 = be.f312a.nextInt(4);
                this.f554a.f615b = iNextInt3 < 2 ? (byte) iNextInt3 : (byte) ((this.f554a.a.g - 1) - (iNextInt3 - 2));
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 13:
                this.f554a = new i(bi.f374p);
                this.f554a.f615b = (byte) 0;
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 14:
                this.f554a = new i(bi.ap);
                this.f554a.f615b = (byte) 1;
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 15:
                this.f554a = new i(bi.ay);
                this.c = (byte) be.f312a.nextInt(10);
                this.b = true;
                break;
            case 16:
                this.f554a = new i(bi.aA);
                this.f554a.f615b = (byte) be.f312a.nextInt(this.f554a.a.g);
                this.c = (byte) 0;
                break;
        }
        if (bi.f415i != null && !z2) {
            if (f558a == null) {
                f558a = new byte[bi.f460c][bi.f461d];
            }
            f558a[b2][b3] = this.f555a;
            bi.f415i.addElement(this);
        }
        if (this.f555a == 4) {
            a((int) this.j, (int) this.k, 3, 1);
        } else if (this.f555a == 7) {
            a((int) this.j, (int) this.k, 4, 1);
        } else if (this.f555a == 10) {
            a((int) this.j, (int) this.k, 5, 1);
        }
        az[] azVarArrA = az.a(this.j, this.k, 1, (az) null);
        if (azVarArrA == null || azVarArrA.length <= 0) {
            return;
        }
        this.f = true;
    }

    private boolean g() {
        if (this.f555a == 4) {
            return bi.a((int) this.j, (int) this.k, 3) != null;
        }
        if (this.f555a == 7) {
            return bi.a((int) this.j, (int) this.k, 4) != null;
        }
        return this.f555a == 10 && bi.a((int) this.j, (int) this.k, 5) != null;
    }

    private static void a(int i, int i2, int i3, int i4) {
        ax axVarA = bi.a(i, i2, i3);
        if (axVarA != null) {
            if (i4 == 0 && axVarA.i < 2) {
                axVarA.i = (byte) (axVarA.i + 2);
            } else {
                if (i4 <= 0 || axVarA.i <= 1) {
                    return;
                }
                axVarA.i = (byte) (axVarA.i - 2);
            }
        }
    }

    public final boolean a(az azVar) {
        if (azVar == null || this.f553a) {
            return true;
        }
        if (bi.m91c() && azVar != bi.f406a && this.f555a != 1) {
            return false;
        }
        switch (this.f555a) {
            case 1:
                byte bA = b.a(azVar.j, azVar.k, this.j, this.k);
                if (!bi.f344b && !bi.m91c()) {
                    if (bi.f406a != azVar) {
                        return true;
                    }
                    azVar.mo29a(b.c(bA, this.j), b.d(bA, this.k));
                    return true;
                }
                boolean z = false;
                if (azVar.mo35b() != bA) {
                    z = true;
                }
                azVar.mo29a(b.c(bA, this.j), b.d(bA, this.k));
                azVar.a(azVar.j, azVar.k, bA, (byte) 1, true, true, z, (byte) 1, (byte) -1, (byte) 0, (byte) 0);
                b();
                return true;
            case 2:
                if (azVar.f128d || azVar.f130e || azVar.f) {
                    return false;
                }
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.m40b((byte) 30, true);
                b();
                return true;
            case 3:
                if (azVar.f128d || azVar.f130e || azVar.f) {
                    return false;
                }
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.d((byte) 30, true);
                b();
                return true;
            case 4:
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.b((byte) 0, azVar.f169d[0] + 1 + (g() ? 2 : 0), true);
                b();
                return true;
            case 5:
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.a((byte) 9, azVar.f163a[9] + 1 + be.f312a.nextInt(5), true);
                b();
                return true;
            case 6:
                if (this.f563a != null) {
                    return false;
                }
                if (azVar.c != this.f562b) {
                    if (bi.f344b || bi.m91c()) {
                        bi.f341a.a(this.f562b, (byte) 2, azVar.b, this.j, this.k, (byte) 1);
                    }
                    bi.b(25, azVar.b);
                    return true;
                }
                if (bi.a(azVar) != -1 && bi.m93a(azVar.c)) {
                    if (bi.f344b || bi.m91c()) {
                        bi.f341a.a(bi.a(azVar), (byte) 0, azVar.b, this.j, this.k, (byte) 2);
                    }
                    bi.b(500, azVar.b);
                    return true;
                }
                if (bi.m93a(azVar.c)) {
                    return false;
                }
                if (bi.f344b || bi.m91c()) {
                    bi.f341a.a(azVar.c, (byte) 0, azVar.b, this.j, this.k, (byte) 3);
                }
                bi.b(25, azVar.b);
                return true;
            case 7:
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.a((byte) 2, azVar.f163a[2] + ((5 + be.f312a.nextInt(6)) * (g() ? 2 : 1)), true);
                b();
                return true;
            case 8:
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.a((byte) 5, azVar.f163a[5] + 5 + be.f312a.nextInt(11), true);
                b();
                return true;
            case 9:
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.a((byte) 3, azVar.f163a[3] + 10 + be.f312a.nextInt(11), true);
                b();
                return true;
            case 10:
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.b((byte) 4, azVar.f169d[4] + 1 + be.f312a.nextInt(3) + (g() ? 2 : 0), true);
                b();
                return true;
            case 11:
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.a((byte) 0, azVar.f163a[0] + 8 + be.f312a.nextInt(7), false);
                b();
                return true;
            case 12:
                if (azVar.f128d || azVar.f130e || azVar.f) {
                    return false;
                }
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.c((byte) 30, true);
                b();
                return true;
            case 13:
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.a((byte) 7, azVar.f163a[7] + 5 + be.f312a.nextInt(11), true);
                b();
                return true;
            case 14:
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.a((byte) 12, azVar.f163a[12] + 10 + be.f312a.nextInt(11), true);
                b();
                return true;
            case 15:
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                azVar.a((byte) 13, azVar.f163a[13] + 5 + be.f312a.nextInt(11), true);
                b();
                return true;
            case 16:
                if (!bi.f344b && !bi.m91c()) {
                    return true;
                }
                int i = this.f566d;
                byte b = (byte) this.f565c;
                azVar.a(b, azVar.f163a[b] + i, true);
                b();
                return true;
            default:
                return false;
        }
    }

    public static br a(byte b, byte b2) {
        if (bi.f415i == null || bi.f415i.size() <= 0) {
            return null;
        }
        for (int i = 0; i < bi.f415i.size(); i++) {
            if (((br) bi.f415i.elementAt(i)).j == b && ((br) bi.f415i.elementAt(i)).k == b2) {
                return (br) bi.f415i.elementAt(i);
            }
        }
        return null;
    }

    @Override // defpackage.ax
    /* JADX INFO: renamed from: a */
    public final void mo30a() {
        int i;
        int i2;
        int iA;
        az[] azVarArrA;
        if (bi._a1()) {
            return;
        }
        if (bi.f462a != null && !c()) {
            this.e = true;
            return;
        }
        super.mo30a();
        if (this.f && (azVarArrA = az.a(this.j, this.k, 1, (az) null)) != null && azVarArrA.length > 0) {
            a(azVarArrA[0]);
        }
        if (bi.f462a != null && c()) {
            if (this.f555a == 6) {
                this.e = false;
            } else {
                this.e = false;
                if (bi.f462a[this.j][this.k].f606a != null) {
                    this.e = true;
                }
            }
            if (this.e) {
                return;
            }
        }
        if (this.f554a != null) {
            this.f554a.b();
        }
        if (this.f555a != 6 && this.f555a != 1 && this.f555a != 16) {
            this.g = !this.g;
            if (this.g) {
                if (this.d) {
                    if (this.c > 5) {
                        this.c = (byte) (this.c - 1);
                    } else {
                        this.d = false;
                    }
                } else if (this.c < 10) {
                    this.c = (byte) (this.c + 1);
                } else {
                    this.d = true;
                }
            }
        }
        if (this.f555a != 6) {
            return;
        }
        if ((bi.f344b || bi.m91c()) && this.f563a != null && this.f563a.g()) {
            bi.f341a.a(this.f562b, (byte) 1, this.f563a.b, this.j, this.k, (byte) 0);
        }
        if (this.f563a != null) {
            a(((ax) this.f563a).f / 10, ((ax) this.f563a).g / 10);
            i = (super.f / 10) - this.f559a;
            i2 = (super.g / 10) - this.f560b;
            iA = (((40 - a(0, 0, i, i2)) + this.f563a.l) - this.f561e) + 5;
        } else {
            i = ((this.j * 30) + 15) - this.f559a;
            i2 = ((this.k * 30) + 15) - this.f560b;
            iA = 30 - this.f561e;
        }
        if (i != 0) {
            if (Math.abs(i) > 30) {
                this.f559a = (super.f / 10) - ((Math.abs(i) / i) * 30);
            } else {
                this.f556d = (byte) 10;
                if (i / this.f556d == 0) {
                    this.f556d = (byte) Math.abs(i);
                }
                this.f559a += i / this.f556d;
            }
        }
        if (i2 != 0) {
            if (Math.abs(i2) > 30) {
                this.f560b = (super.g / 10) - ((Math.abs(i2) / i2) * 30);
            } else {
                this.f556d = (byte) 10;
                if (i2 / this.f556d == 0) {
                    this.f556d = (byte) Math.abs(i2);
                }
                this.f560b += i2 / this.f556d;
            }
        }
        if (iA != 0) {
            this.f561e += iA / 5;
        }
        if (this.f563a == null || (this.f563a != null && !this.f563a.i())) {
            boolean z = a(0, 0, i, i2) > 30;
            if (bi.f355a % 5 == 0 || z) {
                if (this.d) {
                    if (this.c > (-(z ? 4 : 5))) {
                        this.c = (byte) (this.c - (z ? (byte) 2 : (byte) 1));
                    } else {
                        this.d = false;
                    }
                } else {
                    if (this.c < (z ? (byte) 4 : (byte) 5)) {
                        this.c = (byte) (this.c + (z ? (byte) 2 : (byte) 1));
                    } else {
                        this.d = true;
                    }
                }
            }
        }
        int i3 = this.f559a;
        int i4 = ((this.f560b - this.f561e) - this.c) + 10;
        byte b = 0;
        while (true) {
            byte b2 = b;
            if (b2 >= this.f564b.length / 2) {
                return;
            }
            this.f564b[b2 << 1] = (i3 * 10) + (((i * 10) / ((this.f564b.length / 2) + 2)) * b2);
            this.f564b[(b2 << 1) + 1] = (i4 * 10) + ((((i2 - (this.f563a == null ? 0 : this.f563a.l)) * 10) / ((this.f564b.length / 2) + 2)) * b2) + (((((this.f561e + this.c) - 15) * 10) / ((this.f564b.length / 2) + 2)) * b2);
            b = (byte) (b2 + 1);
        }
    }

    @Override // defpackage.ax
    public final void a(Graphics graphics) {
        if (this.e) {
            return;
        }
        if (this.f555a == 2 || this.f555a == 3 || this.f555a == 8 || this.f555a == 7 || this.f555a == 12 || this.f555a == 13 || this.f555a == 14 || this.f555a == 15 || this.f555a == 11 || this.f555a == 9 || this.f555a == 4 || this.f555a == 10 || this.f555a == 5) {
            if (bi.f386B != null) {
                bi.f386B.a = 2;
                bi.f386B.a(((super.f / 10) - (bi.f386B.c / 2)) - bi.f449j, (((super.g / 10) - (bi.f386B.d / 2)) + 8) - bi.f450k);
                bi.f386B.a(graphics);
            }
        } else if (this.f555a == 6) {
            this.f554a.f615b = this.f562b;
        }
        if (this.f555a != 6) {
            if (this.f554a != null) {
                this.f554a.a(graphics, ((super.f / 10) - bi.f449j) + this.f556d, ((super.g / 10) - bi.f450k) - this.c);
                return;
            }
            return;
        }
        if (this.f564b != null) {
            byte b = 0;
            while (true) {
                byte b2 = b;
                if (b2 >= this.f564b.length / 2) {
                    break;
                }
                graphics.drawImage(bi.f393a, (this.f564b[b2 << 1] / 10) - bi.f449j, (this.f564b[(b2 << 1) + 1] / 10) - bi.f450k, 0);
                b = (byte) (b2 + 1);
            }
        }
        this.f554a.a(graphics, this.f559a - bi.f449j, ((this.f560b - bi.f450k) - this.c) - this.f561e);
    }

    public final void b(Graphics graphics) {
        if (this.e || bi.f391G == null) {
            return;
        }
        bi.f391G.a(((super.f / 10) - (bi.f391G.c / 2)) - bi.f449j, (((super.g / 10) - (bi.f391G.d / 2)) + 8) - bi.f450k);
        bi.f391G.a(graphics);
    }

    public final void b() {
        ag agVarA;
        if (this.f555a == 6) {
            this.f563a = null;
            bi.a(this.f562b);
            return;
        }
        if (this.f555a == 4) {
            a((int) this.j, (int) this.k, 3, 0);
        } else if (this.f555a == 7) {
            a((int) this.j, (int) this.k, 4, 0);
        } else if (this.f555a == 10) {
            a((int) this.j, (int) this.k, 5, 0);
        }
        if (this.f555a != 1) {
            if (ax.b(this.j, this.k)) {
                be.f275a.a(be.p, 0);
            }
            if (bi.f415i != null) {
                if ((bi.f344b || bi.m91c()) && this.f557c && (agVarA = ag.a(this.j, this.k)) != null && agVarA.c == 3) {
                    int i = a[this.f555a];
                    int i2 = i;
                    if (i > 0) {
                        if (g()) {
                            i2 = (i2 << 2) / 3;
                        }
                        agVarA.f = this.f555a;
                        agVarA.f34a = true;
                        agVarA.f35a = i2 * 25;
                    }
                }
                if (f558a != null) {
                    f558a[this.j][this.k] = 0;
                }
                this.f553a = true;
            }
        }
    }
}
