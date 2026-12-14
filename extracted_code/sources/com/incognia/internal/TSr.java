package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class TSr extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f36469b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TSr(String str) {
        super(1);
        this.f36469b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).PRS = this.f36469b;
        return Unit.INSTANCE;
    }
}
