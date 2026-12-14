package com.fingerprintjs.android.fpjs_pro_internal;

import android.telephony.TelephonyManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class N0 extends Lambda implements Function0<String> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27286d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27287e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P0 f27288c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N0(P0 p02) {
        super(0);
        this.f27288c = p02;
    }

    public final String b() {
        f27287e = (f27286d + 75) % 128;
        TelephonyManager telephonyManager = (TelephonyManager) P0.b(new Object[]{this.f27288c}, 756340061, com.fingerprintjs.android.fpjs_pro.u.b(), com.fingerprintjs.android.fpjs_pro.u.b(), com.fingerprintjs.android.fpjs_pro.u.b(), com.fingerprintjs.android.fpjs_pro.u.b(), -756340060);
        Intrinsics.checkNotNull(telephonyManager);
        String networkCountryIso = telephonyManager.getNetworkCountryIso();
        Intrinsics.checkNotNull(networkCountryIso);
        f27286d = (f27287e + 99) % 128;
        return networkCountryIso;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        int i10 = f27286d;
        f27287e = (((i10 | 83) << 1) - (i10 ^ 83)) % 128;
        String b7 = b();
        int i11 = f27286d + 9;
        f27287e = i11 % 128;
        if (i11 % 2 != 0) {
            return b7;
        }
        throw null;
    }
}
