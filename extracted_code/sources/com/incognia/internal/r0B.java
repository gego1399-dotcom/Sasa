package com.incognia.internal;

import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class r0B extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f37978b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0B(LinkedHashMap linkedHashMap) {
        super(1);
        this.f37978b = linkedHashMap;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).f35485w = this.f37978b;
        return Unit.INSTANCE;
    }
}
