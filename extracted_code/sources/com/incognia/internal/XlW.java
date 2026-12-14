package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class XlW extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R0t f36742b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XlW(R0t r0t) {
        super(1);
        this.f36742b = r0t;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FM4 fm4 = (FM4) obj;
        R0t r0t = this.f36742b;
        fm4.JE = r0t != null ? Integer.valueOf(r0t.f36327b) : null;
        return Unit.INSTANCE;
    }
}
