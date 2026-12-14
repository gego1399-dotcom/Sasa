package com.incognia.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class BD1 extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f35189b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BD1(long j10) {
        super(0);
        this.f35189b = j10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return EP.b("generateRequestTokenWithStatusSync", this.f35189b, false);
    }
}
