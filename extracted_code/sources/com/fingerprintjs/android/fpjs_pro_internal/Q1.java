package com.fingerprintjs.android.fpjs_pro_internal;

import java.util.List;

/* loaded from: classes3.dex */
public final class Q1 {

    /* renamed from: e, reason: collision with root package name */
    public static int f27755e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static int f27756f = 1;

    /* renamed from: a, reason: collision with root package name */
    public final List f27757a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f27758b;

    /* renamed from: c, reason: collision with root package name */
    public final String f27759c;

    /* renamed from: d, reason: collision with root package name */
    public final long f27760d;

    public Q1(List list, String str, long j10, boolean z5) {
        this.f27757a = list;
        this.f27758b = z5;
        this.f27759c = str;
        this.f27760d = j10;
    }

    public static /* synthetic */ Object a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~(i15 | i11);
        int i17 = ~i15;
        int i18 = ~i11;
        int i19 = i17 | i18;
        int i20 = i16 | (~(i19 | i14));
        int i21 = i18 | i15;
        int i22 = (~i19) | i14;
        int i23 = (-665583616) * i12;
        int i24 = ((-1456209920) * i10) + (1500774400 * i13) + i23 + (914001539 * i22) + (i21 * 914001539) + ((-914001539) * i20) + ((-1579585154) * i15) + (i14 * (-1579585154)) + 1163788288;
        int j10 = Re.j.j(i10, 1302866265, ((-1587644119) * i13) + i14 + i15 + i12);
        if (Re.j.k(j10, 74579968, (i10 * 593082711) + (i13 * (-1467678585)) + (i12 * (-855313873)) + (i22 * 13) + (i21 * 13) + (i20 * (-13)) + (i15 * (-855313886)) + ((i14 * (-855313886)) - 1253577507), -1668153344, ((-2144468992) * j10) + i24) != 1) {
            Q1 q12 = (Q1) objArr[0];
            int i25 = f27756f;
            int i26 = (i25 ^ 123) + ((i25 & 123) << 1);
            f27755e = i26 % 128;
            int i27 = i26 % 2;
            List list = q12.f27757a;
            if (i27 == 0) {
                return list;
            }
            throw null;
        }
        Q1 q13 = (Q1) objArr[0];
        int i28 = f27755e;
        f27756f = (i28 + 33) % 128;
        long j11 = q13.f27760d;
        int i29 = (i28 & 1) + (i28 | 1);
        f27756f = i29 % 128;
        if (i29 % 2 != 0) {
            return Long.valueOf(j11);
        }
        throw null;
    }
}
