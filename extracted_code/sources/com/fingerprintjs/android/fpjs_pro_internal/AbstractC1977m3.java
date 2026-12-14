package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.C0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.m3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1977m3 {

    /* renamed from: a, reason: collision with root package name */
    public static int f28290a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f28291b = 1;

    public static final int a(C0 c0) {
        int i10 = f28291b;
        f28290a = (((i10 | 65) << 1) - (i10 ^ 65)) % 128;
        if (Intrinsics.areEqual(c0, C0.c.f27001a)) {
            int i11 = f28290a;
            f28291b = ((i11 ^ 39) + ((i11 & 39) << 1)) % 128;
            return 0;
        }
        if (Intrinsics.areEqual(c0, C0.a.f26999a)) {
            int i12 = f28291b;
            int i13 = ((i12 | 73) << 1) - (i12 ^ 73);
            int i14 = i13 % 128;
            f28290a = i14;
            int i15 = i13 % 2 != 0 ? 0 : 1;
            f28291b = (i14 + 75) % 128;
            return i15;
        }
        if (Intrinsics.areEqual(c0, C0.d.f27002a)) {
            int a2 = D3.a();
            int i16 = (~a2) | (-385879554);
            int i17 = ~((i16 & (-1664890427)) | (i16 ^ (-1664890427)));
            int i18 = (((i17 & (-2000436796)) | ((-2000436796) ^ i17)) * (-828)) + 718734967;
            int i19 = ((~a2) | (-50333185)) * (-828);
            int i20 = (i18 & i19) + (i19 | i18);
            int i21 = (i20 & (-1273796608)) + ((-1273796608) | i20);
            int a10 = D3.a();
            int i22 = ~((~a10) | (-318061912));
            int i23 = ((i22 & 275844117) | (i22 ^ 275844117)) * 529;
            int i24 = (1276791254 ^ i23) + ((i23 & 1276791254) << 1);
            int i25 = ~((a10 & (-318061912)) | ((-318061912) ^ a10));
            int i26 = ((i25 & 1551486493) | (1551486493 ^ i25)) * 529;
            return i21 > (i24 & i26) + (i26 | i24) ? 4 : 2;
        }
        if (!Intrinsics.areEqual(c0, C0.b.f27000a)) {
            throw new NoWhenBranchMatchedException();
        }
        int a11 = D3.a();
        int i27 = ~(((-2095077881) & a11) | ((-2095077881) ^ a11));
        int i28 = 1127373648 - (~(-(-(((i27 & 1881145416) | (1881145416 ^ i27)) * 1504))));
        int i29 = -(-((~((a11 & (-213932465)) | ((-213932465) ^ a11))) * (-1504)));
        int i30 = (i28 & i29) + (i29 | i28);
        int i31 = ((i30 | 1876260848) << 1) - (1876260848 ^ i30);
        int a12 = D3.a();
        int i32 = ~((-1516150028) | (~a12));
        int i33 = (i32 & 403705097) | (i32 ^ 403705097);
        int i34 = ~((-513) | a12);
        int i35 = -(-(((i33 & i34) | (i33 ^ i34)) * (-713)));
        int i36 = (((((-1587811554) | i35) << 1) - (i35 ^ (-1587811554))) - (~((~(((-513) ^ a12) | ((-513) & a12))) * 1426))) - 1;
        int i37 = ~a12;
        return i31 <= ((~((i37 & (-1112445443)) | ((-1112445443) ^ i37))) * 713) + i36 ? 2 : 3;
    }
}
