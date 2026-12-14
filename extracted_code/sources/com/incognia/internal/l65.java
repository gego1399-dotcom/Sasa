package com.incognia.internal;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class l65 extends Lambda implements Function2 {

    /* renamed from: b, reason: collision with root package name */
    public static final l65 f37588b = new l65();

    public l65() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(Intrinsics.f(((r3) obj).f37989f9, ((r3) obj2).f37989f9));
    }
}
