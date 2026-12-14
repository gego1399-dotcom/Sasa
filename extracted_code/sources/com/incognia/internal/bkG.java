package com.incognia.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import tc.AbstractC4865a;

/* loaded from: classes.dex */
public final class bkG extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k8E f36991b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkG(k8E k8e) {
        super(0);
        this.f36991b = k8e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(((Boolean) this.f36991b.f37531V.getValue()).booleanValue() && k8E.b(this.f36991b, Integer.TYPE, AbstractC4865a.class));
    }
}
