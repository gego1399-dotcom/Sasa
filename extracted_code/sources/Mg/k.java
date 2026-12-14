package Mg;

import androidx.room.C1406k;
import androidx.room.d0;
import androidx.work.CoroutineWorker;
import dl.G;
import f2.AbstractC3257g;
import gl.C3460v;
import gl.InterfaceC3447i;
import gl.a0;
import hl.v;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class k extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f10289j;

    /* renamed from: k, reason: collision with root package name */
    public int f10290k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f10291l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f10289j = i10;
        this.f10291l = obj;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f10289j) {
            case 0:
                return new k((n) this.f10291l, continuation, 0);
            case 1:
                return new k((CoroutineWorker) this.f10291l, continuation, 1);
            case 2:
                return new k((C1406k) this.f10291l, continuation, 2);
            case 3:
                return new k((d0) this.f10291l, continuation, 3);
            case 4:
                return new k((dh.i) this.f10291l, continuation, 4);
            case 5:
                return new k((C3460v) this.f10291l, continuation, 5);
            default:
                return new k((oe.b) this.f10291l, continuation, 6);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        G g8 = (G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f10289j) {
        }
        return ((k) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f10289j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f10290k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    n nVar = (n) this.f10291l;
                    this.f10290k = 1;
                    if (n.a(nVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f10290k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                CoroutineWorker coroutineWorker = (CoroutineWorker) this.f10291l;
                this.f10290k = 1;
                Object doWork = coroutineWorker.doWork(this);
                return doWork == coroutine_suspended2 ? coroutine_suspended2 : doWork;
            case 2:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f10290k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    C1406k c1406k = (C1406k) this.f10291l;
                    this.f10290k = 1;
                    if (c1406k.a(this) == coroutine_suspended3) {
                        return coroutine_suspended3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 3:
                Object coroutine_suspended4 = Bj.h.getCOROUTINE_SUSPENDED();
                int i13 = this.f10290k;
                if (i13 == 0) {
                    ResultKt.a(obj);
                    d0 d0Var = (d0) this.f10291l;
                    this.f10290k = 1;
                    if (d0Var.f(this) == coroutine_suspended4) {
                        return coroutine_suspended4;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 4:
                Object coroutine_suspended5 = Bj.h.getCOROUTINE_SUSPENDED();
                int i14 = this.f10290k;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                dh.i iVar = (dh.i) this.f10291l;
                this.f10290k = 1;
                Object a2 = iVar.a(this);
                return a2 == coroutine_suspended5 ? coroutine_suspended5 : a2;
            case 5:
                Object coroutine_suspended6 = Bj.h.getCOROUTINE_SUSPENDED();
                int i15 = this.f10290k;
                if (i15 == 0) {
                    ResultKt.a(obj);
                    C3460v c3460v = (C3460v) this.f10291l;
                    this.f10290k = 1;
                    Object collect = c3460v.collect(v.f46479a, this);
                    if (collect != Bj.h.getCOROUTINE_SUSPENDED()) {
                        collect = Unit.INSTANCE;
                    }
                    if (collect == coroutine_suspended6) {
                        return coroutine_suspended6;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended7 = Bj.h.getCOROUTINE_SUSPENDED();
                int i16 = this.f10290k;
                if (i16 == 0) {
                    ResultKt.a(obj);
                    InterfaceC3447i data = ((oe.b) this.f10291l).f53483c.getData();
                    this.f10290k = 1;
                    obj = a0.n(data, this);
                    if (obj == coroutine_suspended7) {
                        return coroutine_suspended7;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                AbstractC3257g abstractC3257g = (AbstractC3257g) obj;
                return abstractC3257g != null ? abstractC3257g.a() : t.f50853a;
        }
    }
}
