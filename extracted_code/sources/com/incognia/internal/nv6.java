package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class nv6 extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37768b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv6(String str) {
        super(1);
        this.f37768b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).k8u = this.f37768b;
        return Unit.INSTANCE;
    }
}
