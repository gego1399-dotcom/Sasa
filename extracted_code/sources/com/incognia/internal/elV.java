package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class elV extends Lambda implements Function0 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Function0 f37177W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37178b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elV(String str, Function0 function0) {
        super(0);
        this.f37178b = str;
        this.f37177W = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (rfS.b(this.f37178b)) {
            this.f37177W.invoke();
        }
        return Unit.INSTANCE;
    }
}
