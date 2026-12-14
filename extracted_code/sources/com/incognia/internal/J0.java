package com.incognia.internal;

import dg.C2979j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class J0 extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ oBS f35718W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ urQ f35719b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(urQ urq, oBS obs) {
        super(1);
        this.f35719b = urq;
        this.f35718W = obs;
    }

    public static final void b(urQ urq, cQM cqm, Function1 function1) {
        urq.f38299V = false;
        if (function1 != null) {
            function1.invoke(urQ.DOu);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((cQM) obj);
        return Unit.INSTANCE;
    }

    public final void b(cQM cqm) {
        urQ urq = this.f35719b;
        njO.b(urq, new C2979j(urq, cqm, this.f35718W, 0));
    }
}
