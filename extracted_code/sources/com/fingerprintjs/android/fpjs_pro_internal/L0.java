package com.fingerprintjs.android.fpjs_pro_internal;

import android.telephony.TelephonyManager;
import com.fingerprintjs.android.fpjs_pro_internal.E0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/E0;", "b", "()Lcom/fingerprintjs/android/fpjs_pro_internal/E0;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class L0 extends Lambda implements Function0<E0> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27237d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27238e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P0 f27239c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(P0 p02) {
        super(0);
        this.f27239c = p02;
    }

    public final E0 b() {
        int i10 = f27238e;
        f27237d = (((i10 | 39) << 1) - (i10 ^ 39)) % 128;
        TelephonyManager telephonyManager = (TelephonyManager) P0.b(new Object[]{this.f27239c}, 756340061, com.fingerprintjs.android.fpjs_pro.u.b(), com.fingerprintjs.android.fpjs_pro.u.b(), com.fingerprintjs.android.fpjs_pro.u.b(), com.fingerprintjs.android.fpjs_pro.u.b(), -756340060);
        Intrinsics.checkNotNull(telephonyManager);
        switch (telephonyManager.getDataState()) {
            case -1:
                E0.c cVar = E0.c.f27085a;
                int i11 = f27237d;
                int i12 = ((i11 | 75) << 1) - (i11 ^ 75);
                f27238e = i12 % 128;
                if (i12 % 2 != 0) {
                    return cVar;
                }
                throw null;
            case 0:
                return E0.f.f27088a;
            case 1:
                E0.a aVar = E0.a.f27083a;
                f27238e = (f27237d + 35) % 128;
                return aVar;
            case 2:
                E0.b bVar = E0.b.f27084a;
                int i13 = f27238e;
                int i14 = (i13 ^ 61) + ((i13 & 61) << 1);
                f27237d = i14 % 128;
                if (i14 % 2 == 0) {
                    return bVar;
                }
                throw null;
            case 3:
                return E0.e.f27087a;
            case 4:
                return E0.d.f27086a;
            case 5:
                return E0.g.f27089a;
            default:
                throw new Exception();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ E0 invoke() {
        int i10 = f27238e;
        int i11 = ((i10 | 17) << 1) - (i10 ^ 17);
        f27237d = i11 % 128;
        if (i11 % 2 != 0) {
            b();
            throw null;
        }
        E0 b7 = b();
        int i12 = f27238e;
        f27237d = (((i12 | 85) << 1) - (i12 ^ 85)) % 128;
        return b7;
    }
}
