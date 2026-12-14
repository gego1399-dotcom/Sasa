package Rg;

import B.C0133e0;
import android.content.Context;
import dl.G;
import dl.J;
import dl.W;
import java.util.concurrent.CancellationException;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class h extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f14453j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f14454k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f14455l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f14454k = aVar;
        this.f14455l = context;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f14455l, this.f14454k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f14453j;
        Continuation continuation = null;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                C4061e c4061e = W.f42970a;
                ExecutorC4060d executorC4060d = ExecutorC4060d.f50774b;
                C0133e0 c0133e0 = new C0133e0(this.f14455l, continuation, 10);
                this.f14453j = 1;
                obj = J.C(executorC4060d, c0133e0, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            i.f14457f = bool;
            this.f14454k.success(bool);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            this.f14454k.error("VM_DETECT_ERROR", e11.getMessage(), null);
        }
        return Unit.INSTANCE;
    }
}
