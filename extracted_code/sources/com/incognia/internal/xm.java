package com.incognia.internal;

import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class xm extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ ul f38642W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f38643b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm(ul ulVar, Function1 function1) {
        super(1);
        this.f38643b = function1;
        this.f38642W = ulVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        Function1 function1 = this.f38643b;
        ul ulVar = this.f38642W;
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(value);
        if (m69exceptionOrNullimpl == null) {
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(new A((String) ulVar.f38290f9.getValue(), new TL((List) value, null, 2)))));
        } else if (m69exceptionOrNullimpl instanceof Exception) {
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(new A((String) ulVar.f38290f9.getValue(), new TL(null, lzc.b(m69exceptionOrNullimpl), 1)))));
        } else {
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(m69exceptionOrNullimpl))));
        }
        return Unit.INSTANCE;
    }
}
