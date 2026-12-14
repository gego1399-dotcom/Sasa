package com.incognia.internal;

import dg.C2975f;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class xSL extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Function1 f38622W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ thS f38623b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xSL(thS ths, Function1 function1) {
        super(1);
        this.f38623b = ths;
        this.f38622W = function1;
    }

    public final void b(Object obj) {
        thS ths = this.f38623b;
        ths.f38209W.b(new C2975f(obj, (P0) ths, this.f38622W, 4));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Result) obj).getValue());
        return Unit.INSTANCE;
    }

    public static final void b(Object obj, thS ths, Function1 function1) {
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        if (m69exceptionOrNullimpl == null) {
            List list = (List) obj;
            ZJ zj2 = ths.f38208J;
            if (zj2 == null || !zj2.f36831W.compareAndSet(0, 3)) {
                return;
            }
            String str = thS.PqK;
            S0A s0a = ths.f38210b;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(new y6G(str, list, ((JSONObject) s0a.f36368b.get()).optBoolean(thS.olU, true)))));
            return;
        }
        ZJ zj3 = ths.f38208J;
        if (zj3 == null || !zj3.f36831W.compareAndSet(0, 3)) {
            return;
        }
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(m69exceptionOrNullimpl))));
    }
}
