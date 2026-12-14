package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class HKV extends Lambda implements Function0 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ String f35621W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zC f35622b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKV(zC zCVar, String str) {
        super(0);
        this.f35622b = zCVar;
        this.f35621W = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f35622b.f38721W.b(this.f35621W);
        this.f35622b.PqK.f9();
        return Unit.INSTANCE;
    }
}
