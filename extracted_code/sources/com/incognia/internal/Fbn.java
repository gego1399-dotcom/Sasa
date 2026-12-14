package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class Fbn extends Lambda implements Function0 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ String f35505W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zC f35506b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fbn(zC zCVar, String str) {
        super(0);
        this.f35506b = zCVar;
        this.f35505W = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f35506b.PqK.b(this.f35505W);
        return Unit.INSTANCE;
    }
}
