package E3;

import A.B;
import C2.P;
import android.util.Pair;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import k3.AbstractC4010a;
import z2.D;
import z2.E;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f3802a;

    static {
        String str = P.f2293a;
        f3802a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(C2.y yVar) {
        int i10 = yVar.f2400b;
        yVar.N(4);
        if (yVar.m() != 1751411826) {
            i10 += 4;
        }
        yVar.M(i10);
    }

    public static d b(int i10, C2.y yVar) {
        yVar.M(i10 + 12);
        yVar.N(1);
        c(yVar);
        yVar.N(2);
        int z5 = yVar.z();
        if ((z5 & 128) != 0) {
            yVar.N(2);
        }
        if ((z5 & 64) != 0) {
            yVar.N(yVar.z());
        }
        if ((z5 & 32) != 0) {
            yVar.N(2);
        }
        yVar.N(1);
        c(yVar);
        String f6 = E.f(yVar.z());
        if ("audio/mpeg".equals(f6) || "audio/vnd.dts".equals(f6) || "audio/vnd.dts.hd".equals(f6)) {
            return new d(f6, null, -1L, -1L);
        }
        yVar.N(4);
        long B10 = yVar.B();
        long B11 = yVar.B();
        yVar.N(1);
        int c2 = c(yVar);
        long j10 = B11;
        byte[] bArr = new byte[c2];
        yVar.k(0, c2, bArr);
        if (j10 <= 0) {
            j10 = -1;
        }
        return new d(f6, bArr, j10, B10 > 0 ? B10 : -1L);
    }

    public static int c(C2.y yVar) {
        int z5 = yVar.z();
        int i10 = z5 & 127;
        while ((z5 & 128) == 128) {
            z5 = yVar.z();
            i10 = (i10 << 7) | (z5 & 127);
        }
        return i10;
    }

    public static int d(int i10) {
        return (i10 >> 24) & 255;
    }

    public static D e(D2.d dVar) {
        D2.b bVar;
        D2.e c2 = dVar.c(1751411826);
        D2.e c4 = dVar.c(1801812339);
        D2.e c10 = dVar.c(1768715124);
        if (c2 != null && c4 != null && c10 != null) {
            C2.y yVar = c2.f3167b;
            yVar.M(16);
            if (yVar.m() == 1835299937) {
                C2.y yVar2 = c4.f3167b;
                yVar2.M(12);
                int m = yVar2.m();
                String[] strArr = new String[m];
                for (int i10 = 0; i10 < m; i10++) {
                    int m6 = yVar2.m();
                    yVar2.N(4);
                    strArr[i10] = yVar2.x(m6 - 8, StandardCharsets.UTF_8);
                }
                C2.y yVar3 = c10.f3167b;
                yVar3.M(8);
                ArrayList arrayList = new ArrayList();
                while (yVar3.a() > 8) {
                    int i11 = yVar3.f2400b;
                    int m8 = yVar3.m();
                    int m10 = yVar3.m() - 1;
                    if (m10 < 0 || m10 >= m) {
                        B.s(m10, "Skipped metadata with unknown key index: ", "BoxParsers");
                    } else {
                        String str = strArr[m10];
                        int i12 = i11 + m8;
                        while (true) {
                            int i13 = yVar3.f2400b;
                            if (i13 >= i12) {
                                bVar = null;
                                break;
                            }
                            int m11 = yVar3.m();
                            if (yVar3.m() == 1684108385) {
                                int m12 = yVar3.m();
                                int m13 = yVar3.m();
                                int i14 = m11 - 16;
                                byte[] bArr = new byte[i14];
                                yVar3.k(0, i14, bArr);
                                bVar = new D2.b(str, bArr, m13, m12);
                                break;
                            }
                            yVar3.M(i13 + m11);
                        }
                        if (bVar != null) {
                            arrayList.add(bVar);
                        }
                    }
                    yVar3.M(i11 + m8);
                }
                if (!arrayList.isEmpty()) {
                    return new D(arrayList);
                }
            }
        }
        return null;
    }

    public static D2.h f(C2.y yVar) {
        long t9;
        long t10;
        yVar.M(8);
        if (d(yVar.m()) == 0) {
            t9 = yVar.B();
            t10 = yVar.B();
        } else {
            t9 = yVar.t();
            t10 = yVar.t();
        }
        return new D2.h(t9, t10, yVar.B());
    }

    public static Pair g(C2.y yVar, int i10, int i11) {
        Integer num;
        y yVar2;
        Pair create;
        int i12;
        int i13;
        Integer num2;
        boolean z5;
        int i14 = yVar.f2400b;
        while (i14 - i10 < i11) {
            yVar.M(i14);
            int m = yVar.m();
            AbstractC4010a.c("childAtomSize must be positive", m > 0);
            if (yVar.m() == 1936289382) {
                int i15 = i14 + 8;
                int i16 = 0;
                int i17 = -1;
                Integer num3 = null;
                String str = null;
                while (i15 - i14 < m) {
                    yVar.M(i15);
                    int m6 = yVar.m();
                    int m8 = yVar.m();
                    if (m8 == 1718775137) {
                        num3 = Integer.valueOf(yVar.m());
                    } else if (m8 == 1935894637) {
                        yVar.N(4);
                        str = yVar.x(4, StandardCharsets.UTF_8);
                    } else if (m8 == 1935894633) {
                        i17 = i15;
                        i16 = m6;
                    }
                    i15 += m6;
                }
                byte[] bArr = null;
                if ("cenc".equals(str) || "cbc1".equals(str) || "cens".equals(str) || "cbcs".equals(str)) {
                    AbstractC4010a.c("frma atom is mandatory", num3 != null);
                    AbstractC4010a.c("schi atom is mandatory", i17 != -1);
                    int i18 = i17 + 8;
                    while (true) {
                        if (i18 - i17 >= i16) {
                            num = num3;
                            yVar2 = null;
                            break;
                        }
                        yVar.M(i18);
                        int m10 = yVar.m();
                        if (yVar.m() == 1952804451) {
                            int d7 = d(yVar.m());
                            yVar.N(1);
                            if (d7 == 0) {
                                yVar.N(1);
                                i13 = 0;
                                i12 = 0;
                            } else {
                                int z6 = yVar.z();
                                i12 = z6 & 15;
                                i13 = (z6 & 240) >> 4;
                            }
                            if (yVar.z() == 1) {
                                num2 = num3;
                                z5 = true;
                            } else {
                                num2 = num3;
                                z5 = false;
                            }
                            int z10 = yVar.z();
                            byte[] bArr2 = new byte[16];
                            yVar.k(0, 16, bArr2);
                            if (z5 && z10 == 0) {
                                int z11 = yVar.z();
                                byte[] bArr3 = new byte[z11];
                                yVar.k(0, z11, bArr3);
                                bArr = bArr3;
                            }
                            num = num2;
                            yVar2 = new y(z5, str, z10, bArr2, i13, i12, bArr);
                        } else {
                            i18 += m10;
                        }
                    }
                    AbstractC4010a.c("tenc atom is mandatory", yVar2 != null);
                    String str2 = P.f2293a;
                    create = Pair.create(num, yVar2);
                } else {
                    create = null;
                }
                if (create != null) {
                    return create;
                }
            }
            i14 += m;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:249:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0358  */
    /* JADX WARN: Type inference failed for: r42v1 */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r42v4 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v6, types: [int[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static E3.A h(E3.x r42, D2.d r43, k3.u r44, boolean r45) {
        /*
            Method dump skipped, instructions count: 1658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E3.h.h(E3.x, D2.d, k3.u, boolean):E3.A");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f2, code lost:
    
        if (r5 == 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x023c, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:217:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0e34  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0e3b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x023e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:657:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:659:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList i(D2.d r70, k3.u r71, long r72, androidx.media3.common.DrmInitData r74, boolean r75, boolean r76, gd.e r77, boolean r78) {
        /*
            Method dump skipped, instructions count: 3794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E3.h.i(D2.d, k3.u, long, androidx.media3.common.DrmInitData, boolean, boolean, gd.e, boolean):java.util.ArrayList");
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0260, code lost:
    
        r1.M(r13);
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0076, code lost:
    
        r10 = y3.AbstractC5301k.a(E3.w.f(r1) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x007f, code lost:
    
        if (r10 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0081, code lost:
    
        r11 = new y3.C5305o("TCON", r9, hd.J.H(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x008b, code lost:
    
        C2.AbstractC0209b.g("MetadataUtil", "Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0090, code lost:
    
        r11 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x00a2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0280, code lost:
    
        r1.M(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0283, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01b2, code lost:
    
        r3 = 16777215 & r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01b9, code lost:
    
        if (r3 != 6516084) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01bb, code lost:
    
        r11 = E3.w.c(r10, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01c4, code lost:
    
        if (r3 == 7233901) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01c9, code lost:
    
        if (r3 != 7631467) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01d0, code lost:
    
        if (r3 == 6516589) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01d5, code lost:
    
        if (r3 != 7828084) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01dc, code lost:
    
        if (r3 != 6578553) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01de, code lost:
    
        r11 = E3.w.h(r10, r1, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x01e9, code lost:
    
        if (r3 != 4280916) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01eb, code lost:
    
        r11 = E3.w.h(r10, r1, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x01f6, code lost:
    
        if (r3 != 7630703) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01f8, code lost:
    
        r11 = E3.w.h(r10, r1, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0203, code lost:
    
        if (r3 != 6384738) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0205, code lost:
    
        r11 = E3.w.h(r10, r1, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0210, code lost:
    
        if (r3 != 7108978) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        r1.M(r7);
        r7 = r7 + r10;
        r1.N(r0);
        r6 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0212, code lost:
    
        r11 = E3.w.h(r10, r1, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x021d, code lost:
    
        if (r3 != 6776174) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x021f, code lost:
    
        r11 = E3.w.h(r10, r1, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0228, code lost:
    
        if (r3 != 6779504) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x022a, code lost:
    
        r11 = E3.w.h(r10, r1, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0235, code lost:
    
        if (r3 != 7173742) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0237, code lost:
    
        r11 = E3.w.h(r10, r1, "MVNM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        r10 = r1.f2400b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0242, code lost:
    
        if (r3 != 7173737) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0244, code lost:
    
        r11 = E3.w.g(r10, "MVIN", r1, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0265, code lost:
    
        r11 = E3.w.h(r10, r1, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x026d, code lost:
    
        r11 = E3.w.h(r10, r1, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0288, code lost:
    
        if (r6.isEmpty() == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
    
        if (r10 >= r7) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x028c, code lost:
    
        r9 = new z2.D(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
    
        r13 = r1.m() + r10;
        r10 = r1.m();
        r14 = (r10 >> 24) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0069, code lost:
    
        if (r14 == 169) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        if (r14 != 253) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
    
        if (r10 != 1735291493) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0099, code lost:
    
        if (r10 != 1684632427) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        r11 = E3.w.e(r10, r1, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0275, code lost:
    
        if (r11 == null) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0277, code lost:
    
        r6.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x027a, code lost:
    
        r3 = false;
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
    
        if (r10 != 1953655662) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
    
        r11 = E3.w.e(r10, r1, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
    
        if (r10 != 1953329263) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b6, code lost:
    
        r11 = E3.w.g(r10, "TBPM", r1, true, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c0, code lost:
    
        if (r10 != 1668311404) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c2, code lost:
    
        r11 = E3.w.g(r10, "TCMP", r1, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (r10 != 1668249202) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ce, code lost:
    
        r11 = E3.w.d(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d6, code lost:
    
        if (r10 != 1631670868) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d8, code lost:
    
        r11 = E3.w.h(r10, r1, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e2, code lost:
    
        if (r10 != 1936682605) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e4, code lost:
    
        r11 = E3.w.h(r10, r1, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ee, code lost:
    
        if (r10 != 1936679276) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f0, code lost:
    
        r11 = E3.w.h(r10, r1, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fa, code lost:
    
        if (r10 != 1936679282) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fc, code lost:
    
        r11 = E3.w.h(r10, r1, "TSOP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0106, code lost:
    
        if (r10 != 1936679265) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0108, code lost:
    
        r11 = E3.w.h(r10, r1, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0112, code lost:
    
        if (r10 != 1936679791) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0114, code lost:
    
        r11 = E3.w.h(r10, r1, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x011f, code lost:
    
        if (r10 != 1920233063) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0121, code lost:
    
        r11 = E3.w.g(r10, "ITUNESADVISORY", r1, r3, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x012c, code lost:
    
        if (r10 != 1885823344) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012e, code lost:
    
        r11 = E3.w.g(r10, "ITUNESGAPLESS", r1, r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0139, code lost:
    
        if (r10 != 1936683886) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x013b, code lost:
    
        r11 = E3.w.h(r10, r1, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0146, code lost:
    
        if (r10 != 1953919848) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0148, code lost:
    
        r11 = E3.w.h(r10, r1, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0153, code lost:
    
        if (r10 != 757935405) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0155, code lost:
    
        r12 = -1;
        r14 = -1;
        r10 = r9;
        r11 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x015a, code lost:
    
        r15 = r1.f2400b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x015c, code lost:
    
        if (r15 >= r13) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x015e, code lost:
    
        r16 = r1.m();
        r9 = r1.m();
        r1.N(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x016d, code lost:
    
        if (r9 != 1835360622) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x016f, code lost:
    
        r10 = r1.v(r16 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0179, code lost:
    
        if (r9 != 1851878757) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x017b, code lost:
    
        r11 = r1.v(r16 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0185, code lost:
    
        if (r9 != 1684108385) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0187, code lost:
    
        r12 = r15;
        r14 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x018a, code lost:
    
        r1.N(r16 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0192, code lost:
    
        if (r10 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0194, code lost:
    
        if (r11 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0196, code lost:
    
        if (r12 != (-1)) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0199, code lost:
    
        r1.M(r12);
        r1.N(16);
        r11 = new y3.C5302l(r10, r11, r1.v(r14 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01af, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x024d, code lost:
    
        C2.AbstractC0209b.b("Skipped unknown metadata entry: " + D2.f.a(r10));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static z2.D j(D2.e r18) {
        /*
            Method dump skipped, instructions count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E3.h.j(D2.e):z2.D");
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void k(C2.y r56, int r57, int r58, int r59, int r60, java.lang.String r61, int r62, androidx.media3.common.DrmInitData r63, C2.L r64, int r65) {
        /*
            Method dump skipped, instructions count: 2564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E3.h.k(C2.y, int, int, int, int, java.lang.String, int, androidx.media3.common.DrmInitData, C2.L, int):void");
    }
}
