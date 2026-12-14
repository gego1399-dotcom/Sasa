package l4;

import Aj.k;
import androidx.room.H;
import dl.G;
import dl.J;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: l4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4135d extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f51249j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ k f51250k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ H f51251l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Function1 f51252o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4135d(k kVar, H h6, boolean z5, boolean z6, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f51250k = kVar;
        this.f51251l = h6;
        this.m = z5;
        this.n = z6;
        this.f51252o = function1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4135d(this.f51250k, this.f51251l, this.m, this.n, this.f51252o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4135d) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f51249j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        C4134c c4134c = new C4134c(this.f51251l, this.m, this.n, this.f51252o, (Continuation) null);
        this.f51249j = 1;
        Object C9 = J.C(this.f51250k, c4134c, this);
        return C9 == coroutine_suspended ? coroutine_suspended : C9;
    }
}
