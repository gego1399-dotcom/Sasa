package i4;

import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class v extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f46926j;

    /* renamed from: k, reason: collision with root package name */
    public int f46927k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f46928l;
    public final /* synthetic */ w m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Ref.ObjectRef objectRef, w wVar, Continuation continuation) {
        super(2, continuation);
        this.f46928l = objectRef;
        this.m = wVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f46928l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f46927k;
        if (i10 == 0) {
            ResultKt.a(obj);
            Ref.ObjectRef objectRef2 = this.f46928l;
            this.f46926j = objectRef2;
            this.f46927k = 1;
            Object a2 = this.m.a(this);
            if (a2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
            obj = a2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = this.f46926j;
            ResultKt.a(obj);
        }
        objectRef.f50892a = obj;
        return Unit.INSTANCE;
    }
}
