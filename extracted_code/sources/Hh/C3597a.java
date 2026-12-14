package hh;

import Bj.h;
import Cj.i;
import S7.f;
import dl.G;
import dl.J;
import dl.W;
import kl.C4061e;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: hh.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3597a extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f46371j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f46372k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3600d f46373l;
    public final /* synthetic */ io.flutter.plugin.common.a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3597a(C3600d c3600d, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f46373l = c3600d;
        this.m = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C3597a c3597a = new C3597a(this.f46373l, this.m, continuation);
        c3597a.f46372k = obj;
        return c3597a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3597a) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object m66constructorimpl;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.f46371j;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                C3600d c3600d = this.f46373l;
                Result.Companion companion = Result.INSTANCE;
                C4061e c4061e = W.f42970a;
                f fVar = new f(c3600d, null, 13);
                this.f46372k = null;
                this.f46371j = 1;
                obj = J.C(c4061e, fVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            m66constructorimpl = Result.m66constructorimpl((String) obj);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(m66constructorimpl);
        io.flutter.plugin.common.a aVar = this.m;
        if (m69exceptionOrNullimpl != null) {
            aVar.error("play_integrity_failed", m69exceptionOrNullimpl.getMessage(), null);
        }
        if (Result.m73isSuccessimpl(m66constructorimpl)) {
            aVar.success((String) m66constructorimpl);
        }
        return Unit.INSTANCE;
    }
}
