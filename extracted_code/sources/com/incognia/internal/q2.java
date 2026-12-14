package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class q2 extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37911b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(String str) {
        super(1);
        this.f37911b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).f35474b = this.f37911b;
        return Unit.INSTANCE;
    }
}
