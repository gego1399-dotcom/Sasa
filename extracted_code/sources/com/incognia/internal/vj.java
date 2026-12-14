package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class vj extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38361b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj(String str) {
        super(1);
        this.f38361b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).jQN = this.f38361b;
        return Unit.INSTANCE;
    }
}
