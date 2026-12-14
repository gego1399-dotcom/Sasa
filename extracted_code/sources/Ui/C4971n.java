package ui;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: ui.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4971n extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f55920j;

    /* renamed from: k, reason: collision with root package name */
    public int f55921k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f55922l;
    public /* synthetic */ Throwable m;
    public final /* synthetic */ List n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4971n(List list, Continuation continuation, int i10) {
        super(3, continuation);
        this.f55920j = i10;
        this.n = list;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Bi.b bVar = (Bi.b) obj;
        Throwable th2 = (Throwable) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.f55920j) {
            case 0:
                C4971n c4971n = new C4971n(this.n, continuation, 0);
                c4971n.f55922l = bVar;
                c4971n.m = th2;
                return c4971n.invokeSuspend(Unit.INSTANCE);
            default:
                C4971n c4971n2 = new C4971n(this.n, continuation, 1);
                c4971n2.f55922l = bVar;
                c4971n2.m = th2;
                return c4971n2.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f55920j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f55921k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th2 = (Throwable) this.f55922l;
                    ResultKt.a(obj);
                    return th2;
                }
                ResultKt.a(obj);
                Bi.b bVar = (Bi.b) this.f55922l;
                Throwable a2 = Di.a.a(this.m);
                this.f55922l = a2;
                this.f55921k = 1;
                return r.a(this.n, a2, bVar, this) == coroutine_suspended ? coroutine_suspended : a2;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f55921k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th3 = (Throwable) this.f55922l;
                    ResultKt.a(obj);
                    return th3;
                }
                ResultKt.a(obj);
                Bi.b bVar2 = (Bi.b) this.f55922l;
                Throwable a10 = Di.a.a(this.m);
                this.f55922l = a10;
                this.f55921k = 1;
                return r.a(this.n, a10, bVar2, this) == coroutine_suspended2 ? coroutine_suspended2 : a10;
        }
    }
}
