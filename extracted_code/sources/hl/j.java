package hl;

import dl.G;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class j extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f46455j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f46456k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ k f46457l;
    public final /* synthetic */ InterfaceC3448j m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, InterfaceC3448j interfaceC3448j, Continuation continuation) {
        super(2, continuation);
        this.f46457l = kVar;
        this.m = interfaceC3448j;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        j jVar = new j(this.f46457l, this.m, continuation);
        jVar.f46456k = obj;
        return jVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f46455j;
        if (i10 == 0) {
            ResultKt.a(obj);
            G g8 = (G) this.f46456k;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            k kVar = this.f46457l;
            InterfaceC3447i interfaceC3447i = kVar.f46447d;
            i iVar = new i(objectRef, g8, kVar, this.m);
            this.f46455j = 1;
            if (interfaceC3447i.collect(iVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }
}
