package P4;

import dl.C3064r0;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class I extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f12240j;

    /* renamed from: k, reason: collision with root package name */
    public int f12241k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ K f12242l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(K k10, Continuation continuation, int i10) {
        super(2, continuation);
        this.f12240j = i10;
        this.f12242l = k10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f12240j) {
            case 0:
                return new I(this.f12242l, continuation, 0);
            default:
                return new I(this.f12242l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f12240j) {
        }
        return ((I) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object e10;
        switch (this.f12240j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f12241k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f12241k = 1;
                Object a2 = K.a(this.f12242l, this);
                return a2 == coroutine_suspended ? coroutine_suspended : a2;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f12241k;
                K k10 = this.f12242l;
                try {
                    if (i11 == 0) {
                        ResultKt.a(obj);
                        C3064r0 c3064r0 = k10.n;
                        I i12 = new I(k10, null, 0);
                        this.f12241k = 1;
                        obj = dl.J.C(c3064r0, i12, this);
                        if (obj == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                    }
                    e10 = (H) obj;
                } catch (z e11) {
                    e10 = new G(e11.f12351a);
                } catch (CancellationException unused) {
                    e10 = new E();
                } catch (Throwable th2) {
                    O4.y.c().b(M.f12260a, "Unexpected error in WorkerWrapper", th2);
                    e10 = new E();
                }
                Object runInTransaction = k10.f12254i.runInTransaction(new Na.C(1, e10, k10));
                Intrinsics.c(runInTransaction, "runInTransaction(...)");
                return runInTransaction;
        }
    }
}
