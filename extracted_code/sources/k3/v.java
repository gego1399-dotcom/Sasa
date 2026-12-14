package k3;

import B.V0;
import B.Z0;
import C2.AbstractC0211d;
import hd.J;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final List f50506a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50507b;

    /* renamed from: c, reason: collision with root package name */
    public final int f50508c;

    /* renamed from: d, reason: collision with root package name */
    public final int f50509d;

    /* renamed from: e, reason: collision with root package name */
    public final int f50510e;

    /* renamed from: f, reason: collision with root package name */
    public final int f50511f;

    /* renamed from: g, reason: collision with root package name */
    public final int f50512g;

    /* renamed from: h, reason: collision with root package name */
    public final int f50513h;

    /* renamed from: i, reason: collision with root package name */
    public final int f50514i;

    /* renamed from: j, reason: collision with root package name */
    public final int f50515j;

    /* renamed from: k, reason: collision with root package name */
    public final int f50516k;

    /* renamed from: l, reason: collision with root package name */
    public final float f50517l;
    public final int m;
    public final String n;

    /* renamed from: o, reason: collision with root package name */
    public final V0 f50518o;

    public v(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, float f6, int i20, String str, V0 v02) {
        this.f50506a = list;
        this.f50507b = i10;
        this.f50508c = i11;
        this.f50509d = i12;
        this.f50510e = i13;
        this.f50511f = i14;
        this.f50512g = i15;
        this.f50513h = i16;
        this.f50514i = i17;
        this.f50515j = i18;
        this.f50516k = i19;
        this.f50517l = f6;
        this.m = i20;
        this.n = str;
        this.f50518o = v02;
    }

    public static v a(C2.y yVar) {
        return b(yVar, false, null);
    }

    public static v b(C2.y yVar, boolean z5, V0 v02) {
        boolean z6;
        Z0 h6;
        int i10;
        int i11 = 4;
        try {
            if (z5) {
                yVar.N(4);
            } else {
                yVar.N(21);
            }
            int z10 = yVar.z() & 3;
            int z11 = yVar.z();
            int i12 = yVar.f2400b;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (true) {
                z6 = true;
                if (i14 >= z11) {
                    break;
                }
                yVar.N(1);
                int G5 = yVar.G();
                for (int i16 = 0; i16 < G5; i16++) {
                    int G10 = yVar.G();
                    i15 += G10 + 4;
                    yVar.N(G10);
                }
                i14++;
            }
            yVar.M(i12);
            byte[] bArr = new byte[i15];
            V0 v03 = v02;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            int i22 = -1;
            int i23 = -1;
            int i24 = -1;
            int i25 = -1;
            int i26 = -1;
            float f6 = 1.0f;
            String str = null;
            int i27 = 0;
            int i28 = 0;
            while (i27 < z11) {
                int z12 = yVar.z() & 63;
                int G11 = yVar.G();
                int i29 = i13;
                V0 v04 = v03;
                while (i29 < G11) {
                    boolean z13 = z6;
                    int G12 = yVar.G();
                    int i30 = z10;
                    System.arraycopy(D2.r.f3226a, i13, bArr, i28, i11);
                    int i31 = i28 + 4;
                    System.arraycopy(yVar.f2399a, yVar.f2400b, bArr, i31, G12);
                    if (z12 == 32 && i29 == 0) {
                        v04 = D2.r.j(i31, i31 + G12, bArr);
                    } else {
                        if (z12 == 33 && i29 == 0) {
                            D2.n i32 = D2.r.i(bArr, i31, i31 + G12, v04);
                            i17 = i32.f3192a + 1;
                            i18 = i32.f3198g;
                            int i33 = i32.f3199h;
                            i20 = i32.f3194c + 8;
                            i21 = i32.f3195d + 8;
                            int i34 = i32.f3202k;
                            i19 = i33;
                            int i35 = i32.f3203l;
                            int i36 = i32.m;
                            float f10 = i32.f3200i;
                            int i37 = i32.f3201j;
                            D2.k kVar = i32.f3193b;
                            if (kVar != null) {
                                i10 = i37;
                                str = AbstractC0211d.b(kVar.f3179a, kVar.f3180b, kVar.f3181c, kVar.f3182d, kVar.f3183e, kVar.f3184f);
                            } else {
                                i10 = i37;
                            }
                            i26 = i10;
                            f6 = f10;
                            i24 = i36;
                            i23 = i35;
                            i22 = i34;
                        } else if (z12 == 39 && i29 == 0 && (h6 = D2.r.h(i31, i31 + G12, bArr)) != null && v04 != null) {
                            i13 = 0;
                            i25 = h6.f1104a == ((D2.i) ((J) v04.f1080e).get(0)).f3175b ? 4 : 5;
                        }
                        i13 = 0;
                    }
                    i28 = i31 + G12;
                    yVar.N(G12);
                    i29++;
                    z6 = z13;
                    z10 = i30;
                    i11 = 4;
                }
                i27++;
                v03 = v04;
                i11 = 4;
            }
            return new v(i15 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), z10 + 1, i17, i18, i19, i20, i21, i22, i23, i24, i25, f6, i26, str, v03);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw z2.F.a(e10, "Error parsing".concat(z5 ? "L-HEVC config" : "HEVC config"));
        }
    }

    public static v c(C2.y yVar, V0 v02) {
        return b(yVar, true, v02);
    }
}
