package com.fingerprintjs.android.fpjs_pro_internal;

import android.telephony.TelephonyManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class M0 extends Lambda implements Function0<String> {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P0 f27256c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(P0 p02) {
        super(0);
        this.f27256c = p02;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        TelephonyManager telephonyManager = (TelephonyManager) P0.b(new Object[]{this.f27256c}, 756340061, com.fingerprintjs.android.fpjs_pro.u.b(), com.fingerprintjs.android.fpjs_pro.u.b(), com.fingerprintjs.android.fpjs_pro.u.b(), com.fingerprintjs.android.fpjs_pro.u.b(), -756340060);
        Intrinsics.checkNotNull(telephonyManager);
        String simCountryIso = telephonyManager.getSimCountryIso();
        Intrinsics.checkNotNull(simCountryIso);
        return simCountryIso;
    }
}
