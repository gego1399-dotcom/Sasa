package gl;

import hl.AbstractC3613c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* renamed from: gl.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3451m extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public int f45634j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3448j f45635k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f45636l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3451m(InterfaceC3448j interfaceC3448j, Continuation continuation, Ref.ObjectRef objectRef) {
        super(1, continuation);
        this.f45635k = interfaceC3448j;
        this.f45636l = objectRef;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new C3451m(this.f45635k, continuation, this.f45636l);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C3451m) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f45634j;
        Ref.ObjectRef objectRef = this.f45636l;
        if (i10 == 0) {
            ResultKt.a(obj);
            Od.w wVar = AbstractC3613c.f46441b;
            Object obj2 = objectRef.f50892a;
            if (obj2 == wVar) {
                obj2 = null;
            }
            this.f45634j = 1;
            if (this.f45635k.emit(obj2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        objectRef.f50892a = null;
        return Unit.INSTANCE;
    }
}
