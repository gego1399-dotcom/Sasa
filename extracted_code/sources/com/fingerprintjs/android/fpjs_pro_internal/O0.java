package com.fingerprintjs.android.fpjs_pro_internal;

import android.telephony.TelephonyManager;
import com.fingerprintjs.android.fpjs_pro_internal.C0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/C0;", "b", "()Lcom/fingerprintjs/android/fpjs_pro_internal/C0;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class O0 extends Lambda implements Function0<C0> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27306d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27307e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P0 f27308c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(P0 p02) {
        super(0);
        this.f27308c = p02;
    }

    public final C0 b() {
        f27306d = (f27307e + 63) % 128;
        TelephonyManager telephonyManager = (TelephonyManager) P0.b(new Object[]{this.f27308c}, 756340061, com.fingerprintjs.android.fpjs_pro.u.b(), com.fingerprintjs.android.fpjs_pro.u.b(), com.fingerprintjs.android.fpjs_pro.u.b(), com.fingerprintjs.android.fpjs_pro.u.b(), -756340060);
        Intrinsics.checkNotNull(telephonyManager);
        int phoneType = telephonyManager.getPhoneType();
        if (phoneType == 0) {
            return C0.c.f27001a;
        }
        if (phoneType == 1) {
            C0.a aVar = C0.a.f26999a;
            int i10 = f27307e;
            int i11 = (i10 & 117) + (i10 | 117);
            f27306d = i11 % 128;
            if (i11 % 2 == 0) {
                return aVar;
            }
            throw null;
        }
        if (phoneType == 2) {
            return C0.d.f27002a;
        }
        if (phoneType != 3) {
            throw new Exception();
        }
        C0.b bVar = C0.b.f27000a;
        int identityHashCode = System.identityHashCode(this);
        int i12 = ~identityHashCode;
        int i13 = i12 | (-1733556555);
        int i14 = ((~((i13 & 1364903436) | (i13 ^ 1364903436))) * 52) + 1837476461;
        int i15 = ~(i12 | (-1364903437));
        int i16 = (i15 & 1095942152) | (i15 ^ 1095942152);
        int i17 = ~identityHashCode;
        int i18 = ~(((-1733556555) & i17) | (i17 ^ (-1733556555)));
        int i19 = (((i16 & i18) | (i16 ^ i18)) * (-52)) + i14;
        int i20 = ~((i17 & 1733556554) | (1733556554 ^ i17));
        int i21 = -(-(((i20 & (-2002517839)) | (i20 ^ (-2002517839))) * 52));
        int i22 = (i19 ^ i21) + ((i21 & i19) << 1);
        int identityHashCode2 = System.identityHashCode(this);
        int i23 = ~(((-1678485705) & identityHashCode2) | ((-1678485705) ^ identityHashCode2));
        int i24 = ~identityHashCode2;
        int i25 = (197416225 & i24) | (197416225 ^ i24);
        int i26 = (i23 | (~((i25 & 1720434152) | (i25 ^ 1720434152)))) * 497;
        int i27 = (1481092264 ^ i26) + ((i26 & 1481092264) << 1);
        int i28 = ~(((-1720434153) & i24) | ((-1720434153) ^ i24));
        int i29 = (i28 & 41948448) | (i28 ^ 41948448);
        int i30 = ~((identityHashCode2 & 1875901929) | (1875901929 ^ identityHashCode2));
        int i31 = -(-(((i30 & i29) | (i29 ^ i30)) * 497));
        if (i22 <= (i27 & i31) + (i31 | i27)) {
            return bVar;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ C0 invoke() {
        f27307e = (f27306d + 57) % 128;
        C0 b7 = b();
        f27306d = (f27307e + 97) % 128;
        return b7;
    }
}
