package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class nLW extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37736b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nLW(String str) {
        super(1);
        this.f37736b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).bCl = this.f37736b;
        return Unit.INSTANCE;
    }
}
