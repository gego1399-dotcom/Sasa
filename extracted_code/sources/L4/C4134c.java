package l4;

import androidx.room.H;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: l4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4134c extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f51245j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f51246k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ H f51247l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Function1 f51248o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4134c(H h6, boolean z5, boolean z6, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f51247l = h6;
        this.m = z5;
        this.n = z6;
        this.f51248o = function1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f51245j) {
            case 0:
                return new C4134c(this.f51247l, this.m, this.n, this.f51248o, continuation);
            default:
                return new C4134c(continuation, this.f51247l, this.m, this.n, this.f51248o);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        G g8 = (G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f51245j) {
        }
        return ((C4134c) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f51245j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f51246k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                H h6 = this.f51247l;
                boolean z5 = !(h6.inCompatibilityMode() && h6.inTransaction()) && this.m;
                boolean z6 = this.n;
                H h10 = this.f51247l;
                C4133b c4133b = new C4133b(z5, z6, h10, null, this.f51248o, 0);
                this.f51246k = 1;
                Object useConnection = h10.useConnection(z6, c4133b, this);
                return useConnection == coroutine_suspended ? coroutine_suspended : useConnection;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f51246k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                boolean z10 = this.n;
                boolean z11 = this.m;
                H h11 = this.f51247l;
                C4133b c4133b2 = new C4133b(z10, z11, h11, null, this.f51248o, 1);
                this.f51246k = 1;
                Object useConnection2 = h11.useConnection(z11, c4133b2, this);
                return useConnection2 == coroutine_suspended2 ? coroutine_suspended2 : useConnection2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4134c(Continuation continuation, H h6, boolean z5, boolean z6, Function1 function1) {
        super(2, continuation);
        this.f51247l = h6;
        this.m = z5;
        this.n = z6;
        this.f51248o = function1;
    }
}
