package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;

/* JADX INFO: loaded from: pipyakas-1.3.4-cn.jar:as.class */
public final class as {
    private static Class a;

    private static boolean a(byte[] bArr, boolean z) {
        byte b;
        byte b2;
        byte b3;
        if (be.f310a == null) {
            return false;
        }
        ByteArrayInputStream byteArrayInputStream = null;
        DataInputStream dataInputStream = null;
        DataInputStream dataInputStream2 = null;
        ByteArrayInputStream byteArrayInputStream2 = null;
        b.f215a = new int[14];
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            DataInputStream dataInputStream3 = new DataInputStream(byteArrayInputStream);
            dataInputStream = dataInputStream3;
            if (dataInputStream3.readByte() != -87) {
                try {
                    dataInputStream.close();
                    byteArrayInputStream.close();
                    return false;
                } catch (Exception unused) {
                    return false;
                }
            }
            dataInputStream.readByte();
            dataInputStream.readInt();
            bi.f460c = dataInputStream.readByte();
            bi.f461d = dataInputStream.readByte();
            be.f269a.c();
            int i = dataInputStream.readInt();
            byte[] bArr2 = new byte[i];
            dataInputStream.read(bArr2, 0, i);
            byteArrayInputStream2 = new ByteArrayInputStream(bArr2);
            dataInputStream2 = new DataInputStream(byteArrayInputStream2);
            while (true) {
                try {
                    byte b4 = dataInputStream2.readByte();
                    if (b4 == 0) {
                        for (int i2 = 0; i2 < bi.f460c; i2++) {
                            for (int i3 = 0; i3 < bi.f461d; i3++) {
                                bi.f462a[i2][i3].a = dataInputStream2.readByte();
                            }
                        }
                    } else if (b4 == 1) {
                        for (int i4 = 0; i4 < bi.f460c; i4++) {
                            for (int i5 = 0; i5 < bi.f461d; i5++) {
                                bi.f462a[i4][i5].b = dataInputStream2.readByte();
                            }
                        }
                    } else if (b4 == 2) {
                        short s = dataInputStream2.readShort();
                        for (int i6 = 0; i6 < s; i6++) {
                            byte b5 = dataInputStream2.readByte();
                            byte b6 = dataInputStream2.readByte();
                            byte b7 = dataInputStream2.readByte();
                            if (b7 != -1) {
                                b = dataInputStream2.readByte();
                                b2 = dataInputStream2.readByte();
                                b3 = dataInputStream2.readByte();
                            } else {
                                b = 0;
                                b2 = 0;
                                b3 = 0;
                            }
                            if (b7 == 1) {
                                bi.d(0);
                            } else if (b7 == 2) {
                                bi.d(1);
                            } else if (b7 == 3) {
                                bi.d(2);
                            } else if (b7 == 5) {
                                bi.d(3);
                            } else if (b7 == 7) {
                                bi.d(4);
                            } else {
                                if (b7 != 8) {
                                }
                            }
                            bi.f462a[b5][b6].f606a = new aq(b7, b, b5, b6, b2, b3);
                        }
                    } else if (b4 == 3) {
                        int i7 = dataInputStream2.readInt();
                        for (int i8 = 0; i8 < i7; i8++) {
                            short s2 = dataInputStream2.readShort();
                            short s3 = dataInputStream2.readShort();
                            byte b8 = dataInputStream2.readByte();
                            byte b9 = dataInputStream2.readByte();
                            int i9 = s2 / 30;
                            int i10 = s3 / 30;
                            int i11 = ((int[]) be.f310a.elementAt(bi.m99a((int) b8, (int) b9)))[0];
                            int i12 = ((int[]) be.f310a.elementAt(bi.m99a((int) b8, (int) b9)))[1];
                            int i13 = ((int[]) be.f310a.elementAt(bi.m99a((int) b8, (int) b9)))[2];
                            int i14 = ((int[]) be.f310a.elementAt(bi.m99a((int) b8, (int) b9)))[3];
                            if (!ax.a((byte) i9, (byte) i10)) {
                                new StringBuffer().append("WARNING: loading map from byte array: object out of map: ").append(i9).append(",").append(i10).toString();
                            } else if (b8 != 6) {
                                if (i11 == 0) {
                                    if (!be.f288l) {
                                        bi.f341a.a(new c(null, (byte) 0, b8, b9, s2, s3, i13, (byte) 0, (byte) i14, i12 >= 2, i12 > 0, i12 == 1 || i12 == 3), true);
                                    }
                                } else if (i11 == 1 && (!be.f288l || b8 == 3 || b8 == 4 || b8 == 5 || b8 == 2)) {
                                    boolean z2 = false;
                                    if ((i12 == 1 || i12 == 3) && bi.f462a[i9][i10].f606a == null) {
                                        bi.f462a[i9][i10].f606a = new aq((byte) -1, (byte) 0, (byte) i9, (byte) i10, (byte) 0, (byte) 0);
                                        z2 = true;
                                    }
                                    if (s3 % 30 >= 22 || z2) {
                                        if (bi.f462a[i9][i10].f609b == null) {
                                            bi.f462a[i9][i10].f609b = new int[]{-1, -1, -1};
                                        }
                                        for (int i15 = 0; i15 < bi.f462a[i9][i10].f609b.length; i15++) {
                                            if (bi.f462a[i9][i10].f609b[i15] == -1) {
                                                a(b8);
                                                bi.f408b.addElement(new ax(b8, b9, s2, s3));
                                                bi.f462a[i9][i10].f609b[i15] = bi.f408b.size() - 1;
                                                break;
                                            }
                                        }
                                    } else {
                                        if (bi.f462a[i9][i10].f608a == null) {
                                            bi.f462a[i9][i10].f608a = new int[]{-1, -1, -1};
                                        }
                                        for (int i16 = 0; i16 < bi.f462a[i9][i10].f608a.length; i16++) {
                                            if (bi.f462a[i9][i10].f608a[i16] == -1) {
                                                a(b8);
                                                bi.f408b.addElement(new ax(b8, b9, s2, s3));
                                                bi.f462a[i9][i10].f608a[i16] = bi.f408b.size() - 1;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (b4 == 4) {
                        short s4 = dataInputStream2.readShort();
                        for (int i17 = 0; i17 < s4; i17++) {
                            byte b10 = dataInputStream2.readByte();
                            byte b11 = dataInputStream2.readByte();
                            byte b12 = dataInputStream2.readByte();
                            byte b13 = dataInputStream2.readByte();
                            byte b14 = dataInputStream2.readByte();
                            byte b15 = dataInputStream2.readByte();
                            byte b16 = dataInputStream2.readByte();
                            byte b17 = dataInputStream2.readByte();
                            byte b18 = dataInputStream2.readByte();
                            byte b19 = dataInputStream2.readByte();
                            byte b20 = dataInputStream2.readByte();
                            byte b21 = dataInputStream2.readByte();
                            byte b22 = dataInputStream2.readByte();
                            byte b23 = dataInputStream2.readByte();
                            dataInputStream2.readByte();
                            dataInputStream2.readByte();
                            dataInputStream2.readByte();
                            dataInputStream2.readByte();
                            dataInputStream2.readByte();
                            if (b10 == 0) {
                                if (b13 == 1) {
                                    bi.d(6);
                                } else if (b13 == 4) {
                                    bi.d(7);
                                } else if (b13 == 8) {
                                    bi.d(6);
                                } else if (b13 == 5) {
                                    bi.d(6);
                                    bi.d(8);
                                } else if (b13 == 7) {
                                    bi.d(6);
                                    bi.d(9);
                                } else if (b13 == 6) {
                                    bi.d(6);
                                    bi.d(10);
                                } else if (b13 == 2) {
                                    bi.d(11);
                                } else if (b13 == 3) {
                                    bi.d(12);
                                } else if (b13 == 9) {
                                    bi.d(18);
                                }
                                o oVar = new o(b11, b12, b13, b14, b15, b16, b17, b18, b19 == 1, b20);
                                if (b13 == 9) {
                                    bi.f462a[b11][b12].f606a = new aq((byte) -1, b10, b11, b12, (byte) 0, (byte) 0);
                                    oVar.f700a = new i(bi.bd);
                                    oVar.f701a = b11;
                                    oVar.f702b = b12;
                                }
                            } else {
                                if (b10 == 1) {
                                    if (b13 == 0) {
                                        if (!z) {
                                            bq.a((byte) 11, b11, b12, null, null, true);
                                        }
                                        int[] iArr = b.f215a;
                                        iArr[11] = iArr[11] + 1;
                                    } else if (b13 == 1) {
                                        bq.a((byte) 10, b11, b12, null, null, true);
                                        int[] iArr2 = b.f215a;
                                        iArr2[10] = iArr2[10] + 1;
                                    }
                                } else if (b10 == 3) {
                                    if (b13 == 0) {
                                        if (!z) {
                                            new br((byte) 2, b11, b12, true);
                                        }
                                    } else if (b13 == 1) {
                                        if (!z) {
                                            new br((byte) 3, b11, b12, true);
                                        }
                                    } else if (b13 == 2) {
                                        if (!z) {
                                            new br((byte) 4, b11, b12, true);
                                        }
                                    } else if (b13 == 3) {
                                        if (!z) {
                                            new br((byte) 5, b11, b12, true);
                                        }
                                    } else if (b13 == 4) {
                                        if (!z) {
                                            new br((byte) 7, b11, b12, true);
                                        }
                                        int[] iArr3 = b.f215a;
                                        iArr3[2] = iArr3[2] + 1;
                                    } else if (b13 == 5) {
                                        if (!z) {
                                            new br((byte) 8, b11, b12, true);
                                        }
                                        int[] iArr4 = b.f215a;
                                        iArr4[5] = iArr4[5] + 1;
                                    } else if (b13 == 6) {
                                        if (!z) {
                                            new br((byte) 9, b11, b12, true);
                                        }
                                        int[] iArr5 = b.f215a;
                                        iArr5[3] = iArr5[3] + 1;
                                    } else if (b13 == 7) {
                                        if (!z) {
                                            new br((byte) 10, b11, b12, true);
                                        }
                                    } else if (b13 == 8) {
                                        if (!z) {
                                            new br((byte) 11, b11, b12, true);
                                        }
                                        int[] iArr6 = b.f215a;
                                        iArr6[0] = iArr6[0] + 1;
                                    } else if (b13 == 9 && !z) {
                                        new br((byte) 12, b11, b12, true);
                                    }
                                    if (b13 == 10) {
                                        if (!z) {
                                            new br((byte) 13, b11, b12, true);
                                        }
                                        int[] iArr7 = b.f215a;
                                        iArr7[7] = iArr7[7] + 1;
                                    }
                                    if (b13 == 11) {
                                        if (!z) {
                                            new br((byte) 14, b11, b12, true);
                                        }
                                        int[] iArr8 = b.f215a;
                                        iArr8[12] = iArr8[12] + 1;
                                    }
                                    if (b13 == 12) {
                                        if (!z) {
                                            new br((byte) 15, b11, b12, true);
                                        }
                                        int[] iArr9 = b.f215a;
                                        iArr9[13] = iArr9[13] + 1;
                                    }
                                } else if (b10 == 2) {
                                    if (b13 < 4) {
                                        new br((byte) 1, b11, b12, false);
                                    }
                                } else if (b10 == 4 || b10 == 5) {
                                    if (bi.m92a() != 2) {
                                    }
                                } else if (b10 == 6) {
                                    if (b13 == 0) {
                                        bq.a((byte) -1, b11, b12, null, null, false);
                                    } else if (b13 == 1) {
                                        bq.a((byte) -2, b11, b12, null, null, false);
                                    } else if (b13 == 2) {
                                        bq.a((byte) -3, b11, b12, null, null, false);
                                    }
                                } else if (b10 == 7) {
                                    if (bi.m91c() || (b13 != 3 && b13 != 4)) {
                                        if (b13 == 5) {
                                            bi.d(17);
                                        }
                                        new ay(b11, b12, b13, b14, b15, b16, b17, b18, b19, b20, b21, b22, b23);
                                    }
                                } else if (b10 == 8) {
                                    bs bsVar = null;
                                    if (b13 == 0 && bi.aw != null) {
                                        bsVar = new bs((byte) 0, bi.aw, 10, 0, 0, 0, -5);
                                    }
                                    if (bsVar != null) {
                                        new bp(null, (b11 * 30) + 15, (b12 * 30) + 15, b14, b15, 10, b17 > 0 ? b17 * 25 : -1, bsVar).f499b = b16 == 0;
                                    }
                                }
                                bi.f409c.addElement(new ag(b10, b11, b12, b13, b14, b15, b16, b17, b18, b19, b20));
                            }
                        }
                    }
                } catch (Exception unused2) {
                    byteArrayInputStream2.close();
                    dataInputStream2.close();
                    try {
                        int i18 = dataInputStream.readInt();
                        byte[] bArr3 = new byte[i18];
                        dataInputStream.read(bArr3, 0, i18);
                        if (be.W != 0) {
                            be.m81a((int) bArr3[0]);
                        }
                    } catch (Exception unused3) {
                    }
                    b.e();
                    try {
                        dataInputStream2.close();
                        byteArrayInputStream2.close();
                        dataInputStream.close();
                        byteArrayInputStream.close();
                        return true;
                    } catch (Exception unused4) {
                        return true;
                    }
                }
            }
        } catch (Exception unused5) {
            if (dataInputStream2 != null) {
                try {
                    dataInputStream2.close();
                } catch (Exception unused6) {
                    return false;
                }
            }
            if (byteArrayInputStream2 != null) {
                byteArrayInputStream2.close();
            }
            if (dataInputStream != null) {
                dataInputStream.close();
            }
            if (byteArrayInputStream != null) {
                byteArrayInputStream.close();
            }
            return false;
        } catch (Throwable th) {
            if (dataInputStream2 != null) {
                try {
                    dataInputStream2.close();
                } catch (Exception unused7) {
                    throw th;
                }
            }
            if (byteArrayInputStream2 != null) {
                byteArrayInputStream2.close();
            }
            if (dataInputStream != null) {
                dataInputStream.close();
            }
            if (byteArrayInputStream != null) {
                byteArrayInputStream.close();
            }
            throw th;
        }
    }

    public static boolean a(String str, boolean z) {
        Class clsM17a;
        DataInputStream dataInputStream = null;
        boolean zA = false;
        try {
            if (a == null) {
                clsM17a = m17a("midlet");
                a = clsM17a;
            } else {
                clsM17a = a;
            }
            DataInputStream dataInputStream2 = new DataInputStream(clsM17a.getResourceAsStream(str));
            dataInputStream = dataInputStream2;
            byte[] bArr = new byte[dataInputStream2.available()];
            dataInputStream.readFully(bArr);
            zA = a(bArr, z);
            try {
                dataInputStream.close();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            if (dataInputStream != null) {
                try {
                    dataInputStream.close();
                } catch (Exception unused3) {
                }
            }
        } catch (Throwable th) {
            if (dataInputStream != null) {
                try {
                    dataInputStream.close();
                } catch (Exception unused4) {
                    throw th;
                }
            }
            throw th;
        }
        return zA;
    }

    public static int[] a(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == ',' || str.charAt(i2) == '\t') {
                i++;
            }
        }
        int[] iArr = new int[i + 1];
        String string = "";
        int i3 = 0;
        for (int i4 = 0; i4 < str.length(); i4++) {
            if (Character.isDigit(str.charAt(i4)) || str.charAt(i4) == '-') {
                string = new StringBuffer().append(string).append(str.charAt(i4)).toString();
            } else if (str.charAt(i4) == ',' || str.charAt(i4) == '\t') {
                int i5 = i3;
                i3++;
                iArr[i5] = Integer.parseInt(string, 10);
                string = "";
            }
        }
        iArr[i3] = Integer.parseInt(string, 10);
        return iArr;
    }

    public static String a(DataInputStream dataInputStream) {
        String str;
        int i;
        int i2;
        String string = "";
        while (true) {
            str = string;
            i = dataInputStream.read();
            if (i == -1 || i == 13 || i == 59) {
                break;
            }
            string = new StringBuffer().append(str).append((char) i).toString();
        }
        if (i == 13) {
            dataInputStream.read();
        } else if (i == 59) {
            do {
                i2 = dataInputStream.read();
                if (i2 == -1 || i2 == 13) {
                    break;
                }
            } while (i2 != 59);
        } else if (i == -1 && str.equals("")) {
            return null;
        }
        return str.trim();
    }

    private static void a(int i) {
        if (i == 3) {
            bi.d(13);
        } else if (i == 4) {
            bi.d(14);
        } else if (i == 5) {
            bi.d(15);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static Class m17a(String str) {
        try {
            return (str.equals("XMessage") || str.equals("XConnection")) ? null : Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }
}
