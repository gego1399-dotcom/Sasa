package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class vfl extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G5G f38357b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vfl(G5G g5g) {
        super(1);
        this.f38357b = g5g;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f38357b.b(((Number) obj).intValue());
        return Unit.INSTANCE;
    }
}
