package yi;

import Bj.h;
import Cj.i;
import dl.G;
import io.ktor.utils.io.InterfaceC3796t;
import io.ktor.utils.io.J;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: yi.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5353e extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f58538j;

    /* renamed from: k, reason: collision with root package name */
    public int f58539k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f58540l;
    public final /* synthetic */ Function2 m;
    public final /* synthetic */ Ci.c n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5353e(Function2 function2, Ci.c cVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f58538j = i10;
        this.m = function2;
        this.n = cVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f58538j) {
            case 0:
                C5353e c5353e = new C5353e(this.m, this.n, continuation, 0);
                c5353e.f58540l = obj;
                return c5353e;
            default:
                C5353e c5353e2 = new C5353e(this.m, this.n, continuation, 1);
                c5353e2.f58540l = obj;
                return c5353e2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        G g8 = (G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f58538j) {
        }
        return ((C5353e) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object m66constructorimpl;
        int i10 = this.f58538j;
        Function2 function2 = this.m;
        Ci.c cVar = this.n;
        switch (i10) {
            case 0:
                Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
                int i11 = this.f58539k;
                try {
                    if (i11 == 0) {
                        ResultKt.a(obj);
                        Result.Companion companion = Result.INSTANCE;
                        this.f58539k = 1;
                        if (function2.invoke(cVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                    }
                    m66constructorimpl = Result.m66constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
                }
                return Result.m65boximpl(m66constructorimpl);
            default:
                Object coroutine_suspended2 = h.getCOROUTINE_SUSPENDED();
                int i12 = this.f58539k;
                try {
                    try {
                    } catch (Throwable th3) {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m66constructorimpl(ResultKt.createFailure(th3));
                    }
                } catch (Throwable th4) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m66constructorimpl(ResultKt.createFailure(th4));
                }
                if (i12 == 0) {
                    ResultKt.a(obj);
                    G g8 = (G) this.f58540l;
                    Result.Companion companion5 = Result.INSTANCE;
                    this.f58540l = g8;
                    this.f58539k = 1;
                    if (function2.invoke(cVar, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i12 != 1) {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        Result.m66constructorimpl(new Long(((Number) obj).longValue()));
                        return Unit.INSTANCE;
                    }
                    ResultKt.a(obj);
                }
                Result.m66constructorimpl(Unit.INSTANCE);
                InterfaceC3796t c2 = cVar.c();
                this.f58540l = null;
                this.f58539k = 2;
                obj = J.f(c2, Long.MAX_VALUE, this);
                if (obj == coroutine_suspended2) {
                    return coroutine_suspended2;
                }
                Result.m66constructorimpl(new Long(((Number) obj).longValue()));
                return Unit.INSTANCE;
        }
    }
}
