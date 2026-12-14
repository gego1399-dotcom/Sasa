package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class pl extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37879b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl(String str) {
        super(1);
        this.f37879b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).Qs = this.f37879b;
        return Unit.INSTANCE;
    }
}
