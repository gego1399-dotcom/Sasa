package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class gmy extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Boolean f37289b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmy(Boolean bool) {
        super(1);
        this.f37289b = bool;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).OJ = this.f37289b;
        return Unit.INSTANCE;
    }
}
