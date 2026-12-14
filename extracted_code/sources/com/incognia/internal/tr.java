package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class tr extends Lambda implements Function2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LTK f38219b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr(LTK ltk) {
        super(2);
        this.f38219b = ltk;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        Boolean bool = (Boolean) obj2;
        bool.getClass();
        this.f38219b.f35845W.invoke(bool);
        return Unit.INSTANCE;
    }
}
