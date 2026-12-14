package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class nyF extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f37769b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nyF(boolean z5) {
        super(1);
        this.f37769b = z5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).gG = Boolean.valueOf(this.f37769b);
        return Unit.INSTANCE;
    }
}
