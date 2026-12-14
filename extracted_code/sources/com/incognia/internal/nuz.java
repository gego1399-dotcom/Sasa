package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class nuz extends Lambda implements Function2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bs8 f37767b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nuz(bs8 bs8Var) {
        super(2);
        this.f37767b = bs8Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Boolean) obj2).getClass();
        this.f37767b.PqK();
        return Unit.INSTANCE;
    }
}
