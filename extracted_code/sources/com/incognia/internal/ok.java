package com.incognia.internal;

import com.incognia.Callback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ok extends Lambda implements Function0 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f37822W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Long f37823b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ Callback f37824f9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok(Long l10, int i10, Callback callback) {
        super(0);
        this.f37823b = l10;
        this.f37822W = i10;
        this.f37824f9 = callback;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int b7 = mXi.b("async_request_token_generation");
        Long l10 = this.f37823b;
        EP.b("generateRequestTokenWithStatus", l10 != null ? l10.longValue() : 0L, false, new AeE(b7, this.f37822W, this.f37824f9));
        return Unit.INSTANCE;
    }
}
