package androidx.compose.material3.internal;

import Bj.h;
import Cj.i;
import dl.G;
import dl.J;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class b extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f20853j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function2 f20854k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f20855l;
    public final /* synthetic */ G m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Function2 function2, Object obj, G g8, Continuation continuation) {
        super(2, continuation);
        this.f20854k = function2;
        this.f20855l = obj;
        this.m = g8;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f20854k, this.f20855l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.f20853j;
        if (i10 == 0) {
            ResultKt.a(obj);
            this.f20853j = 1;
            if (this.f20854k.invoke(this.f20855l, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        J.h(this.m, new a());
        return Unit.INSTANCE;
    }
}
