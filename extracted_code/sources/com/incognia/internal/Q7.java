package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Q7 extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f36278b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q7(boolean z5) {
        super(1);
        this.f36278b = z5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).nK = Boolean.valueOf(this.f36278b);
        return Unit.INSTANCE;
    }
}
