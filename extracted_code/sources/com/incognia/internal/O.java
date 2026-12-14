package com.incognia.internal;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class O extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ HN f36071W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WA f36072b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(WA wa2, HN hn) {
        super(1);
        this.f36072b = wa2;
        this.f36071W = hn;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WA wa2 = this.f36072b;
        Result.Companion companion = Result.INSTANCE;
        wa2.b(Result.m65boximpl(Result.m66constructorimpl(new b((String) this.f36071W.f35626W.getValue(), (N6W) obj))).getValue());
        return Unit.INSTANCE;
    }
}
