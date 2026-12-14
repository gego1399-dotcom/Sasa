package com.incognia.internal;

import dg.C2975f;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class yi extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ WA f38695W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FnB f38696b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi(FnB fnB, WA wa2) {
        super(1);
        this.f38696b = fnB;
        this.f38695W = wa2;
    }

    public final void b(Object obj) {
        FnB fnB = this.f38696b;
        fnB.f35523b.b(new C2975f(obj, this.f38695W, fnB, 5));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Result) obj).getValue());
        return Unit.INSTANCE;
    }

    public static final void b(Object obj, Function1 function1, FnB fnB) {
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        if (m69exceptionOrNullimpl == null) {
            R0t r0t = (R0t) obj;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(new P7R((String) fnB.f35524f9.getValue(), r0t != null ? Integer.valueOf(r0t.f36327b) : null, new Jj6(new XlW(r0t))))));
        } else {
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(m69exceptionOrNullimpl))));
        }
    }
}
