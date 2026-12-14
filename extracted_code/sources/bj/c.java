package Bj;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.A;

/* loaded from: classes4.dex */
public final class c extends Cj.g {

    /* renamed from: j, reason: collision with root package name */
    public int f2073j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function2 f2074k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2075l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Function2 function2, Object obj, Continuation continuation) {
        super(continuation);
        this.f2074k = function2;
        this.f2075l = obj;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f2073j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f2073j = 2;
            ResultKt.a(obj);
            return obj;
        }
        this.f2073j = 1;
        ResultKt.a(obj);
        Function2 function2 = this.f2074k;
        A.e(2, function2);
        return function2.invoke(this.f2075l, this);
    }
}
