package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1978n {

    /* renamed from: a, reason: collision with root package name */
    public static final String f28292a = P28427.C1818n6.f27651e.vD14832N6715();

    /* renamed from: b, reason: collision with root package name */
    public static final String f28293b = P28427.C1881v5.f27714e.vD14832N6715();

    /* renamed from: c, reason: collision with root package name */
    public static final String f28294c = P28427.K5.f27420e.vD14832N6715();

    /* renamed from: d, reason: collision with root package name */
    public static final String f28295d = P28427.C1882v6.f27715e.vD14832N6715();

    /* renamed from: e, reason: collision with root package name */
    public static final String f28296e = P28427.C1778i6.f27611e.vD14832N6715();

    /* renamed from: f, reason: collision with root package name */
    public static final String f28297f = P28427.C1803m.f27636e.vD14832N6715();

    /* renamed from: g, reason: collision with root package name */
    public static final String f28298g = P28427.C1766h2.f27599e.vD14832N6715();

    /* renamed from: h, reason: collision with root package name */
    public static final String f28299h = P28427.A3.f27338e.vD14832N6715();

    /* renamed from: i, reason: collision with root package name */
    public static final String f28300i = P28427.H1.f27392e.vD14832N6715();

    /* renamed from: j, reason: collision with root package name */
    public static final String f28301j = P28427.Z.f27533e.vD14832N6715();

    /* renamed from: k, reason: collision with root package name */
    public static final String f28302k = P28427.C1912z5.f27746e.vD14832N6715();

    /* renamed from: l, reason: collision with root package name */
    public static final String f28303l = P28427.C1726c2.f27559e.vD14832N6715();
    public static final String m = P28427.C1868u0.f27701e.vD14832N6715();
    public static final String n = P28427.C1787k.f27620e.vD14832N6715();

    /* renamed from: o, reason: collision with root package name */
    public static final String f28304o = P28427.K1.f27416e.vD14832N6715();

    /* renamed from: p, reason: collision with root package name */
    public static int f28305p = 0;

    /* renamed from: q, reason: collision with root package name */
    public static int f28306q = 1;

    static {
        if (AbstractC1704b.d(1, -64, 1, 2) != 0) {
            int i10 = 34 / 0;
        }
    }

    public static final String a() {
        int i10 = f28306q;
        int i11 = ((i10 & 117) + (i10 | 117)) % 128;
        f28305p = i11;
        int i12 = (i11 ^ 23) + ((i11 & 23) << 1);
        f28306q = i12 % 128;
        if (i12 % 2 != 0) {
            return m;
        }
        throw null;
    }

    public static /* synthetic */ String b(int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~((~i12) | i14);
        int i17 = ~i15;
        int i18 = i16 | (~(i17 | i14));
        int i19 = ~i14;
        int i20 = ~(i19 | i17);
        int i21 = ~(i19 | i12);
        int i22 = (~(i17 | i12)) | i20 | i21;
        int i23 = (~(i15 | i19)) | i21;
        int i24 = (-1788870656) * i13;
        int i25 = ((-406847488) * i10) + ((-201326592) * i11) + i24 + (2146011519 * i23) + (i22 * 2146011519) + ((-2146011519) * i18) + ((-1785926397) * i14) + ((357140864 * i12) - 8388608);
        int j10 = Re.j.j(i10, -2046201414, (1039959776 * i11) + i12 + i14 + i13);
        switch (Re.j.k(j10, 645267456, (i10 * 406493490) + (i11 * 817356128) + (i13 * 868239597) + (i23 * 659) + (i22 * 659) + (i18 * (-659)) + (i14 * 868238279) + ((i12 * 868240256) - 1765242424), 681705472, (529399808 * j10) + i25)) {
            case 1:
                int i26 = f28305p;
                int i27 = (((i26 | 63) << 1) - (i26 ^ 63)) % 128;
                f28306q = i27;
                int i28 = (i27 ^ 99) + ((i27 & 99) << 1);
                f28305p = i28 % 128;
                if (i28 % 2 == 0) {
                    return f28294c;
                }
                throw null;
            case 2:
                f28306q = (f28305p + 119) % 128;
                return f28297f;
            case 3:
                int i29 = f28305p;
                int i30 = (i29 & 5) + (i29 | 5);
                f28306q = i30 % 128;
                if (i30 % 2 != 0) {
                    return f28301j;
                }
                throw null;
            case 4:
                int i31 = f28306q + 41;
                f28305p = i31 % 128;
                int i32 = i31 % 2;
                String str = f28296e;
                if (i32 != 0) {
                    int i33 = 76 / 0;
                }
                return str;
            case 5:
                int i34 = f28306q;
                int i35 = ((i34 & 93) + (i34 | 93)) % 128;
                f28305p = i35;
                f28306q = (i35 + 93) % 128;
                return f28303l;
            case 6:
                int i36 = f28305p;
                int i37 = ((i36 & 39) + (i36 | 39)) % 128;
                f28306q = i37;
                int i38 = i37 + 89;
                f28305p = i38 % 128;
                if (i38 % 2 == 0) {
                    return f28295d;
                }
                throw null;
            default:
                yY18494.component9();
                yY18494.component9();
                int i39 = f28306q;
                int i40 = ((i39 | 17) << 1) - (i39 ^ 17);
                f28305p = i40 % 128;
                if (i40 % 2 == 0) {
                    return f28292a;
                }
                throw null;
        }
    }

    public static final String c() {
        int i10 = f28306q;
        int i11 = ((i10 & 71) + (i10 | 71)) % 128;
        f28305p = i11;
        f28306q = ((i11 & 11) + (i11 | 11)) % 128;
        return f28300i;
    }
}
