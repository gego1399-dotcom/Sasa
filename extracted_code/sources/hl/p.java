package hl;

import dl.G;
import gl.InterfaceC3447i;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class p extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f46465j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3447i[] f46466k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f46467l;
    public final /* synthetic */ AtomicInteger m;
    public final /* synthetic */ fl.i n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(InterfaceC3447i[] interfaceC3447iArr, int i10, AtomicInteger atomicInteger, fl.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f46466k = interfaceC3447iArr;
        this.f46467l = i10;
        this.m = atomicInteger;
        this.n = iVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f46466k, this.f46467l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((p) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f46465j;
        AtomicInteger atomicInteger = this.m;
        fl.i iVar = this.n;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                InterfaceC3447i[] interfaceC3447iArr = this.f46466k;
                int i11 = this.f46467l;
                InterfaceC3447i interfaceC3447i = interfaceC3447iArr[i11];
                o oVar = new o(iVar, i11);
                this.f46465j = 1;
                if (interfaceC3447i.collect(oVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                iVar.g(null);
            }
            return Unit.INSTANCE;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                iVar.g(null);
            }
        }
    }
}
