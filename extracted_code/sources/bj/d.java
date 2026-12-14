package Bj;

import Aj.k;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.A;

/* loaded from: classes4.dex */
public final class d extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public int f2076j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function2 f2077k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2078l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Continuation continuation, k kVar, Function2 function2, Object obj) {
        super(kVar, continuation);
        this.f2077k = function2;
        this.f2078l = obj;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f2076j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f2076j = 2;
            ResultKt.a(obj);
            return obj;
        }
        this.f2076j = 1;
        ResultKt.a(obj);
        Function2 function2 = this.f2077k;
        A.e(2, function2);
        return function2.invoke(this.f2078l, this);
    }
}
