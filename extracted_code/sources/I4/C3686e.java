package i4;

import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: i4.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3686e extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f46872j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function2 f46873k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f46874l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3686e(Function2 function2, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.f46873k = function2;
        this.f46874l = objectRef;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C3686e(this.f46873k, this.f46874l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3686e) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f46872j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        Object obj2 = this.f46874l.f50892a;
        this.f46872j = 1;
        Object invoke = this.f46873k.invoke(obj2, this);
        return invoke == coroutine_suspended ? coroutine_suspended : invoke;
    }
}
