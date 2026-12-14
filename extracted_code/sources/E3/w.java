package E3;

import A.B;
import C2.AbstractC0209b;
import hd.F;
import hd.J;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import k3.C;
import y3.AbstractC5300j;
import y3.C5291a;
import y3.C5295e;
import y3.C5305o;
import z2.C5387m;
import z2.D;
import z2.E;
import z2.InterfaceC5374C;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f3920a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static String a(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        boolean z5 = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = ((A) it.next()).f3767a.f3927g.n;
            if (E.o(str2)) {
                return "video/mp4";
            }
            if (E.k(str2)) {
                z5 = true;
            } else if (E.m(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        return z5 ? "audio/mp4" : str != null ? str : "application/mp4";
    }

    public static boolean b(int i10, boolean z5) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z5) {
            return true;
        }
        for (int i11 = 0; i11 < 29; i11++) {
            if (f3920a[i11] == i10) {
                return true;
            }
        }
        return false;
    }

    public static C5295e c(int i10, C2.y yVar) {
        int m = yVar.m();
        if (yVar.m() == 1684108385) {
            yVar.N(8);
            String v10 = yVar.v(m - 16);
            return new C5295e("und", v10, v10);
        }
        AbstractC0209b.g("MetadataUtil", "Failed to parse comment attribute: " + D2.f.a(i10));
        return null;
    }

    public static C5291a d(C2.y yVar) {
        int m = yVar.m();
        if (yVar.m() != 1684108385) {
            AbstractC0209b.g("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int m6 = yVar.m();
        byte[] bArr = h.f3802a;
        int i10 = m6 & 16777215;
        String str = i10 == 13 ? "image/jpeg" : i10 == 14 ? "image/png" : null;
        if (str == null) {
            B.s(i10, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        yVar.N(4);
        int i11 = m - 16;
        byte[] bArr2 = new byte[i11];
        yVar.k(0, i11, bArr2);
        return new C5291a(str, null, 3, bArr2);
    }

    public static C5305o e(int i10, C2.y yVar, String str) {
        int m = yVar.m();
        if (yVar.m() == 1684108385 && m >= 22) {
            yVar.N(10);
            int G5 = yVar.G();
            if (G5 > 0) {
                String f6 = j0.f.f(G5, "");
                int G10 = yVar.G();
                if (G10 > 0) {
                    f6 = f6 + "/" + G10;
                }
                return new C5305o(str, null, J.H(f6));
            }
        }
        AbstractC0209b.g("MetadataUtil", "Failed to parse index/count attribute: " + D2.f.a(i10));
        return null;
    }

    public static int f(C2.y yVar) {
        int m = yVar.m();
        if (yVar.m() == 1684108385) {
            yVar.N(8);
            int i10 = m - 16;
            if (i10 == 1) {
                return yVar.z();
            }
            if (i10 == 2) {
                return yVar.G();
            }
            if (i10 == 3) {
                return yVar.C();
            }
            if (i10 == 4 && (yVar.j() & 128) == 0) {
                return yVar.D();
            }
        }
        AbstractC0209b.g("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static AbstractC5300j g(int i10, String str, C2.y yVar, boolean z5, boolean z6) {
        int f6 = f(yVar);
        if (z6) {
            f6 = Math.min(1, f6);
        }
        if (f6 >= 0) {
            return z5 ? new C5305o(str, null, J.H(Integer.toString(f6))) : new C5295e("und", str, Integer.toString(f6));
        }
        AbstractC0209b.g("MetadataUtil", "Failed to parse uint8 attribute: " + D2.f.a(i10));
        return null;
    }

    public static C5305o h(int i10, C2.y yVar, String str) {
        int m = yVar.m();
        if (yVar.m() == 1684108385) {
            yVar.N(8);
            return new C5305o(str, null, J.H(yVar.v(m - 16)));
        }
        AbstractC0209b.g("MetadataUtil", "Failed to parse text attribute: " + D2.f.a(i10));
        return null;
    }

    public static void i(int i10, D d7, C5387m c5387m, D d8, D... dArr) {
        if (d8 == null) {
            d8 = new D(new InterfaceC5374C[0]);
        }
        if (d7 != null) {
            hd.E z5 = J.z();
            for (InterfaceC5374C interfaceC5374C : d7.f58760a) {
                if (D2.b.class.isAssignableFrom(interfaceC5374C.getClass())) {
                    z5.b((InterfaceC5374C) D2.b.class.cast(interfaceC5374C));
                }
            }
            F listIterator = z5.g().listIterator(0);
            while (listIterator.hasNext()) {
                D2.b bVar = (D2.b) listIterator.next();
                if (!bVar.f3159a.equals("com.android.capture.fps") || i10 == 2) {
                    d8 = d8.a(bVar);
                }
            }
        }
        for (D d10 : dArr) {
            d8 = d8.b(d10);
        }
        if (d8.f58760a.length > 0) {
            c5387m.f58925k = d8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C j(k3.o oVar, boolean z5, boolean z6) {
        C c2;
        int i10;
        long j10;
        int i11;
        int i12;
        long j11;
        int i13;
        int[] iArr;
        long length = oVar.getLength();
        long j12 = -1;
        long j13 = 4096;
        if (length != -1 && length <= 4096) {
            j13 = length;
        }
        int i14 = (int) j13;
        C2.y yVar = new C2.y(64);
        int i15 = 0;
        int i16 = 0;
        boolean z10 = false;
        while (i16 < i14) {
            yVar.J(8);
            boolean z11 = true;
            if (!oVar.l(yVar.f2399a, i15, 8, true)) {
                break;
            }
            long B10 = yVar.B();
            int m = yVar.m();
            if (B10 == 1) {
                j10 = j12;
                oVar.b(8, 8, yVar.f2399a);
                i12 = 16;
                yVar.L(16);
                B10 = yVar.t();
                i11 = i16;
            } else {
                j10 = j12;
                if (B10 == 0) {
                    long length2 = oVar.getLength();
                    if (length2 != j10) {
                        i11 = i16;
                        B10 = (length2 - oVar.u()) + 8;
                        i12 = 8;
                    }
                }
                i11 = i16;
                i12 = 8;
            }
            long j14 = B10;
            long j15 = i12;
            if (j14 < j15) {
                c2 = null;
                if (m != 1718773093 || i12 != 8) {
                    return new C0286a(m, i12, j14);
                }
                j14 = j15;
            } else {
                c2 = null;
            }
            int i17 = i11 + i12;
            if (m == 1836019574) {
                i14 += (int) j14;
                if (length != -1 && i14 > length) {
                    i14 = (int) length;
                }
                i16 = i17;
                j12 = j10;
                i15 = 0;
            } else {
                if (m != 1953653099 && m != 1835297121 && m != 1835626086) {
                    if (m != 1836019558 && m != 1836475768) {
                        if (m == 1835295092) {
                            z10 = true;
                        }
                        if (m != 1937007212 || j14 <= 1000000) {
                            j11 = length;
                            if ((i17 + j14) - j15 < i14) {
                                int i18 = (int) (j14 - j15);
                                i16 = i17 + i18;
                                if (m != 1718909296) {
                                    i13 = 0;
                                    if (i18 != 0) {
                                        oVar.w(i18);
                                    }
                                } else {
                                    if (i18 < 8) {
                                        return new C0286a(m, 8, i18);
                                    }
                                    yVar.J(i18);
                                    i13 = 0;
                                    oVar.b(0, i18, yVar.f2399a);
                                    int m6 = yVar.m();
                                    if (b(m6, z6)) {
                                        z10 = true;
                                    }
                                    yVar.N(4);
                                    int a2 = yVar.a() / 4;
                                    if (!z10 && a2 > 0) {
                                        iArr = new int[a2];
                                        int i19 = 0;
                                        while (true) {
                                            if (i19 >= a2) {
                                                z11 = z10;
                                                break;
                                            }
                                            int m8 = yVar.m();
                                            iArr[i19] = m8;
                                            if (b(m8, z6)) {
                                                break;
                                            }
                                            i19++;
                                        }
                                    } else {
                                        z11 = z10;
                                        iArr = c2;
                                    }
                                    if (!z11) {
                                        return new C3.h(m6, iArr);
                                    }
                                    z10 = z11;
                                }
                            }
                        }
                        i10 = 0;
                        break;
                    }
                    i10 = 1;
                    break;
                }
                j11 = length;
                i13 = 0;
                i16 = i17;
                i15 = i13;
                j12 = j10;
                length = j11;
            }
        }
        c2 = null;
        i10 = i15;
        return !z10 ? t.f3912a : z5 != i10 ? i10 != 0 ? o.f3870b : o.f3871c : c2;
    }
}
