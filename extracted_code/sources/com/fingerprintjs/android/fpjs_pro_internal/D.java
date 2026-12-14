package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.InvalidProxyIntegrationHeaders;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/v2;", "b", "()Lcom/fingerprintjs/android/fpjs_pro_internal/v2;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class D extends Lambda implements Function0<C2012v2> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27037d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27038e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f27039c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(F f6) {
        super(0);
        this.f27039c = f6;
    }

    public final C2012v2 b() {
        f27038e = (f27037d + 53) % 128;
        int i10 = F.f27116F;
        F.f27115E = ((i10 ^ 87) + ((i10 & 87) << 1)) % 128;
        InterfaceC1934e0 interfaceC1934e0 = this.f27039c.f27122b;
        F.f27115E = (i10 + 31) % 128;
        H2 h22 = (H2) interfaceC1934e0;
        h22.getClass();
        C2012v2 c2012v2 = (C2012v2) H2.a(new Object[]{h22}, InvalidProxyIntegrationHeaders.D8871(), InvalidProxyIntegrationHeaders.D8871(), InvalidProxyIntegrationHeaders.D8871(), -532600118, InvalidProxyIntegrationHeaders.D8871(), 532600118);
        int i11 = f27037d;
        f27038e = ((i11 & 93) + (i11 | 93)) % 128;
        return c2012v2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ C2012v2 invoke() {
        int i10 = f27038e;
        f27037d = ((i10 ^ 51) + ((i10 & 51) << 1)) % 128;
        C2012v2 b7 = b();
        int i11 = f27038e + 7;
        f27037d = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 0 / 0;
        }
        return b7;
    }
}
