package hh;

import Bj.h;
import Cj.i;
import dl.G;
import dl.J;
import dl.W;
import kl.C4061e;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: hh.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3599c extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f46377j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f46378k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3600d f46379l;
    public final /* synthetic */ io.flutter.plugin.common.a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3599c(C3600d c3600d, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f46379l = c3600d;
        this.m = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C3599c c3599c = new C3599c(this.f46379l, this.m, continuation);
        c3599c.f46378k = obj;
        return c3599c;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3599c) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object m66constructorimpl;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.f46377j;
        Continuation continuation = null;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                C3600d c3600d = this.f46379l;
                Result.Companion companion = Result.INSTANCE;
                C4061e c4061e = W.f42970a;
                C3598b c3598b = new C3598b(c3600d, continuation, 0);
                this.f46378k = null;
                this.f46377j = 1;
                obj = J.C(c4061e, c3598b, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            String str = (String) obj;
            if (str == null) {
                str = "";
            }
            m66constructorimpl = Result.m66constructorimpl(str);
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
