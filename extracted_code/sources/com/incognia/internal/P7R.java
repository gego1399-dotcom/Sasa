package com.incognia.internal;

import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class P7R implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final Object f36184W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36185b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lambda f36186f9;

    /* JADX WARN: Multi-variable type inference failed */
    public P7R(String str, Object obj, Function1 function1) {
        this.f36185b = str;
        this.f36184W = obj;
        this.f36186f9 = (Lambda) function1;
        LazyKt.lazy(new GcI(this));
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36185b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        this.f36186f9.invoke(fm4);
    }
}
