package fh;

import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class e extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f44730j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f44731k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f44732l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f44731k = iVar;
        this.f44732l = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f44731k, this.f44732l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f44730j;
        if (i10 == 0) {
            ResultKt.a(obj);
            this.f44730j = 1;
            if (i.a(this.f44731k, this.f44732l, this) == coroutine_suspended) {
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
