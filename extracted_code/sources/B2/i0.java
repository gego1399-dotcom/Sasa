package b2;

import gl.InterfaceC3448j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class i0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f22748j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i0(int i10, Continuation continuation, int i11) {
        super(i10, continuation);
        this.f22748j = i11;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f22748j) {
            case 0:
                return new i0(2, continuation, 0);
            default:
                return new i0(2, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22748j) {
            case 0:
                return ((i0) create((InterfaceC3448j) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                ((i0) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return Boolean.TRUE;
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f22748j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                return Unit.INSTANCE;
            default:
                ResultKt.a(obj);
                return Boolean.TRUE;
        }
    }
}
