package com.incognia.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Bbw extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Av7 f35208b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bbw(Av7 av7) {
        super(0);
        this.f35208b = av7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            return this.f35208b.f35176W.getDefaultDisplay();
        } catch (Throwable unused) {
            return null;
        }
    }
}
