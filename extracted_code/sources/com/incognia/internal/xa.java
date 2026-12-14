package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class xa extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Boolean f38630b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa(Boolean bool) {
        super(1);
        this.f38630b = bool;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).f35462Ni = this.f38630b;
        return Unit.INSTANCE;
    }
}
