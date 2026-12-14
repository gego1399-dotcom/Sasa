package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class a7L extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Boolean f36880b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7L(Boolean bool) {
        super(1);
        this.f36880b = bool;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).f35487xg = this.f36880b;
        return Unit.INSTANCE;
    }
}
