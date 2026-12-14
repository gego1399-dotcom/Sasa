package com.incognia.internal;

import com.incognia.Callback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class ay extends Lambda implements Function0 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f36920W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Long f36921b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ Callback f36922f9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay(Long l10, int i10, Callback callback) {
        super(0);
        this.f36921b = l10;
        this.f36920W = i10;
        this.f36922f9 = callback;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int b7 = mXi.b("async_request_token_generation");
        Long l10 = this.f36921b;
        EP.b("generateRequestToken", l10 != null ? l10.longValue() : 0L, true, new nNo(b7, this.f36920W, this.f36922f9));
        return Unit.INSTANCE;
    }
}
