package f0;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: f0.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3238f extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f44341j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f44342k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Function0 f44343l;
    public final /* synthetic */ Function2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3238f(Function0 function0, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f44343l = function0;
        this.m = function2;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C3238f c3238f = new C3238f(this.f44343l, this.m, continuation);
        c3238f.f44342k = obj;
        return c3238f;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3238f) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f44341j;
        if (i10 == 0) {
            ResultKt.a(obj);
            dl.G g8 = (dl.G) this.f44342k;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            S4.j m = androidx.compose.runtime.d.m(this.f44343l);
            androidx.compose.material3.internal.c cVar = new androidx.compose.material3.internal.c(objectRef, g8, this.m);
            this.f44341j = 1;
            if (m.collect(cVar, this) == coroutine_suspended) {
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
