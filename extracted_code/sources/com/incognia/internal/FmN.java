package com.incognia.internal;

import dg.C2975f;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class FmN extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ WA f35516W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Xtf f35517b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FmN(Xtf xtf, WA wa2) {
        super(1);
        this.f35517b = xtf;
        this.f35516W = wa2;
    }

    public final void b(Object obj) {
        Xtf xtf = this.f35517b;
        xtf.f36756b.b(new C2975f(obj, this.f35516W, xtf, 0));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Result) obj).getValue());
        return Unit.INSTANCE;
    }

    public static final void b(Object obj, Function1 function1, Xtf xtf) {
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        if (m69exceptionOrNullimpl == null) {
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(new LO((String) xtf.f36757f9.getValue(), (List) obj))));
        } else {
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(m69exceptionOrNullimpl))));
        }
    }
}
