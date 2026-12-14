package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class nX extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37748b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nX(String str) {
        super(1);
        this.f37748b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).f35477f9 = this.f37748b;
        return Unit.INSTANCE;
    }
}
