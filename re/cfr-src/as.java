/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class as {
    private static Class a;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static boolean a(byte[] var0, boolean var1_7) {
        block140: {
            block118: {
                if (be.a == null) {
                    return false;
                }
                var2_8 = null;
                var3_9 = null;
                var4_10 = null;
                var5_11 = null;
                b.a = new int[14];
                var2_8 = new ByteArrayInputStream(var0);
                var3_9 = new DataInputStream(var2_8);
                if (var3_9.readByte() != -87) break block118;
                var3_9.readByte();
                var3_9.readInt();
                bi.c = var3_9.readByte();
                bi.d = var3_9.readByte();
                be.a.c();
                var0_1 = var3_9.readInt();
                var6_12 = new byte[var0_1];
                var3_9.read(var6_12, 0, var0_1);
                var5_11 = new ByteArrayInputStream(var6_12);
                var4_10 = new DataInputStream(var5_11);
                block15: while (true) {
                    block120: {
                        try {
                            var0_2 = var4_10.readByte();
                        }
                        catch (Exception v0) {
                            break;
                        }
                        if (var0_2 == 0) {
                            var0_2 = 0;
                            while (true) {
                                if (var0_2 >= bi.c) continue block15;
                                for (var6_13 = 0; var6_13 < bi.d; ++var6_13) {
                                    var7_18 = var4_10.readByte();
                                    bi.a[var0_2][var6_13].a = var7_18;
                                }
                                ++var0_2;
                            }
                        }
                        if (var0_2 == 1) {
                            var0_2 = 0;
                            while (true) {
                                if (var0_2 >= bi.c) continue block15;
                                for (var6_14 = 0; var6_14 < bi.d; ++var6_14) {
                                    var7_19 = var4_10.readByte();
                                    bi.a[var0_2][var6_14].b = var7_19;
                                }
                                ++var0_2;
                            }
                        }
                        if (var0_2 != 2) break block120;
                        var9_28 = var4_10.readShort();
                        var12_34 = 0;
                        while (true) {
                            block127: {
                                block122: {
                                    block126: {
                                        block125: {
                                            block124: {
                                                block123: {
                                                    block121: {
                                                        if (var12_34 >= var9_28) continue block15;
                                                        var0_2 = var4_10.readByte();
                                                        var6_15 = var4_10.readByte();
                                                        var8_24 = var4_10.readByte();
                                                        if (var8_24 != -1) {
                                                            var7_20 = var4_10.readByte();
                                                            var10_32 = var4_10.readByte();
                                                            var11_33 = var4_10.readByte();
                                                        } else {
                                                            var7_20 = 0;
                                                            var10_32 = 0;
                                                            var11_33 = 0;
                                                        }
                                                        if (var8_24 != 1) break block121;
                                                        bi.d(0);
                                                        break block122;
                                                    }
                                                    if (var8_24 != 2) break block123;
                                                    bi.d(1);
                                                    break block122;
                                                }
                                                if (var8_24 != 3) break block124;
                                                bi.d(2);
                                                break block122;
                                            }
                                            if (var8_24 != 5) break block125;
                                            bi.d(3);
                                            break block122;
                                        }
                                        if (var8_24 != 7) break block126;
                                        bi.d(4);
                                        break block122;
                                    }
                                    if (var8_24 == 8) break block127;
                                }
                                bi.a[var0_2][var6_15].a = new aq(var8_24, var7_20, (byte)var0_2, var6_15, var10_32, var11_33);
                            }
                            ++var12_34;
                        }
                    }
                    if (var0_2 == 3) {
                        var13_35 = var4_10.readInt();
                        var12_34 = 0;
                        while (true) {
                            if (var12_34 >= var13_35) continue block15;
                            var0_2 = var4_10.readShort();
                            var6_16 = var4_10.readShort();
                            var8_25 = var4_10.readByte();
                            var7_21 = var4_10.readByte();
                            var14_36 = var0_2 / 30;
                            var15_37 = var6_16 / 30;
                            var10_32 = ((int[])be.a.elementAt(bi.a((int)var8_25, (int)var7_21)))[0];
                            var9_29 = ((int[])be.a.elementAt(bi.a((int)var8_25, (int)var7_21)))[1];
                            var11_33 = ((int[])be.a.elementAt(bi.a((int)var8_25, (int)var7_21)))[2];
                            var16_38 = ((int[])be.a.elementAt(bi.a((int)var8_25, (int)var7_21)))[3];
                            if (!ax.a(var14_36, var15_37)) {
                                "WARNING: loading map from byte array: object out of map: " + var14_36 + "," + var15_37;
                            } else if (var8_25 != 6) {
                                if (var10_32 == 0) {
                                    if (!be.l) {
                                        bi.a.a(new c(null, 0, var8_25, var7_21, var0_2, var6_16, var11_33, 0, var16_38, var9_29 >= 2, var9_29 > 0, var9_29 == 1 || var9_29 == 3), true);
                                    }
                                } else if (!(var10_32 != 1 || be.l && var8_25 != 3 && var8_25 != 4 && var8_25 != 5 && var8_25 != 2)) {
                                    var17_39 = 0;
                                    if ((var9_29 == 1 || var9_29 == 3) && bi.a[var14_36][var15_37].a == null) {
                                        bi.a[var14_36][var15_37].a = new aq(-1, 0, var14_36, var15_37, 0, 0);
                                        var17_39 = 1;
                                    }
                                    if (var6_16 % 30 >= 22 || var17_39 != 0) {
                                        if (bi.a[var14_36][var15_37].b == null) {
                                            var9_30 = bi.a[var14_36][var15_37];
                                            bi.a[var14_36][var15_37].b = new int[]{-1, -1, -1};
                                        }
                                        for (var18_40 = 0; var18_40 < bi.a[var14_36][var15_37].b.length; ++var18_40) {
                                            if (bi.a[var14_36][var15_37].b[var18_40] != -1) continue;
                                            as.a(var8_25);
                                            bi.b.addElement(new ax(var8_25, var7_21, var0_2, var6_16));
                                            bi.a[var14_36][var15_37].b[var18_40] = bi.b.size() - 1;
                                            break;
                                        }
                                    } else {
                                        if (bi.a[var14_36][var15_37].a == null) {
                                            var9_31 = bi.a[var14_36][var15_37];
                                            bi.a[var14_36][var15_37].a = new int[]{-1, -1, -1};
                                        }
                                        for (var18_40 = 0; var18_40 < bi.a[var14_36][var15_37].a.length; ++var18_40) {
                                            if (bi.a[var14_36][var15_37].a[var18_40] != -1) continue;
                                            as.a(var8_25);
                                            bi.b.addElement(new ax(var8_25, var7_21, var0_2, var6_16));
                                            bi.a[var14_36][var15_37].a[var18_40] = bi.b.size() - 1;
                                            break;
                                        }
                                    }
                                }
                            }
                            ++var12_34;
                        }
                    }
                    if (var0_2 != 4) continue;
                    var9_28 = var4_10.readShort();
                    var10_32 = 0;
                    while (true) {
                        block129: {
                            block132: {
                                block139: {
                                    block136: {
                                        block138: {
                                            block137: {
                                                block135: {
                                                    block134: {
                                                        block133: {
                                                            block130: {
                                                                block131: {
                                                                    block128: {
                                                                        if (var10_32 < var9_28) ** break;
                                                                        continue block15;
                                                                        var7_22 = var4_10.readByte();
                                                                        var0_3 = var4_10.readByte();
                                                                        var6_17 = var4_10.readByte();
                                                                        var11_33 = var4_10.readByte();
                                                                        var12_34 = var4_10.readByte();
                                                                        var13_35 = var4_10.readByte();
                                                                        var14_36 = var4_10.readByte();
                                                                        var15_37 = var4_10.readByte();
                                                                        var16_38 = var4_10.readByte();
                                                                        var17_39 = var4_10.readByte();
                                                                        var18_40 = var4_10.readByte();
                                                                        var8_26 = var4_10.readByte();
                                                                        var19_41 = var4_10.readByte();
                                                                        var20_42 = var4_10.readByte();
                                                                        var4_10.readByte();
                                                                        var4_10.readByte();
                                                                        var4_10.readByte();
                                                                        var4_10.readByte();
                                                                        var4_10.readByte();
                                                                        if (var7_22 != 0) break block128;
                                                                        if (var11_33 == 1) {
                                                                            bi.d(6);
                                                                        } else if (var11_33 == 4) {
                                                                            bi.d(7);
                                                                        } else if (var11_33 == 8) {
                                                                            bi.d(6);
                                                                        } else if (var11_33 == 5) {
                                                                            bi.d(6);
                                                                            bi.d(8);
                                                                        } else if (var11_33 == 7) {
                                                                            bi.d(6);
                                                                            bi.d(9);
                                                                        } else if (var11_33 == 6) {
                                                                            bi.d(6);
                                                                            bi.d(10);
                                                                        } else if (var11_33 == 2) {
                                                                            bi.d(11);
                                                                        } else if (var11_33 == 3) {
                                                                            bi.d(12);
                                                                        } else if (var11_33 == 9) {
                                                                            bi.d(18);
                                                                        }
                                                                        var8_27 = new o(var0_3, var6_17, var11_33, var12_34, var13_35, var14_36, var15_37, var16_38, var17_39 == 1, (byte)var18_40);
                                                                        if (var11_33 == 9) {
                                                                            bi.a[var0_3][var6_17].a = new aq(-1, var7_22, var0_3, var6_17, 0, 0);
                                                                            var8_27.a = new i(bi.bd);
                                                                            var8_27.a = var0_3;
                                                                            var8_27.b = var6_17;
                                                                        }
                                                                        break block129;
                                                                    }
                                                                    if (var7_22 != 1) break block130;
                                                                    if (var11_33 != 0) break block131;
                                                                    if (!var1_7) {
                                                                        bq.a((byte)11, var0_3, var6_17, null, null, true);
                                                                    }
                                                                    b.a[11] = b.a[11] + 1;
                                                                    break block132;
                                                                }
                                                                if (var11_33 != 1) break block132;
                                                                bq.a((byte)10, var0_3, var6_17, null, null, true);
                                                                b.a[10] = b.a[10] + 1;
                                                                break block132;
                                                            }
                                                            if (var7_22 != 3) break block133;
                                                            if (var11_33 == 0) {
                                                                if (!var1_7) {
                                                                    new br(2, var0_3, var6_17, true);
                                                                }
                                                            } else if (var11_33 == 1) {
                                                                if (!var1_7) {
                                                                    new br(3, var0_3, var6_17, true);
                                                                }
                                                            } else if (var11_33 == 2) {
                                                                if (!var1_7) {
                                                                    new br(4, var0_3, var6_17, true);
                                                                }
                                                            } else if (var11_33 == 3) {
                                                                if (!var1_7) {
                                                                    new br(5, var0_3, var6_17, true);
                                                                }
                                                            } else if (var11_33 == 4) {
                                                                if (!var1_7) {
                                                                    new br(7, var0_3, var6_17, true);
                                                                }
                                                                b.a[2] = b.a[2] + 1;
                                                            } else if (var11_33 == 5) {
                                                                if (!var1_7) {
                                                                    new br(8, var0_3, var6_17, true);
                                                                }
                                                                b.a[5] = b.a[5] + 1;
                                                            } else if (var11_33 == 6) {
                                                                if (!var1_7) {
                                                                    new br(9, var0_3, var6_17, true);
                                                                }
                                                                b.a[3] = b.a[3] + 1;
                                                            } else if (var11_33 == 7) {
                                                                if (!var1_7) {
                                                                    new br(10, var0_3, var6_17, true);
                                                                }
                                                            } else if (var11_33 == 8) {
                                                                if (!var1_7) {
                                                                    new br(11, var0_3, var6_17, true);
                                                                }
                                                                b.a[0] = b.a[0] + 1;
                                                            } else if (var11_33 == 9 && !var1_7) {
                                                                new br(12, var0_3, var6_17, true);
                                                            }
                                                            if (var11_33 == 10) {
                                                                if (!var1_7) {
                                                                    new br(13, var0_3, var6_17, true);
                                                                }
                                                                b.a[7] = b.a[7] + 1;
                                                            }
                                                            if (var11_33 == 11) {
                                                                if (!var1_7) {
                                                                    new br(14, var0_3, var6_17, true);
                                                                }
                                                                b.a[12] = b.a[12] + 1;
                                                            }
                                                            if (var11_33 == 12) {
                                                                if (!var1_7) {
                                                                    new br(15, var0_3, var6_17, true);
                                                                }
                                                                b.a[13] = b.a[13] + 1;
                                                            }
                                                            break block132;
                                                        }
                                                        if (var7_22 != 2) break block134;
                                                        if (var11_33 < 4) {
                                                            new br(1, var0_3, var6_17, false);
                                                        }
                                                        break block132;
                                                    }
                                                    if (var7_22 != 4 && var7_22 != 5) break block135;
                                                    if (bi.a() == 2) break block132;
                                                    break block129;
                                                }
                                                if (var7_22 != 6) break block136;
                                                if (var11_33 != 0) break block137;
                                                bq.a((byte)-1, var0_3, var6_17, null, null, false);
                                                break block132;
                                            }
                                            if (var11_33 != 1) break block138;
                                            bq.a((byte)-2, var0_3, var6_17, null, null, false);
                                            break block132;
                                        }
                                        if (var11_33 != 2) break block132;
                                        bq.a((byte)-3, var0_3, var6_17, null, null, false);
                                        break block132;
                                    }
                                    if (var7_22 != 7) break block139;
                                    if (bi.c() || var11_33 != 3 && var11_33 != 4) {
                                        if (var11_33 == 5) {
                                            bi.d(17);
                                        }
                                        new ay(var0_3, var6_17, var11_33, var12_34, var13_35, var14_36, var15_37, var16_38, var17_39, (byte)var18_40, var8_26, var19_41, var20_42);
                                    }
                                    break block129;
                                }
                                if (var7_22 == 8) {
                                    var7_23 = null;
                                    if (var11_33 == 0 && bi.aw != null) {
                                        var7_23 = new bs(0, bi.aw, 10, 0, 0, 0, -5);
                                    }
                                    if (var7_23 != null) {
                                        var8_26 = var15_37 > 0 ? var15_37 * 25 : -1;
                                        var11_33 = var12_34;
                                        var12_34 = var13_35;
                                        v1 = new bp(null, var0_3 * 30 + 15, var6_17 * 30 + 15, var11_33, var12_34, 10, var8_26, var7_23);
                                        var6_17 = var14_36 == 0 ? 1 : 0;
                                        var0_4 = v1;
                                        v1.b = var6_17;
                                        ** GOTO lbl336
                                    } else {
                                        ** GOTO lbl333
                                    }
                                }
                                break block132;
lbl333:
                                // 2 sources

                                break block129;
                            }
                            bi.c.addElement(new ag(var7_22, var0_3, var6_17, var11_33, var12_34, var13_35, var14_36, var15_37, var16_38, var17_39, (byte)var18_40));
                        }
                        ++var10_32;
                    }
                    break;
                }
                var5_11.close();
                var4_10.close();
                try {
                    var0_5 = var3_9.readInt();
                    var6_12 = new byte[var0_5];
                    var3_9.read(var6_12, 0, var0_5);
                    if (be.W != 0) {
                        be.a(var6_12[0]);
                    }
                }
                catch (Exception v2) {}
                b.e();
                try {
                    var4_10.close();
                    var5_11.close();
                    var3_9.close();
                    var2_8.close();
                }
                catch (Exception v3) {}
                return true;
            }
            try {
                var3_9.close();
                var2_8.close();
            }
            catch (Exception v4) {}
            break block140;
            catch (Exception v5) {
                try {
                    if (var4_10 != null) {
                        var4_10.close();
                    }
                    if (var5_11 != null) {
                        var5_11.close();
                    }
                    if (var3_9 != null) {
                        var3_9.close();
                    }
                    if (var2_8 != null) {
                        var2_8.close();
                    }
                }
                catch (Exception v6) {}
            }
            catch (Throwable var0_6) {
                try {
                    if (var4_10 != null) {
                        var4_10.close();
                    }
                    if (var5_11 != null) {
                        var5_11.close();
                    }
                    if (var3_9 != null) {
                        var3_9.close();
                    }
                    if (var2_8 != null) {
                        var2_8.close();
                    }
                }
                catch (Exception v7) {}
                throw var0_6;
            }
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(String object, boolean bl2) {
        FilterInputStream filterInputStream = null;
        boolean bl3 = false;
        try {
            filterInputStream = new DataInputStream((a == null ? (a = as.a("midlet")) : a).getResourceAsStream((String)object));
            object = new byte[filterInputStream.available()];
            ((DataInputStream)filterInputStream).readFully((byte[])object);
            bl3 = as.a((byte[])object, bl2);
        }
        catch (Exception exception) {
            try {
                if (filterInputStream == null) return bl3;
                filterInputStream.close();
                return bl3;
            }
            catch (Exception exception2) {
                return bl3;
            }
        }
        catch (Throwable throwable) {
            try {
                if (filterInputStream == null) throw throwable;
                filterInputStream.close();
                throw throwable;
            }
            catch (Exception exception) {}
            throw throwable;
        }
        try {
            filterInputStream.close();
            return bl3;
        }
        catch (Exception exception) {
            return bl3;
        }
    }

    public static int[] a(String string) {
        int n2 = 0;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (string.charAt(i2) != ',' && string.charAt(i2) != '\t') continue;
            ++n2;
        }
        int[] nArray = new int[n2 + 1];
        String string2 = "";
        n2 = 0;
        for (int i3 = 0; i3 < string.length(); ++i3) {
            if (Character.isDigit(string.charAt(i3)) || string.charAt(i3) == '-') {
                string2 = string2 + string.charAt(i3);
                continue;
            }
            if (string.charAt(i3) != ',' && string.charAt(i3) != '\t') continue;
            nArray[n2++] = Integer.parseInt(string2, 10);
            string2 = "";
        }
        nArray[n2] = Integer.parseInt(string2, 10);
        return nArray;
    }

    public static String a(DataInputStream dataInputStream) {
        String string = "";
        while (true) {
            int n2;
            if ((n2 = dataInputStream.read()) == -1 || n2 == 13 || n2 == 59) {
                if (n2 == 13) {
                    dataInputStream.read();
                } else if (n2 == 59) {
                    while ((n2 = dataInputStream.read()) != -1 && n2 != 13 && n2 != 59) {
                    }
                } else if (n2 == -1 && string.equals("")) {
                    return null;
                }
                return string.trim();
            }
            string = string + (char)n2;
        }
    }

    private static void a(int n2) {
        if (n2 == 3) {
            bi.d(13);
            return;
        }
        if (n2 == 4) {
            bi.d(14);
            return;
        }
        if (n2 == 5) {
            bi.d(15);
        }
    }

    private static Class a(String string) {
        try {
            String string2 = string;
            Object var1_3 = null;
            Class<?> clazz = null;
            clazz = string2.equals("XMessage") || string2.equals("XConnection") ? null : Class.forName(string2);
            return clazz;
        }
        catch (ClassNotFoundException classNotFoundException) {
            throw new NoClassDefFoundError(classNotFoundException.getMessage());
        }
    }
}

